package net.zetetic.database.sqlcipher;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.Logger;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class SQLiteOpenHelper implements r9.d {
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

    private static byte[] b(String str) {
        if (str == null || str.length() == 0) {
            return new byte[0];
        }
        ByteBuffer byteBufferEncode = Charset.forName(ViewAndSignAgreementFragment.UTF_8).encode(CharBuffer.wrap(str));
        byte[] bArr = new byte[byteBufferEncode.limit()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    private SQLiteDatabase c(boolean z) {
        SQLiteDatabase sQLiteDatabase = this.f;
        if (sQLiteDatabase != null) {
            if (!sQLiteDatabase.isOpen()) {
                this.f = null;
            } else if (!z || !this.f.d0()) {
                return this.f;
            }
        }
        if (this.h) {
            throw new IllegalStateException("getDatabase called recursively");
        }
        SQLiteDatabase sQLiteDatabaseP0 = this.f;
        try {
            this.h = true;
            if (sQLiteDatabaseP0 == null) {
                String path = this.b;
                if (path == null) {
                    sQLiteDatabaseP0 = SQLiteDatabase.D(null);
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
                        sQLiteDatabaseP0 = SQLiteDatabase.p0(str, this.g, this.c, this.i ? 805306368 : 268435456, this.j, this.k);
                    } catch (SQLiteException e) {
                        if (z) {
                            throw e;
                        }
                        Logger.c(l, "Couldn't open " + this.b + " for writing (will try read-only):", e);
                        sQLiteDatabaseP0 = SQLiteDatabase.p0(this.a.getDatabasePath(this.b).getPath(), this.g, this.c, 1, this.j, this.k);
                    }
                }
            } else if (z && sQLiteDatabaseP0.d0()) {
                sQLiteDatabaseP0.J0();
            }
            w(sQLiteDatabaseP0);
            int version = sQLiteDatabaseP0.getVersion();
            if (version != this.d) {
                if (sQLiteDatabaseP0.d0()) {
                    throw new SQLiteException("Can't upgrade read-only database from version " + sQLiteDatabaseP0.getVersion() + " to " + this.d + ": " + this.b);
                }
                if (version > 0 && version < this.e) {
                    File file2 = new File(sQLiteDatabaseP0.getPath());
                    u(sQLiteDatabaseP0);
                    sQLiteDatabaseP0.close();
                    if (SQLiteDatabase.K(file2)) {
                        this.h = false;
                        SQLiteDatabase sQLiteDatabaseC = c(z);
                        this.h = false;
                        if (sQLiteDatabaseP0 != this.f) {
                            sQLiteDatabaseP0.close();
                        }
                        return sQLiteDatabaseC;
                    }
                    throw new IllegalStateException("Unable to delete obsolete database " + this.b + " with version " + version);
                }
                sQLiteDatabaseP0.beginTransaction();
                try {
                    if (version == 0) {
                        D(sQLiteDatabaseP0);
                    } else {
                        int i = this.d;
                        if (version > i) {
                            H(sQLiteDatabaseP0, version, i);
                        } else {
                            O(sQLiteDatabaseP0, version, i);
                        }
                    }
                    sQLiteDatabaseP0.z1(this.d);
                    sQLiteDatabaseP0.Y0();
                    sQLiteDatabaseP0.g1();
                } catch (Throwable th) {
                    sQLiteDatabaseP0.g1();
                    throw th;
                }
            }
            K(sQLiteDatabaseP0);
            if (sQLiteDatabaseP0.d0()) {
                Logger.h(l, "Opened " + this.b + " in read-only mode");
            }
            this.f = sQLiteDatabaseP0;
            this.h = false;
            return sQLiteDatabaseP0;
        } catch (Throwable th2) {
            this.h = false;
            if (sQLiteDatabaseP0 == null || sQLiteDatabaseP0 == this.f) {
                throw th2;
            }
            sQLiteDatabaseP0.close();
            throw th2;
        }
    }

    public abstract void D(SQLiteDatabase sQLiteDatabase);

    public void H(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new SQLiteException("Can't downgrade database from version " + i + " to " + i2);
    }

    public void K(SQLiteDatabase sQLiteDatabase) {
    }

    public abstract void O(SQLiteDatabase sQLiteDatabase, int i, int i2);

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

    public String getDatabaseName() {
        return this.b;
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase sQLiteDatabaseC;
        synchronized (this) {
            sQLiteDatabaseC = c(false);
        }
        return sQLiteDatabaseC;
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase sQLiteDatabaseC;
        synchronized (this) {
            sQLiteDatabaseC = c(true);
        }
        return sQLiteDatabaseC;
    }

    public void setWriteAheadLoggingEnabled(boolean z) {
        synchronized (this) {
            try {
                if (this.i != z) {
                    SQLiteDatabase sQLiteDatabase = this.f;
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen() && !this.f.d0()) {
                        if (z) {
                            this.f.X0();
                        } else {
                            this.f.t();
                        }
                    }
                    this.i = z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u(SQLiteDatabase sQLiteDatabase) {
    }

    public void w(SQLiteDatabase sQLiteDatabase) {
    }

    public SQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i, DatabaseErrorHandler databaseErrorHandler) {
        this(context, str, cursorFactory, i, 0, databaseErrorHandler);
    }

    public SQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i, int i2, DatabaseErrorHandler databaseErrorHandler) {
        this(context, str, new byte[0], cursorFactory, i, i2, databaseErrorHandler, (SQLiteDatabaseHook) null, false);
    }

    public SQLiteOpenHelper(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i, int i2, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z) {
        this(context, str, b(str2), cursorFactory, i, i2, databaseErrorHandler, sQLiteDatabaseHook, z);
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
