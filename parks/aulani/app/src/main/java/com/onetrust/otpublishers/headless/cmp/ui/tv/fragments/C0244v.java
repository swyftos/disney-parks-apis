package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0244v extends AccessibilityDelegateCompat {
    public final /* synthetic */ boolean a;

    public C0244v(boolean z) {
        this.a = z;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setCheckable(true);
        accessibilityNodeInfoCompat.setChecked(this.a);
        accessibilityNodeInfoCompat.setClassName("android.widget.CheckBox");
    }
}
