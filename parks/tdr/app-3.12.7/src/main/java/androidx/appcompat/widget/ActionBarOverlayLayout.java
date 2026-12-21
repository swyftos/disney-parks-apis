package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements E, p159m0.D, p159m0.E {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    static final int[] f15874F = {R$attr.actionBarSize, R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    ViewPropertyAnimator f15875A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final AnimatorListenerAdapter f15876B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Runnable f15877C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Runnable f15878D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final p159m0.F f15879E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ContentFrameLayout f15882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarContainer f15883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private F f15884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f15885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f15886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f15887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f15888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f15889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f15890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15891l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f15892m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f15893n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Rect f15894o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Rect f15895p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f15896q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Rect f15897r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Rect f15898s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Rect f15899t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p159m0.f0 f15900u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p159m0.f0 f15901v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p159m0.f0 f15902w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p159m0.f0 f15903x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f15904y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private OverScroller f15905z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f15875A = null;
            actionBarOverlayLayout.f15890k = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f15875A = null;
            actionBarOverlayLayout.f15890k = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f15875A = actionBarOverlayLayout.f15883d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f15876B);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f15875A = actionBarOverlayLayout.f15883d.animate().translationY(-ActionBarOverlayLayout.this.f15883d.getHeight()).setListener(ActionBarOverlayLayout.this.f15876B);
        }
    }

    public interface d {
        void a();

        void b(int i10);

        void c();

        void d(boolean z10);

        void e();

        void f();
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i10, int i11) {
            super(i10, i11);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15881b = 0;
        this.f15893n = new Rect();
        this.f15894o = new Rect();
        this.f15895p = new Rect();
        this.f15896q = new Rect();
        this.f15897r = new Rect();
        this.f15898s = new Rect();
        this.f15899t = new Rect();
        p159m0.f0 f0Var = p159m0.f0.f47739b;
        this.f15900u = f0Var;
        this.f15901v = f0Var;
        this.f15902w = f0Var;
        this.f15903x = f0Var;
        this.f15876B = new a();
        this.f15877C = new b();
        this.f15878D = new c();
        v(context);
        this.f15879E = new p159m0.F(this);
    }

    private void A() {
        u();
        this.f15877C.run();
    }

    private boolean B(float f10) {
        this.f15905z.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f15905z.getFinalY() > this.f15883d.getHeight();
    }

    private void m() {
        u();
        this.f15878D.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private boolean q(View view, Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        e eVar = (e) view.getLayoutParams();
        if (z10) {
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            z14 = false;
        }
        if (z11) {
            int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i13 = rect.top;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
                z14 = true;
            }
        }
        if (z13) {
            int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i15 = rect.right;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
                z14 = true;
            }
        }
        if (z12) {
            int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                return true;
            }
        }
        return z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private F t(View view) {
        if (view instanceof F) {
            return (F) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void v(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f15874F);
        this.f15880a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f15885f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f15886g = context.getApplicationInfo().targetSdkVersion < 19;
        this.f15905z = new OverScroller(context);
    }

    private void x() {
        u();
        postDelayed(this.f15878D, 600L);
    }

    private void y() {
        u();
        postDelayed(this.f15877C, 600L);
    }

    @Override // androidx.appcompat.widget.E
    public boolean a() {
        z();
        return this.f15884e.a();
    }

    @Override // androidx.appcompat.widget.E
    public boolean b() {
        z();
        return this.f15884e.b();
    }

    @Override // androidx.appcompat.widget.E
    public boolean c() {
        z();
        return this.f15884e.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.E
    public void d(Menu menu, androidx.appcompat.view.menu.m.a aVar) {
        z();
        this.f15884e.d(menu, aVar);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f15885f == null || this.f15886g) {
            return;
        }
        int bottom = this.f15883d.getVisibility() == 0 ? (int) (this.f15883d.getBottom() + this.f15883d.getTranslationY() + 0.5f) : 0;
        this.f15885f.setBounds(0, bottom, getWidth(), this.f15885f.getIntrinsicHeight() + bottom);
        this.f15885f.draw(canvas);
    }

    @Override // androidx.appcompat.widget.E
    public boolean e() {
        z();
        return this.f15884e.e();
    }

    @Override // androidx.appcompat.widget.E
    public void f() {
        z();
        this.f15884e.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.E
    public boolean g() {
        z();
        return this.f15884e.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f15883d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f15879E.a();
    }

    public CharSequence getTitle() {
        z();
        return this.f15884e.getTitle();
    }

    @Override // androidx.appcompat.widget.E
    public void h(int i10) {
        z();
        if (i10 == 2) {
            this.f15884e.o();
        } else if (i10 == 5) {
            this.f15884e.w();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // p159m0.D
    public void i(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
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

    @Override // androidx.appcompat.widget.E
    public void l() {
        z();
        this.f15884e.q();
    }

    @Override // p159m0.E
    public void n(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        o(view, i10, i11, i12, i13, i14);
    }

    @Override // p159m0.D
    public void o(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        z();
        p159m0.f0 f0VarV = p159m0.f0.v(windowInsets, this);
        boolean zQ = q(this.f15883d, new Rect(f0VarV.i(), f0VarV.k(), f0VarV.j(), f0VarV.h()), true, true, false, true);
        p159m0.Q.f(this, f0VarV, this.f15893n);
        Rect rect = this.f15893n;
        p159m0.f0 f0VarL = f0VarV.l(rect.left, rect.top, rect.right, rect.bottom);
        this.f15900u = f0VarL;
        boolean z10 = true;
        if (!this.f15901v.equals(f0VarL)) {
            this.f15901v = this.f15900u;
            zQ = true;
        }
        if (this.f15894o.equals(this.f15893n)) {
            z10 = zQ;
        } else {
            this.f15894o.set(this.f15893n);
        }
        if (z10) {
            requestLayout();
        }
        return f0VarV.a().c().b().t();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v(getContext());
        p159m0.Q.h0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredHeight;
        z();
        measureChildWithMargins(this.f15883d, i10, 0, i11, 0);
        e eVar = (e) this.f15883d.getLayoutParams();
        int iMax = Math.max(0, this.f15883d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f15883d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f15883d.getMeasuredState());
        boolean z10 = (p159m0.Q.H(this) & 256) != 0;
        if (z10) {
            measuredHeight = this.f15880a;
            if (this.f15888i && this.f15883d.getTabContainer() != null) {
                measuredHeight += this.f15880a;
            }
        } else {
            measuredHeight = this.f15883d.getVisibility() != 8 ? this.f15883d.getMeasuredHeight() : 0;
        }
        this.f15895p.set(this.f15893n);
        p159m0.f0 f0Var = this.f15900u;
        this.f15902w = f0Var;
        if (this.f15887h || z10) {
            this.f15902w = new m0.f0.a(this.f15902w).d(p015b0.f.b(f0Var.i(), this.f15902w.k() + measuredHeight, this.f15902w.j(), this.f15902w.h())).a();
        } else {
            Rect rect = this.f15895p;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f15902w = f0Var.l(0, measuredHeight, 0, 0);
        }
        q(this.f15882c, this.f15895p, true, true, true, true);
        if (!this.f15903x.equals(this.f15902w)) {
            p159m0.f0 f0Var2 = this.f15902w;
            this.f15903x = f0Var2;
            p159m0.Q.g(this.f15882c, f0Var2);
        }
        measureChildWithMargins(this.f15882c, i10, 0, i11, 0);
        e eVar2 = (e) this.f15882c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f15882c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f15882c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f15882c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f15889j || !z10) {
            return false;
        }
        if (B(f11)) {
            m();
        } else {
            A();
        }
        this.f15890k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f15891l + i11;
        this.f15891l = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f15879E.b(view, view2, i10);
        this.f15891l = getActionBarHideOffset();
        u();
        d dVar = this.f15904y;
        if (dVar != null) {
            dVar.f();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f15883d.getVisibility() != 0) {
            return false;
        }
        return this.f15889j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f15889j && !this.f15890k) {
            if (this.f15891l <= this.f15883d.getHeight()) {
                y();
            } else {
                x();
            }
        }
        d dVar = this.f15904y;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        z();
        int i11 = this.f15892m ^ i10;
        this.f15892m = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & 256) != 0;
        d dVar = this.f15904y;
        if (dVar != null) {
            dVar.d(!z11);
            if (z10 || !z11) {
                this.f15904y.a();
            } else {
                this.f15904y.e();
            }
        }
        if ((i11 & 256) == 0 || this.f15904y == null) {
            return;
        }
        p159m0.Q.h0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f15881b = i10;
        d dVar = this.f15904y;
        if (dVar != null) {
            dVar.b(i10);
        }
    }

    @Override // p159m0.D
    public boolean p(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public void setActionBarHideOffset(int i10) {
        u();
        this.f15883d.setTranslationY(-Math.max(0, Math.min(i10, this.f15883d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f15904y = dVar;
        if (getWindowToken() != null) {
            this.f15904y.b(this.f15881b);
            int i10 = this.f15892m;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                p159m0.Q.h0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f15888i = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f15889j) {
            this.f15889j = z10;
            if (z10) {
                return;
            }
            u();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        z();
        this.f15884e.setIcon(i10);
    }

    public void setLogo(int i10) {
        z();
        this.f15884e.s(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f15887h = z10;
        this.f15886g = z10 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    @Override // androidx.appcompat.widget.E
    public void setWindowCallback(Window.Callback callback) {
        z();
        this.f15884e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.E
    public void setWindowTitle(CharSequence charSequence) {
        z();
        this.f15884e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void u() {
        removeCallbacks(this.f15877C);
        removeCallbacks(this.f15878D);
        ViewPropertyAnimator viewPropertyAnimator = this.f15875A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean w() {
        return this.f15887h;
    }

    void z() {
        if (this.f15882c == null) {
            this.f15882c = (ContentFrameLayout) findViewById(R$id.action_bar_activity_content);
            this.f15883d = (ActionBarContainer) findViewById(R$id.action_bar_container);
            this.f15884e = t(findViewById(R$id.action_bar));
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        z();
        this.f15884e.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }
}
