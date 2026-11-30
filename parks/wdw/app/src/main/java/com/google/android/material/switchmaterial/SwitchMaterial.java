package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.o;
import qa0.c;
import qa0.e;
import qa0.l;
import qa0.m;
import ya0.a;

/* JADX INFO: loaded from: classes30.dex */
public class SwitchMaterial extends SwitchCompat {
    private static final int o0 = l.Widget_MaterialComponents_CompoundButton_Switch;
    private static final int[][] p0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private final a W;
    private ColorStateList h0;
    private ColorStateList m0;
    private boolean n0;

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.switchStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.h0 == null) {
            int iD = wa0.a.d(this, c.colorSurface);
            int iD2 = wa0.a.d(this, i.a.colorControlActivated);
            float dimension = getResources().getDimension(e.mtrl_switch_thumb_elevation);
            if (this.W.e()) {
                dimension += o.h(this);
            }
            int iC = this.W.c(iD, dimension);
            int[][] iArr = p0;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = wa0.a.j(iD, iD2, 1.0f);
            iArr2[1] = iC;
            iArr2[2] = wa0.a.j(iD, iD2, 0.38f);
            iArr2[3] = iC;
            this.h0 = new ColorStateList(iArr, iArr2);
        }
        return this.h0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.m0 == null) {
            int[][] iArr = p0;
            int[] iArr2 = new int[iArr.length];
            int iD = wa0.a.d(this, c.colorSurface);
            int iD2 = wa0.a.d(this, i.a.colorControlActivated);
            int iD3 = wa0.a.d(this, c.colorOnSurface);
            iArr2[0] = wa0.a.j(iD, iD2, 0.54f);
            iArr2[1] = wa0.a.j(iD, iD3, 0.32f);
            iArr2[2] = wa0.a.j(iD, iD2, 0.12f);
            iArr2[3] = wa0.a.j(iD, iD3, 0.12f);
            this.m0 = new ColorStateList(iArr, iArr2);
        }
        return this.m0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        if (this.n0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.n0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.n0 = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList((ColorStateList) null);
            setTrackTintList((ColorStateList) null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public SwitchMaterial(Context context, AttributeSet attributeSet, int i) {
        int i2 = o0;
        super(ib0.a.d(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        this.W = new a(context2);
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context2, attributeSet, m.SwitchMaterial, i, i2, new int[0]);
        this.n0 = typedArrayI.getBoolean(m.SwitchMaterial_useMaterialThemeColors, false);
        typedArrayI.recycle();
    }
}
