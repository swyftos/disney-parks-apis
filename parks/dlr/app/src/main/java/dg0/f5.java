package dg0;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes8.dex */
public final class f5 extends TimerTask {
    public final /* synthetic */ NativeRecognizerWrapper a;

    public f5(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.a = nativeRecognizerWrapper;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.a.IlIllIlIIl = true;
        this.a.IllIIIllII = null;
    }
}
