package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.C2252f;
import androidx.core.widget.i;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import com.google.android.material.internal.o;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p159m0.Q;
import p189o5.h;
import p189o5.k;
import p189o5.n;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class MaterialButton extends C2252f implements Checkable, n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f30691q = {R.attr.state_checkable};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f30692r = {R.attr.state_checked};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f30693s = R$style.Widget_MaterialComponents_Button;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.button.a f30694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinkedHashSet<a> f30695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f30696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f30697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f30698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f30699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f30700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f30701k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f30702l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f30703m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f30704n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30705o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f30706p;

    public interface a {
        void a(MaterialButton materialButton, boolean z10);
    }

    interface b {
        void a(MaterialButton materialButton, boolean z10);
    }

    static class c extends p236s0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f30707c;

        class a implements Parcelable.ClassLoaderCreator<c> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(Parcel parcel) {
            this.f30707c = parcel.readInt() == 1;
        }

        @Override // p236s0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f30707c ? 1 : 0);
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            b(parcel);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialButtonStyle);
    }

    private boolean b() {
        int i10 = this.f30706p;
        return i10 == 3 || i10 == 4;
    }

    private boolean c() {
        int i10 = this.f30706p;
        return i10 == 1 || i10 == 2;
    }

    private boolean d() {
        int i10 = this.f30706p;
        return i10 == 16 || i10 == 32;
    }

    private boolean e() {
        return Q.y(this) == 1;
    }

    private boolean f() {
        com.google.android.material.button.a aVar = this.f30694d;
        return (aVar == null || aVar.o()) ? false : true;
    }

    private void g() {
        if (c()) {
            i.i(this, this.f30699i, null, null, null);
        } else if (b()) {
            i.i(this, null, null, this.f30699i, null);
        } else if (d()) {
            i.i(this, null, this.f30699i, null, null);
        }
    }

    private String getA11yClassName() {
        return (a() ? CompoundButton.class : Button.class).getName();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        return Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth());
    }

    private void h(boolean z10) {
        Drawable drawable = this.f30699i;
        if (drawable != null) {
            Drawable drawableMutate = p028c0.a.l(drawable).mutate();
            this.f30699i = drawableMutate;
            p028c0.a.i(drawableMutate, this.f30698h);
            PorterDuff.Mode mode = this.f30697g;
            if (mode != null) {
                p028c0.a.j(this.f30699i, mode);
            }
            int intrinsicWidth = this.f30700j;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f30699i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f30700j;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f30699i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f30699i;
            int i10 = this.f30701k;
            int i11 = this.f30702l;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f30699i.setVisible(true, z10);
        }
        if (z10) {
            g();
            return;
        }
        Drawable[] drawableArrA = i.a(this);
        Drawable drawable3 = drawableArrA[0];
        Drawable drawable4 = drawableArrA[1];
        Drawable drawable5 = drawableArrA[2];
        if ((!c() || drawable3 == this.f30699i) && ((!b() || drawable5 == this.f30699i) && (!d() || drawable4 == this.f30699i))) {
            return;
        }
        g();
    }

    private void i(int i10, int i11) {
        if (this.f30699i == null || getLayout() == null) {
            return;
        }
        if (!c() && !b()) {
            if (d()) {
                this.f30701k = 0;
                if (this.f30706p == 16) {
                    this.f30702l = 0;
                    h(false);
                    return;
                }
                int intrinsicHeight = this.f30700j;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f30699i.getIntrinsicHeight();
                }
                int textHeight = (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f30703m) - getPaddingBottom()) / 2;
                if (this.f30702l != textHeight) {
                    this.f30702l = textHeight;
                    h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f30702l = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.f30706p;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f30701k = 0;
            h(false);
            return;
        }
        int intrinsicWidth = this.f30700j;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f30699i.getIntrinsicWidth();
        }
        int textWidth = ((((i10 - getTextWidth()) - Q.C(this)) - intrinsicWidth) - this.f30703m) - Q.D(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textWidth /= 2;
        }
        if (e() != (this.f30706p == 4)) {
            textWidth = -textWidth;
        }
        if (this.f30701k != textWidth) {
            this.f30701k = textWidth;
            h(false);
        }
    }

    public boolean a() {
        com.google.android.material.button.a aVar = this.f30694d;
        return aVar != null && aVar.p();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (f()) {
            return this.f30694d.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f30699i;
    }

    public int getIconGravity() {
        return this.f30706p;
    }

    public int getIconPadding() {
        return this.f30703m;
    }

    public int getIconSize() {
        return this.f30700j;
    }

    public ColorStateList getIconTint() {
        return this.f30698h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f30697g;
    }

    public int getInsetBottom() {
        return this.f30694d.c();
    }

    public int getInsetTop() {
        return this.f30694d.d();
    }

    public ColorStateList getRippleColor() {
        if (f()) {
            return this.f30694d.h();
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        if (f()) {
            return this.f30694d.i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (f()) {
            return this.f30694d.j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (f()) {
            return this.f30694d.k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.C2252f
    public ColorStateList getSupportBackgroundTintList() {
        return f() ? this.f30694d.l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.C2252f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return f() ? this.f30694d.m() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f30704n;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (f()) {
            h.f(this, this.f30694d.f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f30691q);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f30692r);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.C2252f, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.C2252f, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.C2252f, android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.a());
        setChecked(cVar.f30707c);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f30707c = this.f30704n;
        return cVar;
    }

    @Override // androidx.appcompat.widget.C2252f, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f30699i != null) {
            if (this.f30699i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (f()) {
            this.f30694d.r(i10);
        } else {
            super.setBackgroundColor(i10);
        }
    }

    @Override // androidx.appcompat.widget.C2252f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!f()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f30694d.s();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.C2252f, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? p053e.a.b(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (f()) {
            this.f30694d.t(z10);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (a() && isEnabled() && this.f30704n != z10) {
            this.f30704n = z10;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).m(this, this.f30704n);
            }
            if (this.f30705o) {
                return;
            }
            this.f30705o = true;
            Iterator<a> it = this.f30695e.iterator();
            while (it.hasNext()) {
                it.next().a(this, this.f30704n);
            }
            this.f30705o = false;
        }
    }

    public void setCornerRadius(int i10) {
        if (f()) {
            this.f30694d.u(i10);
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (f()) {
            this.f30694d.f().Y(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f30699i != drawable) {
            this.f30699i = drawable;
            h(true);
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f30706p != i10) {
            this.f30706p = i10;
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f30703m != i10) {
            this.f30703m = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? p053e.a.b(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f30700j != i10) {
            this.f30700j = i10;
            h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f30698h != colorStateList) {
            this.f30698h = colorStateList;
            h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f30697g != mode) {
            this.f30697g = mode;
            h(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(p053e.a.a(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        this.f30694d.v(i10);
    }

    public void setInsetTop(int i10) {
        this.f30694d.w(i10);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(b bVar) {
        this.f30696f = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        b bVar = this.f30696f;
        if (bVar != null) {
            bVar.a(this, z10);
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (f()) {
            this.f30694d.x(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        if (f()) {
            setRippleColor(p053e.a.a(getContext(), i10));
        }
    }

    @Override // p189o5.n
    public void setShapeAppearanceModel(k kVar) {
        if (!f()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f30694d.y(kVar);
    }

    void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (f()) {
            this.f30694d.z(z10);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (f()) {
            this.f30694d.A(colorStateList);
        }
    }

    public void setStrokeColorResource(int i10) {
        if (f()) {
            setStrokeColor(p053e.a.a(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (f()) {
            this.f30694d.B(i10);
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // androidx.appcompat.widget.C2252f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (f()) {
            this.f30694d.C(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.C2252f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (f()) {
            this.f30694d.D(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f30704n);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f30693s;
        super(p215q5.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f30695e = new LinkedHashSet<>();
        this.f30704n = false;
        this.f30705o = false;
        Context context2 = getContext();
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.MaterialButton, i10, i11, new int[0]);
        this.f30703m = typedArrayH.getDimensionPixelSize(R$styleable.MaterialButton_iconPadding, 0);
        this.f30697g = o.f(typedArrayH.getInt(R$styleable.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f30698h = p151l5.c.a(getContext(), typedArrayH, R$styleable.MaterialButton_iconTint);
        this.f30699i = p151l5.c.d(getContext(), typedArrayH, R$styleable.MaterialButton_icon);
        this.f30706p = typedArrayH.getInteger(R$styleable.MaterialButton_iconGravity, 1);
        this.f30700j = typedArrayH.getDimensionPixelSize(R$styleable.MaterialButton_iconSize, 0);
        com.google.android.material.button.a aVar = new com.google.android.material.button.a(this, k.e(context2, attributeSet, i10, i11).m());
        this.f30694d = aVar;
        aVar.q(typedArrayH);
        typedArrayH.recycle();
        setCompoundDrawablePadding(this.f30703m);
        h(this.f30699i != null);
    }
}
