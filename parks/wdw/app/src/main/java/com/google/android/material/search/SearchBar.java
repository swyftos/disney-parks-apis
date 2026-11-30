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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.m;
import gb0.i;
import gb0.j;
import qa0.c;
import qa0.e;
import qa0.f;
import qa0.l;
import wa0.a;

/* JADX INFO: loaded from: classes30.dex */
public class SearchBar extends Toolbar {
    private static final int F0 = l.Widget_Material3_SearchBar;
    private boolean A0;
    private int B0;
    private ActionMenuView C0;
    private ImageButton D0;
    private final AppBarLayout.g E0;
    private final TextView W;
    private final TextView h0;
    private final FrameLayout m0;
    private boolean n0;
    private final ColorStateList o0;
    private final boolean p0;
    private final boolean q0;
    private final Drawable r0;
    private final boolean s0;
    private final boolean t0;
    private View u0;
    private Integer v0;
    private Drawable w0;
    private int x0;
    private boolean y0;
    private i z0;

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

    private void S() {
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists == null || this.o0 == null) {
            return;
        }
        appBarLayoutParentIfExists.addLiftOnScrollProgressListener(this.E0);
    }

    private int T(int i, int i2) {
        return i == 0 ? i2 : i;
    }

    private ActionMenuView U() {
        if (this.C0 == null) {
            this.C0 = m.a(this);
        }
        return this.C0;
    }

    private ImageButton V() {
        if (this.D0 == null) {
            this.D0 = m.d(this);
        }
        return this.D0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void W(View view, int i, int i2, int i3, int i4) {
        if (getLayoutDirection() == 1) {
            view.layout(getMeasuredWidth() - i3, i2, getMeasuredWidth() - i, i4);
        } else {
            view.layout(i, i2, i3, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void X() {
        int measuredWidth = (getMeasuredWidth() / 2) - (this.m0.getMeasuredWidth() / 2);
        int measuredWidth2 = this.m0.getMeasuredWidth() + measuredWidth;
        int measuredHeight = (getMeasuredHeight() / 2) - (this.m0.getMeasuredHeight() / 2);
        int measuredHeight2 = this.m0.getMeasuredHeight() + measuredHeight;
        boolean z = getLayoutDirection() == 1;
        ImageButton imageButtonU = U();
        ImageButton imageButtonV = V();
        int measuredWidth3 = (this.m0.getMeasuredWidth() / 2) - (this.W.getMeasuredWidth() / 2);
        int measuredWidth4 = this.W.getMeasuredWidth() + measuredWidth3;
        int i = measuredWidth3 + measuredWidth;
        int i2 = measuredWidth4 + measuredWidth;
        ImageButton imageButton = z ? imageButtonU : imageButtonV;
        if (z) {
            imageButtonU = imageButtonV;
        }
        int iMax = imageButton != null ? Math.max(imageButton.getRight() - i, 0) : 0;
        int i3 = i + iMax;
        int i4 = i2 + iMax;
        int iMax2 = imageButtonU != null ? Math.max(i4 - imageButtonU.getLeft(), 0) : 0;
        int i5 = i3 - iMax2;
        int i6 = i4 - iMax2;
        int iMax3 = ((iMax - iMax2) + Math.max(Math.max(getPaddingLeft() - i5, getContentInsetLeft() - i5), 0)) - Math.max(Math.max(i6 - (getMeasuredWidth() - getPaddingRight()), i6 - (getMeasuredWidth() - getContentInsetRight())), 0);
        this.m0.layout(measuredWidth + iMax3, measuredHeight, measuredWidth2 + iMax3, measuredHeight2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Y(View view) {
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i = measuredWidth2 + measuredWidth;
        int measuredHeight = view.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        W(view, measuredWidth2, measuredHeight2, i, measuredHeight2 + measuredHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable Z(Drawable drawable) {
        int iD;
        if (!this.s0 || drawable == null) {
            return drawable;
        }
        Integer num = this.v0;
        if (num != null) {
            iD = num.intValue();
        } else {
            iD = a.d(this, drawable == this.r0 ? c.colorOnSurfaceVariant : c.colorOnSurface);
        }
        Drawable drawableR = n4.a.r(drawable.mutate());
        drawableR.setTint(iD);
        return drawableR;
    }

    private void a0(int i, int i2) {
        View view = this.u0;
        if (view != null) {
            view.measure(i, i2);
        }
    }

    private void b0() {
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists != null) {
            appBarLayoutParentIfExists.removeLiftOnScrollProgressListener(this.E0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c0() {
        if (this.q0 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(e.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = T(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = T(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = T(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = T(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d0() {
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
        setHandwritingBoundsOffsets(f, BitmapDescriptorFactory.HUE_RED, -width, BitmapDescriptorFactory.HUE_RED);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void e0() {
        if (getLayoutParams() instanceof AppBarLayout.e) {
            AppBarLayout.e eVar = (AppBarLayout.e) getLayoutParams();
            if (this.y0) {
                if (eVar.c() == 0) {
                    eVar.g(53);
                }
            } else if (eVar.c() == 53) {
                eVar.g(0);
            }
        }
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

    private void setNavigationIconDecorative(boolean z) {
        ImageButton imageButtonD = m.d(this);
        if (imageButtonD == null) {
            return;
        }
        imageButtonD.setClickable(!z);
        imageButtonD.setFocusable(!z);
        Drawable background = imageButtonD.getBackground();
        if (background != null) {
            this.w0 = background;
        }
        imageButtonD.setBackgroundDrawable(z ? null : this.w0);
        d0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.p0 && this.u0 == null && !(view instanceof ActionMenuView)) {
            this.u0 = view;
            view.setAlpha(BitmapDescriptorFactory.HUE_RED);
        }
        super/*android.view.ViewGroup*/.addView(view, i, layoutParams);
    }

    public View getCenterView() {
        return this.u0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    float getCompatElevation() {
        i iVar = this.z0;
        return iVar != null ? iVar.C() : getElevation();
    }

    public float getCornerSize() {
        return this.z0.P();
    }

    protected int getDefaultMarginVerticalResource() {
        return e.m3_searchbar_margin_vertical;
    }

    protected int getDefaultNavigationIconResource() {
        return f.ic_search_black_24;
    }

    public CharSequence getHint() {
        return this.W.getHint();
    }

    public int getMaxWidth() {
        return this.B0;
    }

    int getMenuResId() {
        return this.x0;
    }

    TextView getPlaceholderTextView() {
        return this.h0;
    }

    public int getStrokeColor() {
        return this.z0.L().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.z0.N();
    }

    public CharSequence getText() {
        return this.W.getText();
    }

    public boolean getTextCentered() {
        return this.A0;
    }

    public TextView getTextView() {
        return this.W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.f(this, this.z0);
        c0();
        e0();
        if (this.n0) {
            S();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b0();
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
        View view = this.u0;
        if (view != null) {
            Y(view);
        }
        d0();
        if (this.W == null || !this.A0) {
            return;
        }
        X();
    }

    protected void onMeasure(int i, int i2) {
        int i3 = this.B0;
        if (i3 >= 0 && i3 < View.MeasureSpec.getSize(i)) {
            i = View.MeasureSpec.makeMeasureSpec(this.B0, View.MeasureSpec.getMode(i));
        }
        super.onMeasure(i, i2);
        a0(i, i2);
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
        View view2 = this.u0;
        if (view2 != null) {
            removeView(view2);
            this.u0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z) {
        this.y0 = z;
        e0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setElevation(float f) {
        super/*android.view.View*/.setElevation(f);
        i iVar = this.z0;
        if (iVar != null) {
            iVar.h0(f);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.W.setHint(charSequence);
    }

    public void setLiftOnScroll(boolean z) {
        this.n0 = z;
        if (z) {
            S();
        } else {
            b0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMaxWidth(int i) {
        if (this.B0 != i) {
            this.B0 = i;
            requestLayout();
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(Z(drawable));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.t0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z) {
        throw null;
    }

    void setPlaceholderText(String str) {
        this.h0.setText(str);
    }

    public void setStrokeColor(int i) {
        if (getStrokeColor() != i) {
            this.z0.u0(ColorStateList.valueOf(i));
        }
    }

    public void setStrokeWidth(float f) {
        if (getStrokeWidth() != f) {
            this.z0.v0(f);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(CharSequence charSequence) {
        this.W.setText(charSequence);
        this.h0.setText(charSequence);
    }

    public void setTextCentered(boolean z) {
        this.A0 = z;
        TextView textView = this.W;
        if (textView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (z) {
            layoutParams.gravity = 1;
            this.W.setGravity(1);
        } else {
            layoutParams.gravity = 0;
            this.W.setGravity(0);
        }
        this.W.setLayoutParams(layoutParams);
        this.h0.setLayoutParams(layoutParams);
    }

    public void setTitle(CharSequence charSequence) {
    }

    public void x(int i) {
        super.x(i);
        this.x0 = i;
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {
        private boolean h;

        public ScrollingViewBehavior() {
            this.h = false;
        }

        private void q(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(BitmapDescriptorFactory.HUE_RED);
        }

        @Override // com.google.android.material.appbar.d
        protected boolean l() {
            return true;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean zOnDependentViewChanged = super.onDependentViewChanged(coordinatorLayout, view, view2);
            if (!this.h && (view2 instanceof AppBarLayout)) {
                this.h = true;
                q((AppBarLayout) view2);
            }
            return zOnDependentViewChanged;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.h = false;
        }
    }

    public void setHint(int i) {
        this.W.setHint(i);
    }

    public void setText(int i) {
        this.W.setText(i);
        this.h0.setText(i);
    }
}
