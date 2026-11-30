package com.google.android.material.textfield;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {
    private final androidx.appcompat.widget.v e;
    private final AccessibilityManager f;
    private final Rect g;
    private final int h;
    private final float i;
    private ColorStateList j;
    private int k;
    private ColorStateList l;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.AutoCompleteTextView, com.google.android.material.textfield.MaterialAutoCompleteTextView] */
        /* JADX WARN: Type inference failed for: r7v1, types: [android.widget.AutoCompleteTextView, com.google.android.material.textfield.MaterialAutoCompleteTextView] */
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            ?? r7 = MaterialAutoCompleteTextView.this;
            Object objU = i < 0 ? ((MaterialAutoCompleteTextView) r7).e.u() : r7.getAdapter().getItem(i);
            ?? r0 = MaterialAutoCompleteTextView.this;
            r0.setText(r0.convertSelectionToString(objU), false);
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i < 0) {
                    view = MaterialAutoCompleteTextView.this.e.x();
                    i = MaterialAutoCompleteTextView.this.e.w();
                    j = MaterialAutoCompleteTextView.this.e.v();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.e.j(), view, i, j);
            }
            MaterialAutoCompleteTextView.this.e.dismiss();
        }
    }

    private class b<T> extends ArrayAdapter<String> {
        private ColorStateList a;
        private ColorStateList b;

        b(Context context, int i, String[] strArr) {
            super(context, i, strArr);
            f();
        }

        private ColorStateList a() {
            if (!c() || !d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{wa0.a.i(MaterialAutoCompleteTextView.this.k, MaterialAutoCompleteTextView.this.l.getColorForState(iArr2, 0)), wa0.a.i(MaterialAutoCompleteTextView.this.k, MaterialAutoCompleteTextView.this.l.getColorForState(iArr, 0)), MaterialAutoCompleteTextView.this.k});
        }

        private Drawable b() {
            if (!c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(MaterialAutoCompleteTextView.this.k);
            if (this.b == null) {
                return colorDrawable;
            }
            colorDrawable.setTintList(this.a);
            return new RippleDrawable(this.b, colorDrawable, null);
        }

        private boolean c() {
            return MaterialAutoCompleteTextView.this.k != 0;
        }

        private boolean d() {
            return MaterialAutoCompleteTextView.this.l != null;
        }

        private ColorStateList e() {
            if (!d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{MaterialAutoCompleteTextView.this.l.getColorForState(iArr, 0), 0});
        }

        void f() {
            this.b = e();
            this.a = a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                textView.setBackground(MaterialAutoCompleteTextView.this.getText().toString().contentEquals(textView.getText()) ? b() : null);
            }
            return view2;
        }
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.autoCompleteTextViewStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TextInputLayout f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean g() {
        return i() || h();
    }

    private boolean h() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean i() {
        AccessibilityManager accessibilityManager = this.f;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int j() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutF = f();
        int i = 0;
        if (adapter == null || textInputLayoutF == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.e.w()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutF);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableD = this.e.d();
        if (drawableD != null) {
            drawableD.getPadding(this.g);
            Rect rect = this.g;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutF.getEndIconView().getMeasuredWidth();
    }

    private void k() {
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null) {
            textInputLayoutF.updateEditTextBoxBackgroundIfNeeded();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void dismissDropDown() {
        if (g()) {
            this.e.dismiss();
        } else {
            super/*android.widget.AutoCompleteTextView*/.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CharSequence getHint() {
        TextInputLayout textInputLayoutF = f();
        return (textInputLayoutF == null || !textInputLayoutF.isProvidingHint()) ? super/*android.widget.TextView*/.getHint() : textInputLayoutF.getHint();
    }

    public float getPopupElevation() {
        return this.i;
    }

    public int getSimpleItemSelectedColor() {
        return this.k;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null && textInputLayoutF.isProvidingHint() && super/*android.widget.TextView*/.getHint() == null && com.google.android.material.internal.f.b()) {
            setHint("");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        this.e.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int i, int i2) {
        super/*android.view.View*/.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), j()), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowFocusChanged(boolean z) {
        if (g()) {
            return;
        }
        super/*android.view.View*/.onWindowFocusChanged(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super/*android.widget.AutoCompleteTextView*/.setAdapter(t);
        this.e.o(getAdapter());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super/*android.widget.AutoCompleteTextView*/.setDropDownBackgroundDrawable(drawable);
        androidx.appcompat.widget.v vVar = this.e;
        if (vVar != null) {
            vVar.b(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof gb0.i) {
            ((gb0.i) dropDownBackground).i0(this.j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super/*android.widget.AutoCompleteTextView*/.setOnItemSelectedListener(onItemSelectedListener);
        this.e.L(getOnItemSelectedListener());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRawInputType(int i) {
        super/*android.widget.TextView*/.setRawInputType(i);
        k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSimpleItemSelectedColor(int i) {
        this.k = i;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.l = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSimpleItems(int i) {
        setSimpleItems(getResources().getStringArray(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showDropDown() {
        if (g()) {
            this.e.show();
        } else {
            super/*android.widget.AutoCompleteTextView*/.showDropDown();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(ib0.a.d(context, attributeSet, i, 0), attributeSet, i);
        this.g = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context2, attributeSet, qa0.m.MaterialAutoCompleteTextView, i, i.i.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (typedArrayI.hasValue(qa0.m.MaterialAutoCompleteTextView_android_inputType) && typedArrayI.getInt(qa0.m.MaterialAutoCompleteTextView_android_inputType, 0) == 0) {
            setKeyListener((KeyListener) null);
        }
        this.h = typedArrayI.getResourceId(qa0.m.MaterialAutoCompleteTextView_simpleItemLayout, qa0.i.mtrl_auto_complete_simple_item);
        this.i = typedArrayI.getDimensionPixelOffset(qa0.m.MaterialAutoCompleteTextView_android_popupElevation, qa0.e.mtrl_exposed_dropdown_menu_popup_elevation);
        if (typedArrayI.hasValue(qa0.m.MaterialAutoCompleteTextView_dropDownBackgroundTint)) {
            this.j = ColorStateList.valueOf(typedArrayI.getColor(qa0.m.MaterialAutoCompleteTextView_dropDownBackgroundTint, 0));
        }
        this.k = typedArrayI.getColor(qa0.m.MaterialAutoCompleteTextView_simpleItemSelectedColor, 0);
        this.l = db0.c.a(context2, typedArrayI, qa0.m.MaterialAutoCompleteTextView_simpleItemSelectedRippleColor);
        this.f = (AccessibilityManager) context2.getSystemService("accessibility");
        androidx.appcompat.widget.v vVar = new androidx.appcompat.widget.v(context2);
        this.e = vVar;
        vVar.I(true);
        vVar.C(this);
        vVar.H(2);
        vVar.o(getAdapter());
        vVar.K(new a());
        if (typedArrayI.hasValue(qa0.m.MaterialAutoCompleteTextView_simpleItems)) {
            setSimpleItems(typedArrayI.getResourceId(qa0.m.MaterialAutoCompleteTextView_simpleItems, 0));
        }
        typedArrayI.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSimpleItems(String[] strArr) {
        setAdapter(new b(getContext(), this.h, strArr));
    }
}
