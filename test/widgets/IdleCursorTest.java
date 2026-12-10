package widgets;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import javafx.scene.Cursor;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import support.FxSupport;

class IdleCursorTest {

	private static MouseEvent moved() {
		return new MouseEvent(MouseEvent.MOUSE_MOVED, 10, 10, 10, 10, MouseButton.NONE, 0, false, false, false, false, false, false, false, false, false, false, null);
	}

	@Test
	void thePointerHidesWhenStillAndShowsWhenItMoves() {
		StackPane screen = FxSupport.run(StackPane::new);
		FxSupport.runVoid(() -> IdleCursor.hideWhenIdle(screen, Duration.millis(200)));

		// Hidden even if it never moves after the screen appears
		FxSupport.sleep(500);
		assertEquals(Cursor.NONE, FxSupport.run(screen::getCursor));

		FxSupport.runVoid(() -> screen.fireEvent(moved()));
		assertEquals(Cursor.DEFAULT, FxSupport.run(screen::getCursor));

		FxSupport.sleep(500);
		assertEquals(Cursor.NONE, FxSupport.run(screen::getCursor));
	}
}
