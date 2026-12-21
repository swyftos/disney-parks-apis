package W1;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import p159m0.Q;

/* JADX INFO: compiled from: Slide.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class l extends H {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final TimeInterpolator f12526Y = new DecelerateInterpolator();

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final TimeInterpolator f12527Z = new AccelerateInterpolator();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final g f12528i0 = new a();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final g f12529j0 = new b();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final g f12530k0 = new c();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final g f12531l0 = new d();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final g f12532m0 = new e();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final g f12533n0 = new f();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private g f12534W = f12533n0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f12535X = 80;

    /* JADX INFO: compiled from: Slide.java */
    class a extends h {
        a() {
            super(null);
        }

        @Override // W1.l.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    class b extends h {
        b() {
            super(null);
        }

        @Override // W1.l.g
        public float b(ViewGroup viewGroup, View view) {
            return Q.y(viewGroup) == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    class c extends i {
        c() {
            super(null);
        }

        @Override // W1.l.g
        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    class d extends h {
        d() {
            super(null);
        }

        @Override // W1.l.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    class e extends h {
        e() {
            super(null);
        }

        @Override // W1.l.g
        public float b(ViewGroup viewGroup, View view) {
            return Q.y(viewGroup) == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    class f extends i {
        f() {
            super(null);
        }

        @Override // W1.l.g
        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    private interface g {
        float a(ViewGroup viewGroup, View view);

        float b(ViewGroup viewGroup, View view);
    }

    /* JADX INFO: compiled from: Slide.java */
    private static abstract class h implements g {
        private h() {
        }

        @Override // W1.l.g
        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    private static abstract class i implements g {
        private i() {
        }

        @Override // W1.l.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }

        /* synthetic */ i(a aVar) {
            this();
        }
    }

    public l(int i10) {
        v0(i10);
    }

    private void o0(s sVar) {
        int[] iArr = new int[2];
        sVar.f12598b.getLocationOnScreen(iArr);
        sVar.f12597a.put("android:slide:screenPosition", iArr);
    }

    @Override // W1.H, W1.m
    public void j(s sVar) {
        super.j(sVar);
        o0(sVar);
    }

    @Override // W1.H, W1.m
    public void n(s sVar) {
        super.n(sVar);
        o0(sVar);
    }

    @Override // W1.H
    public Animator r0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        if (sVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) sVar2.f12597a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return u.a(view, sVar2, iArr[0], iArr[1], this.f12534W.b(viewGroup, view), this.f12534W.a(viewGroup, view), translationX, translationY, f12526Y, this);
    }

    @Override // W1.H
    public Animator t0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        if (sVar == null) {
            return null;
        }
        int[] iArr = (int[]) sVar.f12597a.get("android:slide:screenPosition");
        return u.a(view, sVar, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f12534W.b(viewGroup, view), this.f12534W.a(viewGroup, view), f12527Z, this);
    }

    public void v0(int i10) {
        if (i10 == 3) {
            this.f12534W = f12528i0;
        } else if (i10 == 5) {
            this.f12534W = f12531l0;
        } else if (i10 == 48) {
            this.f12534W = f12530k0;
        } else if (i10 == 80) {
            this.f12534W = f12533n0;
        } else if (i10 == 8388611) {
            this.f12534W = f12529j0;
        } else {
            if (i10 != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.f12534W = f12532m0;
        }
        this.f12535X = i10;
        C1971k c1971k = new C1971k();
        c1971k.j(i10);
        k0(c1971k);
    }
}
