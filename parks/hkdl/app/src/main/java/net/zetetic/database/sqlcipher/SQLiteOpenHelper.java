package net.zetetic.database.sqlcipher;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.Logger;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class SQLiteOpenHelper implements k9.d {
    private static final String l = "SQLiteOpenHelper";
    private final Context a;
    private final String b;
    private final SQLiteDatabase.CursorFactory c;
    private final int d;
    private final int e;
    private SQLiteDatabase f;
    private byte[] g;
    private boolean h;
    private boolean i;
    private final DatabaseErrorHandler j;
    private final SQLiteDatabaseHook k;

    public SQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        this(context, str, cursorFactory, i, null);
    }

    private static byte[] a(String str) {
        if (str == null || str.length() == 0) {
            return new byte[0];
        }
        ByteBuffer byteBufferEncode = Charset.forName(Constants.UTF_8).encode(CharBuffer.wrap(str));
        byte[] bArr = new byte[byteBufferEncode.limit()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    private SQLiteDatabase b(boolean z) {
        SQLiteDatabase sQLiteDatabase = this.f;
        if (sQLiteDatabase != null) {
            if (!sQLiteDatabase.isOpen()) {
                this.f = null;
            } else if (!z || !this.f.V()) {
                return this.f;
            }
        }
        if (this.h) {
            throw new IllegalStateException("getDatabase called recursively");
        }
        SQLiteDatabase sQLiteDatabaseI0 = this.f;
        try {
            this.h = true;
            if (sQLiteDatabaseI0 == null) {
                String path = this.b;
                if (path == null) {
                    sQLiteDatabaseI0 = SQLiteDatabase.l(null);
                } else {
                    try {
                        if (!path.startsWith("file:")) {
                            path = this.a.getDatabasePath(path).getPath();
                        }
                        String str = path;
                        File file = new File(new File(str).getParent());
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        sQLiteDatabaseI0 = SQLiteDatabase.i0(str, this.g, this.c, this.i ? 805306368 : 268435456, this.j, this.k);
                    } catch (SQLiteException e) {
                        if (z) {
                            throw e;
                        }
                        Logger.c(l, "Couldn't open " + this.b + " for writing (will try read-only):", e);
                        sQLiteDatabaseI0 = SQLiteDatabase.i0(this.a.getDatabasePath(this.b).getPath(), this.g, this.c, 1, this.j, this.k);
                    }
                }
            } else if (z && sQLiteDatabaseI0.V()) {
                sQLiteDatabaseI0.o0();
            }
            l(sQLiteDatabaseI0);
            int version = sQLiteDatabaseI0.getVersion();
            if (version != this.d) {
                if (sQLiteDatabaseI0.V()) {
                    throw new SQLiteException("Can't upgrade read-only database from version " + sQLiteDatabaseI0.getVersion() + " to " + this.d + ": " + this.b);
                }
                if (version > 0 && version < this.e) {
                    File file2 = new File(sQLiteDatabaseI0.getPath());
                    k(sQLiteDatabaseI0);
                    sQLiteDatabaseI0.close();
                    if (SQLiteDatabase.s(file2)) {
                        this.h = false;
                        SQLiteDatabase sQLiteDatabaseB = b(z);
                        this.h = false;
                        if (sQLiteDatabaseI0 != this.f) {
                            sQLiteDatabaseI0.close();
                        }
                        return sQLiteDatabaseB;
                    }
                    throw new IllegalStateException("Unable to delete obsolete database " + this.b + " with version " + version);
                }
                sQLiteDatabaseI0.beginTransaction();
                try {
                    if (version == 0) {
                        q(sQLiteDatabaseI0);
                    } else {
                        int i = this.d;
                        if (version > i) {
                            s(sQLiteDatabaseI0, version, i);
                        } else {
                            A(sQLiteDatabaseI0, version, i);
                        }
                    }
                    sQLiteDatabaseI0.A1(this.d);
                    sQLiteDatabaseI0.X0();
                    sQLiteDatabaseI0.c1();
                } catch (Throwable th) {
                    sQLiteDatabaseI0.c1();
                    throw th;
                }
            }
            y(sQLiteDatabaseI0);
            if (sQLiteDatabaseI0.V()) {
                Logger.h(l, "Opened " + this.b + " in read-only mode");
            }
            this.f = sQLiteDatabaseI0;
            this.h = false;
            return sQLiteDatabaseI0;
        } catch (Throwable th2) {
            this.h = false;
            if (sQLiteDatabaseI0 == null || sQLiteDatabaseI0 == this.f) {
                throw th2;
            }
            sQLiteDatabaseI0.close();
            throw th2;
        }
    }

    public abstract void A(SQLiteDatabase sQLiteDatabase, int i, int i2);

    public synchronized void close() {
        if (this.h) {
            throw new IllegalStateException("Closed during initialization");
        }
        SQLiteDatabase sQLiteDatabase = this.f;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            this.f.close();
            this.f = null;
        }
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase sQLiteDatabaseB;
        synchronized (this) {
            sQLiteDatabaseB = b(false);
        }
        return sQLiteDatabaseB;
    }

    public String getDatabaseName() {
        return this.b;
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase sQLiteDatabaseB;
        synchronized (this) {
            sQLiteDatabaseB = b(true);
        }
        return sQLiteDatabaseB;
    }

    public void k(SQLiteDatabase sQLiteDatabase) {
    }

    public void l(SQLiteDatabase sQLiteDatabase) {
    }

    public abstract void q(SQLiteDatabase sQLiteDatabase);

    public void s(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new SQLiteException("Can't downgrade database from version " + i + " to " + i2);
    }

    public void setWriteAheadLoggingEnabled(boolean z) {
        synchronized (this) {
            try {
                if (this.i != z) {
                    SQLiteDatabase sQLiteDatabase = this.f;
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen() && !this.f.V()) {
                        if (z) {
                            this.f.W0();
                        } else {
                            this.f.o();
                        }
                    }
                    this.i = z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void y(SQLiteDatabase sQLiteDatabase) {
    }

    public SQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i, DatabaseErrorHandler databaseErrorHandler) {
        this(context, str, cursorFactory, i, 0, databaseErrorHandler);
    }

    public SQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i, int i2, DatabaseErrorHandler databaseErrorHandler) {
        this(context, str, new byte[0], cursorFactory, i, i2, databaseErrorHandler, (SQLiteDatabaseHook) null, false);
    }

    public SQLiteOpenHelper(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i, int i2, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z) {
        this(context, str, a(str2), cursorFactory, i, i2, databaseErrorHandler, sQLiteDatabaseHook, z);
    }

    public SQLiteOpenHelper(Context context, String str, byte[] bArr, SQLiteDatabase.CursorFactory cursorFactory, int i, int i2, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z) {
        if (i >= 1) {
            this.a = context;
            this.b = str;
            this.g = bArr;
            this.c = cursorFactory;
            this.d = i;
            this.j = databaseErrorHandler;
            this.k = sQLiteDatabaseHook;
            this.i = z;
            this.e = Math.max(0, i2);
            return;
        }
        throw new IllegalArgumentException("Version must be >= 1, was " + i);
    }
}
