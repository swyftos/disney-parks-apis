package com.microblink.blinkcard.recognition.callback;

import xg0.k3;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class NativeCancelDelegate {
    public long a;
    public boolean b = true;

    static {
        k3.a();
    }

    public NativeCancelDelegate() {
        this.a = 0L;
        this.a = nativeConstruct();
    }

    private native long nativeConstruct();

    private static native void nativeDestruct(long j);

    private static native void nativeSetPaused(long j, boolean z);

    public final void a(boolean z) {
        this.b = z;
        nativeSetPaused(this.a, z);
    }

    public final void finalize() throws Throwable {
        super.finalize();
        long j = this.a;
        if (j != 0) {
            nativeDestruct(j);
            this.a = 0L;
        }
    }
}
