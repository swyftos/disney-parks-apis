package net.zetetic.database.sqlcipher;

import java.util.HashMap;
import java.util.Map;
import net.zetetic.database.AbstractWindowedCursor;
import net.zetetic.database.CursorWindow;
import net.zetetic.database.DatabaseUtils;
import net.zetetic.database.Logger;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class SQLiteCursor extends AbstractWindowedCursor {
    private static boolean s = false;
    private final String l;
    private final String[] m;
    private final SQLiteQuery n;
    private final SQLiteCursorDriver o;
    private int p;
    private int q;
    private Map<String, Integer> r;

    @Deprecated
    public SQLiteCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        this(sQLiteCursorDriver, str, sQLiteQuery);
    }

    private void D(String str) {
        int i = CursorWindow.f;
        if (s) {
            H();
            s = false;
        }
        CursorWindow cursorWindowU = u();
        if (cursorWindowU == null) {
            w(new CursorWindow(str, i));
        } else {
            cursorWindowU.u();
        }
    }

    private void H() {
        w(null);
    }

    private void K(int i) {
        D(O().getPath());
        try {
            if (this.p != -1) {
                this.n.Y(this.k, DatabaseUtils.a(i, this.q), i, false);
                return;
            }
            this.p = this.n.Y(this.k, DatabaseUtils.a(i, 0), i, true);
            this.q = this.k.W();
            if (Logger.f("SQLiteCursor", 3)) {
                Logger.a("SQLiteCursor", "received count(*) from native_fill_window: " + this.p);
            }
        } catch (RuntimeException e) {
            H();
            throw e;
        }
    }

    public SQLiteDatabase O() {
        return this.n.P();
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        synchronized (this) {
            this.n.close();
            this.o.cursorClosed();
        }
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public void deactivate() {
        super.deactivate();
        this.o.cursorDeactivated();
    }

    @Override // net.zetetic.database.AbstractCursor
    protected void finalize() {
        try {
            if (this.k != null) {
                close();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public int getColumnIndex(String str) {
        if (this.r == null) {
            String[] strArr = this.m;
            int length = strArr.length;
            HashMap map = new HashMap(length, 1.0f);
            for (int i = 0; i < length; i++) {
                map.put(strArr[i], Integer.valueOf(i));
            }
            this.r = map;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            Logger.c("SQLiteCursor", "requesting column name with table name -- " + str, new Exception());
            str = str.substring(iLastIndexOf + 1);
        }
        Integer num = this.r.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.m;
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        if (this.p == -1) {
            K(0);
        }
        return this.p;
    }

    @Override // net.zetetic.database.AbstractCursor
    public boolean onMove(int i, int i2) {
        CursorWindow cursorWindow = this.k;
        if (cursorWindow != null && i2 >= cursorWindow.b0() && i2 < this.k.b0() + this.k.W()) {
            return true;
        }
        K(i2);
        return true;
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public boolean requery() {
        if (isClosed()) {
            return false;
        }
        synchronized (this) {
            try {
                if (!this.n.P().isOpen()) {
                    return false;
                }
                CursorWindow cursorWindow = this.k;
                if (cursorWindow != null) {
                    cursorWindow.u();
                }
                this.a = -1;
                this.p = -1;
                this.o.cursorRequeried(this);
                try {
                    return super.requery();
                } catch (IllegalStateException e) {
                    Logger.i("SQLiteCursor", "requery() failed " + e.getMessage(), e);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // net.zetetic.database.AbstractWindowedCursor
    public void w(CursorWindow cursorWindow) {
        super.w(cursorWindow);
        this.p = -1;
    }

    public SQLiteCursor(SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        this.p = -1;
        if (sQLiteQuery == null) {
            throw new IllegalArgumentException("query object cannot be null");
        }
        this.o = sQLiteCursorDriver;
        this.l = str;
        this.r = null;
        this.n = sQLiteQuery;
        this.m = sQLiteQuery.getColumnNames();
    }
}
