package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class U extends View.AccessibilityDelegate {
    public final /* synthetic */ Z a;

    public U(Z z) {
        this.a = z;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        FragmentActivity activity = this.a.getActivity();
        Z z = this.a;
        com.onetrust.otpublishers.headless.UI.Helper.i.a(activity, z.u, z.v, OTConsentInteractionType.SDK_LIST_CONTINUE_WITHOUT_ACCEPTING, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b());
        return true;
    }
}
