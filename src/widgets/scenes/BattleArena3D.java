package widgets.scenes;

import tournament.Importance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javafx.animation.AnimationTimer;
import javafx.beans.value.ObservableValue;
import javafx.scene.AmbientLight;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.PointLight;
import javafx.scene.SubScene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Translate;
import javafx.scene.shape.MeshView;
import javafx.scene.shape.TriangleMesh;
import javafx.scene.shape.CullFace;
import model.Opponent;
import utils.configuration.Configuration;
import utils.robocode.BattleControl;
import utils.robocode.BattleRecording;
import utils.robocode.BattleRecording.Turn;
import widgets.BattleAudio;
import widgets.IdleCursor;
import widgets.OnScreen;
import widgets.Song;
import widgets.Sfx;
import widgets.Sound;
import widgets.Theme;
import widgets.scenes.ArenaHud.HudPlayer;
import static widgets.scenes.ArenaMaterials.distance2;

/**
 * This program is licensed under GPLv3 see the README file for more information
 *
 * The battle in 3D, replayed from the turns recorded by robocode: a neon arena,
 * low poly tanks with the colors the robots chose, bullets, explosions and
 * burnt wrecks, a fighting game HUD, an adaptive soundtrack and a camera that
 * films it like an action movie. When a robot dies, the last second is
 * replayed in slow motion.
 *
 * Robocode runs much faster than real time without its window, so the battle
 * is recorded first and then played here at robocode's normal speed.
 *
 * Keys: V changes the camera, space pauses, left/right change the speed, Enter
 * skips the replay or the battle. The mouse orbits (drag) and zooms (wheel).
 *
 * @author André Furlan - ensismoebius@gmail.com
 */
public class BattleArena3D extends StackPane {

	static final double[] SPEEDS = Configuration.BATTLE_SPEEDS;

	/** The camera flies over the arena before the first round and ends where the battle starts */
	static final double FLYBY_SECONDS = 6.5;
	/** The 3, 2, 1 before the fight, then the fight banner for a moment */
	static final int COUNTDOWN_SECONDS = 3;
	/** Each robot is presented alone before the battle, then the versus */
	static final double SHOWCASE_SECONDS = 7;
	static final double VERSUS_SECONDS = 2.6;
	/** The action stops for a moment when a robot dies, then the replay */
	static final double FREEZE_SECONDS = 1.3;
	/** A hit this strong (power) makes a photo: the first one of each round */
	static final double PHOTO_HIT_POWER = 2.5;
	/** Seconds from a hit to its photo, so the flash of the impact has grown */
	static final double PHOTO_HIT_DELAY = 0.2;
	/** Seconds from a destruction to its photo: the tank is falling, the battle is held (see freezeForReplay) */
	static final double PHOTO_DESTRUCTION_DELAY = 1.0;
	static final Color[] PLAYER_COLORS = { Theme.PLAYER_1, Theme.PLAYER_2, Color.web("#5af08f"), Color.web("#c86bff"), Color.web("#ff9f1c") };
	static final Color FENCE_BASE = Color.color(0, 0, 0, 0);

	final List<Opponent> fighters;
	Runnable onFinished;
	final BattleAudio audio = new BattleAudio();
	final Random random = new Random();

