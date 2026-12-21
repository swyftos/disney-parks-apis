package W1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.R$id;

/* JADX INFO: compiled from: Visibility.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class H extends m {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final String[] f12442V = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f12443J = 3;

    /* JADX INFO: compiled from: Visibility.java */
    class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f12444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f12445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f12446c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f12444a = viewGroup;
            this.f12445b = view;
            this.f12446c = view2;
        }

        @Override // W1.m.f
        public void b(m mVar) {
            this.f12446c.setTag(R$id.save_overlay_view, null);
            x.a(this.f12444a).d(this.f12445b);
            mVar.b0(this);
        }

        @Override // W1.n, W1.m.f
        public void c(m mVar) {
            if (this.f12445b.getParent() == null) {
                x.a(this.f12444a).c(this.f12445b);
            } else {
                H.this.cancel();
            }
        }

        @Override // W1.n, W1.m.f
        public void e(m mVar) {
            x.a(this.f12444a).d(this.f12445b);
        }
    }

    /* JADX INFO: compiled from: Visibility.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f12454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f12455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12456c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12457d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f12458e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f12459f;

        c() {
        }
    }

    private void o0(s sVar) {
        sVar.f12597a.put("android:visibility:visibility", Integer.valueOf(sVar.f12598b.getVisibility()));
        sVar.f12597a.put("android:visibility:parent", sVar.f12598b.getParent());
        int[] iArr = new int[2];
        sVar.f12598b.getLocationOnScreen(iArr);
        sVar.f12597a.put("android:visibility:screenLocation", iArr);
    }

    private c p0(s sVar, s sVar2) {
        c cVar = new c();
        cVar.f12454a = false;
        cVar.f12455b = false;
        if (sVar == null || !sVar.f12597a.containsKey("android:visibility:visibility")) {
            cVar.f12456c = -1;
            cVar.f12458e = null;
        } else {
            cVar.f12456c = ((Integer) sVar.f12597a.get("android:visibility:visibility")).intValue();
            cVar.f12458e = (ViewGroup) sVar.f12597a.get("android:visibility:parent");
        }
        if (sVar2 == null || !sVar2.f12597a.containsKey("android:visibility:visibility")) {
            cVar.f12457d = -1;
            cVar.f12459f = null;
        } else {
            cVar.f12457d = ((Integer) sVar2.f12597a.get("android:visibility:visibility")).intValue();
            cVar.f12459f = (ViewGroup) sVar2.f12597a.get("android:visibility:parent");
        }
        if (sVar != null && sVar2 != null) {
            int i10 = cVar.f12456c;
            int i11 = cVar.f12457d;
            if (i10 != i11 || cVar.f12458e != cVar.f12459f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f12455b = false;
                        cVar.f12454a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f12455b = true;
                        cVar.f12454a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f12459f == null) {
                        cVar.f12455b = false;
                        cVar.f12454a = true;
                        return cVar;
                    }
                    if (cVar.f12458e == null) {
                        cVar.f12455b = true;
                        cVar.f12454a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (sVar == null && cVar.f12457d == 0) {
                cVar.f12455b = true;
                cVar.f12454a = true;
                return cVar;
            }
            if (sVar2 == null && cVar.f12456c == 0) {
                cVar.f12455b = false;
                cVar.f12454a = true;
            }
        }
        return cVar;
    }

    @Override // W1.m
    public String[] M() {
        return f12442V;
    }

    @Override // W1.m
    public boolean O(s sVar, s sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar != null && sVar2 != null && sVar2.f12597a.containsKey("android:visibility:visibility") != sVar.f12597a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarP0 = p0(sVar, sVar2);
        return cVarP0.f12454a && (cVarP0.f12456c == 0 || cVarP0.f12457d == 0);
    }

    @Override // W1.m
    public void j(s sVar) {
        o0(sVar);
    }

    @Override // W1.m
    public void n(s sVar) {
        o0(sVar);
    }

    public Animator q0(ViewGroup viewGroup, s sVar, int i10, s sVar2, int i11) {
        if ((this.f12443J & 1) != 1 || sVar2 == null) {
            return null;
        }
        if (sVar == null) {
            View view = (View) sVar2.f12598b.getParent();
            if (p0(y(view, false), N(view, false)).f12454a) {
                return null;
            }
        }
        return r0(viewGroup, sVar2.f12598b, sVar, sVar2);
    }

    @Override // W1.m
    public Animator r(ViewGroup viewGroup, s sVar, s sVar2) {
        c cVarP0 = p0(sVar, sVar2);
        if (!cVarP0.f12454a) {
            return null;
        }
        if (cVarP0.f12458e == null && cVarP0.f12459f == null) {
            return null;
        }
        return cVarP0.f12455b ? q0(viewGroup, sVar, cVarP0.f12456c, sVar2, cVarP0.f12457d) : s0(viewGroup, sVar, cVarP0.f12456c, sVar2, cVarP0.f12457d);
    }

    public abstract Animator r0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public Animator s0(ViewGroup viewGroup, s sVar, int i10, s sVar2, int i11) {
        View view;
        boolean z10;
        View view2;
        boolean z11;
        if ((this.f12443J & 2) != 2 || sVar == null) {
            return null;
        }
        View view3 = sVar.f12598b;
        View viewA = sVar2 != null ? sVar2.f12598b : null;
        View view4 = (View) view3.getTag(R$id.save_overlay_view);
        if (view4 != null) {
            view2 = null;
            z11 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z10 = false;
                } else {
                    viewA = null;
                    view = null;
                    z10 = true;
                }
            } else if (i11 == 4 || view3 == viewA) {
                view = viewA;
                z10 = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z10 = true;
            }
            if (z10) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (p0(N(view5, true), y(view5, true)).f12454a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.f12566v) {
                            }
                        } else {
                            viewA = r.a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                    z11 = false;
                }
                view2 = view;
                z11 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewA;
                view2 = view7;
                z11 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            A.h(view2, 0);
            Animator animatorT0 = t0(viewGroup, view2, sVar, sVar2);
            if (animatorT0 == null) {
                A.h(view2, visibility);
                return animatorT0;
            }
            b bVar = new b(view2, i11, true);
            animatorT0.addListener(bVar);
            C1961a.a(animatorT0, bVar);
            b(bVar);
            return animatorT0;
        }
        if (!z11) {
            int[] iArr = (int[]) sVar.f12597a.get("android:visibility:screenLocation");
            int i12 = iArr[0];
            int i13 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i12 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i13 - iArr2[1]) - view4.getTop());
            x.a(viewGroup).c(view4);
        }
        Animator animatorT1 = t0(viewGroup, view4, sVar, sVar2);
        if (!z11) {
            if (animatorT1 == null) {
                x.a(viewGroup).d(view4);
                return animatorT1;
            }
            view3.setTag(R$id.save_overlay_view, view4);
            b(new a(viewGroup, view4, view3));
        }
        return animatorT1;
    }

    public abstract Animator t0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    public void u0(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f12443J = i10;
    }

    /* JADX INFO: compiled from: Visibility.java */
    private static class b extends AnimatorListenerAdapter implements m.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f12448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f12450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f12451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f12452e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f12453f = false;

        b(View view, int i10, boolean z10) {
            this.f12448a = view;
            this.f12449b = i10;
            this.f12450c = (ViewGroup) view.getParent();
            this.f12451d = z10;
            g(true);
        }

        private void f() {
            if (!this.f12453f) {
                A.h(this.f12448a, this.f12449b);
                ViewGroup viewGroup = this.f12450c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f12451d || this.f12452e == z10 || (viewGroup = this.f12450c) == null) {
                return;
            }
            this.f12452e = z10;
            x.b(viewGroup, z10);
        }

        @Override // W1.m.f
        public void b(m mVar) {
            f();
            mVar.b0(this);
        }

        @Override // W1.m.f
        public void c(m mVar) {
            g(true);
        }

        @Override // W1.m.f
        public void e(m mVar) {
            g(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f12453f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f12453f) {
                return;
            }
            A.h(this.f12448a, this.f12449b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f12453f) {
                return;
            }
            A.h(this.f12448a, 0);
        }

        @Override // W1.m.f
        public void a(m mVar) {
        }

        @Override // W1.m.f
        public void d(m mVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
