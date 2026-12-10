package widgets;

import javafx.animation.PauseTransition;
import javafx.event.EventHandler;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.util.Duration;

/**
 * This program is licensed under GPLv3 see the README file for more information
 *
 * Hides the mouse pointer when it stays still over a screen, so it does not stand in front of what the audience watches.
 * Moving the mouse shows it again.
 *
 * @author André Furlan - ensismoebius@gmail.com
 */
public final class IdleCursor {

	/** Only static methods: this class is not instantiated. */
	private IdleCursor() {
	}

	/**
	 * Hides the pointer over the node after it stays still for the given time, also when it never moves after the node
	 * appears.
	 *
	 * @return the timer, so it can be checked or stopped
	 */
	public static PauseTransition hideWhenIdle(Node node, Duration idle) {
		PauseTransition timer = new PauseTransition(idle);
		timer.setOnFinished(event -> node.setCursor(Cursor.NONE));
		EventHandler<MouseEvent> moved = event -> {
			node.setCursor(Cursor.DEFAULT);
			timer.playFromStart();
		};
		node.addEventFilter(MouseEvent.MOUSE_MOVED, moved);
		node.addEventFilter(MouseEvent.MOUSE_DRAGGED, moved);
		node.addEventFilter(MouseEvent.MOUSE_PRESSED, moved);
		timer.play();
		return timer;
	}
}
