package widgets.scenes;

import java.util.List;
import java.util.function.BiConsumer;

import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import model.Opponent;
import tournament.OpponentService;

/**
 * This program is licensed under GPLv3 see the README file for more information
 *
 * The list of the registered robots of the robots editor, by their full names. It reads the robots again either telling the
 * editor which robot is selected, or quietly, keeping the robot the editor shows.
 *
 * @author André Furlan - ensismoebius@gmail.com
 */
final class RobotList extends ListView<Opponent> {

	/** True while the list is read again quietly: the editor is not told about the selection */
	private boolean quiet;

	/**
	 * @param onSelect
	 *            told the robot that was selected before and the one selected now, when the organizer or the editor
	 *            selects one
	 */
	RobotList(BiConsumer<Opponent, Opponent> onSelect) {
		super();
		this.setPrefWidth(220);
		this.setCellFactory(list -> new ListCell<Opponent>() {
			@Override
			protected void updateItem(Opponent robot, boolean empty) {
				super.updateItem(robot, empty);
				setText(empty || robot == null ? null : robot.getFullName());
			}
		});
		this.getSelectionModel().selectedItemProperty().addListener((observable, previous, selected) -> {
			if (selected != null && !this.quiet) {
				onSelect.accept(previous, selected);
			}
		});
	}

	/** The robots of the database, read again. */
	List<Opponent> reload() {
		List<Opponent> all = OpponentService.all();
		this.getItems().setAll(all);
		return all;
	}

	/** Reads the robots again keeping the one that is selected, without telling the editor. */
	void reloadQuietly() {
		Opponent selected = this.getSelectionModel().getSelectedItem();
		this.quiet = true;
		try {
			List<Opponent> all = this.reload();
			if (selected != null) {
				all.stream().filter(robot -> robot.getId() == selected.getId()).findFirst().ifPresent(robot -> this.getSelectionModel().select(robot));
			}
		} finally {
			this.quiet = false;
		}
	}
}
