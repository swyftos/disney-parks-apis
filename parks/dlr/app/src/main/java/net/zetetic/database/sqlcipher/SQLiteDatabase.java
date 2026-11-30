package net.zetetic.database.sqlcipher;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import android.os.Looper;
import android.text.TextUtils;
import android.util.EventLog;
import android.util.Pair;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.DatabaseUtils;
import net.zetetic.database.DefaultDatabaseErrorHandler;
import net.zetetic.database.Logger;
import r9.f;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Instrumented
public final class SQLiteDatabase extends SQLiteClosable implements r9.c {
    private static WeakHashMap<SQLiteDatabase, Object> j = new WeakHashMap<>();
    private static final String[] k = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    private final CursorFactory c;
    private final DatabaseErrorHandler d;
    private final SQLiteDatabaseConfiguration g;
    private SQLiteConnectionPool h;
    private boolean i;
    private final ThreadLocal<SQLiteSession> b = new ThreadLocal<SQLiteSession>() { // from class: net.zetetic.database.sqlcipher.SQLiteDatabase.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SQLiteSession initialValue() {
            return SQLiteDatabase.this.H();
        }
    };
    private final Object e = new Object();
    private final CloseGuard f = CloseGuard.b();

    /* JADX INFO: renamed from: net.zetetic.database.sqlcipher.SQLiteDatabase$2, reason: invalid class name */
    class AnonymousClass2 implements SQLiteTransactionListener {
        final /* synthetic */ android.database.sqlite.SQLiteTransactionListener a;

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void onBegin() {
            this.a.onBegin();
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void onCommit() {
            this.a.onCommit();
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void onRollback() {
            this.a.onRollback();
        }
    }

    /* JADX INFO: renamed from: net.zetetic.database.sqlcipher.SQLiteDatabase$3, reason: invalid class name */
    class AnonymousClass3 implements SQLiteTransactionListener {
        final /* synthetic */ android.database.sqlite.SQLiteTransactionListener a;

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void onBegin() {
            this.a.onBegin();
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void onCommit() {
            this.a.onCommit();
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
        public void onRollback() {
            this.a.onRollback();
        }
    }

    public interface CursorFactory {
        Cursor a(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery);
    }

    public interface CustomFunction {
        void a(String[] strArr);
    }

    private SQLiteDatabase(String str, byte[] bArr, int i, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        this.c = cursorFactory;
        this.d = databaseErrorHandler == null ? new DefaultDatabaseErrorHandler() : databaseErrorHandler;
        this.g = new SQLiteDatabaseConfiguration(str, i, bArr, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase D(CursorFactory cursorFactory) {
        return n0(":memory:", cursorFactory, 268435456);
    }

    public static boolean K(File file) {
        if (file == null) {
            throw new IllegalArgumentException("file must not be null");
        }
        boolean zDelete = file.delete() | new File(file.getPath() + "-journal").delete() | new File(file.getPath() + "-shm").delete() | new File(file.getPath() + "-wal").delete();
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            final String str = file.getName() + "-mj";
            File[] fileArrListFiles = parentFile.listFiles(new FileFilter() { // from class: net.zetetic.database.sqlcipher.SQLiteDatabase.4
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    return file2.getName().startsWith(str);
                }
            });
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    zDelete |= file2.delete();
                }
            }
        }
        return zDelete;
    }

    private void K0() {
        if (this.h != null) {
            return;
        }
        throw new IllegalStateException("The database '" + this.g.b + "' is not open.");
    }

    private void O(boolean z) {
        SQLiteConnectionPool sQLiteConnectionPool;
        synchronized (this.e) {
            try {
                CloseGuard closeGuard = this.f;
                if (closeGuard != null) {
                    if (z) {
                        closeGuard.d();
                    }
                    this.f.a();
                }
                sQLiteConnectionPool = this.h;
                this.h = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        synchronized (j) {
            j.remove(this);
        }
        if (sQLiteConnectionPool != null) {
            sQLiteConnectionPool.close();
        }
    }

    private int P(String str, Object[] objArr) throws SQLException {
        boolean z;
        b();
        try {
            if (DatabaseUtils.b(str) == 3) {
                synchronized (this.e) {
                    try {
                        if (this.i) {
                            z = false;
                        } else {
                            z = true;
                            this.i = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    t();
                }
            }
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, str, objArr);
            try {
                int iV = sQLiteStatement.v();
                sQLiteStatement.close();
                q();
                return iV;
            } catch (Throwable th2) {
                sQLiteStatement.close();
                throw th2;
            }
        } catch (Throwable th3) {
            q();
            throw th3;
        }
    }

    public static boolean Y() {
        return SQLiteConnection.u();
    }

    private static boolean c0() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null && looperMyLooper == Looper.getMainLooper();
    }

    private boolean j0() {
        return (this.g.c & 1) == 1;
    }

    public static SQLiteDatabase n0(String str, CursorFactory cursorFactory, int i) {
        return o0(str, cursorFactory, i, null);
    }

    public static SQLiteDatabase o0(String str, CursorFactory cursorFactory, int i, DatabaseErrorHandler databaseErrorHandler) {
        return p0(str, new byte[0], cursorFactory, i, databaseErrorHandler, null);
    }

    private void open() {
        try {
            try {
                r0();
            } catch (SQLiteDatabaseCorruptException e) {
                k0(e);
                r0();
            }
        } catch (SQLiteException e2) {
            Logger.c("SQLiteDatabase", "Failed to open database '" + Q() + "'.", e2);
            close();
            throw e2;
        }
    }

    public static SQLiteDatabase p0(String str, byte[] bArr, CursorFactory cursorFactory, int i, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        SQLiteDatabase sQLiteDatabase = new SQLiteDatabase(str, bArr, i, cursorFactory, databaseErrorHandler, sQLiteDatabaseHook);
        sQLiteDatabase.open();
        return sQLiteDatabase;
    }

    private void r0() {
        synchronized (this.e) {
            this.h = SQLiteConnectionPool.Y(this.g);
            this.f.c("close");
        }
        synchronized (j) {
            j.put(this, null);
        }
    }

    private void u(SQLiteTransactionListener sQLiteTransactionListener, boolean z) {
        b();
        try {
            W().b(z ? 2 : 1, sQLiteTransactionListener, V(false), null);
        } finally {
            q();
        }
    }

    public Cursor A0(CursorFactory cursorFactory, String str, String[] strArr, String str2, CancellationSignal cancellationSignal) {
        b();
        try {
            SQLiteDirectCursorDriver sQLiteDirectCursorDriver = new SQLiteDirectCursorDriver(this, str, str2, cancellationSignal);
            if (cursorFactory == null) {
                cursorFactory = this.c;
            }
            return sQLiteDirectCursorDriver.a(cursorFactory, strArr);
        } finally {
            q();
        }
    }

    public void G0(String str) throws SQLException {
        P(str, null);
    }

    SQLiteSession H() {
        SQLiteConnectionPool sQLiteConnectionPool;
        synchronized (this.e) {
            K0();
            sQLiteConnectionPool = this.h;
        }
        return new SQLiteSession(sQLiteConnectionPool);
    }

    public void J0() {
        synchronized (this.e) {
            try {
                K0();
                if (j0()) {
                    SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.g;
                    int i = sQLiteDatabaseConfiguration.c;
                    sQLiteDatabaseConfiguration.c = i & (-2);
                    try {
                        this.h.c0(sQLiteDatabaseConfiguration);
                    } catch (RuntimeException e) {
                        this.g.c = i;
                        throw e;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Cursor J1(f fVar, CancellationSignal cancellationSignal) {
        b();
        try {
            String strB = fVar.b();
            SQLiteDirectCursorDriver sQLiteDirectCursorDriver = new SQLiteDirectCursorDriver(this, strB, "", cancellationSignal);
            SQLiteQuery sQLiteQuery = new SQLiteQuery(this, strB, cancellationSignal);
            fVar.c(sQLiteQuery);
            return new SQLiteCursor(sQLiteDirectCursorDriver, "", sQLiteQuery);
        } finally {
            q();
        }
    }

    public Cursor L1(f fVar) {
        return J1(fVar, null);
    }

    public int M1(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        int length = objArr == null ? 0 : objArr.length;
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            strArr[i2] = objArr[i2].toString();
        }
        return N0(str, contentValues, str2, strArr, i);
    }

    public int N0(String str, ContentValues contentValues, String str2, String[] strArr, int i) {
        if (contentValues == null || contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        b();
        try {
            StringBuilder sb = new StringBuilder(120);
            sb.append("UPDATE ");
            sb.append(k[i]);
            sb.append(str);
            sb.append(" SET ");
            int size = contentValues.size();
            int length = strArr == null ? size : strArr.length + size;
            Object[] objArr = new Object[length];
            int i2 = 0;
            for (String str3 : contentValues.keySet()) {
                sb.append(i2 > 0 ? "," : "");
                sb.append(str3);
                objArr[i2] = contentValues.get(str3);
                sb.append("=?");
                i2++;
            }
            if (strArr != null) {
                for (int i3 = size; i3 < length; i3++) {
                    objArr[i3] = strArr[i3 - size];
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                sb.append(" WHERE ");
                sb.append(str2);
            }
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, sb.toString(), objArr);
            try {
                int iV = sQLiteStatement.v();
                sQLiteStatement.close();
                q();
                return iV;
            } catch (Throwable th) {
                sQLiteStatement.close();
                throw th;
            }
        } catch (Throwable th2) {
            q();
            throw th2;
        }
    }

    public Cursor P1(String str) {
        return v0(str, new Object[0]);
    }

    String Q() {
        String str;
        synchronized (this.e) {
            str = this.g.b;
        }
        return str;
    }

    int V(boolean z) {
        int i = z ? 1 : 2;
        return c0() ? i | 4 : i;
    }

    SQLiteSession W() {
        return this.b.get();
    }

    public boolean X0() {
        synchronized (this.e) {
            try {
                K0();
                if ((this.g.c & 536870912) != 0) {
                    return true;
                }
                if (j0()) {
                    return false;
                }
                if (this.g.a()) {
                    Logger.e("SQLiteDatabase", "can't enable WAL for memory databases.");
                    return false;
                }
                if (this.i) {
                    if (Logger.f("SQLiteDatabase", 3)) {
                        Logger.a("SQLiteDatabase", "this database: " + this.g.b + " has attached databases. can't  enable WAL.");
                    }
                    return false;
                }
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.g;
                sQLiteDatabaseConfiguration.c = 536870912 | sQLiteDatabaseConfiguration.c;
                try {
                    this.h.c0(sQLiteDatabaseConfiguration);
                    return true;
                } catch (RuntimeException e) {
                    this.g.c &= -536870913;
                    throw e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Y0() {
        b();
        try {
            W().q();
        } finally {
            q();
        }
    }

    public void a1(String str, Object[] objArr) throws SQLException {
        if (objArr == null) {
            throw new IllegalArgumentException("Empty bindArgs");
        }
        P(str, objArr);
    }

    public boolean a2() {
        boolean z;
        synchronized (this.e) {
            K0();
            z = (this.g.c & 536870912) != 0;
        }
        return z;
    }

    public long b0(String str, String str2, ContentValues contentValues, int i) {
        Object[] objArr;
        b();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("INSERT");
            sb.append(k[i]);
            sb.append(" INTO ");
            sb.append(str);
            sb.append('(');
            int i2 = 0;
            int size = (contentValues == null || contentValues.size() <= 0) ? 0 : contentValues.size();
            if (size > 0) {
                objArr = new Object[size];
                int i3 = 0;
                for (String str3 : contentValues.keySet()) {
                    sb.append(i3 > 0 ? "," : "");
                    sb.append(str3);
                    objArr[i3] = contentValues.get(str3);
                    i3++;
                }
                sb.append(')');
                sb.append(" VALUES (");
                while (i2 < size) {
                    sb.append(i2 > 0 ? ",?" : "?");
                    i2++;
                }
            } else {
                sb.append(str2 + ") VALUES (NULL");
                objArr = null;
            }
            sb.append(')');
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, sb.toString(), objArr);
            try {
                long jX1 = sQLiteStatement.x1();
                sQLiteStatement.close();
                q();
                return jX1;
            } catch (Throwable th) {
                sQLiteStatement.close();
                throw th;
            }
        } catch (Throwable th2) {
            q();
            throw th2;
        }
    }

    public void beginTransaction() {
        u(null, true);
    }

    public boolean d0() {
        boolean zJ0;
        synchronized (this.e) {
            zJ0 = j0();
        }
        return zJ0;
    }

    protected void finalize() throws Throwable {
        try {
            O(true);
        } finally {
            super.finalize();
        }
    }

    public long g0(String str, int i, ContentValues contentValues) throws SQLException {
        return b0(str, null, contentValues, i);
    }

    public void g1() {
        b();
        try {
            W().d(null);
        } finally {
            q();
        }
    }

    public final String getPath() {
        String str;
        synchronized (this.e) {
            str = this.g.a;
        }
        return str;
    }

    public int getVersion() {
        return Long.valueOf(DatabaseUtils.d(this, "PRAGMA user_version;", null)).intValue();
    }

    public boolean isOpen() {
        boolean z;
        synchronized (this.e) {
            z = this.h != null;
        }
        return z;
    }

    void k0(SQLiteException sQLiteException) {
        EventLog.writeEvent(75004, Q());
        this.d.a(this, sQLiteException);
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    protected void n() {
        O(false);
    }

    public boolean p() {
        b();
        try {
            return W().l();
        } finally {
            q();
        }
    }

    public List<Pair<String, String>> s() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.e) {
            try {
                Cursor cursorZ0 = null;
                if (this.h == null) {
                    return null;
                }
                if (!this.i) {
                    arrayList.add(new Pair("main", this.g.a));
                    return arrayList;
                }
                b();
                try {
                    try {
                        cursorZ0 = z0("pragma database_list;", null);
                        while (cursorZ0.moveToNext()) {
                            arrayList.add(new Pair(cursorZ0.getString(1), cursorZ0.getString(2)));
                        }
                        cursorZ0.close();
                        q();
                        return arrayList;
                    } catch (Throwable th) {
                        if (cursorZ0 != null) {
                            cursorZ0.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    q();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void t() {
        synchronized (this.e) {
            try {
                K0();
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.g;
                int i = sQLiteDatabaseConfiguration.c;
                if ((i & 536870912) == 0) {
                    return;
                }
                sQLiteDatabaseConfiguration.c = i & (-536870913);
                try {
                    this.h.c0(sQLiteDatabaseConfiguration);
                } catch (RuntimeException e) {
                    this.g.c |= 536870912;
                    throw e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "SQLiteDatabase: " + getPath();
    }

    public Cursor v0(String str, Object... objArr) {
        b();
        try {
            return new SQLiteDirectCursorDriver(this, str, null, null).b(this.c, objArr);
        } finally {
            q();
        }
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public SQLiteStatement C1(String str) throws SQLException {
        b();
        try {
            return new SQLiteStatement(this, str, null);
        } finally {
            q();
        }
    }

    public void z() {
        u(null, false);
    }

    public Cursor z0(String str, String[] strArr) {
        return A0(null, str, strArr, null, null);
    }

    public void z1(int i) {
        G0("PRAGMA user_version = " + i);
    }
}
