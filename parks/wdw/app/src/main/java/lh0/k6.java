package lh0;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class k6 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ RecognizerBundle b;
    public final /* synthetic */ p0 c;
    public final /* synthetic */ i6 d;
    public final /* synthetic */ RecognitionProcessCallback e;
    public final /* synthetic */ k0 f;
    public final /* synthetic */ NativeRecognizerWrapper g;

    public k6(NativeRecognizerWrapper nativeRecognizerWrapper, boolean z, RecognizerBundle recognizerBundle, p0 p0Var, i6 i6Var, RecognitionProcessCallback recognitionProcessCallback, k0 k0Var) {
        this.g = nativeRecognizerWrapper;
        this.a = z;
        this.b = recognizerBundle;
        this.c = p0Var;
        this.d = i6Var;
        this.e = recognitionProcessCallback;
        this.f = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m5 m5Var = (m5) this.g.llIIlIlIIl.get();
        if (m5Var == m5.READY || m5Var == m5.DISPATCH_READY || (this.a && m5Var == m5.DONE)) {
            if (!this.b.equals(this.g.llIIlIIlll)) {
                NativeRecognizerWrapper.llIIlIlIIl(this.g, this.b, this.c);
                NativeRecognizerWrapper.resetRecognizers(this.g.lllIlIlIIl, true);
            }
            NativeRecognizerWrapper nativeRecognizerWrapper = this.g;
            i1 i1Var = nativeRecognizerWrapper.lIIIIIllll;
            i1Var.a = this.d;
            NativeRecognizerWrapper.llIIlIlIIl(nativeRecognizerWrapper, i1Var, this.e, this.f);
        }
    }
}
