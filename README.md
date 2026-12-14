# Ali-sms```markdown
# SMS Forwarder Pro 📱🚀
‌
A lightweight, efficient Android application designed to listen for specific incoming SMS messages and automatically forward them to a designated primary number. This is perfect for monitoring OTPs (One-Time Passwords) or specific alerts from multiple SIM cards.
‌
## ✨ Features
- Smart Filtering: Only forwards messages that match your predefined keyword or pattern.
- Multi-SIM Support: Works across different SIM cards installed in your device.
- Automated: Runs in the background to ensure no important message is missed.
- Privacy Focused: You control the keywords; no unnecessary data is sent.
‌
## 🛠 How it Works

The app listens for the `SMS_RECEIVED` broadcast.
It checks the message body against a `FILTER_KEYWORD`.
If a match is found, it uses `SmsManager` to forward the content to the `TARGET_NUMBER`.
‌
## 🚀 Getting Started
‌
### Prerequisites
- Android Studio (Ladybug or newer recommended)
- Android Device/Emulator with SMS capabilities.
‌
### Installation
Clone this repository:
 View Source Code
Open the project in Android Studio.
Wait for Gradle to sync.
Build the APK: `Build > Build Bundle(s) / APK(s) > Build APK(s)`.
Install the generated APK on your device.
‌
## ⚠️ Important Notes & Permissions
This app requires the following sensitive permissions:
- `RECEIVE_SMS`: To detect incoming messages.
- `READ_SMS`: To read the content for filtering.
- `SEND_SMS`: To forward the filtered message.
‌
Disclaimer: This tool is intended for personal use and automation. Please ensure you comply with local laws regarding SMS monitoring and privacy.
‌
## 📝 Configuration
To customize the app, modify the following variables in `SmsReceiver.kt`:
- `TARGET_NUMBER`: The phone number where messages will be sent.
- `FILTER_KEYWORD`: The word or phrase the app should look for.
‌
## 📄 License
This project is licensed under the MIT License.
 View Source Codegradle
// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
repositories {
google()
mavenCentral()
}
dependencies {
classpath 'com.android.tools.build:gradle:8.2.0'
classpath "org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.0"
}
}..
‌
allprojects {
repositories {
google()
mavenCentral()
}
}
‌
task clean(type: Delete) {
delete rootProject.buildDir
}
 View Source Codegradle
plugins {
id 'com.android.application'
id 'org.jetbrains.kotlin.android'
}
‌
android {
namespace 'com.example.smsforwarder'
compileSdk 34
‌
defaultConfig {
applicationId "com.example.smsforwarder"
minSdk 26 // Android 8.0 Oreo or higher
targetSdk 34
versionCode 1
versionName "1.0"
‌
testInstrumentationRunner "androidx.test.runner.AndroidJUnitRunner"
}
‌
buildTypes {
release {
minifyEnabled false
proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
}
}
compileOptions {
sourceCompatibility JavaVersion.VERSION_1_8
targetCompatibility JavaVersion.VERSION_1_8
}
kotlinOptions {
jvmTarget = '1.8'
}
// برای نمایش گرافیکی ساده
buildFeatures {
viewBinding true
}
}
‌
dependencies {
implementation 'androidx.core:core-ktx:1.12.0'
implementation 'androidx.appcompat:appcompat:1.6.1'
implementation 'com.google.android.material:material:1.11.0'
implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
testImplementation 'junit:junit:4.13.2'
androidTestImplementation 'androidx.test.ext:junit:1.1.5'
androidTestImplementation 'androidx.test.espresso:espresso-core:3.5.1'
}
```
خداحافظی  یادت نره
