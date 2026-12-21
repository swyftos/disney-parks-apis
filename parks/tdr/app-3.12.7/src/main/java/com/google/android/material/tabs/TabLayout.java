package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.d0;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import com.google.android.material.internal.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p159m0.C4526v;
import p159m0.K;
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@ViewPager.e
public class TabLayout extends HorizontalScrollView {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final int f31338n0 = R$style.Widget_Design_TabLayout;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final p146l0.e<g> f31339o0 = new p146l0.g(16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f31340A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    boolean f31341B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f31342C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f31343D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    boolean f31344E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private com.google.android.material.tabs.c f31345F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private c f31346G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final ArrayList<c> f31347H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private c f31348I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private ValueAnimator f31349J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    ViewPager f31350V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private androidx.viewpager.widget.a f31351W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<g> f31352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f31353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final f f31354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f31355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f31356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f31357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f31358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f31359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ColorStateList f31360i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private DataSetObserver f31361i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    ColorStateList f31362j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private h f31363j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ColorStateList f31364k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private b f31365k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Drawable f31366l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f31367l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f31368m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final p146l0.e<i> f31369m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    PorterDuff.Mode f31370n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f31371o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f31372p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f31373q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f31374r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f31375s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f31376t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f31377u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f31378v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f31379w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f31380x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f31381y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f31382z;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    private class b implements ViewPager.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f31384a;

        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f31350V == viewPager) {
                tabLayout.I(aVar2, this.f31384a);
            }
        }

        void b(boolean z10) {
            this.f31384a = z10;
        }
    }

    @Deprecated
    public interface c<T extends g> {
        void a(T t10);

        void b(T t10);

        void c(T t10);
    }

    public interface d extends c<g> {
    }

    private class e extends DataSetObserver {
        e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.B();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.B();
        }
    }

    class f extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ValueAnimator f31387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f31388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f31389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f31390d;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f31392a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f31393b;

            a(View view, View view2) {
                this.f31392a = view;
                this.f31393b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.this.h(this.f31392a, this.f31393b, valueAnimator.getAnimatedFraction());
            }
        }

        class b extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f31395a;

            b(int i10) {
                this.f31395a = i10;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                f.this.f31388b = this.f31395a;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                f.this.f31388b = this.f31395a;
            }
        }

        f(Context context) {
            super(context);
            this.f31388b = -1;
            this.f31390d = -1;
            setWillNotDraw(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e() {
            View childAt = getChildAt(this.f31388b);
            com.google.android.material.tabs.c cVar = TabLayout.this.f31345F;
            TabLayout tabLayout = TabLayout.this;
            cVar.c(tabLayout, childAt, tabLayout.f31366l);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(View view, View view2, float f10) {
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = TabLayout.this.f31366l;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f31366l.getBounds().bottom);
            } else {
                com.google.android.material.tabs.c cVar = TabLayout.this.f31345F;
                TabLayout tabLayout = TabLayout.this;
                cVar.d(tabLayout, view, view2, f10, tabLayout.f31366l);
            }
            Q.b0(this);
        }

        private void i(boolean z10, int i10, int i11) {
            View childAt = getChildAt(this.f31388b);
            View childAt2 = getChildAt(i10);
            if (childAt2 == null) {
                e();
                return;
            }
            a aVar = new a(childAt, childAt2);
            if (!z10) {
                this.f31387a.removeAllUpdateListeners();
                this.f31387a.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f31387a = valueAnimator;
            valueAnimator.setInterpolator(X4.a.f13142b);
            valueAnimator.setDuration(i11);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.addListener(new b(i10));
            valueAnimator.start();
        }

        void c(int i10, int i11) {
            ValueAnimator valueAnimator = this.f31387a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f31387a.cancel();
            }
            i(true, i10, i11);
        }

        boolean d() {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (getChildAt(i10).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int height;
            int iHeight = TabLayout.this.f31366l.getBounds().height();
            if (iHeight < 0) {
                iHeight = TabLayout.this.f31366l.getIntrinsicHeight();
            }
            int i10 = TabLayout.this.f31381y;
            if (i10 == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i10 != 1) {
                height = 0;
                if (i10 != 2) {
                    iHeight = i10 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            }
            if (TabLayout.this.f31366l.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f31366l.getBounds();
                TabLayout.this.f31366l.setBounds(bounds.left, height, bounds.right, iHeight);
                TabLayout tabLayout = TabLayout.this;
                Drawable drawableL = tabLayout.f31366l;
                if (tabLayout.f31368m != 0) {
                    drawableL = p028c0.a.l(drawableL);
                    p028c0.a.h(drawableL, TabLayout.this.f31368m);
                } else {
                    p028c0.a.i(drawableL, null);
                }
                drawableL.draw(canvas);
            }
            super.draw(canvas);
        }

        void f(int i10, float f10) {
            ValueAnimator valueAnimator = this.f31387a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f31387a.cancel();
            }
            this.f31388b = i10;
            this.f31389c = f10;
            h(getChildAt(i10), getChildAt(this.f31388b + 1), this.f31389c);
        }

        void g(int i10) {
            Rect bounds = TabLayout.this.f31366l.getBounds();
            TabLayout.this.f31366l.setBounds(bounds.left, 0, bounds.right, i10);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            ValueAnimator valueAnimator = this.f31387a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                e();
            } else {
                i(false, this.f31388b, -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (View.MeasureSpec.getMode(i10) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z10 = true;
            if (tabLayout.f31379w == 1 || tabLayout.f31382z == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) o.b(getContext(), 16)) * 2)) {
                    boolean z11 = false;
                    for (int i13 = 0; i13 < childCount; i13++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i13).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z11 = true;
                        }
                    }
                    z10 = z11;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.f31379w = 0;
                    tabLayout2.P(false);
                }
                if (z10) {
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i10) {
            super.onRtlPropertiesChanged(i10);
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f31397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Drawable f31398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f31399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f31400d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f31402f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public TabLayout f31404h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public i f31405i;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f31401e = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f31403g = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f31406j = -1;

        public View e() {
            return this.f31402f;
        }

        public Drawable f() {
            return this.f31398b;
        }

        public int g() {
            return this.f31401e;
        }

        public int h() {
            return this.f31403g;
        }

        public CharSequence i() {
            return this.f31399c;
        }

        public boolean j() {
            TabLayout tabLayout = this.f31404h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            return selectedTabPosition != -1 && selectedTabPosition == this.f31401e;
        }

        void k() {
            this.f31404h = null;
            this.f31405i = null;
            this.f31397a = null;
            this.f31398b = null;
            this.f31406j = -1;
            this.f31399c = null;
            this.f31400d = null;
            this.f31401e = -1;
            this.f31402f = null;
        }

        public void l() {
            TabLayout tabLayout = this.f31404h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.G(this);
        }

        public g m(CharSequence charSequence) {
            this.f31400d = charSequence;
            t();
            return this;
        }

        public g n(int i10) {
            return o(LayoutInflater.from(this.f31405i.getContext()).inflate(i10, (ViewGroup) this.f31405i, false));
        }

        public g o(View view) {
            this.f31402f = view;
            t();
            return this;
        }

        public g p(int i10) {
            TabLayout tabLayout = this.f31404h;
            if (tabLayout != null) {
                return q(p053e.a.b(tabLayout.getContext(), i10));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public g q(Drawable drawable) {
            this.f31398b = drawable;
            TabLayout tabLayout = this.f31404h;
            if (tabLayout.f31379w == 1 || tabLayout.f31382z == 2) {
                tabLayout.P(true);
            }
            t();
            if (Y4.c.f13645a && this.f31405i.l() && this.f31405i.f31414e.isVisible()) {
                this.f31405i.invalidate();
            }
            return this;
        }

        void r(int i10) {
            this.f31401e = i10;
        }

        public g s(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f31400d) && !TextUtils.isEmpty(charSequence)) {
                this.f31405i.setContentDescription(charSequence);
            }
            this.f31399c = charSequence;
            t();
            return this;
        }

        void t() {
            i iVar = this.f31405i;
            if (iVar != null) {
                iVar.t();
            }
        }
    }

    public static class h implements ViewPager.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<TabLayout> f31407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f31408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f31409c;

        public h(TabLayout tabLayout) {
            this.f31407a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int i10, float f10, int i11) {
            TabLayout tabLayout = this.f31407a.get();
            if (tabLayout != null) {
                int i12 = this.f31409c;
                tabLayout.K(i10, f10, i12 != 2 || this.f31408b == 1, (i12 == 2 && this.f31408b == 0) ? false : true);
            }
        }

        void b() {
            this.f31409c = 0;
            this.f31408b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void e(int i10) {
            this.f31408b = this.f31409c;
            this.f31409c = i10;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void f(int i10) {
            TabLayout tabLayout = this.f31407a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.f31409c;
            tabLayout.H(tabLayout.x(i10), i11 == 0 || (i11 == 2 && this.f31408b == 0));
        }
    }

    public final class i extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g f31410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f31411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f31412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private View f31413d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Y4.a f31414e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f31415f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private TextView f31416g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ImageView f31417h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Drawable f31418i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f31419j;

        class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f31421a;

            a(View view) {
                this.f31421a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                if (this.f31421a.getVisibility() == 0) {
                    i.this.s(this.f31421a);
                }
            }
        }

        public i(Context context) {
            super(context);
            this.f31419j = 2;
            u(context);
            Q.z0(this, TabLayout.this.f31355d, TabLayout.this.f31356e, TabLayout.this.f31357f, TabLayout.this.f31358g);
            setGravity(17);
            setOrientation(!TabLayout.this.f31340A ? 1 : 0);
            setClickable(true);
            Q.A0(this, K.b(getContext(), 1002));
        }

        private void f(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new a(view));
        }

        private float g(Layout layout, int i10, float f10) {
            return layout.getLineWidth(i10) * (f10 / layout.getPaint().getTextSize());
        }

        private Y4.a getBadge() {
            return this.f31414e;
        }

        private Y4.a getOrCreateBadge() {
            if (this.f31414e == null) {
                this.f31414e = Y4.a.c(getContext());
            }
            r();
            Y4.a aVar = this.f31414e;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        private void h(boolean z10) {
            setClipChildren(z10);
            setClipToPadding(z10);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z10);
                viewGroup.setClipToPadding(z10);
            }
        }

        private FrameLayout i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(Canvas canvas) {
            Drawable drawable = this.f31418i;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f31418i.draw(canvas);
            }
        }

        private FrameLayout k(View view) {
            if ((view == this.f31412c || view == this.f31411b) && Y4.c.f13645a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean l() {
            return this.f31414e != null;
        }

        private void m() {
            ViewGroup viewGroup;
            if (Y4.c.f13645a) {
                FrameLayout frameLayoutI = i();
                addView(frameLayoutI, 0);
                viewGroup = frameLayoutI;
            } else {
                viewGroup = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_icon, viewGroup, false);
            this.f31412c = imageView;
            viewGroup.addView(imageView, 0);
        }

        private void n() {
            ViewGroup viewGroup;
            if (Y4.c.f13645a) {
                FrameLayout frameLayoutI = i();
                addView(frameLayoutI);
                viewGroup = frameLayoutI;
            } else {
                viewGroup = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R$layout.design_layout_tab_text, viewGroup, false);
            this.f31411b = textView;
            viewGroup.addView(textView);
        }

        private void p(View view) {
            if (l() && view != null) {
                h(false);
                Y4.c.a(this.f31414e, view, k(view));
                this.f31413d = view;
            }
        }

        private void q() {
            if (l()) {
                h(true);
                View view = this.f31413d;
                if (view != null) {
                    Y4.c.b(this.f31414e, view);
                    this.f31413d = null;
                }
            }
        }

        private void r() {
            g gVar;
            g gVar2;
            if (l()) {
                if (this.f31415f != null) {
                    q();
                    return;
                }
                if (this.f31412c != null && (gVar2 = this.f31410a) != null && gVar2.f() != null) {
                    View view = this.f31413d;
                    ImageView imageView = this.f31412c;
                    if (view == imageView) {
                        s(imageView);
                        return;
                    } else {
                        q();
                        p(this.f31412c);
                        return;
                    }
                }
                if (this.f31411b == null || (gVar = this.f31410a) == null || gVar.h() != 1) {
                    q();
                    return;
                }
                View view2 = this.f31413d;
                TextView textView = this.f31411b;
                if (view2 == textView) {
                    s(textView);
                } else {
                    q();
                    p(this.f31411b);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(View view) {
            if (l() && view == this.f31413d) {
                Y4.c.c(this.f31414e, view, k(view));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(Context context) {
            GradientDrawable gradientDrawable;
            int i10 = TabLayout.this.f31373q;
            if (i10 != 0) {
                Drawable drawableB = p053e.a.b(context, i10);
                this.f31418i = drawableB;
                if (drawableB != null && drawableB.isStateful()) {
                    this.f31418i.setState(getDrawableState());
                }
            } else {
                this.f31418i = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            Drawable rippleDrawable = gradientDrawable2;
            if (TabLayout.this.f31364k != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList colorStateListA = p164m5.b.a(TabLayout.this.f31364k);
                boolean z10 = TabLayout.this.f31344E;
                if (z10) {
                    gradientDrawable = gradientDrawable2;
                    gradientDrawable = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable, z10 ? null : gradientDrawable3);
            }
            Q.o0(this, rippleDrawable);
            TabLayout.this.invalidate();
        }

        private void w(TextView textView, ImageView imageView) {
            g gVar = this.f31410a;
            Drawable drawableMutate = (gVar == null || gVar.f() == null) ? null : p028c0.a.l(this.f31410a.f()).mutate();
            if (drawableMutate != null) {
                p028c0.a.i(drawableMutate, TabLayout.this.f31362j);
                PorterDuff.Mode mode = TabLayout.this.f31370n;
                if (mode != null) {
                    p028c0.a.j(drawableMutate, mode);
                }
            }
            g gVar2 = this.f31410a;
            CharSequence charSequenceI = gVar2 != null ? gVar2.i() : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceI);
            if (textView != null) {
                if (zIsEmpty) {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                } else {
                    textView.setText(charSequenceI);
                    if (this.f31410a.f31403g == 1) {
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                    setVisibility(0);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iB = (zIsEmpty || imageView.getVisibility() != 0) ? 0 : (int) o.b(getContext(), 8);
                if (TabLayout.this.f31340A) {
                    if (iB != C4526v.a(marginLayoutParams)) {
                        C4526v.c(marginLayoutParams, iB);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iB != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iB;
                    C4526v.c(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            g gVar3 = this.f31410a;
            CharSequence charSequence = gVar3 != null ? gVar3.f31400d : null;
            if (zIsEmpty) {
                charSequenceI = charSequence;
            }
            d0.a(this, charSequenceI);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f31418i;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f31418i.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        int getContentHeight() {
            View[] viewArr = {this.f31411b, this.f31412c, this.f31415f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z10 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        int getContentWidth() {
            View[] viewArr = {this.f31411b, this.f31412c, this.f31415f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z10 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public g getTab() {
            return this.f31410a;
        }

        void o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            Y4.a aVar = this.f31414e;
            if (aVar != null && aVar.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f31414e.f()));
            }
            p172n0.h hVarF0 = p172n0.h.F0(accessibilityNodeInfo);
            hVarF0.g0(n0.h.f.a(0, 1, this.f31410a.g(), 1, false, isSelected()));
            if (isSelected()) {
                hVarF0.e0(false);
                hVarF0.X(n0.h.a.f48703i);
            }
            hVarF0.v0(getResources().getString(R$string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i10 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f31374r, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.f31411b != null) {
                float f10 = TabLayout.this.f31371o;
                int i12 = this.f31419j;
                ImageView imageView = this.f31412c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f31411b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f10 = TabLayout.this.f31372p;
                    }
                } else {
                    i12 = 1;
                }
                float textSize = this.f31411b.getTextSize();
                int lineCount = this.f31411b.getLineCount();
                int iD = androidx.core.widget.i.d(this.f31411b);
                if (f10 != textSize || (iD >= 0 && i12 != iD)) {
                    if (TabLayout.this.f31382z != 1 || f10 <= textSize || lineCount != 1 || ((layout = this.f31411b.getLayout()) != null && g(layout, 0, f10) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        this.f31411b.setTextSize(0, f10);
                        this.f31411b.setMaxLines(i12);
                        super.onMeasure(i10, i11);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f31410a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f31410a.l();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            isSelected();
            super.setSelected(z10);
            TextView textView = this.f31411b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.f31412c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f31415f;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        void setTab(g gVar) {
            if (gVar != this.f31410a) {
                this.f31410a = gVar;
                t();
            }
        }

        final void t() {
            g gVar = this.f31410a;
            View viewE = gVar != null ? gVar.e() : null;
            if (viewE != null) {
                ViewParent parent = viewE.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewE);
                    }
                    addView(viewE);
                }
                this.f31415f = viewE;
                TextView textView = this.f31411b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f31412c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f31412c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewE.findViewById(R.id.text1);
                this.f31416g = textView2;
                if (textView2 != null) {
                    this.f31419j = androidx.core.widget.i.d(textView2);
                }
                this.f31417h = (ImageView) viewE.findViewById(R.id.icon);
            } else {
                View view = this.f31415f;
                if (view != null) {
                    removeView(view);
                    this.f31415f = null;
                }
                this.f31416g = null;
                this.f31417h = null;
            }
            if (this.f31415f == null) {
                if (this.f31412c == null) {
                    m();
                }
                if (this.f31411b == null) {
                    n();
                    this.f31419j = androidx.core.widget.i.d(this.f31411b);
                }
                androidx.core.widget.i.n(this.f31411b, TabLayout.this.f31359h);
                ColorStateList colorStateList = TabLayout.this.f31360i;
                if (colorStateList != null) {
                    this.f31411b.setTextColor(colorStateList);
                }
                w(this.f31411b, this.f31412c);
                r();
                f(this.f31412c);
                f(this.f31411b);
            } else {
                TextView textView3 = this.f31416g;
                if (textView3 != null || this.f31417h != null) {
                    w(textView3, this.f31417h);
                }
            }
            if (gVar != null && !TextUtils.isEmpty(gVar.f31400d)) {
                setContentDescription(gVar.f31400d);
            }
            setSelected(gVar != null && gVar.j());
        }

        final void v() {
            setOrientation(!TabLayout.this.f31340A ? 1 : 0);
            TextView textView = this.f31416g;
            if (textView == null && this.f31417h == null) {
                w(this.f31411b, this.f31412c);
            } else {
                w(textView, this.f31417h);
            }
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.tabStyle);
    }

    private void F(int i10) {
        i iVar = (i) this.f31354c.getChildAt(i10);
        this.f31354c.removeViewAt(i10);
        if (iVar != null) {
            iVar.o();
            this.f31369m0.a(iVar);
        }
        requestLayout();
    }

    private void M(ViewPager viewPager, boolean z10, boolean z11) {
        ViewPager viewPager2 = this.f31350V;
        if (viewPager2 != null) {
            h hVar = this.f31363j0;
            if (hVar != null) {
                viewPager2.I(hVar);
            }
            b bVar = this.f31365k0;
            if (bVar != null) {
                this.f31350V.H(bVar);
            }
        }
        c cVar = this.f31348I;
        if (cVar != null) {
            E(cVar);
            this.f31348I = null;
        }
        if (viewPager != null) {
            this.f31350V = viewPager;
            if (this.f31363j0 == null) {
                this.f31363j0 = new h(this);
            }
            this.f31363j0.b();
            viewPager.c(this.f31363j0);
            j jVar = new j(viewPager);
            this.f31348I = jVar;
            c(jVar);
            androidx.viewpager.widget.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                I(adapter, z10);
            }
            if (this.f31365k0 == null) {
                this.f31365k0 = new b();
            }
            this.f31365k0.b(z10);
            viewPager.b(this.f31365k0);
            J(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f31350V = null;
            I(null, false);
        }
        this.f31367l0 = z11;
    }

    private void N() {
        int size = this.f31352a.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f31352a.get(i10).t();
        }
    }

    private void O(LinearLayout.LayoutParams layoutParams) {
        if (this.f31382z == 1 && this.f31379w == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    private int getDefaultHeight() {
        int size = this.f31352a.size();
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = this.f31352a.get(i10);
            if (gVar != null && gVar.f() != null && !TextUtils.isEmpty(gVar.i())) {
                return !this.f31340A ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i10 = this.f31375s;
        if (i10 != -1) {
            return i10;
        }
        int i11 = this.f31382z;
        if (i11 == 0 || i11 == 2) {
            return this.f31377u;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f31354c.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void h(com.google.android.material.tabs.d dVar) {
        g gVarA = A();
        CharSequence charSequence = dVar.f31424a;
        if (charSequence != null) {
            gVarA.s(charSequence);
        }
        Drawable drawable = dVar.f31425b;
        if (drawable != null) {
            gVarA.q(drawable);
        }
        int i10 = dVar.f31426c;
        if (i10 != 0) {
            gVarA.n(i10);
        }
        if (!TextUtils.isEmpty(dVar.getContentDescription())) {
            gVarA.m(dVar.getContentDescription());
        }
        e(gVarA);
    }

    private void i(g gVar) {
        i iVar = gVar.f31405i;
        iVar.setSelected(false);
        iVar.setActivated(false);
        this.f31354c.addView(iVar, gVar.g(), q());
    }

    private void j(View view) {
        if (!(view instanceof com.google.android.material.tabs.d)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        h((com.google.android.material.tabs.d) view);
    }

    private void k(int i10) {
        if (i10 == -1) {
            return;
        }
        if (getWindowToken() == null || !Q.P(this) || this.f31354c.d()) {
            J(i10, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iN = n(i10, 0.0f);
        if (scrollX != iN) {
            w();
            this.f31349J.setIntValues(scrollX, iN);
            this.f31349J.start();
        }
        this.f31354c.c(i10, this.f31380x);
    }

    private void l(int i10) {
        if (i10 == 0) {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i10 == 1) {
            this.f31354c.setGravity(1);
            return;
        } else if (i10 != 2) {
            return;
        }
        this.f31354c.setGravity(8388611);
    }

    private void m() {
        int i10 = this.f31382z;
        Q.z0(this.f31354c, (i10 == 0 || i10 == 2) ? Math.max(0, this.f31378v - this.f31355d) : 0, 0, 0, 0);
        int i11 = this.f31382z;
        if (i11 == 0) {
            l(this.f31379w);
        } else if (i11 == 1 || i11 == 2) {
            if (this.f31379w == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f31354c.setGravity(1);
        }
        P(true);
    }

    private int n(int i10, float f10) {
        View childAt;
        int i11 = this.f31382z;
        if ((i11 != 0 && i11 != 2) || (childAt = this.f31354c.getChildAt(i10)) == null) {
            return 0;
        }
        int i12 = i10 + 1;
        View childAt2 = i12 < this.f31354c.getChildCount() ? this.f31354c.getChildAt(i12) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i13 = (int) ((width + width2) * 0.5f * f10);
        return Q.y(this) == 0 ? left + i13 : left - i13;
    }

    private void o(g gVar, int i10) {
        gVar.r(i10);
        this.f31352a.add(i10, gVar);
        int size = this.f31352a.size();
        while (true) {
            i10++;
            if (i10 >= size) {
                return;
            } else {
                this.f31352a.get(i10).r(i10);
            }
        }
    }

    private static ColorStateList p(int i10, int i11) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i11, i10});
    }

    private LinearLayout.LayoutParams q() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        O(layoutParams);
        return layoutParams;
    }

    private i s(g gVar) {
        p146l0.e<i> eVar = this.f31369m0;
        i iVarB = eVar != null ? eVar.b() : null;
        if (iVarB == null) {
            iVarB = new i(getContext());
        }
        iVarB.setTab(gVar);
        iVarB.setFocusable(true);
        iVarB.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(gVar.f31400d)) {
            iVarB.setContentDescription(gVar.f31399c);
            return iVarB;
        }
        iVarB.setContentDescription(gVar.f31400d);
        return iVarB;
    }

    private void setSelectedTabView(int i10) {
        int childCount = this.f31354c.getChildCount();
        if (i10 < childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = this.f31354c.getChildAt(i11);
                boolean z10 = true;
                childAt.setSelected(i11 == i10);
                if (i11 != i10) {
                    z10 = false;
                }
                childAt.setActivated(z10);
                i11++;
            }
        }
    }

    private void t(g gVar) {
        for (int size = this.f31347H.size() - 1; size >= 0; size--) {
            this.f31347H.get(size).c(gVar);
        }
    }

    private void u(g gVar) {
        for (int size = this.f31347H.size() - 1; size >= 0; size--) {
            this.f31347H.get(size).a(gVar);
        }
    }

    private void v(g gVar) {
        for (int size = this.f31347H.size() - 1; size >= 0; size--) {
            this.f31347H.get(size).b(gVar);
        }
    }

    private void w() {
        if (this.f31349J == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f31349J = valueAnimator;
            valueAnimator.setInterpolator(X4.a.f13142b);
            this.f31349J.setDuration(this.f31380x);
            this.f31349J.addUpdateListener(new a());
        }
    }

    private boolean y() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    public g A() {
        g gVarR = r();
        gVarR.f31404h = this;
        gVarR.f31405i = s(gVarR);
        if (gVarR.f31406j != -1) {
            gVarR.f31405i.setId(gVarR.f31406j);
        }
        return gVarR;
    }

    void B() {
        int currentItem;
        D();
        androidx.viewpager.widget.a aVar = this.f31351W;
        if (aVar != null) {
            int iD = aVar.d();
            for (int i10 = 0; i10 < iD; i10++) {
                g(A().s(this.f31351W.f(i10)), false);
            }
            ViewPager viewPager = this.f31350V;
            if (viewPager == null || iD <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            G(x(currentItem));
        }
    }

    protected boolean C(g gVar) {
        return f31339o0.a(gVar);
    }

    public void D() {
        for (int childCount = this.f31354c.getChildCount() - 1; childCount >= 0; childCount--) {
            F(childCount);
        }
        Iterator<g> it = this.f31352a.iterator();
        while (it.hasNext()) {
            g next = it.next();
            it.remove();
            next.k();
            C(next);
        }
        this.f31353b = null;
    }

    @Deprecated
    public void E(c cVar) {
        this.f31347H.remove(cVar);
    }

    public void G(g gVar) {
        H(gVar, true);
    }

    public void H(g gVar, boolean z10) {
        g gVar2 = this.f31353b;
        if (gVar2 == gVar) {
            if (gVar2 != null) {
                t(gVar);
                k(gVar.g());
                return;
            }
            return;
        }
        int iG = gVar != null ? gVar.g() : -1;
        if (z10) {
            if ((gVar2 == null || gVar2.g() == -1) && iG != -1) {
                J(iG, 0.0f, true);
            } else {
                k(iG);
            }
            if (iG != -1) {
                setSelectedTabView(iG);
            }
        }
        this.f31353b = gVar;
        if (gVar2 != null) {
            v(gVar2);
        }
        if (gVar != null) {
            u(gVar);
        }
    }

    void I(androidx.viewpager.widget.a aVar, boolean z10) {
        DataSetObserver dataSetObserver;
        androidx.viewpager.widget.a aVar2 = this.f31351W;
        if (aVar2 != null && (dataSetObserver = this.f31361i0) != null) {
            aVar2.s(dataSetObserver);
        }
        this.f31351W = aVar;
        if (z10 && aVar != null) {
            if (this.f31361i0 == null) {
                this.f31361i0 = new e();
            }
            aVar.k(this.f31361i0);
        }
        B();
    }

    public void J(int i10, float f10, boolean z10) {
        K(i10, f10, z10, true);
    }

    public void K(int i10, float f10, boolean z10, boolean z11) {
        int iRound = Math.round(i10 + f10);
        if (iRound < 0 || iRound >= this.f31354c.getChildCount()) {
            return;
        }
        if (z11) {
            this.f31354c.f(i10, f10);
        }
        ValueAnimator valueAnimator = this.f31349J;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f31349J.cancel();
        }
        scrollTo(i10 < 0 ? 0 : n(i10, f10), 0);
        if (z10) {
            setSelectedTabView(iRound);
        }
    }

    public void L(ViewPager viewPager, boolean z10) {
        M(viewPager, z10, false);
    }

    void P(boolean z10) {
        for (int i10 = 0; i10 < this.f31354c.getChildCount(); i10++) {
            View childAt = this.f31354c.getChildAt(i10);
            childAt.setMinimumWidth(getTabMinWidth());
            O((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z10) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        j(view);
    }

    @Deprecated
    public void c(c cVar) {
        if (this.f31347H.contains(cVar)) {
            return;
        }
        this.f31347H.add(cVar);
    }

    public void d(d dVar) {
        c(dVar);
    }

    public void e(g gVar) {
        g(gVar, this.f31352a.isEmpty());
    }

    public void f(g gVar, int i10, boolean z10) {
        if (gVar.f31404h != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        o(gVar, i10);
        i(gVar);
        if (z10) {
            gVar.l();
        }
    }

    public void g(g gVar, boolean z10) {
        f(gVar, this.f31352a.size(), z10);
    }

    public int getSelectedTabPosition() {
        g gVar = this.f31353b;
        if (gVar != null) {
            return gVar.g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f31352a.size();
    }

    public int getTabGravity() {
        return this.f31379w;
    }

    public ColorStateList getTabIconTint() {
        return this.f31362j;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f31343D;
    }

    public int getTabIndicatorGravity() {
        return this.f31381y;
    }

    int getTabMaxWidth() {
        return this.f31374r;
    }

    public int getTabMode() {
        return this.f31382z;
    }

    public ColorStateList getTabRippleColor() {
        return this.f31364k;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f31366l;
    }

    public ColorStateList getTabTextColors() {
        return this.f31360i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        p189o5.h.e(this);
        if (this.f31350V == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                M((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f31367l0) {
            setupWithViewPager(null);
            this.f31367l0 = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i10 = 0; i10 < this.f31354c.getChildCount(); i10++) {
            View childAt = this.f31354c.getChildAt(i10);
            if (childAt instanceof i) {
                ((i) childAt).j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        p172n0.h.F0(accessibilityNodeInfo).f0(n0.h.e.a(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return y() && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int iRound = Math.round(o.b(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i11 = View.MeasureSpec.makeMeasureSpec(iRound + getPaddingTop() + getPaddingBottom(), 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i11) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i10);
        if (View.MeasureSpec.getMode(i10) != 0) {
            int iB = this.f31376t;
            if (iB <= 0) {
                iB = (int) (size - o.b(getContext(), 56));
            }
            this.f31374r = iB;
        }
        super.onMeasure(i10, i11);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i12 = this.f31382z;
            if (i12 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i12 != 1) {
                if (i12 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i11, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || y()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    protected g r() {
        g gVarB = f31339o0.b();
        return gVarB == null ? new g() : gVarB;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        p189o5.h.d(this, f10);
    }

    public void setInlineLabel(boolean z10) {
        if (this.f31340A != z10) {
            this.f31340A = z10;
            for (int i10 = 0; i10 < this.f31354c.getChildCount(); i10++) {
                View childAt = this.f31354c.getChildAt(i10);
                if (childAt instanceof i) {
                    ((i) childAt).v();
                }
            }
            m();
        }
    }

    public void setInlineLabelResource(int i10) {
        setInlineLabel(getResources().getBoolean(i10));
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        w();
        this.f31349J.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f31366l != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f31366l = drawable;
            int intrinsicHeight = this.f31342C;
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable.getIntrinsicHeight();
            }
            this.f31354c.g(intrinsicHeight);
        }
    }

    public void setSelectedTabIndicatorColor(int i10) {
        this.f31368m = i10;
        P(false);
    }

    public void setSelectedTabIndicatorGravity(int i10) {
        if (this.f31381y != i10) {
            this.f31381y = i10;
            Q.b0(this.f31354c);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i10) {
        this.f31342C = i10;
        this.f31354c.g(i10);
    }

    public void setTabGravity(int i10) {
        if (this.f31379w != i10) {
            this.f31379w = i10;
            m();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f31362j != colorStateList) {
            this.f31362j = colorStateList;
            N();
        }
    }

    public void setTabIconTintResource(int i10) {
        setTabIconTint(p053e.a.a(getContext(), i10));
    }

    public void setTabIndicatorAnimationMode(int i10) {
        this.f31343D = i10;
        if (i10 == 0) {
            this.f31345F = new com.google.android.material.tabs.c();
            return;
        }
        if (i10 == 1) {
            this.f31345F = new com.google.android.material.tabs.a();
        } else {
            if (i10 == 2) {
                this.f31345F = new com.google.android.material.tabs.b();
                return;
            }
            throw new IllegalArgumentException(i10 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.f31341B = z10;
        this.f31354c.e();
        Q.b0(this.f31354c);
    }

    public void setTabMode(int i10) {
        if (i10 != this.f31382z) {
            this.f31382z = i10;
            m();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f31364k != colorStateList) {
            this.f31364k = colorStateList;
            for (int i10 = 0; i10 < this.f31354c.getChildCount(); i10++) {
                View childAt = this.f31354c.getChildAt(i10);
                if (childAt instanceof i) {
                    ((i) childAt).u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i10) {
        setTabRippleColor(p053e.a.a(getContext(), i10));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f31360i != colorStateList) {
            this.f31360i = colorStateList;
            N();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(androidx.viewpager.widget.a aVar) {
        I(aVar, false);
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.f31344E != z10) {
            this.f31344E = z10;
            for (int i10 = 0; i10 < this.f31354c.getChildCount(); i10++) {
                View childAt = this.f31354c.getChildAt(i10);
                if (childAt instanceof i) {
                    ((i) childAt).u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i10) {
        setUnboundedRipple(getResources().getBoolean(i10));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        L(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public g x(int i10) {
        if (i10 < 0 || i10 >= getTabCount()) {
            return null;
        }
        return this.f31352a.get(i10);
    }

    public boolean z() {
        return this.f31341B;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f31338n0;
        super(p215q5.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f31352a = new ArrayList<>();
        this.f31366l = new GradientDrawable();
        this.f31368m = 0;
        this.f31374r = Integer.MAX_VALUE;
        this.f31342C = -1;
        this.f31347H = new ArrayList<>();
        this.f31369m0 = new p146l0.f(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        f fVar = new f(context2);
        this.f31354c = fVar;
        super.addView(fVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.TabLayout, i10, i11, R$styleable.TabLayout_tabTextAppearance);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            p189o5.g gVar = new p189o5.g();
            gVar.Z(ColorStateList.valueOf(colorDrawable.getColor()));
            gVar.O(context2);
            gVar.Y(Q.t(this));
            Q.o0(this, gVar);
        }
        setSelectedTabIndicator(p151l5.c.d(context2, typedArrayH, R$styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(typedArrayH.getColor(R$styleable.TabLayout_tabIndicatorColor, 0));
        fVar.g(typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabIndicatorHeight, -1));
        setSelectedTabIndicatorGravity(typedArrayH.getInt(R$styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorAnimationMode(typedArrayH.getInt(R$styleable.TabLayout_tabIndicatorAnimationMode, 0));
        setTabIndicatorFullWidth(typedArrayH.getBoolean(R$styleable.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabPadding, 0);
        this.f31358g = dimensionPixelSize;
        this.f31357f = dimensionPixelSize;
        this.f31356e = dimensionPixelSize;
        this.f31355d = dimensionPixelSize;
        this.f31355d = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingStart, dimensionPixelSize);
        this.f31356e = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingTop, this.f31356e);
        this.f31357f = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingEnd, this.f31357f);
        this.f31358g = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabPaddingBottom, this.f31358g);
        int resourceId = typedArrayH.getResourceId(R$styleable.TabLayout_tabTextAppearance, R$style.TextAppearance_Design_Tab);
        this.f31359h = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, androidx.appcompat.R$styleable.TextAppearance);
        try {
            this.f31371o = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R$styleable.TextAppearance_android_textSize, 0);
            this.f31360i = p151l5.c.a(context2, typedArrayObtainStyledAttributes, androidx.appcompat.R$styleable.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayH.hasValue(R$styleable.TabLayout_tabTextColor)) {
                this.f31360i = p151l5.c.a(context2, typedArrayH, R$styleable.TabLayout_tabTextColor);
            }
            if (typedArrayH.hasValue(R$styleable.TabLayout_tabSelectedTextColor)) {
                this.f31360i = p(this.f31360i.getDefaultColor(), typedArrayH.getColor(R$styleable.TabLayout_tabSelectedTextColor, 0));
            }
            this.f31362j = p151l5.c.a(context2, typedArrayH, R$styleable.TabLayout_tabIconTint);
            this.f31370n = o.f(typedArrayH.getInt(R$styleable.TabLayout_tabIconTintMode, -1), null);
            this.f31364k = p151l5.c.a(context2, typedArrayH, R$styleable.TabLayout_tabRippleColor);
            this.f31380x = typedArrayH.getInt(R$styleable.TabLayout_tabIndicatorAnimationDuration, 300);
            this.f31375s = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabMinWidth, -1);
            this.f31376t = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabMaxWidth, -1);
            this.f31373q = typedArrayH.getResourceId(R$styleable.TabLayout_tabBackground, 0);
            this.f31378v = typedArrayH.getDimensionPixelSize(R$styleable.TabLayout_tabContentStart, 0);
            this.f31382z = typedArrayH.getInt(R$styleable.TabLayout_tabMode, 1);
            this.f31379w = typedArrayH.getInt(R$styleable.TabLayout_tabGravity, 0);
            this.f31340A = typedArrayH.getBoolean(R$styleable.TabLayout_tabInlineLabel, false);
            this.f31344E = typedArrayH.getBoolean(R$styleable.TabLayout_tabUnboundedRipple, false);
            typedArrayH.recycle();
            Resources resources = getResources();
            this.f31372p = resources.getDimensionPixelSize(R$dimen.design_tab_text_size_2line);
            this.f31377u = resources.getDimensionPixelSize(R$dimen.design_tab_scrollable_min_width);
            m();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10) {
        j(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.f31346G;
        if (cVar2 != null) {
            E(cVar2);
        }
        this.f31346G = cVar;
        if (cVar != null) {
            c(cVar);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        j(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        j(view);
    }

    public void setSelectedTabIndicator(int i10) {
        if (i10 != 0) {
            setSelectedTabIndicator(p053e.a.b(getContext(), i10));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public static class j implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewPager f31423a;

        public j(ViewPager viewPager) {
            this.f31423a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(g gVar) {
            this.f31423a.setCurrentItem(gVar.g());
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(g gVar) {
        }
    }
}
