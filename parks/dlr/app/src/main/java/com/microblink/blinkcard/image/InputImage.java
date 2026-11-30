package com.microblink.blinkcard.image;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class InputImage {
    public long a;
    public final boolean b;
    public Object c;

    public InputImage(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    private static native void nativeDestruct(long j);

    private static native int nativeGetHeight(long j);

    private static native void nativeGetRoi(long j, int[] iArr);

    private static native int nativeGetWidth(long j);

    private static native Image nativeToImage(long j);

    public final Image a() {
        long j = this.a;
        if (j != 0) {
            return nativeToImage(j);
        }
        throw new IllegalStateException("Cannot use disposed image!");
    }

    public final void finalize() throws Throwable {
        super.finalize();
        long j = this.a;
        if (j != 0 && this.b) {
            nativeDestruct(j);
        }
        this.a = 0L;
    }
}
