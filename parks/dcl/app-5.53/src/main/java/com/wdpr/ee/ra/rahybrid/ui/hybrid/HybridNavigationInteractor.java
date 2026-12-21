package com.wdpr.ee.ra.rahybrid.ui.hybrid;

import com.wdpr.ee.ra.rahybrid.WebViewBridge;
import com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable;
import com.wdpr.ee.ra.rahybrid.pluginStore.PluginStore;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HybridNavigationInteractor implements NavigationActionDecidable {
    private ArrayList<NavigationActionDecidable> navigationActionDecidables = new ArrayList<>();
    private WebViewBridge webViewBridge;

    public HybridNavigationInteractor(PluginStore pluginStore) {
        if (pluginStore != null) {
            for (Object obj : pluginStore.getPlugins()) {
                if (obj instanceof NavigationActionDecidable) {
                    this.navigationActionDecidables.add((NavigationActionDecidable) obj);
                }
            }
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable
    public int decidePolicy(String str) {
        Iterator<NavigationActionDecidable> it = this.navigationActionDecidables.iterator();
        int iDecidePolicy = 1;
        while (it.hasNext() && (iDecidePolicy = it.next().decidePolicy(str)) != 0) {
        }
        return iDecidePolicy;
    }

    public WebViewBridge getWebViewBridge() {
        return this.webViewBridge;
    }

    public void setWebViewBridge(WebViewBridge webViewBridge) {
        this.webViewBridge = webViewBridge;
    }
}
