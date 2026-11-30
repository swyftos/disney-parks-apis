package ze0;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.microblink.blinkcard.entities.recognizers.HighResImagesBundle;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.entities.recognizers.successframe.SuccessFrameGrabberRecognizer;
import com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.x;
import com.microblink.blinkcard.image.highres.HighResImageWrapper;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class o extends ye0.a {
    private static final long w = af0.c.a;
    private static final long x = x.SUCCESS.minDurationMs;
    private static final long y = TimeUnit.SECONDS.toMillis(8);
    private final p k;
    private final q l;
    private final com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.a m;
    private qf0.b n;
    private ye0.c o;
    private final HighResImagesBundle p;
    private final ye0.b q;
    private final cf0.e r;
    protected final ye0.g s;
    private final Handler t;
    private final xf0.a u;
    private final Runnable v;

    public class a implements xf0.a {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(HighResImageWrapper highResImageWrapper) {
            o.this.p.i(highResImageWrapper);
            ((ye0.a) o.this).g.c();
            o.this.o = ye0.c.SECOND_SIDE;
            ((ye0.a) o.this).d.z0(o.this.q.a(o.this.o));
            o.d0(o.this);
            o.this.R(0L);
            ((ye0.a) o.this).d.A0(false);
            o.this.K();
        }

        @Override // xf0.a
        public void a() {
            ((ye0.a) o.this).d.y0();
            if (o.this.k.g()) {
                ((ye0.a) o.this).d.Z(new ig0.c() { // from class: ze0.n
                    @Override // ig0.c
                    public final void a(HighResImageWrapper highResImageWrapper) {
                        this.a.c(highResImageWrapper);
                    }
                });
                return;
            }
            ((ye0.a) o.this).g.c();
            o.this.o = ye0.c.SECOND_SIDE;
            ((ye0.a) o.this).d.z0(o.this.q.a(o.this.o));
            o.d0(o.this);
            o.this.R(0L);
            ((ye0.a) o.this).d.A0(false);
            o.this.K();
        }
    }

    public o(p pVar, ig0.d dVar, q qVar) {
        super(dVar);
        this.o = ye0.c.FIRST_SIDE;
        this.p = new HighResImagesBundle();
        ye0.b bVar = new ye0.b();
        this.q = bVar;
        this.t = new Handler(Looper.getMainLooper());
        this.u = new a();
        this.v = new Runnable() { // from class: ze0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.D();
            }
        };
        this.l = qVar;
        this.k = pVar;
        bVar.i(pVar.j(), pVar.i());
        this.r = cf0.f.a(pVar.h());
        if (qVar.d() != null) {
            this.m = new com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.a(this, qVar.d(), pVar.e());
        } else {
            this.m = null;
        }
        this.s = new ye0.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(zf0.b bVar) {
        this.a.b(bVar);
        if (!this.k.f()) {
            p();
        }
        if (this.c.getActivity().isFinishing()) {
            return;
        }
        this.o = ye0.c.FIRST_SIDE;
        this.p.j();
        this.r.clear();
        this.d.z0(this.q.a(this.o));
        R(100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        o();
        this.l.e();
        V(this.l.j());
    }

    private void E() {
        o();
        this.l.k();
        this.e.postDelayed(new Runnable() { // from class: ze0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.p();
            }
        }, w + x);
        if (this.o != ye0.c.SECOND_SIDE || this.k.k() == 0) {
            return;
        }
        this.e.postDelayed(this.v, this.k.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (!this.k.m()) {
            this.l.f();
        } else {
            this.t.removeCallbacksAndMessages(null);
            this.t.postDelayed(new Runnable() { // from class: ze0.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c0();
                }
            }, y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        this.r.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(long j) {
        if (this.o == ye0.c.FIRST_SIDE) {
            this.e.postDelayed(new Runnable() { // from class: ze0.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.H();
                }
            }, j);
        } else {
            E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(DialogInterface dialogInterface, int i) {
        this.o = ye0.c.FIRST_SIDE;
        this.p.j();
        this.r.clear();
        this.d.z0(this.q.a(this.o));
        R(0L);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(View view) {
        o();
        Y(zf0.b.UNSUCCESSFUL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(HighResImageWrapper highResImageWrapper) {
        this.p.i(highResImageWrapper);
        Y(this.q.f());
    }

    private void V(hf0.j jVar) {
        new AlertDialog.Builder(j()).setTitle(jVar.a).setMessage(jVar.b).setPositiveButton(jVar.c, new DialogInterface.OnClickListener() { // from class: ze0.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.S(dialogInterface, i);
            }
        }).setCancelable(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(tf0.a aVar) {
        this.s.a(aVar.b());
        this.l.n(aVar.b());
    }

    private void Y(final zf0.b bVar) {
        long jH = this.l.h();
        this.e.removeCallbacks(this.v);
        this.e.postDelayed(new Runnable() { // from class: ze0.j
            @Override // java.lang.Runnable
            public final void run() {
                this.a.B(bVar);
            }
        }, jH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Z(boolean z, mf0.a aVar) {
        return z || !this.k.l() || aVar == mf0.a.ORIENTATION_PORTRAIT || aVar == mf0.a.ORIENTATION_PORTRAIT_UPSIDE;
    }

    private qf0.b a0() {
        qf0.b bVar = new qf0.b();
        bVar.k(new rf0.b() { // from class: ze0.g
            @Override // rf0.b
            public final void a() {
                this.a.M();
            }
        });
        final cf0.e eVar = this.r;
        Objects.requireNonNull(eVar);
        bVar.n(new sf0.a() { // from class: ze0.h
            @Override // sf0.a
            public final void a(DisplayablePointsDetection displayablePointsDetection) {
                eVar.a(displayablePointsDetection);
            }
        });
        bVar.o(new tf0.b() { // from class: ze0.i
            @Override // tf0.b
            public final void a(tf0.a aVar) {
                this.a.W(aVar);
            }
        });
        bVar.l(this.u);
        bVar.i(this.k.c());
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0() {
        this.l.g(new View.OnClickListener() { // from class: ze0.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.T(view);
            }
        });
    }

    static void d0(o oVar) {
        oVar.r.clear();
    }

    protected final void H() {
        this.l.a();
        com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.a aVar = this.m;
        if (aVar != null) {
            aVar.a();
        }
    }

    public HighResImagesBundle J() {
        return this.p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ye0.h
    public void a(zf0.b bVar) {
        com.microblink.blinkcard.entities.recognizers.blinkcard.a aVarP;
        Recognizer<?>[] recognizerArrL = this.d.getRecognizerBundle().l();
        int length = recognizerArrL.length;
        for (int i = 0; i < length; i++) {
            Recognizer<?> recognizerN = recognizerArrL[i];
            if (recognizerN instanceof SuccessFrameGrabberRecognizer) {
                recognizerN = ((SuccessFrameGrabberRecognizer) recognizerN).n();
            }
            if (recognizerN instanceof BlinkCardRecognizer) {
                aVarP = ((BlinkCardRecognizer.Result) ((BlinkCardRecognizer) recognizerN).e()).p();
                this.s.b(aVarP.ordinal());
            } else {
                aVarP = null;
            }
            this.s.c(((Recognizer.Result) recognizerN.e()).h());
            this.l.l(aVarP);
        }
    }

    @Override // ig0.d
    public void b(zf0.b bVar) {
        if (bVar == zf0.b.UNSUCCESSFUL) {
            return;
        }
        o();
        this.g.c();
        if (this.k.g()) {
            this.d.Z(new ig0.c() { // from class: ze0.d
                @Override // ig0.c
                public final void a(HighResImageWrapper highResImageWrapper) {
                    this.a.U(highResImageWrapper);
                }
            });
        } else {
            Y(this.q.f());
        }
    }

    @Override // ye0.a, ye0.h
    public void c(xe0.b bVar) {
        super.c(bVar);
        this.d.setRecognizerBundle(this.q.a(this.o));
        this.d.setHighResFrameCaptureEnabled(this.k.g());
        this.k.d().a(this.d);
        qf0.b bVarA0 = a0();
        this.n = bVarA0;
        this.d.setMetadataCallbacks(bVarA0);
        View viewB = this.r.b(this.d, this.n);
        if (viewB != null) {
            this.d.J(viewB, false);
        }
        final boolean zIsInMultiWindowMode = bVar.getActivity().isInMultiWindowMode();
        this.d.setMetadataCallbacks(this.n);
        this.d.setOrientationAllowedListener(new com.microblink.blinkcard.view.i() { // from class: ze0.e
            @Override // com.microblink.blinkcard.view.i
            public final boolean a(mf0.a aVar) {
                return this.a.Z(zIsInMultiWindowMode, aVar);
            }
        });
        ViewGroup viewGroupI = this.l.i(this.c.getActivity(), this.d);
        if (this.q.d() != RecognizerBundle.c.RECOGNITION) {
            new bf0.a().b(this.c.getActivity(), viewGroupI, this.n);
        }
        af0.e eVarO = this.l.o(this.d);
        this.h = eVarO;
        eVarO.i(new m(this));
        K();
    }

    @Override // ye0.a
    protected final boolean f() {
        return this.o == ye0.c.FIRST_SIDE;
    }

    @Override // ye0.a
    protected final int g() {
        return this.k.a();
    }

    @Override // ye0.a
    protected final void h() {
        this.l.f();
        this.t.removeCallbacksAndMessages(null);
        this.e.removeCallbacks(this.v);
    }

    @Override // ye0.a
    protected final void i() {
        int hostScreenOrientation = this.d.getHostScreenOrientation();
        this.r.c(hostScreenOrientation);
        this.l.m(hostScreenOrientation);
        this.h.k(false);
    }

    @Override // ye0.a
    protected final void k() {
        this.q.b();
        this.p.b();
        this.r.clear();
        if (this.o == ye0.c.SECOND_SIDE) {
            this.o = ye0.c.FIRST_SIDE;
            this.p.j();
            this.r.clear();
            this.d.z0(this.q.a(this.o));
            R(0L);
        } else {
            R(0L);
        }
        K();
    }

    @Override // ye0.a
    protected final void l() {
        this.t.removeCallbacksAndMessages(null);
        this.l.b();
    }

    @Override // ye0.a
    protected final void m() {
        this.q.h();
        this.p.g();
    }

    @Override // ye0.a
    protected final int n() {
        return this.k.b();
    }

    @Override // ye0.a
    public void o() {
        super.o();
        this.e.removeCallbacks(this.v);
    }

    @Override // ye0.a
    public void p() {
        super.p();
        RecognizerRunnerView recognizerRunnerView = this.d;
        if (recognizerRunnerView == null || recognizerRunnerView.a0() || this.o != ye0.c.SECOND_SIDE || this.k.k() == 0) {
            return;
        }
        this.e.postDelayed(this.v, this.k.k());
    }
}
