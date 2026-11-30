package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
