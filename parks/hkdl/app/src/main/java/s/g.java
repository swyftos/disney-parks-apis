package s;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.p001lifecycle.m0;
import androidx.p001lifecycle.r0;
import androidx.p001lifecycle.r1;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class g extends r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Executor f21487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f.a f21488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeakReference<androidx.fragment.app.r> f21489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f.d f21490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f.c f21491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s.a f21492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f21493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DialogInterface.OnClickListener f21494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f21495i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f21497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f21498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f21499m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f21500n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f21501o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private r0<f.b> f21502p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private r0<s.c> f21503q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private r0<CharSequence> f21504r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private r0<Boolean> f21505s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private r0<Boolean> f21506t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private r0<Boolean> f21508v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r0<Integer> f21510x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private r0<CharSequence> f21511y;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f21496j = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f21507u = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f21509w = 0;

    class a extends f.a {
        a() {
        }
    }

    private static final class b extends s.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<g> f21513a;

        b(g gVar) {
            this.f21513a = new WeakReference<>(gVar);
        }

        @Override // s.a.d
        void a(int i6, CharSequence charSequence) {
            if (this.f21513a.get() == null || this.f21513a.get().a0() || !this.f21513a.get().Y()) {
                return;
            }
            this.f21513a.get().h0(new s.c(i6, charSequence));
        }

        @Override // s.a.d
        void b() {
            if (this.f21513a.get() == null || !this.f21513a.get().Y()) {
                return;
            }
            this.f21513a.get().i0(true);
        }

        @Override // s.a.d
        void c(f.b bVar) {
            if (this.f21513a.get() == null || !this.f21513a.get().Y()) {
                return;
            }
            if (bVar.a() == -1) {
                bVar = new f.b(bVar.b(), this.f21513a.get().S());
            }
            this.f21513a.get().j0(bVar);
        }
    }

    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f21514a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f21514a.post(runnable);
        }
    }

    private static class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<g> f21515a;

        d(g gVar) {
            this.f21515a = new WeakReference<>(gVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            if (this.f21515a.get() != null) {
                this.f21515a.get().y0(true);
            }
        }
    }

    private static <T> void C0(r0<T> r0Var, T t6) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            r0Var.setValue(t6);
        } else {
            r0Var.postValue(t6);
        }
    }

    void A0(f.d dVar) {
        this.f21490d = dVar;
    }

    void B0(boolean z6) {
        this.f21497k = z6;
    }

    int E() {
        f.d dVar = this.f21490d;
        if (dVar != null) {
            return s.b.b(dVar, this.f21491e);
        }
        return 0;
    }

    s.a F() {
        if (this.f21492f == null) {
            this.f21492f = new s.a(new b(this));
        }
        return this.f21492f;
    }

    r0<s.c> G() {
        if (this.f21503q == null) {
            this.f21503q = new r0<>();
        }
        return this.f21503q;
    }

    m0<CharSequence> H() {
        if (this.f21504r == null) {
            this.f21504r = new r0<>();
        }
        return this.f21504r;
    }

    m0<f.b> I() {
        if (this.f21502p == null) {
            this.f21502p = new r0<>();
        }
        return this.f21502p;
    }

    int J() {
        return this.f21496j;
    }

    h K() {
        if (this.f21493g == null) {
            this.f21493g = new h();
        }
        return this.f21493g;
    }

    f.a L() {
        if (this.f21488b == null) {
            this.f21488b = new a();
        }
        return this.f21488b;
    }

    Executor M() {
        Executor executor = this.f21487a;
        return executor != null ? executor : new c();
    }

    f.c N() {
        return this.f21491e;
    }

    CharSequence O() {
        f.d dVar = this.f21490d;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    m0<CharSequence> P() {
        if (this.f21511y == null) {
            this.f21511y = new r0<>();
        }
        return this.f21511y;
    }

    int Q() {
        return this.f21509w;
    }

    m0<Integer> R() {
        if (this.f21510x == null) {
            this.f21510x = new r0<>();
        }
        return this.f21510x;
    }

    int S() {
        int iE = E();
        return (!s.b.d(iE) || s.b.c(iE)) ? -1 : 2;
    }

    DialogInterface.OnClickListener T() {
        if (this.f21494h == null) {
            this.f21494h = new d(this);
        }
        return this.f21494h;
    }

    CharSequence U() {
        CharSequence charSequence = this.f21495i;
        if (charSequence != null) {
            return charSequence;
        }
        f.d dVar = this.f21490d;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    CharSequence V() {
        f.d dVar = this.f21490d;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    CharSequence W() {
        f.d dVar = this.f21490d;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    m0<Boolean> X() {
        if (this.f21505s == null) {
            this.f21505s = new r0<>();
        }
        return this.f21505s;
    }

    boolean Y() {
        return this.f21498l;
    }

    boolean Z() {
        f.d dVar = this.f21490d;
        return dVar == null || dVar.f();
    }

    boolean a0() {
        return this.f21499m;
    }

    boolean b0() {
        return this.f21500n;
    }

    m0<Boolean> c0() {
        if (this.f21508v == null) {
            this.f21508v = new r0<>();
        }
        return this.f21508v;
    }

    boolean d0() {
        return this.f21507u;
    }

    boolean e0() {
        return this.f21501o;
    }

    m0<Boolean> f0() {
        if (this.f21506t == null) {
            this.f21506t = new r0<>();
        }
        return this.f21506t;
    }

    boolean g0() {
        return this.f21497k;
    }

    void h0(s.c cVar) {
        if (this.f21503q == null) {
            this.f21503q = new r0<>();
        }
        C0(this.f21503q, cVar);
    }

    void i0(boolean z6) {
        if (this.f21505s == null) {
            this.f21505s = new r0<>();
        }
        C0(this.f21505s, Boolean.valueOf(z6));
    }

    void j0(f.b bVar) {
        if (this.f21502p == null) {
            this.f21502p = new r0<>();
        }
        C0(this.f21502p, bVar);
    }

    void k0(boolean z6) {
        this.f21498l = z6;
    }

    void l0(int i6) {
        this.f21496j = i6;
    }

    void m0(androidx.fragment.app.r rVar) {
        this.f21489c = new WeakReference<>(rVar);
    }

    void n0(f.a aVar) {
        this.f21488b = aVar;
    }

    void o0(Executor executor) {
        this.f21487a = executor;
    }

    void p0(boolean z6) {
        this.f21499m = z6;
    }

    void q0(f.c cVar) {
        this.f21491e = cVar;
    }

    void r0(boolean z6) {
        this.f21500n = z6;
    }

    void s0(boolean z6) {
        if (this.f21508v == null) {
            this.f21508v = new r0<>();
        }
        C0(this.f21508v, Boolean.valueOf(z6));
    }

    void t0(boolean z6) {
        this.f21507u = z6;
    }

    void u0(CharSequence charSequence) {
        if (this.f21511y == null) {
            this.f21511y = new r0<>();
        }
        C0(this.f21511y, charSequence);
    }

    void v0(int i6) {
        this.f21509w = i6;
    }

    void w0(int i6) {
        if (this.f21510x == null) {
            this.f21510x = new r0<>();
        }
        C0(this.f21510x, Integer.valueOf(i6));
    }

    void x0(boolean z6) {
        this.f21501o = z6;
    }

    void y0(boolean z6) {
        if (this.f21506t == null) {
            this.f21506t = new r0<>();
        }
        C0(this.f21506t, Boolean.valueOf(z6));
    }

    void z0(CharSequence charSequence) {
        this.f21495i = charSequence;
    }
}
