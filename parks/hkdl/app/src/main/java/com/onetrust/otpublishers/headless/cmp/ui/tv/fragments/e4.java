package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.view.View;
import android.widget.CheckBox;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class e4 extends androidx.core.view.a {
    public final /* synthetic */ j4 a;

    public e4(j4 j4Var) {
        this.a = j4Var;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(jVar, "info");
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.m0(true);
        CheckBox checkBox = this.a.S;
        Intrinsics.checkNotNull(checkBox);
        jVar.n0(!checkBox.isChecked());
        jVar.o0("android.widget.CheckBox");
    }
}
