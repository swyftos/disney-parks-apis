package androidx.core.view.insets;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Interpolator f7501l = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Interpolator f7502m = new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Interpolator f7503n = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Interpolator f7504o = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f7506b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i4.e f7507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i4.e f7508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f7510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f7511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f7512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f7513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ValueAnimator f7514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ValueAnimator f7515k;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7516a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7517b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private i4.e f7518c = i4.e.f17352e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7519d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Drawable f7520e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f7521f = 0.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f7522g = 0.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f7523h = 1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private InterfaceC0100a f7524i;

        /* JADX INFO: renamed from: androidx.core.view.insets.b$a$a, reason: collision with other inner class name */
        interface InterfaceC0100a {
            default void a(Drawable drawable) {
            }

            default void b(i4.e eVar) {
            }

            default void c(int i6) {
            }

            default void d(boolean z6) {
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
            if (this.f7516a != i6) {
                this.f7516a = i6;
                InterfaceC0100a interfaceC0100a = this.f7524i;
                if (interfaceC0100a != null) {
                    interfaceC0100a.f(i6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f6) {
            if (this.f7523h != f6) {
                this.f7523h = f6;
                InterfaceC0100a interfaceC0100a = this.f7524i;
                if (interfaceC0100a != null) {
                    interfaceC0100a.e(f6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(Drawable drawable) {
            this.f7520e = drawable;
            InterfaceC0100a interfaceC0100a = this.f7524i;
            if (interfaceC0100a != null) {
                interfaceC0100a.a(drawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v(int i6) {
            if (this.f7517b != i6) {
                this.f7517b = i6;
                InterfaceC0100a interfaceC0100a = this.f7524i;
                if (interfaceC0100a != null) {
                    interfaceC0100a.c(i6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(i4.e eVar) {
            if (this.f7518c.equals(eVar)) {
                return;
            }
            this.f7518c = eVar;
            InterfaceC0100a interfaceC0100a = this.f7524i;
            if (interfaceC0100a != null) {
                interfaceC0100a.b(eVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x(float f6) {
            if (this.f7521f != f6) {
                this.f7521f = f6;
                InterfaceC0100a interfaceC0100a = this.f7524i;
                if (interfaceC0100a != null) {
                    interfaceC0100a.g(f6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(float f6) {
            if (this.f7522g != f6) {
                this.f7522g = f6;
                InterfaceC0100a interfaceC0100a = this.f7524i;
                if (interfaceC0100a != null) {
                    interfaceC0100a.h(f6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z(boolean z6) {
            if (this.f7519d != z6) {
                this.f7519d = z6;
                InterfaceC0100a interfaceC0100a = this.f7524i;
                if (interfaceC0100a != null) {
                    interfaceC0100a.d(z6);
                }
            }
        }

        float k() {
            return this.f7523h;
        }

        Drawable l() {
            return this.f7520e;
        }

        int m() {
            return this.f7517b;
        }

        i4.e n() {
            return this.f7518c;
        }

        float o() {
            return this.f7521f;
        }

        float p() {
            return this.f7522g;
        }

        int q() {
            return this.f7516a;
        }

        boolean r() {
            return this.f7519d;
        }

        void t(InterfaceC0100a interfaceC0100a) {
            if (this.f7524i != null && interfaceC0100a != null) {
                throw new IllegalStateException("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
            }
            this.f7524i = interfaceC0100a;
        }
    }

    public b(int i6) {
        i4.e eVar = i4.e.f17352e;
        this.f7507c = eVar;
        this.f7508d = eVar;
        this.f7509e = 1.0f;
        this.f7510f = 1.0f;
        this.f7511g = 1.0f;
        this.f7512h = 1.0f;
        this.f7513i = null;
        this.f7514j = null;
        this.f7515k = null;
        if (i6 == 1 || i6 == 2 || i6 == 4 || i6 == 8) {
            this.f7505a = i6;
            return;
        }
        throw new IllegalArgumentException("Unexpected side: " + i6);
    }

    private void m() {
        this.f7506b.s(this.f7509e * this.f7510f);
    }

    private void n() {
        float f6 = this.f7512h * this.f7511g;
        int i6 = this.f7505a;
        if (i6 == 1) {
            a aVar = this.f7506b;
            aVar.x((-(1.0f - f6)) * aVar.f7516a);
            return;
        }
        if (i6 == 2) {
            a aVar2 = this.f7506b;
            aVar2.y((-(1.0f - f6)) * aVar2.f7517b);
        } else if (i6 == 4) {
            a aVar3 = this.f7506b;
            aVar3.x((1.0f - f6) * aVar3.f7516a);
        } else {
            if (i6 != 8) {
                return;
            }
            a aVar4 = this.f7506b;
            aVar4.y((1.0f - f6) * aVar4.f7517b);
        }
    }

    void a(int i6) {
    }

    i4.e b(i4.e eVar, i4.e eVar2, i4.e eVar3) {
        this.f7507c = eVar;
        this.f7508d = eVar2;
        this.f7506b.w(eVar3);
        return o();
    }

    a c() {
        return this.f7506b;
    }

    Object d() {
        return this.f7513i;
    }

    public int e() {
        return this.f7505a;
    }

    int f(int i6) {
        return i6;
    }

    boolean g() {
        return false;
    }

    void h(Object obj) {
        this.f7513i = obj;
    }

    void i(Drawable drawable) {
        this.f7506b.u(drawable);
    }

    void j(float f6) {
        this.f7509e = f6;
        m();
    }

    void k(float f6) {
        this.f7511g = f6;
        n();
    }

    void l(boolean z6) {
        this.f7506b.z(z6);
    }

    i4.e o() {
        int i6;
        i4.e eVarC = i4.e.f17352e;
        int i7 = this.f7505a;
        if (i7 == 1) {
            i6 = this.f7507c.f17353a;
            this.f7506b.A(f(this.f7508d.f17353a));
            if (g()) {
                eVarC = i4.e.c(f(i6), 0, 0, 0);
            }
        } else if (i7 == 2) {
            i6 = this.f7507c.f17354b;
            this.f7506b.v(f(this.f7508d.f17354b));
            if (g()) {
                eVarC = i4.e.c(0, f(i6), 0, 0);
            }
        } else if (i7 == 4) {
            i6 = this.f7507c.f17355c;
            this.f7506b.A(f(this.f7508d.f17355c));
            if (g()) {
                eVarC = i4.e.c(0, 0, f(i6), 0);
            }
        } else if (i7 != 8) {
            i6 = 0;
        } else {
            i6 = this.f7507c.f17356d;
            this.f7506b.v(f(this.f7508d.f17356d));
            if (g()) {
                eVarC = i4.e.c(0, 0, 0, f(i6));
            }
        }
        l(i6 > 0);
        j(i6 > 0 ? 1.0f : 0.0f);
        k(i6 > 0 ? 1.0f : 0.0f);
        return eVarC;
    }
}
