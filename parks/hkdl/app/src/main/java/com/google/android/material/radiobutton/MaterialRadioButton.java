package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import i.a;
import z90.c;
import z90.l;
import z90.m;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public class MaterialRadioButton extends AppCompatRadioButton {
    private static final int c = l.A;
    private static final int[][] d = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private ColorStateList a;
    private boolean b;

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.J);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.a == null) {
            int iD = fa0.a.d(this, a.v);
            int iD2 = fa0.a.d(this, c.i);
            int iD3 = fa0.a.d(this, c.l);
            int[][] iArr = d;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = fa0.a.j(iD3, iD, 1.0f);
            iArr2[1] = fa0.a.j(iD3, iD2, 0.54f);
            iArr2[2] = fa0.a.j(iD3, iD2, 0.38f);
            iArr2[3] = fa0.a.j(iD3, iD2, 0.38f);
            this.a = new ColorStateList(iArr, iArr2);
        }
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        if (this.b && androidx.core.widget.c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setUseMaterialThemeColors(boolean z) {
        this.b = z;
        if (z) {
            androidx.core.widget.c.d(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.c.d(this, (ColorStateList) null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MaterialRadioButton(Context context, AttributeSet attributeSet, int i) {
        int i2 = c;
        super(ra0.a.d(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context2, attributeSet, m.m5, i, i2, new int[0]);
        if (typedArrayI.hasValue(m.n5)) {
            androidx.core.widget.c.d(this, ma0.c.a(context2, typedArrayI, m.n5));
        }
        this.b = typedArrayI.getBoolean(m.o5, false);
        typedArrayI.recycle();
    }
}
