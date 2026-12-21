package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIlIIlllI implements lllIlIIlIl {
    public final /* synthetic */ NativeRecognizerWrapper IlIllIlIIl;
    public llllllIllI llIIlIlIIl;

    public IlIlIIlllI(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.IlIllIlIIl = nativeRecognizerWrapper;
    }

    @Override // com.microblink.blinkcard.secured.lllIlIIlIl
    public final int llIIlIlIIl(RecognitionProcessCallback recognitionProcessCallback) {
        Log.v(this, "Recognizing frame ID " + this.llIIlIlIIl.IllIIIIllI(), new Object[0]);
        int iRecognize = NativeRecognizerWrapper.recognize(this.IlIllIlIIl.lllIlIlIIl, this.llIIlIlIIl.llIIlIlIIl(), recognitionProcessCallback.getNativeContext(), recognitionProcessCallback.getCancelDelegate().llIIlIlIIl);
        Log.v(this, "Finished recognizing frame ID " + this.llIIlIlIIl.IllIIIIllI(), new Object[0]);
        this.llIIlIlIIl.IlIllIlIIl();
        return iRecognize;
    }
}
