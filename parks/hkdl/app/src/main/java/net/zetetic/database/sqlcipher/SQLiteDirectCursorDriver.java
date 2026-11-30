package net.zetetic.database.sqlcipher;

import android.database.Cursor;
import android.os.CancellationSignal;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class SQLiteDirectCursorDriver implements SQLiteCursorDriver {
    private final SQLiteDatabase a;
    private final String b;
    private final String c;
    private final CancellationSignal d;
    private SQLiteQuery e;

    public SQLiteDirectCursorDriver(SQLiteDatabase sQLiteDatabase, String str, String str2, CancellationSignal cancellationSignal) {
        this.a = sQLiteDatabase;
        this.b = str2;
        this.c = str;
        this.d = cancellationSignal;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public Cursor a(SQLiteDatabase.CursorFactory cursorFactory, String[] strArr) {
        SQLiteQuery sQLiteQuery = new SQLiteQuery(this.a, this.c, this.d);
        try {
            sQLiteQuery.l(strArr);
            Cursor sQLiteCursor = cursorFactory == null ? new SQLiteCursor(this, this.b, sQLiteQuery) : cursorFactory.a(this.a, this, this.b, sQLiteQuery);
            this.e = sQLiteQuery;
            return sQLiteCursor;
        } catch (RuntimeException e) {
            sQLiteQuery.close();
            throw e;
        }
    }

    public Cursor b(SQLiteDatabase.CursorFactory cursorFactory, Object... objArr) {
        SQLiteQuery sQLiteQuery = new SQLiteQuery(this.a, this.c, this.d);
        try {
            sQLiteQuery.k(objArr);
            Cursor sQLiteCursor = cursorFactory == null ? new SQLiteCursor(this, this.b, sQLiteQuery) : cursorFactory.a(this.a, this, this.b, sQLiteQuery);
            this.e = sQLiteQuery;
            return sQLiteCursor;
        } catch (RuntimeException e) {
            sQLiteQuery.close();
            throw e;
        }
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public void cursorClosed() {
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public void cursorDeactivated() {
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public void cursorRequeried(Cursor cursor) {
    }

    public String toString() {
        return "SQLiteDirectCursorDriver: " + this.c;
    }
}
