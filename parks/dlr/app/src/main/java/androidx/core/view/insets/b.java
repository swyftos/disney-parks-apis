package androidx.core.view.insets;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Interpolator f7387l = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Interpolator f7388m = new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Interpolator f7389n = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Interpolator f7390o = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f7392b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m4.e f7393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m4.e f7394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f7396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f7397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f7398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f7399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ValueAnimator f7400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ValueAnimator f7401k;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7402a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7403b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m4.e f7404c = m4.e.f19366e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7405d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Drawable f7406e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f7407f = 0.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f7408g = 0.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f7409h = 1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private InterfaceC0094a f7410i;

        /* JADX INFO: renamed from: androidx.core.view.insets.b$a$a, reason: collision with other inner class name */
        interface InterfaceC0094a {
            default void a(Drawable drawable) {
            }

            default void b(m4.e eVar) {
            }

            default void c(int i6) {
            }

            default void d(boolean z5) {
            }

            default void e(float f6) {
            }

            default void f(int i6) {
            }

            default void g(float f6) {
            }

            default void h(float f6) {
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void A(int i6) {
            if (this.f7402a != i6) {
                this.f7402a = i6;
                InterfaceC0094a interfaceC0094a = this.f7410i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.f(i6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f6) {
            if (this.f7409h != f6) {
                this.f7409h = f6;
                InterfaceC0094a interfaceC0094a = this.f7410i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.e(f6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(Drawable drawable) {
            this.f7406e = drawable;
            InterfaceC0094a interfaceC0094a = this.f7410i;
            if (interfaceC0094a != null) {
                interfaceC0094a.a(drawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v(int i6) {
            if (this.f7403b != i6) {
                this.f7403b = i6;
                InterfaceC0094a interfaceC0094a = this.f7410i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.c(i6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(m4.e eVar) {
            if (this.f7404c.equals(eVar)) {
                return;
            }
            this.f7404c = eVar;
            InterfaceC0094a interfaceC0094a = this.f7410i;
            if (interfaceC0094a != null) {
                interfaceC0094a.b(eVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x(float f6) {
            if (this.f7407f != f6) {
                this.f7407f = f6;
                InterfaceC0094a interfaceC0094a = this.f7410i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.g(f6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(float f6) {
            if (this.f7408g != f6) {
                this.f7408g = f6;
                InterfaceC0094a interfaceC0094a = this.f7410i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.h(f6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z(boolean z5) {
            if (this.f7405d != z5) {
                this.f7405d = z5;
                InterfaceC0094a interfaceC0094a = this.f7410i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.d(z5);
                }
            }
        }

        float k() {
            return this.f7409h;
        }

        Drawable l() {
            return this.f7406e;
        }

        int m() {
            return this.f7403b;
        }

        m4.e n() {
            return this.f7404c;
        }

        float o() {
            return this.f7407f;
        }

        float p() {
            return this.f7408g;
        }

        int q() {
            return this.f7402a;
        }

        boolean r() {
            return this.f7405d;
        }

        void t(InterfaceC0094a interfaceC0094a) {
            if (this.f7410i != null && interfaceC0094a != null) {
                throw new IllegalStateException("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
            }
            this.f7410i = interfaceC0094a;
        }
    }

    public b(int i6) {
        m4.e eVar = m4.e.f19366e;
        this.f7393c = eVar;
        this.f7394d = eVar;
        this.f7395e = 1.0f;
        this.f7396f = 1.0f;
        this.f7397g = 1.0f;
        this.f7398h = 1.0f;
        this.f7399i = null;
        this.f7400j = null;
        this.f7401k = null;
        if (i6 == 1 || i6 == 2 || i6 == 4 || i6 == 8) {
            this.f7391a = i6;
            return;
        }
        throw new IllegalArgumentException("Unexpected side: " + i6);
    }

    private void m() {
        this.f7392b.s(this.f7395e * this.f7396f);
    }

    private void n() {
        float f6 = this.f7398h * this.f7397g;
        int i6 = this.f7391a;
        if (i6 == 1) {
            a aVar = this.f7392b;
            aVar.x((-(1.0f - f6)) * aVar.f7402a);
            return;
        }
        if (i6 == 2) {
            a aVar2 = this.f7392b;
            aVar2.y((-(1.0f - f6)) * aVar2.f7403b);
        } else if (i6 == 4) {
            a aVar3 = this.f7392b;
            aVar3.x((1.0f - f6) * aVar3.f7402a);
        } else {
            if (i6 != 8) {
                return;
            }
            a aVar4 = this.f7392b;
            aVar4.y((1.0f - f6) * aVar4.f7403b);
        }
    }

    void a(int i6) {
    }

    m4.e b(m4.e eVar, m4.e eVar2, m4.e eVar3) {
        this.f7393c = eVar;
        this.f7394d = eVar2;
        this.f7392b.w(eVar3);
        return o();
    }

    a c() {
        return this.f7392b;
    }

    Object d() {
        return this.f7399i;
    }

    public int e() {
        return this.f7391a;
    }

    int f(int i6) {
        return i6;
    }

    boolean g() {
        return false;
    }

    void h(Object obj) {
        this.f7399i = obj;
    }

    void i(Drawable drawable) {
        this.f7392b.u(drawable);
    }

    void j(float f6) {
        this.f7395e = f6;
        m();
    }

    void k(float f6) {
        this.f7397g = f6;
        n();
    }

    void l(boolean z5) {
        this.f7392b.z(z5);
    }

    m4.e o() {
        int i6;
        m4.e eVarC = m4.e.f19366e;
        int i7 = this.f7391a;
        if (i7 == 1) {
            i6 = this.f7393c.f19367a;
            this.f7392b.A(f(this.f7394d.f19367a));
            if (g()) {
                eVarC = m4.e.c(f(i6), 0, 0, 0);
            }
        } else if (i7 == 2) {
            i6 = this.f7393c.f19368b;
            this.f7392b.v(f(this.f7394d.f19368b));
            if (g()) {
                eVarC = m4.e.c(0, f(i6), 0, 0);
            }
        } else if (i7 == 4) {
            i6 = this.f7393c.f19369c;
            this.f7392b.A(f(this.f7394d.f19369c));
            if (g()) {
                eVarC = m4.e.c(0, 0, f(i6), 0);
            }
        } else if (i7 != 8) {
            i6 = 0;
        } else {
            i6 = this.f7393c.f19370d;
            this.f7392b.v(f(this.f7394d.f19370d));
            if (g()) {
                eVarC = m4.e.c(0, 0, 0, f(i6));
            }
        }
        l(i6 > 0);
        j(i6 > 0 ? 1.0f : 0.0f);
        k(i6 > 0 ? 1.0f : 0.0f);
        return eVarC;
    }
}
