package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.view.View;
import android.widget.CheckBox;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class f extends androidx.core.view.a {
    public final /* synthetic */ p a;

    public f(p pVar) {
        this.a = pVar;
    }

    public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull y4.j jVar) {
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(jVar, "info");
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        jVar.o0(true);
        CheckBox checkBox = this.a.u;
        Intrinsics.checkNotNull(checkBox);
        jVar.p0(!checkBox.isChecked());
        jVar.q0("android.widget.CheckBox");
    }
}
