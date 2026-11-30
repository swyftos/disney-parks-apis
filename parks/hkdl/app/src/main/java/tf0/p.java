package tf0;

import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.entities.recognizers.successframe.SuccessFrameGrabberRecognizer;
import com.microblink.blinkcard.image.CurrentImageListener;
import com.microblink.blinkcard.image.DebugImageListener;
import com.microblink.blinkcard.uisettings.options.OcrResultDisplayMode;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class p {
    public static final long n = TimeUnit.SECONDS.toMillis(17);
    public static long o = 12000;
    private final yf0.a a;
    private final RecognizerBundle b;
    private final DebugImageListener c;
    private final CurrentImageListener d;
    private final boolean e;
    private final int f;
    private final int g;
    private final OcrResultDisplayMode h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final long l;
    private final long m;

    public static class a {
        final RecognizerBundle b;
        DebugImageListener c;
        CurrentImageListener d;
        int f;
        int g;
        boolean k;
        yf0.a a = new yf0.a.C0076a().a();
        boolean e = false;
        OcrResultDisplayMode h = OcrResultDisplayMode.ANIMATED_DOTS;
        private boolean i = false;
        private boolean j = false;
        long l = p.n;
        long m = p.o;

        public a(RecognizerBundle recognizerBundle) {
            this.b = recognizerBundle;
        }

        public p a() {
            return new p(this.g, this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.i, this.j, this.k, this.l, this.m);
        }

        public a b(boolean z) {
            this.e = z;
            return this;
        }

        public a c(long j) {
            this.l = j;
            return this;
        }

        public a d(int i) {
            this.f = i;
            return this;
        }

        public a e(yf0.a aVar) {
            this.a = aVar;
            return this;
        }

        public a f(CurrentImageListener currentImageListener) {
            this.d = currentImageListener;
            return this;
        }

        public a g(DebugImageListener debugImageListener) {
            this.c = debugImageListener;
            return this;
        }

        public a h(boolean z) {
            this.j = z;
            return this;
        }

        public a i(boolean z) {
            this.k = z;
            return this;
        }

        public a j(OcrResultDisplayMode ocrResultDisplayMode) {
            this.h = ocrResultDisplayMode;
            return this;
        }

        public a k(boolean z) {
            this.i = z;
            return this;
        }

        public a l(long j) {
            this.m = j;
            return this;
        }

        public a m(int i) {
            this.g = i;
            return this;
        }
    }

    p(int i, yf0.a aVar, RecognizerBundle recognizerBundle, DebugImageListener debugImageListener, CurrentImageListener currentImageListener, boolean z, int i2, OcrResultDisplayMode ocrResultDisplayMode, boolean z2, boolean z3, boolean z4, long j, long j2) {
        this.a = aVar;
        this.b = recognizerBundle;
        this.c = debugImageListener;
        this.d = currentImageListener;
        this.e = z;
        this.f = i2;
        this.g = i;
        this.h = ocrResultDisplayMode;
        this.j = z2;
        this.k = z4;
        this.i = z3;
        this.l = j;
        this.m = j2;
        if (z3 || z2) {
            Recognizer<Recognizer.Result>[] recognizerArrM = recognizerBundle.m();
            BlinkCardRecognizer blinkCardRecognizer = null;
            for (Recognizer<Recognizer.Result> recognizer : recognizerArrM) {
                blinkCardRecognizer = recognizer instanceof BlinkCardRecognizer ? (BlinkCardRecognizer) recognizer : blinkCardRecognizer;
                if (recognizer instanceof SuccessFrameGrabberRecognizer) {
                    Recognizer<?> recognizerN = ((SuccessFrameGrabberRecognizer) recognizer).n();
                    if (recognizerN instanceof BlinkCardRecognizer) {
                        blinkCardRecognizer = (BlinkCardRecognizer) recognizerN;
                    }
                }
            }
            if (blinkCardRecognizer == null) {
                throw new IllegalArgumentException("Edit screen can only be used with BlinkCardRecognizer");
            }
        }
    }

    final int a() {
        return this.g;
    }

    final int b() {
        return this.f;
    }

    final DebugImageListener c() {
        return this.c;
    }

    final yf0.a d() {
        return this.a;
    }

    public long e() {
        return this.m;
    }

    public boolean f() {
        return this.i;
    }

    final boolean g() {
        return this.e;
    }

    final OcrResultDisplayMode h() {
        return this.h;
    }

    final CurrentImageListener i() {
        return this.d;
    }

    final RecognizerBundle j() {
        return this.b;
    }

    final long k() {
        return this.l;
    }

    final boolean l() {
        return this.k;
    }

    public boolean m() {
        return this.j;
    }
}
