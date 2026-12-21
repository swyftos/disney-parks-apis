package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.ArrayList;
import java.util.List;
import p159m0.C4506a;
import p159m0.G;
import p159m0.Q;
import p159m0.f0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f31275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f31276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final s f31277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.snackbar.a f31278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f31280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f31281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f31282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f31283i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f31284j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f31285k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f31286l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f31287m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f31288n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<q<B>> f31289o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Behavior f31290p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AccessibilityManager f31291q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    com.google.android.material.snackbar.b.InterfaceC0300b f31292r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final boolean f31272t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int[] f31273u = {R$attr.snackbarStyle};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f31274v = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final Handler f31271s = new Handler(Looper.getMainLooper(), new h());

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final r f31293k = new r(this);

        /* JADX INFO: Access modifiers changed from: private */
        public void P(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f31293k.c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean E(View view) {
            return this.f31293k.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f31293k.b(coordinatorLayout, view, motionEvent);
            return super.k(coordinatorLayout, view, motionEvent);
        }
    }

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f31294a;

        a(int i10) {
            this.f31294a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.J(this.f31294a);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f31277c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f31277c.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f31277c.setScaleY(fFloatValue);
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.K();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f31278d.a(70, 180);
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f31299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f31300b;

        e(int i10) {
            this.f31300b = i10;
            this.f31299a = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f31272t) {
                Q.V(BaseTransientBottomBar.this.f31277c, iIntValue - this.f31299a);
            } else {
                BaseTransientBottomBar.this.f31277c.setTranslationY(iIntValue);
            }
            this.f31299a = iIntValue;
        }
    }

    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f31302a;

        f(int i10) {
            this.f31302a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.J(this.f31302a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f31278d.b(0, 180);
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f31304a = 0;

        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f31272t) {
                Q.V(BaseTransientBottomBar.this.f31277c, iIntValue - this.f31304a);
            } else {
                BaseTransientBottomBar.this.f31277c.setTranslationY(iIntValue);
            }
            this.f31304a = iIntValue;
        }
    }

    class h implements Handler.Callback {
        h() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                ((BaseTransientBottomBar) message.obj).R();
                return true;
            }
            if (i10 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).D(message.arg1);
            return true;
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int iY;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f31277c == null || baseTransientBottomBar.f31276b == null || (iY = (BaseTransientBottomBar.this.y() - BaseTransientBottomBar.this.B()) + ((int) BaseTransientBottomBar.this.f31277c.getTranslationY())) >= BaseTransientBottomBar.this.f31286l) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f31277c.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.f31274v, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f31286l - iY;
            BaseTransientBottomBar.this.f31277c.requestLayout();
        }
    }

    class j implements G {
        j() {
        }

        @Override // p159m0.G
        public f0 a(View view, f0 f0Var) {
            BaseTransientBottomBar.this.f31283i = f0Var.h();
            BaseTransientBottomBar.this.f31284j = f0Var.i();
            BaseTransientBottomBar.this.f31285k = f0Var.j();
            BaseTransientBottomBar.this.X();
            return f0Var;
        }
    }

    class k extends C4506a {
        k() {
        }

        @Override // p159m0.C4506a
        public void g(View view, p172n0.h hVar) {
            super.g(view, hVar);
            hVar.a(1048576);
            hVar.i0(true);
        }

        @Override // p159m0.C4506a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 != 1048576) {
                return super.j(view, i10, bundle);
            }
            BaseTransientBottomBar.this.r();
            return true;
        }
    }

    class l implements com.google.android.material.snackbar.b.InterfaceC0300b {
        l() {
        }

        @Override // com.google.android.material.snackbar.b.InterfaceC0300b
        public void a(int i10) {
            Handler handler = BaseTransientBottomBar.f31271s;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.b.InterfaceC0300b
        public void c() {
            Handler handler = BaseTransientBottomBar.f31271s;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.J(3);
        }
    }

    class n implements SwipeDismissBehavior.c {
        n() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.s(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void b(int i10) {
            if (i10 == 0) {
                com.google.android.material.snackbar.b.c().k(BaseTransientBottomBar.this.f31292r);
            } else if (i10 == 1 || i10 == 2) {
                com.google.android.material.snackbar.b.c().j(BaseTransientBottomBar.this.f31292r);
            }
        }
    }

    class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s sVar = BaseTransientBottomBar.this.f31277c;
            if (sVar == null) {
                return;
            }
            if (sVar.getParent() != null) {
                BaseTransientBottomBar.this.f31277c.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f31277c.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.T();
            } else {
                BaseTransientBottomBar.this.V();
            }
        }
    }

    class p extends AnimatorListenerAdapter {
        p() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.K();
        }
    }

    public static class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.material.snackbar.b.InterfaceC0300b f31314a;

        public r(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.L(0.1f);
            swipeDismissBehavior.J(0.6f);
            swipeDismissBehavior.M(0);
        }

        public boolean a(View view) {
            return view instanceof s;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.D(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.b.c().j(this.f31314a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.b.c().k(this.f31314a);
            }
        }

        public void c(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f31314a = baseTransientBottomBar.f31292r;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static class s extends FrameLayout {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final View.OnTouchListener f31315k = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BaseTransientBottomBar<?> f31316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f31317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f31318c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f31319d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f31320e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f31321f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ColorStateList f31322g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private PorterDuff.Mode f31323h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Rect f31324i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f31325j;

        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected s(Context context, AttributeSet attributeSet) {
            super(p215q5.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R$styleable.SnackbarLayout);
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SnackbarLayout_elevation)) {
                Q.s0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SnackbarLayout_elevation, 0));
            }
            this.f31317b = typedArrayObtainStyledAttributes.getInt(R$styleable.SnackbarLayout_animationMode, 0);
            this.f31318c = typedArrayObtainStyledAttributes.getFloat(R$styleable.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
            setBackgroundTintList(p151l5.c.a(context2, typedArrayObtainStyledAttributes, R$styleable.SnackbarLayout_backgroundTint));
            setBackgroundTintMode(com.google.android.material.internal.o.f(typedArrayObtainStyledAttributes.getInt(R$styleable.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
            this.f31319d = typedArrayObtainStyledAttributes.getFloat(R$styleable.SnackbarLayout_actionTextColorAlpha, 1.0f);
            this.f31320e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SnackbarLayout_android_maxWidth, -1);
            this.f31321f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SnackbarLayout_maxActionInlineWidth, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f31315k);
            setFocusable(true);
            if (getBackground() == null) {
                Q.o0(this, d());
            }
        }

        private Drawable d() {
            float dimension = getResources().getDimension(R$dimen.mtrl_snackbar_background_corner_radius);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(p046d5.a.i(this, R$attr.colorSurface, R$attr.colorOnSurface, getBackgroundOverlayColorAlpha()));
            if (this.f31322g == null) {
                return p028c0.a.l(gradientDrawable);
            }
            Drawable drawableL = p028c0.a.l(gradientDrawable);
            p028c0.a.i(drawableL, this.f31322g);
            return drawableL;
        }

        private void e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f31324i = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f31316a = baseTransientBottomBar;
        }

        void c(ViewGroup viewGroup) {
            this.f31325j = true;
            viewGroup.addView(this);
            this.f31325j = false;
        }

        float getActionTextColorAlpha() {
            return this.f31319d;
        }

        int getAnimationMode() {
            return this.f31317b;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f31318c;
        }

        int getMaxInlineActionWidth() {
            return this.f31321f;
        }

        int getMaxWidth() {
            return this.f31320e;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f31316a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.G();
            }
            Q.h0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f31316a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.H();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f31316a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.I();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f31320e > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f31320e;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        void setAnimationMode(int i10) {
            this.f31317b = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f31322g != null) {
                drawable = p028c0.a.l(drawable.mutate());
                p028c0.a.i(drawable, this.f31322g);
                p028c0.a.j(drawable, this.f31323h);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f31322g = colorStateList;
            if (getBackground() != null) {
                Drawable drawableL = p028c0.a.l(getBackground().mutate());
                p028c0.a.i(drawableL, colorStateList);
                p028c0.a.j(drawableL, this.f31323h);
                if (drawableL != getBackground()) {
                    super.setBackgroundDrawable(drawableL);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f31323h = mode;
            if (getBackground() != null) {
                Drawable drawableL = p028c0.a.l(getBackground().mutate());
                p028c0.a.j(drawableL, mode);
                if (drawableL != getBackground()) {
                    super.setBackgroundDrawable(drawableL);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f31325j || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            e((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f31316a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.X();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f31315k);
            super.setOnClickListener(onClickListener);
        }
    }

    protected BaseTransientBottomBar(ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar) {
        this(viewGroup.getContext(), viewGroup, view, aVar);
    }

    private int A() {
        int height = this.f31277c.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f31277c.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int B() {
        int[] iArr = new int[2];
        this.f31277c.getLocationOnScreen(iArr);
        return iArr[1] + this.f31277c.getHeight();
    }

    private boolean F() {
        ViewGroup.LayoutParams layoutParams = this.f31277c.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams).f() instanceof SwipeDismissBehavior);
    }

    private void L() {
        this.f31287m = q();
        X();
    }

    private void N(CoordinatorLayout.f fVar) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorW = this.f31290p;
        if (swipeDismissBehaviorW == null) {
            swipeDismissBehaviorW = w();
        }
        if (swipeDismissBehaviorW instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorW).P(this);
        }
        swipeDismissBehaviorW.K(new n());
        fVar.o(swipeDismissBehaviorW);
        if (u() == null) {
            fVar.f17687g = 80;
        }
    }

    private boolean P() {
        return this.f31286l > 0 && !this.f31280f && F();
    }

    private void S() {
        if (O()) {
            o();
            return;
        }
        if (this.f31277c.getParent() != null) {
            this.f31277c.setVisibility(0);
        }
        K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        ValueAnimator valueAnimatorT = t(0.0f, 1.0f);
        ValueAnimator valueAnimatorX = x(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorT, valueAnimatorX);
        animatorSet.setDuration(150L);
        animatorSet.addListener(new p());
        animatorSet.start();
    }

    private void U(int i10) {
        ValueAnimator valueAnimatorT = t(1.0f, 0.0f);
        valueAnimatorT.setDuration(75L);
        valueAnimatorT.addListener(new a(i10));
        valueAnimatorT.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        int iA = A();
        if (f31272t) {
            Q.V(this.f31277c, iA);
        } else {
            this.f31277c.setTranslationY(iA);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iA, 0);
        valueAnimator.setInterpolator(X4.a.f13142b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new d());
        valueAnimator.addUpdateListener(new e(iA));
        valueAnimator.start();
    }

    private void W(int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, A());
        valueAnimator.setInterpolator(X4.a.f13142b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new f(i10));
        valueAnimator.addUpdateListener(new g());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        ViewGroup.LayoutParams layoutParams = this.f31277c.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || this.f31277c.f31324i == null) {
            Log.w(f31274v, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (this.f31277c.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = this.f31277c.f31324i.bottom + (u() != null ? this.f31287m : this.f31283i);
        marginLayoutParams.leftMargin = this.f31277c.f31324i.left + this.f31284j;
        marginLayoutParams.rightMargin = this.f31277c.f31324i.right + this.f31285k;
        marginLayoutParams.topMargin = this.f31277c.f31324i.top;
        this.f31277c.requestLayout();
        if (P()) {
            this.f31277c.removeCallbacks(this.f31282h);
            this.f31277c.post(this.f31282h);
        }
    }

    private void p(int i10) {
        if (this.f31277c.getAnimationMode() == 1) {
            U(i10);
        } else {
            W(i10);
        }
    }

    private int q() {
        if (u() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        u().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f31275a.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f31275a.getHeight()) - i10;
    }

    private ValueAnimator t(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(X4.a.f13141a);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    private ValueAnimator x(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(X4.a.f13144d);
        valueAnimatorOfFloat.addUpdateListener(new c());
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int y() {
        WindowManager windowManager = (WindowManager) this.f31276b.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    protected boolean C() {
        TypedArray typedArrayObtainStyledAttributes = this.f31276b.obtainStyledAttributes(f31273u);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    final void D(int i10) {
        if (O() && this.f31277c.getVisibility() == 0) {
            p(i10);
        } else {
            J(i10);
        }
    }

    public boolean E() {
        return com.google.android.material.snackbar.b.c().e(this.f31292r);
    }

    void G() {
        WindowInsets rootWindowInsets = this.f31277c.getRootWindowInsets();
        if (rootWindowInsets != null) {
            this.f31286l = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            X();
        }
    }

    void H() {
        if (E()) {
            f31271s.post(new m());
        }
    }

    void I() {
        if (this.f31288n) {
            S();
            this.f31288n = false;
        }
    }

    void J(int i10) {
        com.google.android.material.snackbar.b.c().h(this.f31292r);
        List<q<B>> list = this.f31289o;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f31289o.get(size).a(this, i10);
            }
        }
        ViewParent parent = this.f31277c.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f31277c);
        }
    }

    void K() {
        com.google.android.material.snackbar.b.c().i(this.f31292r);
        List<q<B>> list = this.f31289o;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f31289o.get(size).b(this);
            }
        }
    }

    public B M(int i10) {
        this.f31279e = i10;
        return this;
    }

    boolean O() {
        AccessibilityManager accessibilityManager = this.f31291q;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public void Q() {
        com.google.android.material.snackbar.b.c().m(v(), this.f31292r);
    }

    final void R() {
        if (this.f31277c.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f31277c.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                N((CoordinatorLayout.f) layoutParams);
            }
            this.f31277c.c(this.f31275a);
            L();
            this.f31277c.setVisibility(4);
        }
        if (Q.P(this.f31277c)) {
            S();
        } else {
            this.f31288n = true;
        }
    }

    public B n(q<B> qVar) {
        if (qVar == null) {
            return this;
        }
        if (this.f31289o == null) {
            this.f31289o = new ArrayList();
        }
        this.f31289o.add(qVar);
        return this;
    }

    void o() {
        this.f31277c.post(new o());
    }

    public void r() {
        s(3);
    }

    protected void s(int i10) {
        com.google.android.material.snackbar.b.c().b(this.f31292r, i10);
    }

    public View u() {
        return null;
    }

    public int v() {
        return this.f31279e;
    }

    protected SwipeDismissBehavior<? extends View> w() {
        return new Behavior();
    }

    protected int z() {
        return C() ? R$layout.mtrl_layout_snackbar : R$layout.design_layout_snackbar;
    }

    protected BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar) {
        this.f31281g = false;
        this.f31282h = new i();
        this.f31292r = new l();
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f31275a = viewGroup;
        this.f31278d = aVar;
        this.f31276b = context;
        com.google.android.material.internal.m.a(context);
        s sVar = (s) LayoutInflater.from(context).inflate(z(), viewGroup, false);
        this.f31277c = sVar;
        sVar.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.c(sVar.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(sVar.getMaxInlineActionWidth());
        }
        sVar.addView(view);
        Q.m0(sVar, 1);
        Q.v0(sVar, 1);
        Q.t0(sVar, true);
        Q.y0(sVar, new j());
        Q.k0(sVar, new k());
        this.f31291q = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public static abstract class q<B> {
        public void b(B b10) {
        }

        public void a(B b10, int i10) {
        }
    }
}
