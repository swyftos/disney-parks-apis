package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class e0 extends View.AccessibilityDelegate {
    public final /* synthetic */ a0 a;

    public e0(a0 a0Var) {
        this.a = a0Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        CheckBox checkBox = this.a.s;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
            checkBox = null;
        }
        accessibilityNodeInfo.setChecked(checkBox.isChecked());
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        a0 a0Var = this.a;
        Context context = a0Var.v;
        if (context == null) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        if (!com.onetrust.otpublishers.headless.accessibility.a.c(context) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        a0Var.D = true;
        CheckBox checkBox = a0Var.s;
        CheckBox checkBox2 = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
            checkBox = null;
        }
        boolean z = !checkBox.isChecked();
        CheckBox checkBox3 = a0Var.s;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
        } else {
            checkBox2 = checkBox3;
        }
        checkBox2.setChecked(z);
        return true;
    }
}
