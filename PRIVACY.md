# Privacy Policy: Universoft Authenticator

Effective date: 2026-12-03

Universoft Authenticator is published by Universoft (Hakan Topçu, Universoft Bilişim ve Yazılım Çözümleri, Manisa, Türkiye).

## Short version

The app collects nothing and sends nothing. It has no internet permission, so it cannot reach any server, ours included.

## What stays on your phone

- **Accounts you add** (service name, account name, secret key, algorithm, digits, period). They are stored in one file encrypted with AES-256-GCM. The key is created inside the Android Keystore and does not leave the phone's secure hardware.
- **Backup files you export.** You choose where the file goes. It is encrypted with a key derived from your password; we never see the file or the password.

Android's own cloud backup is turned off for this app, so your accounts are not copied to Google Drive.

## Permissions

| Permission | Why |
|---|---|
| Camera | Reads the QR code a website shows when you turn on two-step verification. Frames are decoded on the phone and never saved. You can skip it and type the key instead. |
| Biometric / screen lock | Unlocks the app. Android checks your fingerprint, face or screen lock; the app only learns whether the check passed. |

## What we do not do

No analytics, no advertising, no crash reporting, no accounts, no tracking. No data is sold, shared or transferred to anyone.

## Deleting your data

Delete an account inside the app, or uninstall the app: Android removes the encrypted file and the Keystore key with it. Backup files you exported stay wherever you saved them until you delete them.

## Children

The app is not directed at children and collects no data from anyone.

## Changes

A change to this policy is published at this address with a new effective date.

## Contact

support@universoftgroup.com
