package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class l0 extends View.AccessibilityDelegate {
    public final /* synthetic */ a1 a;

    public l0(a1 a1Var) {
        this.a = a1Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "host");
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        androidx.fragment.app.r activity = this.a.getActivity();
        a1 a1Var = this.a;
        com.onetrust.otpublishers.headless.UI.Helper.j.e(activity, a1Var.u, a1Var.v, OTConsentInteractionType.SDK_LIST_CONTINUE_WITHOUT_ACCEPTING, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h());
        return true;
    }
}
