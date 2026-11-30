package com.wdpr.ee.ra.rahybrid.plugin.pageEvents;

import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class PageEventsPlugin extends Plugin implements WebMessageReceivable {
    private static final String CLOSE = "disneyRAWebViewBridgeClose";
    private static final String ERROR = "disneyRAWebViewBridgeError";
    public static final String ID = "PageEventsPlugin";
    private PageEventsPluginListener pageEventsPluginListener;

    public interface PageEventsPluginListener {
        void didReceiveClose(String str);

        void didReceiveError(String str);
    }

    public PageEventsPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return ID;
    }

    public PageEventsPluginListener getPageEventsPluginListener() {
        return this.pageEventsPluginListener;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public Map<String, CallbackHandler> getWebMessageHandlers() {
        HashMap map = new HashMap();
        CallbackHandler<String> callbackHandler = new CallbackHandler<String>() { // from class: com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.1
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler, com.wdpr.ee.ra.rahybrid.ICallbackHandler
            public void onMessage(String str, String str2) {
                PageEventsPlugin.this.pageEventsPluginListener.didReceiveClose(str2);
            }
        };
        CallbackHandler<String> callbackHandler2 = new CallbackHandler<String>() { // from class: com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.2
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler, com.wdpr.ee.ra.rahybrid.ICallbackHandler
            public void onMessage(String str, String str2) {
                PageEventsPlugin.this.pageEventsPluginListener.didReceiveError(str2);
            }
        };
        map.put(CLOSE, callbackHandler);
        map.put(ERROR, callbackHandler2);
        return map;
    }

    public void setPageEventsPluginListener(PageEventsPluginListener pageEventsPluginListener) {
        this.pageEventsPluginListener = pageEventsPluginListener;
    }
}
