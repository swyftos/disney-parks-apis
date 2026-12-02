package com.wdpr.ee.ra.rahybrid.ui.hybrid;

import android.webkit.WebView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
public abstract class HybridInteractorLogic {
    protected HybridNavigationInteractor navigationInteractor;

    public abstract void onViewCreated();

    public abstract void webViewCreated(WebView webView);

    public HybridNavigationInteractor getNavigationInteractor() {
        return this.navigationInteractor;
    }

    public void setNavigationInteractor(HybridNavigationInteractor hybridNavigationInteractor) {
        this.navigationInteractor = hybridNavigationInteractor;
    }
}
