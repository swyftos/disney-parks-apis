package net.zetetic.database.sqlcipher;

import android.database.sqlite.SQLiteDatabaseCorruptException;
import r9.g;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SQLiteStatement extends SQLiteProgram implements g {
    SQLiteStatement(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) {
        super(sQLiteDatabase, str, objArr, null);
    }

    public long Y() {
        b();
        try {
            try {
                long j = Q().j(V(), K(), O(), null);
                q();
                return j;
            } catch (SQLiteDatabaseCorruptException e) {
                W(e);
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
                Q().f(V(), K(), O(), null);
                q();
            } catch (SQLiteDatabaseCorruptException e) {
                W(e);
                throw e;
            }
        } catch (Throwable th) {
            q();
            throw th;
        }
    }

    public String toString() {
        return "SQLiteProgram: " + V();
    }

    public int v() {
        b();
        try {
            try {
                int iG = Q().g(V(), K(), O(), null);
                q();
                return iG;
            } catch (SQLiteDatabaseCorruptException e) {
                W(e);
                throw e;
            }
        } catch (Throwable th) {
            q();
            throw th;
        }
    }

    public long x1() {
        b();
        try {
            try {
                long jI = Q().i(V(), K(), O(), null);
                q();
                return jI;
            } catch (SQLiteDatabaseCorruptException e) {
                W(e);
                throw e;
            }
        } catch (Throwable th) {
            q();
            throw th;
        }
    }
}
