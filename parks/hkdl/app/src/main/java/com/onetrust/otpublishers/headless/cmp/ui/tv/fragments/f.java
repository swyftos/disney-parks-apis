package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.view.View;
import android.widget.CheckBox;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class f extends androidx.core.view.a {
    public final /* synthetic */ p a;

    public f(p pVar) {
        this.a = pVar;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(jVar, "info");
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.m0(true);
        CheckBox checkBox = this.a.u;
        Intrinsics.checkNotNull(checkBox);
        jVar.n0(!checkBox.isChecked());
        jVar.o0("android.widget.CheckBox");
    }
}
