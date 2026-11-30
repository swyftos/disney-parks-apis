package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f7478a;

    private static class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Window f7479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l0 f7480b;

        a(Window window, l0 l0Var) {
            this.f7479a = window;
            this.f7480b = l0Var;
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
                this.f7480b.a();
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
                this.f7480b.b();
            }
        }

        @Override // androidx.core.view.n1.g
        void a(int i6) {
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    g(i7);
                }
            }
        }

        @Override // androidx.core.view.n1.g
        void e(int i6) {
            this.f7479a.getDecorView().setTag(356039078, Integer.valueOf(i6));
            if (i6 == 0) {
                k(6144);
                return;
            }
            if (i6 == 1) {
                k(NotificationCompat.FLAG_BUBBLE);
                h(2048);
            } else {
                if (i6 != 2) {
                    return;
                }
                k(2048);
                h(NotificationCompat.FLAG_BUBBLE);
            }
        }

        @Override // androidx.core.view.n1.g
        void f(int i6) {
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    j(i7);
                }
            }
        }

        protected void h(int i6) {
            View decorView = this.f7479a.getDecorView();
            decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
        }

        protected void i(int i6) {
            this.f7479a.addFlags(i6);
        }

        protected void k(int i6) {
            View decorView = this.f7479a.getDecorView();
            decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
        }

        protected void l(int i6) {
            this.f7479a.clearFlags(i6);
        }
    }

    private static class b extends a {
        b(Window window, l0 l0Var) {
            super(window, l0Var);
        }

        @Override // androidx.core.view.n1.g
        public boolean b() {
            return (this.f7479a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // androidx.core.view.n1.g
        public void d(boolean z5) {
            if (!z5) {
                k(8192);
                return;
            }
            l(67108864);
            i(androidx.customview.widget.a.INVALID_ID);
            h(8192);
        }
    }

    private static class c extends b {
        c(Window window, l0 l0Var) {
            super(window, l0Var);
        }

        @Override // androidx.core.view.n1.g
        public void c(boolean z5) {
            if (!z5) {
                k(16);
                return;
            }
            l(134217728);
            i(androidx.customview.widget.a.INVALID_ID);
            h(16);
        }
    }

    private static class e extends d {
        e(Window window, n1 n1Var, l0 l0Var) {
            super(window, n1Var, l0Var);
        }

        @Override // androidx.core.view.n1.d, androidx.core.view.n1.g
        void e(int i6) {
            this.f7482b.setSystemBarsBehavior(i6);
        }

        e(WindowInsetsController windowInsetsController, n1 n1Var, l0 l0Var) {
            super(windowInsetsController, n1Var, l0Var);
        }
    }

    private static class f extends e {
        f(Window window, n1 n1Var, l0 l0Var) {
            super(window, n1Var, l0Var);
        }

        @Override // androidx.core.view.n1.d, androidx.core.view.n1.g
        public boolean b() {
            return (this.f7482b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // androidx.core.view.n1.d, androidx.core.view.n1.g
        public void c(boolean z5) {
            this.f7482b.setSystemBarsAppearance(z5 ? 16 : 0, 16);
        }

        @Override // androidx.core.view.n1.d, androidx.core.view.n1.g
        public void d(boolean z5) {
            this.f7482b.setSystemBarsAppearance(z5 ? 8 : 0, 8);
        }

        f(WindowInsetsController windowInsetsController, n1 n1Var, l0 l0Var) {
            super(windowInsetsController, n1Var, l0Var);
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

        public void c(boolean z5) {
            throw null;
        }

        public void d(boolean z5) {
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
    private n1(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f7478a = new f(windowInsetsController, this, new l0(windowInsetsController));
        } else {
            this.f7478a = new d(windowInsetsController, this, new l0(windowInsetsController));
        }
    }

    @Deprecated
    public static n1 g(WindowInsetsController windowInsetsController) {
        return new n1(windowInsetsController);
    }

    public void a(int i6) {
        this.f7478a.a(i6);
    }

    public boolean b() {
        return this.f7478a.b();
    }

    public void c(boolean z5) {
        this.f7478a.c(z5);
    }

    public void d(boolean z5) {
        this.f7478a.d(z5);
    }

    public void e(int i6) {
        this.f7478a.e(i6);
    }

    public void f(int i6) {
        this.f7478a.f(i6);
    }

    private static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n1 f7481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsetsController f7482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final l0 f7483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.collection.l1<Object, WindowInsetsController.OnControllableInsetsChangedListener> f7484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected Window f7485e;

        d(Window window, n1 n1Var, l0 l0Var) {
            this(window.getInsetsController(), n1Var, l0Var);
            this.f7485e = window;
        }

        private boolean g(int i6, int i7) {
            Window window = this.f7485e;
            if (window != null) {
                return (window.getDecorView().getSystemUiVisibility() & i6) != 0;
            }
            this.f7482b.setSystemBarsAppearance(0, 0);
            return (this.f7482b.getSystemBarsAppearance() & i7) != 0;
        }

        private void h(boolean z5, int i6, int i7) {
            if (this.f7485e != null) {
                if (z5) {
                    i(i6);
                    return;
                } else {
                    j(i6);
                    return;
                }
            }
            if (z5) {
                this.f7482b.setSystemBarsAppearance(i7, i7);
            } else {
                this.f7482b.setSystemBarsAppearance(0, i7);
            }
        }

        @Override // androidx.core.view.n1.g
        void a(int i6) {
            if ((i6 & 8) != 0) {
                this.f7483c.a();
            }
            this.f7482b.hide(i6 & (-9));
        }

        @Override // androidx.core.view.n1.g
        public boolean b() {
            return g(8192, 8);
        }

        @Override // androidx.core.view.n1.g
        public void c(boolean z5) {
            h(z5, 16, 16);
        }

        @Override // androidx.core.view.n1.g
        public void d(boolean z5) {
            h(z5, 8192, 8);
        }

        @Override // androidx.core.view.n1.g
        void e(int i6) {
            Window window = this.f7485e;
            if (window == null) {
                this.f7482b.setSystemBarsBehavior(i6);
                return;
            }
            window.getDecorView().setTag(356039078, Integer.valueOf(i6));
            if (i6 == 0) {
                j(6144);
                return;
            }
            if (i6 == 1) {
                j(NotificationCompat.FLAG_BUBBLE);
                i(2048);
            } else {
                if (i6 != 2) {
                    return;
                }
                j(2048);
                i(NotificationCompat.FLAG_BUBBLE);
            }
        }

        @Override // androidx.core.view.n1.g
        void f(int i6) {
            if ((i6 & 8) != 0) {
                this.f7483c.b();
            }
            this.f7482b.show(i6 & (-9));
        }

        protected void i(int i6) {
            View decorView = this.f7485e.getDecorView();
            decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
        }

        protected void j(int i6) {
            View decorView = this.f7485e.getDecorView();
            decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, n1 n1Var, l0 l0Var) {
            this.f7484d = new androidx.collection.l1<>();
            this.f7482b = windowInsetsController;
            this.f7481a = n1Var;
            this.f7483c = l0Var;
        }
    }

    public n1(Window window, View view) {
        l0 l0Var = new l0(view);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 35) {
            this.f7478a = new f(window, this, l0Var);
        } else if (i6 >= 30) {
            this.f7478a = new d(window, this, l0Var);
        } else {
            this.f7478a = new c(window, l0Var);
        }
    }
}
