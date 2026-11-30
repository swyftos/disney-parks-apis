package s;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class g extends r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Executor f20890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f.a f20891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f.d f20892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f.c f20893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s.a f20894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f20895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DialogInterface.OnClickListener f20896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CharSequence f20897h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20899j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f20900k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f20901l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f20902m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f20903n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r0<f.b> f20904o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private r0<s.c> f20905p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private r0<CharSequence> f20906q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private r0<Boolean> f20907r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private r0<Boolean> f20908s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private r0<Boolean> f20910u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r0<Integer> f20912w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r0<CharSequence> f20913x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f20898i = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f20909t = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f20911v = 0;

    class a extends f.a {
        a() {
        }
    }

    private static final class b extends s.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<g> f20915a;

        b(g gVar) {
            this.f20915a = new WeakReference<>(gVar);
        }

        @Override // s.a.d
        void a(int i6, CharSequence charSequence) {
            if (this.f20915a.get() == null || this.f20915a.get().N() || !this.f20915a.get().L()) {
                return;
            }
            this.f20915a.get().U(new s.c(i6, charSequence));
        }

        @Override // s.a.d
        void b() {
            if (this.f20915a.get() == null || !this.f20915a.get().L()) {
                return;
            }
            this.f20915a.get().V(true);
        }

        @Override // s.a.d
        void c(f.b bVar) {
            if (this.f20915a.get() == null || !this.f20915a.get().L()) {
                return;
            }
            if (bVar.a() == -1) {
                bVar = new f.b(bVar.b(), this.f20915a.get().F());
            }
            this.f20915a.get().W(bVar);
        }
    }

    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f20916a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f20916a.post(runnable);
        }
    }

    private static class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<g> f20917a;

        d(g gVar) {
            this.f20917a = new WeakReference<>(gVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            if (this.f20917a.get() != null) {
                this.f20917a.get().l0(true);
            }
        }
    }

    private static <T> void p0(r0<T> r0Var, T t5) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            r0Var.setValue(t5);
        } else {
            r0Var.postValue(t5);
        }
    }

    f.c A() {
        return this.f20893d;
    }

    CharSequence B() {
        f.d dVar = this.f20892c;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    m0<CharSequence> C() {
        if (this.f20913x == null) {
            this.f20913x = new r0<>();
        }
        return this.f20913x;
    }

    int D() {
        return this.f20911v;
    }

    m0<Integer> E() {
        if (this.f20912w == null) {
            this.f20912w = new r0<>();
        }
        return this.f20912w;
    }

    int F() {
        int iR = r();
        return (!s.b.d(iR) || s.b.c(iR)) ? -1 : 2;
    }

    DialogInterface.OnClickListener G() {
        if (this.f20896g == null) {
            this.f20896g = new d(this);
        }
        return this.f20896g;
    }

    CharSequence H() {
        CharSequence charSequence = this.f20897h;
        if (charSequence != null) {
            return charSequence;
        }
        f.d dVar = this.f20892c;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    CharSequence I() {
        f.d dVar = this.f20892c;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    CharSequence J() {
        f.d dVar = this.f20892c;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    m0<Boolean> K() {
        if (this.f20907r == null) {
            this.f20907r = new r0<>();
        }
        return this.f20907r;
    }

    boolean L() {
        return this.f20900k;
    }

    boolean M() {
        f.d dVar = this.f20892c;
        return dVar == null || dVar.f();
    }

    boolean N() {
        return this.f20901l;
    }

    boolean O() {
        return this.f20902m;
    }

    m0<Boolean> P() {
        if (this.f20910u == null) {
            this.f20910u = new r0<>();
        }
        return this.f20910u;
    }

    boolean Q() {
        return this.f20909t;
    }

    boolean R() {
        return this.f20903n;
    }

    m0<Boolean> S() {
        if (this.f20908s == null) {
            this.f20908s = new r0<>();
        }
        return this.f20908s;
    }

    boolean T() {
        return this.f20899j;
    }

    void U(s.c cVar) {
        if (this.f20905p == null) {
            this.f20905p = new r0<>();
        }
        p0(this.f20905p, cVar);
    }

    void V(boolean z5) {
        if (this.f20907r == null) {
            this.f20907r = new r0<>();
        }
        p0(this.f20907r, Boolean.valueOf(z5));
    }

    void W(f.b bVar) {
        if (this.f20904o == null) {
            this.f20904o = new r0<>();
        }
        p0(this.f20904o, bVar);
    }

    void X(boolean z5) {
        this.f20900k = z5;
    }

    void Y(int i6) {
        this.f20898i = i6;
    }

    void Z(f.a aVar) {
        this.f20891b = aVar;
    }

    void b0(Executor executor) {
        this.f20890a = executor;
    }

    void c0(boolean z5) {
        this.f20901l = z5;
    }

    void d0(f.c cVar) {
        this.f20893d = cVar;
    }

    void e0(boolean z5) {
        this.f20902m = z5;
    }

    void f0(boolean z5) {
        if (this.f20910u == null) {
            this.f20910u = new r0<>();
        }
        p0(this.f20910u, Boolean.valueOf(z5));
    }

    void g0(boolean z5) {
        this.f20909t = z5;
    }

    void h0(CharSequence charSequence) {
        if (this.f20913x == null) {
            this.f20913x = new r0<>();
        }
        p0(this.f20913x, charSequence);
    }

    void i0(int i6) {
        this.f20911v = i6;
    }

    void j0(int i6) {
        if (this.f20912w == null) {
            this.f20912w = new r0<>();
        }
        p0(this.f20912w, Integer.valueOf(i6));
    }

    void k0(boolean z5) {
        this.f20903n = z5;
    }

    void l0(boolean z5) {
        if (this.f20908s == null) {
            this.f20908s = new r0<>();
        }
        p0(this.f20908s, Boolean.valueOf(z5));
    }

    void m0(CharSequence charSequence) {
        this.f20897h = charSequence;
    }

    void n0(f.d dVar) {
        this.f20892c = dVar;
    }

    void o0(boolean z5) {
        this.f20899j = z5;
    }

    int r() {
        f.d dVar = this.f20892c;
        if (dVar != null) {
            return s.b.b(dVar, this.f20893d);
        }
        return 0;
    }

    s.a s() {
        if (this.f20894e == null) {
            this.f20894e = new s.a(new b(this));
        }
        return this.f20894e;
    }

    r0<s.c> t() {
        if (this.f20905p == null) {
            this.f20905p = new r0<>();
        }
        return this.f20905p;
    }

    m0<CharSequence> u() {
        if (this.f20906q == null) {
            this.f20906q = new r0<>();
        }
        return this.f20906q;
    }

    m0<f.b> v() {
        if (this.f20904o == null) {
            this.f20904o = new r0<>();
        }
        return this.f20904o;
    }

    int w() {
        return this.f20898i;
    }

    h x() {
        if (this.f20895f == null) {
            this.f20895f = new h();
        }
        return this.f20895f;
    }

    f.a y() {
        if (this.f20891b == null) {
            this.f20891b = new a();
        }
        return this.f20891b;
    }

    Executor z() {
        Executor executor = this.f20890a;
        return executor != null ? executor : new c();
    }
}
