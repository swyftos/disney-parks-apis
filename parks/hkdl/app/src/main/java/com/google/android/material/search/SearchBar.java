package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.m;
import fa0.a;
import pa0.i;
import pa0.j;
import z90.c;
import z90.e;
import z90.f;
import z90.l;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public class SearchBar extends Toolbar {
    private static final int v = l.p;
    private final TextView a;
    private final TextView b;
    private final FrameLayout c;
    private boolean d;
    private final ColorStateList e;
    private final boolean f;
    private final boolean g;
    private final Drawable h;
    private final boolean i;
    private final boolean j;
    private View k;
    private Integer l;
    private Drawable m;
    private int n;
    private boolean o;
    private i p;
    private boolean q;
    private int r;
    private ActionMenuView s;
    private ImageButton t;
    private final AppBarLayout.g u;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.c);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = parcel.readString();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    private void a() {
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists == null || this.e == null) {
            return;
        }
        appBarLayoutParentIfExists.c(this.u);
    }

    private int b(int i, int i2) {
        return i == 0 ? i2 : i;
    }

    private ActionMenuView c() {
        if (this.s == null) {
            this.s = m.a(this);
        }
        return this.s;
    }

    private ImageButton d() {
        if (this.t == null) {
            this.t = m.d(this);
        }
        return this.t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void e(View view, int i, int i2, int i3, int i4) {
        if (getLayoutDirection() == 1) {
            view.layout(getMeasuredWidth() - i3, i2, getMeasuredWidth() - i, i4);
        } else {
            view.layout(i, i2, i3, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void f() {
        int measuredWidth = (getMeasuredWidth() / 2) - (this.c.getMeasuredWidth() / 2);
        int measuredWidth2 = this.c.getMeasuredWidth() + measuredWidth;
        int measuredHeight = (getMeasuredHeight() / 2) - (this.c.getMeasuredHeight() / 2);
        int measuredHeight2 = this.c.getMeasuredHeight() + measuredHeight;
        boolean z = getLayoutDirection() == 1;
        ImageButton imageButtonC = c();
        ImageButton imageButtonD = d();
        int measuredWidth3 = (this.c.getMeasuredWidth() / 2) - (this.a.getMeasuredWidth() / 2);
        int measuredWidth4 = this.a.getMeasuredWidth() + measuredWidth3;
        int i = measuredWidth3 + measuredWidth;
        int i2 = measuredWidth4 + measuredWidth;
        ImageButton imageButton = z ? imageButtonC : imageButtonD;
        if (z) {
            imageButtonC = imageButtonD;
        }
        int iMax = imageButton != null ? Math.max(imageButton.getRight() - i, 0) : 0;
        int i3 = i + iMax;
        int i4 = i2 + iMax;
        int iMax2 = imageButtonC != null ? Math.max(i4 - imageButtonC.getLeft(), 0) : 0;
        int i5 = i3 - iMax2;
        int i6 = i4 - iMax2;
        int iMax3 = ((iMax - iMax2) + Math.max(Math.max(getPaddingLeft() - i5, getContentInsetLeft() - i5), 0)) - Math.max(Math.max(i6 - (getMeasuredWidth() - getPaddingRight()), i6 - (getMeasuredWidth() - getContentInsetRight())), 0);
        this.c.layout(measuredWidth + iMax3, measuredHeight, measuredWidth2 + iMax3, measuredHeight2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void g(View view) {
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i = measuredWidth2 + measuredWidth;
        int measuredHeight = view.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        e(view, measuredWidth2, measuredHeight2, i, measuredHeight2 + measuredHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AppBarLayout getAppBarLayoutParentIfExists() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof AppBarLayout) {
                return (AppBarLayout) parent;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable h(Drawable drawable) {
        int iD;
        if (!this.i || drawable == null) {
            return drawable;
        }
        Integer num = this.l;
        if (num != null) {
            iD = num.intValue();
        } else {
            iD = a.d(this, drawable == this.h ? c.j : c.i);
        }
        Drawable drawableR = j4.a.r(drawable.mutate());
        drawableR.setTint(iD);
        return drawableR;
    }

    private void i(int i, int i2) {
        View view = this.k;
        if (view != null) {
            view.measure(i, i2);
        }
    }

    private void j() {
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists != null) {
            appBarLayoutParentIfExists.y(this.u);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void k() {
        if (this.g && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(e.z);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = b(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = b(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = b(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = b(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l() {
        int width;
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        int right = 0;
        boolean z = getLayoutDirection() == 1;
        ImageButton imageButtonD = m.d(this);
        if (imageButtonD == null || !imageButtonD.isClickable()) {
            width = 0;
        } else {
            width = z ? getWidth() - imageButtonD.getLeft() : imageButtonD.getRight();
        }
        ActionMenuView actionMenuViewA = m.a(this);
        if (actionMenuViewA != null) {
            right = z ? actionMenuViewA.getRight() : getWidth() - actionMenuViewA.getLeft();
        }
        float f = -(z ? right : width);
        if (!z) {
            width = right;
        }
        setHandwritingBoundsOffsets(f, 0.0f, -width, 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m() {
        if (getLayoutParams() instanceof AppBarLayout.e) {
            AppBarLayout.e eVar = (AppBarLayout.e) getLayoutParams();
            if (this.o) {
                if (eVar.c() == 0) {
                    eVar.g(53);
                }
            } else if (eVar.c() == 53) {
                eVar.g(0);
            }
        }
    }

    private void setNavigationIconDecorative(boolean z) {
        ImageButton imageButtonD = m.d(this);
        if (imageButtonD == null) {
            return;
        }
        imageButtonD.setClickable(!z);
        imageButtonD.setFocusable(!z);
        Drawable background = imageButtonD.getBackground();
        if (background != null) {
            this.m = background;
        }
        imageButtonD.setBackgroundDrawable(z ? null : this.m);
        l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.f && this.k == null && !(view instanceof ActionMenuView)) {
            this.k = view;
            view.setAlpha(0.0f);
        }
        super/*android.view.ViewGroup*/.addView(view, i, layoutParams);
    }

    public View getCenterView() {
        return this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    float getCompatElevation() {
        i iVar = this.p;
        return iVar != null ? iVar.C() : getElevation();
    }

    public float getCornerSize() {
        return this.p.P();
    }

    protected int getDefaultMarginVerticalResource() {
        return e.A;
    }

    protected int getDefaultNavigationIconResource() {
        return f.d;
    }

    public CharSequence getHint() {
        return this.a.getHint();
    }

    public int getMaxWidth() {
        return this.r;
    }

    int getMenuResId() {
        return this.n;
    }

    TextView getPlaceholderTextView() {
        return this.b;
    }

    public int getStrokeColor() {
        return this.p.L().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.p.N();
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public boolean getTextCentered() {
        return this.q;
    }

    public TextView getTextView() {
        return this.a;
    }

    public void inflateMenu(int i) {
        super.inflateMenu(i);
        this.n = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.f(this, this.p);
        k();
        m();
        if (this.d) {
            a();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.view.View*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        accessibilityNodeInfo.setHintText(getHint());
        accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.k;
        if (view != null) {
            g(view);
        }
        l();
        if (this.a == null || !this.q) {
            return;
        }
        f();
    }

    protected void onMeasure(int i, int i2) {
        int i3 = this.r;
        if (i3 >= 0 && i3 < View.MeasureSpec.getSize(i)) {
            i = View.MeasureSpec.makeMeasureSpec(this.r, View.MeasureSpec.getMode(i));
        }
        super.onMeasure(i, i2);
        i(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setText(savedState.c);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, com.google.android.material.search.SearchBar$SavedState] */
    protected Parcelable onSaveInstanceState() {
        ?? savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.c = text == null ? null : text.toString();
        return savedState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCenterView(View view) {
        View view2 = this.k;
        if (view2 != null) {
            removeView(view2);
            this.k = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z) {
        this.o = z;
        m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setElevation(float f) {
        super/*android.view.View*/.setElevation(f);
        i iVar = this.p;
        if (iVar != null) {
            iVar.h0(f);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.a.setHint(charSequence);
    }

    public void setLiftOnScroll(boolean z) {
        this.d = z;
        if (z) {
            a();
        } else {
            j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMaxWidth(int i) {
        if (this.r != i) {
            this.r = i;
            requestLayout();
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(h(drawable));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.j) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z) {
        throw null;
    }

    void setPlaceholderText(String str) {
        this.b.setText(str);
    }

    public void setStrokeColor(int i) {
        if (getStrokeColor() != i) {
            this.p.u0(ColorStateList.valueOf(i));
        }
    }

    public void setStrokeWidth(float f) {
        if (getStrokeWidth() != f) {
            this.p.v0(f);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        this.b.setText(charSequence);
    }

    public void setTextCentered(boolean z) {
        this.q = z;
        TextView textView = this.a;
        if (textView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (z) {
            layoutParams.gravity = 1;
            this.a.setGravity(1);
        } else {
            layoutParams.gravity = 0;
            this.a.setGravity(0);
        }
        this.a.setLayoutParams(layoutParams);
        this.b.setLayoutParams(layoutParams);
    }

    public void setTitle(CharSequence charSequence) {
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {
        private boolean h;

        public ScrollingViewBehavior() {
            this.h = false;
        }

        private void Y(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(0.0f);
        }

        @Override // com.google.android.material.appbar.d
        protected boolean T() {
            return true;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior
        public boolean l(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean zL = super.l(coordinatorLayout, view, view2);
            if (!this.h && (view2 instanceof AppBarLayout)) {
                this.h = true;
                Y((AppBarLayout) view2);
            }
            return zL;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.h = false;
        }
    }

    public void setHint(int i) {
        this.a.setHint(i);
    }

    public void setText(int i) {
        this.a.setText(i);
        this.b.setText(i);
    }
}
