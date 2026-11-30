package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class h2 extends View.AccessibilityDelegate {
    public final /* synthetic */ e2 a;

    public h2(e2 e2Var) {
        this.a = e2Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        s sVar = this.a.h;
        sVar.getClass();
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
        bVar.f = oTUIDisplayReason;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = sVar.h;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = sVar.f;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        sVar.a();
        sVar.v2(1);
        return true;
    }
}
