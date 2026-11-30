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
public final class B extends View.AccessibilityDelegate {
    public final /* synthetic */ H a;

    public B(H h) {
        this.a = h;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        Context context = this.a.g;
        Intrinsics.checkNotNull(context);
        if (com.onetrust.otpublishers.headless.accessibility.a.c(context)) {
            CheckBox checkBox = this.a.t;
            Intrinsics.checkNotNull(checkBox);
            accessibilityNodeInfo.setChecked(checkBox.isChecked());
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        Context context = this.a.g;
        Intrinsics.checkNotNull(context);
        if (!com.onetrust.otpublishers.headless.accessibility.a.c(context) || i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        this.a.i();
        return true;
    }
}
