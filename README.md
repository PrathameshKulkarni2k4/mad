# MAD Lab — Mobile Application Development
**B.Tech CSE | Textile and Engineering Institute, Ichalkaranji**

---

## ⚡ Quick Setup Checklist (Do This Once)

### Android (E01–E09)
| Step | What to do |
|------|-----------|
| 1 | Install **Java JDK 17** → [oracle.com/java](https://www.oracle.com/java) |
| 2 | Set `JAVA_HOME = C:\Program Files\Java\jdk-17` and add `;%JAVA_HOME%\bin` to PATH |
| 3 | Install **Android Studio** → [developer.android.com/studio](https://developer.android.com/studio) |
| 4 | First launch: complete SDK Setup Wizard (downloads ~1–2 GB) |
| 5 | Create AVD: Tools → Device Manager → `+` → Pixel 6 → Tiramisu API 33 |

### iOS/Swift (E10–E13) — macOS only
| Step | What to do |
|------|-----------|
| 1 | Install **Xcode** from Mac App Store |
| 2 | Launch Xcode → agree to license → let it install components |
| 3 | Create iOS simulator: Xcode → Window → Devices and Simulators → `+` |

---

## 📁 How to Use Each Experiment

### Step 1 — Create a new project in Android Studio
`File → New → New Project → Empty Views Activity → Next`

Fill in:
- **Name**: as shown per experiment (e.g., `LayoutsDemo`)
- **Package**: `com.example.<projectname>`
- **Language**: Java (use `.kt` files if you want Kotlin)
- **Min SDK**: API 21

Wait for Gradle sync to finish (`BUILD SUCCESSFUL` in bottom bar).

### Step 2 — Copy files from this repo
| File in repo | Where to paste in Android Studio |
|---|---|
| `activity_main.xml` | `app/src/main/res/layout/activity_main.xml` |
| `activity_second.xml` | `app/src/main/res/layout/activity_second.xml` |
| `MainActivity.java` | `app/src/main/java/com/example/<pkg>/MainActivity.java` |
| `SecondActivity.java` | `app/src/main/java/com/example/<pkg>/SecondActivity.java` |
| `AndroidManifest.xml` | `app/src/main/AndroidManifest.xml` |
| `strings.xml` | `app/src/main/res/values/strings.xml` |
| `options_menu.xml`, `context_menu.xml`, `popup_menu.xml` | `app/src/main/res/menu/` (create `menu` folder if missing) |
| `DatabaseHelper.java` | same package folder as MainActivity |

> **Fix package name**: After pasting, change the first line `package com.example.xxx;` to match your actual package.

### Step 3 — Run
- Click ▶ (green Run button) or press `Shift+F10`
- Select your AVD emulator → OK
- First boot takes ~1 min

---

## 📋 Experiment Reference

| # | Folder | Project Name | Key Files | What It Does |
|---|--------|-------------|-----------|--------------|
| E01 | `E01_Android_Setup_And_Structure` | `MyFirstApp` | `MainActivity.java`, `activity_main.xml`, `AndroidManifest.xml` | Hello World, button click, Toast |
| E02 | `E02_Layouts` | `LayoutsDemo` | `MainActivity.java`, `activity_main.xml` | LinearLayout, RelativeLayout, TableLayout, ListView, GridView |
| E03 | `E03_Intents_Activities` | `IntentsDemo` | `MainActivity.java`, `SecondActivity.java`, `activity_main.xml`, `activity_second.xml`, `AndroidManifest.xml` | Explicit intent, passing data between activities |
| E04 | `E04_Buttons_TextFields_Checkboxes_RadioButtons` | `WidgetsDemo` | `MainActivity.java`, `activity_main.xml` | Button, EditText, CheckBox, RadioButton, ToggleButton |
| E05 | `E05_Intents_SMS_Telephony` | `SmsPhoneDemo` | `MainActivity.java`, `activity_main.xml`, `AndroidManifest.xml` | Implicit intents → dial phone, send SMS |
| E06 | `E06_Spinners_Alerts_Popups_Toasts` | `DialogsDemo` | `MainActivity.java`, `activity_main.xml`, `strings.xml` | Spinner, AlertDialog, PopupWindow, Toast |
| E07 | `E07_TouchMode_Menus` | `MenusDemo` | `MainActivity.java`, `activity_main.xml`, `options_menu.xml`, `context_menu.xml`, `popup_menu.xml` | Options menu, context menu, popup menu, touch events |
| E08 | `E08_Notifications` | `NotificationsDemo` | `MainActivity.java`, `SecondActivity.java`, `activity_main.xml`, `activity_second.xml`, `AndroidManifest.xml` | Notification with action → opens second activity |
| E09 | `E09_SQLite_CRUD` | `SQLiteDemo` | `DatabaseHelper.java`, `MainActivity.java`, `activity_main.xml` | SQLite Create/Read/Update/Delete with helper class |
| E10 | `E10_Xcode_iOS_Setup` | `HelloiOS` | `ViewController.swift`, `Main.storyboard` | Xcode setup, IBOutlet, IBAction, label + button |
| E11 | `E11_iOS_Outlets_Buttons_Views` | `iOSWidgets` | `ViewController.swift` | Multiple IBOutlets, UIButton, UIImageView, UISwitch |
| E12 | `E12_Swift_MVC_Constraints` | `SwiftMVC` | `ViewController.swift` | Auto Layout constraints, MVC pattern, data passing |
| E13 | `E13_DatePicker_PickerView_Sliders` | `iOSPickers` | `ViewController.swift`, `Main.storyboard` | UIDatePicker, UIPickerView (with delegate), UISlider |

---

## ⚠️ Common Errors and Fixes

### Android

| Error | Fix |
|-------|-----|
| `cannot find symbol` | Package name mismatch → fix `package com.example.xxx;` at top of Java file |
| `Gradle sync failed` | File → Invalidate Caches → Restart |
| `Activity not declared in manifest` | Add `<activity android:name=".SecondActivity"/>` in `AndroidManifest.xml` |
| Menu XML not found | Create `res/menu/` folder: right-click `res` → New → Android Resource Directory → type `menu` |
| `CALL_PHONE permission denied` | Add in AndroidManifest: `<uses-permission android:name="android.permission.CALL_PHONE"/>` |
| SMS not sending | Add `SEND_SMS` permission + request runtime permission in E05 |
| Notification not showing (API 33+) | Add `POST_NOTIFICATIONS` permission + request at runtime |
| `SQLiteException: table already exists` | Uninstall app from emulator, re-run |

### iOS/Xcode

| Error | Fix |
|-------|-----|
| `IBOutlet not connected` | Right-click storyboard element → drag to `@IBOutlet` in code |
| `Thread 1: signal SIGABRT` | Outlet name mismatch between storyboard and code → delete & reconnect |
| Build fails on simulator | Product → Clean Build Folder (`Shift+Cmd+K`), then rebuild |
| `Use of unresolved identifier` | Check Swift file is added to target: File Inspector → Target Membership |

---

## 📦 Kotlin Alternates

Experiments E01–E09 include `.kt` (Kotlin) versions. To use them:
1. Create project with **Language: Kotlin** in Android Studio
2. Replace `MainActivity.java` with `MainActivity.kt`
3. All logic is identical — syntax is different

---

## 🗂️ Folder Structure (What You'll See in Android Studio)

```
YourProject/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/yourproject/
│           │   ├── MainActivity.java       ← paste .java files here
│           │   └── DatabaseHelper.java     ← (E09 only)
│           ├── res/
│           │   ├── layout/
│           │   │   ├── activity_main.xml   ← paste XML layouts here
│           │   │   └── activity_second.xml
│           │   ├── menu/                   ← create for E07
│           │   │   ├── options_menu.xml
│           │   │   └── context_menu.xml
│           │   └── values/
│           │       └── strings.xml
│           └── AndroidManifest.xml         ← replace if provided
└── build.gradle
```

---

## 🔗 References
- Android Docs: https://developer.android.com/docs
- Swift Docs: https://developer.apple.com/documentation/swift
- Lab Manual: `MAD_Lab_Complete_Final.docx`
