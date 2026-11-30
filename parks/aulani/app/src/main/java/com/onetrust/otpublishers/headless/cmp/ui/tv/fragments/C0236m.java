package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0236m extends View.AccessibilityDelegate {
    public final /* synthetic */ ViewOnKeyListenerC0248z a;

    public C0236m(ViewOnKeyListenerC0248z viewOnKeyListenerC0248z) {
        this.a = viewOnKeyListenerC0248z;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h = this.a.x;
        Intrinsics.checkNotNull(viewOnKeyListenerC0224h);
        viewOnKeyListenerC0224h.c(17);
        return true;
    }
}
