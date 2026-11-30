package net.zetetic.database.sqlcipher;

import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import java.util.Arrays;
import r9.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class SQLiteProgram extends SQLiteClosable implements e {
    private static final String[] h = new String[0];
    private final SQLiteDatabase b;
    private final String c;
    private final boolean d;
    private final String[] e;
    private final int f;
    private final Object[] g;

    SQLiteProgram(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr, CancellationSignal cancellationSignal) {
        this.b = sQLiteDatabase;
        String strTrim = str.trim();
        this.c = strTrim;
        int sqlStatementType = DatabaseUtils.getSqlStatementType(strTrim);
        if (sqlStatementType == 4 || sqlStatementType == 5 || sqlStatementType == 6) {
            this.d = false;
            this.e = h;
            this.f = 0;
        } else {
            boolean z = sqlStatementType == 1;
            SQLiteStatementInfo sQLiteStatementInfo = new SQLiteStatementInfo();
            sQLiteDatabase.W().n(strTrim, sQLiteDatabase.V(z), cancellationSignal, sQLiteStatementInfo);
            this.d = sQLiteStatementInfo.c;
            this.e = sQLiteStatementInfo.b;
            this.f = sQLiteStatementInfo.a;
        }
        if (objArr != null && objArr.length > this.f) {
            throw new IllegalArgumentException("Too many bind arguments.  " + objArr.length + " arguments were provided but the statement needs " + this.f + " arguments.");
        }
        int i = this.f;
        if (i == 0) {
            this.g = null;
            return;
        }
        Object[] objArr2 = new Object[i];
        this.g = objArr2;
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
    }

    private void u(int i, Object obj) {
        if (i >= 1 && i <= this.f) {
            this.g[i - 1] = obj;
            return;
        }
        throw new IllegalArgumentException("Cannot bind argument at index " + i + " because the index is out of range.  The statement has " + this.f + " parameters.");
    }

    public void D(String[] strArr) {
        if (strArr != null) {
            for (int length = strArr.length; length != 0; length--) {
                N(length, strArr[length - 1]);
            }
        }
    }

    public void H() {
        Object[] objArr = this.g;
        if (objArr != null) {
            Arrays.fill(objArr, (Object) null);
        }
    }

    final Object[] K() {
        return this.g;
    }

    public void N(int i, String str) {
        if (str != null) {
            u(i, str);
            return;
        }
        throw new IllegalArgumentException("the bind value at index " + i + " is null");
    }

    protected final int O() {
        return this.b.V(this.d);
    }

    final SQLiteDatabase P() {
        return this.b;
    }

    protected final SQLiteSession Q() {
        return this.b.W();
    }

    String V() {
        return this.c;
    }

    protected final void W(SQLiteException sQLiteException) {
        this.b.k0(sQLiteException);
    }

    public void f(int i, long j) {
        u(i, Long.valueOf(j));
    }

    public void g(int i, byte[] bArr) {
        if (bArr != null) {
            u(i, bArr);
            return;
        }
        throw new IllegalArgumentException("the bind value at index " + i + " is null");
    }

    final String[] getColumnNames() {
        return this.e;
    }

    public void h(int i) {
        u(i, null);
    }

    public void i(int i, double d) {
        u(i, Double.valueOf(d));
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    protected void n() {
        H();
    }

    public void w(Object... objArr) {
        if (objArr != null) {
            for (int length = objArr.length; length != 0; length--) {
                u(length, objArr[length - 1]);
            }
        }
    }
}
