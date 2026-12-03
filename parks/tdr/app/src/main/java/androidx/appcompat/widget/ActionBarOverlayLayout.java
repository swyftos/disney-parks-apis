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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements E, Ta.D, Ta.E {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    static final int[] f6522F = {R$attr.actionBarSize, R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    ViewPropertyAnimator f6523A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final AnimatorListenerAdapter f6524B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Runnable f6525C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Runnable f6526D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Ta.F f6527E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ContentFrameLayout f6530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarContainer f6531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private F f6532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f6533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6536i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6537j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f6538k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6539l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6540m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f6541n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Rect f6542o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Rect f6543p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f6544q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Rect f6545r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Rect f6546s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Rect f6547t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Ta.f0 f6548u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Ta.f0 f6549v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Ta.f0 f6550w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Ta.f0 f6551x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f6552y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private OverScroller f6553z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f6523A = null;
            actionBarOverlayLayout.f6538k = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f6523A = null;
            actionBarOverlayLayout.f6538k = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f6523A = actionBarOverlayLayout.f6531d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f6524B);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f6523A = actionBarOverlayLayout.f6531d.animate().translationY(-ActionBarOverlayLayout.this.f6531d.getHeight()).setListener(ActionBarOverlayLayout.this.f6524B);
        }
    }

    public interface d {
        void a();

        void b(int i5);

        void c();

        void d(boolean z4);

        void e();

        void f();
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i5, int i6) {
            super(i5, i6);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6529b = 0;
        this.f6541n = new Rect();
        this.f6542o = new Rect();
        this.f6543p = new Rect();
        this.f6544q = new Rect();
        this.f6545r = new Rect();
        this.f6546s = new Rect();
        this.f6547t = new Rect();
        Ta.f0 f0Var = Ta.f0.f18994b;
        this.f6548u = f0Var;
        this.f6549v = f0Var;
        this.f6550w = f0Var;
        this.f6551x = f0Var;
        this.f6524B = new a();
        this.f6525C = new b();
        this.f6526D = new c();
        v(context);
        this.f6527E = new Ta.F(this);
    }

    private void A() {
        u();
        this.f6525C.run();
    }

    private boolean B(float f5) {
        this.f6553z.fling(0, 0, 0, (int) f5, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f6553z.getFinalY() > this.f6531d.getHeight();
    }

    private void p() {
        u();
        this.f6526D.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private boolean q(View view, Rect rect, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8;
        e eVar = (e) view.getLayoutParams();
        if (z4) {
            int i5 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i6 = rect.left;
            if (i5 != i6) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i6;
                z8 = true;
            } else {
                z8 = false;
            }
        } else {
            z8 = false;
        }
        if (z5) {
            int i7 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i8 = rect.top;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i8;
                z8 = true;
            }
        }
        if (z7) {
            int i9 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i10 = rect.right;
            if (i9 != i10) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i10;
                z8 = true;
            }
        }
        if (z6) {
            int i11 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i12 = rect.bottom;
            if (i11 != i12) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i12;
                return true;
            }
        }
        return z8;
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
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f6522F);
        this.f6528a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f6533f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f6534g = context.getApplicationInfo().targetSdkVersion < 19;
        this.f6553z = new OverScroller(context);
    }

    private void x() {
        u();
        postDelayed(this.f6526D, 600L);
    }

    private void y() {
        u();
        postDelayed(this.f6525C, 600L);
    }

    @Override // androidx.appcompat.widget.E
    public boolean a() {
        z();
        return this.f6532e.a();
    }

    @Override // androidx.appcompat.widget.E
    public boolean b() {
        z();
        return this.f6532e.b();
    }

    @Override // androidx.appcompat.widget.E
    public boolean c() {
        z();
        return this.f6532e.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.E
    public void d(Menu menu, androidx.appcompat.view.menu.m.a aVar) {
        z();
        this.f6532e.d(menu, aVar);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f6533f == null || this.f6534g) {
            return;
        }
        int bottom = this.f6531d.getVisibility() == 0 ? (int) (this.f6531d.getBottom() + this.f6531d.getTranslationY() + 0.5f) : 0;
        this.f6533f.setBounds(0, bottom, getWidth(), this.f6533f.getIntrinsicHeight() + bottom);
        this.f6533f.draw(canvas);
    }

    @Override // androidx.appcompat.widget.E
    public boolean e() {
        z();
        return this.f6532e.e();
    }

    @Override // androidx.appcompat.widget.E
    public void f() {
        z();
        this.f6532e.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.E
    public boolean g() {
        z();
        return this.f6532e.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f6531d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f6527E.a();
    }

    public CharSequence getTitle() {
        z();
        return this.f6532e.getTitle();
    }

    @Override // androidx.appcompat.widget.E
    public void h(int i5) {
        z();
        if (i5 == 2) {
            this.f6532e.o();
        } else if (i5 == 5) {
            this.f6532e.w();
        } else {
            if (i5 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // Ta.D
    public void i(View view, View view2, int i5, int i6) {
        if (i6 == 0) {
            onNestedScrollAccepted(view, view2, i5);
        }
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

    @Override // androidx.appcompat.widget.E
    public void l() {
        z();
        this.f6532e.q();
    }

    @Override // Ta.E
    public void m(View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        n(view, i5, i6, i7, i8, i9);
    }

    @Override // Ta.D
    public void n(View view, int i5, int i6, int i7, int i8, int i9) {
        if (i9 == 0) {
            onNestedScroll(view, i5, i6, i7, i8);
        }
    }

    @Override // Ta.D
    public boolean o(View view, View view2, int i5, int i6) {
        return i6 == 0 && onStartNestedScroll(view, view2, i5);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        z();
        Ta.f0 f0VarV = Ta.f0.v(windowInsets, this);
        boolean zQ = q(this.f6531d, new Rect(f0VarV.i(), f0VarV.k(), f0VarV.j(), f0VarV.h()), true, true, false, true);
        Ta.Q.f(this, f0VarV, this.f6541n);
        Rect rect = this.f6541n;
        Ta.f0 f0VarL = f0VarV.l(rect.left, rect.top, rect.right, rect.bottom);
        this.f6548u = f0VarL;
        boolean z4 = true;
        if (!this.f6549v.equals(f0VarL)) {
            this.f6549v = this.f6548u;
            zQ = true;
        }
        if (this.f6542o.equals(this.f6541n)) {
            z4 = zQ;
        } else {
            this.f6542o.set(this.f6541n);
        }
        if (z4) {
            requestLayout();
        }
        return f0VarV.a().c().b().t();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v(getContext());
        Ta.Q.h0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i11 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i10, i11, measuredWidth + i10, measuredHeight + i11);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        int measuredHeight;
        z();
        measureChildWithMargins(this.f6531d, i5, 0, i6, 0);
        e eVar = (e) this.f6531d.getLayoutParams();
        int iMax = Math.max(0, this.f6531d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f6531d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f6531d.getMeasuredState());
        boolean z4 = (Ta.Q.H(this) & 256) != 0;
        if (z4) {
            measuredHeight = this.f6528a;
            if (this.f6536i && this.f6531d.getTabContainer() != null) {
                measuredHeight += this.f6528a;
            }
        } else {
            measuredHeight = this.f6531d.getVisibility() != 8 ? this.f6531d.getMeasuredHeight() : 0;
        }
        this.f6543p.set(this.f6541n);
        Ta.f0 f0Var = this.f6548u;
        this.f6550w = f0Var;
        if (this.f6535h || z4) {
            this.f6550w = new n0.f0.a(this.f6550w).d(p012c0.f.b(f0Var.i(), this.f6550w.k() + measuredHeight, this.f6550w.j(), this.f6550w.h())).a();
        } else {
            Rect rect = this.f6543p;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f6550w = f0Var.l(0, measuredHeight, 0, 0);
        }
        q(this.f6530c, this.f6543p, true, true, true, true);
        if (!this.f6551x.equals(this.f6550w)) {
            Ta.f0 f0Var2 = this.f6550w;
            this.f6551x = f0Var2;
            Ta.Q.g(this.f6530c, f0Var2);
        }
        measureChildWithMargins(this.f6530c, i5, 0, i6, 0);
        e eVar2 = (e) this.f6530c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f6530c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f6530c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f6530c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i5, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i6, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f6, boolean z4) {
        if (!this.f6537j || !z4) {
            return false;
        }
        if (B(f6)) {
            p();
        } else {
            A();
        }
        this.f6538k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f6) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i5, int i6, int i7, int i8) {
        int i9 = this.f6539l + i6;
        this.f6539l = i9;
        setActionBarHideOffset(i9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i5) {
        this.f6527E.b(view, view2, i5);
        this.f6539l = getActionBarHideOffset();
        u();
        d dVar = this.f6552y;
        if (dVar != null) {
            dVar.f();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i5) {
        if ((i5 & 2) == 0 || this.f6531d.getVisibility() != 0) {
            return false;
        }
        return this.f6537j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f6537j && !this.f6538k) {
            if (this.f6539l <= this.f6531d.getHeight()) {
                y();
            } else {
                x();
            }
        }
        d dVar = this.f6552y;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i5) {
        super.onWindowSystemUiVisibilityChanged(i5);
        z();
        int i6 = this.f6540m ^ i5;
        this.f6540m = i5;
        boolean z4 = (i5 & 4) == 0;
        boolean z5 = (i5 & 256) != 0;
        d dVar = this.f6552y;
        if (dVar != null) {
            dVar.d(!z5);
            if (z4 || !z5) {
                this.f6552y.a();
            } else {
                this.f6552y.e();
            }
        }
        if ((i6 & 256) == 0 || this.f6552y == null) {
            return;
        }
        Ta.Q.h0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i5) {
        super.onWindowVisibilityChanged(i5);
        this.f6529b = i5;
        d dVar = this.f6552y;
        if (dVar != null) {
            dVar.b(i5);
        }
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

    public void setActionBarHideOffset(int i5) {
        u();
        this.f6531d.setTranslationY(-Math.max(0, Math.min(i5, this.f6531d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f6552y = dVar;
        if (getWindowToken() != null) {
            this.f6552y.b(this.f6529b);
            int i5 = this.f6540m;
            if (i5 != 0) {
                onWindowSystemUiVisibilityChanged(i5);
                Ta.Q.h0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z4) {
        this.f6536i = z4;
    }

    public void setHideOnContentScrollEnabled(boolean z4) {
        if (z4 != this.f6537j) {
            this.f6537j = z4;
            if (z4) {
                return;
            }
            u();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i5) {
        z();
        this.f6532e.setIcon(i5);
    }

    public void setLogo(int i5) {
        z();
        this.f6532e.s(i5);
    }

    public void setOverlayMode(boolean z4) {
        this.f6535h = z4;
        this.f6534g = z4 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    @Override // androidx.appcompat.widget.E
    public void setWindowCallback(Window.Callback callback) {
        z();
        this.f6532e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.E
    public void setWindowTitle(CharSequence charSequence) {
        z();
        this.f6532e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void u() {
        removeCallbacks(this.f6525C);
        removeCallbacks(this.f6526D);
        ViewPropertyAnimator viewPropertyAnimator = this.f6523A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean w() {
        return this.f6535h;
    }

    void z() {
        if (this.f6530c == null) {
            this.f6530c = (ContentFrameLayout) findViewById(R$id.action_bar_activity_content);
            this.f6531d = (ActionBarContainer) findViewById(R$id.action_bar_container);
            this.f6532e = t(findViewById(R$id.action_bar));
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        z();
        this.f6532e.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z4) {
    }

    public void setUiOptions(int i5) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i5, int i6, int[] iArr) {
    }
}
