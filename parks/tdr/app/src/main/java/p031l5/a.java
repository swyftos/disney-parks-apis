package p031l5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.u;
import androidx.core.widget.c;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;

/* JADX INFO: compiled from: MaterialRadioButton.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a extends u {
    private static final int g = R$style.Widget_MaterialComponents_CompoundButton_RadioButton;
    private static final int[][] h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private ColorStateList e;
    private boolean f;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.radioButtonStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.e == null) {
            int iD = p010e5.a.d(this, R$attr.colorControlActivated);
            int iD2 = p010e5.a.d(this, R$attr.colorOnSurface);
            int iD3 = p010e5.a.d(this, R$attr.colorSurface);
            int[][] iArr = h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = p010e5.a.h(iD3, iD, 1.0f);
            iArr2[1] = p010e5.a.h(iD3, iD2, 0.54f);
            iArr2[2] = p010e5.a.h(iD3, iD2, 0.38f);
            iArr2[3] = p010e5.a.h(iD3, iD2, 0.38f);
            this.e = new ColorStateList(iArr, iArr2);
        }
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        if (this.f && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setUseMaterialThemeColors(boolean z) {
        this.f = z;
        if (z) {
            c.c(this, getMaterialThemeColorsTintList());
        } else {
            c.c(this, (ColorStateList) null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public a(Context context, AttributeSet attributeSet, int i) {
        int i2 = g;
        super(p049r5.a.c(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.MaterialRadioButton, i, i2, new int[0]);
        if (typedArrayH.hasValue(R$styleable.MaterialRadioButton_buttonTint)) {
            c.c(this, p034m5.c.a(context2, typedArrayH, R$styleable.MaterialRadioButton_buttonTint));
        }
        this.f = typedArrayH.getBoolean(R$styleable.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayH.recycle();
    }
}
