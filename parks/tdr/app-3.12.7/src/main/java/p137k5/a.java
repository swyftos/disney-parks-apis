package p137k5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.C2266u;
import androidx.core.widget.c;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;

/* JADX INFO: compiled from: MaterialRadioButton.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a extends C2266u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f47156g = R$style.Widget_MaterialComponents_CompoundButton_RadioButton;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[][] f47157h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f47158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f47159f;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.radioButtonStyle);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f47158e == null) {
            int iD = p046d5.a.d(this, R$attr.colorControlActivated);
            int iD2 = p046d5.a.d(this, R$attr.colorOnSurface);
            int iD3 = p046d5.a.d(this, R$attr.colorSurface);
            int[][] iArr = f47157h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = p046d5.a.h(iD3, iD, 1.0f);
            iArr2[1] = p046d5.a.h(iD3, iD2, 0.54f);
            iArr2[2] = p046d5.a.h(iD3, iD2, 0.38f);
            iArr2[3] = p046d5.a.h(iD3, iD2, 0.38f);
            this.f47158e = new ColorStateList(iArr, iArr2);
        }
        return this.f47158e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f47159f && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f47159f = z10;
        if (z10) {
            c.c(this, getMaterialThemeColorsTintList());
        } else {
            c.c(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f47156g;
        super(p215q5.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.MaterialRadioButton, i10, i11, new int[0]);
        if (typedArrayH.hasValue(R$styleable.MaterialRadioButton_buttonTint)) {
            c.c(this, p151l5.c.a(context2, typedArrayH, R$styleable.MaterialRadioButton_buttonTint));
        }
        this.f47159f = typedArrayH.getBoolean(R$styleable.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayH.recycle();
    }
}
