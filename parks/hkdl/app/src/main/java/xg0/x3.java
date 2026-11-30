package xg0;

import android.content.Context;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.licence.LicenceManager;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.settings.NativeLibraryInfo;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class x3 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ p0 b;
    public final /* synthetic */ RecognizerBundle c;
    public final /* synthetic */ NativeRecognizerWrapper d;

    public x3(NativeRecognizerWrapper nativeRecognizerWrapper, Context context, p0 p0Var, RecognizerBundle recognizerBundle) {
        this.d = nativeRecognizerWrapper;
        this.a = context;
        this.b = p0Var;
        this.c = recognizerBundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeRecognizerWrapper nativeRecognizerWrapper;
        try {
            (LicenceManager.e() ? v2.a : e3.a).a(this.a);
            NativeRecognizerWrapper nativeRecognizerWrapper2 = this.d;
            zg0.e.a(nativeRecognizerWrapper2, "Initializing library from state: {}", ((l5) nativeRecognizerWrapper2.llIIlIlIIl.get()).name());
            if (!androidx.camera.view.i.a(this.d.llIIlIlIIl, l5.PRE_INIT, l5.INITIALIZING)) {
                NativeRecognizerWrapper nativeRecognizerWrapper3 = this.d;
                zg0.e.l(nativeRecognizerWrapper3, "Library is already initialized (state: {})", ((l5) nativeRecognizerWrapper3.llIIlIlIIl.get()).name());
                return;
            }
            zg0.e.k(this.d, "Calling native init...", new Object[0]);
            zg0.e.g(this, "Native context ptr: {}", Long.valueOf(this.d.lllIlIlIIl));
            this.d.llIIIlllll = new NativeLibraryInfo(NativeRecognizerWrapper.initNativeRecognizers(this.d.lllIlIlIIl, NativeRecognizerWrapper.llIIlIlIIl(this.c.m()), this.c.s(), zg0.b.a(this.a), "microblink/blinkcard"));
            NativeRecognizerWrapper nativeRecognizerWrapper4 = this.d;
            nativeRecognizerWrapper4.llIIlIIlll = this.c;
            if (nativeRecognizerWrapper4.llIIIlllll.a()) {
                zg0.e.a(this.d, "Native library has initialized.", new Object[0]);
                this.d.IllIIIllII();
                return;
            }
            zg0.e.b(this.d, "Failed to initialize native library!", new Object[0]);
            NativeRecognizerWrapper nativeRecognizerWrapper5 = this.d;
            zg0.e.b(nativeRecognizerWrapper5, "Reason: {}", nativeRecognizerWrapper5.llIIIlllll.c());
            synchronized (this.d) {
                nativeRecognizerWrapper = this.d;
                nativeRecognizerWrapper.IlIllIlllI = 0;
            }
            nativeRecognizerWrapper.IlIllIlIIl();
            this.b.a(new tg0.c(this.d.llIIIlllll.c()));
        } catch (Exception e) {
            this.b.a(e);
        }
    }
}
