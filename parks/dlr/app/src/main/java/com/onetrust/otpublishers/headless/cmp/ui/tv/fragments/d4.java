package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class d4 extends androidx.core.view.a {
    public final /* synthetic */ boolean a;

    public d4(boolean z) {
        this.a = z;
    }

    public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull y4.j jVar) {
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(jVar, "info");
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.o0(true);
        jVar.p0(this.a);
        jVar.q0("android.widget.CheckBox");
    }
}
