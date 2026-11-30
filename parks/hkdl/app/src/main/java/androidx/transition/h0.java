package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class h0 extends k {
    private static final String[] Q = {"android:visibility:visibility", "android:visibility:parent"};
    private int P = 3;

    private static class a extends AnimatorListenerAdapter implements k.h {
        private final View a;
        private final int b;
        private final ViewGroup c;
        private final boolean d;
        private boolean e;
        boolean f = false;

        a(View view, int i, boolean z) {
            this.a = view;
            this.b = i;
            this.c = (ViewGroup) view.getParent();
            this.d = z;
            c(true);
        }

        private void b() {
            if (!this.f) {
                b0.f(this.a, this.b);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            c(false);
        }

        private void c(boolean z) {
            ViewGroup viewGroup;
            if (!this.d || this.e == z || (viewGroup = this.c) == null) {
                return;
            }
            this.e = z;
            a0.a(viewGroup, z);
        }

        @Override // androidx.transition.k.h
        public void a(k kVar) {
            c(true);
            if (this.f) {
                return;
            }
            b0.f(this.a, 0);
        }

        @Override // androidx.transition.k.h
        public void e(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void f(k kVar) {
            c(false);
            if (this.f) {
                return;
            }
            b0.f(this.a, this.b);
        }

        @Override // androidx.transition.k.h
        public void i(k kVar) {
            kVar.h0(this);
        }

        @Override // androidx.transition.k.h
        public void k(k kVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            if (z) {
                return;
            }
            b();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z) {
            if (z) {
                b0.f(this.a, 0);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }
    }

    private class b extends AnimatorListenerAdapter implements k.h {
        private final ViewGroup a;
        private final View b;
        private final View c;
        private boolean d = true;

        b(ViewGroup viewGroup, View view, View view2) {
            this.a = viewGroup;
            this.b = view;
            this.c = view2;
        }

        private void b() {
            this.c.setTag(h.a, null);
            this.a.getOverlay().remove(this.b);
            this.d = false;
        }

        @Override // androidx.transition.k.h
        public void a(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void e(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void f(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void i(k kVar) {
            kVar.h0(this);
        }

        @Override // androidx.transition.k.h
        public void k(k kVar) {
            if (this.d) {
                b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.a.getOverlay().remove(this.b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.b.getParent() == null) {
                this.a.getOverlay().add(this.b);
            } else {
                h0.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z) {
            if (z) {
                this.c.setTag(h.a, this.b);
                this.a.getOverlay().add(this.b);
                this.d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            if (z) {
                return;
            }
            b();
        }
    }

    private static class c {
        boolean a;
        boolean b;
        int c;
        int d;
        ViewGroup e;
        ViewGroup f;

        c() {
        }
    }

    private void x0(x xVar) {
        xVar.a.put("android:visibility:visibility", Integer.valueOf(xVar.b.getVisibility()));
        xVar.a.put("android:visibility:parent", xVar.b.getParent());
        int[] iArr = new int[2];
        xVar.b.getLocationOnScreen(iArr);
        xVar.a.put("android:visibility:screenLocation", iArr);
    }

    private c y0(x xVar, x xVar2) {
        c cVar = new c();
        cVar.a = false;
        cVar.b = false;
        if (xVar == null || !xVar.a.containsKey("android:visibility:visibility")) {
            cVar.c = -1;
            cVar.e = null;
        } else {
            cVar.c = ((Integer) xVar.a.get("android:visibility:visibility")).intValue();
            cVar.e = (ViewGroup) xVar.a.get("android:visibility:parent");
        }
        if (xVar2 == null || !xVar2.a.containsKey("android:visibility:visibility")) {
            cVar.d = -1;
            cVar.f = null;
        } else {
            cVar.d = ((Integer) xVar2.a.get("android:visibility:visibility")).intValue();
            cVar.f = (ViewGroup) xVar2.a.get("android:visibility:parent");
        }
        if (xVar != null && xVar2 != null) {
            int i = cVar.c;
            int i2 = cVar.d;
            if (i != i2 || cVar.e != cVar.f) {
                if (i != i2) {
                    if (i == 0) {
                        cVar.b = false;
                        cVar.a = true;
                        return cVar;
                    }
                    if (i2 == 0) {
                        cVar.b = true;
                        cVar.a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f == null) {
                        cVar.b = false;
                        cVar.a = true;
                        return cVar;
                    }
                    if (cVar.e == null) {
                        cVar.b = true;
                        cVar.a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (xVar == null && cVar.d == 0) {
                cVar.b = true;
                cVar.a = true;
                return cVar;
            }
            if (xVar2 == null && cVar.c == 0) {
                cVar.b = false;
                cVar.a = true;
            }
        }
        return cVar;
    }

    public Animator A0(ViewGroup viewGroup, x xVar, int i, x xVar2, int i2) {
        if ((this.P & 1) != 1 || xVar2 == null) {
            return null;
        }
        if (xVar == null) {
            View view = (View) xVar2.b.getParent();
            if (y0(y(view, false), O(view, false)).a) {
                return null;
            }
        }
        return z0(viewGroup, xVar2.b, xVar, xVar2);
    }

    public abstract Animator B0(ViewGroup viewGroup, View view, x xVar, x xVar2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public Animator C0(ViewGroup viewGroup, x xVar, int i, x xVar2, int i2) {
        View view;
        boolean z;
        View view2;
        boolean z2;
        if ((this.P & 2) != 2 || xVar == null) {
            return null;
        }
        View view3 = xVar.b;
        View viewA = xVar2 != null ? xVar2.b : null;
        View view4 = (View) view3.getTag(h.a);
        if (view4 != null) {
            view2 = null;
            z2 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z = false;
                } else {
                    viewA = null;
                    view = null;
                    z = true;
                }
            } else if (i2 == 4 || view3 == viewA) {
                view = viewA;
                z = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z = true;
            }
            if (z) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (y0(O(view5, true), y(view5, true)).a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.w) {
                            }
                        } else {
                            viewA = w.a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                    z2 = false;
                }
                view2 = view;
                z2 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewA;
                view2 = view7;
                z2 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            b0.f(view2, 0);
            Animator animatorB0 = B0(viewGroup, view2, xVar, xVar2);
            if (animatorB0 == null) {
                b0.f(view2, visibility);
                return animatorB0;
            }
            a aVar = new a(view2, i2, true);
            animatorB0.addListener(aVar);
            E().c(aVar);
            return animatorB0;
        }
        if (!z2) {
            int[] iArr = (int[]) xVar.a.get("android:visibility:screenLocation");
            int i3 = iArr[0];
            int i4 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i3 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i4 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorB1 = B0(viewGroup, view4, xVar, xVar2);
        if (!z2) {
            if (animatorB1 == null) {
                viewGroup.getOverlay().remove(view4);
                return animatorB1;
            }
            view3.setTag(h.a, view4);
            b bVar = new b(viewGroup, view4, view3);
            animatorB1.addListener(bVar);
            animatorB1.addPauseListener(bVar);
            E().c(bVar);
        }
        return animatorB1;
    }

    public void D0(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.P = i;
    }

    @Override // androidx.transition.k
    public String[] N() {
        return Q;
    }

    @Override // androidx.transition.k
    public boolean R(x xVar, x xVar2) {
        if (xVar == null && xVar2 == null) {
            return false;
        }
        if (xVar != null && xVar2 != null && xVar2.a.containsKey("android:visibility:visibility") != xVar.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarY0 = y0(xVar, xVar2);
        return cVarY0.a && (cVarY0.c == 0 || cVarY0.d == 0);
    }

    @Override // androidx.transition.k
    public void j(x xVar) {
        x0(xVar);
    }

    @Override // androidx.transition.k
    public void m(x xVar) {
        x0(xVar);
    }

    @Override // androidx.transition.k
    public Animator r(ViewGroup viewGroup, x xVar, x xVar2) {
        c cVarY0 = y0(xVar, xVar2);
        if (!cVarY0.a) {
            return null;
        }
        if (cVarY0.e == null && cVarY0.f == null) {
            return null;
        }
        return cVarY0.b ? A0(viewGroup, xVar, cVarY0.c, xVar2, cVarY0.d) : C0(viewGroup, xVar, cVarY0.c, xVar2, cVarY0.d);
    }

    public abstract Animator z0(ViewGroup viewGroup, View view, x xVar, x xVar2);
}
