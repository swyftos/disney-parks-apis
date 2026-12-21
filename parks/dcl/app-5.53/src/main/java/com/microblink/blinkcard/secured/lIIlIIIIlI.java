package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.util.Log;
import java.util.Timer;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIIlIIIIlI implements Runnable {
    public final /* synthetic */ NativeRecognizerWrapper IlIllIlIIl;
    public final /* synthetic */ boolean llIIlIlIIl;

    public lIIlIIIIlI(NativeRecognizerWrapper nativeRecognizerWrapper, boolean z) {
        this.IlIllIlIIl = nativeRecognizerWrapper;
        this.llIIlIlIIl = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.IlIllIlIIl.IIlIIIllIl.get()) {
            return;
        }
        Log.d(NativeRecognizerWrapper.class, "RESETTING RECOGNIZERS", new Object[0]);
        NativeRecognizerWrapper.resetRecognizers(this.IlIllIlIIl.lllIlIlIIl, this.llIIlIlIIl);
        NativeRecognizerWrapper nativeRecognizerWrapper = this.IlIllIlIIl;
        Timer timer = nativeRecognizerWrapper.IllIIIllII;
        if (timer != null) {
            timer.cancel();
        }
        nativeRecognizerWrapper.IlIllIlIIl = false;
        nativeRecognizerWrapper.IllIIIllII = null;
        if (this.llIIlIlIIl) {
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
}
