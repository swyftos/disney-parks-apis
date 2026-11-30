package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.a1;
import androidx.core.view.q0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class ActionBarContextView extends AbsActionBarView {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f1460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f1461j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f1462k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f1463l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f1464m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LinearLayout f1465n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f1466o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f1467p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1468q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1469r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1470s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1471t;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f1472a;

        a(androidx.appcompat.view.b bVar) {
            this.f1472a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f1472a.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f1465n == null) {
            LayoutInflater.from(getContext()).inflate(i.g.f16860a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1465n = linearLayout;
            this.f1466o = (TextView) linearLayout.findViewById(i.f.f16838e);
            this.f1467p = (TextView) this.f1465n.findViewById(i.f.f16837d);
            if (this.f1468q != 0) {
                this.f1466o.setTextAppearance(getContext(), this.f1468q);
            }
            if (this.f1469r != 0) {
                this.f1467p.setTextAppearance(getContext(), this.f1469r);
            }
        }
        this.f1466o.setText(this.f1460i);
        this.f1467p.setText(this.f1461j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f1460i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f1461j);
        this.f1467p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f1465n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f1465n.getParent() == null) {
            addView(this.f1465n);
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ a1 f(int i6, long j6) {
        return super.f(i6, j6);
    }

    public void g() {
        if (this.f1462k == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f1461j;
    }

    public CharSequence getTitle() {
        return this.f1460i;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f1462k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f1471t, (ViewGroup) this, false);
            this.f1462k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f1462k);
        }
        View viewFindViewById = this.f1462k.findViewById(i.f.f16842i);
        this.f1463l = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) bVar.e();
        ActionMenuPresenter actionMenuPresenter = this.f1442d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.y();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.f1442d = actionMenuPresenter2;
        actionMenuPresenter2.J(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        fVar.c(this.f1442d, this.f1440b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f1442d.o(this);
        this.f1441c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f1441c, layoutParams);
    }

    public boolean j() {
        return this.f1470s;
    }

    public void k() {
        removeAllViews();
        this.f1464m = null;
        this.f1441c = null;
        this.f1442d = null;
        View view = this.f1463l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        ActionMenuPresenter actionMenuPresenter = this.f1442d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f1442d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.B();
            this.f1442d.C();
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        boolean zB = o0.b(this);
        int paddingRight = zB ? (i8 - i6) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1462k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1462k.getLayoutParams();
            int i10 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i11 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = AbsActionBarView.d(paddingRight, i10, zB);
            paddingRight = AbsActionBarView.d(iD + e(this.f1462k, iD, paddingTop, paddingTop2, zB), i11, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f1465n;
        if (linearLayout != null && this.f1464m == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f1465n, iE, paddingTop, paddingTop2, zB);
        }
        View view2 = this.f1464m;
        if (view2 != null) {
            e(view2, iE, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i8 - i6) - getPaddingRight();
        ActionMenuView actionMenuView = this.f1441c;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (View.MeasureSpec.getMode(i6) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i7) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i6);
        int size2 = this.f1443e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i7);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f1462k;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1462k.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f1441c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f1441c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f1465n;
        if (linearLayout != null && this.f1464m == null) {
            if (this.f1470s) {
                this.f1465n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f1465n.getMeasuredWidth();
                boolean z6 = measuredWidth <= paddingLeft;
                if (z6) {
                    paddingLeft -= measuredWidth;
                }
                this.f1465n.setVisibility(z6 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f1464m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i8 = layoutParams.width;
            int i9 = i8 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i8 >= 0) {
                paddingLeft = Math.min(i8, paddingLeft);
            }
            int i10 = layoutParams.height;
            int i11 = i10 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i10 >= 0) {
                iMin = Math.min(i10, iMin);
            }
            this.f1464m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i9), View.MeasureSpec.makeMeasureSpec(iMin, i11));
        }
        if (this.f1443e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            int measuredHeight = getChildAt(i13).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i12) {
                i12 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i12);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public void setContentHeight(int i6) {
        this.f1443e = i6;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1464m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1464m = view;
        if (view != null && (linearLayout = this.f1465n) != null) {
            removeView(linearLayout);
            this.f1465n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1461j = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f1460i = charSequence;
        i();
        q0.n0(this, charSequence);
    }

    public void setTitleOptional(boolean z6) {
        if (z6 != this.f1470s) {
            requestLayout();
        }
        this.f1470s = z6;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i6) {
        super.setVisibility(i6);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.f16771j);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        h0 h0VarV = h0.v(context, attributeSet, i.j.f17021y, i6, 0);
        setBackground(h0VarV.g(i.j.f17026z));
        this.f1468q = h0VarV.n(i.j.D, 0);
        this.f1469r = h0VarV.n(i.j.C, 0);
        this.f1443e = h0VarV.m(i.j.B, 0);
        this.f1471t = h0VarV.n(i.j.A, i.g.f16863d);
        h0VarV.x();
    }
}
