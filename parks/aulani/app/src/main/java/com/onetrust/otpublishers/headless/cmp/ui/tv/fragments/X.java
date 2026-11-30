package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class X extends View.AccessibilityDelegate {
    public final /* synthetic */ Z a;

    public X(Z z) {
        this.a = z;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        Z z = this.a;
        Button button = z.o;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button = null;
        }
        z.a("G_L", button);
        return true;
    }
}
