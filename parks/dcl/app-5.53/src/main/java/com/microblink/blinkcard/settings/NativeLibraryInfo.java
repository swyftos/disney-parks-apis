package com.microblink.blinkcard.settings;

import com.microblink.blinkcard.secured.IIIlIllllI;
import com.microblink.blinkcard.secured.IIllIIlllI;
import com.microblink.blinkcard.secured.lIlIIllIll;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class NativeLibraryInfo {
    public final long llIIlIlIIl;

    static {
        lIlIIllIll.IlIllIlIIl();
        lIlIIllIll.IlIllIlIIl();
    }

    public NativeLibraryInfo(long j) {
        this.llIIlIlIIl = j;
    }

    public static IIllIIlllI IllIIIllII() {
        return new IIllIIlllI(getNativeBuildVersion(), IIIlIllllI.IlIllIlIIl(8)[nativeObtainProductId()]);
    }

    public static native String getNativeBuildVersion();

    public static native boolean isProtectionEnabled();

    private static native void nativeDestruct(long j);

    private static native String nativeGetErrorList(long j);

    private static native boolean nativeIsLibrarySuccessfullyInitialized(long j);

    private static native int nativeObtainProductId();

    public final boolean IlIllIlIIl() {
        return nativeIsLibrarySuccessfullyInitialized(this.llIIlIlIIl);
    }

    public final void finalize() throws Throwable {
        super.finalize();
        long j = this.llIIlIlIIl;
        if (j != 0) {
            nativeDestruct(j);
        }
    }

    public final String llIIlIlIIl() {
        String strNativeGetErrorList = nativeGetErrorList(this.llIIlIlIIl);
        return strNativeGetErrorList == null ? "" : strNativeGetErrorList;
    }
}
