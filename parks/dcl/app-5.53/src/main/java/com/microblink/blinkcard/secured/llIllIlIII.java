package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIllIlIII implements lllIlIIlIl {
    public final /* synthetic */ NativeRecognizerWrapper IlIllIlIIl;
    public String llIIlIlIIl;

    public llIllIlIII(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.IlIllIlIIl = nativeRecognizerWrapper;
    }

    @Override // com.microblink.blinkcard.secured.lllIlIIlIl
    public final int llIIlIlIIl(RecognitionProcessCallback recognitionProcessCallback) {
        Log.v(this, "Recognizing from string " + this.llIIlIlIIl, new Object[0]);
        int iRecognizeString = NativeRecognizerWrapper.recognizeString(this.IlIllIlIIl.lllIlIlIIl, this.llIIlIlIIl, recognitionProcessCallback.getNativeContext());
        Log.v(this, "Finished recognizing from string " + this.llIIlIlIIl, new Object[0]);
        return iRecognizeString;
    }
}
