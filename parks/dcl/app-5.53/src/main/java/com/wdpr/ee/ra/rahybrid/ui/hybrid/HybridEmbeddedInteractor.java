package com.wdpr.ee.ra.rahybrid.ui.hybrid;

import android.webkit.WebView;
import com.wdpr.ee.ra.rahybrid.WebServer;
import com.wdpr.ee.ra.rahybrid.pluginStore.PluginStore;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HybridEmbeddedInteractor extends HybridInteractor {
    private WebServer webServer;

    public HybridEmbeddedInteractor(HybridFragment hybridFragment, PluginStore pluginStore, WebServer webServer) {
        super(hybridFragment, pluginStore);
        this.webServer = webServer;
    }

    @Override // com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridInteractor, com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridInteractorLogic
    public void onViewCreated() {
        super.onViewCreated();
        this.webServer.hostContentBundle();
    }

    @Override // com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridInteractor, com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridInteractorLogic
    public void webViewCreated(WebView webView) {
        super.webViewCreated(webView);
    }
}
