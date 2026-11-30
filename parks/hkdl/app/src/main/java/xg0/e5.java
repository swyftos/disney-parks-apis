package xg0;

import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import java.util.TimerTask;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class e5 extends TimerTask {
    public final /* synthetic */ NativeRecognizerWrapper a;

    public e5(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.a = nativeRecognizerWrapper;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.a.IlIllIlIIl = true;
        this.a.IllIIIllII = null;
    }
}
