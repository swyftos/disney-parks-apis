package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Q extends View.AccessibilityDelegate {
    public final /* synthetic */ Z a;

    public Q(Z z) {
        this.a = z;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        Z z = this.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = Z.H;
        z.a(41, OTConsentInteractionType.SDK_LIST_ALLOW_ALL);
        return true;
    }
}
