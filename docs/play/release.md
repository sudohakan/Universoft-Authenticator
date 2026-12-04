# Google Play release steps

Package name: `com.universoftgroup.authenticator` (permanent once the first build is uploaded).

## Build

1. Raise `versionCode` (every upload needs a higher one) and `versionName` in `app/build.gradle.kts`.
2. `./gradlew testDebugUnitTest bundleRelease`
3. Upload `app/build/outputs/bundle/release/app-release.aab`.

The bundle is signed with the upload key from `~/.config/universoft-authenticator/signing.properties`; without that file `bundleRelease` stops with an error outside CI. When Play App Signing is set up for the app, choose to use your own app signing key and upload this same key (Play Console export flow): Hakan's phone already runs a build signed with it, so Play updates install over it without a reinstall. Play then keeps the app signing key; the app signing key never changes after the first release.

## First publication

The developer account is a personal account, so production access needs a closed test first:

1. Play Console > Create app: name "Universoft Authenticator", language Turkish, App, Free.
2. Fill every App content section from [data-safety.md](data-safety.md) and the store listing from [listing.md](listing.md).
3. Testing > Closed testing: upload the bundle, add at least 12 testers (email list or Google Group), start the rollout.
4. Keep at least 12 testers opted in for 14 days in a row.
5. Dashboard > Apply for production, answer the questions about the test, wait for review.
6. Production > Create release with the same or a newer bundle.

## Moving accounts from a sideloaded build

A build signed with a different key or package name installs as a separate app. Export a backup in the old app, then restore it in Universoft Authenticator; backup files from earlier builds (`hakan-authenticator-backup` format) are still accepted.

## Checks before an upload

- 16 KB pages (required for targetSdk 35+): `zipalign -c -P 16 -v 4 app-release.apk` reports every `.so` as OK, and `objdump -p <lib>.so` shows `LOAD` alignment `2**14`.
- Screenshots: the long side may be at most twice the short side, so 1080 × 2400 phone captures are padded to 1200 × 2400 with the app background `#07070C`. Debug builds skip `FLAG_SECURE`; capture them on a headless emulator (`emulator -avd <avd> -no-window -gpu guest`) with demo accounts only.
