package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.view.View;
import android.widget.CheckBox;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class p3 extends androidx.core.view.a {
    public final /* synthetic */ boolean a;

    public p3(boolean z) {
        this.a = z;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.o0(true);
        jVar.p0(this.a);
        jVar.q0(CheckBox.class.getName());
    }
}
