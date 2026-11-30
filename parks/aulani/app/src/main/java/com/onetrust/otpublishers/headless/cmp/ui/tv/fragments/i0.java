package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class i0 extends View.AccessibilityDelegate {
    public final /* synthetic */ s0 a;

    public i0(s0 s0Var) {
        this.a = s0Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        s0 s0Var = this.a;
        Button button = s0Var.y;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button = null;
        }
        s0Var.a("M_R", button);
        return true;
    }
}
