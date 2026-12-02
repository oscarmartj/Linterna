# Linterna: shake-to-toggle flashlight for Android

*Linterna* is Spanish for *flashlight*. It is a small Android app (Java) that turns the phone's torch on and off with a button. You can also **shake the phone** to toggle it, even when the app is closed, because a foreground service keeps listening to the accelerometer.

I built it in February 2023 as a short assignment for the *Mobile Application Development* course at Universidad Politécnica de Madrid (UPM).

## Features

- Big on/off button that controls the camera torch through `CameraManager.setTorchMode`.
- **Shake detection** (`ShakeDetector`):
  - Computes the g-force from the accelerometer and fires when it is above 2.7 g.
  - Uses a 500 ms debounce, and resets the shake count after 3 s without shakes.
- **Foreground service** (`TorchService`) with a low-priority persistent notification. The service keeps shake-to-toggle working in the background.
- **Starts on boot** (`BootReceiver` on `BOOT_COMPLETED`).
- The torch state is saved in SharedPreferences and sent to the UI by broadcast, so the button always shows the real state.
- Custom launcher icon and button drawables.

## Tech stack

- Java 8, Android SDK (minSdk 26, targetSdk 32), Gradle
- Camera2 `CameraManager` (torch mode), `SensorManager` (accelerometer)
- `Service` + `startForeground`, `BroadcastReceiver`, notification channels

## Project structure

```
app/src/main/java/es/upm/etsiinf/dam/linterna/
├── MainActivity.java   # UI and on/off button
├── TorchService.java   # Foreground service: listens for shakes, toggles the torch
├── ShakeDetector.java  # Accelerometer → shake events (threshold + debounce)
└── BootReceiver.java   # Restarts the service after the device boots
```

## How to run

1. Open the project in Android Studio and let Gradle sync.
2. Run it on a **physical device** with a camera flash. Emulators have no torch.
3. Prebuilt APKs are not stored in the repository; when available, they are published on the [Releases](../../releases) page.

## Known limitations and next steps

- Android 14 needs a declared `foregroundServiceType` (and the matching permission) for the service; the app currently targets SDK 32, so this is needed before raising the target SDK.
- `TorchService` is not exported, the boot receiver starts it with `startForegroundService`, and the UI broadcasts are sent only to this app (`setPackage`). The dynamically registered receiver in `MainActivity` should also use `RECEIVER_NOT_EXPORTED` once the compile SDK is 33 or later.
- I would replace the static flag that the service polls with a bound service or a shared state holder, and remove the torch logic duplicated between the activity and the service.
