package p006a5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.C2253g;
import androidx.core.widget.c;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import com.google.android.material.internal.o;

/* JADX INFO: compiled from: MaterialCheckBox.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a extends C2253g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f14751h = R$style.Widget_MaterialComponents_CompoundButton_CheckBox;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[][] f14752i = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f14753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14755g;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.checkboxStyle);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f14753e == null) {
            int[][] iArr = f14752i;
            int[] iArr2 = new int[iArr.length];
            int iD = p046d5.a.d(this, R$attr.colorControlActivated);
            int iD2 = p046d5.a.d(this, R$attr.colorSurface);
            int iD3 = p046d5.a.d(this, R$attr.colorOnSurface);
            iArr2[0] = p046d5.a.h(iD2, iD, 1.0f);
            iArr2[1] = p046d5.a.h(iD2, iD3, 0.54f);
            iArr2[2] = p046d5.a.h(iD2, iD3, 0.38f);
            iArr2[3] = p046d5.a.h(iD2, iD3, 0.38f);
            this.f14753e = new ColorStateList(iArr, iArr2);
        }
        return this.f14753e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f14754f && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.f14755g || !TextUtils.isEmpty(getText()) || (drawableA = c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (o.e(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            p028c0.a.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f14755g = z10;
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f14754f = z10;
        if (z10) {
            c.c(this, getMaterialThemeColorsTintList());
        } else {
            c.c(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f14751h;
        super(p215q5.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.MaterialCheckBox, i10, i11, new int[0]);
        if (typedArrayH.hasValue(R$styleable.MaterialCheckBox_buttonTint)) {
            c.c(this, p151l5.c.a(context2, typedArrayH, R$styleable.MaterialCheckBox_buttonTint));
        }
        this.f14754f = typedArrayH.getBoolean(R$styleable.MaterialCheckBox_useMaterialThemeColors, false);
        this.f14755g = typedArrayH.getBoolean(R$styleable.MaterialCheckBox_centerIfNoTextEnabled, true);
        typedArrayH.recycle();
    }
}
