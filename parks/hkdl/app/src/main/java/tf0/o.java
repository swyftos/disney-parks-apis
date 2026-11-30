package tf0;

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

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class o extends sf0.a {
    private static final long w = uf0.c.a;
    private static final long x = x.SUCCESS.minDurationMs;
    private static final long y = TimeUnit.SECONDS.toMillis(8);
    private final p k;
    private final q l;
    private final com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.a m;
    private kg0.b n;
    private sf0.c o;
    private final HighResImagesBundle p;
    private final sf0.b q;
    private final wf0.e r;
    protected final sf0.g s;
    private final Handler t;
    private final rg0.a u;
    private final Runnable v;

    public class a implements rg0.a {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(HighResImageWrapper highResImageWrapper) {
            o.this.p.j(highResImageWrapper);
            ((sf0.a) o.this).g.c();
            o.this.o = sf0.c.SECOND_SIDE;
            ((sf0.a) o.this).d.x0(o.this.q.a(o.this.o));
            o.d0(o.this);
            o.this.R(0L);
            ((sf0.a) o.this).d.y0(false);
            o.this.K();
        }

        @Override // rg0.a
        public void a() {
            ((sf0.a) o.this).d.w0();
            if (o.this.k.g()) {
                ((sf0.a) o.this).d.X(new ch0.c() { // from class: tf0.n
                    @Override // ch0.c
                    public final void a(HighResImageWrapper highResImageWrapper) {
                        this.a.c(highResImageWrapper);
                    }
                });
                return;
            }
            ((sf0.a) o.this).g.c();
            o.this.o = sf0.c.SECOND_SIDE;
            ((sf0.a) o.this).d.x0(o.this.q.a(o.this.o));
            o.d0(o.this);
            o.this.R(0L);
            ((sf0.a) o.this).d.y0(false);
            o.this.K();
        }
    }

    public o(p pVar, ch0.d dVar, q qVar) {
        super(dVar);
        this.o = sf0.c.FIRST_SIDE;
        this.p = new HighResImagesBundle();
        sf0.b bVar = new sf0.b();
        this.q = bVar;
        this.t = new Handler(Looper.getMainLooper());
        this.u = new a();
        this.v = new Runnable() { // from class: tf0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.D();
            }
        };
        this.l = qVar;
        this.k = pVar;
        bVar.i(pVar.j(), pVar.i());
        this.r = wf0.f.a(pVar.h());
        if (qVar.d() != null) {
            this.m = new com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.a(this, qVar.d(), pVar.e());
        } else {
            this.m = null;
        }
        this.s = new sf0.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(tg0.b bVar) {
        this.a.c(bVar);
        if (!this.k.f()) {
            p();
        }
        if (this.c.getActivity().isFinishing()) {
            return;
        }
        this.o = sf0.c.FIRST_SIDE;
        this.p.k();
        this.r.clear();
        this.d.x0(this.q.a(this.o));
        R(100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        o();
        this.l.e();
        U(this.l.j());
    }

    private void E() {
        o();
        this.l.l();
        this.e.postDelayed(new Runnable() { // from class: tf0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.p();
            }
        }, w + x);
        if (this.o != sf0.c.SECOND_SIDE || this.k.k() == 0) {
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
            this.t.postDelayed(new Runnable() { // from class: tf0.k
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
        if (this.o == sf0.c.FIRST_SIDE) {
            this.e.postDelayed(new Runnable() { // from class: tf0.l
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
        this.o = sf0.c.FIRST_SIDE;
        this.p.k();
        this.r.clear();
        this.d.x0(this.q.a(this.o));
        R(0L);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(View view) {
        o();
        Y(tg0.b.UNSUCCESSFUL);
    }

    private void U(bg0.j jVar) {
        new AlertDialog.Builder(j()).setTitle(jVar.a).setMessage(jVar.b).setPositiveButton(jVar.c, new DialogInterface.OnClickListener() { // from class: tf0.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.S(dialogInterface, i);
            }
        }).setCancelable(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(HighResImageWrapper highResImageWrapper) {
        this.p.j(highResImageWrapper);
        Y(this.q.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(ng0.a aVar) {
        this.s.a(aVar.b());
        this.l.k(aVar.b());
    }

    private void Y(final tg0.b bVar) {
        long jH = this.l.h();
        this.e.removeCallbacks(this.v);
        this.e.postDelayed(new Runnable() { // from class: tf0.j
            @Override // java.lang.Runnable
            public final void run() {
                this.a.B(bVar);
            }
        }, jH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Z(boolean z, gg0.a aVar) {
        return z || !this.k.l() || aVar == gg0.a.ORIENTATION_PORTRAIT || aVar == gg0.a.ORIENTATION_PORTRAIT_UPSIDE;
    }

    private kg0.b a0() {
        kg0.b bVar = new kg0.b();
        bVar.k(new lg0.b() { // from class: tf0.g
            @Override // lg0.b
            public final void a() {
                this.a.M();
            }
        });
        final wf0.e eVar = this.r;
        Objects.requireNonNull(eVar);
        bVar.n(new mg0.a() { // from class: tf0.h
            @Override // mg0.a
            public final void a(DisplayablePointsDetection displayablePointsDetection) {
                eVar.a(displayablePointsDetection);
            }
        });
        bVar.o(new ng0.b() { // from class: tf0.i
            @Override // ng0.b
            public final void a(ng0.a aVar) {
                this.a.W(aVar);
            }
        });
        bVar.l(this.u);
        bVar.i(this.k.c());
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0() {
        this.l.g(new View.OnClickListener() { // from class: tf0.b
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
    @Override // sf0.h
    public void a(tg0.b bVar) {
        com.microblink.blinkcard.entities.recognizers.blinkcard.a aVarR;
        Recognizer<?>[] recognizerArrM = this.d.getRecognizerBundle().m();
        int length = recognizerArrM.length;
        for (int i = 0; i < length; i++) {
            Recognizer<?> recognizerN = recognizerArrM[i];
            if (recognizerN instanceof SuccessFrameGrabberRecognizer) {
                recognizerN = ((SuccessFrameGrabberRecognizer) recognizerN).n();
            }
            if (recognizerN instanceof BlinkCardRecognizer) {
                aVarR = ((BlinkCardRecognizer.Result) ((BlinkCardRecognizer) recognizerN).d()).r();
                this.s.b(aVarR.ordinal());
            } else {
                aVarR = null;
            }
            this.s.c(((Recognizer.Result) recognizerN.d()).i());
            this.l.m(aVarR);
        }
    }

    @Override // sf0.a, sf0.h
    public void b(rf0.b bVar) {
        super.b(bVar);
        this.d.setRecognizerBundle(this.q.a(this.o));
        this.d.setHighResFrameCaptureEnabled(this.k.g());
        this.k.d().a(this.d);
        kg0.b bVarA0 = a0();
        this.n = bVarA0;
        this.d.setMetadataCallbacks(bVarA0);
        View viewB = this.r.b(this.d, this.n);
        if (viewB != null) {
            this.d.I(viewB, false);
        }
        final boolean zIsInMultiWindowMode = bVar.getActivity().isInMultiWindowMode();
        this.d.setMetadataCallbacks(this.n);
        this.d.setOrientationAllowedListener(new com.microblink.blinkcard.view.i() { // from class: tf0.e
            @Override // com.microblink.blinkcard.view.i
            public final boolean a(gg0.a aVar) {
                return this.a.Z(zIsInMultiWindowMode, aVar);
            }
        });
        ViewGroup viewGroupI = this.l.i(this.c.getActivity(), this.d);
        if (this.q.d() != RecognizerBundle.c.RECOGNITION) {
            new vf0.a().b(this.c.getActivity(), viewGroupI, this.n);
        }
        uf0.e eVarO = this.l.o(this.d);
        this.h = eVarO;
        eVarO.i(new m(this));
        K();
    }

    @Override // ch0.d
    public void c(tg0.b bVar) {
        if (bVar == tg0.b.UNSUCCESSFUL) {
            return;
        }
        o();
        this.g.c();
        if (this.k.g()) {
            this.d.X(new ch0.c() { // from class: tf0.d
                @Override // ch0.c
                public final void a(HighResImageWrapper highResImageWrapper) {
                    this.a.V(highResImageWrapper);
                }
            });
        } else {
            Y(this.q.f());
        }
    }

    @Override // sf0.a
    protected final boolean f() {
        return this.o == sf0.c.FIRST_SIDE;
    }

    @Override // sf0.a
    protected final int g() {
        return this.k.a();
    }

    @Override // sf0.a
    protected final void h() {
        this.l.f();
        this.t.removeCallbacksAndMessages(null);
        this.e.removeCallbacks(this.v);
    }

    @Override // sf0.a
    protected final void i() {
        int hostScreenOrientation = this.d.getHostScreenOrientation();
        this.r.c(hostScreenOrientation);
        this.l.n(hostScreenOrientation);
        this.h.k(false);
    }

    @Override // sf0.a
    protected final void k() {
        this.q.b();
        this.p.b();
        this.r.clear();
        if (this.o == sf0.c.SECOND_SIDE) {
            this.o = sf0.c.FIRST_SIDE;
            this.p.k();
            this.r.clear();
            this.d.x0(this.q.a(this.o));
            R(0L);
        } else {
            R(0L);
        }
        K();
    }

    @Override // sf0.a
    protected final void l() {
        this.t.removeCallbacksAndMessages(null);
        this.l.b();
    }

    @Override // sf0.a
    protected final void m() {
        this.q.h();
        this.p.h();
    }

    @Override // sf0.a
    protected final int n() {
        return this.k.b();
    }

    @Override // sf0.a
    public void o() {
        super.o();
        this.e.removeCallbacks(this.v);
    }

    @Override // sf0.a
    public void p() {
        super.p();
        RecognizerRunnerView recognizerRunnerView = this.d;
        if (recognizerRunnerView == null || recognizerRunnerView.Y() || this.o != sf0.c.SECOND_SIDE || this.k.k() == 0) {
            return;
        }
        this.e.postDelayed(this.v, this.k.k());
    }
}
