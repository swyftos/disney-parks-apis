package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;

/* JADX INFO: renamed from: androidx.appcompat.widget.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbsActionBarView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class AbstractC0774a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final C0073a f6992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f6993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ActionMenuView f6994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected C0776c f6995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f6996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Ta.a0 f6997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6999h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbsActionBarView.java */
    protected class C0073a implements Ta.b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7000a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7001b;

        protected C0073a() {
        }

        @Override // Ta.b0
        public void a(View view) {
            this.f7000a = true;
        }

        @Override // Ta.b0
        public void b(View view) {
            if (this.f7000a) {
                return;
            }
            AbstractC0774a abstractC0774a = AbstractC0774a.this;
            abstractC0774a.f6997f = null;
            AbstractC0774a.super.setVisibility(this.f7001b);
        }

        @Override // Ta.b0
        public void c(View view) {
            AbstractC0774a.super.setVisibility(0);
            this.f7000a = false;
        }

        public C0073a d(Ta.a0 a0Var, int i5) {
            AbstractC0774a.this.f6997f = a0Var;
            this.f7001b = i5;
            return this;
        }
    }

    AbstractC0774a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected static int d(int i5, int i6, boolean z4) {
        return z4 ? i5 - i6 : i5 + i6;
    }

    protected int c(View view, int i5, int i6, int i7) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), i6);
        return Math.max(0, (i5 - view.getMeasuredWidth()) - i7);
    }

    protected int e(View view, int i5, int i6, int i7, boolean z4) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i8 = i6 + ((i7 - measuredHeight) / 2);
        if (z4) {
            view.layout(i5 - measuredWidth, i8, i5, measuredHeight + i8);
        } else {
            view.layout(i5, i8, i5 + measuredWidth, measuredHeight + i8);
        }
        return z4 ? -measuredWidth : measuredWidth;
    }

    public Ta.a0 f(int i5, long j5) {
        Ta.a0 a0Var = this.f6997f;
        if (a0Var != null) {
            a0Var.c();
        }
        if (i5 != 0) {
            Ta.a0 a0VarB = Ta.Q.e(this).b(0.0f);
            a0VarB.g(j5);
            a0VarB.i(this.f6992a.d(a0VarB, i5));
            return a0VarB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        Ta.a0 a0VarB2 = Ta.Q.e(this).b(1.0f);
        a0VarB2.g(j5);
        a0VarB2.i(this.f6992a.d(a0VarB2, i5));
        return a0VarB2;
    }

    public int getAnimatedVisibility() {
        return this.f6997f != null ? this.f6992a.f7001b : getVisibility();
    }

    public int getContentHeight() {
        return this.f6996e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        C0776c c0776c = this.f6995d;
        if (c0776c != null) {
            c0776c.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f6999h = false;
        }
        if (!this.f6999h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f6999h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f6999h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f6998g = false;
        }
        if (!this.f6998g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f6998g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f6998g = false;
        }
        return true;
    }

    public void setContentHeight(int i5) {
        this.f6996e = i5;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        if (i5 != getVisibility()) {
            Ta.a0 a0Var = this.f6997f;
            if (a0Var != null) {
                a0Var.c();
            }
            super.setVisibility(i5);
        }
    }

    AbstractC0774a(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f6992a = new C0073a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f6993b = context;
        } else {
            this.f6993b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
