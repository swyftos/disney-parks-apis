package dg0;

import android.content.Context;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.licence.LicenceManager;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.settings.NativeLibraryInfo;

/* JADX INFO: loaded from: classes8.dex */
public final class y3 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ p0 b;
    public final /* synthetic */ RecognizerBundle c;
    public final /* synthetic */ NativeRecognizerWrapper d;

    public y3(NativeRecognizerWrapper nativeRecognizerWrapper, Context context, p0 p0Var, RecognizerBundle recognizerBundle) {
        this.d = nativeRecognizerWrapper;
        this.a = context;
        this.b = p0Var;
        this.c = recognizerBundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeRecognizerWrapper nativeRecognizerWrapper;
        try {
            (LicenceManager.e() ? w2.a : f3.a).a(this.a);
            NativeRecognizerWrapper nativeRecognizerWrapper2 = this.d;
            com.microblink.blinkcard.util.b.a(nativeRecognizerWrapper2, "Initializing library from state: {}", ((m5) nativeRecognizerWrapper2.llIIlIlIIl.get()).name());
            if (!a0.d1.a(this.d.llIIlIlIIl, m5.PRE_INIT, m5.INITIALIZING)) {
                NativeRecognizerWrapper nativeRecognizerWrapper3 = this.d;
                com.microblink.blinkcard.util.b.l(nativeRecognizerWrapper3, "Library is already initialized (state: {})", ((m5) nativeRecognizerWrapper3.llIIlIlIIl.get()).name());
                return;
            }
            com.microblink.blinkcard.util.b.k(this.d, "Calling native init...", new Object[0]);
            com.microblink.blinkcard.util.b.g(this, "Native context ptr: {}", Long.valueOf(this.d.lllIlIlIIl));
            this.d.llIIIlllll = new NativeLibraryInfo(NativeRecognizerWrapper.initNativeRecognizers(this.d.lllIlIlIIl, NativeRecognizerWrapper.llIIlIlIIl(this.c.l()), this.c.r(), com.microblink.blinkcard.util.a.a(this.a), "microblink/blinkcard"));
            NativeRecognizerWrapper nativeRecognizerWrapper4 = this.d;
            nativeRecognizerWrapper4.llIIlIIlll = this.c;
            if (nativeRecognizerWrapper4.llIIIlllll.a()) {
                com.microblink.blinkcard.util.b.a(this.d, "Native library has initialized.", new Object[0]);
                this.d.IllIIIllII();
                return;
            }
            com.microblink.blinkcard.util.b.b(this.d, "Failed to initialize native library!", new Object[0]);
            NativeRecognizerWrapper nativeRecognizerWrapper5 = this.d;
            com.microblink.blinkcard.util.b.b(nativeRecognizerWrapper5, "Reason: {}", nativeRecognizerWrapper5.llIIIlllll.c());
            synchronized (this.d) {
                nativeRecognizerWrapper = this.d;
                nativeRecognizerWrapper.IlIllIlllI = 0;
            }
            nativeRecognizerWrapper.IlIllIlIIl();
            this.b.a(new zf0.c(this.d.llIIIlllll.c()));
        } catch (Exception e) {
            this.b.a(e);
        }
    }
}
