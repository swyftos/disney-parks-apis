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
import androidx.core.view.b1;
import androidx.core.view.r0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class ActionBarContextView extends AbsActionBarView {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f1380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f1381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f1382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f1383l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f1384m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LinearLayout f1385n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f1386o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f1387p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1388q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1389r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1390s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1391t;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f1392a;

        a(androidx.appcompat.view.b bVar) {
            this.f1392a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f1392a.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f1385n == null) {
            LayoutInflater.from(getContext()).inflate(i.g.f12245a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1385n = linearLayout;
            this.f1386o = (TextView) linearLayout.findViewById(i.f.f12223e);
            this.f1387p = (TextView) this.f1385n.findViewById(i.f.f12222d);
            if (this.f1388q != 0) {
                this.f1386o.setTextAppearance(getContext(), this.f1388q);
            }
            if (this.f1389r != 0) {
                this.f1387p.setTextAppearance(getContext(), this.f1389r);
            }
        }
        this.f1386o.setText(this.f1380i);
        this.f1387p.setText(this.f1381j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f1380i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f1381j);
        this.f1387p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f1385n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f1385n.getParent() == null) {
            addView(this.f1385n);
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ b1 f(int i6, long j6) {
        return super.f(i6, j6);
    }

    public void g() {
        if (this.f1382k == null) {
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
        return this.f1381j;
    }

    public CharSequence getTitle() {
        return this.f1380i;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f1382k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f1391t, (ViewGroup) this, false);
            this.f1382k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f1382k);
        }
        View viewFindViewById = this.f1382k.findViewById(i.f.f12227i);
        this.f1383l = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) bVar.e();
        ActionMenuPresenter actionMenuPresenter = this.f1362d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.y();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.f1362d = actionMenuPresenter2;
        actionMenuPresenter2.J(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        fVar.c(this.f1362d, this.f1360b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f1362d.o(this);
        this.f1361c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f1361c, layoutParams);
    }

    public boolean j() {
        return this.f1390s;
    }

    public void k() {
        removeAllViews();
        this.f1384m = null;
        this.f1361c = null;
        this.f1362d = null;
        View view = this.f1383l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        ActionMenuPresenter actionMenuPresenter = this.f1362d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f1362d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.B();
            this.f1362d.C();
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        boolean zB = o0.b(this);
        int paddingRight = zB ? (i8 - i6) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1382k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1382k.getLayoutParams();
            int i10 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i11 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = AbsActionBarView.d(paddingRight, i10, zB);
            paddingRight = AbsActionBarView.d(iD + e(this.f1382k, iD, paddingTop, paddingTop2, zB), i11, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f1385n;
        if (linearLayout != null && this.f1384m == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f1385n, iE, paddingTop, paddingTop2, zB);
        }
        View view2 = this.f1384m;
        if (view2 != null) {
            e(view2, iE, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i8 - i6) - getPaddingRight();
        ActionMenuView actionMenuView = this.f1361c;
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
        int size2 = this.f1363e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i7);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, androidx.customview.widget.a.INVALID_ID);
        View view = this.f1382k;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1382k.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f1361c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f1361c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f1385n;
        if (linearLayout != null && this.f1384m == null) {
            if (this.f1390s) {
                this.f1385n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f1385n.getMeasuredWidth();
                boolean z5 = measuredWidth <= paddingLeft;
                if (z5) {
                    paddingLeft -= measuredWidth;
                }
                this.f1385n.setVisibility(z5 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f1384m;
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
            this.f1384m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i9), View.MeasureSpec.makeMeasureSpec(iMin, i11));
        }
        if (this.f1363e > 0) {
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
        this.f1363e = i6;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1384m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1384m = view;
        if (view != null && (linearLayout = this.f1385n) != null) {
            removeView(linearLayout);
            this.f1385n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1381j = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f1380i = charSequence;
        i();
        r0.p0(this, charSequence);
    }

    public void setTitleOptional(boolean z5) {
        if (z5 != this.f1390s) {
            requestLayout();
        }
        this.f1390s = z5;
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
        this(context, attributeSet, i.a.f12156j);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        h0 h0VarV = h0.v(context, attributeSet, i.j.f12406y, i6, 0);
        setBackground(h0VarV.g(i.j.f12411z));
        this.f1388q = h0VarV.n(i.j.D, 0);
        this.f1389r = h0VarV.n(i.j.C, 0);
        this.f1363e = h0VarV.m(i.j.B, 0);
        this.f1391t = h0VarV.n(i.j.A, i.g.f12248d);
        h0VarV.x();
    }
}
