package com.adobe.marketing.mobile;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.io.File;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
abstract class LegacyAbstractDatabaseBacking {
    protected SQLiteDatabase database;
    protected DatabaseStatus databaseStatus;
    protected String fileName;
    protected String logPrefix;
    private File _dbFile = null;
    protected final Object dbMutex = new Object();

    protected void postMigrate() {
    }

    protected void postReset() {
    }

    protected void preMigrate() {
    }

    LegacyAbstractDatabaseBacking() {
    }

    enum DatabaseStatus {
        OK(0),
        FATALERROR(1);

        protected final int id;

        DatabaseStatus(int i) {
            this.id = i;
        }
    }

    protected void initializeDatabase() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("initializeDatabase must be overwritten");
    }

    protected void prepareStatements() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("prepareStatements must be overwritten");
    }

    private void openOrCreateDatabase() {
        try {
            closeDataBase();
            this.database = SQLiteDatabase.openDatabase(this._dbFile.getPath(), null, 268435472);
            this.databaseStatus = DatabaseStatus.OK;
        } catch (SQLException e) {
            this.databaseStatus = DatabaseStatus.FATALERROR;
            LegacyStaticMethods.logErrorFormat("%s - Unable to open database (%s).", this.logPrefix, e.getLocalizedMessage());
        }
    }

    protected void closeDataBase() {
        SQLiteDatabase sQLiteDatabase = this.database;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
    }

    protected void initDatabaseBacking(File file) {
        this._dbFile = file;
        synchronized (this.dbMutex) {
            preMigrate();
            openOrCreateDatabase();
            if (this.database != null) {
                postMigrate();
                initializeDatabase();
                prepareStatements();
            }
        }
    }

    protected final void resetDatabase(Exception exc) {
        LegacyStaticMethods.logErrorFormat("%s - Database in unrecoverable state (%s), resetting.", this.logPrefix, exc.getLocalizedMessage());
        synchronized (this.dbMutex) {
            if (this._dbFile.exists() && !this._dbFile.delete()) {
                LegacyStaticMethods.logErrorFormat("%s - Failed to delete database file(%s).", this.logPrefix, this._dbFile.getAbsolutePath());
                this.databaseStatus = DatabaseStatus.FATALERROR;
                return;
            }
            LegacyStaticMethods.logDebugFormat("%s - Database file(%s) was corrupt and had to be deleted.", this.logPrefix, this._dbFile.getAbsolutePath());
            openOrCreateDatabase();
            initializeDatabase();
            prepareStatements();
            postReset();
        }
    }

    protected static class CorruptedDatabaseException extends Exception {
        protected CorruptedDatabaseException(String str) {
            super(str);
        }
    }
}
