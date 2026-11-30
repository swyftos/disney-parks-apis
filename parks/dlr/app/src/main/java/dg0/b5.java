package dg0;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;

/* JADX INFO: loaded from: classes8.dex */
public final class b5 implements n5 {
    public String a;
    public final /* synthetic */ NativeRecognizerWrapper b;

    public b5(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.b = nativeRecognizerWrapper;
    }

    @Override // dg0.n5
    public final int a(RecognitionProcessCallback recognitionProcessCallback) {
        com.microblink.blinkcard.util.b.k(this, "Recognizing from string " + this.a, new Object[0]);
        int iRecognizeString = NativeRecognizerWrapper.recognizeString(this.b.lllIlIlIIl, this.a, recognitionProcessCallback.getNativeContext());
        com.microblink.blinkcard.util.b.k(this, "Finished recognizing from string " + this.a, new Object[0]);
        return iRecognizeString;
    }
}
