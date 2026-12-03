# MarketMind AI — Intraday Android Starter

A native Android (Kotlin + Jetpack Compose) starter application for Indian intraday stock research.

## Current implementation
- Dark financial dashboard
- NIFTY 50 / SENSEX sample cards (explicitly demo-labelled)
- Sample stock watchlist and opportunity scanner
- Entry / target / stop-loss presentation
- Position sizing calculator constrained by both available capital and selected risk budget
- Intraday educational checklist
- No broker integration and no automatic trade execution

## Important data limitation
The app intentionally contains **illustrative sample values only**. It does not provide live NSE/BSE prices or real AI predictions. Do not trade from the sample signals.

Before enabling real market data:
1. Choose a data provider whose API and licence permit your intended personal use.
2. Read the provider's rate limits, exchange permissions and redistribution terms.
3. Implement a backend/proxy for credentials where required; do not embed secret keys in the APK.
4. Label quotes as live, delayed, end-of-day or cached and show timestamps.
5. Validate market holidays, trading sessions, corporate actions and symbol mapping.

## Build
1. Install Android Studio and a JDK 17-compatible Android toolchain.
2. Open this folder in Android Studio.
3. Let Gradle sync and install the Android SDK 35 platform if prompted.
4. Run on an Android device/emulator, or choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

The APK output is normally under `app/build/outputs/apk/debug/`.

## Suggested next engineering phases
- Add Room persistence for watchlists, prediction journal and paper trades.
- Add a licensed market-data provider adapter and historical candle repository.
- Add indicator calculations (VWAP, EMA, RSI, ATR, opening-range breakout).
- Add a backtested intraday signal engine with walk-forward validation and transaction costs.
- Add paper-trading execution and a prediction accuracy ledger.
- Add optional news feeds with source links, timestamps and sentiment explanations.

## Risk note
This software is an educational research tool, not investment advice. Intraday trading is high risk. A stop order may execute at a worse price during gaps or fast markets.