	// 3D
	final Group world = new Group();
	final Group arena = new Group();
	final Group effects = new Group();
	final Group robotLayer = new Group();
	final Group bulletLayer = new Group();
	/**
	 * The cage panels. JavaFX does not sort translucent shapes: they are drawn in
	 * the order of the scene graph and hide what is drawn after them, so the
	 * panels must come last for the robots to be seen through them
	 */
	final Group fence = new Group();
	/** The looks of the arena */
	final ArenaStyle style;
	/** Parts of the arena that glow, like lava: lit by the fire glow */
	final Group glowing = new Group();
	/** The lava of the volcano arena, pulsing */
	PhongMaterial lava;
	final List<Flow> flows = new ArrayList<Flow>();
	double clock = 0;
	/** Flame, spark and smoke sprites, sorted back to front every frame */
	final Group fireLayer = new Group();
	/** Shafts of light through the canopy (jungle), over everything but the fire */
	final Group sunbeams = new Group();
	/** The city of the neon arena, its lights and cars */
	final NeonArena neon = new NeonArena(this);
	final IceArena ice = new IceArena(this);
	final ArenaFire fire = new ArenaFire(this);
	final ArenaEffects fx = new ArenaEffects(this);
	final ArenaHud hud = new ArenaHud(this);
	final VolcanoArena volcano = new VolcanoArena(this);
	final JungleArena jungle = new JungleArena(this);
	final EdenArena eden = new EdenArena(this);
	final DesertArena desert = new DesertArena(this);
	final ArenaBullets shots = new ArenaBullets(this);
	final ArenaCamera director = new ArenaCamera(this);
	final ArenaShowcase showcase = new ArenaShowcase(this);
	final ArenaRounds rounds = new ArenaRounds(this);
	final ArenaControls controls = new ArenaControls(this);
	final LavaFlows lavaFlows = new LavaFlows(this);
	final ArenaPhotos photographer = new ArenaPhotos(this);
	final ArenaFence forceField = new ArenaFence(this);
	/** Translucent panels of the cage, each one with its own material to flash */
	final SubScene subScene;
	final PerspectiveCamera camera = new PerspectiveCamera(true);
	final Translate cameraLook = new Translate();
	final Rotate cameraYaw = new Rotate(0, Rotate.Y_AXIS);
	final Rotate cameraPitch = new Rotate(-38, Rotate.X_AXIS);
	final Rotate cameraRoll = new Rotate(0, Rotate.Z_AXIS);
	final Translate cameraDistance = new Translate();
	/** Lights up the explosions */
	final PointLight flashLight = new PointLight(Color.BLACK);
	/**
	 * Lights only the flames, so they glow. Its scope never gets empty, an empty
	 * scope would light everything.
	 */
	final AmbientLight fireGlow = new AmbientLight(Color.WHITE);

	// Camera: what it sees now and what it wants to see, eased every frame
	ViewMode viewMode = ViewMode.CINEMATIC;
	final double[] eye = { 0, -700, -900 };
	final double[] look = { 0, -10, 0 };
	final double[] eyeTarget = { 0, -700, -900 };
	final double[] lookTarget = { 0, -10, 0 };
	double fov = 45;
	double fovTarget = 45;
	double roll = 0;
	double rollTarget = 0;
	double follow = 4;
	double shake = 0;
	double cinematicOrbitAngle = 0;

	// Free, isometric and top views
	double yaw = 0;
	double targetYaw = 0;
	double freePitch = -38;
	double pitch = -38;
	double zoom = 1;
	double targetZoom = 1;
	double yawSpeed = 0;
	// Cinematic director
	Shot shot = Shot.WIDE;
	double shotTime = 0;
	double shotDuration = 1000;
	int shotSubject = 0;
	double shotSide = 1;
	double shotSeed = 0;
	/** How far the close shots are, the death is filmed from farther */
	double closeDistance = 100;

	// 2D on top: balloons, HUD, banners and the replay frame
	final Pane balloons = new Pane();
	final Label banner = new Label();
	final Label subBanner = new Label();
	final Label loading = new Label(LOADING_TEXT);
	/** How far the battle is simulated, while the loading is shown */
	final ProgressBar loadingBar = new ProgressBar(0);
	final Label roundLabel = new Label();
	/** The stage of the championship, over the loading and the versus */
	final Label stageLabel = new Label();
	String stageName = "";
	Importance stageImportance = Importance.REGULAR;
	final Label speedLabel = new Label();
	final Label viewLabel = new Label();
	final HBox hudTop = new HBox();
	final List<HudPlayer> hudPlayers = new ArrayList<HudPlayer>();
	final Rectangle letterboxTop = new Rectangle();
	final Rectangle letterboxBottom = new Rectangle();
	final HBox replayTag = new HBox(14);
	/** The card of the robot being presented */
	final StackPane showcaseLayer = new StackPane();
	final Region whiteFlash = new Region();

