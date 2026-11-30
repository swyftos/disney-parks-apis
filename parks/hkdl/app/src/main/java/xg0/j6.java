package xg0;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class j6 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ RecognizerBundle b;
    public final /* synthetic */ p0 c;
    public final /* synthetic */ h6 d;
    public final /* synthetic */ RecognitionProcessCallback e;
    public final /* synthetic */ k0 f;
    public final /* synthetic */ NativeRecognizerWrapper g;

    public j6(NativeRecognizerWrapper nativeRecognizerWrapper, boolean z, RecognizerBundle recognizerBundle, p0 p0Var, h6 h6Var, RecognitionProcessCallback recognitionProcessCallback, k0 k0Var) {
        this.g = nativeRecognizerWrapper;
        this.a = z;
        this.b = recognizerBundle;
        this.c = p0Var;
        this.d = h6Var;
        this.e = recognitionProcessCallback;
        this.f = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l5 l5Var = (l5) this.g.llIIlIlIIl.get();
        if (l5Var == l5.READY || l5Var == l5.DISPATCH_READY || (this.a && l5Var == l5.DONE)) {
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
