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
import androidx.core.view.l1;
import androidx.core.view.r0;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements q, androidx.core.view.a0, androidx.core.view.b0 {
    static final int[] G = {i.a.actionBarSize, R.attr.windowContentOverlay};
    private static final l1 H = new l1.a().d(m4.e.c(0, 1, 0, 1)).a();
    private static final Rect I = new Rect();
    ViewPropertyAnimator A;
    final AnimatorListenerAdapter B;
    private final Runnable C;
    private final Runnable D;
    private final androidx.core.view.c0 E;
    private final NoSystemUiLayoutFlagView F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ContentFrameLayout f1393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarContainer f1394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f1395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f1396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f1400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Rect f1403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f1404n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Rect f1405o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Rect f1406p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f1407q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Rect f1408r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Rect f1409s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Rect f1410t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private l1 f1411u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private l1 f1412v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private l1 f1413w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private l1 f1414x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f1415y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private OverScroller f1416z;

    private static final class NoSystemUiLayoutFlagView extends View {
        NoSystemUiLayoutFlagView(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f1400j = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f1400j = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.p();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f1394d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.p();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f1394d.animate().translationY(-ActionBarOverlayLayout.this.f1394d.getHeight()).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    public interface d {
        void a();

        void b();

        void c();

        void d();

        void e(boolean z5);

        void onWindowVisibilityChanged(int i6);
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i6, int i7) {
            super(i6, i7);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1392b = 0;
        this.f1403m = new Rect();
        this.f1404n = new Rect();
        this.f1405o = new Rect();
        this.f1406p = new Rect();
        this.f1407q = new Rect();
        this.f1408r = new Rect();
        this.f1409s = new Rect();
        this.f1410t = new Rect();
        l1 l1Var = l1.f7254b;
        this.f1411u = l1Var;
        this.f1412v = l1Var;
        this.f1413w = l1Var;
        this.f1414x = l1Var;
        this.B = new a();
        this.C = new b();
        this.D = new c();
        q(context);
        this.E = new androidx.core.view.c0(this);
        NoSystemUiLayoutFlagView noSystemUiLayoutFlagView = new NoSystemUiLayoutFlagView(context);
        this.F = noSystemUiLayoutFlagView;
        addView(noSystemUiLayoutFlagView);
    }

    private void j() {
        p();
        this.D.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private boolean k(View view, Rect rect, boolean z5, boolean z6, boolean z7, boolean z8) {
        boolean z9;
        e eVar = (e) view.getLayoutParams();
        if (z5) {
            int i6 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i7 = rect.left;
            if (i6 != i7) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i7;
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        if (z6) {
            int i8 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i9 = rect.top;
            if (i8 != i9) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i9;
                z9 = true;
            }
        }
        if (z8) {
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i11 = rect.right;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i11;
                z9 = true;
            }
        }
        if (z7) {
            int i12 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i13 = rect.bottom;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i13;
                return true;
            }
        }
        return z9;
    }

    private boolean l() {
        r0.f(this.F, H, this.f1406p);
        return !this.f1406p.equals(I);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private r o(View view) {
        if (view instanceof r) {
            return (r) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void q(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(G);
        this.f1391a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1396f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f1416z = new OverScroller(context);
    }

    private void s() {
        p();
        postDelayed(this.D, 600L);
    }

    private void t() {
        p();
        postDelayed(this.C, 600L);
    }

    private void v() {
        p();
        this.C.run();
    }

    private boolean w(float f6) {
        this.f1416z.fling(0, 0, 0, (int) f6, 0, 0, androidx.customview.widget.a.INVALID_ID, Integer.MAX_VALUE);
        return this.f1416z.getFinalY() > this.f1394d.getHeight();
    }

    @Override // androidx.appcompat.widget.q
    public boolean a() {
        u();
        return this.f1395e.a();
    }

    @Override // androidx.appcompat.widget.q
    public boolean b() {
        u();
        return this.f1395e.b();
    }

    @Override // androidx.appcompat.widget.q
    public boolean c() {
        u();
        return this.f1395e.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.q
    public boolean d() {
        u();
        return this.f1395e.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f1396f != null) {
            int bottom = this.f1394d.getVisibility() == 0 ? (int) (this.f1394d.getBottom() + this.f1394d.getTranslationY() + 0.5f) : 0;
            this.f1396f.setBounds(0, bottom, getWidth(), this.f1396f.getIntrinsicHeight() + bottom);
            this.f1396f.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.q
    public void e(Menu menu, androidx.appcompat.view.menu.k.a aVar) {
        u();
        this.f1395e.e(menu, aVar);
    }

    @Override // androidx.appcompat.widget.q
    public void f() {
        u();
        this.f1395e.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.q
    public boolean g() {
        u();
        return this.f1395e.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1394d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.E.a();
    }

    public CharSequence getTitle() {
        u();
        return this.f1395e.getTitle();
    }

    @Override // androidx.appcompat.widget.q
    public void h(int i6) {
        u();
        if (i6 == 2) {
            this.f1395e.k();
        } else if (i6 == 5) {
            this.f1395e.o();
        } else {
            if (i6 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.q
    public void i() {
        u();
        this.f1395e.m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        u();
        l1 l1VarG = l1.G(windowInsets, this);
        boolean zK = k(this.f1394d, new Rect(l1VarG.l(), l1VarG.n(), l1VarG.m(), l1VarG.k()), true, true, false, true);
        r0.f(this, l1VarG, this.f1403m);
        Rect rect = this.f1403m;
        l1 l1VarQ = l1VarG.q(rect.left, rect.top, rect.right, rect.bottom);
        this.f1411u = l1VarQ;
        boolean z5 = true;
        if (!this.f1412v.equals(l1VarQ)) {
            this.f1412v = this.f1411u;
            zK = true;
        }
        if (this.f1404n.equals(this.f1403m)) {
            z5 = zK;
        } else {
            this.f1404n.set(this.f1403m);
        }
        if (z5) {
            requestLayout();
        }
        return l1VarG.a().c().b().E();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        q(getContext());
        r0.k0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i11 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i11, i12, measuredWidth + i11, measuredHeight + i12);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int measuredHeight;
        u();
        measureChildWithMargins(this.f1394d, i6, 0, i7, 0);
        e eVar = (e) this.f1394d.getLayoutParams();
        int iMax = Math.max(0, this.f1394d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f1394d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1394d.getMeasuredState());
        boolean z5 = (r0.N(this) & 256) != 0;
        if (z5) {
            measuredHeight = this.f1391a;
            if (this.f1398h && this.f1394d.getTabContainer() != null) {
                measuredHeight += this.f1391a;
            }
        } else {
            measuredHeight = this.f1394d.getVisibility() != 8 ? this.f1394d.getMeasuredHeight() : 0;
        }
        this.f1405o.set(this.f1403m);
        this.f1413w = this.f1411u;
        if (this.f1397g || z5 || !l()) {
            this.f1413w = new l1.a(this.f1413w).d(m4.e.c(this.f1413w.l(), this.f1413w.n() + measuredHeight, this.f1413w.m(), this.f1413w.k())).a();
        } else {
            Rect rect = this.f1405o;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f1413w = this.f1413w.q(0, measuredHeight, 0, 0);
        }
        k(this.f1393c, this.f1405o, true, true, true, true);
        if (!this.f1414x.equals(this.f1413w)) {
            l1 l1Var = this.f1413w;
            this.f1414x = l1Var;
            r0.g(this.f1393c, l1Var);
        }
        measureChildWithMargins(this.f1393c, i6, 0, i7, 0);
        e eVar2 = (e) this.f1393c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f1393c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f1393c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1393c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i6, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        if (!this.f1399i || !z5) {
            return false;
        }
        if (w(f7)) {
            j();
        } else {
            v();
        }
        this.f1400j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
    }

    @Override // androidx.core.view.b0
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        onNestedScroll(view, i6, i7, i8, i9, i10);
    }

    @Override // androidx.core.view.a0
    public void onNestedScrollAccepted(View view, View view2, int i6, int i7) {
        if (i7 == 0) {
            onNestedScrollAccepted(view, view2, i6);
        }
    }

    @Override // androidx.core.view.a0
    public boolean onStartNestedScroll(View view, View view2, int i6, int i7) {
        return i7 == 0 && onStartNestedScroll(view, view2, i6);
    }

    @Override // androidx.core.view.a0
    public void onStopNestedScroll(View view, int i6) {
        if (i6 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i6) {
        super.onWindowSystemUiVisibilityChanged(i6);
        u();
        int i7 = this.f1402l ^ i6;
        this.f1402l = i6;
        boolean z5 = (i6 & 4) == 0;
        boolean z6 = (i6 & 256) != 0;
        d dVar = this.f1415y;
        if (dVar != null) {
            dVar.e(!z6);
            if (z5 || !z6) {
                this.f1415y.a();
            } else {
                this.f1415y.c();
            }
        }
        if ((i7 & 256) == 0 || this.f1415y == null) {
            return;
        }
        r0.k0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        this.f1392b = i6;
        d dVar = this.f1415y;
        if (dVar != null) {
            dVar.onWindowVisibilityChanged(i6);
        }
    }

    void p() {
        removeCallbacks(this.C);
        removeCallbacks(this.D);
        ViewPropertyAnimator viewPropertyAnimator = this.A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean r() {
        return this.f1397g;
    }

    public void setActionBarHideOffset(int i6) {
        p();
        this.f1394d.setTranslationY(-Math.max(0, Math.min(i6, this.f1394d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f1415y = dVar;
        if (getWindowToken() != null) {
            this.f1415y.onWindowVisibilityChanged(this.f1392b);
            int i6 = this.f1402l;
            if (i6 != 0) {
                onWindowSystemUiVisibilityChanged(i6);
                r0.k0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z5) {
        this.f1398h = z5;
    }

    public void setHideOnContentScrollEnabled(boolean z5) {
        if (z5 != this.f1399i) {
            this.f1399i = z5;
            if (z5) {
                return;
            }
            p();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i6) {
        u();
        this.f1395e.setIcon(i6);
    }

    public void setLogo(int i6) {
        u();
        this.f1395e.u(i6);
    }

    public void setOverlayMode(boolean z5) {
        this.f1397g = z5;
    }

    public void setShowingForActionMode(boolean z5) {
    }

    public void setUiOptions(int i6) {
    }

    @Override // androidx.appcompat.widget.q
    public void setWindowCallback(Window.Callback callback) {
        u();
        this.f1395e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.q
    public void setWindowTitle(CharSequence charSequence) {
        u();
        this.f1395e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void u() {
        if (this.f1393c == null) {
            this.f1393c = (ContentFrameLayout) findViewById(i.f.action_bar_activity_content);
            this.f1394d = (ActionBarContainer) findViewById(i.f.action_bar_container);
            this.f1395e = o(findViewById(i.f.action_bar));
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    @Override // androidx.core.view.a0
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr, int i8) {
        if (i8 == 0) {
            onNestedPreScroll(view, i6, i7, iArr);
        }
    }

    @Override // androidx.core.view.a0
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10) {
        if (i10 == 0) {
            onNestedScroll(view, i6, i7, i8, i9);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        this.E.b(view, view2, i6);
        this.f1401k = getActionBarHideOffset();
        p();
        d dVar = this.f1415y;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        if ((i6 & 2) == 0 || this.f1394d.getVisibility() != 0) {
            return false;
        }
        return this.f1399i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f1399i && !this.f1400j) {
            if (this.f1401k <= this.f1394d.getHeight()) {
                t();
            } else {
                s();
            }
        }
        d dVar = this.f1415y;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        int i10 = this.f1401k + i7;
        this.f1401k = i10;
        setActionBarHideOffset(i10);
    }

    public void setIcon(Drawable drawable) {
        u();
        this.f1395e.setIcon(drawable);
    }
}
