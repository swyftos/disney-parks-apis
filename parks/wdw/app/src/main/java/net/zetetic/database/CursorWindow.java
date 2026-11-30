package net.zetetic.database;

import android.database.CharArrayBuffer;
import net.zetetic.database.sqlcipher.SQLiteClosable;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes7.dex */
public class CursorWindow extends SQLiteClosable {
    public static int f = 16384;
    private final int b;
    public long c;
    private int d;
    private final String e;

    public CursorWindow(String str) {
        this(str, Http2.INITIAL_MAX_FRAME_SIZE);
    }

    private void H() {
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

    public void E() {
        this.d = 0;
        nativeClear(this.c);
    }

    public void F(int i, int i2, CharArrayBuffer charArrayBuffer) {
        if (charArrayBuffer == null) {
            throw new IllegalArgumentException("CharArrayBuffer should not be null");
        }
        char[] charArray = j0(i, i2).toCharArray();
        charArrayBuffer.data = charArray;
        charArrayBuffer.sizeCopied = charArray.length;
    }

    public byte[] K(int i, int i2) {
        return nativeGetBlob(this.c, i - this.d, i2);
    }

    public double M(int i, int i2) {
        return nativeGetDouble(this.c, i - this.d, i2);
    }

    public float Q(int i, int i2) {
        return (float) M(i, i2);
    }

    public int U(int i, int i2) {
        return (int) V(i, i2);
    }

    public long V(int i, int i2) {
        return nativeGetLong(this.c, i - this.d, i2);
    }

    public String X() {
        return this.e;
    }

    public int b0() {
        return nativeGetNumRows(this.c);
    }

    public short d0(int i, int i2) {
        return (short) V(i, i2);
    }

    protected void finalize() throws Throwable {
        try {
            H();
        } finally {
            super.finalize();
        }
    }

    public int i0() {
        return this.d;
    }

    public String j0(int i, int i2) {
        return nativeGetString(this.c, i - this.d, i2);
    }

    public int m0(int i, int i2) {
        return nativeGetType(this.c, i - this.d, i2);
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    protected void n() {
        H();
    }

    public void n0(int i) {
        this.d = i;
    }

    public String toString() {
        return X() + " {" + Long.toHexString(this.c) + "}";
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
