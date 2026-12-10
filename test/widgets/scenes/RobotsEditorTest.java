package widgets.scenes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import javax.imageio.ImageIO;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import model.Opponent;
import support.FxSupport;
import support.TestConfiguration;
import tournament.OpponentService;
import tournament.OpponentService.AuthorData;
import tournament.OpponentService.RobotData;
import utils.configuration.Configuration;
import utils.database.Database;

/**
 * The robots editor of the organizer follows the robots the teams save on the web, while it is open.
 */
class RobotsEditorTest {

	private RobotsEditor editor;
	private Stage window;
	private long robotId;

	@BeforeEach
	void oneRobotAndTheEditor() throws IOException {
		TestConfiguration.load(Configuration.RANDOM, "/nowhere");
		TestConfiguration.freshDatabase();
		this.robotId = OpponentService.save(0, robot("Grito antigo", png(40, 30))).getId();
		this.editor = FxSupport.run(() -> new RobotsEditor(() -> {
		}, () -> {
		}));
		this.window = FxSupport.show(this.editor);
	}

	@AfterEach
	void stopTheEditor() {
		FxSupport.runVoid(this.editor::stop);
		FxSupport.close(this.window);
	}

	@AfterAll
	static void closeTheDatabase() {
		Database.close();
	}

	private static byte[] png(int width, int height) throws IOException {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		ImageIO.write(new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB), "png", out);
		return out.toByteArray();
	}

	private static RobotData robot(String battleCry, byte[] logo) throws IOException {
		return new RobotData("alpha", "Corners", "alpha-login", "segredo", battleCry, 0, "class Robo {}", logo,
				RobotsEditorTest.class.getResourceAsStream("/fixtures/tone.mp3").readAllBytes(), new byte[] { 1, 2, 3 }, List.of(new AuthorData(0, "Ada Lovelace", "123456", "ada@time.org")));
	}

	/** What a team does on the web: saves its robot with a new battle cry and a new logo, and the program is told. */
	private void savedOnTheWeb() throws IOException {
		long author = OpponentService.all().get(0).getAuthors().get(0).getId();
		RobotData sent = robot("Grito novo", png(60, 50));
		OpponentService.save(this.robotId, new RobotData(sent.team(), sent.name(), sent.login(), "", sent.battleCry(), 0, sent.sourceCode(), sent.image(), null, null,
				List.of(new AuthorData(author, "Ada Lovelace", "123456", "ada@time.org"))));
		FxSupport.runVoid(() -> this.editor.robotSaved(this.robotId));
	}

	/** The field of the battle cry; on the JavaFX thread. */
	private TextField battleCryField() {
		return (TextField) this.editor.lookupAll(".text-field").stream().filter(node -> node instanceof TextField field && "Lema do time".equals(field.getPromptText())).findFirst().orElseThrow();
	}

	private String battleCry() {
		return FxSupport.run(() -> this.battleCryField().getText());
	}

	/** The width of the picture the form shows as the logo (the logo is fit to 88 pixels wide on the screen). */
	private double logoWidth() {
		return FxSupport.run(() -> this.editor.lookupAll("*").stream().filter(ImageView.class::isInstance).map(ImageView.class::cast).filter(view -> view.getFitWidth() == 88)
				.findFirst().map(view -> view.getImage() == null ? 0 : view.getImage().getWidth()).orElse(0.0));
	}

	private boolean says(String text) {
		return FxSupport.run(() -> this.editor.lookupAll("*").stream().filter(Label.class::isInstance).map(node -> ((Label) node).getText()).anyMatch(label -> label != null && label.contains(text)));
	}

	@Test
	void theRobotOnTheFormIsShownAgainWithWhatTheTeamSent() throws IOException {
		assertEquals("Grito antigo", this.battleCry());
		assertEquals(40, this.logoWidth());

		this.savedOnTheWeb();

		assertEquals("Grito novo", this.battleCry());
		assertEquals(60, this.logoWidth());
		assertTrue(this.says("A equipe acabou de atualizar este robô pela web"));
	}

	@Test
	void changesOfTheOrganizerAreKeptAndTheOrganizerIsWarned() throws IOException {
		FxSupport.runVoid(() -> this.battleCryField().setText("Grito do organizador"));

		this.savedOnTheWeb();

		assertEquals("Grito do organizador", this.battleCry());
		assertTrue(this.says("salvar agora desfaz o que a equipe enviou"));
		Opponent saved = OpponentService.all().get(0);
		assertEquals("Grito novo", saved.getBattleCry());
	}
}
