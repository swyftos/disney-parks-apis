package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import p159m0.B;
import p159m0.C;
import p159m0.D;
import p159m0.E;
import p159m0.F;
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements E, D, B {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final String f22052l0 = "SwipeRefreshLayout";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final int[] f22053m0 = {R.attr.enabled};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f22054A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    int f22055B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    androidx.swiperefreshlayout.widget.b f22056C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Animation f22057D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Animation f22058E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Animation f22059F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Animation f22060G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Animation f22061H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f22062I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f22063J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    boolean f22064V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f22065W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f22066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    j f22067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f22068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f22070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f22071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final F f22072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C f22073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f22074i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Animation.AnimationListener f22075i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f22076j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Animation f22077j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f22078k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Animation f22079k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f22080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22081m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f22082n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f22083o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f22084p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f22085q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22086r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f22087s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f22088t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final DecelerateInterpolator f22089u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    androidx.swiperefreshlayout.widget.a f22090v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22091w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f22092x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f22093y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f22094z;

    class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f10);
        }
    }

    class c extends Animation {
        c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f10);
        }
    }

    class d extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f22099b;

        d(int i10, int i11) {
            this.f22098a = i10;
            this.f22099b = i11;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            androidx.swiperefreshlayout.widget.b bVar = SwipeRefreshLayout.this.f22056C;
            int i10 = this.f22098a;
            bVar.setAlpha((int) (i10 + ((this.f22099b - i10) * f10)));
        }
    }

    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = !swipeRefreshLayout.f22064V ? swipeRefreshLayout.f22054A - Math.abs(swipeRefreshLayout.f22094z) : swipeRefreshLayout.f22054A;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i10 = swipeRefreshLayout2.f22092x;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i10 + ((int) ((iAbs - i10) * f10))) - swipeRefreshLayout2.f22090v.getTop());
            SwipeRefreshLayout.this.f22056C.e(1.0f - f10);
        }
    }

    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.q(f10);
        }
    }

    class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f11 = swipeRefreshLayout.f22093y;
            swipeRefreshLayout.setAnimationProgress(f11 + ((-f11) * f10));
            SwipeRefreshLayout.this.q(f10);
        }
    }

    public interface i {
    }

    public interface j {
        void onRefresh();
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22068c = false;
        this.f22070e = -1.0f;
        this.f22074i = new int[2];
        this.f22076j = new int[2];
        this.f22078k = new int[2];
        this.f22086r = -1;
        this.f22091w = -1;
        this.f22075i0 = new a();
        this.f22077j0 = new f();
        this.f22079k0 = new g();
        this.f22069d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f22081m = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f22089u = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f22063J = (int) (displayMetrics.density * 40.0f);
        d();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f22054A = i10;
        this.f22070e = i10;
        this.f22072g = new F(this);
        this.f22073h = new C(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.f22063J;
        this.f22082n = i11;
        this.f22094z = i11;
        q(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f22053m0);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void A(Animation.AnimationListener animationListener) {
        this.f22090v.setVisibility(0);
        this.f22056C.setAlpha(255);
        b bVar = new b();
        this.f22057D = bVar;
        bVar.setDuration(this.f22081m);
        if (animationListener != null) {
            this.f22090v.b(animationListener);
        }
        this.f22090v.clearAnimation();
        this.f22090v.startAnimation(this.f22057D);
    }

    private void a(int i10, Animation.AnimationListener animationListener) {
        this.f22092x = i10;
        this.f22077j0.reset();
        this.f22077j0.setDuration(200L);
        this.f22077j0.setInterpolator(this.f22089u);
        if (animationListener != null) {
            this.f22090v.b(animationListener);
        }
        this.f22090v.clearAnimation();
        this.f22090v.startAnimation(this.f22077j0);
    }

    private void b(int i10, Animation.AnimationListener animationListener) {
        if (this.f22087s) {
            z(i10, animationListener);
            return;
        }
        this.f22092x = i10;
        this.f22079k0.reset();
        this.f22079k0.setDuration(200L);
        this.f22079k0.setInterpolator(this.f22089u);
        if (animationListener != null) {
            this.f22090v.b(animationListener);
        }
        this.f22090v.clearAnimation();
        this.f22090v.startAnimation(this.f22079k0);
    }

    private void d() {
        this.f22090v = new androidx.swiperefreshlayout.widget.a(getContext());
        androidx.swiperefreshlayout.widget.b bVar = new androidx.swiperefreshlayout.widget.b(getContext());
        this.f22056C = bVar;
        bVar.l(1);
        this.f22090v.setImageDrawable(this.f22056C);
        this.f22090v.setVisibility(8);
        addView(this.f22090v);
    }

    private void f() {
        if (this.f22066a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f22090v)) {
                    this.f22066a = childAt;
                    return;
                }
            }
        }
    }

    private void g(float f10) {
        if (f10 > this.f22070e) {
            t(true, true);
            return;
        }
        this.f22068c = false;
        this.f22056C.j(0.0f, 0.0f);
        b(this.f22082n, !this.f22087s ? new e() : null);
        this.f22056C.d(false);
    }

    private boolean h(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    private void m(float f10) {
        this.f22056C.d(true);
        float fMin = Math.min(1.0f, Math.abs(f10 / this.f22070e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.f22070e;
        int i10 = this.f22055B;
        if (i10 <= 0) {
            i10 = this.f22064V ? this.f22054A - this.f22094z : this.f22054A;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.f22094z + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.f22090v.getVisibility() != 0) {
            this.f22090v.setVisibility(0);
        }
        if (!this.f22087s) {
            this.f22090v.setScaleX(1.0f);
            this.f22090v.setScaleY(1.0f);
        }
        if (this.f22087s) {
            setAnimationProgress(Math.min(1.0f, f10 / this.f22070e));
        }
        if (f10 < this.f22070e) {
            if (this.f22056C.getAlpha() > 76 && !h(this.f22059F)) {
                x();
            }
        } else if (this.f22056C.getAlpha() < 255 && !h(this.f22060G)) {
            w();
        }
        this.f22056C.j(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.f22056C.e(Math.min(1.0f, fMax));
        this.f22056C.g((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.f22082n);
    }

    private void r(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f22086r) {
            this.f22086r = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void setColorViewAlpha(int i10) {
        this.f22090v.getBackground().setAlpha(i10);
        this.f22056C.setAlpha(i10);
    }

    private void t(boolean z10, boolean z11) {
        if (this.f22068c != z10) {
            this.f22062I = z11;
            f();
            this.f22068c = z10;
            if (z10) {
                a(this.f22082n, this.f22075i0);
            } else {
                y(this.f22075i0);
            }
        }
    }

    private Animation u(int i10, int i11) {
        d dVar = new d(i10, i11);
        dVar.setDuration(300L);
        this.f22090v.b(null);
        this.f22090v.clearAnimation();
        this.f22090v.startAnimation(dVar);
        return dVar;
    }

    private void v(float f10) {
        float f11 = this.f22084p;
        float f12 = f10 - f11;
        int i10 = this.f22069d;
        if (f12 <= i10 || this.f22085q) {
            return;
        }
        this.f22083o = f11 + i10;
        this.f22085q = true;
        this.f22056C.setAlpha(76);
    }

    private void w() {
        this.f22060G = u(this.f22056C.getAlpha(), 255);
    }

    private void x() {
        this.f22059F = u(this.f22056C.getAlpha(), 76);
    }

    private void z(int i10, Animation.AnimationListener animationListener) {
        this.f22092x = i10;
        this.f22093y = this.f22090v.getScaleX();
        h hVar = new h();
        this.f22061H = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.f22090v.b(animationListener);
        }
        this.f22090v.clearAnimation();
        this.f22090v.startAnimation(this.f22061H);
    }

    public boolean c() {
        View view = this.f22066a;
        return view instanceof ListView ? androidx.core.widget.g.a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f22073h.a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f22073h.b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f22073h.c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f22073h.f(i10, i11, i12, i13, iArr);
    }

    public void e(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        if (i14 == 0) {
            this.f22073h.e(i10, i11, i12, i13, iArr, i14, iArr2);
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f22091w;
        if (i12 < 0) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        return i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f22072g.a();
    }

    public int getProgressCircleDiameter() {
        return this.f22063J;
    }

    public int getProgressViewEndOffset() {
        return this.f22054A;
    }

    public int getProgressViewStartOffset() {
        return this.f22094z;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f22073h.j();
    }

    @Override // p159m0.D
    public void i(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f22073h.l();
    }

    @Override // p159m0.D
    public void j(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p159m0.D
    public void k(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    public boolean l() {
        return this.f22068c;
    }

    @Override // p159m0.E
    public void n(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i14 != 0) {
            return;
        }
        int i15 = iArr[1];
        e(i10, i11, i12, i13, this.f22076j, i14, iArr);
        int i16 = i13 - (iArr[1] - i15);
        int i17 = i16 == 0 ? i13 + this.f22076j[1] : i16;
        if (i17 >= 0 || c()) {
            return;
        }
        float fAbs = this.f22071f + Math.abs(i17);
        this.f22071f = fAbs;
        m(fAbs);
        iArr[1] = iArr[1] + i16;
    }

    @Override // p159m0.D
    public void o(View view, int i10, int i11, int i12, int i13, int i14) {
        n(view, i10, i11, i12, i13, i14, this.f22078k);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0058  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f22088t && actionMasked == 0) {
            this.f22088t = false;
        }
        if (!isEnabled() || this.f22088t || c() || this.f22068c || this.f22080l) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.f22094z - this.f22090v.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f22086r = pointerId;
            this.f22085q = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.f22084p = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.f22085q = false;
            this.f22086r = -1;
        } else if (actionMasked == 2) {
            int i10 = this.f22086r;
            if (i10 == -1) {
                Log.e(f22052l0, "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i10);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            v(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.f22085q = false;
            this.f22086r = -1;
        } else if (actionMasked == 6) {
            r(motionEvent);
        }
        return this.f22085q;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f22066a == null) {
            f();
        }
        View view = this.f22066a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f22090v.getMeasuredWidth();
        int measuredHeight2 = this.f22090v.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f22082n;
        this.f22090v.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f22066a == null) {
            f();
        }
        View view = this.f22066a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f22090v.measure(View.MeasureSpec.makeMeasureSpec(this.f22063J, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f22063J, 1073741824));
        this.f22091w = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.f22090v) {
                this.f22091w = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f22071f;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = (int) f10;
                    this.f22071f = 0.0f;
                } else {
                    this.f22071f = f10 - f11;
                    iArr[1] = i11;
                }
                m(this.f22071f);
            }
        }
        if (this.f22064V && i11 > 0 && this.f22071f == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.f22090v.setVisibility(8);
        }
        int[] iArr2 = this.f22074i;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        n(view, i10, i11, i12, i13, 0, this.f22078k);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f22072g.b(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.f22071f = 0.0f;
        this.f22080l = true;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.getSuperState());
        setRefreshing(kVar.f22105a);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        return new k(super.onSaveInstanceState(), this.f22068c);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.f22088t || this.f22068c || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f22072g.d(view);
        this.f22080l = false;
        float f10 = this.f22071f;
        if (f10 > 0.0f) {
            g(f10);
            this.f22071f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f22088t && actionMasked == 0) {
            this.f22088t = false;
        }
        if (!isEnabled() || this.f22088t || c() || this.f22068c || this.f22080l) {
            return false;
        }
        if (actionMasked == 0) {
            this.f22086r = motionEvent.getPointerId(0);
            this.f22085q = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f22086r);
                if (iFindPointerIndex < 0) {
                    Log.e(f22052l0, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f22085q) {
                    float y10 = (motionEvent.getY(iFindPointerIndex) - this.f22083o) * 0.5f;
                    this.f22085q = false;
                    g(y10);
                }
                this.f22086r = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f22086r);
                if (iFindPointerIndex2 < 0) {
                    Log.e(f22052l0, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y11 = motionEvent.getY(iFindPointerIndex2);
                v(y11);
                if (this.f22085q) {
                    float f10 = (y11 - this.f22083o) * 0.5f;
                    if (f10 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    m(f10);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(f22052l0, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f22086r = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    r(motionEvent);
                }
            }
        }
        return true;
    }

    @Override // p159m0.D
    public boolean p(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            return onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    void q(float f10) {
        int i10 = this.f22092x;
        setTargetOffsetTopAndBottom((i10 + ((int) ((this.f22094z - i10) * f10))) - this.f22090v.getTop());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent;
        View view = this.f22066a;
        if (view == null || Q.Q(view)) {
            super.requestDisallowInterceptTouchEvent(z10);
        } else {
            if (this.f22065W || (parent = getParent()) == null) {
                return;
            }
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    void s() {
        this.f22090v.clearAnimation();
        this.f22056C.stop();
        this.f22090v.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f22087s) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f22094z - this.f22082n);
        }
        this.f22082n = this.f22090v.getTop();
    }

    void setAnimationProgress(float f10) {
        this.f22090v.setScaleX(f10);
        this.f22090v.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        f();
        this.f22056C.f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = androidx.core.content.a.c(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f22070e = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        s();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z10) {
        this.f22065W = z10;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f22073h.m(z10);
    }

    public void setOnRefreshListener(j jVar) {
        this.f22067b = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.f22090v.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(getContext(), i10));
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.f22068c == z10) {
            t(z10, false);
            return;
        }
        this.f22068c = z10;
        setTargetOffsetTopAndBottom((!this.f22064V ? this.f22054A + this.f22094z : this.f22054A) - this.f22082n);
        this.f22062I = false;
        A(this.f22075i0);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.f22063J = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f22063J = (int) (displayMetrics.density * 40.0f);
            }
            this.f22090v.setImageDrawable(null);
            this.f22056C.l(i10);
            this.f22090v.setImageDrawable(this.f22056C);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.f22055B = i10;
    }

    void setTargetOffsetTopAndBottom(int i10) {
        this.f22090v.bringToFront();
        Q.V(this.f22090v, i10);
        this.f22082n = this.f22090v.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return this.f22073h.o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f22073h.q();
    }

    void y(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.f22058E = cVar;
        cVar.setDuration(150L);
        this.f22090v.b(animationListener);
        this.f22090v.clearAnimation();
        this.f22090v.startAnimation(this.f22058E);
    }

    static class k extends View.BaseSavedState {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f22105a;

        class a implements Parcelable.Creator<k> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public k[] newArray(int i10) {
                return new k[i10];
            }
        }

        k(Parcelable parcelable, boolean z10) {
            super(parcelable);
            this.f22105a = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f22105a ? (byte) 1 : (byte) 0);
        }

        k(Parcel parcel) {
            super(parcel);
            this.f22105a = parcel.readByte() != 0;
        }
    }

    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f22068c) {
                swipeRefreshLayout.s();
                return;
            }
            swipeRefreshLayout.f22056C.setAlpha(255);
            SwipeRefreshLayout.this.f22056C.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.f22062I && (jVar = swipeRefreshLayout2.f22067b) != null) {
                jVar.onRefresh();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.f22082n = swipeRefreshLayout3.f22090v.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f22087s) {
                return;
            }
            swipeRefreshLayout.y(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public void setOnChildScrollUpCallback(i iVar) {
    }
}
