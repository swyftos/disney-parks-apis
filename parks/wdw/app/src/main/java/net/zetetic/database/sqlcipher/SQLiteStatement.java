package net.zetetic.database.sqlcipher;

import android.database.sqlite.SQLiteDatabaseCorruptException;
import r9.g;

/* JADX INFO: loaded from: classes7.dex */
public final class SQLiteStatement extends SQLiteProgram implements g {
    SQLiteStatement(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) {
        super(sQLiteDatabase, str, objArr, null);
    }

    public long d0() {
        b();
        try {
            try {
                long j = V().j(X(), M(), Q(), null);
                q();
                return j;
            } catch (SQLiteDatabaseCorruptException e) {
                b0(e);
                throw e;
            }
        } catch (Throwable th) {
            q();
            throw th;
        }
    }

    public void execute() {
        b();
        try {
            try {
                V().f(X(), M(), Q(), null);
                q();
            } catch (SQLiteDatabaseCorruptException e) {
                b0(e);
                throw e;
            }
        } catch (Throwable th) {
            q();
            throw th;
        }
    }

    public long r1() {
        b();
        try {
            try {
                long jI = V().i(X(), M(), Q(), null);
                q();
                return jI;
            } catch (SQLiteDatabaseCorruptException e) {
                b0(e);
                throw e;
            }
        } catch (Throwable th) {
            q();
            throw th;
        }
    }

    public String toString() {
        return "SQLiteProgram: " + X();
    }

    public int v() {
        b();
        try {
            try {
                int iG = V().g(X(), M(), Q(), null);
                q();
                return iG;
            } catch (SQLiteDatabaseCorruptException e) {
                b0(e);
                throw e;
            }
        } catch (Throwable th) {
            q();
            throw th;
        }
    }
}
