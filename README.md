# RUNNEXA — build from your phone

1. Create a free GitHub account and a new **private** repository.
2. Upload every file in this folder, keeping the folder structure (GitHub website → "Add file → Upload files", or a mobile Git client such as Working Copy/Termux).
   Make sure `.github/workflows/build-debug.yml` ends up at that exact path.
3. Open the **Actions** tab → "Build Debug APK" → **Run workflow** (it also runs on every push to `main`).
4. When it turns green, open the run → **Artifacts** → download `runnexa-debug-apk`, unzip, install the APK (allow "install unknown apps").

Status: Milestone 1, Group 1 (build system, theme, Room data layer). Not yet compiled.
Firebase is NOT enabled yet; `google-services.json` will be needed in Milestone 3 (steps will be provided then).
