package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.view.View;
import android.widget.CheckBox;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class f4 extends androidx.core.view.a {
    public final /* synthetic */ j4 a;

    public f4(j4 j4Var) {
        this.a = j4Var;
    }

    public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull y4.j jVar) {
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(jVar, "info");
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.o0(true);
        CheckBox checkBox = this.a.V;
        Intrinsics.checkNotNull(checkBox);
        jVar.p0(!checkBox.isChecked());
        jVar.q0("android.widget.CheckBox");
    }
}
