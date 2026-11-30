package com.microblink.blinkcard.settings;

import com.coroutines.MMEConstants;
import xg0.k3;
import xg0.n0;
import xg0.q;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class NativeLibraryInfo {
    public final long a;

    static {
        k3.a();
        k3.a();
    }

    public NativeLibraryInfo(long j) {
        this.a = j;
    }

    public static n0 b() {
        return new n0(getNativeBuildVersion(), q.a(8)[nativeObtainProductId()]);
    }

    public static native String getNativeBuildVersion();

    private static native void nativeDestruct(long j);

    private static native String nativeGetErrorList(long j);

    private static native boolean nativeIsLibrarySuccessfullyInitialized(long j);

    private static native int nativeObtainProductId();

    public final boolean a() {
        return nativeIsLibrarySuccessfullyInitialized(this.a);
    }

    public final String c() {
        String strNativeGetErrorList = nativeGetErrorList(this.a);
        return strNativeGetErrorList == null ? MMEConstants.EMPTY : strNativeGetErrorList;
    }

    public final void finalize() throws Throwable {
        super.finalize();
        long j = this.a;
        if (j != 0) {
            nativeDestruct(j);
        }
    }
}
