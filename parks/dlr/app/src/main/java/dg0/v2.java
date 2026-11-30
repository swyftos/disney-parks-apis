package dg0;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import java.util.Timer;

/* JADX INFO: loaded from: classes8.dex */
public final class v2 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ NativeRecognizerWrapper b;

    public v2(NativeRecognizerWrapper nativeRecognizerWrapper, boolean z) {
        this.b = nativeRecognizerWrapper;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.IIlIIIllIl.get()) {
            return;
        }
        com.microblink.blinkcard.util.b.a(NativeRecognizerWrapper.class, "RESETTING RECOGNIZERS", new Object[0]);
        NativeRecognizerWrapper.resetRecognizers(this.b.lllIlIlIIl, this.a);
        NativeRecognizerWrapper nativeRecognizerWrapper = this.b;
        Timer timer = nativeRecognizerWrapper.IllIIIllII;
        if (timer != null) {
            timer.cancel();
        }
        nativeRecognizerWrapper.IlIllIlIIl = false;
        nativeRecognizerWrapper.IllIIIllII = null;
        if (this.a) {
            p4 p4VarA = p4.a();
            l6 l6Var = p4VarA.b;
            if (l6Var == null) {
                throw new IllegalStateException("PingManager.setup wasn't called and pingExtras instance is null.");
            }
            p4VarA.c = true;
            l6Var.a.clear();
            l6Var.b.clear();
        }
    }
}
