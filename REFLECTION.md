# Reflection: DataStore vs ViewModel

**ViewModel** and **DataStore** serve fundamentally different roles in Android architecture, and understanding when to use each is critical.

A **ViewModel** is a lifecycle-aware component that holds and manages UI-related state in memory. It survives configuration changes like screen rotations, so the UI does not lose its current data when the Activity is recreated. However, ViewModel data is **transient** - when the user kills the app or the system reclaims resources, everything in the ViewModel is lost. Use a ViewModel when you need reactive state that drives the UI during a single app session, such as the current list filter toggle or a search query.

**DataStore** (specifically Preferences DataStore) provides **persistent** key-value storage on disk. Data written to DataStore survives app restarts, process death, and device reboots. Use DataStore when you need to remember user preferences or small pieces of data across sessions - in this project, the set of favorite recipe IDs.

In our Recipe App the two work together: the ViewModel exposes a `StateFlow` that Compose observes for instant UI updates, while DataStore acts as the long-term storage backing that Flow. On app launch the ViewModel reads from DataStore; on every favorite toggle it writes back. This separation keeps the UI fast and the data durable.
