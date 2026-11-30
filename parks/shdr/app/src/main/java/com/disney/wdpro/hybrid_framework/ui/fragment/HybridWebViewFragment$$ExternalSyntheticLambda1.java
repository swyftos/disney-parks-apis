package com.disney.wdpro.hybrid_framework.ui.fragment;

import com.disney.wdpro.support.dialog.MulanStyleDialog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final /* synthetic */ class HybridWebViewFragment$$ExternalSyntheticLambda1 implements MulanStyleDialog.ClickLinkListener {
    public final /* synthetic */ HybridWebViewFragment f$0;

    public /* synthetic */ HybridWebViewFragment$$ExternalSyntheticLambda1(HybridWebViewFragment hybridWebViewFragment) {
        this.f$0 = hybridWebViewFragment;
    }

    @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickLinkListener
    public final void onLinkClick(String str) {
        this.f$0.navigateToTncHybridWebViewPage(str);
    }
}
