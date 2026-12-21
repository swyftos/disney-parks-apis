package p159m0;

import S.k;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f47757a;

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class b extends a {
        b(Window window, g0 g0Var, L l10) {
            super(window, g0Var, l10);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class c extends b {
        c(Window window, g0 g0Var, L l10) {
            super(window, g0Var, l10);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class d {
        d() {
        }

        public void a(boolean z10) {
            throw null;
        }

        public void b(boolean z10) {
            throw null;
        }
    }

    public g0(Window window, View view) {
        L l10 = new L(view);
        if (Build.VERSION.SDK_INT >= 35) {
            this.f47757a = new c(window, this, l10);
        } else {
            this.f47757a = new a(window, this, l10);
        }
    }

    public void a(boolean z10) {
        this.f47757a.a(z10);
    }

    public void b(boolean z10) {
        this.f47757a.b(z10);
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g0 f47758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsetsController f47759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final L f47760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final k<Object, WindowInsetsController.OnControllableInsetsChangedListener> f47761d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected Window f47762e;

        a(Window window, g0 g0Var, L l10) {
            this(window.getInsetsController(), g0Var, l10);
            this.f47762e = window;
        }

        @Override // m0.g0.d
        public void a(boolean z10) {
            if (z10) {
                if (this.f47762e != null) {
                    c(16);
                }
                this.f47759b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f47762e != null) {
                    d(16);
                }
                this.f47759b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // m0.g0.d
        public void b(boolean z10) {
            if (z10) {
                if (this.f47762e != null) {
                    c(8192);
                }
                this.f47759b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f47762e != null) {
                    d(8192);
                }
                this.f47759b.setSystemBarsAppearance(0, 8);
            }
        }

        protected void c(int i10) {
            View decorView = this.f47762e.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void d(int i10) {
            View decorView = this.f47762e.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        a(WindowInsetsController windowInsetsController, g0 g0Var, L l10) {
            this.f47761d = new k<>();
            this.f47759b = windowInsetsController;
            this.f47758a = g0Var;
            this.f47760c = l10;
        }
    }
}
