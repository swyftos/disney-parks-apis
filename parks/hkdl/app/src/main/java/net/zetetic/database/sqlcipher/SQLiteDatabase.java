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
import k9.f;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.DatabaseUtils;
import net.zetetic.database.DefaultDatabaseErrorHandler;
import net.zetetic.database.Logger;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public final class SQLiteDatabase extends SQLiteClosable implements k9.c {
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
            return SQLiteDatabase.this.q();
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

    private int A(String str, Object[] objArr) throws SQLException {
        boolean z;
        a();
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
                    o();
                }
            }
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, str, objArr);
            try {
                int iR = sQLiteStatement.r();
                sQLiteStatement.close();
                f();
                return iR;
            } catch (Throwable th2) {
                sQLiteStatement.close();
                throw th2;
            }
        } catch (Throwable th3) {
            f();
            throw th3;
        }
    }

    public static boolean O() {
        return SQLiteConnection.u();
    }

    private static boolean T() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null && looperMyLooper == Looper.getMainLooper();
    }

    private boolean W() {
        return (this.g.c & 1) == 1;
    }

    private void Y() {
        try {
            try {
                j0();
            } catch (SQLiteDatabaseCorruptException e) {
                X(e);
                j0();
            }
        } catch (SQLiteException e2) {
            Logger.c("SQLiteDatabase", "Failed to open database '" + B() + "'.", e2);
            close();
            throw e2;
        }
    }

    public static SQLiteDatabase a0(String str, CursorFactory cursorFactory, int i) {
        return f0(str, cursorFactory, i, null);
    }

    public static SQLiteDatabase f0(String str, CursorFactory cursorFactory, int i, DatabaseErrorHandler databaseErrorHandler) {
        return i0(str, new byte[0], cursorFactory, i, databaseErrorHandler, null);
    }

    private void i(SQLiteTransactionListener sQLiteTransactionListener, boolean z) {
        a();
        try {
            M().b(z ? 2 : 1, sQLiteTransactionListener, F(false), null);
        } finally {
            f();
        }
    }

    public static SQLiteDatabase i0(String str, byte[] bArr, CursorFactory cursorFactory, int i, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        SQLiteDatabase sQLiteDatabase = new SQLiteDatabase(str, bArr, i, cursorFactory, databaseErrorHandler, sQLiteDatabaseHook);
        sQLiteDatabase.Y();
        return sQLiteDatabase;
    }

    private void j0() {
        synchronized (this.e) {
            this.h = SQLiteConnectionPool.V(this.g);
            this.f.c("close");
        }
        synchronized (j) {
            j.put(this, null);
        }
    }

    public static SQLiteDatabase l(CursorFactory cursorFactory) {
        return a0(":memory:", cursorFactory, 268435456);
    }

    private void q0() {
        if (this.h != null) {
            return;
        }
        throw new IllegalStateException("The database '" + this.g.b + "' is not open.");
    }

    public static boolean s(File file) {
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

    private void y(boolean z) {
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

    public void A1(int i) {
        G0("PRAGMA user_version = " + i);
    }

    String B() {
        String str;
        synchronized (this.e) {
            str = this.g.b;
        }
        return str;
    }

    int F(boolean z) {
        int i = z ? 1 : 2;
        return T() ? i | 4 : i;
    }

    public void G0(String str) throws SQLException {
        A(str, null);
    }

    SQLiteSession M() {
        return this.b.get();
    }

    public Cursor P(f fVar, CancellationSignal cancellationSignal) {
        a();
        try {
            String strA = fVar.a();
            SQLiteDirectCursorDriver sQLiteDirectCursorDriver = new SQLiteDirectCursorDriver(this, strA, "", cancellationSignal);
            SQLiteQuery sQLiteQuery = new SQLiteQuery(this, strA, cancellationSignal);
            fVar.b(sQLiteQuery);
            return new SQLiteCursor(sQLiteDirectCursorDriver, "", sQLiteQuery);
        } finally {
            f();
        }
    }

    public int P1(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        int length = objArr == null ? 0 : objArr.length;
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            strArr[i2] = objArr[i2].toString();
        }
        return t0(str, contentValues, str2, strArr, i);
    }

    public long S(String str, String str2, ContentValues contentValues, int i) {
        Object[] objArr;
        a();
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
                long jU1 = sQLiteStatement.u1();
                sQLiteStatement.close();
                f();
                return jU1;
            } catch (Throwable th) {
                sQLiteStatement.close();
                throw th;
            }
        } catch (Throwable th2) {
            f();
            throw th2;
        }
    }

    public Cursor T1(String str) {
        return l0(str, new Object[0]);
    }

    public boolean V() {
        boolean zW;
        synchronized (this.e) {
            zW = W();
        }
        return zW;
    }

    public boolean W0() {
        synchronized (this.e) {
            try {
                q0();
                if ((this.g.c & 536870912) != 0) {
                    return true;
                }
                if (W()) {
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
                    this.h.Y(sQLiteDatabaseConfiguration);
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

    void X(SQLiteException sQLiteException) {
        EventLog.writeEvent(75004, B());
        this.d.a(this, sQLiteException);
    }

    public void X0() {
        a();
        try {
            M().q();
        } finally {
            f();
        }
    }

    public void Z0(String str, Object[] objArr) throws SQLException {
        if (objArr == null) {
            throw new IllegalArgumentException("Empty bindArgs");
        }
        A(str, objArr);
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    protected void b() {
        y(false);
    }

    public void beginTransaction() {
        i(null, true);
    }

    public long c0(String str, int i, ContentValues contentValues) throws SQLException {
        return S(str, null, contentValues, i);
    }

    public void c1() {
        a();
        try {
            M().d(null);
        } finally {
            f();
        }
    }

    public boolean e2() {
        boolean z;
        synchronized (this.e) {
            q0();
            z = (this.g.c & 536870912) != 0;
        }
        return z;
    }

    protected void finalize() throws Throwable {
        try {
            y(true);
        } finally {
            super.finalize();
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

    public boolean h() {
        a();
        try {
            return M().l();
        } finally {
            f();
        }
    }

    public boolean isOpen() {
        boolean z;
        synchronized (this.e) {
            z = this.h != null;
        }
        return z;
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public SQLiteStatement G1(String str) throws SQLException {
        a();
        try {
            return new SQLiteStatement(this, str, null);
        } finally {
            f();
        }
    }

    public Cursor l0(String str, Object... objArr) {
        a();
        try {
            return new SQLiteDirectCursorDriver(this, str, null, null).b(this.c, objArr);
        } finally {
            f();
        }
    }

    public Cursor l1(f fVar) {
        return P(fVar, null);
    }

    public List<Pair<String, String>> m() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.e) {
            try {
                Cursor cursorM0 = null;
                if (this.h == null) {
                    return null;
                }
                if (!this.i) {
                    arrayList.add(new Pair("main", this.g.a));
                    return arrayList;
                }
                a();
                try {
                    try {
                        cursorM0 = m0("pragma database_list;", null);
                        while (cursorM0.moveToNext()) {
                            arrayList.add(new Pair(cursorM0.getString(1), cursorM0.getString(2)));
                        }
                        cursorM0.close();
                        f();
                        return arrayList;
                    } catch (Throwable th) {
                        if (cursorM0 != null) {
                            cursorM0.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    f();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public Cursor m0(String str, String[] strArr) {
        return n0(null, str, strArr, null, null);
    }

    public Cursor n0(CursorFactory cursorFactory, String str, String[] strArr, String str2, CancellationSignal cancellationSignal) {
        a();
        try {
            SQLiteDirectCursorDriver sQLiteDirectCursorDriver = new SQLiteDirectCursorDriver(this, str, str2, cancellationSignal);
            if (cursorFactory == null) {
                cursorFactory = this.c;
            }
            return sQLiteDirectCursorDriver.a(cursorFactory, strArr);
        } finally {
            f();
        }
    }

    public void o() {
        synchronized (this.e) {
            try {
                q0();
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.g;
                int i = sQLiteDatabaseConfiguration.c;
                if ((i & 536870912) == 0) {
                    return;
                }
                sQLiteDatabaseConfiguration.c = i & (-536870913);
                try {
                    this.h.Y(sQLiteDatabaseConfiguration);
                } catch (RuntimeException e) {
                    this.g.c |= 536870912;
                    throw e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o0() {
        synchronized (this.e) {
            try {
                q0();
                if (W()) {
                    SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.g;
                    int i = sQLiteDatabaseConfiguration.c;
                    sQLiteDatabaseConfiguration.c = i & (-2);
                    try {
                        this.h.Y(sQLiteDatabaseConfiguration);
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

    SQLiteSession q() {
        SQLiteConnectionPool sQLiteConnectionPool;
        synchronized (this.e) {
            q0();
            sQLiteConnectionPool = this.h;
        }
        return new SQLiteSession(sQLiteConnectionPool);
    }

    public int t0(String str, ContentValues contentValues, String str2, String[] strArr, int i) {
        if (contentValues == null || contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        a();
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
                int iR = sQLiteStatement.r();
                sQLiteStatement.close();
                f();
                return iR;
            } catch (Throwable th) {
                sQLiteStatement.close();
                throw th;
            }
        } catch (Throwable th2) {
            f();
            throw th2;
        }
    }

    public String toString() {
        return "SQLiteDatabase: " + getPath();
    }

    public void w() {
        i(null, false);
    }
}
