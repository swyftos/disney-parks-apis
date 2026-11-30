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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
abstract class AbsActionBarView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f1359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f1360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ActionMenuView f1361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ActionMenuPresenter f1362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f1363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected b1 f1364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1366h;

    protected class a implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1367a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1368b;

        protected a() {
        }

        public a a(b1 b1Var, int i6) {
            AbsActionBarView.this.f1364f = b1Var;
            this.f1368b = i6;
            return this;
        }

        @Override // androidx.core.view.c1
        public void onAnimationCancel(View view) {
            this.f1367a = true;
        }

        @Override // androidx.core.view.c1
        public void onAnimationEnd(View view) {
            if (this.f1367a) {
                return;
            }
            AbsActionBarView absActionBarView = AbsActionBarView.this;
            absActionBarView.f1364f = null;
            AbsActionBarView.super.setVisibility(this.f1368b);
        }

        @Override // androidx.core.view.c1
        public void onAnimationStart(View view) {
            AbsActionBarView.super.setVisibility(0);
            this.f1367a = false;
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
        b1 b1Var = this.f1364f;
        if (b1Var != null) {
            b1Var.c();
        }
        if (i6 != 0) {
            b1 b1VarB = r0.e(this).b(0.0f);
            b1VarB.e(j6);
            b1VarB.g(this.f1359a.a(b1VarB, i6));
            return b1VarB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        b1 b1VarB2 = r0.e(this).b(1.0f);
        b1VarB2.e(j6);
        b1VarB2.g(this.f1359a.a(b1VarB2, i6));
        return b1VarB2;
    }

    public int getAnimatedVisibility() {
        return this.f1364f != null ? this.f1359a.f1368b : getVisibility();
    }

    public int getContentHeight() {
        return this.f1363e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, i.j.f12286a, i.a.f12149c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(i.j.f12331j, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f1362d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1366h = false;
        }
        if (!this.f1366h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1366h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1366h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1365g = false;
        }
        if (!this.f1365g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1365g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1365g = false;
        }
        return true;
    }

    public void setContentHeight(int i6) {
        this.f1363e = i6;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        if (i6 != getVisibility()) {
            b1 b1Var = this.f1364f;
            if (b1Var != null) {
                b1Var.c();
            }
            super.setVisibility(i6);
        }
    }

    AbsActionBarView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1359a = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i.a.f12147a, typedValue, true) || typedValue.resourceId == 0) {
            this.f1360b = context;
        } else {
            this.f1360b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
