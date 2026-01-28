# Java Multi-threading & GUI Implementation

A demonstration of concurrent programming in Java using the Swing framework to manage multiple background tasks simultaneously without blocking the User Interface.

## Technical Highlights
- **Concurrency & Multithreading:** Implementation of independent worker threads to handle simultaneous progress updates.
- **EDT (Event Dispatch Thread) Management:** Utilization of `SwingUtilities.invokeLater` to ensure thread-safe UI updates, following Java's single-thread model for GUI.
- **Resource Management:** Proper handling of thread interruption and lifecycle to prevent memory leaks and background "zombie" processes.
- **Responsive UI:** Decoupling long-running tasks from the main execution thread to maintain application responsiveness.

## Built With
- **Language:** Java 8+
- **Library:** Java Swing (GUI)
- **Concurrency Model:** Runnable Interface & Thread Management
