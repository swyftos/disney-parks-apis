package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.view.View;
import android.widget.CheckBox;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class v3 extends androidx.core.view.a {
    public final /* synthetic */ r4 a;

    public v3(r4 r4Var) {
        this.a = r4Var;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.m0(true);
        jVar.n0(!this.a.T.isChecked());
        jVar.o0(CheckBox.class.getName());
    }
}
