# Our changes to Backuper

Backuper is made by DVDishka (MIT). This file lists everything ATDisc changed in it.
Anything not listed here is the author's original code. The author's code alone is on the branch `original`;
`python tools/fork.py diff Backuper` in the ATDisc workspace shows the exact difference.

Each entry needs What, Why, Files (in backticks, `*` allowed), Since and Status. How it works:
`plugins/MODIFYING.md` in the workspace.

## C1: Project files

- **What:** This document, the version number, and `build/` in `.gitignore`.
- **Why:** Keeps our changes apart from the author's code and labels the build as ours.
- **Files:** `.gitignore`, `pom.xml`
- **Since:** 4.1.3
- **Status:** active

## C2: No log of every file a backup reads

- **What:** The built-in storage "backuper", which only reads the server's own files, no longer writes `plugins/Backuper/logs/backuper*.log`. The logs of the storages in `config.yml` (`local.log` and so on) still follow their `debug.protocolLogging`.
- **Why:** It wrote several lines for each file in every backup, never deleted old logs, and ignored `config.yml`. On ATDisc that was about 0.8 GB a day: 31,231 files (32.7 GB) had filled the 120 GB disk by 2026-12-31.
- **Files:** `src/main/java/ru/dvdishka/backuper/backend/storage/StorageManager.java`, `src/test/java/ru/dvdishka/backuper/backend/storage/InternalStorageLogTest.java`
- **Since:** 4.1.3-atdisc.1
- **Status:** active
- **When updating:** Still needed while `StorageManager()` loads `local_config.yml` (`protocolLogging: true`) for the "backuper" storage and old logs aren't deleted.

## C3: Our version isn't "outdated"

- **What:** The update check compares the author's version our build is based on, without `-atdisc.<n>`.
- **Why:** It expects exactly the author's newest version, so our number would tell operators on every join that Backuper is outdated. A really new version is still announced.
- **Files:** `src/main/java/ru/dvdishka/backuper/backend/util/AdminInfoUtils.java`, `src/test/java/ru/dvdishka/backuper/backend/util/AuthorVersionTest.java`
- **Since:** 4.1.3-atdisc.1
- **Status:** active

## Updates from the author

| Date | Author's version | Our version | Notes |
| :--- | :--- | :--- | :--- |
| 2026-12-30 | 4.1.3 | | Starting point |
