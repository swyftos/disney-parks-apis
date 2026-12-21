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
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ActionBarContextView extends AbstractC2247a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f15860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f15861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f15862k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f15863l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f15864m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LinearLayout f15865n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f15866o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f15867p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f15868q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f15869r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f15870s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f15871t;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f15872a;

        a(androidx.appcompat.view.b bVar) {
            this.f15872a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f15872a.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f15865n == null) {
            LayoutInflater.from(getContext()).inflate(R$layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f15865n = linearLayout;
            this.f15866o = (TextView) linearLayout.findViewById(R$id.action_bar_title);
            this.f15867p = (TextView) this.f15865n.findViewById(R$id.action_bar_subtitle);
            if (this.f15868q != 0) {
                this.f15866o.setTextAppearance(getContext(), this.f15868q);
            }
            if (this.f15869r != 0) {
                this.f15867p.setTextAppearance(getContext(), this.f15869r);
            }
        }
        this.f15866o.setText(this.f15860i);
        this.f15867p.setText(this.f15861j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f15860i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f15861j);
        this.f15867p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f15865n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f15865n.getParent() == null) {
            addView(this.f15865n);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC2247a
    public /* bridge */ /* synthetic */ p159m0.a0 f(int i10, long j10) {
        return super.f(i10, j10);
    }

    public void g() {
        if (this.f15862k == null) {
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

    @Override // androidx.appcompat.widget.AbstractC2247a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC2247a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f15861j;
    }

    public CharSequence getTitle() {
        return this.f15860i;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f15862k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f15871t, (ViewGroup) this, false);
            this.f15862k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f15862k);
        }
        View viewFindViewById = this.f15862k.findViewById(R$id.action_mode_close_button);
        this.f15863l = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) bVar.e();
        C2249c c2249c = this.f16347d;
        if (c2249c != null) {
            c2249c.y();
        }
        C2249c c2249c2 = new C2249c(getContext());
        this.f16347d = c2249c2;
        c2249c2.J(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        gVar.c(this.f16347d, this.f16345b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f16347d.o(this);
        this.f16346c = actionMenuView;
        p159m0.Q.o0(actionMenuView, null);
        addView(this.f16346c, layoutParams);
    }

    public boolean j() {
        return this.f15870s;
    }

    public void k() {
        removeAllViews();
        this.f15864m = null;
        this.f16346c = null;
        this.f16347d = null;
        View view = this.f15863l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        C2249c c2249c = this.f16347d;
        if (c2249c != null) {
            return c2249c.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2249c c2249c = this.f16347d;
        if (c2249c != null) {
            c2249c.B();
            this.f16347d.C();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC2247a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean zB = f0.b(this);
        int paddingRight = zB ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f15862k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f15862k.getLayoutParams();
            int i14 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = AbstractC2247a.d(paddingRight, i14, zB);
            paddingRight = AbstractC2247a.d(iD + e(this.f15862k, iD, paddingTop, paddingTop2, zB), i15, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f15865n;
        if (linearLayout != null && this.f15864m == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f15865n, iE, paddingTop, paddingTop2, zB);
        }
        View view2 = this.f15864m;
        if (view2 != null) {
            e(view2, iE, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f16346c;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f16348e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f15862k;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f15862k.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f16346c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f16346c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f15865n;
        if (linearLayout != null && this.f15864m == null) {
            if (this.f15870s) {
                this.f15865n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f15865n.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f15865n.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f15864m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            int i15 = i14 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i14 >= 0) {
                iMin = Math.min(i14, iMin);
            }
            this.f15864m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(iMin, i15));
        }
        if (this.f16348e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // androidx.appcompat.widget.AbstractC2247a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC2247a
    public void setContentHeight(int i10) {
        this.f16348e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f15864m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f15864m = view;
        if (view != null && (linearLayout = this.f15865n) != null) {
            removeView(linearLayout);
            this.f15865n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f15861j = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f15860i = charSequence;
        i();
        p159m0.Q.n0(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f15870s) {
            requestLayout();
        }
        this.f15870s = z10;
    }

    @Override // androidx.appcompat.widget.AbstractC2247a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Y yV = Y.v(context, attributeSet, R$styleable.ActionMode, i10, 0);
        p159m0.Q.o0(this, yV.g(R$styleable.ActionMode_background));
        this.f15868q = yV.n(R$styleable.ActionMode_titleTextStyle, 0);
        this.f15869r = yV.n(R$styleable.ActionMode_subtitleTextStyle, 0);
        this.f16348e = yV.m(R$styleable.ActionMode_height, 0);
        this.f15871t = yV.n(R$styleable.ActionMode_closeItemLayout, R$layout.abc_action_mode_close_item_material);
        yV.w();
    }
}