	// Playback
	BattleRecording recording;
	/** Whether the arena is in a window that is showing */
	private final ObservableValue<Boolean> onScreen = OnScreen.visible(this);
	double fieldWidth = 800;
	double fieldHeight = 600;
	final Map<Integer, RobotView> robots = new HashMap<Integer, RobotView>();
	final Map<Integer, Group> bullets = new HashMap<Integer, Group>();
	final Set<Integer> bulletsSeen = new HashSet<Integer>();
	final Set<Integer> bulletsExploded = new HashSet<Integer>();
	final Set<Integer> lowEnergyWarned = new HashSet<Integer>();
	final Map<Integer, Integer> roundWins = new HashMap<Integer, Integer>();
	Phase phase = Phase.LOADING;
	double phaseTime = 0;
	int round = 0;
	double turnPosition = 0;
	int lastTurnProcessed = -1;
	/** Index in SPEEDS, starts with the configured one */
	int speed;
	/** The stops of the fly by before its trip: where the camera stays for a while, looking at something */
	final FlyTour flyTour = new FlyTour();
	/** The animals that live around the field */
	Critters critters;
	boolean paused = false;
	double hitTension = 0;
	/** Animations of effects run slower in the replay */
	double effectRate = 1;

	// The death being replayed
	int deathTurn = -1;
	int replayTo;
	int fatalBullet = -1;
	int impactTurn = -1;
	boolean replayed = false;
	// The photos of the key moments of the battle, see takePhoto
	final List<BattlePhoto> photos = new ArrayList<BattlePhoto>();
	final List<PendingPhoto> pendingPhotos = new ArrayList<PendingPhoto>();
	boolean hitPhotoTaken = false;

	// Callouts and comments
	BattleCommentary commentary;
	final ArenaCommentary announcer = new ArenaCommentary(this);
	BattleCommentary.Headline headline;

	// The presentation of the robots
	int showcaseOrder = 0;
	boolean versus = false;
	Sound showcaseMusic;

	final AnimationTimer timer = new AnimationTimer() {
		private long last = -1;

		/** Advances the battle by the time since the last frame. */
		@Override
		public void handle(long now) {
			// Never backwards: a negative step would rewind the battle to turns that do not exist
			double deltaTime = this.last < 0 ? 0 : Math.max(0, Math.min(0.1, (now - this.last) / 1e9));
			this.last = now;
			BattleArena3D.this.update(deltaTime);
		}
	};

	/**
	 * @param fighters
	 *            the robots, to show their names, teams and logos
	 */
	/**
	 * The count of the presenters of the championship: the comments of this battle go on it, so that all of them are on the
	 * screen the same number of times in the championship.
	 */
	public void setPresenters(PresenterRoster roster) {
		this.announcer.setRoster(roster);
	}

	/** The count of the presenters, with the appearances of this battle. */
	public PresenterRoster getPresenters() {
		return this.announcer.roster();
	}

	/**
	 * Warns which stage of the championship this battle is, only when it is a
	 * semifinal or a final. Call it before the battle starts.
	 */
	public void setStage(String name, Importance importance) {
		this.stageName = name == null ? "" : name.toUpperCase();
		this.stageImportance = importance == null ? Importance.REGULAR : importance;
		boolean big = this.stageImportance != Importance.REGULAR;
		boolean shown = big && !this.stageName.isEmpty();
		this.stageLabel.setText("★ " + this.stageName + " ★");
		this.stageLabel.setVisible(shown);
		this.stageLabel.setManaged(shown);
		this.roundLabel.getStyleClass().remove("arena-round-big");
		if (big) {
			this.roundLabel.getStyleClass().add("arena-round-big");
		}
	}

	/** Creates the arena of a regular battle between the fighters. */
	public BattleArena3D(List<Opponent> fighters) {
		this(fighters, false);
	}

