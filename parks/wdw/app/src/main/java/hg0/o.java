package hg0;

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

/* JADX INFO: loaded from: classes3.dex */
public class o extends gg0.a {
    private static final long w = ig0.c.a;
    private static final long x = x.SUCCESS.minDurationMs;
    private static final long y = TimeUnit.SECONDS.toMillis(8);
    private final p k;
    private final q l;
    private final com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.a m;
    private yg0.b n;
    private gg0.c o;
    private final HighResImagesBundle p;
    private final gg0.b q;
    private final kg0.e r;
    protected final gg0.g s;
    private final Handler t;
    private final fh0.a u;
    private final Runnable v;

    public class a implements fh0.a {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(HighResImageWrapper highResImageWrapper) {
            o.this.p.i(highResImageWrapper);
            ((gg0.a) o.this).g.c();
            o.this.o = gg0.c.SECOND_SIDE;
            ((gg0.a) o.this).d.z0(o.this.q.a(o.this.o));
            o.d0(o.this);
            o.this.R(0L);
            ((gg0.a) o.this).d.A0(false);
            o.this.K();
        }

        @Override // fh0.a
        public void a() {
            ((gg0.a) o.this).d.y0();
            if (o.this.k.g()) {
                ((gg0.a) o.this).d.Y(new qh0.c() { // from class: hg0.n
                    @Override // qh0.c
                    public final void a(HighResImageWrapper highResImageWrapper) {
                        this.a.c(highResImageWrapper);
                    }
                });
                return;
            }
            ((gg0.a) o.this).g.c();
            o.this.o = gg0.c.SECOND_SIDE;
            ((gg0.a) o.this).d.z0(o.this.q.a(o.this.o));
            o.d0(o.this);
            o.this.R(0L);
            ((gg0.a) o.this).d.A0(false);
            o.this.K();
        }
    }

