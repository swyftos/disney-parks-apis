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
public final class L extends View.AccessibilityDelegate {
    public final /* synthetic */ M a;

    public L(M m) {
        this.a = m;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        CheckBox checkBox = this.a.k;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
            checkBox = null;
        }
        accessibilityNodeInfo.setChecked(checkBox.isChecked());
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        M m = this.a;
        Context context = m.l;
        if (context == null) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        if (!com.onetrust.otpublishers.headless.accessibility.a.c(context) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        CheckBox checkBox = null;
        if (m.t) {
            CheckBox checkBox2 = m.k;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                checkBox2 = null;
            }
            CheckBox checkBox3 = m.k;
            if (checkBox3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
            } else {
                checkBox = checkBox3;
            }
            checkBox2.setChecked(!checkBox.isChecked());
        } else {
            CheckBox checkBox4 = m.k;
            if (checkBox4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                checkBox4 = null;
            }
            if (!checkBox4.isChecked()) {
                m.a(false);
                CheckBox checkBox5 = m.j;
                if (checkBox5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                    checkBox5 = null;
                }
                checkBox5.setChecked(false);
                CheckBox checkBox6 = m.k;
                if (checkBox6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                } else {
                    checkBox = checkBox6;
                }
                checkBox.setChecked(true);
            }
        }
        return true;
    }
}
