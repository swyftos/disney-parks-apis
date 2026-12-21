package W1;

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
import p159m0.Q;

/* JADX INFO: renamed from: W1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChangeBounds.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C1963c extends m {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final String[] f12462X = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final Property<Drawable, PointF> f12463Y = new b(PointF.class, "boundsOrigin");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final Property<k, PointF> f12464Z = new C0141c(PointF.class, "topLeft");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final Property<k, PointF> f12465i0 = new d(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final Property<View, PointF> f12466j0 = new e(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final Property<View, PointF> f12467k0 = new f(PointF.class, "topLeft");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final Property<View, PointF> f12468l0 = new g(PointF.class, "position");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static C1969i f12469m0 = new C1969i();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int[] f12470J = new int[2];

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f12471V = false;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f12472W = false;

    /* JADX INFO: renamed from: W1.c$a */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f12473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f12474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f12475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f12476d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f10) {
            this.f12473a = viewGroup;
            this.f12474b = bitmapDrawable;
            this.f12475c = view;
            this.f12476d = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            A.b(this.f12473a).b(this.f12474b);
            A.g(this.f12475c, this.f12476d);
        }
    }

    /* JADX INFO: renamed from: W1.c$b */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class b extends Property<Drawable, PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f12478a;

        b(Class cls, String str) {
            super(cls, str);
            this.f12478a = new Rect();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f12478a);
            Rect rect = this.f12478a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f12478a);
            this.f12478a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f12478a);
        }
    }

    /* JADX INFO: renamed from: W1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class C0141c extends Property<k, PointF> {
        C0141c(Class cls, String str) {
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

    /* JADX INFO: renamed from: W1.c$d */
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

    /* JADX INFO: renamed from: W1.c$e */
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

    /* JADX INFO: renamed from: W1.c$f */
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

    /* JADX INFO: renamed from: W1.c$g */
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

    /* JADX INFO: renamed from: W1.c$h */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f12479a;
        private k mViewBounds;

        h(k kVar) {
            this.f12479a = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* JADX INFO: renamed from: W1.c$i */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class i extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f12481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f12482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f12483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f12485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f12486f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f12487g;

        i(View view, Rect rect, int i10, int i11, int i12, int i13) {
            this.f12482b = view;
            this.f12483c = rect;
            this.f12484d = i10;
            this.f12485e = i11;
            this.f12486f = i12;
            this.f12487g = i13;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f12481a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f12481a) {
                return;
            }
            Q.r0(this.f12482b, this.f12483c);
            A.f(this.f12482b, this.f12484d, this.f12485e, this.f12486f, this.f12487g);
        }
    }

    /* JADX INFO: renamed from: W1.c$j */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class j extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f12489a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f12490b;

        j(ViewGroup viewGroup) {
            this.f12490b = viewGroup;
        }

        @Override // W1.m.f
        public void b(m mVar) {
            if (!this.f12489a) {
                x.b(this.f12490b, false);
            }
            mVar.b0(this);
        }

        @Override // W1.n, W1.m.f
        public void c(m mVar) {
            x.b(this.f12490b, true);
        }

        @Override // W1.n, W1.m.f
        public void d(m mVar) {
            x.b(this.f12490b, false);
            this.f12489a = true;
        }

        @Override // W1.n, W1.m.f
        public void e(m mVar) {
            x.b(this.f12490b, false);
        }
    }

    /* JADX INFO: renamed from: W1.c$k */
    /* JADX INFO: compiled from: ChangeBounds.java */
    private static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f12495d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f12496e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f12497f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f12498g;

        k(View view) {
            this.f12496e = view;
        }

        private void b() {
            A.f(this.f12496e, this.f12492a, this.f12493b, this.f12494c, this.f12495d);
            this.f12497f = 0;
            this.f12498g = 0;
        }

        void a(PointF pointF) {
            this.f12494c = Math.round(pointF.x);
            this.f12495d = Math.round(pointF.y);
            int i10 = this.f12498g + 1;
            this.f12498g = i10;
            if (this.f12497f == i10) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f12492a = Math.round(pointF.x);
            this.f12493b = Math.round(pointF.y);
            int i10 = this.f12497f + 1;
            this.f12497f = i10;
            if (i10 == this.f12498g) {
                b();
            }
        }
    }

    private void o0(s sVar) {
        View view = sVar.f12598b;
        if (!Q.P(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        sVar.f12597a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        sVar.f12597a.put("android:changeBounds:parent", sVar.f12598b.getParent());
        if (this.f12472W) {
            sVar.f12598b.getLocationInWindow(this.f12470J);
            sVar.f12597a.put("android:changeBounds:windowX", Integer.valueOf(this.f12470J[0]));
            sVar.f12597a.put("android:changeBounds:windowY", Integer.valueOf(this.f12470J[1]));
        }
        if (this.f12471V) {
            sVar.f12597a.put("android:changeBounds:clip", Q.r(view));
        }
    }

    private boolean p0(View view, View view2) {
        if (!this.f12472W) {
            return true;
        }
        s sVarY = y(view, true);
        if (sVarY == null) {
            return view == view2;
        }
        return view2 == sVarY.f12598b;
    }

    @Override // W1.m
    public String[] M() {
        return f12462X;
    }

    @Override // W1.m
    public void j(s sVar) {
        o0(sVar);
    }

    @Override // W1.m
    public void n(s sVar) {
        o0(sVar);
    }

    @Override // W1.m
    public Animator r(ViewGroup viewGroup, s sVar, s sVar2) {
        Animator animator;
        int i10;
        int i11;
        Rect rect;
        View view;
        ObjectAnimator objectAnimator;
        Animator animatorC;
        if (sVar == null || sVar2 == null) {
            return null;
        }
        Map<String, Object> map = sVar.f12597a;
        Map<String, Object> map2 = sVar2.f12597a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = sVar2.f12598b;
        if (p0(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) sVar.f12597a.get("android:changeBounds:bounds");
            Rect rect3 = (Rect) sVar2.f12597a.get("android:changeBounds:bounds");
            int i12 = rect2.left;
            int i13 = rect3.left;
            int i14 = rect2.top;
            int i15 = rect3.top;
            int i16 = rect2.right;
            int i17 = rect3.right;
            int i18 = rect2.bottom;
            int i19 = rect3.bottom;
            animator = null;
            int i20 = i16 - i12;
            int i21 = i18 - i14;
            int i22 = i17 - i13;
            int i23 = i19 - i15;
            Rect rect4 = (Rect) sVar.f12597a.get("android:changeBounds:clip");
            Rect rect5 = (Rect) sVar2.f12597a.get("android:changeBounds:clip");
            if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
                i10 = 0;
            } else {
                i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
                if (i16 != i17 || i18 != i19) {
                    i10++;
                }
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i10++;
            }
            if (i10 > 0) {
                if (this.f12471V) {
                    A.f(view2, i12, i14, Math.max(i20, i22) + i12, Math.max(i21, i23) + i14);
                    ObjectAnimator objectAnimatorA = (i12 == i13 && i14 == i15) ? null : C1966f.a(view2, f12468l0, A().a(i12, i14, i13, i15));
                    if (rect4 == null) {
                        i11 = 0;
                        rect = new Rect(0, 0, i20, i21);
                    } else {
                        i11 = 0;
                        rect = rect4;
                    }
                    Rect rect6 = rect5 == null ? new Rect(i11, i11, i22, i23) : rect5;
                    if (rect.equals(rect6)) {
                        view = view2;
                        objectAnimator = null;
                    } else {
                        Q.r0(view2, rect);
                        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view2, "clipBounds", f12469m0, rect, rect6);
                        view = view2;
                        objectAnimatorOfObject.addListener(new i(view2, rect5, i13, i15, i17, i19));
                        objectAnimator = objectAnimatorOfObject;
                    }
                    animatorC = r.c(objectAnimatorA, objectAnimator);
                } else {
                    A.f(view2, i12, i14, i16, i18);
                    if (i10 != 2) {
                        animatorC = (i12 == i13 && i14 == i15) ? C1966f.a(view2, f12466j0, A().a(i16, i18, i17, i19)) : C1966f.a(view2, f12467k0, A().a(i12, i14, i13, i15));
                    } else if (i20 == i22 && i21 == i23) {
                        animatorC = C1966f.a(view2, f12468l0, A().a(i12, i14, i13, i15));
                    } else {
                        k kVar = new k(view2);
                        ObjectAnimator objectAnimatorA2 = C1966f.a(kVar, f12464Z, A().a(i12, i14, i13, i15));
                        ObjectAnimator objectAnimatorA3 = C1966f.a(kVar, f12465i0, A().a(i16, i18, i17, i19));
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
            int iIntValue = ((Integer) sVar.f12597a.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) sVar.f12597a.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) sVar2.f12597a.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) sVar2.f12597a.get("android:changeBounds:windowY")).intValue();
            if (iIntValue != iIntValue3 || iIntValue2 != iIntValue4) {
                viewGroup.getLocationInWindow(this.f12470J);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                view2.draw(new Canvas(bitmapCreateBitmap));
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                float fC = A.c(view2);
                A.g(view2, 0.0f);
                A.b(viewGroup).a(bitmapDrawable);
                AbstractC1967g abstractC1967gA = A();
                int[] iArr = this.f12470J;
                int i24 = iArr[0];
                int i25 = iArr[1];
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, C1968h.a(f12463Y, abstractC1967gA.a(iIntValue - i24, iIntValue2 - i25, iIntValue3 - i24, iIntValue4 - i25)));
                objectAnimatorOfPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, fC));
                return objectAnimatorOfPropertyValuesHolder;
            }
        }
        return animator;
    }
}
