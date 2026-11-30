package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class h extends c {
    private static final int[] d = {1};
    private static final int[] e = {1, 0};
    private int c = 0;

    @Override // com.google.android.material.carousel.c
    public e g(da0.a aVar, View view) {
        boolean z;
        int iA = aVar.a();
        if (aVar.h()) {
            iA = aVar.b();
        }
        RecyclerView.r layoutParams = view.getLayoutParams();
        float f = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (aVar.h()) {
            f = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float fD = d() + f;
        float fMax = Math.max(c() + f, fD);
        float f2 = iA;
        float fMin = Math.min(measuredHeight + f, f2);
        float fB = n4.a.b((measuredHeight / 3.0f) + f, fD + f, fMax + f);
        float f3 = (fMin + fB) / 2.0f;
        int[] iArrA = d;
        float f4 = 2.0f * fD;
        if (f2 <= f4) {
            iArrA = new int[]{0};
        }
        int[] iArrA2 = e;
        if (aVar.c() == 1) {
            iArrA = c.a(iArrA);
            iArrA2 = c.a(iArrA2);
        }
        int[] iArr = iArrA2;
        int[] iArr2 = iArrA;
        float f5 = f;
        int iMax = (int) Math.max(1.0d, Math.floor(((f2 - (d.i(iArr) * f3)) - (d.i(iArr2) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f2 / fMin);
        int i = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr3[i2] = iCeil - i2;
        }
        a aVarC = a.c(f2, fB, fD, fMax, iArr2, f3, iArr, fMin, iArr3);
        this.c = aVarC.e();
        boolean zI = i(aVarC, aVar.getItemCount());
        int i3 = aVarC.d;
        if (i3 == 0 && aVarC.c == 0 && f2 > f4) {
            aVarC.c = 1;
            z = true;
        } else {
            z = zI;
        }
        if (z) {
            aVarC = a.c(f2, fB, fD, fMax, new int[]{aVarC.c}, f3, new int[]{i3}, fMin, new int[]{aVarC.g});
        }
        return d.d(view.getContext(), f5, iA, aVarC, aVar.c());
    }

    @Override // com.google.android.material.carousel.c
    public boolean h(da0.a aVar, int i) {
        if (i >= this.c || aVar.getItemCount() < this.c) {
            return i >= this.c && aVar.getItemCount() < this.c;
        }
        return true;
    }

    boolean i(a aVar, int i) {
        int iE = aVar.e() - i;
        boolean z = iE > 0 && (aVar.c > 0 || aVar.d > 1);
        while (iE > 0) {
            int i2 = aVar.c;
            if (i2 > 0) {
                aVar.c = i2 - 1;
            } else {
                int i3 = aVar.d;
                if (i3 > 1) {
                    aVar.d = i3 - 1;
                }
            }
            iE--;
        }
        return z;
    }
}
