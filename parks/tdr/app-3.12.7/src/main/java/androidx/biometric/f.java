package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.p013lifecycle.I;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.t;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: BiometricViewModel.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f extends I {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private t<CharSequence> f16578A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Executor f16579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BiometricPrompt.a f16580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BiometricPrompt.d f16581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BiometricPrompt.c f16582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.biometric.a f16583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f16584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private DialogInterface.OnClickListener f16585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f16586k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16588m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f16589n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f16590o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f16591p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f16592q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private t<BiometricPrompt.b> f16593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private t<androidx.biometric.c> f16594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private t<CharSequence> f16595t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private t<Boolean> f16596u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private t<Boolean> f16597v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private t<Boolean> f16599x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private t<Integer> f16601z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f16587l = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f16598w = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f16600y = 0;

    /* JADX INFO: compiled from: BiometricViewModel.java */
    class a extends BiometricPrompt.a {
        a() {
        }
    }

    /* JADX INFO: compiled from: BiometricViewModel.java */
    private static final class b extends androidx.biometric.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<f> f16603a;

        b(f fVar) {
            this.f16603a = new WeakReference<>(fVar);
        }

        @Override // androidx.biometric.a.d
        void a(int i10, CharSequence charSequence) {
            if (this.f16603a.get() == null || this.f16603a.get().S() || !this.f16603a.get().Q()) {
                return;
            }
            this.f16603a.get().a0(new androidx.biometric.c(i10, charSequence));
        }

        @Override // androidx.biometric.a.d
        void b() {
            if (this.f16603a.get() == null || !this.f16603a.get().Q()) {
                return;
            }
            this.f16603a.get().b0(true);
        }

        @Override // androidx.biometric.a.d
        void c(CharSequence charSequence) {
            if (this.f16603a.get() != null) {
                this.f16603a.get().c0(charSequence);
            }
        }

        @Override // androidx.biometric.a.d
        void d(BiometricPrompt.b bVar) {
            if (this.f16603a.get() == null || !this.f16603a.get().Q()) {
                return;
            }
            if (bVar.a() == -1) {
                bVar = new BiometricPrompt.b(bVar.b(), this.f16603a.get().K());
            }
            this.f16603a.get().d0(bVar);
        }
    }

    /* JADX INFO: compiled from: BiometricViewModel.java */
    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f16604a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f16604a.post(runnable);
        }
    }

    /* JADX INFO: compiled from: BiometricViewModel.java */
    private static class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<f> f16605a;

        d(f fVar) {
            this.f16605a = new WeakReference<>(fVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.f16605a.get() != null) {
                this.f16605a.get().q0(true);
            }
        }
    }

    private static <T> void u0(t<T> tVar, T t10) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            tVar.p(t10);
        } else {
            tVar.m(t10);
        }
    }

    LiveData<BiometricPrompt.b> A() {
        if (this.f16593r == null) {
            this.f16593r = new t<>();
        }
        return this.f16593r;
    }

    int B() {
        return this.f16587l;
    }

    g C() {
        if (this.f16584i == null) {
            this.f16584i = new g();
        }
        return this.f16584i;
    }

    BiometricPrompt.a D() {
        if (this.f16580e == null) {
            this.f16580e = new a();
        }
        return this.f16580e;
    }

    Executor E() {
        Executor executor = this.f16579d;
        return executor != null ? executor : new c();
    }

    BiometricPrompt.c F() {
        return this.f16582g;
    }

    CharSequence G() {
        BiometricPrompt.d dVar = this.f16581f;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    LiveData<CharSequence> H() {
        if (this.f16578A == null) {
            this.f16578A = new t<>();
        }
        return this.f16578A;
    }

    int I() {
        return this.f16600y;
    }

    LiveData<Integer> J() {
        if (this.f16601z == null) {
            this.f16601z = new t<>();
        }
        return this.f16601z;
    }

    int K() {
        int iW = w();
        return (!androidx.biometric.b.d(iW) || androidx.biometric.b.c(iW)) ? -1 : 2;
    }

    DialogInterface.OnClickListener L() {
        if (this.f16585j == null) {
            this.f16585j = new d(this);
        }
        return this.f16585j;
    }

    CharSequence M() {
        CharSequence charSequence = this.f16586k;
        if (charSequence != null) {
            return charSequence;
        }
        BiometricPrompt.d dVar = this.f16581f;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    CharSequence N() {
        BiometricPrompt.d dVar = this.f16581f;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    CharSequence O() {
        BiometricPrompt.d dVar = this.f16581f;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    LiveData<Boolean> P() {
        if (this.f16596u == null) {
            this.f16596u = new t<>();
        }
        return this.f16596u;
    }

    boolean Q() {
        return this.f16589n;
    }

    boolean R() {
        BiometricPrompt.d dVar = this.f16581f;
        return dVar == null || dVar.f();
    }

    boolean S() {
        return this.f16590o;
    }

    boolean T() {
        return this.f16591p;
    }

    LiveData<Boolean> U() {
        if (this.f16599x == null) {
            this.f16599x = new t<>();
        }
        return this.f16599x;
    }

    boolean V() {
        return this.f16598w;
    }

    boolean W() {
        return this.f16592q;
    }

    LiveData<Boolean> X() {
        if (this.f16597v == null) {
            this.f16597v = new t<>();
        }
        return this.f16597v;
    }

    boolean Y() {
        return this.f16588m;
    }

    void Z() {
        this.f16580e = null;
    }

    void a0(androidx.biometric.c cVar) {
        if (this.f16594s == null) {
            this.f16594s = new t<>();
        }
        u0(this.f16594s, cVar);
    }

    void b0(boolean z10) {
        if (this.f16596u == null) {
            this.f16596u = new t<>();
        }
        u0(this.f16596u, Boolean.valueOf(z10));
    }

    void c0(CharSequence charSequence) {
        if (this.f16595t == null) {
            this.f16595t = new t<>();
        }
        u0(this.f16595t, charSequence);
    }

    void d0(BiometricPrompt.b bVar) {
        if (this.f16593r == null) {
            this.f16593r = new t<>();
        }
        u0(this.f16593r, bVar);
    }

    void e0(boolean z10) {
        this.f16589n = z10;
    }

    void f0(int i10) {
        this.f16587l = i10;
    }

    void g0(BiometricPrompt.a aVar) {
        this.f16580e = aVar;
    }

    void h0(Executor executor) {
        this.f16579d = executor;
    }

    void i0(boolean z10) {
        this.f16590o = z10;
    }

    void j0(BiometricPrompt.c cVar) {
        this.f16582g = cVar;
    }

    void k0(boolean z10) {
        this.f16591p = z10;
    }

    void l0(boolean z10) {
        if (this.f16599x == null) {
            this.f16599x = new t<>();
        }
        u0(this.f16599x, Boolean.valueOf(z10));
    }

    void m0(boolean z10) {
        this.f16598w = z10;
    }

    void n0(CharSequence charSequence) {
        if (this.f16578A == null) {
            this.f16578A = new t<>();
        }
        u0(this.f16578A, charSequence);
    }

    void o0(int i10) {
        this.f16600y = i10;
    }

    void p0(int i10) {
        if (this.f16601z == null) {
            this.f16601z = new t<>();
        }
        u0(this.f16601z, Integer.valueOf(i10));
    }

    void q0(boolean z10) {
        if (this.f16597v == null) {
            this.f16597v = new t<>();
        }
        u0(this.f16597v, Boolean.valueOf(z10));
    }

    void r0(CharSequence charSequence) {
        this.f16586k = charSequence;
    }

    void s0(BiometricPrompt.d dVar) {
        this.f16581f = dVar;
    }

    void t0(boolean z10) {
        this.f16588m = z10;
    }

    int w() {
        BiometricPrompt.d dVar = this.f16581f;
        if (dVar != null) {
            return androidx.biometric.b.b(dVar, this.f16582g);
        }
        return 0;
    }

    androidx.biometric.a x() {
        if (this.f16583h == null) {
            this.f16583h = new androidx.biometric.a(new b(this));
        }
        return this.f16583h;
    }

    t<androidx.biometric.c> y() {
        if (this.f16594s == null) {
            this.f16594s = new t<>();
        }
        return this.f16594s;
    }

    LiveData<CharSequence> z() {
        if (this.f16595t == null) {
            this.f16595t = new t<>();
        }
        return this.f16595t;
    }
}
