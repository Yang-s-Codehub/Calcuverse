# Privacy Policy for Calcuverse (数界)

**Last updated: December 17, 2026**
**Effective date: November 15, 2026**

This Privacy Policy explains how Calcuverse (also known as 数界) ("the App", "we", "us", or "our") collects, uses, discloses, and safeguards information when you use the Calcuverse applications on **Android**, **iOS**, and **Desktop (Windows, macOS, and Linux)** (together, the "Service"). Calcuverse is developed and published by Yang's Codehub ("the Developer").

By installing or using the App, you agree to the collection and use of information in accordance with this Privacy Policy. If you do not agree, please do not use the App.

If you have any questions about this Privacy Policy, you can contact us at: **[https://github.com/Yang-s-Codehub/Calcuverse/issues]**

---

## 1. Summary of Key Points

- **Your calculations and history stay on your device.** All expressions, results, calculation history, and settings are stored locally on your device. We do not upload them to our servers.
- **We do not require an account.** You can use the App without registering or signing in.
- **Data practices differ by platform.** Android is free to download and supported by ads, with an optional in-app purchase to remove ads. iOS is a paid download with no advertising. Firebase Analytics, Crashlytics, and Performance Monitoring are used on **Android and iOS**. On-device AI is offered **only on Android and iOS**. The Desktop version includes none of these third-party services. See Section 3.
- **We do not sell your personal information.**
- **You can control ad personalization** on Android through the in-app consent dialog and your device settings.

---

## 2. Information We Collect

We collect two broad categories of information: (a) information that remains only on your device, and (b) information collected automatically by third-party services integrated into certain versions of the App.

### 2.1 Information Stored Locally on Your Device

The following data, where available, is created and stored **only on your device** and is **not transmitted to us**:

- **Calculation history** — the expressions you enter, the results produced, and a timestamp for each entry, kept in a local SQLite database.
- **App preferences and settings** — for example, theme, calculator mode, number format, unit preferences, tool configurations, and layout choices.
- **Floating calculator settings (Android and Desktop)** — window position, size, and opacity for the floating calculator window.
- **Currency exchange rates cache** — a local copy of publicly available exchange rates, refreshed at most once every 24 hours (see Section 4.2).

You can delete this data at any time by clearing the calculation history in the App, clearing the App's storage in your device settings, or uninstalling the App.

### 2.2 Information Collected Automatically by Third-Party Services

The table below lists every third-party service that may collect information automatically, along with the platforms where it is active. We do not directly store this data on our own servers; it is processed by these providers under their own privacy policies.

| Category                | Data                                                                                                                                                        | Collected by                                                       | Platforms           | Purpose                                                                                     |
|-------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------|---------------------|---------------------------------------------------------------------------------------------|
| Advertising             | Advertising identifier (e.g., Google Advertising ID / AAID), IP address, device type, OS version, approximate location derived from IP, ad interaction data | Google AdMob                                                       | **Android only**    | To display and measure banner and interstitial advertisements                               |
| Consent management      | Your privacy/consent choices, device and region information                                                                                                 | Google User Messaging Platform (UMP) SDK                           | **Android only**    | To obtain and store your consent for personalized advertising where required by law         |
| Analytics               | App usage events, sessions, device and app information, approximate location derived from IP, advertising identifier (where permitted)                      | Google Firebase Analytics                                          | **Android and iOS** | To understand aggregate usage and improve the App                                           |
| Crash reporting         | Crash stack traces, device state and model, OS version, app version, app instance identifiers                                                               | Google Firebase Crashlytics                                        | **Android and iOS** | To diagnose and fix crashes and improve stability                                           |
| Performance monitoring  | App startup and trace performance data, device and app information                                                                                          | Google Firebase Performance Monitoring                             | **Android and iOS** | To monitor and improve App performance                                                      |
| Purchases               | Purchase and transaction status (no full payment card data): ad-free subscriptions and one-time purchases on Android, and the paid app download on iOS      | Google Play Billing (Android) / Apple App Store (iOS)              | **Android and iOS** | To process and validate purchases — ad-free upgrades on Android and the app download on iOS |
| Currency exchange rates | IP address and standard request metadata (never your expressions, results, or history)                                                                      | open.er-api.com (primary) and the European Central Bank (fallback) | **All platforms**   | To fetch daily reference exchange rates for the currency converter                          |

Advertising and consent management are used only on the free Android version. Android users may purchase an ad-free upgrade through Google Play. The iOS version is a paid download and shows no advertising. Firebase diagnostics are used on both mobile platforms. Desktop uses none of these services except the exchange-rate providers.

Information collected by these third parties may include identifiers that are considered personal information under certain laws (such as your advertising identifier and IP address). We do **not** receive your name, email address, or precise physical location, and we do not combine third-party data with your calculation content.

---

## 3. Privacy by Platform

The App is built as a single project with separate platform targets, so its data practices differ depending on which version you use.

### 3.1 On Android

The Android version is free to download and ad-supported. It includes the advertising and consent integrations described in Section 2.2, along with the Firebase and purchase services available on both mobile platforms:

- **Advertising and consent.** Google AdMob delivers banner and interstitial ads. The Google User Messaging Platform (UMP) asks for and records your consent to personalized advertising where required by law. Users who purchase an ad-free upgrade (a subscription or one-time purchase) through Google Play do not see ads.
- **Firebase.** Firebase Analytics, Crashlytics, and Performance Monitoring are initialized automatically to collect aggregate usage, crash diagnostics, and performance data. The App does **not** use Firebase Cloud Messaging and does not send push notifications.
- **Purchases.** Google Play Billing handles optional subscriptions and one-time purchases that remove ads on Android.
- **On-device AI.** The natural-language calculator uses Google ML Kit GenAI, which runs on-device through Android's AICore/Gemini infrastructure. Your typed prompts and conversation turns are processed locally by the on-device model; the model itself may be downloaded and updated by the platform (AICore / the Gemini app). We do not send your prompts to our own servers.
- **Permissions.** The App requests `INTERNET`, `ACCESS_NETWORK_STATE`, `VIBRATE`, and `SYSTEM_ALERT_WINDOW` (for the floating calculator). It does not request camera, microphone, contacts, or location permissions.
- **Local data and backup.** History and settings are stored in the App's private storage. The Android manifest allows backups, so this data may be included in device or cloud backups if you have enabled them.

### 3.2 On iOS

The iOS version is a paid download with no advertising. It includes Firebase diagnostics:

- **Paid download.** The App is purchased once through the Apple App Store. We receive purchase and transaction status but never your full payment card details. There are no in-app purchases or subscriptions on iOS.
- **No advertising or tracking.** Because the App is paid, the iOS build contains no advertising SDK, no User Messaging Platform, no `GoogleService-Info.plist`, and no App Tracking Transparency or IDFA access.
- **Firebase diagnostics.** Firebase Analytics, Crashlytics, and Performance Monitoring are initialized to collect aggregate usage, crash diagnostics, and performance data. The App does **not** use Firebase Cloud Messaging and does not send push notifications.
- **On-device AI.** The natural-language calculator uses Apple's Foundation Models framework, available on iOS 26 or later and only when the on-device model is available on your device. Your prompts and conversation turns are processed on-device by Apple's framework. We do not send them to our own servers.
- **Sensors.** The compass, level, and barometer tools read motion and altimeter data through Core Motion. This data is processed locally and is never uploaded. The App declares `NSMotionUsageDescription` for this purpose.
- **Local data.** History and settings are stored in the App's Documents directory and are not transmitted to us.

### 3.3 On Desktop (Windows, macOS, and Linux)

The Desktop version is the most privacy-minimal edition:

- **No third-party SDKs.** There are no ads, consent dialogs, analytics, crash reporting, performance monitoring, in-app purchases, or on-device AI features.
- **No Firebase or AdMob.** Neither service is included in desktop builds.
- **Floating calculator.** The desktop version offers a floating calculator window. Its position, size, and opacity are stored locally in the application's preferences and are never transmitted to us.
- **Network access is limited to exchange rates.** The only outbound requests are to the exchange-rate services described in Section 4.2. No usage or diagnostic data is sent.
- **Local data.** History and settings are stored in the application's local data directory. All calculations, including expression evaluation, happen locally.

---

## 4. How We Use Information

We and our third-party providers use information for the following purposes. Where a purpose applies only to certain platforms, this is noted.

1. **To provide the App's core functionality (all platforms)** — performing calculations, saving history and settings locally, and enabling tools and the floating calculator.
2. **To display advertisements (Android only)** — the free Android version shows banner and interstitial ads, including interest-based advertising where you have consented.
3. **To obtain and honor your consent preferences (Android only)** — complying with consent requirements in your region.
4. **To analyze usage and improve the App (Android and iOS)** — understanding which features are used and improving usability and performance.
5. **To diagnose and fix crashes and performance issues (Android and iOS)** — ensuring the App is stable and fast.
6. **To process purchases (Android and iOS)** — processing the paid app download on iOS, and enabling ad-free upgrades through Google Play subscriptions and one-time purchases on Android.
7. **To comply with legal obligations (all platforms)** — responding to lawful requests and enforcing our terms.

### 4.1 Legal Bases (for users in the EEA, UK, and Switzerland)

Where the GDPR or similar laws apply, we rely on the following legal bases:

- **Consent** — for personalized advertising on Android and, where required, for related analytics on Android and iOS. You may withdraw consent at any time via the App's privacy settings or your device settings.
- **Legitimate interests** — for essential functionality, security, fraud prevention, and aggregate analytics/crash reporting on Android and iOS that are necessary to operate and improve the App, balanced against your rights.
- **Contract** — for processing your paid download through the Apple App Store and your ad-free purchase through Google Play.
- **Legal obligation** — where we must comply with applicable law.

On Desktop we do not rely on consent or legitimate interests for advertising, analytics, or crash reporting because those services are not used there.

### 4.2 Currency Exchange Rates

The App retrieves publicly available daily reference exchange rates from **open.er-api.com** (`https://open.er-api.com/v6/latest/EUR`) and, if that request fails, falls back to the **European Central Bank (ECB)**. The rates are cached locally on your device and refreshed at most once every 24 hours to support offline use. These requests contain no calculation data. For information about how these providers handle request data, please refer to their own policies.

### 4.3 Network Access

The App requests network access to fetch exchange rates (all platforms), to load advertisements (Android only), and on Android and iOS to send Firebase analytics/crash/performance data and to process purchases through the respective store. The App does **not** transmit your calculation expressions, results, or history over the network on any platform.

---

## 5. Sharing and Disclosure of Information

We do **not** sell, rent, or trade your personal information. We share information only in the following circumstances:

- **With service providers** listed in Section 2.2 — Google AdMob and Google User Messaging Platform (Android only); Firebase Analytics, Firebase Crashlytics, and Firebase Performance Monitoring (Android and iOS); Google Play Billing (Android) and Apple App Store (iOS); and the exchange-rate providers open.er-api.com and the ECB (all platforms). These providers process data on our behalf or as independent controllers under their own privacy policies. None of these services are used on Desktop, except the exchange-rate providers.
- **For legal reasons** — if required by law, subpoena, or other legal process, or to protect the rights, safety, or property of the Developer, users, or the public.
- **In a business transfer** — in connection with a merger, acquisition, or sale of assets, subject to this Privacy Policy's protections.
- **With your consent** — for any other purpose with your direction.

### 5.1 Third-Party Privacy Policies

We encourage you to review the privacy policies of the third parties whose services the App uses:

- Google Privacy Policy: https://policies.google.com/privacy
- How Google uses information from sites or apps that use its services: https://policies.google.com/technologies/partner-sites
- Google Firebase Privacy and Security: https://firebase.google.com/support/privacy
- Google Play/Android Advertising ID: https://support.google.com/googleplay/android-developer/answer/6048248
- Apple Privacy Policy: https://www.apple.com/legal/privacy/

---

## 6. Your Choices and Controls

- **Personalized advertising (Android only).** Where required by law, you are shown a consent dialog (powered by Google UMP) on first launch, and you can change your choices later through the App's privacy settings or by resetting/deleting your advertising ID in Android settings (Settings → Google → Ads). You can also remove ads entirely by purchasing an ad-free upgrade through Google Play. The iOS and Desktop versions show no ads and collect no advertising identifier, so no such controls are needed there.
- **Analytics and crash reporting (Android and iOS).** You can limit data collection by adjusting privacy settings on your device where available; certain diagnostic data may still be collected to keep the App functional and secure.
- **On-device AI (Android and iOS only).** If you prefer not to use the natural-language calculator, you can simply use the standard calculator instead. No prompt data is sent to our servers.
- **Delete local data (all platforms).** Clear history in the App, clear the App's storage in device settings, or uninstall the App to remove locally stored data.
- **Manage purchases.** On Android, manage or cancel your ad-free subscription through your Google Play account. On iOS, the App is a one-time paid download with no subscription to manage; refunds are handled by Apple under its policies.

---

## 7. Your Rights

Depending on where you live, you may have some or all of the following rights regarding your personal information:

- **Access** — request a copy of the personal information held about you.
- **Correction** — request correction of inaccurate information.
- **Deletion** — request deletion of your personal information.
- **Restriction or objection** — object to or request restriction of certain processing, including for direct marketing.
- **Portability** — request a portable copy of information you provided.
- **Withdraw consent** — withdraw consent at any time where processing is based on consent.
- **Non-discrimination** — not be discriminated against for exercising your rights.

Because we do not maintain accounts and the App stores your calculation content only on your device, many requests about that content can be satisfied by deleting it locally (Section 6). To exercise rights regarding information held by our third-party providers, please use their tools and requests directly, or contact us and we will reasonably assist. You may also have the right to lodge a complaint with your local data protection authority.

To submit a request, contact us at **[https://github.com/Yang-s-Codehub/Calcuverse/issues]**. We will respond within the time required by applicable law.

### 7.1 California Residents (CCPA/CPRA)

If you are a California resident, you have the right to know what personal information is collected, to delete it, to correct it, to opt out of "sale" or "sharing" for cross-context behavioral advertising, and to limit use of sensitive personal information. We do **not** sell personal information as traditionally defined, but ad-related data use on Android may be considered "sharing" under the CPRA. You can exercise choices about such sharing via the in-app consent settings on Android and your device advertising settings. We do not knowingly collect the personal information of consumers under 16 for sale.

---

## 8. Children's Privacy

The App is a general-purpose utility and is not directed to children under the age of 13 (or the minimum age required in your country). We do not knowingly collect personal information from children. If you are a parent or guardian and believe your child has provided personal information, please contact us at **[https://github.com/Yang-s-Codehub/Calcuverse/issues]** and we will take appropriate steps to address it.

Advertisements, where shown, are served on the free Android version by Google AdMob. If you believe the App should treat you as a child under applicable law, contact us so we can assist.

---

## 9. Data Retention

- **Local data** (history, settings, cached exchange rates) is retained on your device until you delete it or uninstall the App. We cannot recover it once deleted. See Section 3 for where this data is stored on each platform.
- **Third-party data** retained by Google, Apple, and the exchange-rate providers is subject to their retention policies, which may vary by service and are described in their privacy documentation. These services are used on Android and iOS, and the exchange-rate services on all platforms.
- We do not maintain a separate server database of user information.

---

## 10. Data Security

We take reasonable measures to protect information. Local data is stored in the App's private storage on each platform; on Android it may be included in device or cloud backups if you have enabled backup on your device. Firebase services on Android and iOS transmit data over encrypted connections (HTTPS/TLS), as do the exchange-rate requests on all platforms. However, no method of transmission or storage is completely secure, and we cannot guarantee absolute security.

---

## 11. International Data Transfers

Our third-party providers (Google on Android and iOS; Apple on iOS; open.er-api.com and the ECB on all platforms) may process and store information in countries other than your own, including the United States. Where required, these transfers occur under appropriate safeguards (such as Standard Contractual Clauses) implemented by those providers. Please review their privacy documentation for details.

---

## 12. Changes to This Privacy Policy

We may update this Privacy Policy from time to time. When we do, we will revise the "Last updated" date at the top and may provide additional notice (for example, in-app or on our website) for material changes. Your continued use of the App after an update means you accept the revised Privacy Policy.

---

## 13. Contact Us

If you have questions, concerns, or requests regarding this Privacy Policy, contact:

**Developer:** Yang's Codehub

**Github:** [https://github.com/Yang-s-Codehub/Calcuverse]

---

*This Privacy Policy applies to Calcuverse version 2.0.0 and later unless otherwise stated.*
