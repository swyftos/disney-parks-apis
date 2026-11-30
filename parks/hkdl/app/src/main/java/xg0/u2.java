package xg0;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import java.util.Timer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class u2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ NativeRecognizerWrapper b;

    public u2(NativeRecognizerWrapper nativeRecognizerWrapper, boolean z) {
        this.b = nativeRecognizerWrapper;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.IIlIIIllIl.get()) {
            return;
        }
        zg0.e.a(NativeRecognizerWrapper.class, "RESETTING RECOGNIZERS", new Object[0]);
        NativeRecognizerWrapper.resetRecognizers(this.b.lllIlIlIIl, this.a);
        NativeRecognizerWrapper nativeRecognizerWrapper = this.b;
        Timer timer = nativeRecognizerWrapper.IllIIIllII;
        if (timer != null) {
            timer.cancel();
        }
        nativeRecognizerWrapper.IlIllIlIIl = false;
        nativeRecognizerWrapper.IllIIIllII = null;
        if (this.a) {
            o4 o4VarA = o4.a();
            k6 k6Var = o4VarA.b;
            if (k6Var == null) {
                throw new IllegalStateException("PingManager.setup wasn't called and pingExtras instance is null.");
            }
            o4VarA.c = true;
            k6Var.a.clear();
            k6Var.b.clear();
        }
    }
}
