package com.cyberraptors.raptorssim;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Separator;
import javafx.scene.control.Slider;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public final class RaptorsSimApp extends Application {
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setTop(buildTopBar());

        VBox workspace = buildWorkspace();
        StackPane field = buildFieldViewport();
        VBox inspector = buildInspector();

        SplitPane horizontal = new SplitPane(workspace, field, inspector);
        horizontal.setDividerPositions(0.16, 0.82);

        VBox timeline = buildTimeline();
        SplitPane vertical = new SplitPane(horizontal, timeline);
        vertical.setDividerPositions(0.76);
        vertical.setOrientation(javafx.geometry.Orientation.VERTICAL);

        root.setCenter(vertical);

        Scene scene = new Scene(root, 1280, 720);
        scene.getStylesheets().add(RaptorsSimApp.class.getResource("/styles.css").toExternalForm());
        stage.setTitle("Raptors Sim — Cyber Raptors");
        stage.setScene(scene);
        stage.show();
    }

    private HBox buildTopBar() {
        HBox bar = new HBox(12);
        bar.getStyleClass().add("top-bar");
        bar.setPadding(new Insets(10));

        Label brand = new Label("◉ RAPTORS SIM");
        brand.getStyleClass().add("brand");
        Button project = new Button("Project  ▾");
        Button field = new Button("Field: BioBuzz  ▾");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Button play = new Button("▶  Play Simulation");
        play.getStyleClass().add("primary");
        Button export = new Button("⇧  Export Code");

        bar.getChildren().addAll(brand, project, field, spacer, play, export);
        return bar;
    }

    private VBox buildWorkspace() {
        VBox pane = new VBox(6);
        pane.getStyleClass().add("panel");
        pane.setPadding(new Insets(10));
        Label title = new Label("Workspace");
        title.getStyleClass().add("panel-title");

        ListView<String> items = new ListView<>();
        items.getItems().addAll("Field", "Drive", "Intake", "Robot", "Parts", "Lift", "Path", "Timeline", "Code");
        VBox.setVgrow(items, Priority.ALWAYS);
        pane.getChildren().addAll(title, new Separator(), items);
        return pane;
    }

    private StackPane buildFieldViewport() {
        StackPane viewport = new StackPane();
        viewport.getStyleClass().add("viewport");

        Label field = new Label("BIOBUZZ FIELD\n\n3D viewport ready");
        field.getStyleClass().add("field-label");

        Label cube = new Label("TOP\n FRONT   RIGHT\n   ISO");
        cube.getStyleClass().add("view-cube");
        StackPane.setAlignment(cube, javafx.geometry.Pos.TOP_RIGHT);
        StackPane.setMargin(cube, new Insets(12));

        viewport.getChildren().addAll(field, cube);
        return viewport;
    }

    private VBox buildInspector() {
        VBox pane = new VBox(12);
        pane.getStyleClass().add("panel");
        pane.setPadding(new Insets(10));
        Label title = new Label("Inspector");
        title.getStyleClass().add("panel-title");

        Label selected = new Label("Intake motor");
        selected.getStyleClass().add("selected-object");
        Label power = new Label("Power");
        Slider powerSlider = new Slider(0, 100, 100);
        Label start = new Label("Start time");
        Slider startSlider = new Slider(0, 10, 0);

        pane.getChildren().addAll(title, new Separator(), selected, power, powerSlider, start, startSlider);
        return pane;
    }

    private VBox buildTimeline() {
        VBox pane = new VBox(8);
        pane.getStyleClass().add("timeline");
        pane.setPadding(new Insets(10));
        Label title = new Label("Timeline");
        title.getStyleClass().add("panel-title");

        HBox ruler = new HBox();
        ruler.getChildren().add(new Label("0:00       1:00       2:00       3:00       4:00       5:00       6:00       7:00"));
        HBox playhead = new HBox(new Label("▾"));
        playhead.getStyleClass().add("playhead");

        VBox tracks = new VBox(8);
        for (String trackName : new String[]{"Drive", "Intake", "Lift"}) {
            HBox track = new HBox();
            track.getStyleClass().add("track");
            track.getChildren().add(new Label(trackName));
            tracks.getChildren().add(track);
        }

        pane.getChildren().addAll(title, ruler, playhead, tracks);
        return pane;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
