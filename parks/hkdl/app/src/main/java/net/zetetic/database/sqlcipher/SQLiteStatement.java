package net.zetetic.database.sqlcipher;

import android.database.sqlite.SQLiteDatabaseCorruptException;
import k9.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class SQLiteStatement extends SQLiteProgram implements g {
    SQLiteStatement(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) {
        super(sQLiteDatabase, str, objArr, null);
    }

    public long O() {
        a();
        try {
            try {
                long j = B().j(F(), s(), y(), null);
                f();
                return j;
            } catch (SQLiteDatabaseCorruptException e) {
                M(e);
                throw e;
            }
        } catch (Throwable th) {
            f();
            throw th;
        }
    }

    public void execute() {
        a();
        try {
            try {
                B().f(F(), s(), y(), null);
                f();
            } catch (SQLiteDatabaseCorruptException e) {
                M(e);
                throw e;
            }
        } catch (Throwable th) {
            f();
            throw th;
        }
    }

    public int r() {
        a();
        try {
            try {
                int iG = B().g(F(), s(), y(), null);
                f();
                return iG;
            } catch (SQLiteDatabaseCorruptException e) {
                M(e);
                throw e;
            }
        } catch (Throwable th) {
            f();
            throw th;
        }
    }

    public String toString() {
        return "SQLiteProgram: " + F();
    }

    public long u1() {
        a();
        try {
            try {
                long jI = B().i(F(), s(), y(), null);
                f();
                return jI;
            } catch (SQLiteDatabaseCorruptException e) {
                M(e);
                throw e;
            }
        } catch (Throwable th) {
            f();
            throw th;
        }
    }
}
