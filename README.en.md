# Weather NextGen

[Русский](README.md) · **English**

An Android service that shows the current weather in the **iGO** navigator (Primo, NextGen, Pioneer AVIC and other builds) through a compatible skin.

The service regularly gets the weather where you are and writes it into the iGO profile. If the skin passes the coordinates of the route destination, the weather there is written too.

**Latest version: [2.1.3](https://github.com/Neoss75/WeatherNextGen/releases/tag/v2.1.3)** — download [WeatherNextGen-2.1.3.apk](https://github.com/Neoss75/WeatherNextGen/releases/download/v2.1.3/WeatherNextGen-2.1.3.apk) · [all versions](https://github.com/Neoss75/WeatherNextGen/releases)

## Screenshots

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/main.png" width="200" alt="Main screen: weather, cards and details"><br>Weather</td>
    <td align="center"><img src="docs/screenshots/start.png" width="200" alt="Main screen before the service starts"><br>Before start</td>
    <td align="center"><img src="docs/screenshots/settings.png" width="200" alt="Settings: the iGO folder and the system folder picker"><br>Settings</td>
    <td align="center"><img src="docs/screenshots/help.png" width="200" alt="Help"><br>Help</td>
  </tr>
</table>

The screenshots show the Russian interface; the app is also in English.

## Features

- **Weather from [Open-Meteo](https://open-meteo.com):** free, no sign-up or API key, over HTTPS.
- **Weather at the destination:** read from `coordinates_fin.txt`, written to `weather_fin.txt`.
- **Writes to profile 01 or to all profiles 01–04.**
- **Units:** metric (°C, m/s) or imperial (°F, mph).
- **Update period** from 10 minutes to 3 hours.
- **Second icon “Weather service”:** starts the service and the navigator with one tap.
- **Optional:** a sound after every update and stopping the service when the screen turns off.
- **Modern screen:** Material 3; the background and the animated picture follow the weather (rain, snow, stars, clouds, thunderstorm); cards for humidity, pressure and wind. A separate layout for landscape head unit screens.
- **Details on the main screen:** coordinates with accuracy, the chosen navigator and the folder the weather is written to.
- **In-app help:** what the service does, how to set it up, the files for the skin and what to do when something goes wrong.
- **Head units without the system folder picker:** on Android 10 and older the app finds iGO folders on the internal storage, memory cards and USB drives by itself, or takes a typed path. The settings show whether the device has the picker.
- **Interface languages:** Russian and English. The weather description follows the system language.

## Requirements

- **Android 5.0 or newer.** Works on old car head units and on modern phones.
- **Location access,** to know where you are.
- **Internet.**
- **An iGO skin that shows the weather** from `weather.txt`.

## Installation and setup

1. Download the latest APK from the [releases page](https://github.com/Neoss75/WeatherNextGen/releases/latest) and install it.
2. Open **Settings → iGO folder** and choose the navigator folder — the one that holds the `save` folder, for example `iGO_avic` on the memory card.
   On head units without the system folder picker (Android 10 and older) the app asks for storage access and lists the iGO folders it found; you can also type the path, for example `/storage/sdcard1/iGO`. Whether the device has the picker is shown in the settings under **“System folder picker”**.
3. To start the navigator together with the service, turn on **“Launch iGO”** and choose the package of your iGO build.
4. Tap **“Start service”** and allow access to the location and notifications.

While the service runs, a notification with the current weather stays in the notification shade. Without it Android 8 and newer stops background services.

## Files for the skin

All files are in `save/profiles/NN/userlists/`, **UTF-16** encoded.

| File | Written by | Format | Example |
|---|---|---|---|
| `weather.txt` | service | `temperature;icon.svg;description;id` | `-3°C;13n.svg;Snow;601` |
| `coordinates_fin.txt` | skin | `latitude;longitude` (`0;0` — no route) | `55.7558;37.6173` |
| `weather_fin.txt` | service | `temperature;icon.svg;place` | `4°C;04n.svg;Moscow, RU` |

Icon names (`01d` … `50n`) and weather codes (`id`) match [OpenWeatherMap](https://openweathermap.org/weather-conditions), so skins made for 1.x keep working unchanged.

When the service stops, both weather files are cleared so the skin does not show stale data.

## Building

You need JDK 17 and the Android SDK (platform 35).

```bash
./gradlew assembleDebug
```

```bash
./gradlew testDebugUnitTest lintDebug
```

The APK appears in `app/build/outputs/apk/debug/`. For a release build, set your own signing config in `app/build.gradle.kts`.

## What's new in 2.1.3

- **A new update interval takes effect at once,** not after the previous wait ends.
- **Changing the iGO folder on the fly:** the weather in the old folder is cleared, so the previous navigator does not show stale data. If the folder is changed while the weather is downloading, the result does not end up in the old folder.
- **Turning off writing to all profiles** clears profiles 02–04, while profile 01 keeps its weather even if the next update fails.
- Clearing the files no longer creates empty `userlists` folders.

## What's new in 2.1.2

- **Changing the units or writing to all profiles takes effect at once:** the current and destination weather are rewritten without waiting for the next update or a new route.
- **Clearing the files when the service stops** can no longer wipe fresh weather if the service is started again right away.
- **English interface:** the menu item is called “Help” instead of “About”.

## What's new in 2.1.1

- **Fixed a crash when choosing the iGO folder** on head units without the system folder picker.
- **Choosing the folder without the system picker:** on Android 10 and older — a list of the iGO folders found (internal storage, memory cards, USB drives) or a typed path. On Android 11 and newer the app explains why no folder can be chosen.
- **“System folder picker” in the settings,** right below the iGO folder: whether this device has the picker.
- **A full help screen** instead of the short dialog: features, first setup, the iGO folder, starting with the navigator, weather settings, files for the skin and troubleshooting. It opens from the menu, from the settings and from the folder picker item.

## What's new in 2.1

- **New main screen:** Material 3, a gradient background for the current weather, an animated weather picture and weather across the whole screen (rain, snow, stars, clouds, fog, thunderstorm).
- **Cards** for humidity, pressure and wind; the wind arrow shows where it blows.
- **Details card:** coordinates, the chosen navigator and the folder the weather is written to.
- **One button** to start or stop the service, and pull down to refresh.
- **Landscape layout** for head units: the weather and the button on the left, the details on the right.
- **Animations work even when the system animations are off;** they can be turned off in the settings.

## What's new in 2.0

Version 2.0 is rewritten in Kotlin for modern Android:

- **Weather source:** Open-Meteo instead of the closed Weather Underground and OpenWeatherMap.
- **Access to the iGO folder:** through the system folder picker, so writing works on Android 10+ too.
- **Fixed:** crashes without internet, memory and file leaks, mixed-up units.
- **No longer supported:** stopping the service after iGO closes (modern Android does not let apps track this), Kelvin units, and translations other than Russian and English.

Version 2.0 is signed with a different key than 1.x, so it cannot be installed over it: uninstall 1.x and install 2.0. The settings have to be set again.

## Data source

Weather data: [Open-Meteo.com](https://open-meteo.com), licensed under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).

## License

The code is under the [MIT](LICENSE) license. The weather data the app gets from Open-Meteo stays under CC BY 4.0.
