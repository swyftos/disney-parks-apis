package xg0;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class w implements Runnable {
    public final /* synthetic */ CountDownLatch a;
    public final /* synthetic */ NativeRecognizerWrapper b;

    public w(NativeRecognizerWrapper nativeRecognizerWrapper, CountDownLatch countDownLatch) {
        this.b = nativeRecognizerWrapper;
        this.a = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeRecognizerWrapper nativeRecognizerWrapper = this.b;
        NativeRecognizerWrapper nativeRecognizerWrapper2 = NativeRecognizerWrapper.INSTANCE;
        nativeRecognizerWrapper.IlIllIlIIl();
        this.a.countDown();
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
