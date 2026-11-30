package dg0;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;

/* JADX INFO: loaded from: classes8.dex */
public final class i1 implements n5 {
    public i6 a;
    public final /* synthetic */ NativeRecognizerWrapper b;

    public i1(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.b = nativeRecognizerWrapper;
    }

    @Override // dg0.n5
    public final int a(RecognitionProcessCallback recognitionProcessCallback) {
        com.microblink.blinkcard.util.b.k(this, "Recognizing frame ID " + this.a.d(), new Object[0]);
        int iRecognize = NativeRecognizerWrapper.recognize(this.b.lllIlIlIIl, this.a.a(), recognitionProcessCallback.getNativeContext(), recognitionProcessCallback.getCancelDelegate().a);
        com.microblink.blinkcard.util.b.k(this, "Finished recognizing frame ID " + this.a.d(), new Object[0]);
        this.a.b();
        return iRecognize;
    }
}
