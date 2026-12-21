package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIlIlIllll implements Runnable {
    public final /* synthetic */ IIllIlIIII IlIllIlIIl;
    public final /* synthetic */ NativeRecognizerWrapper IllIIIllII;
    public final /* synthetic */ RecognizerBundle llIIlIlIIl;

    public IIlIlIllll(NativeRecognizerWrapper nativeRecognizerWrapper, RecognizerBundle recognizerBundle, IIllIlIIII iIllIlIIII) {
        this.IllIIIllII = nativeRecognizerWrapper;
        this.llIIlIlIIl = recognizerBundle;
        this.IlIllIlIIl = iIllIlIIII;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeRecognizerWrapper.llIIlIlIIl(this.IllIIIllII, this.llIIlIlIIl, this.IlIllIlIIl);
    }
}
