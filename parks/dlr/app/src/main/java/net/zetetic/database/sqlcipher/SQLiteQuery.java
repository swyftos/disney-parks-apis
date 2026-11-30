package net.zetetic.database.sqlcipher;

import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import net.zetetic.database.CursorWindow;
import net.zetetic.database.Logger;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SQLiteQuery extends SQLiteProgram {
    private final CancellationSignal i;

    SQLiteQuery(SQLiteDatabase sQLiteDatabase, String str, CancellationSignal cancellationSignal) {
        super(sQLiteDatabase, str, null, cancellationSignal);
        this.i = cancellationSignal;
    }

    int Y(CursorWindow cursorWindow, int i, int i2, boolean z) {
        b();
        try {
            try {
                cursorWindow.b();
                try {
                    try {
                        int iH = Q().h(V(), K(), cursorWindow, i, i2, z, O(), this.i);
                        cursorWindow.q();
                        q();
                        return iH;
                    } catch (SQLiteDatabaseCorruptException e) {
                        e = e;
                        SQLiteDatabaseCorruptException sQLiteDatabaseCorruptException = e;
                        W(sQLiteDatabaseCorruptException);
                        throw sQLiteDatabaseCorruptException;
                    } catch (SQLiteException e2) {
                        e = e2;
                        SQLiteException sQLiteException = e;
                        Logger.b("SQLiteQuery", "exception: " + sQLiteException.getMessage() + "; query: " + V());
                        throw sQLiteException;
                    }
                } catch (SQLiteDatabaseCorruptException e3) {
                    e = e3;
                } catch (SQLiteException e4) {
                    e = e4;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    cursorWindow.q();
                    throw th2;
                }
            } catch (Throwable th3) {
                q();
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public String toString() {
        return "SQLiteQuery: " + V();
    }
}
