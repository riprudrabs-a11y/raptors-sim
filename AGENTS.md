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
1. Launchable JavaFX desktop window with a dashboard and simulator workspace.
2. Dark Cyber Raptors red theme consistent across both screens.
3. Dashboard with welcome/update carousel, a Top 50 teams table, and a separate unofficial best-scores table.
4. Simulator workspace with field, robot/parts panel, inspector, and bottom timeline.
5. A basic 144-inch FTC-style field plane and robot mesh placeholder.
6. Orbit, pan, zoom, fit/reset, and view controls.
7. Path drawing and timeline keyframe editing.
8. Physics-light piece and robot motion preview.
9. Export generated Java skeleton code.

## Product navigation and dashboard
- The primary left navigation is a compact, icon-first rail that expands smoothly on hover to show labels; it must also be keyboard-focusable and have a usable pinned/expanded state.
- Keep these destinations in this order: Dashboard, Simulator, Robot, Devices, Paths, Timeline, and Code. Put project selection and app settings in the top bar or a secondary menu rather than crowding the primary navigation.
- Keep the primary navigation consistent across screens and let users resize its expanded width; its compact icon-rail and hover-to-expand behavior should remain available.
- Dashboard is the default landing screen. Its welcome card can cycle through team updates and upcoming-match reminders, with manual next/previous controls and an indication of the active slide.
- Show the Top 50 Teams leaderboard and Unofficial Best Scores beside one another when space allows. Tables should remain usable at narrower window sizes by resizing or stacking.
- Treat all scores as unofficial unless connected to a trustworthy, clearly identified source. Use sample/demo data only when labeled as such; do not present invented standings as verified FTC results.
- Keep a separate, resizable Connected Devices panel on the right, visible from the dashboard and available from the Devices destination. It shows connection status and configured devices, with an add button at the bottom.
- Add Device form order: device name, FTC hub/port, component type, then component-specific settings. Reveal the relevant settings when the component type changes; support Motor, Servo, and Sensor as the initial component types. A checkmark confirms/saves the configured device.
- Motor settings should include model, speed/torque gearing preset, and encoder configuration. Servo and sensor forms should expose only settings applicable to that device type.
- Device configuration is initially descriptive/local project data; do not imply that selecting a port establishes a physical connection unless hardware discovery and connection support are implemented.

## Robot page and CAD setup
- The Robot destination uses the shared app frame and navigation. Keep the main page intentionally simple before a robot is loaded: center two prominent actions, `Open CAD Bot File` and `Open Configured CAD Bot`.
- Style both actions with the red accent and a thin dark outline. On hover or keyboard focus, brighten the outline to white and subtly enlarge the button; preserve a visible focus treatment and avoid layout shifts.
- After a CAD robot is opened, provide two tabs: `Motion Mapping` and `AI Part Recognition`.
- Motion Mapping is where users select CAD parts, mark which parts move, and identify the role/type of each moving part so it can be configured for simulation.
- AI Part Recognition uses the user's Motion Mapping selections to help associate CAD geometry with robot components and make those relationships understandable to the rest of the app. Keep AI assistance reviewable and user-confirmed; it must not silently overwrite mappings.
- If no AI service/model is configured, keep Motion Mapping usable and explain that AI recognition is unavailable rather than blocking robot setup.
- Keep the Robot page's surrounding navigation and Connected Devices panel consistent with the dashboard; allow the navigation/sidebar widths to be adjusted without changing page-specific navigation items.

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
- Dashboard and simulator should share a consistent visual language and application frame.
- Resizable navigation, Connected Devices panel, workspace, inspector, and timeline regions where practical.
- 3D viewport remains the dominant pane.
- Maintain keyboard accessibility and visible focus states.
- Desktop-first, no cloud dependency required.
- Use the committed dashboard and simulator mockups in `Generated Images/` as visual references when present; keep JavaFX layouts responsive rather than copying screenshot dimensions literally.

## Conventions
- Java 21; 4-space indentation; descriptive names.
- Use Maven/Gradle wrapper so contributors do not need a global Gradle installation.
- Commit working, buildable increments.
- Use `AGENTS.md` as the persistent project handoff file and update it after every implementation step.

## Current status
- Repository initialized with Gradle/JavaFX configuration, a JavaFX application shell, and dark red stylesheet.
- The current application is an early scaffold: workspace panes are placeholders, not a functional simulator or dashboard.
- Dashboard and simulator mockups define the intended visual direction; dashboard, device configuration, and Robot page requirements are recorded above.

## Next implementation steps
1. Make the Gradle/JavaFX application launch reliably and add a Gradle wrapper if one is not present.
2. Implement the shared app frame, icon-first hover-expand navigation, dashboard, and simulator screen switching.
3. Build the dashboard tables, clearly labeled demo/unofficial data, carousel, and Connected Devices panel.
4. Implement Add Device form behavior and typed device configuration models.
5. Implement the Robot page entry actions, CAD loading, and the Motion Mapping / AI Part Recognition workflow.
6. Build the simulator layout as real resizable JavaFX panes.
7. Implement an orthographic/perspective field scene and navigation controls.
8. Implement Robot, Part, Path, and Timeline domain models.
9. Import an initial robot assembly and mark moving parts.
10. Add FTC Java export.

## Definition of MVP complete
- A user can launch the app.
- Change to a field and robot view.
- Import a robot/assembly placeholder.
- Draw a path.
- Add/start actions on a timeline.
- Play an animated simulation.
- Export Java code that can be placed into an FTC project.
