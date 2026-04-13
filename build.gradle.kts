plugins {
    id("com.android.application") version "8.13.2" apply false
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
    id("com.google.gms.google-services") version "4.4.1" apply false
}

allprojects {
    tasks.register("sync") {
        group = "ide"
        description = "Dummy sync task to prevent 'task not found' errors"
        doLast {
            println("Gradle sync is an IDE action. Use the 'Sync Project with Gradle Files' button in Android Studio.")
        }
    }
}
