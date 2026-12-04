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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ActionBarContextView extends AbstractC0774a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f6508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f6509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f6510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f6511l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f6512m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LinearLayout f6513n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f6514o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f6515p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6516q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6517r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6518s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6519t;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f6520a;

        a(androidx.appcompat.view.b bVar) {
            this.f6520a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f6520a.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f6513n == null) {
            LayoutInflater.from(getContext()).inflate(R$layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f6513n = linearLayout;
            this.f6514o = (TextView) linearLayout.findViewById(R$id.action_bar_title);
            this.f6515p = (TextView) this.f6513n.findViewById(R$id.action_bar_subtitle);
            if (this.f6516q != 0) {
                this.f6514o.setTextAppearance(getContext(), this.f6516q);
            }
            if (this.f6517r != 0) {
                this.f6515p.setTextAppearance(getContext(), this.f6517r);
            }
        }
        this.f6514o.setText(this.f6508i);
        this.f6515p.setText(this.f6509j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f6508i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f6509j);
        this.f6515p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f6513n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f6513n.getParent() == null) {
            addView(this.f6513n);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0774a
    public /* bridge */ /* synthetic */ Ta.a0 f(int i5, long j5) {
        return super.f(i5, j5);
    }

    public void g() {
        if (this.f6510k == null) {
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

    @Override // androidx.appcompat.widget.AbstractC0774a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC0774a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f6509j;
    }

    public CharSequence getTitle() {
        return this.f6508i;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f6510k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f6519t, (ViewGroup) this, false);
            this.f6510k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f6510k);
        }
        View viewFindViewById = this.f6510k.findViewById(R$id.action_mode_close_button);
        this.f6511l = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) bVar.e();
        C0776c c0776c = this.f6995d;
        if (c0776c != null) {
            c0776c.y();
        }
        C0776c c0776c2 = new C0776c(getContext());
        this.f6995d = c0776c2;
        c0776c2.J(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        gVar.c(this.f6995d, this.f6993b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f6995d.o(this);
        this.f6994c = actionMenuView;
        Ta.Q.o0(actionMenuView, null);
        addView(this.f6994c, layoutParams);
    }

    public boolean j() {
        return this.f6518s;
    }

    public void k() {
        removeAllViews();
        this.f6512m = null;
        this.f6994c = null;
        this.f6995d = null;
        View view = this.f6511l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        C0776c c0776c = this.f6995d;
        if (c0776c != null) {
            return c0776c.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0776c c0776c = this.f6995d;
        if (c0776c != null) {
            c0776c.B();
            this.f6995d.C();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0774a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        boolean zB = f0.b(this);
        int paddingRight = zB ? (i7 - i5) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i8 - i6) - getPaddingTop()) - getPaddingBottom();
        View view = this.f6510k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f6510k.getLayoutParams();
            int i9 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i10 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = AbstractC0774a.d(paddingRight, i9, zB);
            paddingRight = AbstractC0774a.d(iD + e(this.f6510k, iD, paddingTop, paddingTop2, zB), i10, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f6513n;
        if (linearLayout != null && this.f6512m == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f6513n, iE, paddingTop, paddingTop2, zB);
        }
        View view2 = this.f6512m;
        if (view2 != null) {
            e(view2, iE, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i7 - i5) - getPaddingRight();
        ActionMenuView actionMenuView = this.f6994c;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        if (View.MeasureSpec.getMode(i5) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i6) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i5);
        int size2 = this.f6996e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i6);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f6510k;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f6510k.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f6994c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f6994c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f6513n;
        if (linearLayout != null && this.f6512m == null) {
            if (this.f6518s) {
                this.f6513n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f6513n.getMeasuredWidth();
                boolean z4 = measuredWidth <= paddingLeft;
                if (z4) {
                    paddingLeft -= measuredWidth;
                }
                this.f6513n.setVisibility(z4 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f6512m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i7 = layoutParams.width;
            int i8 = i7 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i7 >= 0) {
                paddingLeft = Math.min(i7, paddingLeft);
            }
            int i9 = layoutParams.height;
            int i10 = i9 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i9 >= 0) {
                iMin = Math.min(i9, iMin);
            }
            this.f6512m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i8), View.MeasureSpec.makeMeasureSpec(iMin, i10));
        }
        if (this.f6996e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            int measuredHeight = getChildAt(i12).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i11) {
                i11 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i11);
    }

    @Override // androidx.appcompat.widget.AbstractC0774a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC0774a
    public void setContentHeight(int i5) {
        this.f6996e = i5;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f6512m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f6512m = view;
        if (view != null && (linearLayout = this.f6513n) != null) {
            removeView(linearLayout);
            this.f6513n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f6509j = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f6508i = charSequence;
        i();
        Ta.Q.n0(this, charSequence);
    }

    public void setTitleOptional(boolean z4) {
        if (z4 != this.f6518s) {
            requestLayout();
        }
        this.f6518s = z4;
    }

    @Override // androidx.appcompat.widget.AbstractC0774a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i5) {
        super.setVisibility(i5);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        Y yV = Y.v(context, attributeSet, R$styleable.ActionMode, i5, 0);
        Ta.Q.o0(this, yV.g(R$styleable.ActionMode_background));
        this.f6516q = yV.n(R$styleable.ActionMode_titleTextStyle, 0);
        this.f6517r = yV.n(R$styleable.ActionMode_subtitleTextStyle, 0);
        this.f6996e = yV.m(R$styleable.ActionMode_height, 0);
        this.f6519t = yV.n(R$styleable.ActionMode_closeItemLayout, R$layout.abc_action_mode_close_item_material);
        yV.w();
    }
}
