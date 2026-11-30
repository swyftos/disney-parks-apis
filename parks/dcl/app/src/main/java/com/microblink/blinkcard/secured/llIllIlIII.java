package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
