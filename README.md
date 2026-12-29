# runns-app

Public home of the Runns Android apps' downloads.

- **Runns (customers):** runns.kopkad.ng/app. Built and published from `customer-android/` by the
  `customer-android` workflow (see `customer-android/README.md`).
- **Runns Agent:** runns.kopkad.ng/agent/app. This repo's latest release, published from the
  private Runns repo.

Both apps load the Runns web app; neither holds keys or secrets. Release signing uses repository
secrets that pull requests can't read.
