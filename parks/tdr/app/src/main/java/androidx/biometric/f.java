package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.p005lifecycle.I;
import androidx.p005lifecycle.LiveData;
import androidx.p005lifecycle.t;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: BiometricViewModel.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f extends I {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private t<CharSequence> f7226A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Executor f7227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BiometricPrompt.a f7228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BiometricPrompt.d f7229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BiometricPrompt.c f7230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.biometric.a f7231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f7232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private DialogInterface.OnClickListener f7233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f7234k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f7236m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f7237n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f7238o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7239p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7240q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private t<BiometricPrompt.b> f7241r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private t<androidx.biometric.c> f7242s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private t<CharSequence> f7243t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private t<Boolean> f7244u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private t<Boolean> f7245v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private t<Boolean> f7247x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private t<Integer> f7249z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f7235l = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f7246w = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f7248y = 0;

    /* JADX INFO: compiled from: BiometricViewModel.java */
    class a extends BiometricPrompt.a {
        a() {
        }
    }

    /* JADX INFO: compiled from: BiometricViewModel.java */
    private static final class b extends androidx.biometric.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<f> f7251a;

        b(f fVar) {
            this.f7251a = new WeakReference<>(fVar);
        }

        @Override // androidx.biometric.a.d
        void a(int i5, CharSequence charSequence) {
            if (this.f7251a.get() == null || this.f7251a.get().S() || !this.f7251a.get().Q()) {
                return;
            }
            this.f7251a.get().a0(new androidx.biometric.c(i5, charSequence));
        }

        @Override // androidx.biometric.a.d
        void b() {
            if (this.f7251a.get() == null || !this.f7251a.get().Q()) {
                return;
            }
            this.f7251a.get().b0(true);
        }

        @Override // androidx.biometric.a.d
        void c(CharSequence charSequence) {
            if (this.f7251a.get() != null) {
                this.f7251a.get().c0(charSequence);
            }
        }

        @Override // androidx.biometric.a.d
        void d(BiometricPrompt.b bVar) {
            if (this.f7251a.get() == null || !this.f7251a.get().Q()) {
                return;
            }
            if (bVar.a() == -1) {
                bVar = new BiometricPrompt.b(bVar.b(), this.f7251a.get().K());
            }
            this.f7251a.get().d0(bVar);
        }
    }

    /* JADX INFO: compiled from: BiometricViewModel.java */
    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f7252a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f7252a.post(runnable);
        }
    }

    /* JADX INFO: compiled from: BiometricViewModel.java */
    private static class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<f> f7253a;

        d(f fVar) {
            this.f7253a = new WeakReference<>(fVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i5) {
            if (this.f7253a.get() != null) {
                this.f7253a.get().q0(true);
            }
        }
    }

    private static <T> void u0(t<T> tVar, T t5) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            tVar.p(t5);
        } else {
            tVar.m(t5);
        }
    }

    LiveData<BiometricPrompt.b> A() {
        if (this.f7241r == null) {
            this.f7241r = new t<>();
        }
        return this.f7241r;
    }

    int B() {
        return this.f7235l;
    }

    g C() {
        if (this.f7232i == null) {
            this.f7232i = new g();
        }
        return this.f7232i;
    }

    BiometricPrompt.a D() {
        if (this.f7228e == null) {
            this.f7228e = new a();
        }
        return this.f7228e;
    }

    Executor E() {
        Executor executor = this.f7227d;
        return executor != null ? executor : new c();
    }

    BiometricPrompt.c F() {
        return this.f7230g;
    }

    CharSequence G() {
        BiometricPrompt.d dVar = this.f7229f;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    LiveData<CharSequence> H() {
        if (this.f7226A == null) {
            this.f7226A = new t<>();
        }
        return this.f7226A;
    }

    int I() {
        return this.f7248y;
    }

    LiveData<Integer> J() {
        if (this.f7249z == null) {
            this.f7249z = new t<>();
        }
        return this.f7249z;
    }

    int K() {
        int iW = w();
        return (!androidx.biometric.b.d(iW) || androidx.biometric.b.c(iW)) ? -1 : 2;
    }

    DialogInterface.OnClickListener L() {
        if (this.f7233j == null) {
            this.f7233j = new d(this);
        }
        return this.f7233j;
    }

    CharSequence M() {
        CharSequence charSequence = this.f7234k;
        if (charSequence != null) {
            return charSequence;
        }
        BiometricPrompt.d dVar = this.f7229f;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    CharSequence N() {
        BiometricPrompt.d dVar = this.f7229f;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    CharSequence O() {
        BiometricPrompt.d dVar = this.f7229f;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    LiveData<Boolean> P() {
        if (this.f7244u == null) {
            this.f7244u = new t<>();
        }
        return this.f7244u;
    }

    boolean Q() {
        return this.f7237n;
    }

    boolean R() {
        BiometricPrompt.d dVar = this.f7229f;
        return dVar == null || dVar.f();
    }

    boolean S() {
        return this.f7238o;
    }

    boolean T() {
        return this.f7239p;
    }

    LiveData<Boolean> U() {
        if (this.f7247x == null) {
            this.f7247x = new t<>();
        }
        return this.f7247x;
    }

    boolean V() {
        return this.f7246w;
    }

    boolean W() {
        return this.f7240q;
    }

    LiveData<Boolean> X() {
        if (this.f7245v == null) {
            this.f7245v = new t<>();
        }
        return this.f7245v;
    }

    boolean Y() {
        return this.f7236m;
    }

    void Z() {
        this.f7228e = null;
    }

    void a0(androidx.biometric.c cVar) {
        if (this.f7242s == null) {
            this.f7242s = new t<>();
        }
        u0(this.f7242s, cVar);
    }

    void b0(boolean z4) {
        if (this.f7244u == null) {
            this.f7244u = new t<>();
        }
        u0(this.f7244u, Boolean.valueOf(z4));
    }

    void c0(CharSequence charSequence) {
        if (this.f7243t == null) {
            this.f7243t = new t<>();
        }
        u0(this.f7243t, charSequence);
    }

    void d0(BiometricPrompt.b bVar) {
        if (this.f7241r == null) {
            this.f7241r = new t<>();
        }
        u0(this.f7241r, bVar);
    }

    void e0(boolean z4) {
        this.f7237n = z4;
    }

    void f0(int i5) {
        this.f7235l = i5;
    }

    void g0(BiometricPrompt.a aVar) {
        this.f7228e = aVar;
    }

    void h0(Executor executor) {
        this.f7227d = executor;
    }

    void i0(boolean z4) {
        this.f7238o = z4;
    }

    void j0(BiometricPrompt.c cVar) {
        this.f7230g = cVar;
    }

    void k0(boolean z4) {
        this.f7239p = z4;
    }

    void l0(boolean z4) {
        if (this.f7247x == null) {
            this.f7247x = new t<>();
        }
        u0(this.f7247x, Boolean.valueOf(z4));
    }

    void m0(boolean z4) {
        this.f7246w = z4;
    }

    void n0(CharSequence charSequence) {
        if (this.f7226A == null) {
            this.f7226A = new t<>();
        }
        u0(this.f7226A, charSequence);
    }

    void o0(int i5) {
        this.f7248y = i5;
    }

    void p0(int i5) {
        if (this.f7249z == null) {
            this.f7249z = new t<>();
        }
        u0(this.f7249z, Integer.valueOf(i5));
    }

    void q0(boolean z4) {
        if (this.f7245v == null) {
            this.f7245v = new t<>();
        }
        u0(this.f7245v, Boolean.valueOf(z4));
    }

    void r0(CharSequence charSequence) {
        this.f7234k = charSequence;
    }

    void s0(BiometricPrompt.d dVar) {
        this.f7229f = dVar;
    }

    void t0(boolean z4) {
        this.f7236m = z4;
    }

    int w() {
        BiometricPrompt.d dVar = this.f7229f;
        if (dVar != null) {
            return androidx.biometric.b.b(dVar, this.f7230g);
        }
        return 0;
    }

    androidx.biometric.a x() {
        if (this.f7231h == null) {
            this.f7231h = new androidx.biometric.a(new b(this));
        }
        return this.f7231h;
    }

    t<androidx.biometric.c> y() {
        if (this.f7242s == null) {
            this.f7242s = new t<>();
        }
        return this.f7242s;
    }

    LiveData<CharSequence> z() {
        if (this.f7243t == null) {
            this.f7243t = new t<>();
        }
        return this.f7243t;
    }
}
