package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.view.View;
import android.widget.CheckBox;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class z extends androidx.core.view.a {
    public final /* synthetic */ i0 a;

    public z(i0 i0Var) {
        this.a = i0Var;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.o0(true);
        jVar.p0(!this.a.v.isChecked());
        jVar.q0(CheckBox.class.getName());
    }
}
