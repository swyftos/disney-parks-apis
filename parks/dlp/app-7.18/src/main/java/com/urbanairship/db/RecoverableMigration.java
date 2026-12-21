package com.urbanairship.db;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.urbanairship.UALog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class RecoverableMigration extends Migration {
    public abstract void tryMigrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase);

    public abstract void tryRecover(@NonNull SupportSQLiteDatabase supportSQLiteDatabase, @NonNull Exception exc);

    public RecoverableMigration(int i, int i2) {
        super(i, i2);
    }

    public void migrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
        try {
            tryMigrate(supportSQLiteDatabase);
            e = null;
        } catch (Exception e) {
            e = e;
            UALog.d(e, "Migration (%d to %d) failed!", new Object[]{Integer.valueOf(((Migration) this).startVersion), Integer.valueOf(((Migration) this).endVersion)});
        }
        if (e != null) {
            UALog.d("Attempting to recover (%d to %d) migration!", new Object[]{Integer.valueOf(((Migration) this).startVersion), Integer.valueOf(((Migration) this).endVersion)});
            tryRecover(supportSQLiteDatabase, e);
        }
    }
}
