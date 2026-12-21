package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lllllllIIl implements Runnable {
    public final /* synthetic */ RecognizerBundle IlIllIlIIl;
    public final /* synthetic */ RecognitionProcessCallback IllIIIIllI;
    public final /* synthetic */ IIllIlIIII IllIIIllII;
    public final /* synthetic */ IIlIlIlIlI lIlIIIIlIl;
    public final /* synthetic */ llllllIllI llIIIlllll;
    public final /* synthetic */ NativeRecognizerWrapper llIIlIIlll;
    public final /* synthetic */ boolean llIIlIlIIl;

    public lllllllIIl(NativeRecognizerWrapper nativeRecognizerWrapper, boolean z, RecognizerBundle recognizerBundle, IIllIlIIII iIllIlIIII, llllllIllI llllllilli, RecognitionProcessCallback recognitionProcessCallback, IIlIlIlIlI iIlIlIlIlI) {
        this.llIIlIIlll = nativeRecognizerWrapper;
        this.llIIlIlIIl = z;
        this.IlIllIlIIl = recognizerBundle;
        this.IllIIIllII = iIllIlIIII;
        this.llIIIlllll = llllllilli;
        this.IllIIIIllI = recognitionProcessCallback;
        this.lIlIIIIlIl = iIlIlIlIlI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lllIlIIIII llliliiiii = (lllIlIIIII) this.llIIlIIlll.llIIlIlIIl.get();
        if (llliliiiii == lllIlIIIII.READY || llliliiiii == lllIlIIIII.DISPATCH_READY || (this.llIIlIlIIl && llliliiiii == lllIlIIIII.DONE)) {
            if (!this.IlIllIlIIl.equals(this.llIIlIIlll.llIIlIIlll)) {
                NativeRecognizerWrapper.llIIlIlIIl(this.llIIlIIlll, this.IlIllIlIIl, this.IllIIIllII);
                NativeRecognizerWrapper.resetRecognizers(this.llIIlIIlll.lllIlIlIIl, true);
            }
            NativeRecognizerWrapper nativeRecognizerWrapper = this.llIIlIIlll;
            IlIlIIlllI ilIlIIlllI = nativeRecognizerWrapper.lIIIIIllll;
            ilIlIIlllI.llIIlIlIIl = this.llIIIlllll;
            NativeRecognizerWrapper.llIIlIlIIl(nativeRecognizerWrapper, ilIlIIlllI, this.IllIIIIllI, this.lIlIIIIlIl);
        }
    }
}
