package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.view.View;
import android.widget.CheckBox;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class p3 extends androidx.core.view.a {
    public final /* synthetic */ boolean a;

    public p3(boolean z) {
        this.a = z;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.m0(true);
        jVar.n0(this.a);
        jVar.o0(CheckBox.class.getName());
    }
}
