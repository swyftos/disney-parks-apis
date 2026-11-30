package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class b extends View.AccessibilityDelegate {
    public final /* synthetic */ p a;

    public b(p pVar) {
        this.a = pVar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        Context context = this.a.g;
        Intrinsics.checkNotNull(context);
        if (com.onetrust.otpublishers.headless.accessibility.d.m(context)) {
            CheckBox checkBox = this.a.t;
            Intrinsics.checkNotNull(checkBox);
            accessibilityNodeInfo.setChecked(checkBox.isChecked());
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        Context context = this.a.g;
        Intrinsics.checkNotNull(context);
        if (!com.onetrust.otpublishers.headless.accessibility.d.m(context) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.u0();
        return true;
    }
}
