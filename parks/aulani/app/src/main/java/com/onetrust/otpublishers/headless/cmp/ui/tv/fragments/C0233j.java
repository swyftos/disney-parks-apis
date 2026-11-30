package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0233j extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0234k a;

    public C0233j(ViewOnKeyListenerC0234k viewOnKeyListenerC0234k) {
        this.a = viewOnKeyListenerC0234k;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        CheckBox checkBox = this.a.f;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        accessibilityNodeInfo.setChecked(checkBox.isChecked());
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        ViewOnKeyListenerC0234k viewOnKeyListenerC0234k = this.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = ViewOnKeyListenerC0234k.r;
        viewOnKeyListenerC0234k.m = true;
        CheckBox checkBox = viewOnKeyListenerC0234k.f;
        CheckBox checkBox2 = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        CheckBox checkBox3 = viewOnKeyListenerC0234k.f;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
        } else {
            checkBox2 = checkBox3;
        }
        checkBox.setChecked(!checkBox2.isChecked());
        return true;
    }
}
