package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.view.View;
import android.widget.CheckBox;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class z extends androidx.core.view.a {
    public final /* synthetic */ i0 a;

    public z(i0 i0Var) {
        this.a = i0Var;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.m0(true);
        jVar.n0(!this.a.v.isChecked());
        jVar.o0(CheckBox.class.getName());
    }
}
