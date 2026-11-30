package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class g3 extends View.AccessibilityDelegate {
    public final /* synthetic */ j4 a;

    public g3(j4 j4Var) {
        this.a = j4Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        j4 j4Var = this.a;
        if (j4Var.h0) {
            CheckBox checkBox = j4Var.S;
            Intrinsics.checkNotNull(checkBox);
            CheckBox checkBox2 = j4Var.S;
            Intrinsics.checkNotNull(checkBox2);
            checkBox.setChecked(!checkBox2.isChecked());
        } else {
            CheckBox checkBox3 = j4Var.U;
            Intrinsics.checkNotNull(checkBox3);
            if (!checkBox3.isChecked()) {
                j4Var.I2(false);
                CheckBox checkBox4 = j4Var.T;
                Intrinsics.checkNotNull(checkBox4);
                checkBox4.setChecked(false);
                CheckBox checkBox5 = j4Var.U;
                Intrinsics.checkNotNull(checkBox5);
                checkBox5.setChecked(true);
            }
        }
        return true;
    }
}