	/** Creates the arena of a battle between the fighters. The arena of the final is only for the match that decides the championship. */
	public BattleArena3D(List<Opponent> fighters, boolean championshipFinal) {
		this.fighters = fighters;
		this.speed = Math.max(0, java.util.Arrays.binarySearch(SPEEDS, Configuration.getBattleSpeed()));
		this.style = ArenaStyle.resolve(Configuration.getArena(), this.random, championshipFinal);
		this.audio.setSong(Configuration.isArenaMusic() ? this.style.song : Song.resolve(Configuration.getBattleMusic(), this.random));
		this.audio.setMusicLevel(Configuration.getMusicVolume() / 100.0);

		// The see-through layers last, the particles at the very end: a smoke puff
		// in front of the force field blends over it instead of hiding it
		this.world.getChildren().addAll(this.arena, this.robotLayer, this.bulletLayer, this.effects, this.fence, this.sunbeams, this.fireLayer);
		new ArenaBuilder(this).buildLights();
		new ArenaBuilder(this).buildArena();
		new ArenaBuilder(this).buildCamera();
		this.subScene = new ArenaBuilder(this).buildSubScene();
		new ArenaBuilder(this).buildOverlay();

		this.controls.installControls();
		// The pointer does not stay in front of the battle the audience watches
		IdleCursor.hideWhenIdle(this, Duration.seconds(2));
		this.hud.showBanner("", null);
		this.loading.getStyleClass().add("arena-loading");
		this.rounds.beginLoading();
		this.showcase.buildPreviews();

		// Runs only while on the screen: out of it, or in a window that was closed, it does not animate nor sound, and can be let go
		this.onScreen.addListener((observable, was, shown) -> {
			if (!shown) {
				this.timer.stop();
				this.audio.stop();
				this.stopShowcaseMusic();
			} else {
				this.timer.start();
				// The robots are presented while the battle is fought
				this.showcase.startPreview();
				if (this.recording != null && this.phase != Phase.FINISHED) {
					this.audio.start();
				}
			}
		});
	}

	/**
	 * Tells the colors a robot has, as the battle fought in the background reports them, so its model, which is presented while the
	 * battle loads, shows them as soon as they are known. Call it from the JavaFX thread.
	 *
	 * @param robotName
	 *            as robocode reports it, like "team.Robot 1.0"
	 */
	public void setRobotColors(String robotName, int body, int gun, int radar) {
		this.showcase.paint(robotName, body, gun, radar);
	}

	/**
	 * Shows how far the battle is simulated, in the loading: the bar and the percentage.
	 * Call it from the JavaFX thread.
	 *
	 * @param progress
	 *            from 0 to 1
	 */
	public void setLoadingProgress(double progress) {
		double done = Math.max(0, Math.min(1, progress));
		this.loadingBar.setProgress(done);
		this.loading.setText(LOADING_TEXT + "  " + Math.round(done * 100) + "%");
	}

	/**
	 * Starts showing the battle
	 *
	 * @param onFinished
	 *            called when the last round ends or is skipped
	 */
	public void play(BattleRecording recording, Runnable onFinished) {
		// The arena built while the battle loaded stays, with its tour, when the field is of the size it was built for
		boolean rebuild = this.recording != null || recording.getWidth() != this.fieldWidth || recording.getHeight() != this.fieldHeight;
		this.recording = recording;
		this.onFinished = onFinished;
		this.fieldWidth = recording.getWidth();
		this.fieldHeight = recording.getHeight();
		if (rebuild) {
			this.arena.getChildren().clear();
			new ArenaBuilder(this).buildArena();
			this.rounds.planTour();
		}
		this.rounds.endLoading();

		this.showcase.adopt(recording);
		this.hud.buildHudPlayers();
		this.loading.setVisible(false);
		this.loadingBar.setVisible(false);
		this.loadingBar.setManaged(false);

		Map<Integer, String> names = new HashMap<Integer, String>();
		for (BattleRecording.Robot robot : recording.getRobots()) {
			names.put(robot.getIndex(), this.robots.get(robot.getIndex()).displayName);
		}
		this.commentary = new BattleCommentary(names, this.random);

		this.startAudio();
		this.showcase.recorded();
	}

	/** Starts the sound of the battle, if the arena is on the screen: else it starts when the arena is shown. */
	void startAudio() {
		if (this.onScreen.getValue()) {
			this.audio.start();
		}
	}

