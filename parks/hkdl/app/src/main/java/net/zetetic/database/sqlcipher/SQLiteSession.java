package net.zetetic.database.sqlcipher;

import android.database.DatabaseUtils;
import android.os.CancellationSignal;
import net.zetetic.database.CursorWindow;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class SQLiteSession {
    private final SQLiteConnectionPool a;
    private SQLiteConnection b;
    private int c;
    private int d;
    private Transaction e;
    private Transaction f;

    private static final class Transaction {
        public Transaction a;
        public int b;
        public SQLiteTransactionListener c;
        public boolean d;
        public boolean e;

        private Transaction() {
        }
    }

    public SQLiteSession(SQLiteConnectionPool sQLiteConnectionPool) {
        if (sQLiteConnectionPool == null) {
            throw new IllegalArgumentException("connectionPool must not be null");
        }
        this.a = sQLiteConnectionPool;
    }

    private void a(String str, int i, CancellationSignal cancellationSignal) {
        if (this.b == null) {
            this.b = this.a.f(str, i, cancellationSignal);
            this.c = i;
        }
        this.d++;
    }

    private void c(int i, SQLiteTransactionListener sQLiteTransactionListener, int i2, CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        if (this.f == null) {
            a(null, i2, cancellationSignal);
        }
        try {
            if (this.f == null) {
                if (i == 1) {
                    this.b.n("BEGIN IMMEDIATE;", null, cancellationSignal);
                } else if (i != 2) {
                    this.b.n("BEGIN;", null, cancellationSignal);
                } else {
                    this.b.n("BEGIN EXCLUSIVE;", null, cancellationSignal);
                }
            }
            if (sQLiteTransactionListener != null) {
                try {
                    sQLiteTransactionListener.onBegin();
                } catch (RuntimeException e) {
                    if (this.f == null) {
                        this.b.n("ROLLBACK;", null, cancellationSignal);
                    }
                    throw e;
                }
            }
            Transaction transactionM = m(i, sQLiteTransactionListener);
            transactionM.a = this.f;
            this.f = transactionM;
        } catch (Throwable th) {
            if (this.f == null) {
                p();
            }
            throw th;
        }
    }

    private void e(CancellationSignal cancellationSignal, boolean z) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        Transaction transaction = this.f;
        boolean z2 = false;
        boolean z3 = (transaction.d || z) && !transaction.e;
        SQLiteTransactionListener sQLiteTransactionListener = transaction.c;
        if (sQLiteTransactionListener != null) {
            try {
                if (z3) {
                    sQLiteTransactionListener.onCommit();
                } else {
                    sQLiteTransactionListener.onRollback();
                }
            } catch (RuntimeException e) {
                e = e;
            }
        }
        z2 = z3;
        e = null;
        this.f = transaction.a;
        o(transaction);
        Transaction transaction2 = this.f;
        if (transaction2 == null) {
            try {
                if (z2) {
                    this.b.n("COMMIT;", null, cancellationSignal);
                } else {
                    this.b.n("ROLLBACK;", null, cancellationSignal);
                }
                p();
            } catch (Throwable th) {
                p();
                throw th;
            }
        } else if (!z2) {
            transaction2.e = true;
        }
        if (e != null) {
            throw e;
        }
    }

    private boolean k(String str, Object[] objArr, int i, CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        int sqlStatementType = DatabaseUtils.getSqlStatementType(str);
        if (sqlStatementType == 4) {
            b(2, null, i, cancellationSignal);
            return true;
        }
        if (sqlStatementType == 5) {
            q();
            d(cancellationSignal);
            return true;
        }
        if (sqlStatementType != 6) {
            return false;
        }
        d(cancellationSignal);
        return true;
    }

    private Transaction m(int i, SQLiteTransactionListener sQLiteTransactionListener) {
        Transaction transaction = this.e;
        if (transaction != null) {
            this.e = transaction.a;
            transaction.a = null;
            transaction.d = false;
            transaction.e = false;
        } else {
            transaction = new Transaction();
        }
        transaction.b = i;
        transaction.c = sQLiteTransactionListener;
        return transaction;
    }

    private void o(Transaction transaction) {
        transaction.a = this.e;
        transaction.c = null;
        this.e = transaction;
    }

    private void p() {
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            try {
                this.a.j0(this.b);
            } finally {
                this.b = null;
            }
        }
    }

    private void r() {
        if (this.f == null) {
            throw new IllegalStateException("Cannot perform this operation because there is no current transaction.");
        }
    }

    private void s() {
        Transaction transaction = this.f;
        if (transaction != null && transaction.d) {
            throw new IllegalStateException("Cannot perform this operation because the transaction has already been marked successful.  The only thing you can do now is call endTransaction().");
        }
    }

    public void b(int i, SQLiteTransactionListener sQLiteTransactionListener, int i2, CancellationSignal cancellationSignal) {
        s();
        c(i, sQLiteTransactionListener, i2, cancellationSignal);
    }

    public void d(CancellationSignal cancellationSignal) {
        r();
        e(cancellationSignal, false);
    }

    public void f(String str, Object[] objArr, int i, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (k(str, objArr, i, cancellationSignal)) {
            return;
        }
        a(str, i, cancellationSignal);
        try {
            this.b.n(str, objArr, cancellationSignal);
        } finally {
            p();
        }
    }

    public int g(String str, Object[] objArr, int i, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (k(str, objArr, i, cancellationSignal)) {
            return 0;
        }
        a(str, i, cancellationSignal);
        try {
            return this.b.o(str, objArr, cancellationSignal);
        } finally {
            p();
        }
    }

    public int h(String str, Object[] objArr, CursorWindow cursorWindow, int i, int i2, boolean z, int i3, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cursorWindow == null) {
            throw new IllegalArgumentException("window must not be null.");
        }
        if (k(str, objArr, i3, cancellationSignal)) {
            cursorWindow.i();
            return 0;
        }
        a(str, i3, cancellationSignal);
        try {
            return this.b.p(str, objArr, cursorWindow, i, i2, z, cancellationSignal);
        } finally {
            p();
        }
    }

    public long i(String str, Object[] objArr, int i, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (k(str, objArr, i, cancellationSignal)) {
            return 0L;
        }
        a(str, i, cancellationSignal);
        try {
            return this.b.q(str, objArr, cancellationSignal);
        } finally {
            p();
        }
    }

    public long j(String str, Object[] objArr, int i, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (k(str, objArr, i, cancellationSignal)) {
            return 0L;
        }
        a(str, i, cancellationSignal);
        try {
            return this.b.r(str, objArr, cancellationSignal);
        } finally {
            p();
        }
    }

    public boolean l() {
        return this.f != null;
    }

    public void n(String str, int i, CancellationSignal cancellationSignal, SQLiteStatementInfo sQLiteStatementInfo) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        a(str, i, cancellationSignal);
        try {
            this.b.B(str, sQLiteStatementInfo);
        } finally {
            p();
        }
    }

    public void q() {
        r();
        s();
        this.f.d = true;
    }
}
