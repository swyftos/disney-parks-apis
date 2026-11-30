package net.zetetic.database.sqlcipher;

import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import java.util.Arrays;
import k9.e;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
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
            sQLiteDatabase.M().n(strTrim, sQLiteDatabase.F(z), cancellationSignal, sQLiteStatementInfo);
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

    private void i(int i, Object obj) {
        if (i >= 1 && i <= this.f) {
            this.g[i - 1] = obj;
            return;
        }
        throw new IllegalArgumentException("Cannot bind argument at index " + i + " because the index is out of range.  The statement has " + this.f + " parameters.");
    }

    final SQLiteDatabase A() {
        return this.b;
    }

    protected final SQLiteSession B() {
        return this.b.M();
    }

    String F() {
        return this.c;
    }

    public void I0(int i, double d) {
        i(i, Double.valueOf(d));
    }

    public void L(int i, String str) {
        if (str != null) {
            i(i, str);
            return;
        }
        throw new IllegalArgumentException("the bind value at index " + i + " is null");
    }

    protected final void M(SQLiteException sQLiteException) {
        this.b.X(sQLiteException);
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    protected void b() {
        q();
    }

    public void d(int i, long j) {
        i(i, Long.valueOf(j));
    }

    public void e(int i, byte[] bArr) {
        if (bArr != null) {
            i(i, bArr);
            return;
        }
        throw new IllegalArgumentException("the bind value at index " + i + " is null");
    }

    final String[] getColumnNames() {
        return this.e;
    }

    public void k(Object... objArr) {
        if (objArr != null) {
            for (int length = objArr.length; length != 0; length--) {
                i(length, objArr[length - 1]);
            }
        }
    }

    public void l(String[] strArr) {
        if (strArr != null) {
            for (int length = strArr.length; length != 0; length--) {
                L(length, strArr[length - 1]);
            }
        }
    }

    public void p(int i) {
        i(i, null);
    }

    public void q() {
        Object[] objArr = this.g;
        if (objArr != null) {
            Arrays.fill(objArr, (Object) null);
        }
    }

    final Object[] s() {
        return this.g;
    }

    protected final int y() {
        return this.b.F(this.d);
    }
}
