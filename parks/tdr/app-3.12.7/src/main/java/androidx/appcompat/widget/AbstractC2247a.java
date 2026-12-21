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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class AbstractC2247a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final C0189a f16344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f16345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ActionMenuView f16346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected C2249c f16347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f16348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected p159m0.a0 f16349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16351h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbsActionBarView.java */
    protected class C0189a implements p159m0.b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f16352a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f16353b;

        protected C0189a() {
        }

        @Override // p159m0.b0
        public void a(View view) {
            this.f16352a = true;
        }

        @Override // p159m0.b0
        public void b(View view) {
            if (this.f16352a) {
                return;
            }
            AbstractC2247a abstractC2247a = AbstractC2247a.this;
            abstractC2247a.f16349f = null;
            AbstractC2247a.super.setVisibility(this.f16353b);
        }

        @Override // p159m0.b0
        public void c(View view) {
            AbstractC2247a.super.setVisibility(0);
            this.f16352a = false;
        }

        public C0189a d(p159m0.a0 a0Var, int i10) {
            AbstractC2247a.this.f16349f = a0Var;
            this.f16353b = i10;
            return this;
        }
    }

    AbstractC2247a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected static int d(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    protected int c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    protected int e(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public p159m0.a0 f(int i10, long j10) {
        p159m0.a0 a0Var = this.f16349f;
        if (a0Var != null) {
            a0Var.c();
        }
        if (i10 != 0) {
            p159m0.a0 a0VarB = p159m0.Q.e(this).b(0.0f);
            a0VarB.g(j10);
            a0VarB.i(this.f16344a.d(a0VarB, i10));
            return a0VarB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        p159m0.a0 a0VarB2 = p159m0.Q.e(this).b(1.0f);
        a0VarB2.g(j10);
        a0VarB2.i(this.f16344a.d(a0VarB2, i10));
        return a0VarB2;
    }

    public int getAnimatedVisibility() {
        return this.f16349f != null ? this.f16344a.f16353b : getVisibility();
    }

    public int getContentHeight() {
        return this.f16348e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        C2249c c2249c = this.f16347d;
        if (c2249c != null) {
            c2249c.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f16351h = false;
        }
        if (!this.f16351h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f16351h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f16351h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f16350g = false;
        }
        if (!this.f16350g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f16350g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f16350g = false;
        }
        return true;
    }

    public void setContentHeight(int i10) {
        this.f16348e = i10;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            p159m0.a0 a0Var = this.f16349f;
            if (a0Var != null) {
                a0Var.c();
            }
            super.setVisibility(i10);
        }
    }

    AbstractC2247a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f16344a = new C0189a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f16345b = context;
        } else {
            this.f16345b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
