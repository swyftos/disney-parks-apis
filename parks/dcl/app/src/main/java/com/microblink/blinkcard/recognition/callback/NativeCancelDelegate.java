package com.microblink.blinkcard.recognition.callback;

import com.microblink.blinkcard.secured.lIlIIllIll;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public class NativeCancelDelegate {
    public boolean IlIllIlIIl = true;
    public long llIIlIlIIl;

    static {
        lIlIIllIll.IlIllIlIIl();
    }

    public NativeCancelDelegate() {
        this.llIIlIlIIl = 0L;
        this.llIIlIlIIl = nativeConstruct();
    }

    private native long nativeConstruct();

    private static native void nativeDestruct(long j);

    private static native void nativeSetPaused(long j, boolean z);

    public final void finalize() throws Throwable {
        super.finalize();
        long j = this.llIIlIlIIl;
        if (j != 0) {
            nativeDestruct(j);
            this.llIIlIlIIl = 0L;
        }
    }

    public final void llIIlIlIIl(boolean z) {
        this.IlIllIlIIl = z;
        nativeSetPaused(this.llIIlIlIIl, z);
    }
}
