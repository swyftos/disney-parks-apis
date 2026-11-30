package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.o;
import ha0.a;
import z90.c;
import z90.e;
import z90.l;
import z90.m;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public class SwitchMaterial extends SwitchCompat {
    private static final int b0 = l.B;
    private static final int[][] c0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private final a U;
    private ColorStateList V;
    private ColorStateList W;
    private boolean a0;

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.O);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.V == null) {
            int iD = fa0.a.d(this, c.l);
            int iD2 = fa0.a.d(this, i.a.v);
            float dimension = getResources().getDimension(e.D0);
            if (this.U.e()) {
                dimension += o.g(this);
            }
            int iC = this.U.c(iD, dimension);
            int[][] iArr = c0;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = fa0.a.j(iD, iD2, 1.0f);
            iArr2[1] = iC;
            iArr2[2] = fa0.a.j(iD, iD2, 0.38f);
            iArr2[3] = iC;
            this.V = new ColorStateList(iArr, iArr2);
        }
        return this.V;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.W == null) {
            int[][] iArr = c0;
            int[] iArr2 = new int[iArr.length];
            int iD = fa0.a.d(this, c.l);
            int iD2 = fa0.a.d(this, i.a.v);
            int iD3 = fa0.a.d(this, c.i);
            iArr2[0] = fa0.a.j(iD, iD2, 0.54f);
            iArr2[1] = fa0.a.j(iD, iD3, 0.32f);
            iArr2[2] = fa0.a.j(iD, iD2, 0.12f);
            iArr2[3] = fa0.a.j(iD, iD3, 0.12f);
            this.W = new ColorStateList(iArr, iArr2);
        }
        return this.W;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        if (this.a0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.a0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.a0 = z;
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
        int i2 = b0;
        super(ra0.a.d(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        this.U = new a(context2);
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context2, attributeSet, m.u7, i, i2, new int[0]);
        this.a0 = typedArrayI.getBoolean(m.v7, false);
        typedArrayI.recycle();
    }
}
