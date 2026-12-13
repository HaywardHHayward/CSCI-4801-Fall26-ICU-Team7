package edu.icu.service;

import edu.icu.data.DatabaseManager;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class ZipServiceTests {
    static String databasePath = "icu.db";
    static DatabaseManager db;
    static ZipService zs;
    @TempDir
    static Path directory;

    @BeforeAll
    static public void Initialize() {
        File dbFile = new File("icu.db");
        if (dbFile.exists()) {
            dbFile.delete();
        }
        db = new DatabaseManager(databasePath);
        zs = new ZipService(db, directory.toAbsolutePath().toString());
    }

    @Test
    @Order(1)
    public void ImportedAll() throws IOException {
        int importedCount = zs.importRosterZip("sample_usb/roster.zip");
        assertEquals(12, importedCount);
    }

    @Test
    public void ExportsOCS() throws IOException {
        String fileName = zs.exportOcsPackage(directory.toAbsolutePath().toString());
        File exportedZip = new File(fileName);
        assertTrue(exportedZip.exists());
    }
}
