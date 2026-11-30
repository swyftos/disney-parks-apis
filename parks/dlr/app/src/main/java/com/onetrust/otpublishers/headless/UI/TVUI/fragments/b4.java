package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.view.View;
import android.widget.CheckBox;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class b4 extends androidx.core.view.a {
    public final /* synthetic */ r4 a;

    public b4(r4 r4Var) {
        this.a = r4Var;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.o0(true);
        jVar.p0(this.a.V.isChecked());
        jVar.q0(CheckBox.class.getName());
    }
}
