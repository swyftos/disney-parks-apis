package com.adobe.marketing.mobile;

import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
abstract class LegacyAbstractHitDatabase extends LegacyAbstractDatabaseBacking {
    protected String dbCreateStatement;
    protected long lastHitTimestamp;
    protected long numberOfUnsentHits;
    protected boolean bgThreadActive = false;
    protected final Object backgroundMutex = new Object();

    LegacyAbstractHitDatabase() {
    }

    protected Hit selectOldestHit() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("getFirstHitInQueue must be overwritten");
    }

    protected Runnable workerThread() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("workerThread must be overwritten");
    }

    @Override // com.adobe.marketing.mobile.LegacyAbstractDatabaseBacking
    protected void initializeDatabase() {
        try {
            SQLiteDatabase sQLiteDatabase = this.database;
            String str = this.dbCreateStatement;
            if (!(sQLiteDatabase instanceof SQLiteDatabase)) {
                sQLiteDatabase.execSQL(str);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str);
            }
        } catch (SQLException e) {
            LegacyStaticMethods.logErrorFormat("%s - Unable to create database due to a sql error (%s)", this.logPrefix, e.getLocalizedMessage());
        } catch (NullPointerException e2) {
            LegacyStaticMethods.logErrorFormat("%s - Unable to create database due to an invalid path (%s)", this.logPrefix, e2.getLocalizedMessage());
        } catch (Exception e3) {
            LegacyStaticMethods.logErrorFormat("%s - Unable to create database due to an unexpected error (%s)", this.logPrefix, e3.getLocalizedMessage());
        }
    }

    protected void deleteHit(String str) throws LegacyAbstractDatabaseBacking.CorruptedDatabaseException {
        if (str == null || str.trim().length() == 0) {
            LegacyStaticMethods.logDebugFormat("%s - Unable to delete hit due to an invalid parameter", this.logPrefix);
            return;
        }
        synchronized (this.dbMutex) {
            try {
                try {
                    SQLiteDatabase sQLiteDatabase = this.database;
                    String[] strArr = {str};
                    if (sQLiteDatabase instanceof SQLiteDatabase) {
                        SQLiteInstrumentation.delete(sQLiteDatabase, "HITS", "ID = ?", strArr);
                    } else {
                        sQLiteDatabase.delete("HITS", "ID = ?", strArr);
                    }
                    this.numberOfUnsentHits--;
                } catch (NullPointerException e) {
                    LegacyStaticMethods.logErrorFormat("%s - Unable to delete hit due to an unopened database (%s)", this.logPrefix, e.getLocalizedMessage());
                }
            } catch (SQLException e2) {
                LegacyStaticMethods.logErrorFormat("%s - Unable to delete hit due to a sql error (%s)", this.logPrefix, e2.getLocalizedMessage());
                throw new LegacyAbstractDatabaseBacking.CorruptedDatabaseException("Unable to delete, database probably corrupted (" + e2.getLocalizedMessage() + ")");
            } catch (Exception e3) {
                LegacyStaticMethods.logErrorFormat("%s - Unable to delete hit due to an unexpected error (%s)", this.logPrefix, e3.getLocalizedMessage());
                throw new LegacyAbstractDatabaseBacking.CorruptedDatabaseException("Unexpected exception, database probably corrupted (" + e3.getLocalizedMessage() + ")");
            }
        }
    }

    protected void clearTrackingQueue() {
        synchronized (this.dbMutex) {
            try {
                SQLiteDatabase sQLiteDatabase = this.database;
                if (sQLiteDatabase instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.delete(sQLiteDatabase, "HITS", (String) null, (String[]) null);
                } else {
                    sQLiteDatabase.delete("HITS", null, null);
                }
                this.numberOfUnsentHits = 0L;
            } catch (SQLException e) {
                LegacyStaticMethods.logErrorFormat("%s - Unable to clear tracking queue due to a sql error (%s)", this.logPrefix, e.getLocalizedMessage());
            } catch (NullPointerException e2) {
                LegacyStaticMethods.logErrorFormat("%s - Unable to clear tracking queue due to an unopened database (%s)", this.logPrefix, e2.getLocalizedMessage());
            } catch (Exception e3) {
                LegacyStaticMethods.logErrorFormat("%s - Unable to clear tracking queue due to an unexpected error (%s)", this.logPrefix, e3.getLocalizedMessage());
            }
        }
    }

    protected void bringOnline() {
        if (this.bgThreadActive) {
            return;
        }
        this.bgThreadActive = true;
        synchronized (this.backgroundMutex) {
            new Thread(workerThread(), "ADBMobileBackgroundThread").start();
        }
    }

    protected void kick(boolean z) {
        if (LegacyMobileConfig.getInstance().getPrivacyStatus() != MobilePrivacyStatus.OPT_IN) {
            return;
        }
        bringOnline();
    }

    protected void forceKick() {
        kick(true);
    }

    protected long getTrackingQueueSize() {
        long jQueryNumEntries;
        synchronized (this.dbMutex) {
            try {
                jQueryNumEntries = DatabaseUtils.queryNumEntries(this.database, "HITS");
            } catch (SQLException e) {
                LegacyStaticMethods.logErrorFormat("%s - Unable to get tracking queue size due to a sql error (%s)", this.logPrefix, e.getLocalizedMessage());
                jQueryNumEntries = 0;
            } catch (NullPointerException e2) {
                LegacyStaticMethods.logErrorFormat("%s - Unable to get tracking queue size due to an unopened database (%s)", this.logPrefix, e2.getLocalizedMessage());
                jQueryNumEntries = 0;
            } catch (Exception e3) {
                LegacyStaticMethods.logErrorFormat("%s - Unable to get tracking queue size due to an unexpected error (%s)", this.logPrefix, e3.getLocalizedMessage());
                jQueryNumEntries = 0;
            }
        }
        return jQueryNumEntries;
    }

    @Override // com.adobe.marketing.mobile.LegacyAbstractDatabaseBacking
    protected void postReset() {
        this.numberOfUnsentHits = 0L;
    }

    protected static class Hit {
        String identifier;
        String postBody;
        String postType;
        int timeout;
        long timestamp;
        String urlFragment;

        protected Hit() {
        }
    }
}