	/** The fighter that drives the given robot of the recording, or null when it is not one of them. */
	Opponent opponentOf(BattleRecording.Robot robot) {
		String name = BattleControl.robotClassName(robot.getName());
		return this.fighters.stream().filter(other -> other.getFullName().equals(name)).findFirst().orElse(null);
	}

	// ------------------------------------------------------------------ scene

	/** A mesh view with the given material, visible from both sides. */
	MeshView meshView(TriangleMesh mesh, PhongMaterial material) {
		MeshView view = new MeshView(mesh);
		view.setMaterial(material);
		view.setCullFace(CullFace.NONE);
		return view;
	}

	/** What the loading says while the battle is simulated */
	static final String LOADING_TEXT = "PREPARANDO A BATALHA";
	/** The lava breathes between these tints of its texture */
	static final Color LAVA_DIM = Color.gray(0.72);
	static final Color LAVA_FULL = Color.WHITE;
	/** Units of the world one tile of the lava texture covers */
	static final double LAVA_TILE = 150;
	/**
	 * A surface of lava whose texture slides: its texture coordinates move every
	 * frame
	 */
	record Flow(TriangleMesh mesh, float[] base, double du, double dv) {
	}


	/**
	 * A flat quad with the texture repeating, not moving
	 *
	 * @param corners
	 *            four {x, y, z} in order around it
	 * @param tile
	 *            units of the world one tile of the texture covers
	 */
	MeshView tiledQuad(double[][] corners, PhongMaterial material, double tile) {
		TriangleMesh mesh = new TriangleMesh();
		for (double[] corner : corners) {
			mesh.getPoints().addAll((float) corner[0], (float) corner[1], (float) corner[2]);
		}
		float uLength = (float) (Math.sqrt(distance2(corners[0], corners[1])) / tile);
		float vLength = (float) (Math.sqrt(distance2(corners[0], corners[3])) / tile);
		mesh.getTexCoords().addAll(0, 0, uLength, 0, uLength, vLength, 0, vLength);
		mesh.getFaces().addAll(0, 0, 2, 2, 1, 1, 0, 0, 3, 3, 2, 2);
		MeshView view = new MeshView(mesh);
		view.setMaterial(material);
		view.setCullFace(CullFace.NONE);
		return view;
	}

	/**
	 * Robocode position to the world: the field is centered, north is +Z, up is
	 * -Y
	 */
	double worldX(double posX) {
		return posX - this.fieldWidth / 2;
	}

	/** The z coordinate of the arena for a y coordinate of the recording. */
	double worldZ(double posY) {
		return posY - this.fieldHeight / 2;
	}

	// ------------------------------------------------------------------- HUD

	/** Switches to the next camera view. */
	void cycleView() {
		this.controls.setView(ViewMode.values()[(this.viewMode.ordinal() + 1) % ViewMode.values().length]);
		Sfx.blip();
	}

	/**
	 * The sounds of the battle fade to silence
	 */
	public void fadeOutAudio(double seconds) {
		this.audio.fadeOut(seconds);
	}

	// ----------------------------------------------------------------- update

	private final ArenaTicker ticker = new ArenaTicker(this);

	/** Advances the arena by the time since the last frame. */
	private void update(double deltaTime) {
		this.ticker.update(deltaTime);
	}

	/**
	 * The photos of the key moments taken so far, in order
	 */
	public List<BattlePhoto> photos() {
		return List.copyOf(this.photos);
	}

	/** The turns of the current round of the recording. */
	List<Turn> turns() {
		return this.recording.getRounds().get(this.round);
	}

	/** Stops the music of the showcase, if it is playing. */
	void stopShowcaseMusic() {
		if (this.showcaseMusic != null) {
			this.showcaseMusic.stop();
			this.showcaseMusic = null;
		}
	}

	// ------------------------------------------------------------------ robot

	/** Robots catch fire below this energy */
	static final double BURN_ENERGY = 50;
	/** Where the hull burns, in the body coordinates: engine, side, turret */
	static final double[][] BURN_SPOTS = { { 0, -15, -11 }, { 8, -15, 3 }, { -5, -23, 1 } };

}
