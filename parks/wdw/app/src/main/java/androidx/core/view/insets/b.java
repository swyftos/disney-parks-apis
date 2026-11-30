package androidx.core.view.insets;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Interpolator f7204l = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Interpolator f7205m = new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Interpolator f7206n = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Interpolator f7207o = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f7209b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m4.e f7210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m4.e f7211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f7213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f7214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f7215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f7216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ValueAnimator f7217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ValueAnimator f7218k;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7219a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7220b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m4.e f7221c = m4.e.f18720e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7222d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Drawable f7223e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f7224f = 0.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f7225g = 0.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f7226h = 1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private InterfaceC0094a f7227i;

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
            if (this.f7219a != i6) {
                this.f7219a = i6;
                InterfaceC0094a interfaceC0094a = this.f7227i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.f(i6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f6) {
            if (this.f7226h != f6) {
                this.f7226h = f6;
                InterfaceC0094a interfaceC0094a = this.f7227i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.e(f6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(Drawable drawable) {
            this.f7223e = drawable;
            InterfaceC0094a interfaceC0094a = this.f7227i;
            if (interfaceC0094a != null) {
                interfaceC0094a.a(drawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v(int i6) {
            if (this.f7220b != i6) {
                this.f7220b = i6;
                InterfaceC0094a interfaceC0094a = this.f7227i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.c(i6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(m4.e eVar) {
            if (this.f7221c.equals(eVar)) {
                return;
            }
            this.f7221c = eVar;
            InterfaceC0094a interfaceC0094a = this.f7227i;
            if (interfaceC0094a != null) {
                interfaceC0094a.b(eVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x(float f6) {
            if (this.f7224f != f6) {
                this.f7224f = f6;
                InterfaceC0094a interfaceC0094a = this.f7227i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.g(f6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(float f6) {
            if (this.f7225g != f6) {
                this.f7225g = f6;
                InterfaceC0094a interfaceC0094a = this.f7227i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.h(f6);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z(boolean z5) {
            if (this.f7222d != z5) {
                this.f7222d = z5;
                InterfaceC0094a interfaceC0094a = this.f7227i;
                if (interfaceC0094a != null) {
                    interfaceC0094a.d(z5);
                }
            }
        }

        float k() {
            return this.f7226h;
        }

        Drawable l() {
            return this.f7223e;
        }

        int m() {
            return this.f7220b;
        }

        m4.e n() {
            return this.f7221c;
        }

        float o() {
            return this.f7224f;
        }

        float p() {
            return this.f7225g;
        }

        int q() {
            return this.f7219a;
        }

        boolean r() {
            return this.f7222d;
        }

        void t(InterfaceC0094a interfaceC0094a) {
            if (this.f7227i != null && interfaceC0094a != null) {
                throw new IllegalStateException("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
            }
            this.f7227i = interfaceC0094a;
        }
    }

    public b(int i6) {
        m4.e eVar = m4.e.f18720e;
        this.f7210c = eVar;
        this.f7211d = eVar;
        this.f7212e = 1.0f;
        this.f7213f = 1.0f;
        this.f7214g = 1.0f;
        this.f7215h = 1.0f;
        this.f7216i = null;
        this.f7217j = null;
        this.f7218k = null;
        if (i6 == 1 || i6 == 2 || i6 == 4 || i6 == 8) {
            this.f7208a = i6;
            return;
        }
        throw new IllegalArgumentException("Unexpected side: " + i6);
    }

    private void m() {
        this.f7209b.s(this.f7212e * this.f7213f);
    }

    private void n() {
        float f6 = this.f7215h * this.f7214g;
        int i6 = this.f7208a;
        if (i6 == 1) {
            a aVar = this.f7209b;
            aVar.x((-(1.0f - f6)) * aVar.f7219a);
            return;
        }
        if (i6 == 2) {
            a aVar2 = this.f7209b;
            aVar2.y((-(1.0f - f6)) * aVar2.f7220b);
        } else if (i6 == 4) {
            a aVar3 = this.f7209b;
            aVar3.x((1.0f - f6) * aVar3.f7219a);
        } else {
            if (i6 != 8) {
                return;
            }
            a aVar4 = this.f7209b;
            aVar4.y((1.0f - f6) * aVar4.f7220b);
        }
    }

    void a(int i6) {
    }

    m4.e b(m4.e eVar, m4.e eVar2, m4.e eVar3) {
        this.f7210c = eVar;
        this.f7211d = eVar2;
        this.f7209b.w(eVar3);
        return o();
    }

    a c() {
        return this.f7209b;
    }

    Object d() {
        return this.f7216i;
    }

    public int e() {
        return this.f7208a;
    }

    int f(int i6) {
        return i6;
    }

    boolean g() {
        return false;
    }

    void h(Object obj) {
        this.f7216i = obj;
    }

    void i(Drawable drawable) {
        this.f7209b.u(drawable);
    }

    void j(float f6) {
        this.f7212e = f6;
        m();
    }

    void k(float f6) {
        this.f7214g = f6;
        n();
    }

    void l(boolean z5) {
        this.f7209b.z(z5);
    }

    m4.e o() {
        int i6;
        m4.e eVarC = m4.e.f18720e;
        int i7 = this.f7208a;
        if (i7 == 1) {
            i6 = this.f7210c.f18721a;
            this.f7209b.A(f(this.f7211d.f18721a));
            if (g()) {
                eVarC = m4.e.c(f(i6), 0, 0, 0);
            }
        } else if (i7 == 2) {
            i6 = this.f7210c.f18722b;
            this.f7209b.v(f(this.f7211d.f18722b));
            if (g()) {
                eVarC = m4.e.c(0, f(i6), 0, 0);
            }
        } else if (i7 == 4) {
            i6 = this.f7210c.f18723c;
            this.f7209b.A(f(this.f7211d.f18723c));
            if (g()) {
                eVarC = m4.e.c(0, 0, f(i6), 0);
            }
        } else if (i7 != 8) {
            i6 = 0;
        } else {
            i6 = this.f7210c.f18724d;
            this.f7209b.v(f(this.f7211d.f18724d));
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
