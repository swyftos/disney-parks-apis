package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p159m0.Q;
import p172n0.h;
import p172n0.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p249t0.c f30530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f30531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f30532c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f30534e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f30533d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f30535f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f30536g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f30537h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f30538i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p249t0.c.AbstractC0493c f30539j = new a();

    class a extends p249t0.c.AbstractC0493c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f30540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f30541b = -1;

        a() {
        }

        private boolean n(View view, float f10) {
            if (f10 == 0.0f) {
                return Math.abs(view.getLeft() - this.f30540a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f30536g);
            }
            boolean z10 = Q.y(view) == 1;
            int i10 = SwipeDismissBehavior.this.f30535f;
            if (i10 == 2) {
                return true;
            }
            if (i10 == 0) {
                if (z10) {
                    return f10 < 0.0f;
                }
                return f10 > 0.0f;
            }
            if (i10 == 1) {
                if (z10) {
                    return f10 > 0.0f;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // p249t0.c.AbstractC0493c
        public int a(View view, int i10, int i11) {
            int width;
            int width2;
            int width3;
            boolean z10 = Q.y(view) == 1;
            int i12 = SwipeDismissBehavior.this.f30535f;
            if (i12 == 0) {
                if (z10) {
                    width = this.f30540a - view.getWidth();
                    width2 = this.f30540a;
                } else {
                    width = this.f30540a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 != 1) {
                width = this.f30540a - view.getWidth();
                width2 = this.f30540a + view.getWidth();
            } else if (z10) {
                width = this.f30540a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f30540a - view.getWidth();
                width2 = this.f30540a;
            }
            return SwipeDismissBehavior.G(width, i10, width2);
        }

        @Override // p249t0.c.AbstractC0493c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p249t0.c.AbstractC0493c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // p249t0.c.AbstractC0493c
        public void i(View view, int i10) {
            this.f30541b = i10;
            this.f30540a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // p249t0.c.AbstractC0493c
        public void j(int i10) {
            c cVar = SwipeDismissBehavior.this.f30531b;
            if (cVar != null) {
                cVar.b(i10);
            }
        }

        @Override // p249t0.c.AbstractC0493c
        public void k(View view, int i10, int i11, int i12, int i13) {
            float width = this.f30540a + (view.getWidth() * SwipeDismissBehavior.this.f30537h);
            float width2 = this.f30540a + (view.getWidth() * SwipeDismissBehavior.this.f30538i);
            float f10 = i10;
            if (f10 <= width) {
                view.setAlpha(1.0f);
            } else if (f10 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.F(0.0f, 1.0f - SwipeDismissBehavior.I(width, width2, f10), 1.0f));
            }
        }

        @Override // p249t0.c.AbstractC0493c
        public void l(View view, float f10, float f11) {
            int i10;
            boolean z10;
            c cVar;
            this.f30541b = -1;
            int width = view.getWidth();
            if (n(view, f10)) {
                int left = view.getLeft();
                int i11 = this.f30540a;
                i10 = left < i11 ? i11 - width : i11 + width;
                z10 = true;
            } else {
                i10 = this.f30540a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.f30530a.F(i10, view.getTop())) {
                Q.c0(view, new d(view, z10));
            } else {
                if (!z10 || (cVar = SwipeDismissBehavior.this.f30531b) == null) {
                    return;
                }
                cVar.a(view);
            }
        }

        @Override // p249t0.c.AbstractC0493c
        public boolean m(View view, int i10) {
            int i11 = this.f30541b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.E(view);
        }
    }

    class b implements k {
        b() {
        }

        @Override // p172n0.k
        public boolean a(View view, k.a aVar) {
            if (!SwipeDismissBehavior.this.E(view)) {
                return false;
            }
            boolean z10 = Q.y(view) == 1;
            int i10 = SwipeDismissBehavior.this.f30535f;
            Q.U(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f30531b;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    public interface c {
        void a(View view);

        void b(int i10);
    }

    private class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f30544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f30545b;

        d(View view, boolean z10) {
            this.f30544a = view;
            this.f30545b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            p249t0.c cVar2 = SwipeDismissBehavior.this.f30530a;
            if (cVar2 != null && cVar2.k(true)) {
                Q.c0(this.f30544a, this);
            } else {
                if (!this.f30545b || (cVar = SwipeDismissBehavior.this.f30531b) == null) {
                    return;
                }
                cVar.a(this.f30544a);
            }
        }
    }

    static float F(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    static int G(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    private void H(ViewGroup viewGroup) {
        if (this.f30530a == null) {
            this.f30530a = this.f30534e ? p249t0.c.l(viewGroup, this.f30533d, this.f30539j) : p249t0.c.m(viewGroup, this.f30539j);
        }
    }

    static float I(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    private void N(View view) {
        Q.e0(view, 1048576);
        if (E(view)) {
            Q.g0(view, h.a.f48719y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        p249t0.c cVar = this.f30530a;
        if (cVar == null) {
            return false;
        }
        cVar.z(motionEvent);
        return true;
    }

    public boolean E(View view) {
        return true;
    }

    public void J(float f10) {
        this.f30538i = F(0.0f, f10, 1.0f);
    }

    public void K(c cVar) {
        this.f30531b = cVar;
    }

    public void L(float f10) {
        this.f30537h = F(0.0f, f10, 1.0f);
    }

    public void M(int i10) {
        this.f30535f = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean zD = this.f30532c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zD = coordinatorLayout.D(v10, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f30532c = zD;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f30532c = false;
        }
        if (!zD) {
            return false;
        }
        H(coordinatorLayout);
        return this.f30530a.G(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        boolean zL = super.l(coordinatorLayout, v10, i10);
        if (Q.w(v10) == 0) {
            Q.v0(v10, 1);
            N(v10);
        }
        return zL;
    }
}
