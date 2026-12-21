package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIIllllllI implements Runnable {
    public final /* synthetic */ NativeRecognizerWrapper IlIllIlIIl;
    public final /* synthetic */ CountDownLatch llIIlIlIIl;

    public IIIllllllI(NativeRecognizerWrapper nativeRecognizerWrapper, CountDownLatch countDownLatch) {
        this.IlIllIlIIl = nativeRecognizerWrapper;
        this.llIIlIlIIl = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeRecognizerWrapper nativeRecognizerWrapper = this.IlIllIlIIl;
        NativeRecognizerWrapper nativeRecognizerWrapper2 = NativeRecognizerWrapper.INSTANCE;
        nativeRecognizerWrapper.IlIllIlIIl();
        this.llIIlIlIIl.countDown();
        llIIllllII lliilllliiLlIIlIlIIl = llIIllllII.llIIlIlIIl();
        lllllllIll lllllllill = lliilllliiLlIIlIlIIl.IlIllIlIIl;
        if (lllllllill == null) {
            throw new IllegalStateException("PingManager.setup wasn't called and pingExtras instance is null.");
        }
        lliilllliiLlIIlIlIIl.IllIIIllII = true;
        lllllllill.llIIlIlIIl.clear();
        lllllllill.IlIllIlIIl.clear();
    }
}
