package com.google.android.material.checkbox;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.h0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.o;
import i90.f;
import i90.g;
import i90.k;
import i90.l;
import i90.m;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class MaterialCheckBox extends AppCompatCheckBox {
    private static final int u = l.A;
    private static final int[] v = {i90.c.g0};
    private static final int[] w;
    private static final int[][] x;

    @SuppressLint({"DiscouragedApi"})
    private static final int y;
    private final LinkedHashSet<c> a;
    private final LinkedHashSet<b> b;
    private ColorStateList c;
    private boolean d;
    private boolean e;
    private boolean f;
    private CharSequence g;
    private Drawable h;
    private Drawable i;
    private boolean j;
    ColorStateList k;
    ColorStateList l;
    private PorterDuff.Mode m;
    private int n;
    private int[] o;
    private boolean p;
    private CharSequence q;
    private CompoundButton.OnCheckedChangeListener r;
    private final androidx.vectordrawable.graphics.drawable.c s;
    private final androidx.vectordrawable.graphics.drawable.b t;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        private String a() {
            int i = this.a;
            if (i != 1) {
                return i != 2 ? "unchecked" : "indeterminate";
            }
            return "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.a));
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    class a extends androidx.vectordrawable.graphics.drawable.b {
        a() {
        }

        public void onAnimationEnd(Drawable drawable) {
            super.onAnimationEnd(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.k;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }

        public void onAnimationStart(Drawable drawable) {
            super.onAnimationStart(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.k;
            if (colorStateList != null) {
                drawable.setTint(colorStateList.getColorForState(materialCheckBox.o, MaterialCheckBox.this.k.getDefaultColor()));
            }
        }
    }

    public interface b {
        void a(MaterialCheckBox materialCheckBox, int i);
    }

    public interface c {
        void a(MaterialCheckBox materialCheckBox, boolean z);
    }

    static {
        int i = i90.c.f0;
        w = new int[]{i};
        x = new int[][]{new int[]{R.attr.state_enabled, i}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        y = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.r);
    }

    private boolean c(h0 h0Var) {
        return h0Var.n(m.Q4, 0) == y && h0Var.n(m.R4, 0) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void e() {
        this.h = com.google.android.material.drawable.a.c(this.h, this.k, androidx.core.widget.c.c(this));
        this.i = com.google.android.material.drawable.a.c(this.i, this.l, this.m);
        g();
        h();
        super.setButtonDrawable(com.google.android.material.drawable.a.a(this.h, this.i));
        refreshDrawableState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void f() {
        if (Build.VERSION.SDK_INT < 30 || this.q != null) {
            return;
        }
        super/*android.widget.CheckBox*/.setStateDescription(getButtonStateDescription());
    }

    private void g() {
        androidx.vectordrawable.graphics.drawable.c cVar;
        if (this.j) {
            androidx.vectordrawable.graphics.drawable.c cVar2 = this.s;
            if (cVar2 != null) {
                cVar2.f(this.t);
                this.s.b(this.t);
            }
            Drawable drawable = this.h;
            if (!(drawable instanceof AnimatedStateListDrawable) || (cVar = this.s) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(g.b, g.W, cVar, false);
            ((AnimatedStateListDrawable) this.h).addTransition(g.j, g.W, this.s, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getButtonStateDescription() {
        int i = this.n;
        if (i == 1) {
            return getResources().getString(k.n);
        }
        return i == 0 ? getResources().getString(k.p) : getResources().getString(k.o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.c == null) {
            int[][] iArr = x;
            int[] iArr2 = new int[iArr.length];
            int iD = o90.a.d(this, i.a.v);
            int iD2 = o90.a.d(this, i.a.y);
            int iD3 = o90.a.d(this, i90.c.l);
            int iD4 = o90.a.d(this, i90.c.i);
            iArr2[0] = o90.a.j(iD3, iD2, 1.0f);
            iArr2[1] = o90.a.j(iD3, iD, 1.0f);
            iArr2[2] = o90.a.j(iD3, iD4, 0.54f);
            iArr2[3] = o90.a.j(iD3, iD4, 0.38f);
            iArr2[4] = o90.a.j(iD3, iD4, 0.38f);
            this.c = new ColorStateList(iArr, iArr2);
        }
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.k;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super/*android.widget.CompoundButton*/.getButtonTintList() != null ? super/*android.widget.CompoundButton*/.getButtonTintList() : getSupportButtonTintList();
    }

    private void h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.h;
        if (drawable != null && (colorStateList2 = this.k) != null) {
            drawable.setTintList(colorStateList2);
        }
        Drawable drawable2 = this.i;
        if (drawable2 == null || (colorStateList = this.l) == null) {
            return;
        }
        drawable2.setTintList(colorStateList);
    }

    public boolean d() {
        return this.f;
    }

    public Drawable getButtonDrawable() {
        return this.h;
    }

    public Drawable getButtonIconDrawable() {
        return this.i;
    }

    public ColorStateList getButtonIconTintList() {
        return this.l;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.m;
    }

    public ColorStateList getButtonTintList() {
        return this.k;
    }

    public int getCheckedState() {
        return this.n;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.g;
    }

    public boolean isChecked() {
        return this.n == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        if (this.d && this.k == null && this.l == null) {
            setUseMaterialThemeColors(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super/*android.view.View*/.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, v);
        }
        if (d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, w);
        }
        this.o = com.google.android.material.drawable.a.e(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.e || !TextUtils.isEmpty(getText()) || (drawableA = androidx.core.widget.c.a(this)) == null) {
            super/*android.view.View*/.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (o.i(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, BitmapDescriptorFactory.HUE_RED);
        super/*android.view.View*/.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.view.View*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.g));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super/*android.view.View*/.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super/*android.view.View*/.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super/*android.view.View*/.onSaveInstanceState());
        savedState.a = getCheckedState();
        return savedState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setButtonDrawable(int i) {
        setButtonDrawable(j.a.b(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.i = drawable;
        e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(j.a.b(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.l == colorStateList) {
            return;
        }
        this.l = colorStateList;
        e();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.m == mode) {
            return;
        }
        this.m = mode;
        e();
    }

    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.k == colorStateList) {
            return;
        }
        this.k = colorStateList;
        e();
    }

    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        e();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.e = z;
    }

    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedState(int i) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.n != i) {
            this.n = i;
            super/*android.widget.CompoundButton*/.setChecked(i == 1);
            refreshDrawableState();
            f();
            if (this.p) {
                return;
            }
            this.p = true;
            LinkedHashSet<b> linkedHashSet = this.b;
            if (linkedHashSet != null) {
                Iterator<b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a(this, this.n);
                }
            }
            if (this.n != 2 && (onCheckedChangeListener = this.r) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.p = false;
        }
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.g = charSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setErrorShown(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        refreshDrawableState();
        Iterator<c> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.f);
        }
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.r = onCheckedChangeListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStateDescription(CharSequence charSequence) {
        this.q = charSequence;
        if (charSequence == null) {
            f();
        } else {
            super/*android.widget.CheckBox*/.setStateDescription(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setUseMaterialThemeColors(boolean z) {
        this.d = z;
        if (z) {
            androidx.core.widget.c.d(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.c.d(this, (ColorStateList) null);
        }
    }

    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i) {
        int i2 = u;
        super(aa0.a.d(context, attributeSet, i, i2), attributeSet, i);
        this.a = new LinkedHashSet<>();
        this.b = new LinkedHashSet<>();
        this.s = androidx.vectordrawable.graphics.drawable.c.a(getContext(), f.h);
        this.t = new a();
        Context context2 = getContext();
        this.h = androidx.core.widget.c.a(this);
        this.k = getSuperButtonTintList();
        setSupportButtonTintList((ColorStateList) null);
        h0 h0VarJ = com.google.android.material.internal.l.j(context2, attributeSet, m.P4, i, i2, new int[0]);
        this.i = h0VarJ.g(m.S4);
        if (this.h != null && com.google.android.material.internal.l.g(context2) && c(h0VarJ)) {
            super.setButtonDrawable((Drawable) null);
            this.h = j.a.b(context2, f.g);
            this.j = true;
            if (this.i == null) {
                this.i = j.a.b(context2, f.i);
            }
        }
        this.l = v90.c.b(context2, h0VarJ, m.T4);
        this.m = o.j(h0VarJ.k(m.U4, -1), PorterDuff.Mode.SRC_IN);
        this.d = h0VarJ.a(m.Z4, false);
        this.e = h0VarJ.a(m.V4, true);
        this.f = h0VarJ.a(m.Y4, false);
        this.g = h0VarJ.p(m.X4);
        if (h0VarJ.s(m.W4)) {
            setCheckedState(h0VarJ.k(m.W4, 0));
        }
        h0VarJ.x();
        e();
    }

    public void setButtonDrawable(Drawable drawable) {
        this.h = drawable;
        this.j = false;
        e();
    }
}