    public o(p pVar, qh0.d dVar, q qVar) {
        super(dVar);
        this.o = gg0.c.FIRST_SIDE;
        this.p = new HighResImagesBundle();
        gg0.b bVar = new gg0.b();
        this.q = bVar;
        this.t = new Handler(Looper.getMainLooper());
        this.u = new a();
        this.v = new Runnable() { // from class: hg0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.D();
            }
        };
        this.l = qVar;
        this.k = pVar;
        bVar.i(pVar.j(), pVar.i());
        this.r = kg0.f.a(pVar.h());
        if (qVar.e() != null) {
            this.m = new com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.a(this, qVar.e(), pVar.e());
        } else {
            this.m = null;
        }
        this.s = new gg0.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(hh0.b bVar) {
        this.a.e(bVar);
        if (!this.k.f()) {
            p();
        }
        if (this.c.getActivity().isFinishing()) {
            return;
        }
        this.o = gg0.c.FIRST_SIDE;
        this.p.j();
        this.r.clear();
        this.d.z0(this.q.a(this.o));
        R(100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        o();
        this.l.f();
        Y(this.l.k());
    }

    private void E() {
        o();
        this.l.l();
        this.e.postDelayed(new Runnable() { // from class: hg0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.p();
            }
        }, w + x);
        if (this.o != gg0.c.SECOND_SIDE || this.k.k() == 0) {
            return;
        }
        this.e.postDelayed(this.v, this.k.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (!this.k.m()) {
            this.l.g();
        } else {
            this.t.removeCallbacksAndMessages(null);
            this.t.postDelayed(new Runnable() { // from class: hg0.k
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
        if (this.o == gg0.c.FIRST_SIDE) {
            this.e.postDelayed(new Runnable() { // from class: hg0.l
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
        this.o = gg0.c.FIRST_SIDE;
        this.p.j();
        this.r.clear();
        this.d.z0(this.q.a(this.o));
        R(0L);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(View view) {
        o();
        X(hh0.b.UNSUCCESSFUL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(bh0.a aVar) {
        this.s.a(aVar.b());
        this.l.d(aVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(HighResImageWrapper highResImageWrapper) {
        this.p.i(highResImageWrapper);
        X(this.q.f());
    }

    private void X(final hh0.b bVar) {
        long jI = this.l.i();
        this.e.removeCallbacks(this.v);
        this.e.postDelayed(new Runnable() { // from class: hg0.j
            @Override // java.lang.Runnable
            public final void run() {
                this.a.B(bVar);
            }
        }, jI);
    }

    private void Y(pg0.j jVar) {
        new AlertDialog.Builder(j()).setTitle(jVar.a).setMessage(jVar.b).setPositiveButton(jVar.c, new DialogInterface.OnClickListener() { // from class: hg0.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.S(dialogInterface, i);
            }
        }).setCancelable(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Z(boolean z, ug0.a aVar) {
        return z || !this.k.l() || aVar == ug0.a.ORIENTATION_PORTRAIT || aVar == ug0.a.ORIENTATION_PORTRAIT_UPSIDE;
    }

    private yg0.b b0() {
        yg0.b bVar = new yg0.b();
        bVar.k(new zg0.b() { // from class: hg0.g
            @Override // zg0.b
            public final void a() {
                this.a.M();
            }
        });
        final kg0.e eVar = this.r;
        Objects.requireNonNull(eVar);
        bVar.n(new ah0.a() { // from class: hg0.h
            @Override // ah0.a
            public final void a(DisplayablePointsDetection displayablePointsDetection) {
                eVar.a(displayablePointsDetection);
            }
        });
        bVar.o(new bh0.b() { // from class: hg0.i
            @Override // bh0.b
            public final void a(bh0.a aVar) {
                this.a.U(aVar);
            }
        });
        bVar.l(this.u);
        bVar.i(this.k.c());
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0() {
        this.l.h(new View.OnClickListener() { // from class: hg0.b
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
    @Override // gg0.h
    public void a(hh0.b bVar) {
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
            this.l.m(aVarP);
        }
    }

    @Override // gg0.a, gg0.h
    public void b(fg0.b bVar) {
        super.b(bVar);
        this.d.setRecognizerBundle(this.q.a(this.o));
        this.d.setHighResFrameCaptureEnabled(this.k.g());
        this.k.d().a(this.d);
        yg0.b bVarB0 = b0();
        this.n = bVarB0;
        this.d.setMetadataCallbacks(bVarB0);
        View viewB = this.r.b(this.d, this.n);
        if (viewB != null) {
            this.d.J(viewB, false);
        }
        final boolean zIsInMultiWindowMode = bVar.getActivity().isInMultiWindowMode();
        this.d.setMetadataCallbacks(this.n);
        this.d.setOrientationAllowedListener(new com.microblink.blinkcard.view.i() { // from class: hg0.e
            @Override // com.microblink.blinkcard.view.i
            public final boolean a(ug0.a aVar) {
                return this.a.Z(zIsInMultiWindowMode, aVar);
            }
        });
        ViewGroup viewGroupJ = this.l.j(this.c.getActivity(), this.d);
        if (this.q.d() != RecognizerBundle.c.RECOGNITION) {
            new jg0.a().b(this.c.getActivity(), viewGroupJ, this.n);
        }
        ig0.e eVarO = this.l.o(this.d);
        this.h = eVarO;
        eVarO.i(new m(this));
        K();
    }

    @Override // qh0.d
    public void e(hh0.b bVar) {
        if (bVar == hh0.b.UNSUCCESSFUL) {
            return;
        }
        o();
        this.g.c();
        if (this.k.g()) {
            this.d.Y(new qh0.c() { // from class: hg0.d
                @Override // qh0.c
                public final void a(HighResImageWrapper highResImageWrapper) {
                    this.a.V(highResImageWrapper);
                }
            });
        } else {
            X(this.q.f());
        }
    }

    @Override // gg0.a
    protected final boolean f() {
        return this.o == gg0.c.FIRST_SIDE;
    }

    @Override // gg0.a
    protected final int g() {
        return this.k.a();
    }

    @Override // gg0.a
    protected final void h() {
        this.l.g();
        this.t.removeCallbacksAndMessages(null);
        this.e.removeCallbacks(this.v);
    }

    @Override // gg0.a
    protected final void i() {
        int hostScreenOrientation = this.d.getHostScreenOrientation();
        this.r.c(hostScreenOrientation);
        this.l.n(hostScreenOrientation);
        this.h.k(false);
    }

    @Override // gg0.a
    protected final void k() {
        this.q.b();
        this.p.b();
        this.r.clear();
        if (this.o == gg0.c.SECOND_SIDE) {
            this.o = gg0.c.FIRST_SIDE;
            this.p.j();
            this.r.clear();
            this.d.z0(this.q.a(this.o));
            R(0L);
        } else {
            R(0L);
        }
        K();
    }

    @Override // gg0.a
    protected final void l() {
        this.t.removeCallbacksAndMessages(null);
        this.l.b();
    }

    @Override // gg0.a
    protected final void m() {
        this.q.h();
        this.p.g();
    }

    @Override // gg0.a
    protected final int n() {
        return this.k.b();
    }

    @Override // gg0.a
    public void o() {
        super.o();
        this.e.removeCallbacks(this.v);
    }

    @Override // gg0.a
    public void p() {
        super.p();
        RecognizerRunnerView recognizerRunnerView = this.d;
        if (recognizerRunnerView == null || recognizerRunnerView.Z() || this.o != gg0.c.SECOND_SIDE || this.k.k() == 0) {
            return;
        }
        this.e.postDelayed(this.v, this.k.k());
    }
}
