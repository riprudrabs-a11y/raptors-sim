# AGENTS.md — Raptors Sim

## Mission
Build a fast, local-first desktop application for the Cyber Raptors FTC team that:

- imports and displays robot CAD assemblies
- identifies and animates moving robot parts
- provides a simulation of FTC fields, starting with FTC 2025–2026 DECODE/BioBuzz
- lets users draw autonomous paths and attach timed actions
- previews paths in a 3D field and exports FTC-compatible Java autonomous code
- supports exporting/importing projects for easy student sharing

## Repository goal
`raptors-sim` is the simulator application. The future visual CAD application should be a separate repository.

## Product language and stack
- Primary language: Java
- Desktop UI: JavaFX
- Build: Gradle
- 3D: JavaFX 3D initially, with a renderer replacement/extension path kept open
- Java compatibility: Java 21 or newer
- FTC export: Java, compatible with the FTC SDK shape and conventions

## Near-term MVP
1. Launchable JavaFX desktop window.
2. Dark Cyber Raptors red theme based on the supplied mockup.
3. Field workspace, parts/robot panel, inspector, and bottom timeline.
4. A basic 144-inch FTC-style field plane and robot mesh placeholder.
5. Orbit, pan, zoom, fit/reset, and view controls.
6. Path drawing and timeline keyframe editing.
7. Physics-light piece and robot motion preview.
8. Export generated Java skeleton code.

## Architecture principles
- Keep UI, domain models, import/export, 3D rendering, and code generation separable.
- Prefer small immutable domain records.
- Never tie FTC export generation directly to JavaFX controls.
- Use metric/field units consistently: choose inches internally and convert only at boundaries.
- Add tests for geometry, timeline, and code generation.
- Keep startup and scene changes responsive; avoid blocking the JavaFX UI thread.

## Package layout
- `app` — startup and application lifecycle
- `ui` — JavaFX views and controls
- `model` — field, robot, part, path, action, and timeline models
- `importer` — CAD and project import
- `simulation` — animation and physics integration
- `exporter` — Java FTC autonomous code generation
- `util` — shared utilities

## Design
- Driver Hub-inspired dark charcoal/red color palette.
- Resizable workspace, inspector, and timeline regions.
- 3D viewport remains the dominant pane.
- Maintain keyboard accessibility and visible focus states.
- Desktop-first, no cloud dependency required.

## Conventions
- Java 21; 4-space indentation; descriptive names.
- Use Maven/Gradle wrapper so contributors do not need a global Gradle installation.
- Commit working, buildable increments.
- Use `AGENTS.md` as the persistent project handoff file and update it after every implementation step.

## Current status
- Repository initialized.
- README exists.
- Implementation in progress: JavaFX MVP scaffold and project structure.

## Next implementation steps
1. Add Gradle wrapper and JavaFX configuration.
2. Add test and application entry points.
3. Build the mockup layout as real resizable JavaFX panes.
4. Implement an orthographic/perspective field scene and navigation controls.
5. Implement Robot, Part, Path, and Timeline domain models.
6. Import an initial robot assembly and mark moving parts.
7. Add FTC Java export.

## Definition of MVP complete
- A user can launch the app.
- Change to a field and robot view.
- Import a robot/assembly placeholder.
- Draw a path.
- Add/start actions on a timeline.
- Play an animated simulation.
- Export Java code that can be placed into an FTC project.
