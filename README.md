# Beekumsa Har'aa, Milkaa'ina Borii

App Androidii salphaa Afaan Oromootiin barnoota, beekumsa Islaamaa, kitaabota fi hojii guyyaa guyyaa walitti qabu.

## App kana maal keessatti argita?

- Fuula jalqabaa fi barnoota guyyaa.
- Barnoota bu'uuraa Afaan Oromootiin.
- Fakkeenyota kitaabota barnootaa.
- Tarree hojii guyyaa; hojii xumurte mallatteessuu dandeessa.
- Fuula afur gidduutti jijjiiruu: Mana, Barnoota, Kitaabota fi Guyyaa.

> Kun jalqaba app kanaati. Barreeffamoonni kitaabota fakkeenyaaf qofa; kitaabota guutuu miti. Odeeffannoo amantii bal'aa argachuuf barsiisaa amanamaa mariisisuu.

## Waan si barbaachisu

1. Kompiitara irratti **Android Studio** (stable) buufadhu: <https://developer.android.com/studio>.
2. Android Studio jalqabi; Android SDK (API 35) fi emulator buufachuuf yaada isa hordofi.
3. **JDK 17** fayyadami. Android Studio yeroo baay'ee JDK of keessaa qaba.

## Android Studio keessatti ijaari fi hojjechiisi

1. Pirojektii kana kompiitara keetti buufadhu ykn clone godhi.
2. Android Studio bani; **File > Open** filadhu.
3. Galmee pirojektii kanaa keessaa `settings.gradle.kts` jiru filadhu.
4. Android Studio yeroo jalqabaatiif Gradle fi kitaabota pirojektii buufata. Xumuruuf eegi; yoo gaaffii SDK dhiyeesse, API 35 install godhi.
5. **Device Manager** keessaa emulator haaraa uumi (fakkeenyaaf Pixel), achiis **Start** godhi. Yookaan bilbila Androidii USB debugging banuun walqunnamsiisi.
6. Toolbar keessaa meeshaa sana filadhu; button magariisa **Run ▶** cuqaasi.

## Ijaaruu karaa terminal

JDK 17 fi Android SDK erga qopheessitee booda, galmee pirojektii kana keessatti:

```bash
./gradlew :app:assembleDebug
```

APK'n `app/build/outputs/apk/debug/app-debug.apk` keessatti uumama. Bilbila/emulator irratti fe'uuf:

```bash
./gradlew :app:installDebug
```

## Akkaataa pirojektiin qindaa'e

- `app/src/main/java/org/beekumsaharaa/app/MainActivity.kt` — fuula appii fi qabiyyee Afaan Oromoo.
- `app/src/main/AndroidManifest.xml` — maqaa appii fi fuula jalqabaa.
- `app/build.gradle.kts` — Android SDK fi Compose.

Jijjiirama jalqabaa gaarii: jechoota barnootaa `MainActivity.kt` keessa jiran gara barreeffama mataa keetti jijjiiri; achiis **Run ▶** irra deebi'i.
