package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
