package dg0;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 implements Runnable {
    public final /* synthetic */ RecognizerBundle a;
    public final /* synthetic */ p0 b;
    public final /* synthetic */ NativeRecognizerWrapper c;

    public l0(NativeRecognizerWrapper nativeRecognizerWrapper, RecognizerBundle recognizerBundle, p0 p0Var) {
        this.c = nativeRecognizerWrapper;
        this.a = recognizerBundle;
        this.b = p0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeRecognizerWrapper.llIIlIlIIl(this.c, this.a, this.b);
    }
}
