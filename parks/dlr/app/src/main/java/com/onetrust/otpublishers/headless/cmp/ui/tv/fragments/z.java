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
public final class z extends View.AccessibilityDelegate {
    public final /* synthetic */ c0 a;

    public z(c0 c0Var) {
        this.a = c0Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        CheckBox checkBox = this.a.i;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
            checkBox = null;
        }
        accessibilityNodeInfo.setChecked(checkBox.isChecked());
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        c0 c0Var = this.a;
        Context context = c0Var.l;
        if (context == null || !com.onetrust.otpublishers.headless.accessibility.d.m(context) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        CheckBox checkBox = null;
        if (c0Var.t) {
            CheckBox checkBox2 = c0Var.i;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
                checkBox2 = null;
            }
            boolean z = !checkBox2.isChecked();
            CheckBox checkBox3 = c0Var.i;
            if (checkBox3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
            } else {
                checkBox = checkBox3;
            }
            checkBox.setChecked(z);
            c0Var.T(z);
        } else {
            CheckBox checkBox4 = c0Var.j;
            if (checkBox4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                checkBox4 = null;
            }
            if (!checkBox4.isChecked()) {
                c0Var.T(true);
                CheckBox checkBox5 = c0Var.j;
                if (checkBox5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                    checkBox5 = null;
                }
                checkBox5.setChecked(true);
                CheckBox checkBox6 = c0Var.k;
                if (checkBox6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                } else {
                    checkBox = checkBox6;
                }
                checkBox.setChecked(false);
            }
        }
        return true;
    }
}
