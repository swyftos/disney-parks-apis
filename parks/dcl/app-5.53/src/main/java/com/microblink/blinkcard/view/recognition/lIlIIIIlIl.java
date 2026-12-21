package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import com.microblink.blinkcard.secured.llllllIllI;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIlIIIIlIl {
    public final /* synthetic */ RecognizerRunnerView llIIlIlIIl;

    public lIlIIIIlIl(RecognizerRunnerView recognizerRunnerView) {
        this.llIIlIlIIl = recognizerRunnerView;
    }

    public final IlIllIlllI IlIllIlIIl() {
        return this.llIIlIlIIl.IIllIllIII;
    }

    public final llllllIllI IllIIIIllI() {
        if (this.llIIlIlIIl.IlllIlllll.get()) {
            return null;
        }
        return (llllllIllI) this.llIIlIlIIl.lIlIllIIll.getAndSet(null);
    }

    public final RecognitionProcessCallback IllIIIllII() {
        return this.llIIlIlIIl.IlIIlllIll;
    }

    public final RecognizerBundle llIIIlllll() {
        return this.llIIlIlIIl.IlllllIIIl;
    }

    public final IlIllIlllI llIIlIlIIl() {
        return this.llIIlIlIIl.IIllIllIII;
    }
}
