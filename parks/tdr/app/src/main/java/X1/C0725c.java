package X1;

import Ta.Q;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: renamed from: X1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChangeBounds.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0725c extends m {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final String[] f4967X = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final Property<Drawable, PointF> f4968Y = new b(PointF.class, "boundsOrigin");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final Property<k, PointF> f4969Z = new C0057c(PointF.class, "topLeft");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final Property<k, PointF> f4970i0 = new d(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final Property<View, PointF> f4971j0 = new e(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final Property<View, PointF> f4972k0 = new f(PointF.class, "topLeft");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final Property<View, PointF> f4973l0 = new g(PointF.class, "position");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static C0731i f4974m0 = new C0731i();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int[] f4975J = new int[2];

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f4976V = false;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f4977W = false;

    /* JADX INFO: renamed from: X1.c$a */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f4978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f4979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f4981d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f5) {
            this.f4978a = viewGroup;
            this.f4979b = bitmapDrawable;
            this.f4980c = view;
            this.f4981d = f5;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            A.b(this.f4978a).b(this.f4979b);
            A.g(this.f4980c, this.f4981d);
        }
    }

    /* JADX INFO: renamed from: X1.c$b */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class b extends Property<Drawable, PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f4983a;

        b(Class cls, String str) {
            super(cls, str);
            this.f4983a = new Rect();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f4983a);
            Rect rect = this.f4983a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f4983a);
            this.f4983a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f4983a);
        }
    }

    /* JADX INFO: renamed from: X1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class C0057c extends Property<k, PointF> {
        C0057c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    /* JADX INFO: renamed from: X1.c$d */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class d extends Property<k, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    /* JADX INFO: renamed from: X1.c$e */
    /* JADX INFO: compiled from: ChangeBounds.java */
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
            A.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: renamed from: X1.c$f */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class f extends Property<View, PointF> {
        f(Class cls, String str) {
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
            A.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: X1.c$g */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class g extends Property<View, PointF> {
        g(Class cls, String str) {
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
            A.f(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: X1.c$h */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f4984a;
        private k mViewBounds;

        h(k kVar) {
            this.f4984a = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* JADX INFO: renamed from: X1.c$i */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class i extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f4986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f4988c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f4989d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f4990e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f4991f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f4992g;

        i(View view, Rect rect, int i5, int i6, int i7, int i8) {
            this.f4987b = view;
            this.f4988c = rect;
            this.f4989d = i5;
            this.f4990e = i6;
            this.f4991f = i7;
            this.f4992g = i8;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4986a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f4986a) {
                return;
            }
            Q.r0(this.f4987b, this.f4988c);
            A.f(this.f4987b, this.f4989d, this.f4990e, this.f4991f, this.f4992g);
        }
    }

    /* JADX INFO: renamed from: X1.c$j */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class j extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f4994a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f4995b;

        j(ViewGroup viewGroup) {
            this.f4995b = viewGroup;
        }

        @Override // X1.n, X1.m.f
        public void a(m mVar) {
            x.b(this.f4995b, true);
        }

        @Override // X1.n, X1.m.f
        public void b(m mVar) {
            x.b(this.f4995b, false);
            this.f4994a = true;
        }

        @Override // X1.m.f
        public void c(m mVar) {
            if (!this.f4994a) {
                x.b(this.f4995b, false);
            }
            mVar.b0(this);
        }

        @Override // X1.n, X1.m.f
        public void d(m mVar) {
            x.b(this.f4995b, false);
        }
    }

    /* JADX INFO: renamed from: X1.c$k */
    /* JADX INFO: compiled from: ChangeBounds.java */
    private static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4999c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f5000d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f5001e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f5002f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5003g;

        k(View view) {
            this.f5001e = view;
        }

        private void b() {
            A.f(this.f5001e, this.f4997a, this.f4998b, this.f4999c, this.f5000d);
            this.f5002f = 0;
            this.f5003g = 0;
        }

        void a(PointF pointF) {
            this.f4999c = Math.round(pointF.x);
            this.f5000d = Math.round(pointF.y);
            int i5 = this.f5003g + 1;
            this.f5003g = i5;
            if (this.f5002f == i5) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f4997a = Math.round(pointF.x);
            this.f4998b = Math.round(pointF.y);
            int i5 = this.f5002f + 1;
            this.f5002f = i5;
            if (i5 == this.f5003g) {
                b();
            }
        }
    }

    private void o0(s sVar) {
        View view = sVar.f5103b;
        if (!Q.P(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        sVar.f5102a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        sVar.f5102a.put("android:changeBounds:parent", sVar.f5103b.getParent());
        if (this.f4977W) {
            sVar.f5103b.getLocationInWindow(this.f4975J);
            sVar.f5102a.put("android:changeBounds:windowX", Integer.valueOf(this.f4975J[0]));
            sVar.f5102a.put("android:changeBounds:windowY", Integer.valueOf(this.f4975J[1]));
        }
        if (this.f4976V) {
            sVar.f5102a.put("android:changeBounds:clip", Q.r(view));
        }
    }

    private boolean p0(View view, View view2) {
        if (!this.f4977W) {
            return true;
        }
        s sVarY = y(view, true);
        if (sVarY == null) {
            return view == view2;
        }
        return view2 == sVarY.f5103b;
    }

    @Override // X1.m
    public String[] K() {
        return f4967X;
    }

    @Override // X1.m
    public void j(s sVar) {
        o0(sVar);
    }

    @Override // X1.m
    public void n(s sVar) {
        o0(sVar);
    }

    @Override // X1.m
    public Animator r(ViewGroup viewGroup, s sVar, s sVar2) {
        Animator animator;
        int i5;
        int i6;
        Rect rect;
        View view;
        ObjectAnimator objectAnimator;
        Animator animatorC;
        if (sVar == null || sVar2 == null) {
            return null;
        }
        Map<String, Object> map = sVar.f5102a;
        Map<String, Object> map2 = sVar2.f5102a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = sVar2.f5103b;
        if (p0(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) sVar.f5102a.get("android:changeBounds:bounds");
            Rect rect3 = (Rect) sVar2.f5102a.get("android:changeBounds:bounds");
            int i7 = rect2.left;
            int i8 = rect3.left;
            int i9 = rect2.top;
            int i10 = rect3.top;
            int i11 = rect2.right;
            int i12 = rect3.right;
            int i13 = rect2.bottom;
            int i14 = rect3.bottom;
            animator = null;
            int i15 = i11 - i7;
            int i16 = i13 - i9;
            int i17 = i12 - i8;
            int i18 = i14 - i10;
            Rect rect4 = (Rect) sVar.f5102a.get("android:changeBounds:clip");
            Rect rect5 = (Rect) sVar2.f5102a.get("android:changeBounds:clip");
            if ((i15 == 0 || i16 == 0) && (i17 == 0 || i18 == 0)) {
                i5 = 0;
            } else {
                i5 = (i7 == i8 && i9 == i10) ? 0 : 1;
                if (i11 != i12 || i13 != i14) {
                    i5++;
                }
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i5++;
            }
            if (i5 > 0) {
                if (this.f4976V) {
                    A.f(view2, i7, i9, Math.max(i15, i17) + i7, Math.max(i16, i18) + i9);
                    ObjectAnimator objectAnimatorA = (i7 == i8 && i9 == i10) ? null : C0728f.a(view2, f4973l0, A().a(i7, i9, i8, i10));
                    if (rect4 == null) {
                        i6 = 0;
                        rect = new Rect(0, 0, i15, i16);
                    } else {
                        i6 = 0;
                        rect = rect4;
                    }
                    Rect rect6 = rect5 == null ? new Rect(i6, i6, i17, i18) : rect5;
                    if (rect.equals(rect6)) {
                        view = view2;
                        objectAnimator = null;
                    } else {
                        Q.r0(view2, rect);
                        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view2, "clipBounds", f4974m0, rect, rect6);
                        view = view2;
                        objectAnimatorOfObject.addListener(new i(view2, rect5, i8, i10, i12, i14));
                        objectAnimator = objectAnimatorOfObject;
                    }
                    animatorC = r.c(objectAnimatorA, objectAnimator);
                } else {
                    A.f(view2, i7, i9, i11, i13);
                    if (i5 != 2) {
                        animatorC = (i7 == i8 && i9 == i10) ? C0728f.a(view2, f4971j0, A().a(i11, i13, i12, i14)) : C0728f.a(view2, f4972k0, A().a(i7, i9, i8, i10));
                    } else if (i15 == i17 && i16 == i18) {
                        animatorC = C0728f.a(view2, f4973l0, A().a(i7, i9, i8, i10));
                    } else {
                        k kVar = new k(view2);
                        ObjectAnimator objectAnimatorA2 = C0728f.a(kVar, f4969Z, A().a(i7, i9, i8, i10));
                        ObjectAnimator objectAnimatorA3 = C0728f.a(kVar, f4970i0, A().a(i11, i13, i12, i14));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                        animatorSet.addListener(new h(kVar));
                        animatorC = animatorSet;
                    }
                    view = view2;
                }
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                    x.b(viewGroup4, true);
                    b(new j(viewGroup4));
                }
                return animatorC;
            }
        } else {
            animator = null;
            int iIntValue = ((Integer) sVar.f5102a.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) sVar.f5102a.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) sVar2.f5102a.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) sVar2.f5102a.get("android:changeBounds:windowY")).intValue();
            if (iIntValue != iIntValue3 || iIntValue2 != iIntValue4) {
                viewGroup.getLocationInWindow(this.f4975J);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                view2.draw(new Canvas(bitmapCreateBitmap));
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                float fC = A.c(view2);
                A.g(view2, 0.0f);
                A.b(viewGroup).a(bitmapDrawable);
                AbstractC0729g abstractC0729gA = A();
                int[] iArr = this.f4975J;
                int i19 = iArr[0];
                int i20 = iArr[1];
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, C0730h.a(f4968Y, abstractC0729gA.a(iIntValue - i19, iIntValue2 - i20, iIntValue3 - i19, iIntValue4 - i20)));
                objectAnimatorOfPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, fC));
                return objectAnimatorOfPropertyValuesHolder;
            }
        }
        return animator;
    }
}
