package androidx.swiperefreshlayout.widget;

import Ta.B;
import Ta.C;
import Ta.D;
import Ta.E;
import Ta.F;
import Ta.Q;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements E, D, B {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final String f12700l0 = "SwipeRefreshLayout";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final int[] f12701m0 = {R.attr.enabled};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f12702A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    int f12703B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    androidx.swiperefreshlayout.widget.b f12704C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Animation f12705D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Animation f12706E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Animation f12707F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Animation f12708G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Animation f12709H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f12710I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f12711J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    boolean f12712V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f12713W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f12714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    j f12715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f12716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f12718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f12719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final F f12720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C f12721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f12722i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Animation.AnimationListener f12723i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f12724j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Animation f12725j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f12726k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Animation f12727k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f12728l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f12729m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f12730n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f12731o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f12732p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f12733q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f12734r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f12735s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f12736t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final DecelerateInterpolator f12737u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    androidx.swiperefreshlayout.widget.a f12738v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f12739w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f12740x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f12741y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f12742z;

    class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f5, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f5);
        }
    }

    class c extends Animation {
        c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f5, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f5);
        }
    }

    class d extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f12746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12747b;

        d(int i5, int i6) {
            this.f12746a = i5;
            this.f12747b = i6;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f5, Transformation transformation) {
            androidx.swiperefreshlayout.widget.b bVar = SwipeRefreshLayout.this.f12704C;
            int i5 = this.f12746a;
            bVar.setAlpha((int) (i5 + ((this.f12747b - i5) * f5)));
        }
    }

    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f5, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = !swipeRefreshLayout.f12712V ? swipeRefreshLayout.f12702A - Math.abs(swipeRefreshLayout.f12742z) : swipeRefreshLayout.f12702A;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i5 = swipeRefreshLayout2.f12740x;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i5 + ((int) ((iAbs - i5) * f5))) - swipeRefreshLayout2.f12738v.getTop());
            SwipeRefreshLayout.this.f12704C.e(1.0f - f5);
        }
    }

    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f5, Transformation transformation) {
            SwipeRefreshLayout.this.q(f5);
        }
    }

    class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f5, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f6 = swipeRefreshLayout.f12741y;
            swipeRefreshLayout.setAnimationProgress(f6 + ((-f6) * f5));
            SwipeRefreshLayout.this.q(f5);
        }
    }

    public interface i {
    }

    public interface j {
        void onRefresh();
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12716c = false;
        this.f12718e = -1.0f;
        this.f12722i = new int[2];
        this.f12724j = new int[2];
        this.f12726k = new int[2];
        this.f12734r = -1;
        this.f12739w = -1;
        this.f12723i0 = new a();
        this.f12725j0 = new f();
        this.f12727k0 = new g();
        this.f12717d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f12729m = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f12737u = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f12711J = (int) (displayMetrics.density * 40.0f);
        d();
        setChildrenDrawingOrderEnabled(true);
        int i5 = (int) (displayMetrics.density * 64.0f);
        this.f12702A = i5;
        this.f12718e = i5;
        this.f12720g = new F(this);
        this.f12721h = new C(this);
        setNestedScrollingEnabled(true);
        int i6 = -this.f12711J;
        this.f12730n = i6;
        this.f12742z = i6;
        q(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f12701m0);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void A(Animation.AnimationListener animationListener) {
        this.f12738v.setVisibility(0);
        this.f12704C.setAlpha(255);
        b bVar = new b();
        this.f12705D = bVar;
        bVar.setDuration(this.f12729m);
        if (animationListener != null) {
            this.f12738v.b(animationListener);
        }
        this.f12738v.clearAnimation();
        this.f12738v.startAnimation(this.f12705D);
    }

    private void a(int i5, Animation.AnimationListener animationListener) {
        this.f12740x = i5;
        this.f12725j0.reset();
        this.f12725j0.setDuration(200L);
        this.f12725j0.setInterpolator(this.f12737u);
        if (animationListener != null) {
            this.f12738v.b(animationListener);
        }
        this.f12738v.clearAnimation();
        this.f12738v.startAnimation(this.f12725j0);
    }

    private void b(int i5, Animation.AnimationListener animationListener) {
        if (this.f12735s) {
            z(i5, animationListener);
            return;
        }
        this.f12740x = i5;
        this.f12727k0.reset();
        this.f12727k0.setDuration(200L);
        this.f12727k0.setInterpolator(this.f12737u);
        if (animationListener != null) {
            this.f12738v.b(animationListener);
        }
        this.f12738v.clearAnimation();
        this.f12738v.startAnimation(this.f12727k0);
    }

    private void d() {
        this.f12738v = new androidx.swiperefreshlayout.widget.a(getContext());
        androidx.swiperefreshlayout.widget.b bVar = new androidx.swiperefreshlayout.widget.b(getContext());
        this.f12704C = bVar;
        bVar.l(1);
        this.f12738v.setImageDrawable(this.f12704C);
        this.f12738v.setVisibility(8);
        addView(this.f12738v);
    }

    private void f() {
        if (this.f12714a == null) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                if (!childAt.equals(this.f12738v)) {
                    this.f12714a = childAt;
                    return;
                }
            }
        }
    }

    private void g(float f5) {
        if (f5 > this.f12718e) {
            t(true, true);
            return;
        }
        this.f12716c = false;
        this.f12704C.j(0.0f, 0.0f);
        b(this.f12730n, !this.f12735s ? new e() : null);
        this.f12704C.d(false);
    }

    private boolean h(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    private void p(float f5) {
        this.f12704C.d(true);
        float fMin = Math.min(1.0f, Math.abs(f5 / this.f12718e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f5) - this.f12718e;
        int i5 = this.f12703B;
        if (i5 <= 0) {
            i5 = this.f12712V ? this.f12702A - this.f12742z : this.f12702A;
        }
        float f6 = i5;
        double dMax = Math.max(0.0f, Math.min(fAbs, f6 * 2.0f) / f6) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i6 = this.f12742z + ((int) ((f6 * fMin) + (f6 * fPow * 2.0f)));
        if (this.f12738v.getVisibility() != 0) {
            this.f12738v.setVisibility(0);
        }
        if (!this.f12735s) {
            this.f12738v.setScaleX(1.0f);
            this.f12738v.setScaleY(1.0f);
        }
        if (this.f12735s) {
            setAnimationProgress(Math.min(1.0f, f5 / this.f12718e));
        }
        if (f5 < this.f12718e) {
            if (this.f12704C.getAlpha() > 76 && !h(this.f12707F)) {
                x();
            }
        } else if (this.f12704C.getAlpha() < 255 && !h(this.f12708G)) {
            w();
        }
        this.f12704C.j(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.f12704C.e(Math.min(1.0f, fMax));
        this.f12704C.g((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i6 - this.f12730n);
    }

    private void r(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f12734r) {
            this.f12734r = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void setColorViewAlpha(int i5) {
        this.f12738v.getBackground().setAlpha(i5);
        this.f12704C.setAlpha(i5);
    }

    private void t(boolean z4, boolean z5) {
        if (this.f12716c != z4) {
            this.f12710I = z5;
            f();
            this.f12716c = z4;
            if (z4) {
                a(this.f12730n, this.f12723i0);
            } else {
                y(this.f12723i0);
            }
        }
    }

    private Animation u(int i5, int i6) {
        d dVar = new d(i5, i6);
        dVar.setDuration(300L);
        this.f12738v.b(null);
        this.f12738v.clearAnimation();
        this.f12738v.startAnimation(dVar);
        return dVar;
    }

    private void v(float f5) {
        float f6 = this.f12732p;
        float f7 = f5 - f6;
        int i5 = this.f12717d;
        if (f7 <= i5 || this.f12733q) {
            return;
        }
        this.f12731o = f6 + i5;
        this.f12733q = true;
        this.f12704C.setAlpha(76);
    }

    private void w() {
        this.f12708G = u(this.f12704C.getAlpha(), 255);
    }

    private void x() {
        this.f12707F = u(this.f12704C.getAlpha(), 76);
    }

    private void z(int i5, Animation.AnimationListener animationListener) {
        this.f12740x = i5;
        this.f12741y = this.f12738v.getScaleX();
        h hVar = new h();
        this.f12709H = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.f12738v.b(animationListener);
        }
        this.f12738v.clearAnimation();
        this.f12738v.startAnimation(this.f12709H);
    }

    public boolean c() {
        View view = this.f12714a;
        return view instanceof ListView ? androidx.core.widget.g.a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f5, float f6, boolean z4) {
        return this.f12721h.a(f5, f6, z4);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f5, float f6) {
        return this.f12721h.b(f5, f6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i5, int i6, int[] iArr, int[] iArr2) {
        return this.f12721h.c(i5, i6, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i5, int i6, int i7, int i8, int[] iArr) {
        return this.f12721h.f(i5, i6, i7, i8, iArr);
    }

    public void e(int i5, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        if (i9 == 0) {
            this.f12721h.e(i5, i6, i7, i8, iArr, i9, iArr2);
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i5, int i6) {
        int i7 = this.f12739w;
        if (i7 < 0) {
            return i6;
        }
        if (i6 == i5 - 1) {
            return i7;
        }
        return i6 >= i7 ? i6 + 1 : i6;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f12720g.a();
    }

    public int getProgressCircleDiameter() {
        return this.f12711J;
    }

    public int getProgressViewEndOffset() {
        return this.f12702A;
    }

    public int getProgressViewStartOffset() {
        return this.f12742z;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f12721h.j();
    }

    @Override // Ta.D
    public void i(View view, View view2, int i5, int i6) {
        if (i6 == 0) {
            onNestedScrollAccepted(view, view2, i5);
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f12721h.l();
    }

    @Override // Ta.D
    public void j(View view, int i5) {
        if (i5 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // Ta.D
    public void k(View view, int i5, int i6, int[] iArr, int i7) {
        if (i7 == 0) {
            onNestedPreScroll(view, i5, i6, iArr);
        }
    }

    public boolean l() {
        return this.f12716c;
    }

    @Override // Ta.E
    public void m(View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        if (i9 != 0) {
            return;
        }
        int i10 = iArr[1];
        e(i5, i6, i7, i8, this.f12724j, i9, iArr);
        int i11 = i8 - (iArr[1] - i10);
        int i12 = i11 == 0 ? i8 + this.f12724j[1] : i11;
        if (i12 >= 0 || c()) {
            return;
        }
        float fAbs = this.f12719f + Math.abs(i12);
        this.f12719f = fAbs;
        p(fAbs);
        iArr[1] = iArr[1] + i11;
    }

    @Override // Ta.D
    public void n(View view, int i5, int i6, int i7, int i8, int i9) {
        m(view, i5, i6, i7, i8, i9, this.f12726k);
    }

    @Override // Ta.D
    public boolean o(View view, View view2, int i5, int i6) {
        if (i6 == 0) {
            return onStartNestedScroll(view, view2, i5);
        }
        return false;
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
        if (this.f12736t && actionMasked == 0) {
            this.f12736t = false;
        }
        if (!isEnabled() || this.f12736t || c() || this.f12716c || this.f12728l) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.f12742z - this.f12738v.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f12734r = pointerId;
            this.f12733q = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.f12732p = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.f12733q = false;
            this.f12734r = -1;
        } else if (actionMasked == 2) {
            int i5 = this.f12734r;
            if (i5 == -1) {
                Log.e(f12700l0, "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i5);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            v(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.f12733q = false;
            this.f12734r = -1;
        } else if (actionMasked == 6) {
            r(motionEvent);
        }
        return this.f12733q;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f12714a == null) {
            f();
        }
        View view = this.f12714a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f12738v.getMeasuredWidth();
        int measuredHeight2 = this.f12738v.getMeasuredHeight();
        int i9 = measuredWidth / 2;
        int i10 = measuredWidth2 / 2;
        int i11 = this.f12730n;
        this.f12738v.layout(i9 - i10, i11, i9 + i10, measuredHeight2 + i11);
    }

    @Override // android.view.View
    public void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        if (this.f12714a == null) {
            f();
        }
        View view = this.f12714a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f12738v.measure(View.MeasureSpec.makeMeasureSpec(this.f12711J, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f12711J, 1073741824));
        this.f12739w = -1;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if (getChildAt(i7) == this.f12738v) {
                this.f12739w = i7;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f6, boolean z4) {
        return dispatchNestedFling(f5, f6, z4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f6) {
        return dispatchNestedPreFling(f5, f6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i5, int i6, int[] iArr) {
        if (i6 > 0) {
            float f5 = this.f12719f;
            if (f5 > 0.0f) {
                float f6 = i6;
                if (f6 > f5) {
                    iArr[1] = (int) f5;
                    this.f12719f = 0.0f;
                } else {
                    this.f12719f = f5 - f6;
                    iArr[1] = i6;
                }
                p(this.f12719f);
            }
        }
        if (this.f12712V && i6 > 0 && this.f12719f == 0.0f && Math.abs(i6 - iArr[1]) > 0) {
            this.f12738v.setVisibility(8);
        }
        int[] iArr2 = this.f12722i;
        if (dispatchNestedPreScroll(i5 - iArr[0], i6 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i5, int i6, int i7, int i8) {
        m(view, i5, i6, i7, i8, 0, this.f12726k);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i5) {
        this.f12720g.b(view, view2, i5);
        startNestedScroll(i5 & 2);
        this.f12719f = 0.0f;
        this.f12728l = true;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.getSuperState());
        setRefreshing(kVar.f12753a);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        return new k(super.onSaveInstanceState(), this.f12716c);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i5) {
        return (!isEnabled() || this.f12736t || this.f12716c || (i5 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f12720g.d(view);
        this.f12728l = false;
        float f5 = this.f12719f;
        if (f5 > 0.0f) {
            g(f5);
            this.f12719f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f12736t && actionMasked == 0) {
            this.f12736t = false;
        }
        if (!isEnabled() || this.f12736t || c() || this.f12716c || this.f12728l) {
            return false;
        }
        if (actionMasked == 0) {
            this.f12734r = motionEvent.getPointerId(0);
            this.f12733q = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f12734r);
                if (iFindPointerIndex < 0) {
                    Log.e(f12700l0, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f12733q) {
                    float y4 = (motionEvent.getY(iFindPointerIndex) - this.f12731o) * 0.5f;
                    this.f12733q = false;
                    g(y4);
                }
                this.f12734r = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f12734r);
                if (iFindPointerIndex2 < 0) {
                    Log.e(f12700l0, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y5 = motionEvent.getY(iFindPointerIndex2);
                v(y5);
                if (this.f12733q) {
                    float f5 = (y5 - this.f12731o) * 0.5f;
                    if (f5 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    p(f5);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(f12700l0, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f12734r = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    r(motionEvent);
                }
            }
        }
        return true;
    }

    void q(float f5) {
        int i5 = this.f12740x;
        setTargetOffsetTopAndBottom((i5 + ((int) ((this.f12742z - i5) * f5))) - this.f12738v.getTop());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z4) {
        ViewParent parent;
        View view = this.f12714a;
        if (view == null || Q.Q(view)) {
            super.requestDisallowInterceptTouchEvent(z4);
        } else {
            if (this.f12713W || (parent = getParent()) == null) {
                return;
            }
            parent.requestDisallowInterceptTouchEvent(z4);
        }
    }

    void s() {
        this.f12738v.clearAnimation();
        this.f12704C.stop();
        this.f12738v.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f12735s) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f12742z - this.f12730n);
        }
        this.f12730n = this.f12738v.getTop();
    }

    void setAnimationProgress(float f5) {
        this.f12738v.setScaleX(f5);
        this.f12738v.setScaleY(f5);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        f();
        this.f12704C.f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            iArr2[i5] = androidx.core.content.a.c(context, iArr[i5]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i5) {
        this.f12718e = i5;
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        if (z4) {
            return;
        }
        s();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z4) {
        this.f12713W = z4;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z4) {
        this.f12721h.m(z4);
    }

    public void setOnRefreshListener(j jVar) {
        this.f12715b = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i5) {
        setProgressBackgroundColorSchemeResource(i5);
    }

    public void setProgressBackgroundColorSchemeColor(int i5) {
        this.f12738v.setBackgroundColor(i5);
    }

    public void setProgressBackgroundColorSchemeResource(int i5) {
        setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(getContext(), i5));
    }

    public void setRefreshing(boolean z4) {
        if (!z4 || this.f12716c == z4) {
            t(z4, false);
            return;
        }
        this.f12716c = z4;
        setTargetOffsetTopAndBottom((!this.f12712V ? this.f12702A + this.f12742z : this.f12702A) - this.f12730n);
        this.f12710I = false;
        A(this.f12723i0);
    }

    public void setSize(int i5) {
        if (i5 == 0 || i5 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i5 == 0) {
                this.f12711J = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f12711J = (int) (displayMetrics.density * 40.0f);
            }
            this.f12738v.setImageDrawable(null);
            this.f12704C.l(i5);
            this.f12738v.setImageDrawable(this.f12704C);
        }
    }

    public void setSlingshotDistance(int i5) {
        this.f12703B = i5;
    }

    void setTargetOffsetTopAndBottom(int i5) {
        this.f12738v.bringToFront();
        Q.V(this.f12738v, i5);
        this.f12730n = this.f12738v.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i5) {
        return this.f12721h.o(i5);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f12721h.q();
    }

    void y(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.f12706E = cVar;
        cVar.setDuration(150L);
        this.f12738v.b(animationListener);
        this.f12738v.clearAnimation();
        this.f12738v.startAnimation(this.f12706E);
    }

    static class k extends View.BaseSavedState {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f12753a;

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
            public k[] newArray(int i5) {
                return new k[i5];
            }
        }

        k(Parcelable parcelable, boolean z4) {
            super(parcelable);
            this.f12753a = z4;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeByte(this.f12753a ? (byte) 1 : (byte) 0);
        }

        k(Parcel parcel) {
            super(parcel);
            this.f12753a = parcel.readByte() != 0;
        }
    }

    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f12716c) {
                swipeRefreshLayout.s();
                return;
            }
            swipeRefreshLayout.f12704C.setAlpha(255);
            SwipeRefreshLayout.this.f12704C.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.f12710I && (jVar = swipeRefreshLayout2.f12715b) != null) {
                jVar.onRefresh();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.f12730n = swipeRefreshLayout3.f12738v.getTop();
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
            if (swipeRefreshLayout.f12735s) {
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
