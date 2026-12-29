# Runns (Android)

The customer web app (`https://runns.kopkad.ng/order`) in an Android shell: shop the market and
send a package from an app icon instead of a browser tab. Everything is the same web app, so a
web deploy updates the app too, and the website stays.

## What it does

- Loads `runns.kopkad.ng/order` (Capacitor, `server.url`). App id `ng.kopkad.runns`.
- Stays in the app for Runns, Paystack (`*.paystack.com`, `*.paystack.co`) and Kopkad Connect
  (`app.kopkad.ng`); any other link opens in the phone's browser.
- Asks for the camera (list photos, package photos, chat and problem photos), the microphone
  (voice notes) and location ("Use my location") when a page needs them, never up front.
  Photo buttons use `lib/native.ts` so the web view opens the camera, not the gallery.
- No native code and no plugins: no background location (that's the Runns Agent app).

## Build

The `customer-android` workflow in this repo builds an APK on every pull request that changes
`customer-android/` (debug-signed, nothing published) and on every push to `main` (release-signed
and published). It runs here, in a public repo, because Actions on public repos run on free
standard runners. Run it by hand: Actions → customer-android → Run workflow on `main`.

Locally (Android Studio or the SDK, JDK 21):

```bash
cd customer-android
npm ci
npx cap sync android
cd android && ./gradlew assembleRelease   # app/build/outputs/apk/release/
```

## Release signing

Signed with the same release key as the Runns Agent app. Add these four repository secrets here
(Settings → Secrets and variables → Actions), with the same values as in the Runns repo:
`RUNNS_ANDROID_KEYSTORE_B64`, `RUNNS_ANDROID_KEYSTORE_PASSWORD`, `RUNNS_ANDROID_KEY_ALIAS`,
`RUNNS_ANDROID_KEY_PASSWORD`. They are read only on `main` and manual runs, never on pull
requests. Without them a `main` build stops with an error and publishes nothing: a debug-signed
APK can't be updated by a later release-signed one.

## Download link

Customers download from **runns.kopkad.ng/app**, which redirects to the fixed release `customer`
of this repo (asset `runns.apk`). Each build from `main` adds a versioned release
`customer-v1.0.N` and replaces `runns.apk` on `customer`. Neither is marked latest: the agent
app's link (runns.kopkad.ng/agent/app) uses this repo's latest release.

## Installing

Open the APK on the phone, allow "Install unknown apps" for the browser or WhatsApp when asked,
install, open, sign in with the phone number as on the website.

## Known limits

- **Notifications:** web push doesn't work inside an Android app's web view, so order updates
  show while the app is open, and by SMS as today. Alerts with the app closed need native push
  (Firebase), a follow-up for both apps.
- **Links into the app:** a Runns link (for example a receiver's tracking link) opens in the
  browser, not the app. Opening them in the app needs Android App Links (a follow-up).
- **Share:** "Share tracking" falls back to copying the link, then to showing it.
- **Same icon as Runns Agent:** both apps show the Runns mark; a runner who also orders sees two.
  The agent icon needs its own design (a follow-up for the designer).
- **iPhone and Google Play:** as for the agent app (an Apple developer account; a Play developer
  account, the release key and a privacy policy).
