package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f7588a;

    private static class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Window f7589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k0 f7590b;

        a(Window window, k0 k0Var) {
            this.f7589a = window;
            this.f7590b = k0Var;
        }

        private void g(int i6) {
            if (i6 == 1) {
                h(4);
            } else if (i6 == 2) {
                h(2);
            } else {
                if (i6 != 8) {
                    return;
                }
                this.f7590b.a();
            }
        }

        private void j(int i6) {
            if (i6 == 1) {
                k(4);
                l(1024);
            } else if (i6 == 2) {
                k(2);
            } else {
                if (i6 != 8) {
                    return;
                }
                this.f7590b.b();
            }
        }

        @Override // androidx.core.view.m1.g
        void a(int i6) {
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    g(i7);
                }
            }
        }

        @Override // androidx.core.view.m1.g
        void e(int i6) {
            this.f7589a.getDecorView().setTag(356039078, Integer.valueOf(i6));
            if (i6 == 0) {
                k(6144);
                return;
            }
            if (i6 == 1) {
                k(4096);
                h(2048);
            } else {
                if (i6 != 2) {
                    return;
                }
                k(2048);
                h(4096);
            }
        }

        @Override // androidx.core.view.m1.g
        void f(int i6) {
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    j(i7);
                }
            }
        }

        protected void h(int i6) {
            View decorView = this.f7589a.getDecorView();
            decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
        }

        protected void i(int i6) {
            this.f7589a.addFlags(i6);
        }

        protected void k(int i6) {
            View decorView = this.f7589a.getDecorView();
            decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
        }

        protected void l(int i6) {
            this.f7589a.clearFlags(i6);
        }
    }

    private static class b extends a {
        b(Window window, k0 k0Var) {
            super(window, k0Var);
        }

        @Override // androidx.core.view.m1.g
        public boolean b() {
            return (this.f7589a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // androidx.core.view.m1.g
        public void d(boolean z6) {
            if (!z6) {
                k(8192);
                return;
            }
            l(67108864);
            i(Integer.MIN_VALUE);
            h(8192);
        }
    }

    private static class c extends b {
        c(Window window, k0 k0Var) {
            super(window, k0Var);
        }

        @Override // androidx.core.view.m1.g
        public void c(boolean z6) {
            if (!z6) {
                k(16);
                return;
            }
            l(134217728);
            i(Integer.MIN_VALUE);
            h(16);
        }
    }

    private static class e extends d {
        e(Window window, m1 m1Var, k0 k0Var) {
            super(window, m1Var, k0Var);
        }

        @Override // androidx.core.view.m1.d, androidx.core.view.m1.g
        void e(int i6) {
            this.f7592b.setSystemBarsBehavior(i6);
        }

        e(WindowInsetsController windowInsetsController, m1 m1Var, k0 k0Var) {
            super(windowInsetsController, m1Var, k0Var);
        }
    }

    private static class f extends e {
        f(Window window, m1 m1Var, k0 k0Var) {
            super(window, m1Var, k0Var);
        }

        @Override // androidx.core.view.m1.d, androidx.core.view.m1.g
        public boolean b() {
            return (this.f7592b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // androidx.core.view.m1.d, androidx.core.view.m1.g
        public void c(boolean z6) {
            this.f7592b.setSystemBarsAppearance(z6 ? 16 : 0, 16);
        }

        @Override // androidx.core.view.m1.d, androidx.core.view.m1.g
        public void d(boolean z6) {
            this.f7592b.setSystemBarsAppearance(z6 ? 8 : 0, 8);
        }

        f(WindowInsetsController windowInsetsController, m1 m1Var, k0 k0Var) {
            super(windowInsetsController, m1Var, k0Var);
        }
    }

    private static class g {
        g() {
        }

        void a(int i6) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        public void c(boolean z6) {
            throw null;
        }

        public void d(boolean z6) {
            throw null;
        }

        void e(int i6) {
            throw null;
        }

        void f(int i6) {
            throw null;
        }
    }

    @Deprecated
    private m1(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f7588a = new f(windowInsetsController, this, new k0(windowInsetsController));
        } else {
            this.f7588a = new d(windowInsetsController, this, new k0(windowInsetsController));
        }
    }

    @Deprecated
    public static m1 g(WindowInsetsController windowInsetsController) {
        return new m1(windowInsetsController);
    }

    public void a(int i6) {
        this.f7588a.a(i6);
    }

    public boolean b() {
        return this.f7588a.b();
    }

    public void c(boolean z6) {
        this.f7588a.c(z6);
    }

    public void d(boolean z6) {
        this.f7588a.d(z6);
    }

    public void e(int i6) {
        this.f7588a.e(i6);
    }

    public void f(int i6) {
        this.f7588a.f(i6);
    }

    private static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final m1 f7591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsetsController f7592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final k0 f7593c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.collection.l1<Object, WindowInsetsController.OnControllableInsetsChangedListener> f7594d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected Window f7595e;

        d(Window window, m1 m1Var, k0 k0Var) {
            this(window.getInsetsController(), m1Var, k0Var);
            this.f7595e = window;
        }

        private boolean g(int i6, int i7) {
            Window window = this.f7595e;
            if (window != null) {
                return (window.getDecorView().getSystemUiVisibility() & i6) != 0;
            }
            this.f7592b.setSystemBarsAppearance(0, 0);
            return (this.f7592b.getSystemBarsAppearance() & i7) != 0;
        }

        private void h(boolean z6, int i6, int i7) {
            if (this.f7595e != null) {
                if (z6) {
                    i(i6);
                    return;
                } else {
                    j(i6);
                    return;
                }
            }
            if (z6) {
                this.f7592b.setSystemBarsAppearance(i7, i7);
            } else {
                this.f7592b.setSystemBarsAppearance(0, i7);
            }
        }

        @Override // androidx.core.view.m1.g
        void a(int i6) {
            if ((i6 & 8) != 0) {
                this.f7593c.a();
            }
            this.f7592b.hide(i6 & (-9));
        }

        @Override // androidx.core.view.m1.g
        public boolean b() {
            return g(8192, 8);
        }

        @Override // androidx.core.view.m1.g
        public void c(boolean z6) {
            h(z6, 16, 16);
        }

        @Override // androidx.core.view.m1.g
        public void d(boolean z6) {
            h(z6, 8192, 8);
        }

        @Override // androidx.core.view.m1.g
        void e(int i6) {
            Window window = this.f7595e;
            if (window == null) {
                this.f7592b.setSystemBarsBehavior(i6);
                return;
            }
            window.getDecorView().setTag(356039078, Integer.valueOf(i6));
            if (i6 == 0) {
                j(6144);
                return;
            }
            if (i6 == 1) {
                j(4096);
                i(2048);
            } else {
                if (i6 != 2) {
                    return;
                }
                j(2048);
                i(4096);
            }
        }

        @Override // androidx.core.view.m1.g
        void f(int i6) {
            if ((i6 & 8) != 0) {
                this.f7593c.b();
            }
            this.f7592b.show(i6 & (-9));
        }

        protected void i(int i6) {
            View decorView = this.f7595e.getDecorView();
            decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
        }

        protected void j(int i6) {
            View decorView = this.f7595e.getDecorView();
            decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, m1 m1Var, k0 k0Var) {
            this.f7594d = new androidx.collection.l1<>();
            this.f7592b = windowInsetsController;
            this.f7591a = m1Var;
            this.f7593c = k0Var;
        }
    }

    public m1(Window window, View view) {
        k0 k0Var = new k0(view);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 35) {
            this.f7588a = new f(window, this, k0Var);
        } else if (i6 >= 30) {
            this.f7588a = new d(window, this, k0Var);
        } else {
            this.f7588a = new c(window, k0Var);
        }
    }
}
