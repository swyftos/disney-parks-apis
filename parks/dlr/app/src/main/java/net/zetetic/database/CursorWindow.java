package net.zetetic.database;

import android.database.CharArrayBuffer;
import kotlinx.serialization.json.internal.ReaderJsonLexerKt;
import net.zetetic.database.sqlcipher.SQLiteClosable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class CursorWindow extends SQLiteClosable {
    public static int f = 16384;
    private final int b;
    public long c;
    private int d;
    private final String e;

    public CursorWindow(String str) {
        this(str, ReaderJsonLexerKt.BATCH_SIZE);
    }

    private void D() {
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

    public byte[] H(int i, int i2) {
        return nativeGetBlob(this.c, i - this.d, i2);
    }

    public double K(int i, int i2) {
        return nativeGetDouble(this.c, i - this.d, i2);
    }

    public float O(int i, int i2) {
        return (float) K(i, i2);
    }

    public int P(int i, int i2) {
        return (int) Q(i, i2);
    }

    public long Q(int i, int i2) {
        return nativeGetLong(this.c, i - this.d, i2);
    }

    public String V() {
        return this.e;
    }

    public int W() {
        return nativeGetNumRows(this.c);
    }

    public short Y(int i, int i2) {
        return (short) Q(i, i2);
    }

    public int b0() {
        return this.d;
    }

    public String c0(int i, int i2) {
        return nativeGetString(this.c, i - this.d, i2);
    }

    public int d0(int i, int i2) {
        return nativeGetType(this.c, i - this.d, i2);
    }

    protected void finalize() throws Throwable {
        try {
            D();
        } finally {
            super.finalize();
        }
    }

    public void j0(int i) {
        this.d = i;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    protected void n() {
        D();
    }

    public String toString() {
        return V() + " {" + Long.toHexString(this.c) + "}";
    }

    public void u() {
        this.d = 0;
        nativeClear(this.c);
    }

    public void w(int i, int i2, CharArrayBuffer charArrayBuffer) {
        if (charArrayBuffer == null) {
            throw new IllegalArgumentException("CharArrayBuffer should not be null");
        }
        char[] charArray = c0(i, i2).toCharArray();
        charArrayBuffer.data = charArray;
        charArrayBuffer.sizeCopied = charArray.length;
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
