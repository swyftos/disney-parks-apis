package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.d0;
import androidx.core.view.l1;
import androidx.core.view.r0;
import bb0.h;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.internal.i;
import qa0.l;
import qa0.m;

/* JADX INFO: loaded from: classes30.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    private static final int L = l.Widget_Design_CollapsingToolbar;
    private AppBarLayout.h A;
    int B;
    private int C;
    private int D;
    l1 E;
    private int F;
    private boolean G;
    private int H;
    private int I;
    private boolean J;
    private int K;
    private boolean a;
    private int b;
    private ViewGroup c;
    private View d;
    private View e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private final Rect k;
    final com.google.android.material.internal.a l;
    final com.google.android.material.internal.a m;
    final ya0.a n;
    private boolean o;
    private boolean p;
    private final int q;
    private Drawable r;
    Drawable s;
    private int t;
    private boolean u;
    private ValueAnimator v;
    private long w;
    private final TimeInterpolator x;
    private final TimeInterpolator y;
    private int z;

    class a implements d0 {
        a() {
        }

        public l1 a(View view, l1 l1Var) {
            return CollapsingToolbarLayout.this.p(l1Var);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    private class d implements AppBarLayout.h {
        d() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.b
        public void a(AppBarLayout appBarLayout, int i) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.B = i;
            l1 l1Var = collapsingToolbarLayout.E;
            int iN = l1Var != null ? l1Var.n() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                c cVar = (c) childAt.getLayoutParams();
                f fVarL = CollapsingToolbarLayout.l(childAt);
                int i3 = cVar.a;
                if (i3 == 1) {
                    fVarL.f(r4.a.c(-i, 0, CollapsingToolbarLayout.this.i(childAt)));
                } else if (i3 == 2) {
                    fVarL.f(Math.round((-i) * cVar.b));
                }
            }
            CollapsingToolbarLayout.this.w();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.s != null && iN > 0) {
                collapsingToolbarLayout2.postInvalidateOnAnimation();
            }
            int height = CollapsingToolbarLayout.this.getHeight();
            int minimumHeight = (height - CollapsingToolbarLayout.this.getMinimumHeight()) - iN;
            int scrimVisibleHeightTrigger = height - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger();
            int i4 = CollapsingToolbarLayout.this.B + minimumHeight;
            float f = minimumHeight;
            float fAbs = Math.abs(i) / f;
            float f2 = scrimVisibleHeightTrigger / f;
            CollapsingToolbarLayout.this.l.F0(Math.min(1.0f, f2));
            CollapsingToolbarLayout.this.l.q0(i4);
            CollapsingToolbarLayout.this.l.D0(fAbs);
            CollapsingToolbarLayout.this.m.F0(Math.min(1.0f, f2));
            CollapsingToolbarLayout.this.m.q0(i4);
            CollapsingToolbarLayout.this.m.D0(fAbs);
        }
    }

    public interface e extends i {
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, qa0.c.collapsingToolbarLayoutStyle);
    }

    private void a(int i) {
        d();
        ValueAnimator valueAnimator = this.v;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.v = valueAnimator2;
            valueAnimator2.setInterpolator(i > this.t ? this.x : this.y);
            this.v.addUpdateListener(new b());
        } else if (valueAnimator.isRunning()) {
            this.v.cancel();
        }
        this.v.setDuration(this.w);
        this.v.setIntValues(this.t, i);
        this.v.start();
    }

    private TextUtils.TruncateAt b(int i) {
        if (i == 0) {
            return TextUtils.TruncateAt.START;
        }
        if (i != 1) {
            return i != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE;
        }
        return TextUtils.TruncateAt.MIDDLE;
    }

    private void c(AppBarLayout appBarLayout) {
        if (m()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    private void d() {
        if (this.a) {
            ViewGroup viewGroup = null;
            this.c = null;
            this.d = null;
            int i = this.b;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.c = viewGroup2;
                if (viewGroup2 != null) {
                    this.d = e(viewGroup2);
                }
            }
            if (this.c == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if (n(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.c = viewGroup;
            }
            v();
            this.a = false;
        }
    }

    private View e(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        ColorStateList colorStateListG = wa0.a.g(getContext(), qa0.c.colorSurfaceContainer);
        if (colorStateListG != null) {
            return colorStateListG.getDefaultColor();
        }
        return this.n.d(getResources().getDimension(qa0.e.design_appbar_elevation));
    }

    private static int h(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private static CharSequence j(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getSubtitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getSubtitle();
        }
        return null;
    }

    private static CharSequence k(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    static f l(View view) {
        f fVar = (f) view.getTag(qa0.g.view_offset_helper);
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(view);
        view.setTag(qa0.g.view_offset_helper, fVar2);
        return fVar2;
    }

    private boolean m() {
        return this.D == 1;
    }

    private static boolean n(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    private boolean o(View view) {
        View view2 = this.d;
        if (view2 == null || view2 == this) {
            return view == this.c;
        }
        return view == view2;
    }

    private void r(boolean z) {
        int titleMarginStart;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        View view = this.d;
        if (view == null) {
            view = this.c;
        }
        int i = i(view);
        com.google.android.material.internal.c.a(this, this.e, this.k);
        Toolbar toolbar = this.c;
        if (toolbar instanceof Toolbar) {
            Toolbar toolbar2 = toolbar;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        } else if (toolbar instanceof android.widget.Toolbar) {
            android.widget.Toolbar toolbar3 = (android.widget.Toolbar) toolbar;
            titleMarginStart = toolbar3.getTitleMarginStart();
            titleMarginEnd = toolbar3.getTitleMarginEnd();
            titleMarginTop = toolbar3.getTitleMarginTop();
            titleMarginBottom = toolbar3.getTitleMarginBottom();
        } else {
            titleMarginStart = 0;
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        }
        Rect rect = this.k;
        int i2 = rect.left + (z ? titleMarginEnd : titleMarginStart);
        int i3 = rect.right - (z ? titleMarginStart : titleMarginEnd);
        int i4 = rect.top + i + titleMarginTop;
        int i5 = (rect.bottom + i) - titleMarginBottom;
        int iM = (int) (i5 - this.m.m());
        int iM2 = (int) (i4 + this.l.m());
        if (TextUtils.isEmpty(this.m.P())) {
            this.l.f0(i2, i4, i3, i5);
        } else {
            this.l.f0(i2, i4, i3, iM);
            this.m.f0(i2, iM2, i3, i5);
        }
        if (this.q == 0) {
            com.google.android.material.internal.c.a(this, this, this.k);
            Rect rect2 = this.k;
            int i6 = rect2.left + (z ? titleMarginEnd : titleMarginStart);
            int i7 = rect2.right;
            if (!z) {
                titleMarginStart = titleMarginEnd;
            }
            int i8 = i7 - titleMarginStart;
            if (TextUtils.isEmpty(this.m.P())) {
                this.l.h0(i6, i4, i8, i5);
            } else {
                this.l.h0(i6, i4, i8, iM);
                this.m.h0(i6, iM2, i8, i5);
            }
        }
    }

    private void s() {
        setContentDescription(getTitle());
    }

    private void t(Drawable drawable, int i, int i2) {
        u(drawable, this.c, i, i2);
    }

    private void u(Drawable drawable, View view, int i, int i2) {
        if (m() && view != null && this.o) {
            i2 = view.getBottom();
        }
        drawable.setBounds(0, 0, i, i2);
    }

    private void v() {
        View view;
        if (!this.o && (view = this.e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.e);
            }
        }
        if (!this.o || this.c == null) {
            return;
        }
        if (this.e == null) {
            this.e = new View(getContext());
        }
        if (this.e.getParent() == null) {
            this.c.addView(this.e, -1, -1);
        }
    }

    private void x(int i, int i2, int i3, int i4, boolean z) {
        View view;
        if (!this.o || (view = this.e) == null) {
            return;
        }
        boolean z2 = view.isAttachedToWindow() && this.e.getVisibility() == 0;
        this.p = z2;
        if (z2 || z) {
            boolean z3 = getLayoutDirection() == 1;
            r(z3);
            int i5 = z3 ? this.h : this.f;
            int i6 = this.k.top + this.g;
            int i7 = (i3 - i) - (z3 ? this.f : this.h);
            int i8 = (i4 - i2) - this.i;
            if (TextUtils.isEmpty(this.m.P())) {
                this.l.r0(i5, i6, i7, i8);
                this.l.c0(z);
            } else {
                this.l.s0(i5, i6, i7, (int) ((i8 - (this.m.B() + this.I)) - this.j), false);
                this.m.s0(i5, (int) (i6 + this.l.B() + this.H + this.j), i7, i8, false);
                this.l.c0(z);
                this.m.c0(z);
            }
        }
    }

    private void y() {
        ViewGroup viewGroup = this.c;
        if (viewGroup == null || !this.o) {
            return;
        }
        CharSequence charSequenceK = k(viewGroup);
        if (TextUtils.isEmpty(this.l.P()) && !TextUtils.isEmpty(charSequenceK)) {
            setTitle(charSequenceK);
        }
        CharSequence charSequenceJ = j(this.c);
        if (!TextUtils.isEmpty(this.m.P()) || TextUtils.isEmpty(charSequenceJ)) {
            return;
        }
        setSubtitle(charSequenceJ);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        d();
        if (this.c == null && (drawable = this.r) != null && this.t > 0) {
            drawable.mutate().setAlpha(this.t);
            this.r.draw(canvas);
        }
        if (this.o && this.p) {
            if (this.c == null || this.r == null || this.t <= 0 || !m() || this.l.H() >= this.l.I()) {
                this.l.k(canvas);
                this.m.k(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.r.getBounds(), Region.Op.DIFFERENCE);
                this.l.k(canvas);
                this.m.k(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.s == null || this.t <= 0) {
            return;
        }
        l1 l1Var = this.E;
        int iN = l1Var != null ? l1Var.n() : 0;
        if (iN > 0) {
            this.s.setBounds(0, -this.B, getWidth(), iN - this.B);
            this.s.mutate().setAlpha(this.t);
            this.s.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.r == null || this.t <= 0 || !o(view)) {
            z = false;
        } else {
            u(this.r, view, getWidth(), getHeight());
            this.r.mutate().setAlpha(this.t);
            this.r.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.s;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.r;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        com.google.android.material.internal.a aVar = this.l;
        if (aVar != null) {
            state |= aVar.M0(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        return new c(-1, -1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c(layoutParams);
    }

    public float getCollapsedSubtitleTextSize() {
        return this.m.u();
    }

    public Typeface getCollapsedSubtitleTypeface() {
        return this.m.v();
    }

    public int getCollapsedTitleGravity() {
        return this.l.q();
    }

    public float getCollapsedTitleTextSize() {
        return this.l.u();
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.l.v();
    }

    public Drawable getContentScrim() {
        return this.r;
    }

    public float getExpandedSubtitleTextSize() {
        return this.m.F();
    }

    public Typeface getExpandedSubtitleTypeface() {
        return this.m.G();
    }

    public int getExpandedTitleGravity() {
        return this.l.C();
    }

    public int getExpandedTitleMarginBottom() {
        return this.i;
    }

    public int getExpandedTitleMarginEnd() {
        return this.h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f;
    }

    public int getExpandedTitleMarginTop() {
        return this.g;
    }

    public int getExpandedTitleSpacing() {
        return this.j;
    }

    public float getExpandedTitleTextSize() {
        return this.l.F();
    }

    public Typeface getExpandedTitleTypeface() {
        return this.l.G();
    }

    public int getHyphenationFrequency() {
        return this.l.J();
    }

    public int getLineCount() {
        return this.l.K();
    }

    public float getLineSpacingAdd() {
        return this.l.L();
    }

    public float getLineSpacingMultiplier() {
        return this.l.M();
    }

    public int getMaxLines() {
        return this.l.A();
    }

    int getScrimAlpha() {
        return this.t;
    }

    public long getScrimAnimationDuration() {
        return this.w;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.z;
        if (i >= 0) {
            return i + this.F + this.H + this.I + this.K;
        }
        l1 l1Var = this.E;
        int iN = l1Var != null ? l1Var.n() : 0;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + iN, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.s;
    }

    public CharSequence getSubtitle() {
        if (this.o) {
            return this.m.P();
        }
        return null;
    }

    public CharSequence getTitle() {
        if (this.o) {
            return this.l.P();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.D;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.l.O();
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.l.S();
    }

    final int i(View view) {
        return ((getHeight() - l(view).b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((c) view.getLayoutParams())).bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            c(appBarLayout);
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.A == null) {
                this.A = new d();
            }
            appBarLayout.addOnOffsetChangedListener(this.A);
            requestApplyInsets();
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.l.Z(configuration);
        if (this.C != configuration.orientation && this.J && this.l.H() == 1.0f) {
            ViewParent parent = getParent();
            if (parent instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) parent;
                if (appBarLayout.getPendingAction() == 0) {
                    appBarLayout.setPendingAction(2);
                }
            }
        }
        this.C = configuration.orientation;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.h hVar = this.A;
        if (hVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).removeOnOffsetChangedListener(hVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        l1 l1Var = this.E;
        if (l1Var != null) {
            int iN = l1Var.n();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iN) {
                    r0.Y(childAt, iN);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            l(getChildAt(i6)).d();
        }
        x(i, i2, i3, i4, false);
        y();
        w();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            l(getChildAt(i7)).a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        d();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        l1 l1Var = this.E;
        int iN = l1Var != null ? l1Var.n() : 0;
        if ((mode == 0 || this.G) && iN > 0) {
            this.F = iN;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iN, 1073741824));
        }
        y();
        if (!this.o || TextUtils.isEmpty(this.l.P())) {
            collapsingToolbarLayout = this;
        } else {
            int measuredHeight = getMeasuredHeight();
            collapsingToolbarLayout = this;
            collapsingToolbarLayout.x(0, 0, getMeasuredWidth(), measuredHeight, true);
            int iB = (int) (collapsingToolbarLayout.F + collapsingToolbarLayout.g + collapsingToolbarLayout.l.B() + (TextUtils.isEmpty(collapsingToolbarLayout.m.P()) ? BitmapDescriptorFactory.HUE_RED : collapsingToolbarLayout.j + collapsingToolbarLayout.m.B()) + collapsingToolbarLayout.i);
            if (iB > measuredHeight) {
                collapsingToolbarLayout.K = iB - measuredHeight;
            } else {
                collapsingToolbarLayout.K = 0;
            }
            if (collapsingToolbarLayout.J) {
                if (collapsingToolbarLayout.l.A() > 1) {
                    int iZ = collapsingToolbarLayout.l.z();
                    if (iZ > 1) {
                        collapsingToolbarLayout.H = Math.round(collapsingToolbarLayout.l.B()) * (iZ - 1);
                    } else {
                        collapsingToolbarLayout.H = 0;
                    }
                }
                if (collapsingToolbarLayout.m.A() > 1) {
                    int iZ2 = collapsingToolbarLayout.m.z();
                    if (iZ2 > 1) {
                        collapsingToolbarLayout.I = Math.round(collapsingToolbarLayout.m.B()) * (iZ2 - 1);
                    } else {
                        collapsingToolbarLayout.I = 0;
                    }
                }
            }
            int i3 = collapsingToolbarLayout.K;
            int i4 = collapsingToolbarLayout.H;
            int i5 = collapsingToolbarLayout.I;
            if (i3 + i4 + i5 > 0) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(measuredHeight + i3 + i4 + i5, 1073741824));
            }
        }
        ViewGroup viewGroup = collapsingToolbarLayout.c;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.d;
            if (view == null || view == collapsingToolbarLayout) {
                collapsingToolbarLayout.setMinimumHeight(h(viewGroup));
            } else {
                collapsingToolbarLayout.setMinimumHeight(h(view));
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.r;
        if (drawable != null) {
            t(drawable, i, i2);
        }
    }

    l1 p(l1 l1Var) {
        l1 l1Var2 = getFitsSystemWindows() ? l1Var : null;
        if (!x4.d.a(this.E, l1Var2)) {
            this.E = l1Var2;
            requestLayout();
        }
        return l1Var.c();
    }

    public void q(boolean z, boolean z2) {
        if (this.u != z) {
            if (z2) {
                a(z ? 255 : 0);
            } else {
                setScrimAlpha(z ? 255 : 0);
            }
            this.u = z;
        }
    }

    public void setCollapsedSubtitleTextAppearance(int i) {
        this.m.j0(i);
    }

    public void setCollapsedSubtitleTextColor(int i) {
        setCollapsedSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedSubtitleTextSize(float f) {
        this.m.n0(f);
    }

    public void setCollapsedSubtitleTypeface(Typeface typeface) {
        this.m.o0(typeface);
    }

    public void setCollapsedTitleGravity(int i) {
        this.l.m0(i);
        this.m.m0(i);
    }

    public void setCollapsedTitleTextAppearance(int i) {
        this.l.j0(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextSize(float f) {
        this.l.n0(f);
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.l.o0(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.r = drawableMutate;
            if (drawableMutate != null) {
                t(drawableMutate, getWidth(), getHeight());
                this.r.setCallback(this);
                this.r.setAlpha(this.t);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(getContext().getDrawable(i));
    }

    public void setExpandedSubtitleColor(int i) {
        setExpandedSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedSubtitleTextAppearance(int i) {
        this.m.w0(i);
    }

    public void setExpandedSubtitleTextColor(ColorStateList colorStateList) {
        this.m.y0(colorStateList);
    }

    public void setExpandedSubtitleTextSize(float f) {
        this.m.A0(f);
    }

    public void setExpandedSubtitleTypeface(Typeface typeface) {
        this.m.B0(typeface);
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.l.z0(i);
        this.m.z0(i);
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.i = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.h = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.g = i;
        requestLayout();
    }

    public void setExpandedTitleSpacing(int i) {
        this.j = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.l.w0(i);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.l.y0(colorStateList);
    }

    public void setExpandedTitleTextSize(float f) {
        this.l.A0(f);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.l.B0(typeface);
    }

    public void setExtraMultilineHeightEnabled(boolean z) {
        this.J = z;
    }

    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.G = z;
    }

    public void setHyphenationFrequency(int i) {
        this.l.G0(i);
    }

    public void setLineSpacingAdd(float f) {
        this.l.I0(f);
    }

    public void setLineSpacingMultiplier(float f) {
        this.l.J0(f);
    }

    public void setMaxLines(int i) {
        this.l.v0(i);
        this.m.v0(i);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.l.L0(z);
    }

    void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.t) {
            if (this.r != null && (viewGroup = this.c) != null) {
                viewGroup.postInvalidateOnAnimation();
            }
            this.t = i;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.w = j;
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.z != i) {
            this.z = i;
            w();
        }
    }

    public void setScrimsShown(boolean z) {
        q(z, isLaidOut() && !isInEditMode());
    }

    public void setStaticLayoutBuilderConfigurer(e eVar) {
        this.l.N0(eVar);
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.s;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.s = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.s.setState(getDrawableState());
                }
                n4.a.m(this.s, getLayoutDirection());
                this.s.setVisible(getVisibility() == 0, false);
                this.s.setCallback(this);
                this.s.setAlpha(this.t);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(getContext().getDrawable(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.m.O0(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.l.O0(charSequence);
        s();
    }

    public void setTitleCollapseMode(int i) {
        this.D = i;
        boolean zM = m();
        this.l.E0(zM);
        this.m.E0(zM);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            c((AppBarLayout) parent);
        }
        if (zM && this.r == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        this.l.Q0(truncateAt);
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.o) {
            this.o = z;
            s();
            v();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        this.l.K0(timeInterpolator);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.s;
        if (drawable != null && drawable.isVisible() != z) {
            this.s.setVisible(z, false);
        }
        Drawable drawable2 = this.r;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.r.setVisible(z, false);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.r || drawable == this.s;
    }

    final void w() {
        if (this.r == null && this.s == null) {
            return;
        }
        setScrimsShown(getHeight() + this.B < getScrimVisibleHeightTrigger());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        int i2 = L;
        super(ib0.a.d(context, attributeSet, i, i2), attributeSet, i);
        this.a = true;
        this.k = new Rect();
        this.z = -1;
        this.F = 0;
        this.H = 0;
        this.I = 0;
        this.K = 0;
        Context context2 = getContext();
        this.C = getResources().getConfiguration().orientation;
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.l = aVar;
        TimeInterpolator timeInterpolator = ra0.a.e;
        aVar.P0(timeInterpolator);
        aVar.L0(false);
        this.n = new ya0.a(context2);
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context2, attributeSet, m.CollapsingToolbarLayout, i, i2, new int[0]);
        int i3 = typedArrayI.getInt(m.CollapsingToolbarLayout_expandedTitleGravity, MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START);
        int i4 = typedArrayI.getInt(m.CollapsingToolbarLayout_collapsedTitleGravity, 8388627);
        this.q = typedArrayI.getInt(m.CollapsingToolbarLayout_collapsedTitleGravityMode, 1);
        aVar.z0(i3);
        aVar.m0(i4);
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(m.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.i = dimensionPixelSize;
        this.h = dimensionPixelSize;
        this.g = dimensionPixelSize;
        this.f = dimensionPixelSize;
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.f = typedArrayI.getDimensionPixelSize(m.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.h = typedArrayI.getDimensionPixelSize(m.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.g = typedArrayI.getDimensionPixelSize(m.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.i = typedArrayI.getDimensionPixelSize(m.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_expandedTitleSpacing)) {
            this.j = typedArrayI.getDimensionPixelSize(m.CollapsingToolbarLayout_expandedTitleSpacing, 0);
        }
        this.o = typedArrayI.getBoolean(m.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(typedArrayI.getText(m.CollapsingToolbarLayout_title));
        aVar.w0(l.TextAppearance_Design_CollapsingToolbar_Expanded);
        aVar.j0(i.i.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            aVar.w0(typedArrayI.getResourceId(m.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            aVar.j0(typedArrayI.getResourceId(m.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_titleTextEllipsize)) {
            setTitleEllipsize(b(typedArrayI.getInt(m.CollapsingToolbarLayout_titleTextEllipsize, -1)));
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_expandedTitleTextColor)) {
            aVar.y0(db0.c.a(context2, typedArrayI, m.CollapsingToolbarLayout_expandedTitleTextColor));
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_collapsedTitleTextColor)) {
            aVar.l0(db0.c.a(context2, typedArrayI, m.CollapsingToolbarLayout_collapsedTitleTextColor));
        }
        this.z = typedArrayI.getDimensionPixelSize(m.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_titleMaxLines)) {
            aVar.v0(typedArrayI.getInt(m.CollapsingToolbarLayout_titleMaxLines, 1));
        } else if (typedArrayI.hasValue(m.CollapsingToolbarLayout_maxLines)) {
            aVar.v0(typedArrayI.getInt(m.CollapsingToolbarLayout_maxLines, 1));
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_titlePositionInterpolator)) {
            aVar.K0(AnimationUtils.loadInterpolator(context2, typedArrayI.getResourceId(m.CollapsingToolbarLayout_titlePositionInterpolator, 0)));
        }
        com.google.android.material.internal.a aVar2 = new com.google.android.material.internal.a(this);
        this.m = aVar2;
        aVar2.P0(timeInterpolator);
        aVar2.L0(false);
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_subtitle)) {
            setSubtitle(typedArrayI.getText(m.CollapsingToolbarLayout_subtitle));
        }
        aVar2.z0(i3);
        aVar2.m0(i4);
        aVar2.w0(i.i.TextAppearance_AppCompat_Headline);
        aVar2.j0(i.i.TextAppearance_AppCompat_Widget_ActionBar_Subtitle);
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_expandedSubtitleTextAppearance)) {
            aVar2.w0(typedArrayI.getResourceId(m.CollapsingToolbarLayout_expandedSubtitleTextAppearance, 0));
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_collapsedSubtitleTextAppearance)) {
            aVar2.j0(typedArrayI.getResourceId(m.CollapsingToolbarLayout_collapsedSubtitleTextAppearance, 0));
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_expandedSubtitleTextColor)) {
            aVar2.y0(db0.c.a(context2, typedArrayI, m.CollapsingToolbarLayout_expandedSubtitleTextColor));
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_collapsedSubtitleTextColor)) {
            aVar2.l0(db0.c.a(context2, typedArrayI, m.CollapsingToolbarLayout_collapsedSubtitleTextColor));
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_subtitleMaxLines)) {
            aVar2.v0(typedArrayI.getInt(m.CollapsingToolbarLayout_subtitleMaxLines, 1));
        }
        if (typedArrayI.hasValue(m.CollapsingToolbarLayout_titlePositionInterpolator)) {
            aVar2.K0(AnimationUtils.loadInterpolator(context2, typedArrayI.getResourceId(m.CollapsingToolbarLayout_titlePositionInterpolator, 0)));
        }
        this.w = typedArrayI.getInt(m.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        this.x = h.g(context2, qa0.c.motionEasingStandardInterpolator, ra0.a.c);
        this.y = h.g(context2, qa0.c.motionEasingStandardInterpolator, ra0.a.d);
        setContentScrim(typedArrayI.getDrawable(m.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayI.getDrawable(m.CollapsingToolbarLayout_statusBarScrim));
        setTitleCollapseMode(typedArrayI.getInt(m.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.b = typedArrayI.getResourceId(m.CollapsingToolbarLayout_toolbarId, -1);
        this.G = typedArrayI.getBoolean(m.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
        this.J = typedArrayI.getBoolean(m.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
        typedArrayI.recycle();
        setWillNotDraw(false);
        r0.A0(this, new a());
    }

    public void setCollapsedSubtitleTextColor(ColorStateList colorStateList) {
        this.m.l0(colorStateList);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.l.l0(colorStateList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public static class c extends FrameLayout.LayoutParams {
        int a;
        float b;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            this.b = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.CollapsingToolbarLayout_Layout);
            this.a = typedArrayObtainStyledAttributes.getInt(m.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            a(typedArrayObtainStyledAttributes.getFloat(m.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            typedArrayObtainStyledAttributes.recycle();
        }

        public void a(float f) {
            this.b = f;
        }

        public c(int i, int i2) {
            super(i, i2);
            this.a = 0;
            this.b = 0.5f;
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0;
            this.b = 0.5f;
        }
    }
}
