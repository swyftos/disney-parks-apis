package net.zetetic.database.sqlcipher;

import android.database.sqlite.SQLiteBindOrColumnIndexOutOfRangeException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.util.LruCache;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.util.PhotoPassUtilsKt;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import net.zetetic.database.CursorWindow;
import net.zetetic.database.DatabaseUtils;
import net.zetetic.database.Logger;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SQLiteConnection implements CancellationSignal.OnCancelListener {
    private static final String[] m = new String[0];
    private static final byte[] n = new byte[0];
    private final CloseGuard a;
    private final SQLiteConnectionPool b;
    private final SQLiteDatabaseConfiguration c;
    private final int d;
    private final boolean e;
    private final boolean f;
    private final PreparedStatementCache g;
    private PreparedStatement h;
    private final OperationLog i;
    private long j;
    private boolean k;
    private int l;

    private static final class Operation {
        public long a;
        public long b;
        public long c;
        public String d;
        public String e;
        public ArrayList<Object> f;
        public boolean g;
        public Exception h;
        public int i;

        private String b() {
            if (this.g) {
                return this.h != null ? "failed" : "succeeded";
            }
            return "running";
        }

        public void a(StringBuilder sb, boolean z) {
            ArrayList<Object> arrayList;
            sb.append(this.d);
            if (this.g) {
                sb.append(" took ");
                sb.append(this.c - this.b);
                sb.append("ms");
            } else {
                sb.append(" started ");
                sb.append(System.currentTimeMillis() - this.a);
                sb.append("ms ago");
            }
            sb.append(" - ");
            sb.append(b());
            if (this.e != null) {
                sb.append(", sql=\"");
                sb.append(SQLiteConnection.P(this.e));
                sb.append("\"");
            }
            if (z && (arrayList = this.f) != null && arrayList.size() != 0) {
                sb.append(", bindArgs=[");
                int size = this.f.size();
                for (int i = 0; i < size; i++) {
                    Object obj = this.f.get(i);
                    if (i != 0) {
                        sb.append(StringUtils.COMMA_SPACE_DELIMITER);
                    }
                    if (obj == null) {
                        sb.append(AbstractJsonLexerKt.NULL);
                    } else if (obj instanceof byte[]) {
                        sb.append("<byte[]>");
                    } else if (obj instanceof String) {
                        sb.append("\"");
                        sb.append((String) obj);
                        sb.append("\"");
                    } else {
                        sb.append(obj);
                    }
                }
                sb.append("]");
            }
            if (this.h != null) {
                sb.append(", exception=\"");
                sb.append(this.h.getMessage());
                sb.append("\"");
            }
        }

        private Operation() {
        }
    }

    private static final class OperationLog {
        private final Operation[] a;
        private int b;
        private int c;

        private boolean e(int i) {
            Operation operationG = g(i);
            if (operationG != null) {
                operationG.c = SystemClock.uptimeMillis();
                operationG.g = true;
            }
            return false;
        }

        private Operation g(int i) {
            Operation operation = this.a[i & 255];
            if (operation.i == i) {
                return operation;
            }
            return null;
        }

        private void i(int i, String str) {
            Operation operationG = g(i);
            StringBuilder sb = new StringBuilder();
            operationG.a(sb, false);
            if (str != null) {
                sb.append(StringUtils.COMMA_SPACE_DELIMITER);
                sb.append(str);
            }
            Logger.a("SQLiteConnection", sb.toString());
        }

        private int j(int i) {
            int i2 = this.c;
            this.c = i2 + 1;
            return (i2 << 8) | i;
        }

        public int a(String str, String str2, Object[] objArr) {
            int iJ;
            synchronized (this.a) {
                try {
                    int i = (this.b + 1) % 20;
                    Operation operation = this.a[i];
                    if (operation == null) {
                        operation = new Operation();
                        this.a[i] = operation;
                    } else {
                        operation.g = false;
                        operation.h = null;
                        ArrayList<Object> arrayList = operation.f;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                    }
                    operation.a = System.currentTimeMillis();
                    operation.b = SystemClock.uptimeMillis();
                    operation.d = str;
                    operation.e = str2;
                    if (objArr != null) {
                        ArrayList<Object> arrayList2 = operation.f;
                        if (arrayList2 == null) {
                            operation.f = new ArrayList<>();
                        } else {
                            arrayList2.clear();
                        }
                        for (Object obj : objArr) {
                            if (obj == null || !(obj instanceof byte[])) {
                                operation.f.add(obj);
                            } else {
                                operation.f.add(SQLiteConnection.n);
                            }
                        }
                    }
                    iJ = j(i);
                    operation.i = iJ;
                    this.b = i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iJ;
        }

        public String b() {
            synchronized (this.a) {
                try {
                    Operation operation = this.a[this.b];
                    if (operation == null || operation.g) {
                        return null;
                    }
                    StringBuilder sb = new StringBuilder();
                    operation.a(sb, false);
                    return sb.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void c(int i) {
            synchronized (this.a) {
                try {
                    if (e(i)) {
                        i(i, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public boolean d(int i) {
            boolean zE;
            synchronized (this.a) {
                zE = e(i);
            }
            return zE;
        }

        public void f(int i, Exception exc) {
            synchronized (this.a) {
                try {
                    Operation operationG = g(i);
                    if (operationG != null) {
                        operationG.h = exc;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void h(int i, String str) {
            synchronized (this.a) {
                i(i, str);
            }
        }

        private OperationLog() {
            this.a = new Operation[20];
        }
    }

    private static final class PreparedStatement {
        public PreparedStatement a;
        public String b;
        public long c;
        public int d;
        public int e;
        public boolean f;
        public boolean g;
        public boolean h;

        private PreparedStatement() {
        }
    }

    private final class PreparedStatementCache extends LruCache<String, PreparedStatement> {
        public PreparedStatementCache(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z, String str, PreparedStatement preparedStatement, PreparedStatement preparedStatement2) {
            preparedStatement.g = false;
            if (preparedStatement.h) {
                return;
            }
            SQLiteConnection.this.t(preparedStatement);
        }
    }

    private SQLiteConnection(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i, boolean z) {
        CloseGuard closeGuardB = CloseGuard.b();
        this.a = closeGuardB;
        this.i = new OperationLog();
        this.b = sQLiteConnectionPool;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        this.c = sQLiteDatabaseConfiguration2;
        this.d = i;
        this.e = z;
        this.f = (sQLiteDatabaseConfiguration.c & 1) != 0;
        this.g = new PreparedStatementCache(sQLiteDatabaseConfiguration2.d);
        closeGuardB.c("close");
    }

    private void A() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.c;
        this.j = nativeOpen(sQLiteDatabaseConfiguration.a, sQLiteDatabaseConfiguration.c, sQLiteDatabaseConfiguration.b, SQLiteDebug.b, SQLiteDebug.c);
        SQLiteDatabaseHook sQLiteDatabaseHook = this.c.h;
        if (sQLiteDatabaseHook != null) {
            sQLiteDatabaseHook.b(this);
        }
        byte[] bArr = this.c.g;
        if (bArr != null && bArr.length > 0) {
            Logger.e("SQLiteConnection", String.format("Database keying operation returned:%s", Integer.valueOf(nativeKey(this.j, bArr))));
        }
        SQLiteDatabaseHook sQLiteDatabaseHook2 = this.c.h;
        if (sQLiteDatabaseHook2 != null) {
            sQLiteDatabaseHook2.a(this);
        }
        byte[] bArr2 = this.c.g;
        if (bArr2 != null && bArr2.length > 0) {
            r("SELECT COUNT(*) FROM sqlite_schema;", null, null);
        }
        L();
        G();
        I();
        F();
        N();
        if (!nativeHasCodec()) {
            J();
        }
        int size = this.c.i.size();
        for (int i = 0; i < size; i++) {
            nativeRegisterCustomFunction(this.j, this.c.i.get(i));
        }
    }

    private void D(PreparedStatement preparedStatement) {
        preparedStatement.b = null;
        preparedStatement.a = this.h;
        this.h = preparedStatement;
    }

    private void E(PreparedStatement preparedStatement) {
        preparedStatement.h = false;
        if (!preparedStatement.g) {
            t(preparedStatement);
            return;
        }
        try {
            nativeResetStatementAndClearBindings(this.j, preparedStatement.c);
        } catch (SQLiteException unused) {
            this.g.remove(preparedStatement.b);
        }
    }

    private void F() {
        if (this.c.a() || this.f) {
            return;
        }
        long jE = SQLiteGlobal.e();
        if (r("PRAGMA wal_autocheckpoint", null, null) != jE) {
            r("PRAGMA wal_autocheckpoint=" + jE, null, null);
        }
    }

    private void G() {
        if (this.f) {
            return;
        }
        long j = this.c.f ? 1L : 0L;
        if (r("PRAGMA foreign_keys", null, null) != j) {
            n("PRAGMA foreign_keys=" + j, null, null);
        }
    }

    private void H(String str) {
        String strS = s("PRAGMA journal_mode", null, null);
        if (strS.equalsIgnoreCase(str)) {
            return;
        }
        try {
            if (s("PRAGMA journal_mode=" + str, null, null).equalsIgnoreCase(str)) {
                return;
            }
        } catch (SQLiteDatabaseLockedException unused) {
        }
        Logger.h("SQLiteConnection", "Could not change the database journal mode of '" + this.c.b + "' from '" + strS + "' to '" + str + "' because the database is locked.  This usually means that there are other open connections to the database which prevents the database from enabling or disabling write-ahead logging mode.  Proceeding without changing the journal mode.");
    }

    private void I() {
        if (this.c.a() || this.f) {
            return;
        }
        long jD = SQLiteGlobal.d();
        if (r("PRAGMA journal_size_limit", null, null) != jD) {
            r("PRAGMA journal_size_limit=" + jD, null, null);
        }
    }

    private void J() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.c;
        if ((sQLiteDatabaseConfiguration.c & 16) != 0) {
            return;
        }
        String string = sQLiteDatabaseConfiguration.e.toString();
        nativeRegisterLocalizedCollators(this.j, string);
        if (this.f) {
            return;
        }
        try {
            n("CREATE TABLE IF NOT EXISTS android_metadata (locale TEXT)", null, null);
            String strS = s("SELECT locale FROM android_metadata UNION SELECT NULL ORDER BY locale DESC LIMIT 1", null, null);
            if (strS == null || !strS.equals(string)) {
                n("BEGIN", null, null);
                try {
                    n("DELETE FROM android_metadata", null, null);
                    n("INSERT INTO android_metadata (locale) VALUES(?)", new Object[]{string}, null);
                    n("REINDEX LOCALIZED", null, null);
                    n("COMMIT", null, null);
                } catch (Throwable th) {
                    n("ROLLBACK", null, null);
                    throw th;
                }
            }
        } catch (RuntimeException e) {
            throw new SQLiteException("Failed to change locale for db '" + this.c.b + "' to '" + string + "'.", e);
        }
    }

    private void L() {
        if (this.c.a() || this.f || SQLiteDatabase.Y()) {
            return;
        }
        long jB = SQLiteGlobal.b();
        if (r("PRAGMA page_size", null, null) != jB) {
            n("PRAGMA page_size=" + jB, null, null);
        }
    }

    private void M(String str) {
        if (h(s("PRAGMA synchronous", null, null)).equalsIgnoreCase(h(str))) {
            return;
        }
        n("PRAGMA synchronous=" + str, null, null);
    }

    private void N() {
        if (this.c.a() || this.f) {
            return;
        }
        if ((this.c.c & 536870912) != 0) {
            H("WAL");
            M(SQLiteGlobal.g());
        } else {
            H(SQLiteGlobal.a());
            M(SQLiteGlobal.c());
        }
    }

    private void O(PreparedStatement preparedStatement) {
        if (this.k && !preparedStatement.f) {
            throw new SQLiteException("Cannot execute this statement because it might modify the database but the connection is read-only.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String P(String str) {
        return str.replaceAll("[\\s]*\\n+[\\s]*", " ");
    }

    private PreparedStatement d(String str) {
        boolean z;
        SQLiteConnection sQLiteConnection;
        PreparedStatement preparedStatementY = this.g.get(str);
        if (preparedStatementY == null) {
            z = false;
        } else {
            if (!preparedStatementY.h) {
                return preparedStatementY;
            }
            z = true;
        }
        long jNativePrepareStatement = nativePrepareStatement(this.j, str);
        try {
            int iNativeGetParameterCount = nativeGetParameterCount(this.j, jNativePrepareStatement);
            int iB = DatabaseUtils.b(str);
            sQLiteConnection = this;
            try {
                preparedStatementY = sQLiteConnection.y(str, jNativePrepareStatement, iNativeGetParameterCount, iB, nativeIsReadOnly(this.j, jNativePrepareStatement));
                if (!z && v(iB)) {
                    sQLiteConnection.g.put(str, preparedStatementY);
                    preparedStatementY.g = true;
                }
                preparedStatementY.h = true;
                return preparedStatementY;
            } catch (RuntimeException e) {
                e = e;
                RuntimeException runtimeException = e;
                if (preparedStatementY != null && preparedStatementY.g) {
                    throw runtimeException;
                }
                nativeFinalizeStatement(sQLiteConnection.j, jNativePrepareStatement);
                throw runtimeException;
            }
        } catch (RuntimeException e2) {
            e = e2;
            sQLiteConnection = this;
        }
    }

    private void e(PreparedStatement preparedStatement) {
    }

    private void f(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
            int i = this.l + 1;
            this.l = i;
            if (i == 1) {
                nativeResetCancel(this.j, true);
                cancellationSignal.setOnCancelListener(this);
            }
        }
    }

    private void g(PreparedStatement preparedStatement, Object[] objArr) {
        int length = objArr != null ? objArr.length : 0;
        if (length != preparedStatement.d) {
            throw new SQLiteBindOrColumnIndexOutOfRangeException("Expected " + preparedStatement.d + " bind arguments but " + length + " were provided.");
        }
        if (length == 0) {
            return;
        }
        long j = preparedStatement.c;
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            int iC = DatabaseUtils.c(obj);
            if (iC == 0) {
                nativeBindNull(this.j, j, i + 1);
            } else if (iC == 1) {
                nativeBindLong(this.j, j, i + 1, ((Number) obj).longValue());
            } else if (iC == 2) {
                nativeBindDouble(this.j, j, i + 1, ((Number) obj).doubleValue());
            } else if (iC == 4) {
                nativeBindBlob(this.j, j, i + 1, (byte[]) obj);
            } else if (obj instanceof Boolean) {
                nativeBindLong(this.j, j, i + 1, ((Boolean) obj).booleanValue() ? 1L : 0L);
            } else {
                nativeBindString(this.j, j, i + 1, obj.toString());
            }
        }
    }

    private static String h(String str) {
        if (str.equals(PhotoPassUtilsKt.PARTICIPANT_ID)) {
            return "OFF";
        }
        if (str.equals(AnalyticsContextData.NUMBER_ONE)) {
            return "NORMAL";
        }
        return str.equals("2") ? "FULL" : str;
    }

    private void l(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            int i = this.l - 1;
            this.l = i;
            if (i == 0) {
                cancellationSignal.setOnCancelListener(null);
                nativeResetCancel(this.j, false);
            }
        }
    }

    private void m(boolean z) {
        CloseGuard closeGuard = this.a;
        if (closeGuard != null) {
            if (z) {
                closeGuard.d();
            }
            this.a.a();
        }
        if (this.j != 0) {
            int iA = this.i.a("close", null, null);
            try {
                this.g.evictAll();
                nativeClose(this.j);
                this.j = 0L;
            } finally {
                this.i.c(iA);
            }
        }
    }

    private static native void nativeBindBlob(long j, long j2, int i, byte[] bArr);

    private static native void nativeBindDouble(long j, long j2, int i, double d);

    private static native void nativeBindLong(long j, long j2, int i, long j3);

    private static native void nativeBindNull(long j, long j2, int i);

    private static native void nativeBindString(long j, long j2, int i, String str);

    private static native void nativeCancel(long j);

    private static native void nativeClose(long j);

    private static native void nativeExecute(long j, long j2);

    private static native int nativeExecuteForBlobFileDescriptor(long j, long j2);

    private static native int nativeExecuteForChangedRowCount(long j, long j2);

    private static native long nativeExecuteForCursorWindow(long j, long j2, long j3, int i, int i2, boolean z);

    private static native long nativeExecuteForLastInsertedRowId(long j, long j2);

    private static native long nativeExecuteForLong(long j, long j2);

    private static native String nativeExecuteForString(long j, long j2);

    private static native void nativeExecuteRaw(long j, long j2);

    private static native void nativeFinalizeStatement(long j, long j2);

    private static native int nativeGetColumnCount(long j, long j2);

    private static native String nativeGetColumnName(long j, long j2, int i);

    private static native int nativeGetDbLookaside(long j);

    private static native int nativeGetParameterCount(long j, long j2);

    private static native boolean nativeHasCodec();

    private static native boolean nativeIsReadOnly(long j, long j2);

    private static native int nativeKey(long j, byte[] bArr);

    private static native long nativeOpen(String str, int i, String str2, boolean z, boolean z2);

    private static native long nativePrepareStatement(long j, String str);

    private static native int nativeReKey(long j, byte[] bArr);

    private static native void nativeRegisterCustomFunction(long j, SQLiteCustomFunction sQLiteCustomFunction);

    private static native void nativeRegisterLocalizedCollators(long j, String str);

    private static native void nativeResetCancel(long j, boolean z);

    private static native void nativeResetStatementAndClearBindings(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public void t(PreparedStatement preparedStatement) {
        nativeFinalizeStatement(this.j, preparedStatement.c);
        D(preparedStatement);
    }

    public static boolean u() {
        return nativeHasCodec();
    }

    private static boolean v(int i) {
        return i == 2 || i == 1;
    }

    private PreparedStatement y(String str, long j, int i, int i2, boolean z) {
        PreparedStatement preparedStatement = this.h;
        if (preparedStatement != null) {
            this.h = preparedStatement.a;
            preparedStatement.a = null;
            preparedStatement.g = false;
        } else {
            preparedStatement = new PreparedStatement();
        }
        preparedStatement.b = str;
        preparedStatement.c = j;
        preparedStatement.d = i;
        preparedStatement.e = i2;
        preparedStatement.f = z;
        return preparedStatement;
    }

    static SQLiteConnection z(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i, boolean z) {
        SQLiteConnection sQLiteConnection = new SQLiteConnection(sQLiteConnectionPool, sQLiteDatabaseConfiguration, i, z);
        try {
            sQLiteConnection.A();
            return sQLiteConnection;
        } catch (SQLiteException e) {
            sQLiteConnection.m(false);
            throw e;
        }
    }

    public void B(String str, SQLiteStatementInfo sQLiteStatementInfo) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.i.a("prepare", str, null);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                if (sQLiteStatementInfo != null) {
                    try {
                        sQLiteStatementInfo.a = preparedStatementD.d;
                        sQLiteStatementInfo.c = preparedStatementD.f;
                        int iNativeGetColumnCount = nativeGetColumnCount(this.j, preparedStatementD.c);
                        if (iNativeGetColumnCount == 0) {
                            sQLiteStatementInfo.b = m;
                        } else {
                            sQLiteStatementInfo.b = new String[iNativeGetColumnCount];
                            for (int i = 0; i < iNativeGetColumnCount; i++) {
                                sQLiteStatementInfo.b[i] = nativeGetColumnName(this.j, preparedStatementD.c, i);
                            }
                        }
                    } catch (Throwable th) {
                        E(preparedStatementD);
                        throw th;
                    }
                }
                E(preparedStatementD);
                this.i.c(iA);
            } catch (RuntimeException e) {
                this.i.f(iA, e);
                throw e;
            }
        } catch (Throwable th2) {
            this.i.c(iA);
            throw th2;
        }
    }

    void C(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        this.k = false;
        int size = sQLiteDatabaseConfiguration.i.size();
        for (int i = 0; i < size; i++) {
            SQLiteCustomFunction sQLiteCustomFunction = sQLiteDatabaseConfiguration.i.get(i);
            if (!this.c.i.contains(sQLiteCustomFunction)) {
                nativeRegisterCustomFunction(this.j, sQLiteCustomFunction);
            }
        }
        boolean z = sQLiteDatabaseConfiguration.f;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.c;
        boolean z2 = z != sQLiteDatabaseConfiguration2.f;
        boolean z3 = ((sQLiteDatabaseConfiguration.c ^ sQLiteDatabaseConfiguration2.c) & 536870912) != 0;
        boolean zEquals = sQLiteDatabaseConfiguration.e.equals(sQLiteDatabaseConfiguration2.e);
        this.c.c(sQLiteDatabaseConfiguration);
        if (z2) {
            G();
        }
        if (z3) {
            N();
        }
        if (zEquals) {
            return;
        }
        J();
    }

    void K(boolean z) {
        this.k = z;
    }

    protected void finalize() throws Throwable {
        try {
            SQLiteConnectionPool sQLiteConnectionPool = this.b;
            if (sQLiteConnectionPool != null && this.j != 0) {
                sQLiteConnectionPool.W();
            }
            m(true);
        } finally {
            super.finalize();
        }
    }

    void i(byte[] bArr) {
        int iNativeReKey = nativeReKey(this.j, bArr);
        Logger.e("SQLiteConnection", String.format("Database rekey operation returned:%s", Integer.valueOf(iNativeReKey)));
        if (iNativeReKey != 0) {
            throw new SQLiteException(String.format("Failed to rekey database, result code:%s", Integer.valueOf(iNativeReKey)));
        }
    }

    void j() {
        m(false);
    }

    String k() {
        return this.i.b();
    }

    public void n(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.i.a("execute", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        nativeExecute(this.j, preparedStatementD.c);
                        l(cancellationSignal);
                        E(preparedStatementD);
                        this.i.c(iA);
                    } catch (Throwable th) {
                        l(cancellationSignal);
                        throw th;
                    }
                } catch (Throwable th2) {
                    E(preparedStatementD);
                    throw th2;
                }
            } catch (RuntimeException e) {
                this.i.f(iA, e);
                throw e;
            }
        } catch (Throwable th3) {
            this.i.c(iA);
            throw th3;
        }
    }

    public int o(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.i.a("executeForChangedRowCount", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        int iNativeExecuteForChangedRowCount = nativeExecuteForChangedRowCount(this.j, preparedStatementD.c);
                        l(cancellationSignal);
                        E(preparedStatementD);
                        if (this.i.d(iA)) {
                            this.i.h(iA, "changedRows=" + iNativeExecuteForChangedRowCount);
                        }
                        return iNativeExecuteForChangedRowCount;
                    } catch (Throwable th) {
                        l(cancellationSignal);
                        throw th;
                    }
                } catch (Throwable th2) {
                    E(preparedStatementD);
                    throw th2;
                }
            } catch (Throwable th3) {
                if (this.i.d(iA)) {
                    this.i.h(iA, "changedRows=0");
                }
                throw th3;
            }
        } catch (RuntimeException e) {
            this.i.f(iA, e);
            throw e;
        }
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public void onCancel() {
        nativeCancel(this.j);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x015f A[Catch: all -> 0x00ab, TryCatch #5 {all -> 0x00ab, blocks: (B:6:0x001c, B:23:0x006e, B:25:0x0076, B:70:0x0157, B:72:0x015f, B:73:0x018b), top: B:90:0x001c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x015f, please report this as an issue */
    public int p(String str, Object[] objArr, CursorWindow cursorWindow, int i, int i2, boolean z, CancellationSignal cancellationSignal) {
        int i3;
        String str2;
        int i4;
        String str3;
        String str4;
        int i5;
        int iW;
        int i6;
        PreparedStatement preparedStatement;
        String str5 = ", countedRows=";
        String str6 = ", filledRows=";
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cursorWindow == null) {
            throw new IllegalArgumentException("window must not be null.");
        }
        cursorWindow.b();
        try {
            int iA = this.i.a("executeForCursorWindow", str, objArr);
            int i7 = -1;
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    str3 = ", actualPos=";
                    str2 = "', startPos=";
                    try {
                        i4 = iA;
                        try {
                            try {
                                str5 = ", countedRows=";
                                preparedStatement = preparedStatementD;
                                str3 = str3;
                                i4 = i4;
                                str2 = str2;
                                str6 = ", filledRows=";
                                str4 = "window='";
                                i3 = i;
                                try {
                                    long jNativeExecuteForCursorWindow = nativeExecuteForCursorWindow(this.j, preparedStatementD.c, cursorWindow.c, i3, i2, z);
                                    i6 = (int) (jNativeExecuteForCursorWindow >> 32);
                                    i5 = (int) jNativeExecuteForCursorWindow;
                                    try {
                                        iW = cursorWindow.W();
                                        try {
                                            cursorWindow.j0(i6);
                                            try {
                                                l(cancellationSignal);
                                                try {
                                                    E(preparedStatement);
                                                    if (this.i.d(i4)) {
                                                        this.i.h(i4, str4 + cursorWindow + str2 + i3 + str3 + i6 + str6 + iW + str5 + i5);
                                                    }
                                                    cursorWindow.q();
                                                    return i5;
                                                } catch (RuntimeException e) {
                                                    e = e;
                                                    str3 = str3;
                                                    str2 = str2;
                                                    str5 = str5;
                                                    str6 = str6;
                                                    i7 = i6;
                                                    this.i.f(i4, e);
                                                    throw e;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    str3 = str3;
                                                    str2 = str2;
                                                    str5 = str5;
                                                    str6 = str6;
                                                    if (this.i.d(i4)) {
                                                        this.i.h(i4, str4 + cursorWindow + str2 + i3 + str3 + i6 + str6 + iW + str5 + i5);
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                str3 = str3;
                                                str2 = str2;
                                                str5 = str5;
                                                str6 = str6;
                                                i7 = i6;
                                                try {
                                                    try {
                                                        E(preparedStatement);
                                                        throw th;
                                                    } catch (RuntimeException e2) {
                                                        e = e2;
                                                        this.i.f(i4, e);
                                                        throw e;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    i6 = i7;
                                                    if (this.i.d(i4)) {
                                                        this.i.h(i4, str4 + cursorWindow + str2 + i3 + str3 + i6 + str6 + iW + str5 + i5);
                                                    }
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            i7 = i6;
                                            try {
                                                l(cancellationSignal);
                                                throw th;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                E(preparedStatement);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        iW = -1;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    str3 = str3;
                                    str2 = str2;
                                    str5 = str5;
                                    str6 = str6;
                                    i5 = -1;
                                    iW = -1;
                                    l(cancellationSignal);
                                    throw th;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                str2 = str2;
                                preparedStatement = preparedStatementD;
                                str4 = "window='";
                                i3 = i;
                                i5 = -1;
                                iW = -1;
                                l(cancellationSignal);
                                throw th;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            preparedStatement = preparedStatementD;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        str3 = str3;
                        i4 = iA;
                        i3 = i;
                        str5 = ", countedRows=";
                        preparedStatement = preparedStatementD;
                        str6 = ", filledRows=";
                        str4 = "window='";
                    }
                } catch (Throwable th11) {
                    th = th11;
                    i3 = i;
                    str2 = "', startPos=";
                    i4 = iA;
                    str5 = ", countedRows=";
                    str3 = ", actualPos=";
                    preparedStatement = preparedStatementD;
                    str6 = ", filledRows=";
                    str4 = "window='";
                    i5 = -1;
                    iW = -1;
                }
            } catch (RuntimeException e3) {
                e = e3;
                i3 = i;
                str2 = "', startPos=";
                i4 = iA;
                str5 = ", countedRows=";
                str6 = ", filledRows=";
                str3 = ", actualPos=";
                str4 = "window='";
                i5 = -1;
                iW = -1;
            } catch (Throwable th12) {
                th = th12;
                i3 = i;
                str2 = "', startPos=";
                i4 = iA;
                str5 = ", countedRows=";
                str6 = ", filledRows=";
                str3 = ", actualPos=";
                str4 = "window='";
                i5 = -1;
                iW = -1;
                i6 = -1;
            }
        } catch (Throwable th13) {
            cursorWindow.q();
            throw th13;
        }
    }

    public long q(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.i.a("executeForLastInsertedRowId", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        long jNativeExecuteForLastInsertedRowId = nativeExecuteForLastInsertedRowId(this.j, preparedStatementD.c);
                        l(cancellationSignal);
                        E(preparedStatementD);
                        this.i.c(iA);
                        return jNativeExecuteForLastInsertedRowId;
                    } catch (Throwable th) {
                        l(cancellationSignal);
                        throw th;
                    }
                } catch (Throwable th2) {
                    E(preparedStatementD);
                    throw th2;
                }
            } catch (RuntimeException e) {
                this.i.f(iA, e);
                throw e;
            }
        } catch (Throwable th3) {
            this.i.c(iA);
            throw th3;
        }
    }

    public long r(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.i.a("executeForLong", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        long jNativeExecuteForLong = nativeExecuteForLong(this.j, preparedStatementD.c);
                        l(cancellationSignal);
                        E(preparedStatementD);
                        this.i.c(iA);
                        return jNativeExecuteForLong;
                    } catch (Throwable th) {
                        l(cancellationSignal);
                        throw th;
                    }
                } catch (Throwable th2) {
                    E(preparedStatementD);
                    throw th2;
                }
            } catch (RuntimeException e) {
                this.i.f(iA, e);
                throw e;
            }
        } catch (Throwable th3) {
            this.i.c(iA);
            throw th3;
        }
    }

    public String s(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iA = this.i.a("executeForString", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    O(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        String strNativeExecuteForString = nativeExecuteForString(this.j, preparedStatementD.c);
                        l(cancellationSignal);
                        E(preparedStatementD);
                        this.i.c(iA);
                        return strNativeExecuteForString;
                    } catch (Throwable th) {
                        l(cancellationSignal);
                        throw th;
                    }
                } catch (Throwable th2) {
                    E(preparedStatementD);
                    throw th2;
                }
            } catch (RuntimeException e) {
                this.i.f(iA, e);
                throw e;
            }
        } catch (Throwable th3) {
            this.i.c(iA);
            throw th3;
        }
    }

    public String toString() {
        return "SQLiteConnection: " + this.c.a + " (" + this.d + ")";
    }

    boolean w(String str) {
        return this.g.get(str) != null;
    }

    public boolean x() {
        return this.e;
    }
}
