package Ta;

import S.k;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f19012a;

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class b extends a {
        b(Window window, g0 g0Var, L l5) {
            super(window, g0Var, l5);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class c extends b {
        c(Window window, g0 g0Var, L l5) {
            super(window, g0Var, l5);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class d {
        d() {
        }

        public void a(boolean z4) {
            throw null;
        }

        public void b(boolean z4) {
            throw null;
        }
    }

    public g0(Window window, View view) {
        L l5 = new L(view);
        if (Build.VERSION.SDK_INT >= 35) {
            this.f19012a = new c(window, this, l5);
        } else {
            this.f19012a = new a(window, this, l5);
        }
    }

    public void a(boolean z4) {
        this.f19012a.a(z4);
    }

    public void b(boolean z4) {
        this.f19012a.b(z4);
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g0 f19013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsetsController f19014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final L f19015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final k<Object, WindowInsetsController.OnControllableInsetsChangedListener> f19016d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected Window f19017e;

        a(Window window, g0 g0Var, L l5) {
            this(window.getInsetsController(), g0Var, l5);
            this.f19017e = window;
        }

        @Override // n0.g0.d
        public void a(boolean z4) {
            if (z4) {
                if (this.f19017e != null) {
                    c(16);
                }
                this.f19014b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f19017e != null) {
                    d(16);
                }
                this.f19014b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // n0.g0.d
        public void b(boolean z4) {
            if (z4) {
                if (this.f19017e != null) {
                    c(8192);
                }
                this.f19014b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f19017e != null) {
                    d(8192);
                }
                this.f19014b.setSystemBarsAppearance(0, 8);
            }
        }

        protected void c(int i5) {
            View decorView = this.f19017e.getDecorView();
            decorView.setSystemUiVisibility(i5 | decorView.getSystemUiVisibility());
        }

        protected void d(int i5) {
            View decorView = this.f19017e.getDecorView();
            decorView.setSystemUiVisibility((~i5) & decorView.getSystemUiVisibility());
        }

        a(WindowInsetsController windowInsetsController, g0 g0Var, L l5) {
            this.f19016d = new k<>();
            this.f19014b = windowInsetsController;
            this.f19013a = g0Var;
            this.f19015c = l5;
        }
    }
}
