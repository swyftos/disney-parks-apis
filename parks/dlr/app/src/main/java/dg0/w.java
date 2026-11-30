package dg0;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes8.dex */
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
