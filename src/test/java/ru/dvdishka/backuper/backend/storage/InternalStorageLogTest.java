package ru.dvdishka.backuper.backend.storage;

import org.junit.jupiter.api.Test;
import ru.dvdishka.backuper.Backuper;
import ru.dvdishka.backuper.BaseTest;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * ATDisc C2: reading the server's files for a backup must not be logged, but a configured storage's own log still works.
 */
class InternalStorageLogTest extends BaseTest {

    private static long logSizeAfterReading(String storageId) {
        File log = new File("plugins/Backuper/logs/%s.log".formatted(storageId));
        long before = log.length();
        Storage storage = Backuper.getInstance().getStorageManager().getStorage(storageId);
        assertTrue(storage.exists("plugins"));
        storage.ls("plugins");
        return log.length() - before;
    }

    @Test
    void internalStorageWritesNoLog() {
        assertEquals(0, logSizeAfterReading("backuper"));
    }

    @Test
    void configuredStorageStillLogs() {
        assertTrue(logSizeAfterReading("local") > 0);
    }
}
