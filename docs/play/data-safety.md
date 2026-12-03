# Google Play Console: App content answers

| Section | Answer |
|---|---|
| Privacy policy | https://github.com/sudohakan/Universoft-Authenticator/blob/main/PRIVACY.md |
| Ads | No, the app contains no ads |
| App access | All functionality is available without special access (no login). The app asks for the device screen lock or biometrics; reviewers use the test device's own lock. |
| Content rating | IARC questionnaire, category "Utility, Productivity, Communication, or Other"; every content question No. Expected rating: Everyone / PEGI 3 |
| Target audience | 18 and over (not designed for children) |
| News app | No |
| Government app | No |
| Financial features | None |
| Health | No health features |
| Data safety: data collection | Does your app collect or share any of the required user data types? **No** |
| Data safety: security practices | Not shown when nothing is collected. The listing still says "No data collected" and "No data shared with third parties". |
| Account deletion | Not applicable: the app has no accounts |

Why "No" is correct: the manifest has no `INTERNET` permission, so nothing can leave the device. Camera frames are decoded on the device and discarded (Google's definition counts only data transmitted off the device as collected).
