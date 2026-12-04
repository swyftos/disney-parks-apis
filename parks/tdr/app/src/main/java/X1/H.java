package X1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.R$id;

/* JADX INFO: compiled from: Visibility.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class H extends m {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final String[] f4947V = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f4948J = 3;

    /* JADX INFO: compiled from: Visibility.java */
    class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f4949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4951c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f4949a = viewGroup;
            this.f4950b = view;
            this.f4951c = view2;
        }

        @Override // X1.n, X1.m.f
        public void a(m mVar) {
            if (this.f4950b.getParent() == null) {
                x.a(this.f4949a).c(this.f4950b);
            } else {
                H.this.cancel();
            }
        }

        @Override // X1.m.f
        public void c(m mVar) {
            this.f4951c.setTag(R$id.save_overlay_view, null);
            x.a(this.f4949a).d(this.f4950b);
            mVar.b0(this);
        }

        @Override // X1.n, X1.m.f
        public void d(m mVar) {
            x.a(this.f4949a).d(this.f4950b);
        }
    }

    /* JADX INFO: compiled from: Visibility.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f4959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f4960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f4961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f4962d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f4963e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f4964f;

        c() {
        }
    }

    private void o0(s sVar) {
        sVar.f5102a.put("android:visibility:visibility", Integer.valueOf(sVar.f5103b.getVisibility()));
        sVar.f5102a.put("android:visibility:parent", sVar.f5103b.getParent());
        int[] iArr = new int[2];
        sVar.f5103b.getLocationOnScreen(iArr);
        sVar.f5102a.put("android:visibility:screenLocation", iArr);
    }

    private c p0(s sVar, s sVar2) {
        c cVar = new c();
        cVar.f4959a = false;
        cVar.f4960b = false;
        if (sVar == null || !sVar.f5102a.containsKey("android:visibility:visibility")) {
            cVar.f4961c = -1;
            cVar.f4963e = null;
        } else {
            cVar.f4961c = ((Integer) sVar.f5102a.get("android:visibility:visibility")).intValue();
            cVar.f4963e = (ViewGroup) sVar.f5102a.get("android:visibility:parent");
        }
        if (sVar2 == null || !sVar2.f5102a.containsKey("android:visibility:visibility")) {
            cVar.f4962d = -1;
            cVar.f4964f = null;
        } else {
            cVar.f4962d = ((Integer) sVar2.f5102a.get("android:visibility:visibility")).intValue();
            cVar.f4964f = (ViewGroup) sVar2.f5102a.get("android:visibility:parent");
        }
        if (sVar != null && sVar2 != null) {
            int i5 = cVar.f4961c;
            int i6 = cVar.f4962d;
            if (i5 != i6 || cVar.f4963e != cVar.f4964f) {
                if (i5 != i6) {
                    if (i5 == 0) {
                        cVar.f4960b = false;
                        cVar.f4959a = true;
                        return cVar;
                    }
                    if (i6 == 0) {
                        cVar.f4960b = true;
                        cVar.f4959a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f4964f == null) {
                        cVar.f4960b = false;
                        cVar.f4959a = true;
                        return cVar;
                    }
                    if (cVar.f4963e == null) {
                        cVar.f4960b = true;
                        cVar.f4959a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (sVar == null && cVar.f4962d == 0) {
                cVar.f4960b = true;
                cVar.f4959a = true;
                return cVar;
            }
            if (sVar2 == null && cVar.f4961c == 0) {
                cVar.f4960b = false;
                cVar.f4959a = true;
            }
        }
        return cVar;
    }

    @Override // X1.m
    public String[] K() {
        return f4947V;
    }

    @Override // X1.m
    public boolean M(s sVar, s sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar != null && sVar2 != null && sVar2.f5102a.containsKey("android:visibility:visibility") != sVar.f5102a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarP0 = p0(sVar, sVar2);
        return cVarP0.f4959a && (cVarP0.f4961c == 0 || cVarP0.f4962d == 0);
    }

    @Override // X1.m
    public void j(s sVar) {
        o0(sVar);
    }

    @Override // X1.m
    public void n(s sVar) {
        o0(sVar);
    }

    public Animator q0(ViewGroup viewGroup, s sVar, int i5, s sVar2, int i6) {
        if ((this.f4948J & 1) != 1 || sVar2 == null) {
            return null;
        }
        if (sVar == null) {
            View view = (View) sVar2.f5103b.getParent();
            if (p0(y(view, false), L(view, false)).f4959a) {
                return null;
            }
        }
        return r0(viewGroup, sVar2.f5103b, sVar, sVar2);
    }

    @Override // X1.m
    public Animator r(ViewGroup viewGroup, s sVar, s sVar2) {
        c cVarP0 = p0(sVar, sVar2);
        if (!cVarP0.f4959a) {
            return null;
        }
        if (cVarP0.f4963e == null && cVarP0.f4964f == null) {
            return null;
        }
        return cVarP0.f4960b ? q0(viewGroup, sVar, cVarP0.f4961c, sVar2, cVarP0.f4962d) : s0(viewGroup, sVar, cVarP0.f4961c, sVar2, cVarP0.f4962d);
    }

    public abstract Animator r0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public Animator s0(ViewGroup viewGroup, s sVar, int i5, s sVar2, int i6) {
        View view;
        boolean z4;
        View view2;
        boolean z5;
        if ((this.f4948J & 2) != 2 || sVar == null) {
            return null;
        }
        View view3 = sVar.f5103b;
        View viewA = sVar2 != null ? sVar2.f5103b : null;
        View view4 = (View) view3.getTag(R$id.save_overlay_view);
        if (view4 != null) {
            view2 = null;
            z5 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z4 = false;
                } else {
                    viewA = null;
                    view = null;
                    z4 = true;
                }
            } else if (i6 == 4 || view3 == viewA) {
                view = viewA;
                z4 = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z4 = true;
            }
            if (z4) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (p0(L(view5, true), y(view5, true)).f4959a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.f5071v) {
                            }
                        } else {
                            viewA = r.a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                    z5 = false;
                }
                view2 = view;
                z5 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewA;
                view2 = view7;
                z5 = false;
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
            b bVar = new b(view2, i6, true);
            animatorT0.addListener(bVar);
            C0723a.a(animatorT0, bVar);
            b(bVar);
            return animatorT0;
        }
        if (!z5) {
            int[] iArr = (int[]) sVar.f5102a.get("android:visibility:screenLocation");
            int i7 = iArr[0];
            int i8 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i7 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i8 - iArr2[1]) - view4.getTop());
            x.a(viewGroup).c(view4);
        }
        Animator animatorT1 = t0(viewGroup, view4, sVar, sVar2);
        if (!z5) {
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

    public void u0(int i5) {
        if ((i5 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f4948J = i5;
    }

    /* JADX INFO: compiled from: Visibility.java */
    private static class b extends AnimatorListenerAdapter implements m.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f4953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f4955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f4956d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f4957e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f4958f = false;

        b(View view, int i5, boolean z4) {
            this.f4953a = view;
            this.f4954b = i5;
            this.f4955c = (ViewGroup) view.getParent();
            this.f4956d = z4;
            g(true);
        }

        private void f() {
            if (!this.f4958f) {
                A.h(this.f4953a, this.f4954b);
                ViewGroup viewGroup = this.f4955c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z4) {
            ViewGroup viewGroup;
            if (!this.f4956d || this.f4957e == z4 || (viewGroup = this.f4955c) == null) {
                return;
            }
            this.f4957e = z4;
            x.b(viewGroup, z4);
        }

        @Override // X1.m.f
        public void a(m mVar) {
            g(true);
        }

        @Override // X1.m.f
        public void c(m mVar) {
            f();
            mVar.b0(this);
        }

        @Override // X1.m.f
        public void d(m mVar) {
            g(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4958f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f4958f) {
                return;
            }
            A.h(this.f4953a, this.f4954b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f4958f) {
                return;
            }
            A.h(this.f4953a, 0);
        }

        @Override // X1.m.f
        public void b(m mVar) {
        }

        @Override // X1.m.f
        public void e(m mVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
