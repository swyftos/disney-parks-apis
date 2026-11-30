package s;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class g extends r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Executor f21561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f.a f21562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f.d f21563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f.c f21564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s.a f21565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f21566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DialogInterface.OnClickListener f21567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CharSequence f21568h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f21570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f21571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f21572l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f21573m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f21574n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r0<f.b> f21575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private r0<s.c> f21576p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private r0<CharSequence> f21577q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private r0<Boolean> f21578r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private r0<Boolean> f21579s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private r0<Boolean> f21581u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r0<Integer> f21583w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r0<CharSequence> f21584x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f21569i = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f21580t = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f21582v = 0;

    class a extends f.a {
        a() {
        }
    }

    private static final class b extends s.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<g> f21586a;

        b(g gVar) {
            this.f21586a = new WeakReference<>(gVar);
        }

        @Override // s.a.d
        void a(int i6, CharSequence charSequence) {
            if (this.f21586a.get() == null || this.f21586a.get().N() || !this.f21586a.get().L()) {
                return;
            }
            this.f21586a.get().V(new s.c(i6, charSequence));
        }

        @Override // s.a.d
        void b() {
            if (this.f21586a.get() == null || !this.f21586a.get().L()) {
                return;
            }
            this.f21586a.get().W(true);
        }

        @Override // s.a.d
        void c(f.b bVar) {
            if (this.f21586a.get() == null || !this.f21586a.get().L()) {
                return;
            }
            if (bVar.a() == -1) {
                bVar = new f.b(bVar.b(), this.f21586a.get().F());
            }
            this.f21586a.get().X(bVar);
        }
    }

    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f21587a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f21587a.post(runnable);
        }
    }

    private static class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<g> f21588a;

        d(g gVar) {
            this.f21588a = new WeakReference<>(gVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            if (this.f21588a.get() != null) {
                this.f21588a.get().l0(true);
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
        return this.f21564d;
    }

    CharSequence B() {
        f.d dVar = this.f21563c;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    m0<CharSequence> C() {
        if (this.f21584x == null) {
            this.f21584x = new r0<>();
        }
        return this.f21584x;
    }

    int D() {
        return this.f21582v;
    }

    m0<Integer> E() {
        if (this.f21583w == null) {
            this.f21583w = new r0<>();
        }
        return this.f21583w;
    }

    int F() {
        int iR = r();
        return (!s.b.d(iR) || s.b.c(iR)) ? -1 : 2;
    }

    DialogInterface.OnClickListener G() {
        if (this.f21567g == null) {
            this.f21567g = new d(this);
        }
        return this.f21567g;
    }

    CharSequence H() {
        CharSequence charSequence = this.f21568h;
        if (charSequence != null) {
            return charSequence;
        }
        f.d dVar = this.f21563c;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    CharSequence I() {
        f.d dVar = this.f21563c;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    CharSequence J() {
        f.d dVar = this.f21563c;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    m0<Boolean> K() {
        if (this.f21578r == null) {
            this.f21578r = new r0<>();
        }
        return this.f21578r;
    }

    boolean L() {
        return this.f21571k;
    }

    boolean M() {
        f.d dVar = this.f21563c;
        return dVar == null || dVar.f();
    }

    boolean N() {
        return this.f21572l;
    }

    boolean P() {
        return this.f21573m;
    }

    m0<Boolean> Q() {
        if (this.f21581u == null) {
            this.f21581u = new r0<>();
        }
        return this.f21581u;
    }

    boolean R() {
        return this.f21580t;
    }

    boolean S() {
        return this.f21574n;
    }

    m0<Boolean> T() {
        if (this.f21579s == null) {
            this.f21579s = new r0<>();
        }
        return this.f21579s;
    }

    boolean U() {
        return this.f21570j;
    }

    void V(s.c cVar) {
        if (this.f21576p == null) {
            this.f21576p = new r0<>();
        }
        p0(this.f21576p, cVar);
    }

    void W(boolean z5) {
        if (this.f21578r == null) {
            this.f21578r = new r0<>();
        }
        p0(this.f21578r, Boolean.valueOf(z5));
    }

    void X(f.b bVar) {
        if (this.f21575o == null) {
            this.f21575o = new r0<>();
        }
        p0(this.f21575o, bVar);
    }

    void Y(boolean z5) {
        this.f21571k = z5;
    }

    void Z(int i6) {
        this.f21569i = i6;
    }

    void a0(f.a aVar) {
        this.f21562b = aVar;
    }

    void b0(Executor executor) {
        this.f21561a = executor;
    }

    void c0(boolean z5) {
        this.f21572l = z5;
    }

    void d0(f.c cVar) {
        this.f21564d = cVar;
    }

    void e0(boolean z5) {
        this.f21573m = z5;
    }

    void f0(boolean z5) {
        if (this.f21581u == null) {
            this.f21581u = new r0<>();
        }
        p0(this.f21581u, Boolean.valueOf(z5));
    }

    void g0(boolean z5) {
        this.f21580t = z5;
    }

    void h0(CharSequence charSequence) {
        if (this.f21584x == null) {
            this.f21584x = new r0<>();
        }
        p0(this.f21584x, charSequence);
    }

    void i0(int i6) {
        this.f21582v = i6;
    }

    void j0(int i6) {
        if (this.f21583w == null) {
            this.f21583w = new r0<>();
        }
        p0(this.f21583w, Integer.valueOf(i6));
    }

    void k0(boolean z5) {
        this.f21574n = z5;
    }

    void l0(boolean z5) {
        if (this.f21579s == null) {
            this.f21579s = new r0<>();
        }
        p0(this.f21579s, Boolean.valueOf(z5));
    }

    void m0(CharSequence charSequence) {
        this.f21568h = charSequence;
    }

    void n0(f.d dVar) {
        this.f21563c = dVar;
    }

    void o0(boolean z5) {
        this.f21570j = z5;
    }

    int r() {
        f.d dVar = this.f21563c;
        if (dVar != null) {
            return s.b.b(dVar, this.f21564d);
        }
        return 0;
    }

    s.a s() {
        if (this.f21565e == null) {
            this.f21565e = new s.a(new b(this));
        }
        return this.f21565e;
    }

    r0<s.c> t() {
        if (this.f21576p == null) {
            this.f21576p = new r0<>();
        }
        return this.f21576p;
    }

    m0<CharSequence> u() {
        if (this.f21577q == null) {
            this.f21577q = new r0<>();
        }
        return this.f21577q;
    }

    m0<f.b> v() {
        if (this.f21575o == null) {
            this.f21575o = new r0<>();
        }
        return this.f21575o;
    }

    int w() {
        return this.f21569i;
    }

    h x() {
        if (this.f21566f == null) {
            this.f21566f = new h();
        }
        return this.f21566f;
    }

    f.a y() {
        if (this.f21562b == null) {
            this.f21562b = new a();
        }
        return this.f21562b;
    }

    Executor z() {
        Executor executor = this.f21561a;
        return executor != null ? executor : new c();
    }
}
