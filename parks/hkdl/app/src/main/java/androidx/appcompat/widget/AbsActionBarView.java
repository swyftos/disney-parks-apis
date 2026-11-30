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
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.core.view.q0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
abstract class AbsActionBarView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f1439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f1440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ActionMenuView f1441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ActionMenuPresenter f1442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f1443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected a1 f1444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1446h;

    protected class a implements b1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1447a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1448b;

        protected a() {
        }

        public a a(a1 a1Var, int i6) {
            AbsActionBarView.this.f1444f = a1Var;
            this.f1448b = i6;
            return this;
        }

        @Override // androidx.core.view.b1
        public void onAnimationCancel(View view) {
            this.f1447a = true;
        }

        @Override // androidx.core.view.b1
        public void onAnimationEnd(View view) {
            if (this.f1447a) {
                return;
            }
            AbsActionBarView absActionBarView = AbsActionBarView.this;
            absActionBarView.f1444f = null;
            AbsActionBarView.super.setVisibility(this.f1448b);
        }

        @Override // androidx.core.view.b1
        public void onAnimationStart(View view) {
            AbsActionBarView.super.setVisibility(0);
            this.f1447a = false;
        }
    }

    AbsActionBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected static int d(int i6, int i7, boolean z6) {
        return z6 ? i6 - i7 : i6 + i7;
    }

    protected int c(View view, int i6, int i7, int i8) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), i7);
        return Math.max(0, (i6 - view.getMeasuredWidth()) - i8);
    }

    protected int e(View view, int i6, int i7, int i8, boolean z6) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = i7 + ((i8 - measuredHeight) / 2);
        if (z6) {
            view.layout(i6 - measuredWidth, i9, i6, measuredHeight + i9);
        } else {
            view.layout(i6, i9, i6 + measuredWidth, measuredHeight + i9);
        }
        return z6 ? -measuredWidth : measuredWidth;
    }

    public a1 f(int i6, long j6) {
        a1 a1Var = this.f1444f;
        if (a1Var != null) {
            a1Var.c();
        }
        if (i6 != 0) {
            a1 a1VarB = q0.e(this).b(0.0f);
            a1VarB.e(j6);
            a1VarB.g(this.f1439a.a(a1VarB, i6));
            return a1VarB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        a1 a1VarB2 = q0.e(this).b(1.0f);
        a1VarB2.e(j6);
        a1VarB2.g(this.f1439a.a(a1VarB2, i6));
        return a1VarB2;
    }

    public int getAnimatedVisibility() {
        return this.f1444f != null ? this.f1439a.f1448b : getVisibility();
    }

    public int getContentHeight() {
        return this.f1443e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, i.j.f16901a, i.a.f16764c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(i.j.f16946j, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f1442d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1446h = false;
        }
        if (!this.f1446h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1446h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1446h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1445g = false;
        }
        if (!this.f1445g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1445g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1445g = false;
        }
        return true;
    }

    public void setContentHeight(int i6) {
        this.f1443e = i6;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        if (i6 != getVisibility()) {
            a1 a1Var = this.f1444f;
            if (a1Var != null) {
                a1Var.c();
            }
            super.setVisibility(i6);
        }
    }

    AbsActionBarView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1439a = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i.a.f16762a, typedValue, true) || typedValue.resourceId == 0) {
            this.f1440b = context;
        } else {
            this.f1440b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
