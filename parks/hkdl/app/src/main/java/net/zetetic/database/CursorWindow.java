package net.zetetic.database;

import android.database.CharArrayBuffer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import net.zetetic.database.sqlcipher.SQLiteClosable;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class CursorWindow extends SQLiteClosable {
    public static int f = 16384;
    private final int b;
    public long c;
    private int d;
    private final String e;

    public CursorWindow(String str) {
        this(str, 16384);
    }

    private void l() {
        long j = this.c;
        if (j != 0) {
            nativeDispose(j);
            this.c = 0L;
        }
    }

    private static native boolean nativeAllocRow(long j);

    private static native void nativeClear(long j);

    private static native long nativeCreate(String str, int i);

    private static native void nativeDispose(long j);

    private static native void nativeFreeLastRow(long j);

    private static native byte[] nativeGetBlob(long j, int i, int i2);

    private static native double nativeGetDouble(long j, int i, int i2);

    private static native long nativeGetLong(long j, int i, int i2);

    private static native String nativeGetName(long j);

    private static native int nativeGetNumRows(long j);

    private static native String nativeGetString(long j, int i, int i2);

    private static native int nativeGetType(long j, int i, int i2);

    private static native boolean nativePutBlob(long j, byte[] bArr, int i, int i2);

    private static native boolean nativePutDouble(long j, double d, int i, int i2);

    private static native boolean nativePutLong(long j, long j2, int i, int i2);

    private static native boolean nativePutNull(long j, int i, int i2);

    private static native boolean nativePutString(long j, String str, int i, int i2);

    private static native boolean nativeSetNumColumns(long j, int i);

    public int A(int i, int i2) {
        return (int) B(i, i2);
    }

    public long B(int i, int i2) {
        return nativeGetLong(this.c, i - this.d, i2);
    }

    public String F() {
        return this.e;
    }

    public int M() {
        return nativeGetNumRows(this.c);
    }

    public short O(int i, int i2) {
        return (short) B(i, i2);
    }

    public int S() {
        return this.d;
    }

    public String T(int i, int i2) {
        return nativeGetString(this.c, i - this.d, i2);
    }

    public int V(int i, int i2) {
        return nativeGetType(this.c, i - this.d, i2);
    }

    public void W(int i) {
        this.d = i;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    protected void b() {
        l();
    }

    protected void finalize() throws Throwable {
        try {
            l();
        } finally {
            super.finalize();
        }
    }

    public void i() {
        this.d = 0;
        nativeClear(this.c);
    }

    public void k(int i, int i2, CharArrayBuffer charArrayBuffer) {
        if (charArrayBuffer == null) {
            throw new IllegalArgumentException("CharArrayBuffer should not be null");
        }
        char[] charArray = T(i, i2).toCharArray();
        charArrayBuffer.data = charArray;
        charArrayBuffer.sizeCopied = charArray.length;
    }

    public byte[] q(int i, int i2) {
        return nativeGetBlob(this.c, i - this.d, i2);
    }

    public double s(int i, int i2) {
        return nativeGetDouble(this.c, i - this.d, i2);
    }

    public String toString() {
        return F() + " {" + Long.toHexString(this.c) + Constants.URL_TOKEN_CHARACTER_END;
    }

    public float y(int i, int i2) {
        return (float) s(i, i2);
    }

    public CursorWindow(String str, int i) {
        this.d = 0;
        this.b = i;
        str = (str == null || str.length() == 0) ? "<unnamed>" : str;
        this.e = str;
        long jNativeCreate = nativeCreate(str, i);
        this.c = jNativeCreate;
        if (jNativeCreate != 0) {
            return;
        }
        throw new CursorWindowAllocationException("Cursor window allocation of " + (i / 1024) + " kb failed. ");
    }
}
