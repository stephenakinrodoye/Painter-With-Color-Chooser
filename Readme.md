Overview

Simple JavaFX paint app with an integrated RGBA Color Chooser.
Pick a color (sliders + live preview), update the swatch, and paint on the Canvas.

Requirements

Java 17+

Maven 3.8+

Internet access (to fetch JavaFX artifacts)

Run
mvn -q -DskipTests javafx:run
 # Maven + JavaFX plugin config

How it works

Click Choose Color → opens the Color Chooser dialog.

Press OK → sets brushColor and updates the swatch.

Drag mouse on canvas to paint; use Brush Size slider to change stroke size.

Clear resets the canvas to white.

Troubleshooting

If the IDE shows pom errors, reimport Maven: Maven → Reload Project.

Ensure Java 17 is selected as the project SDK.

Run from terminal to verify: mvn -q -DskipTests javafx:run.