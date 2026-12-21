package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.R$attr;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.d0;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import p159m0.C4506a;
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class NavigationMenuItemView extends f implements androidx.appcompat.view.menu.n.a {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int[] f31128F = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private androidx.appcompat.view.menu.i f31129A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ColorStateList f31130B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f31131C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Drawable f31132D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final C4506a f31133E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f31134v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f31135w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f31136x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final CheckedTextView f31137y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private FrameLayout f31138z;

    class a extends C4506a {
        a() {
        }

        @Override // p159m0.C4506a
        public void g(View view, p172n0.h hVar) {
            super.g(view, hVar);
            hVar.b0(NavigationMenuItemView.this.f31136x);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void B() {
        if (D()) {
            this.f31137y.setVisibility(8);
            FrameLayout frameLayout = this.f31138z;
            if (frameLayout != null) {
                LinearLayoutCompat.a aVar = (LinearLayoutCompat.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f31138z.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.f31137y.setVisibility(0);
        FrameLayout frameLayout2 = this.f31138z;
        if (frameLayout2 != null) {
            LinearLayoutCompat.a aVar2 = (LinearLayoutCompat.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f31138z.setLayoutParams(aVar2);
        }
    }

    private StateListDrawable C() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R$attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f31128F, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private boolean D() {
        return this.f31129A.getTitle() == null && this.f31129A.getIcon() == null && this.f31129A.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f31138z == null) {
                this.f31138z = (FrameLayout) ((ViewStub) findViewById(R$id.design_menu_item_action_area_stub)).inflate();
            }
            this.f31138z.removeAllViews();
            this.f31138z.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void c(androidx.appcompat.view.menu.i iVar, int i10) {
        this.f31129A = iVar;
        if (iVar.getItemId() > 0) {
            setId(iVar.getItemId());
        }
        setVisibility(iVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            Q.o0(this, C());
        }
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setTitle(iVar.getTitle());
        setIcon(iVar.getIcon());
        setActionView(iVar.getActionView());
        setContentDescription(iVar.getContentDescription());
        d0.a(this, iVar.getTooltipText());
        B();
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public androidx.appcompat.view.menu.i getItemData() {
        return this.f31129A;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        androidx.appcompat.view.menu.i iVar = this.f31129A;
        if (iVar != null && iVar.isCheckable() && this.f31129A.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f31128F);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.f31136x != z10) {
            this.f31136x = z10;
            this.f31133E.l(this.f31137y, 2048);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.f31137y.setChecked(z10);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f31131C) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = p028c0.a.l(drawable).mutate();
                p028c0.a.i(drawable, this.f31130B);
            }
            int i10 = this.f31134v;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f31135w) {
            if (this.f31132D == null) {
                Drawable drawableF = p001a0.f.f(getResources(), R$drawable.navigation_empty_icon, getContext().getTheme());
                this.f31132D = drawableF;
                if (drawableF != null) {
                    int i11 = this.f31134v;
                    drawableF.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f31132D;
        }
        androidx.core.widget.i.i(this.f31137y, drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f31137y.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f31134v = i10;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f31130B = colorStateList;
        this.f31131C = colorStateList != null;
        androidx.appcompat.view.menu.i iVar = this.f31129A;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f31137y.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f31135w = z10;
    }

    public void setTextAppearance(int i10) {
        androidx.core.widget.i.n(this.f31137y, i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f31137y.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f31137y.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a();
        this.f31133E = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(R$layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(R$dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(R$id.design_menu_item_text);
        this.f31137y = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        Q.k0(checkedTextView, aVar);
    }
}
