package X1;

import Ta.Q;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: Slide.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l extends H {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final TimeInterpolator f5031Y = new DecelerateInterpolator();

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final TimeInterpolator f5032Z = new AccelerateInterpolator();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final g f5033i0 = new a();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final g f5034j0 = new b();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final g f5035k0 = new c();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final g f5036l0 = new d();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final g f5037m0 = new e();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final g f5038n0 = new f();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private g f5039W = f5038n0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f5040X = 80;

    /* JADX INFO: compiled from: Slide.java */
    class a extends h {
        a() {
            super(null);
        }

        @Override // X1.l.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    class b extends h {
        b() {
            super(null);
        }

        @Override // X1.l.g
        public float b(ViewGroup viewGroup, View view) {
            return Q.y(viewGroup) == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    class c extends i {
        c() {
            super(null);
        }

        @Override // X1.l.g
        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    class d extends h {
        d() {
            super(null);
        }

        @Override // X1.l.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    class e extends h {
        e() {
            super(null);
        }

        @Override // X1.l.g
        public float b(ViewGroup viewGroup, View view) {
            return Q.y(viewGroup) == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Slide.java */
    class f extends i {
        f() {
            super(null);
        }

        @Override // X1.l.g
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

        @Override // X1.l.g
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

        @Override // X1.l.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }

        /* synthetic */ i(a aVar) {
            this();
        }
    }

    public l(int i5) {
        v0(i5);
    }

    private void o0(s sVar) {
        int[] iArr = new int[2];
        sVar.f5103b.getLocationOnScreen(iArr);
        sVar.f5102a.put("android:slide:screenPosition", iArr);
    }

    @Override // X1.H, X1.m
    public void j(s sVar) {
        super.j(sVar);
        o0(sVar);
    }

    @Override // X1.H, X1.m
    public void n(s sVar) {
        super.n(sVar);
        o0(sVar);
    }

    @Override // X1.H
    public Animator r0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        if (sVar2 == null) {
            return null;
        }
        int[] iArr = (int[]) sVar2.f5102a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return u.a(view, sVar2, iArr[0], iArr[1], this.f5039W.b(viewGroup, view), this.f5039W.a(viewGroup, view), translationX, translationY, f5031Y, this);
    }

    @Override // X1.H
    public Animator t0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        if (sVar == null) {
            return null;
        }
        int[] iArr = (int[]) sVar.f5102a.get("android:slide:screenPosition");
        return u.a(view, sVar, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f5039W.b(viewGroup, view), this.f5039W.a(viewGroup, view), f5032Z, this);
    }

    public void v0(int i5) {
        if (i5 == 3) {
            this.f5039W = f5033i0;
        } else if (i5 == 5) {
            this.f5039W = f5036l0;
        } else if (i5 == 48) {
            this.f5039W = f5035k0;
        } else if (i5 == 80) {
            this.f5039W = f5038n0;
        } else if (i5 == 8388611) {
            this.f5039W = f5034j0;
        } else {
            if (i5 != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.f5039W = f5037m0;
        }
        this.f5040X = i5;
        C0733k c0733k = new C0733k();
        c0733k.j(i5);
        k0(c0733k);
    }
}
