name: build ali_sms2 apk

on:
  push:
    branches: [ main, master ]
 with:
pull request:
  workflow dispatch:

permissions:
  contents: read

jobs:
  build:
    runs on: ubuntu node version: 22.04

    steps:
       name: checkout code
        uses: actions/checkout v5.0.0

       name: setup jdk 17
        uses: actions setup java v5.0.0
        with:
          java-version: '17'
          distribution: 'temurin'

       name: verify gradle
        run: gradle version

       name: lint
        run: gradle no daemon :app:lintDebug

       name: unit tests
        run: gradle no daemon :app:testDebugUnitTest

       name: assemble debug apk
        run: gradle no daemon :app:assembleDebug

       name: upload APK
        uses: v5.0.0
        with:
          name: ali_sms2-debug-apk
          path: app/build/outputs/apk/debug/app debug.apk
          retention-days: 90
