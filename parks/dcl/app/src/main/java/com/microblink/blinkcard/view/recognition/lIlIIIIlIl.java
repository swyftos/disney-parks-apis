package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import com.microblink.blinkcard.secured.llllllIllI;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
