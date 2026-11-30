package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.o;
import i90.c;
import i90.e;
import i90.l;
import i90.m;
import q90.a;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class SwitchMaterial extends SwitchCompat {
    private static final int o0 = l.C;
    private static final int[][] p0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private final a W;
    private ColorStateList h0;
    private ColorStateList m0;
    private boolean n0;

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.O);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.h0 == null) {
            int iD = o90.a.d(this, c.l);
            int iD2 = o90.a.d(this, i.a.v);
            float dimension = getResources().getDimension(e.D0);
            if (this.W.e()) {
                dimension += o.h(this);
            }
            int iC = this.W.c(iD, dimension);
            int[][] iArr = p0;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = o90.a.j(iD, iD2, 1.0f);
            iArr2[1] = iC;
            iArr2[2] = o90.a.j(iD, iD2, 0.38f);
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
            int iD = o90.a.d(this, c.l);
            int iD2 = o90.a.d(this, i.a.v);
            int iD3 = o90.a.d(this, c.i);
            iArr2[0] = o90.a.j(iD, iD2, 0.54f);
            iArr2[1] = o90.a.j(iD, iD3, 0.32f);
            iArr2[2] = o90.a.j(iD, iD2, 0.12f);
            iArr2[3] = o90.a.j(iD, iD3, 0.12f);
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
        super(aa0.a.d(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        this.W = new a(context2);
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context2, attributeSet, m.o7, i, i2, new int[0]);
        this.n0 = typedArrayI.getBoolean(m.p7, false);
        typedArrayI.recycle();
    }
}
