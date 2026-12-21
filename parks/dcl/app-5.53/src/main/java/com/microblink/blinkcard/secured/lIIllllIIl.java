package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIIllllIIl implements Runnable {
    public final /* synthetic */ IIllIlIIII IlIllIlIIl;
    public final /* synthetic */ IIlIlIlIlI IllIIIIllI;
    public final /* synthetic */ String IllIIIllII;
    public final /* synthetic */ NativeRecognizerWrapper lIlIIIIlIl;
    public final /* synthetic */ RecognitionProcessCallback llIIIlllll;
    public final /* synthetic */ RecognizerBundle llIIlIlIIl;

    public lIIllllIIl(NativeRecognizerWrapper nativeRecognizerWrapper, RecognizerBundle recognizerBundle, IIllIlIIII iIllIlIIII, String str, RecognitionProcessCallback recognitionProcessCallback, IIlIlIlIlI iIlIlIlIlI) {
        this.lIlIIIIlIl = nativeRecognizerWrapper;
        this.llIIlIlIIl = recognizerBundle;
        this.IlIllIlIIl = iIllIlIIII;
        this.IllIIIllII = str;
        this.llIIIlllll = recognitionProcessCallback;
        this.IllIIIIllI = iIlIlIlIlI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lllIlIIIII llliliiiii = (lllIlIIIII) this.lIlIIIIlIl.llIIlIlIIl.get();
        if (llliliiiii == lllIlIIIII.READY || llliliiiii == lllIlIIIII.DISPATCH_READY || llliliiiii == lllIlIIIII.DONE) {
            if (!this.llIIlIlIIl.equals(this.lIlIIIIlIl.llIIlIIlll)) {
                NativeRecognizerWrapper.llIIlIlIIl(this.lIlIIIIlIl, this.llIIlIlIIl, this.IlIllIlIIl);
                NativeRecognizerWrapper.resetRecognizers(this.lIlIIIIlIl.lllIlIlIIl, true);
            }
            NativeRecognizerWrapper nativeRecognizerWrapper = this.lIlIIIIlIl;
            llIllIlIII llilliliii = nativeRecognizerWrapper.lllIIIlIlI;
            llilliliii.llIIlIlIIl = this.IllIIIllII;
            NativeRecognizerWrapper.llIIlIlIIl(nativeRecognizerWrapper, llilliliii, this.llIIIlllll, this.IllIIIIllI);
        }
    }
}
