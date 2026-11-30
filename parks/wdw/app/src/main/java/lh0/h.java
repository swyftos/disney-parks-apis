package lh0;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Runnable {
    public final /* synthetic */ NativeRecognizerWrapper a;

    public h(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.a = nativeRecognizerWrapper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.llIIlIlIIl.get() == m5.DONE) {
            this.a.IllIIIllII();
        }
    }
}
