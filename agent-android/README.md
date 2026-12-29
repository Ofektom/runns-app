# Runns Agent (Android)

The agent web app (`https://runns.kopkad.ng/agent`) in an Android shell, built for one reason:
**sharing the agent's location during an order while they use other apps** (a browser pauses
the page as soon as the agent leaves it). Everything else is the same web app, so there is no
second app to maintain: a web deploy updates the app too.

## What it does

- Loads `runns.kopkad.ng/agent` (Capacitor, `server.url`).
- While an order is live (accepted to delivered), whichever Runns screen is open, the app starts the
  [background-geolocation](https://github.com/capacitor-community/background-geolocation) plugin
  (`web/lib/agent/native-trip.ts`, kept running by `web/components/agent/trip-keeper.tsx`). Android shows **"Runns · on a delivery"** until the order
  ends. Positions go to `POST /v1/agent/trip/presence` with a trip token that can only report
  location (`POST /v1/agent/trip-token`, `agents.trip_token_hours`), through native HTTP.
- No `ACCESS_BACKGROUND_LOCATION`: sharing runs only from an order the agent has open, behind a
  visible notification (a foreground service of type `location`).
- Never while the agent is just online: the home screen sends location only while it's open.

## Build

The `agent-android` workflow in this repo builds an APK on every pull request that changes
`agent-android/` (debug-signed, nothing published) and on every push to `main` (release-signed
and published). It runs here, in a public repo, because Actions on public repos run on free
standard runners. Run it by hand: Actions → agent-android → Run workflow on `main`.

Version numbers continue from the builds made in the private Runns repo (the last was 1.0.20):
the workflow adds 100 to this repo's run number, because Android refuses an update with a lower
version code.

Locally (Android Studio or the SDK, JDK 21):

```bash
cd agent-android
npm ci
npx cap sync android
cd android && ./gradlew assembleRelease   # app/build/outputs/apk/release/
```

## Release signing

Without secrets the APK is signed with the debug key: it installs for the pilot, but Android
only installs an update over a build signed with the **same** key, and Play needs a real one.
Make the real key once and keep it safe (losing it means agents must uninstall to update):

```bash
keytool -genkeypair -v -keystore runns-agent.jks -alias runns-agent -keyalg RSA -keysize 4096 -validity 10000
base64 -i runns-agent.jks -o runns-agent.b64   # macOS; on Linux: base64 -w0 runns-agent.jks > runns-agent.b64
# Open runns-agent.b64 in TextEdit, Cmd+A, Cmd+C, paste as the secret; then delete runns-agent.b64.
```

This repo's Settings → Secrets and variables → Actions:
`RUNNS_ANDROID_KEYSTORE_B64`, `RUNNS_ANDROID_KEYSTORE_PASSWORD`, `RUNNS_ANDROID_KEY_ALIAS`
(`runns-agent`), `RUNNS_ANDROID_KEY_PASSWORD`. They are read only on `main` and manual runs,
never on pull requests. The customer app uses the same four.

## Download link for agents

Agents download from **runns.kopkad.ng/agent/app** (also on the agent home page and on a live
order in the browser). It redirects to this repo's latest release (asset `runns-agent.apk`):
each build from `main` publishes a release `v1.0.N` and marks it latest. The customer app's
releases are never marked latest. Publishing uses the workflow's own token, so no other token
is needed.

## Installing (pilot)

Send the APK to agents (WhatsApp works). On the phone: open it, allow "Install unknown apps"
for WhatsApp or Files when asked, install, open, sign in as usual. When Android asks:
**location "While using the app"** and **notifications "Allow"**.

## Known limits

- **Job alerts:** web push doesn't work inside an Android app's web view. Offers still show
  while the app is open; alerts with the app closed need native push (Firebase), a follow-up.
- **iPhone:** not built. The same project can add iOS later (Apple developer account needed).
- **Google Play:** needs the release key, a $25 developer account, the location and
  foreground-service declarations in Play Console, and a privacy policy.
