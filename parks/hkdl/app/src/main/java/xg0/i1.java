package xg0;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class i1 implements m5 {
    public h6 a;
    public final /* synthetic */ NativeRecognizerWrapper b;

    public i1(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.b = nativeRecognizerWrapper;
    }

    @Override // xg0.m5
    public final int a(RecognitionProcessCallback recognitionProcessCallback) {
        zg0.e.k(this, "Recognizing frame ID " + this.a.d(), new Object[0]);
        int iRecognize = NativeRecognizerWrapper.recognize(this.b.lllIlIlIIl, this.a.a(), recognitionProcessCallback.getNativeContext(), recognitionProcessCallback.getCancelDelegate().a);
        zg0.e.k(this, "Finished recognizing frame ID " + this.a.d(), new Object[0]);
        this.a.b();
        return iRecognize;
    }
}
