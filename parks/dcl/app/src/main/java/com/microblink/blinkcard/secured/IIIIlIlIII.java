package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IIIIlIlIII implements Runnable {
    public final /* synthetic */ NativeRecognizerWrapper llIIlIlIIl;

    public IIIIlIlIII(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.llIIlIlIIl = nativeRecognizerWrapper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.llIIlIlIIl.llIIlIlIIl.get() == lllIlIIIII.DONE) {
            this.llIIlIlIIl.IllIIIllII();
        }
    }
}
