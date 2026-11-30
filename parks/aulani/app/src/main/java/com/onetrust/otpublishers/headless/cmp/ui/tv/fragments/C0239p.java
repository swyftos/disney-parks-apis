package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0239p extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0248z a;

    public C0239p(ViewOnKeyListenerC0248z viewOnKeyListenerC0248z) {
        this.a = viewOnKeyListenerC0248z;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        ViewOnKeyListenerC0248z viewOnKeyListenerC0248z = this.a;
        if (viewOnKeyListenerC0248z.h0) {
            CheckBox checkBox = viewOnKeyListenerC0248z.S;
            Intrinsics.checkNotNull(checkBox);
            CheckBox checkBox2 = viewOnKeyListenerC0248z.S;
            Intrinsics.checkNotNull(checkBox2);
            checkBox.setChecked(!checkBox2.isChecked());
        } else {
            CheckBox checkBox3 = viewOnKeyListenerC0248z.U;
            Intrinsics.checkNotNull(checkBox3);
            if (!checkBox3.isChecked()) {
                viewOnKeyListenerC0248z.d(false);
                CheckBox checkBox4 = viewOnKeyListenerC0248z.T;
                Intrinsics.checkNotNull(checkBox4);
                checkBox4.setChecked(false);
                CheckBox checkBox5 = viewOnKeyListenerC0248z.U;
                Intrinsics.checkNotNull(checkBox5);
                checkBox5.setChecked(true);
            }
        }
        return true;
    }
}
