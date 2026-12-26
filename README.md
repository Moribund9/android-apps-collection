# Android Apps Collection

A small collection of two independent Android applications built as separate Gradle projects.

## Included apps

### Order App

Path: `order-app/`

A restaurant ordering demo with restaurant selection, menu browsing, and order screens.

- Application ID: `com.moribund9.order`
- Java 8 source compatibility
- Android Gradle Plugin 8.1.3
- Gradle 8.0
- Compile SDK 33

### Shopping App

Path: `shopping-app/`

A shopping demo with product browsing and a shopping cart flow.

- Application ID: `com.moribund9.shopping`
- Java 8 source compatibility
- Android Gradle Plugin 8.1.3
- Gradle 8.0
- Compile SDK 33

## Build and run

Open either `order-app/` or `shopping-app/` as an independent project in Android Studio. Do not open the repository root as a single Gradle project because the two apps intentionally keep separate Gradle settings and wrappers.

From a terminal:

```bash
cd order-app
./gradlew assembleDebug
```

```bash
cd shopping-app
./gradlew assembleDebug
```

On Windows, use `gradlew.bat`.

The generated APK is written under the selected app's `app/build/` directory. Build outputs, IDE metadata, and machine-specific SDK settings are ignored by Git.

## Repository layout

```text
android-apps-collection/
├─ order-app/       independent Android Studio project
├─ shopping-app/    independent Android Studio project
├─ README.md
└─ .gitignore
```

## Current scope

These are local UI and interaction demos. They do not include a production backend, payment processing, remote authentication, or persistent online data storage.

## Screenshots

Add screenshots under `docs/screenshots/` before publishing if you want the repository to serve as a portfolio item.

## License

Choose and add a license before making the repository public.
