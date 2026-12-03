# Google Play release steps

Package name: `com.universoftgroup.authenticator` (permanent once the first build is uploaded).

## Build

1. Raise `versionCode` (every upload needs a higher one) and `versionName` in `app/build.gradle.kts`.
2. `./gradlew testDebugUnitTest bundleRelease`
3. Upload `app/build/outputs/bundle/release/app-release.aab`.

The bundle is signed with the upload key from `~/.config/universoft-authenticator/signing.properties`; without that file `bundleRelease` stops with an error outside CI. Play App Signing keeps the app signing key; a lost upload key is reset from Play Console, the app signing key never changes.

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
