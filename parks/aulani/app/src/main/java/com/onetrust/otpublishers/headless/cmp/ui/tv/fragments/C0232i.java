package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0232i extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0234k a;

    public C0232i(ViewOnKeyListenerC0234k viewOnKeyListenerC0234k) {
        this.a = viewOnKeyListenerC0234k;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        ViewOnKeyListenerC0234k viewOnKeyListenerC0234k = this.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = ViewOnKeyListenerC0234k.r;
        viewOnKeyListenerC0234k.getClass();
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = J.g;
        JSONObject jSONObject = viewOnKeyListenerC0234k.j;
        String strOptString = jSONObject != null ? jSONObject.optString("policyUrl") : null;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = viewOnKeyListenerC0234k.q;
        String str = cVar != null ? cVar.c : null;
        Intrinsics.checkNotNullParameter("QRCode", "fragmentTag");
        J j = new J();
        Bundle bundle2 = new Bundle();
        bundle2.putString("OTTVQrCode", "QRCode");
        j.setArguments(bundle2);
        j.b = strOptString;
        j.c = str;
        J.g = ViewOnKeyListenerC0234k.r;
        j.show(viewOnKeyListenerC0234k.getChildFragmentManager(), "QRCode");
        return true;
    }
}
