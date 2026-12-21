package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import java.util.TimerTask;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIlllIIll extends TimerTask {
    public final /* synthetic */ NativeRecognizerWrapper llIIlIlIIl;

    public llIlllIIll(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.llIIlIlIIl = nativeRecognizerWrapper;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.llIIlIlIIl.IlIllIlIIl = true;
        this.llIIlIlIIl.IllIIIllII = null;
    }
}
