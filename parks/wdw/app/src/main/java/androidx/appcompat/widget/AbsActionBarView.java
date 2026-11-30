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
import androidx.core.view.b1;
import androidx.core.view.c1;
import androidx.core.view.r0;

/* JADX INFO: loaded from: classes.dex */
abstract class AbsActionBarView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f1356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f1357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ActionMenuView f1358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ActionMenuPresenter f1359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f1360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected b1 f1361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1363h;

    protected class a implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1364a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1365b;

        protected a() {
        }

        public a a(b1 b1Var, int i6) {
            AbsActionBarView.this.f1361f = b1Var;
            this.f1365b = i6;
            return this;
        }

        @Override // androidx.core.view.c1
        public void onAnimationCancel(View view) {
            this.f1364a = true;
        }

        @Override // androidx.core.view.c1
        public void onAnimationEnd(View view) {
            if (this.f1364a) {
                return;
            }
            AbsActionBarView absActionBarView = AbsActionBarView.this;
            absActionBarView.f1361f = null;
            AbsActionBarView.super.setVisibility(this.f1365b);
        }

        @Override // androidx.core.view.c1
        public void onAnimationStart(View view) {
            AbsActionBarView.super.setVisibility(0);
            this.f1364a = false;
        }
    }

    AbsActionBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected static int d(int i6, int i7, boolean z5) {
        return z5 ? i6 - i7 : i6 + i7;
    }

    protected int c(View view, int i6, int i7, int i8) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i6, androidx.customview.widget.a.INVALID_ID), i7);
        return Math.max(0, (i6 - view.getMeasuredWidth()) - i8);
    }

    protected int e(View view, int i6, int i7, int i8, boolean z5) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = i7 + ((i8 - measuredHeight) / 2);
        if (z5) {
            view.layout(i6 - measuredWidth, i9, i6, measuredHeight + i9);
        } else {
            view.layout(i6, i9, i6 + measuredWidth, measuredHeight + i9);
        }
        return z5 ? -measuredWidth : measuredWidth;
    }

    public b1 f(int i6, long j6) {
        b1 b1Var = this.f1361f;
        if (b1Var != null) {
            b1Var.c();
        }
        if (i6 != 0) {
            b1 b1VarB = r0.e(this).b(0.0f);
            b1VarB.e(j6);
            b1VarB.g(this.f1356a.a(b1VarB, i6));
            return b1VarB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        b1 b1VarB2 = r0.e(this).b(1.0f);
        b1VarB2.e(j6);
        b1VarB2.g(this.f1356a.a(b1VarB2, i6));
        return b1VarB2;
    }

    public int getAnimatedVisibility() {
        return this.f1361f != null ? this.f1356a.f1365b : getVisibility();
    }

    public int getContentHeight() {
        return this.f1360e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, i.j.ActionBar, i.a.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(i.j.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f1359d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1363h = false;
        }
        if (!this.f1363h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1363h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1363h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1362g = false;
        }
        if (!this.f1362g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1362g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1362g = false;
        }
        return true;
    }

    public void setContentHeight(int i6) {
        this.f1360e = i6;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        if (i6 != getVisibility()) {
            b1 b1Var = this.f1361f;
            if (b1Var != null) {
                b1Var.c();
            }
            super.setVisibility(i6);
        }
    }

    AbsActionBarView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1356a = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i.a.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f1357b = context;
        } else {
            this.f1357b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
