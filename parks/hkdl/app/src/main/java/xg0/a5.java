package xg0;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class a5 implements m5 {
    public String a;
    public final /* synthetic */ NativeRecognizerWrapper b;

    public a5(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.b = nativeRecognizerWrapper;
    }

    @Override // xg0.m5
    public final int a(RecognitionProcessCallback recognitionProcessCallback) {
        zg0.e.k(this, "Recognizing from string " + this.a, new Object[0]);
        int iRecognizeString = NativeRecognizerWrapper.recognizeString(this.b.lllIlIlIIl, this.a, recognitionProcessCallback.getNativeContext());
        zg0.e.k(this, "Finished recognizing from string " + this.a, new Object[0]);
        return iRecognizeString;
    }
}
