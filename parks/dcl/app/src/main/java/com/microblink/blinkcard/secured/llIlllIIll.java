package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import java.util.TimerTask;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
