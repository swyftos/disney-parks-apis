package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class b extends k {
    private static final String[] R = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property<i, PointF> S = new a(PointF.class, "topLeft");
    private static final Property<i, PointF> T = new C0052b(PointF.class, "bottomRight");
    private static final Property<View, PointF> V = new c(PointF.class, "bottomRight");
    private static final Property<View, PointF> W = new d(PointF.class, "topLeft");
    private static final Property<View, PointF> X = new e(PointF.class, "position");
    private static final androidx.transition.i Y = new androidx.transition.i();
    private boolean Q = false;

    class a extends Property<i, PointF> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.c(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$b, reason: collision with other inner class name */
    class C0052b extends Property<i, PointF> {
        C0052b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.a(pointF);
        }
    }

    class c extends Property<View, PointF> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            b0.d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    class d extends Property<View, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            b0.d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            b0.d(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    class f extends AnimatorListenerAdapter {
        final /* synthetic */ i a;
        private final i mViewBounds;

        f(i iVar) {
            this.a = iVar;
            this.mViewBounds = iVar;
        }
    }

    private static class g extends AnimatorListenerAdapter implements k.h {
        private final View a;
        private final Rect b;
        private final boolean c;
        private final Rect d;
        private final boolean e;
        private final int f;
        private final int g;
        private final int h;
        private final int i;
        private final int j;
        private final int k;
        private final int l;
        private final int m;
        private boolean n;

        g(View view, Rect rect, boolean z, Rect rect2, boolean z2, int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12) {
            this.a = view;
            this.b = rect;
            this.c = z;
            this.d = rect2;
            this.e = z2;
            this.f = i;
            this.g = i2;
            this.h = i3;
            this.i = i4;
            this.j = i5;
            this.k = i10;
            this.l = i11;
            this.m = i12;
        }

        @Override // androidx.transition.k.h
        public void a(k kVar) {
            Rect rect = (Rect) this.a.getTag(androidx.transition.h.transition_clip);
            this.a.setTag(androidx.transition.h.transition_clip, null);
            this.a.setClipBounds(rect);
        }

        @Override // androidx.transition.k.h
        public void d(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void e(k kVar) {
            this.a.setTag(androidx.transition.h.transition_clip, this.a.getClipBounds());
            this.a.setClipBounds(this.e ? null : this.d);
        }

        @Override // androidx.transition.k.h
        public void h(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void j(k kVar) {
            this.n = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            if (this.n) {
                return;
            }
            Rect rect = null;
            if (z) {
                if (!this.c) {
                    rect = this.b;
                }
            } else if (!this.e) {
                rect = this.d;
            }
            this.a.setClipBounds(rect);
            if (z) {
                b0.d(this.a, this.f, this.g, this.h, this.i);
            } else {
                b0.d(this.a, this.j, this.k, this.l, this.m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z) {
            int iMax = Math.max(this.h - this.f, this.l - this.j);
            int iMax2 = Math.max(this.i - this.g, this.m - this.k);
            int i = z ? this.j : this.f;
            int i2 = z ? this.k : this.g;
            b0.d(this.a, i, i2, iMax + i, iMax2 + i2);
            this.a.setClipBounds(z ? this.d : this.b);
        }
    }

    private static class h extends r {
        boolean a = false;
        final ViewGroup b;

        h(ViewGroup viewGroup) {
            this.b = viewGroup;
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void a(k kVar) {
            a0.a(this.b, true);
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void e(k kVar) {
            a0.a(this.b, false);
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void h(k kVar) {
            if (!this.a) {
                a0.a(this.b, false);
            }
            kVar.c0(this);
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void j(k kVar) {
            a0.a(this.b, false);
            this.a = true;
        }
    }

    private static class i {
        private int a;
        private int b;
        private int c;
        private int d;
        private final View e;
        private int f;
        private int g;

        i(View view) {
            this.e = view;
        }

        private void b() {
            b0.d(this.e, this.a, this.b, this.c, this.d);
            this.f = 0;
            this.g = 0;
        }

        void a(PointF pointF) {
            this.c = Math.round(pointF.x);
            this.d = Math.round(pointF.y);
            int i = this.g + 1;
            this.g = i;
            if (this.f == i) {
                b();
            }
        }

        void c(PointF pointF) {
            this.a = Math.round(pointF.x);
            this.b = Math.round(pointF.y);
            int i = this.f + 1;
            this.f = i;
            if (i == this.g) {
                b();
            }
        }
    }

    private void q0(x xVar) {
        View view = xVar.b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        xVar.a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        xVar.a.put("android:changeBounds:parent", xVar.b.getParent());
        if (this.Q) {
            xVar.a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.k
    public String[] L() {
        return R;
    }

    @Override // androidx.transition.k
    public boolean O() {
        return true;
    }

    @Override // androidx.transition.k
    public void h(x xVar) {
        q0(xVar);
    }

    @Override // androidx.transition.k
    public void k(x xVar) {
        Rect rect;
        q0(xVar);
        if (!this.Q || (rect = (Rect) xVar.b.getTag(androidx.transition.h.transition_clip)) == null) {
            return;
        }
        xVar.a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.k
    public Animator p(ViewGroup viewGroup, x xVar, x xVar2) {
        int i2;
        int i3;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorC;
        if (xVar == null || xVar2 == null) {
            return null;
        }
        Map<String, Object> map = xVar.a;
        Map<String, Object> map2 = xVar2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = xVar2.b;
        Rect rect2 = (Rect) xVar.a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) xVar2.a.get("android:changeBounds:bounds");
        int i4 = rect2.left;
        int i5 = rect3.left;
        int i10 = rect2.top;
        int i11 = rect3.top;
        int i12 = rect2.right;
        int i13 = rect3.right;
        int i14 = rect2.bottom;
        int i15 = rect3.bottom;
        int i16 = i12 - i4;
        int i17 = i14 - i10;
        int i18 = i13 - i5;
        int i19 = i15 - i11;
        Rect rect4 = (Rect) xVar.a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) xVar2.a.get("android:changeBounds:clip");
        if ((i16 == 0 || i17 == 0) && (i18 == 0 || i19 == 0)) {
            i2 = 0;
        } else {
            i2 = (i4 == i5 && i10 == i11) ? 0 : 1;
            if (i12 != i13 || i14 != i15) {
                i2++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i2++;
        }
        int i20 = i2;
        if (i20 <= 0) {
            return null;
        }
        if (this.Q) {
            b0.d(view, i4, i10, Math.max(i16, i18) + i4, i10 + Math.max(i17, i19));
            ObjectAnimator objectAnimatorA = (i4 == i5 && i10 == i11) ? null : androidx.transition.f.a(view, X, z().a(i4, i10, i5, i11));
            boolean z = rect4 == null;
            if (z) {
                i3 = 0;
                rect = new Rect(0, 0, i16, i17);
            } else {
                i3 = 0;
                rect = rect4;
            }
            int i21 = rect5 == null ? 1 : i3;
            Rect rect6 = i21 != 0 ? new Rect(i3, i3, i18, i19) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", Y, rect, rect6);
                g gVar = new g(view, rect, z, rect6, i21, i4, i10, i12, i14, i5, i11, i13, i15);
                objectAnimatorOfObject.addListener(gVar);
                c(gVar);
            }
            animatorC = w.c(objectAnimatorA, objectAnimatorOfObject);
        } else {
            b0.d(view, i4, i10, i12, i14);
            if (i20 != 2) {
                animatorC = (i4 == i5 && i10 == i11) ? androidx.transition.f.a(view, V, z().a(i12, i14, i13, i15)) : androidx.transition.f.a(view, W, z().a(i4, i10, i5, i11));
            } else if (i16 == i18 && i17 == i19) {
                animatorC = androidx.transition.f.a(view, X, z().a(i4, i10, i5, i11));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorA2 = androidx.transition.f.a(iVar, S, z().a(i4, i10, i5, i11));
                ObjectAnimator objectAnimatorA3 = androidx.transition.f.a(iVar, T, z().a(i12, i14, i13, i15));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new f(iVar));
                animatorC = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            a0.a(viewGroup4, true);
            B().c(new h(viewGroup4));
        }
        return animatorC;
    }
}
