package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class d4 extends androidx.core.view.a {
    public final /* synthetic */ boolean a;

    public d4(boolean z) {
        this.a = z;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(jVar, "info");
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.m0(true);
        jVar.n0(this.a);
        jVar.o0("android.widget.CheckBox");
    }
}
