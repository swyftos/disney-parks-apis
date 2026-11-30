package com.snap.camerakit.internal;

import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class om3 implements mo2 {
    public final /* synthetic */ hi1 a;

    public om3(hi1 hi1Var) {
        this.a = hi1Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        int iIntValue = ((Number) y56Var.a).intValue();
        tt4 tt4Var = (tt4) y56Var.b;
        hi1 hi1Var = this.a;
        ViewGroup.LayoutParams layoutParams = hi1Var.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = null;
        FrameLayout.LayoutParams layoutParams3 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams3 != null) {
            if (tt4Var.b) {
                layoutParams3.gravity = 80;
                layoutParams3.bottomMargin = iIntValue;
            } else {
                layoutParams3.gravity = 48;
                layoutParams3.bottomMargin = 0;
            }
            layoutParams2 = layoutParams3;
        }
        hi1Var.setLayoutParams(layoutParams2);
    }
}
