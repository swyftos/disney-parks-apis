package net.zetetic.database.sqlcipher;

import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import android.os.SystemClock;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;
import net.zetetic.database.Logger;

/* JADX INFO: loaded from: classes7.dex */
public final class SQLiteConnectionPool implements Closeable {
    private final SQLiteDatabaseConfiguration d;
    private int e;
    private boolean f;
    private int g;
    private ConnectionWaiter h;
    private ConnectionWaiter i;
    private SQLiteConnection k;
    private final CloseGuard a = CloseGuard.b();
    private final Object b = new Object();
    private final AtomicBoolean c = new AtomicBoolean();
    private final ArrayList<SQLiteConnection> j = new ArrayList<>();
    private final WeakHashMap<SQLiteConnection, AcquiredConnectionStatus> l = new WeakHashMap<>();

    enum AcquiredConnectionStatus {
        NORMAL,
        RECONFIGURE,
        DISCARD
    }

    private static final class ConnectionWaiter {
        public ConnectionWaiter a;
        public Thread b;
        public long c;
        public int d;
        public boolean e;
        public String f;
        public int g;
        public SQLiteConnection h;
        public RuntimeException i;
        public int j;

        private ConnectionWaiter() {
        }
    }

    private SQLiteConnectionPool(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        this.d = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        u0();
    }

    private void E(SQLiteConnection sQLiteConnection) {
        try {
            sQLiteConnection.j();
        } catch (RuntimeException e) {
            Logger.c("SQLiteConnectionPool", "Failed to close connection, its fate is now in the hands of the merciful GC: " + sQLiteConnection, e);
        }
    }

    private void F() {
        int size = this.j.size();
        while (true) {
            int i = size - 1;
            if (size <= this.e - 1) {
                return;
            }
            E(this.j.remove(i));
            size = i;
        }
    }

    private void H() {
        V(AcquiredConnectionStatus.DISCARD);
    }

