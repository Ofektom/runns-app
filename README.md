# runns-app

Public home of the two Runns Android apps: their code, their builds and their downloads. Both
build here because Actions on public repos run on free standard runners.

- **Runns (customers):** `customer-android/`, workflow `customer-android`. Download:
  runns.kopkad.ng/app (the fixed release `customer`, asset `runns.apk`).
- **Runns Agent:** `agent-android/`, workflow `agent-android`. Download:
  runns.kopkad.ng/agent/app (the latest release, asset `runns-agent.apk`).

Both apps load the Runns web app; neither holds keys or secrets. Release signing uses four
repository secrets (`RUNNS_ANDROID_*`) that pull requests can't read; builds from `main` sign
with them and publish.
