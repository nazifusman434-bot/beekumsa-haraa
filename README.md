## Beekumsa Har'aa, Milkaa'ina Borii

An Afaan Oromo Android learning app with short daily lessons, introductory Islamic knowledge, and reading recommendations.

## What is in this first version?

- **Mana** – a welcome screen and a featured daily lesson.
- **Barnoota** – short lessons about faith, good character, and learning.
- **Kitaabota** – reading recommendations to explore further.
- **Guyyaa** – practical reminders and a daily habit.

The app's sample content is in Afaan Oromo and is included in the app, so it works without an internet connection. The reading list contains recommendations, not full book downloads. For religious study, use reliable translations and ask a knowledgeable teacher when you need an explanation.

## Build and run it (beginner steps)

1. Install **Android Studio** and let its setup wizard install the Android SDK.
2. Open Android Studio and choose **Open**. Select the folder containing this README.
3. Allow Android Studio to sync the Gradle project and install any requested Android SDK platform.
4. To run on a phone, enable **Developer options** and **USB debugging**, connect it by USB, and approve the computer. Alternatively, create an Android Virtual Device from **Tools → Device Manager**.
5. Select the phone or emulator in the device selector, then click the green **Run ▶** button. Android Studio will build and install the app.

If Android Studio asks to upgrade Gradle or Android Gradle Plugin, first try the versions already declared in the project; upgrade only if your installed Android Studio requires it.

## Project map

- `app/src/main/java/com/beekumsaharaa/app/MainActivity.kt` – the screen layout, navigation, and sample content.
- `app/src/main/AndroidManifest.xml` – Android app metadata and launch activity.
- `app/build.gradle.kts` – app dependencies and Android build settings.
- `build.gradle.kts` and `settings.gradle.kts` – Gradle project configuration.

To change the sample lessons, edit the `lessons`, `books`, or `dailyTips` lists near the top of `MainActivity.kt`. Keep the wording clear and verify religious explanations with trusted sources before publishing them.