    private SQLiteConnection H0(int i) {
        SQLiteConnection sQLiteConnection = this.k;
        if (sQLiteConnection != null) {
            this.k = null;
            M(sQLiteConnection, i);
            return sQLiteConnection;
        }
        Iterator<SQLiteConnection> it = this.l.keySet().iterator();
        while (it.hasNext()) {
            if (it.next().x()) {
                return null;
            }
        }
        SQLiteConnection sQLiteConnectionI0 = i0(this.d, true);
        M(sQLiteConnectionI0, i);
        return sQLiteConnectionI0;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00cd  */
    private SQLiteConnection I0(String str, int i, CancellationSignal cancellationSignal) {
        SQLiteConnection sQLiteConnection;
        RuntimeException runtimeException;
        SQLiteConnection sQLiteConnectionZ0;
        SQLiteConnection sQLiteConnectionH0;
        boolean z = (i & 2) != 0;
        synchronized (this.b) {
            try {
                y0();
                if (cancellationSignal != null) {
                    cancellationSignal.throwIfCanceled();
                }
                if (((this.k != null && this.j.isEmpty()) || z) && (sQLiteConnectionH0 = H0(i)) != null) {
                    return sQLiteConnectionH0;
                }
                if (!z && (sQLiteConnectionZ0 = z0(str, i)) != null) {
                    return sQLiteConnectionZ0;
                }
                int iQ = Q(i);
                final ConnectionWaiter connectionWaiterX = X(Thread.currentThread(), SystemClock.uptimeMillis(), iQ, z, str, i);
                ConnectionWaiter connectionWaiter = null;
                for (ConnectionWaiter connectionWaiter2 = this.i; connectionWaiter2 != null; connectionWaiter2 = connectionWaiter2.a) {
                    if (iQ > connectionWaiter2.d) {
                        connectionWaiterX.a = connectionWaiter2;
                        break;
                    }
                    connectionWaiter = connectionWaiter2;
                }
                if (connectionWaiter != null) {
                    connectionWaiter.a = connectionWaiterX;
                } else {
                    this.i = connectionWaiterX;
                }
                final int i2 = connectionWaiterX.j;
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: net.zetetic.database.sqlcipher.SQLiteConnectionPool.1
                        @Override // android.os.CancellationSignal.OnCancelListener
                        public void onCancel() {
                            synchronized (SQLiteConnectionPool.this.b) {
                                try {
                                    ConnectionWaiter connectionWaiter3 = connectionWaiterX;
                                    if (connectionWaiter3.j == i2) {
                                        SQLiteConnectionPool.this.l(connectionWaiter3);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    });
                }
                try {
                    long j = connectionWaiterX.c + 30000;
                    long j2 = 30000;
                    while (true) {
                        if (this.c.compareAndSet(true, false)) {
                            synchronized (this.b) {
                                L0();
                            }
                        }
                        LockSupport.parkNanos(this, j2 * 1000000);
                        Thread.interrupted();
                        synchronized (this.b) {
                            try {
                                y0();
                                sQLiteConnection = connectionWaiterX.h;
                                runtimeException = connectionWaiterX.i;
                                if (sQLiteConnection != null || runtimeException != null) {
                                    break;
                                    break;
                                }
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                if (jUptimeMillis < j) {
                                    j2 = jUptimeMillis - j;
                                } else {
                                    U(jUptimeMillis - connectionWaiterX.c, i);
                                    j = jUptimeMillis + 30000;
                                    j2 = 30000;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (cancellationSignal != null) {
                            cancellationSignal.setOnCancelListener(null);
                        }
                        return sQLiteConnection;
                    }
                    o0(connectionWaiterX);
                    if (sQLiteConnection == null) {
                        throw runtimeException;
                    }
                    if (cancellationSignal != null) {
                        cancellationSignal.setOnCancelListener(null);
                    }
                    return sQLiteConnection;
                } catch (Throwable th2) {
                    if (cancellationSignal != null) {
                        cancellationSignal.setOnCancelListener(null);
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private void K(boolean z) {
        CloseGuard closeGuard = this.a;
        if (closeGuard != null) {
            if (z) {
                closeGuard.d();
            }
            this.a.a();
        }
        if (z) {
            return;
        }
        synchronized (this.b) {
            try {
                y0();
                this.f = false;
                n();
                int size = this.l.size();
                if (size != 0) {
                    Logger.e("SQLiteConnectionPool", "The connection pool for " + this.d.b + " has been closed but there are still " + size + " connections in use.  They will be closed as they are released back to the pool.");
                }
                L0();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void L0() {
        SQLiteConnection sQLiteConnectionH0;
        ConnectionWaiter connectionWaiter = this.i;
        ConnectionWaiter connectionWaiter2 = null;
        boolean z = false;
        boolean z2 = false;
        while (connectionWaiter != null) {
            boolean z3 = true;
            if (this.f) {
                try {
                    if (connectionWaiter.e || z) {
                        sQLiteConnectionH0 = null;
                    } else {
                        sQLiteConnectionH0 = z0(connectionWaiter.f, connectionWaiter.g);
                        if (sQLiteConnectionH0 == null) {
                            z = true;
                        }
                    }
                    if (sQLiteConnectionH0 == null && !z2 && (sQLiteConnectionH0 = H0(connectionWaiter.g)) == null) {
                        z2 = true;
                    }
                    if (sQLiteConnectionH0 != null) {
                        connectionWaiter.h = sQLiteConnectionH0;
                    } else if (z && z2) {
                        return;
                    } else {
                        z3 = false;
                    }
                } catch (RuntimeException e) {
                    connectionWaiter.i = e;
                }
            }
            ConnectionWaiter connectionWaiter3 = connectionWaiter.a;
            if (z3) {
                if (connectionWaiter2 != null) {
                    connectionWaiter2.a = connectionWaiter3;
                } else {
                    this.i = connectionWaiter3;
                }
                connectionWaiter.a = null;
                LockSupport.unpark(connectionWaiter.b);
            } else {
                connectionWaiter2 = connectionWaiter;
            }
            connectionWaiter = connectionWaiter3;
        }
    }

    private void M(SQLiteConnection sQLiteConnection, int i) {
        try {
            sQLiteConnection.K((i & 1) != 0);
            this.l.put(sQLiteConnection, AcquiredConnectionStatus.NORMAL);
        } catch (RuntimeException e) {
            Logger.b("SQLiteConnectionPool", "Failed to prepare acquired connection for session, closing it: " + sQLiteConnection + ", connectionFlags=" + i);
            E(sQLiteConnection);
            throw e;
        }
    }

    private static int Q(int i) {
        return (i & 4) != 0 ? 1 : 0;
    }

    private void U(long j, int i) {
        int i2;
        Thread threadCurrentThread = Thread.currentThread();
        StringBuilder sb = new StringBuilder();
        sb.append("The connection pool for database '");
        sb.append(this.d.b);
        sb.append("' has been unable to grant a connection to thread ");
        sb.append(threadCurrentThread.getId());
        sb.append(" (");
        sb.append(threadCurrentThread.getName());
        sb.append(") ");
        sb.append("with flags 0x");
        sb.append(Integer.toHexString(i));
        sb.append(" for ");
        sb.append(j * 0.001f);
        sb.append(" seconds.\n");
        ArrayList<String> arrayList = new ArrayList();
        int i3 = 0;
        if (this.l.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<SQLiteConnection> it = this.l.keySet().iterator();
            i2 = 0;
            while (it.hasNext()) {
                String strK = it.next().k();
                if (strK != null) {
                    arrayList.add(strK);
                    i3++;
                } else {
                    i2++;
                }
            }
        }
        int size = this.j.size();
        if (this.k != null) {
            size++;
        }
        sb.append("Connections: ");
        sb.append(i3);
        sb.append(" active, ");
        sb.append(i2);
        sb.append(" idle, ");
        sb.append(size);
        sb.append(" available.\n");
        if (!arrayList.isEmpty()) {
            sb.append("\nRequests in progress:\n");
            for (String str : arrayList) {
                sb.append("  ");
                sb.append(str);
                sb.append("\n");
            }
        }
        Logger.h("SQLiteConnectionPool", sb.toString());
    }

    private void V(AcquiredConnectionStatus acquiredConnectionStatus) {
        if (this.l.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.l.size());
        for (Map.Entry<SQLiteConnection, AcquiredConnectionStatus> entry : this.l.entrySet()) {
            AcquiredConnectionStatus value = entry.getValue();
            if (acquiredConnectionStatus != value && value != AcquiredConnectionStatus.DISCARD) {
                arrayList.add(entry.getKey());
            }
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.l.put((SQLiteConnection) arrayList.get(i), acquiredConnectionStatus);
        }
    }

    private ConnectionWaiter X(Thread thread, long j, int i, boolean z, String str, int i2) {
        ConnectionWaiter connectionWaiter = this.h;
        if (connectionWaiter != null) {
            this.h = connectionWaiter.a;
            connectionWaiter.a = null;
        } else {
            connectionWaiter = new ConnectionWaiter();
        }
        connectionWaiter.b = thread;
        connectionWaiter.c = j;
        connectionWaiter.d = i;
        connectionWaiter.e = z;
        connectionWaiter.f = str;
        connectionWaiter.g = i2;
        return connectionWaiter;
    }

    public static SQLiteConnectionPool d0(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        if (sQLiteDatabaseConfiguration == null) {
            throw new IllegalArgumentException("configuration must not be null.");
        }
        SQLiteConnectionPool sQLiteConnectionPool = new SQLiteConnectionPool(sQLiteDatabaseConfiguration);
        sQLiteConnectionPool.open();
        return sQLiteConnectionPool;
    }

    private SQLiteConnection i0(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, boolean z) {
        int i = this.g;
        this.g = i + 1;
        return SQLiteConnection.z(this, sQLiteDatabaseConfiguration, i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(ConnectionWaiter connectionWaiter) {
        if (connectionWaiter.h == null && connectionWaiter.i == null) {
            ConnectionWaiter connectionWaiter2 = null;
            for (ConnectionWaiter connectionWaiter3 = this.i; connectionWaiter3 != connectionWaiter; connectionWaiter3 = connectionWaiter3.a) {
                connectionWaiter2 = connectionWaiter3;
            }
            if (connectionWaiter2 != null) {
                connectionWaiter2.a = connectionWaiter.a;
            } else {
                this.i = connectionWaiter.a;
            }
            connectionWaiter.i = new OperationCanceledException();
            LockSupport.unpark(connectionWaiter.b);
            L0();
        }
    }

    private void m0() {
        SQLiteConnection sQLiteConnection = this.k;
        if (sQLiteConnection != null) {
            try {
                sQLiteConnection.C(this.d);
            } catch (RuntimeException e) {
                Logger.c("SQLiteConnectionPool", "Failed to reconfigure available primary connection, closing it: " + this.k, e);
                E(this.k);
                this.k = null;
            }
        }
        int size = this.j.size();
        int i = 0;
        while (i < size) {
            SQLiteConnection sQLiteConnection2 = this.j.get(i);
            try {
                sQLiteConnection2.C(this.d);
            } catch (RuntimeException e2) {
                Logger.c("SQLiteConnectionPool", "Failed to reconfigure available non-primary connection, closing it: " + sQLiteConnection2, e2);
                E(sQLiteConnection2);
                this.j.remove(i);
                size += -1;
                i--;
            }
            i++;
        }
        V(AcquiredConnectionStatus.RECONFIGURE);
    }

    private void n() {
        q();
        SQLiteConnection sQLiteConnection = this.k;
        if (sQLiteConnection != null) {
            E(sQLiteConnection);
            this.k = null;
        }
    }

    private boolean n0(SQLiteConnection sQLiteConnection, AcquiredConnectionStatus acquiredConnectionStatus) {
        if (acquiredConnectionStatus == AcquiredConnectionStatus.RECONFIGURE) {
            try {
                sQLiteConnection.C(this.d);
            } catch (RuntimeException e) {
                Logger.c("SQLiteConnectionPool", "Failed to reconfigure released connection, closing it: " + sQLiteConnection, e);
                acquiredConnectionStatus = AcquiredConnectionStatus.DISCARD;
            }
        }
        if (acquiredConnectionStatus != AcquiredConnectionStatus.DISCARD) {
            return true;
        }
        E(sQLiteConnection);
        return false;
    }

    private void o0(ConnectionWaiter connectionWaiter) {
        connectionWaiter.a = this.h;
        connectionWaiter.b = null;
        connectionWaiter.f = null;
        connectionWaiter.h = null;
        connectionWaiter.i = null;
        connectionWaiter.j++;
        this.h = connectionWaiter;
    }

    private void open() {
        this.k = i0(this.d, true);
        this.f = true;
        this.a.c("close");
    }

    private void q() {
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            E(this.j.get(i));
        }
        this.j.clear();
    }

    private void u0() {
        if ((this.d.c & 536870912) != 0) {
            this.e = SQLiteGlobal.f();
        } else {
            this.e = 1;
        }
    }

    private void y0() {
        if (!this.f) {
            throw new IllegalStateException("Cannot perform this operation because the connection pool has been closed.");
        }
    }

    private SQLiteConnection z0(String str, int i) {
        int size = this.j.size();
        if (size > 1 && str != null) {
            for (int i2 = 0; i2 < size; i2++) {
                SQLiteConnection sQLiteConnection = this.j.get(i2);
                if (sQLiteConnection.w(str)) {
                    this.j.remove(i2);
                    M(sQLiteConnection, i);
                    return sQLiteConnection;
                }
            }
        }
        if (size > 0) {
            SQLiteConnection sQLiteConnectionRemove = this.j.remove(size - 1);
            M(sQLiteConnectionRemove, i);
            return sQLiteConnectionRemove;
        }
        int size2 = this.l.size();
        if (this.k != null) {
            size2++;
        }
        if (size2 >= this.e) {
            return null;
        }
        SQLiteConnection sQLiteConnectionI0 = i0(this.d, false);
        M(sQLiteConnectionI0, i);
        return sQLiteConnectionI0;
    }

    void b0() {
        Logger.h("SQLiteConnectionPool", "A SQLiteConnection object for database '" + this.d.b + "' was leaked!  Please fix your application to end transactions in progress properly and to close the database when it is no longer needed.");
        this.c.set(true);
    }

    public SQLiteConnection c(String str, int i, CancellationSignal cancellationSignal) {
        return I0(str, i, cancellationSignal);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        K(false);
    }

    protected void finalize() throws Throwable {
        try {
            K(true);
        } finally {
            super.finalize();
        }
    }

    public void j0(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        if (sQLiteDatabaseConfiguration == null) {
            throw new IllegalArgumentException("configuration must not be null.");
        }
        synchronized (this.b) {
            try {
                y0();
                boolean z = ((sQLiteDatabaseConfiguration.c ^ this.d.c) & 536870912) != 0;
                if (z) {
                    if (!this.l.isEmpty()) {
                        throw new IllegalStateException("Write Ahead Logging (WAL) mode cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
                    }
                    q();
                }
                if (sQLiteDatabaseConfiguration.f != this.d.f && !this.l.isEmpty()) {
                    throw new IllegalStateException("Foreign Key Constraints cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
                }
                if (!Arrays.equals(sQLiteDatabaseConfiguration.g, this.d.g)) {
                    this.k.i(sQLiteDatabaseConfiguration.g);
                    this.d.c(sQLiteDatabaseConfiguration);
                    q();
                    m0();
                }
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.d;
                if (sQLiteDatabaseConfiguration2.c != sQLiteDatabaseConfiguration.c) {
                    if (z) {
                        n();
                    }
                    SQLiteConnection sQLiteConnectionI0 = i0(sQLiteDatabaseConfiguration, true);
                    n();
                    H();
                    this.k = sQLiteConnectionI0;
                    this.d.c(sQLiteDatabaseConfiguration);
                    u0();
                } else {
                    sQLiteDatabaseConfiguration2.c(sQLiteDatabaseConfiguration);
                    u0();
                    F();
                    m0();
                }
                L0();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q0(SQLiteConnection sQLiteConnection) {
        synchronized (this.b) {
            try {
                AcquiredConnectionStatus acquiredConnectionStatusRemove = this.l.remove(sQLiteConnection);
                if (acquiredConnectionStatusRemove == null) {
                    throw new IllegalStateException("Cannot perform this operation because the specified connection was not acquired from this pool or has already been released.");
                }
                if (!this.f) {
                    E(sQLiteConnection);
                } else if (sQLiteConnection.x()) {
                    if (n0(sQLiteConnection, acquiredConnectionStatusRemove)) {
                        this.k = sQLiteConnection;
                    }
                    L0();
                } else if (this.j.size() >= this.e - 1) {
                    E(sQLiteConnection);
                } else {
                    if (n0(sQLiteConnection, acquiredConnectionStatusRemove)) {
                        this.j.add(sQLiteConnection);
                    }
                    L0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "SQLiteConnectionPool: " + this.d.a;
    }
}
