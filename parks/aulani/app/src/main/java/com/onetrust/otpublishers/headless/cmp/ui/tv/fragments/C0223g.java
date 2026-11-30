package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0223g extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0217a a;

    public C0223g(ViewOnKeyListenerC0217a viewOnKeyListenerC0217a) {
        this.a = viewOnKeyListenerC0217a;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        I i2 = this.a.D;
        if (i2 == null) {
            return true;
        }
        i2.a(13);
        return true;
    }
}
