package com.wdpr.ee.ra.rahybrid.plugin.pageEvents;

import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PageEventsPlugin extends Plugin implements WebMessageReceivable {
    private PageEventsPluginListener pageEventsPluginListener;

    public interface PageEventsPluginListener {
        void didReceiveClose(String str);

        void didReceiveError(String str);
    }

    public PageEventsPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
    }

    public void setPageEventsPluginListener(PageEventsPluginListener pageEventsPluginListener) {
        this.pageEventsPluginListener = pageEventsPluginListener;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "PageEventsPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public Map<String, CallbackHandler> getWebMessageHandlers() {
        HashMap map = new HashMap();
        CallbackHandler<String> callbackHandler = new CallbackHandler<String>() { // from class: com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.1
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String str, String str2) {
                PageEventsPlugin.this.pageEventsPluginListener.didReceiveClose(str2);
            }
        };
        CallbackHandler<String> callbackHandler2 = new CallbackHandler<String>() { // from class: com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.2
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String str, String str2) {
                PageEventsPlugin.this.pageEventsPluginListener.didReceiveError(str2);
            }
        };
        map.put("disneyRAWebViewBridgeClose", callbackHandler);
        map.put("disneyRAWebViewBridgeError", callbackHandler2);
        return map;
    }
}
