package com.wdpr.ee.ra.rahybrid.plugin.print;

import android.content.Context;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.ra.rahybrid.util.PluginUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PrintPlugin extends Plugin implements WebMessageReceivable {
    public CallbackHandler<String> printCallbackHandler;
    private Context printContext;
    private PrintPluginListener printPluginListener;
    private boolean requirePrintContext;
    private Map<String, CallbackHandler> webMessageHandlers;

    public PrintPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.printCallbackHandler = new CallbackHandler<String>() { // from class: com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin.1
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String str, String str2) {
                if (PrintPlugin.this.printPluginListener != null) {
                    PrintPlugin.this.printPluginListener.onReceivedPrintCommand();
                }
            }
        };
        this.webMessageHandlers = new HashMap();
        if (pluginConfig == null || pluginConfig.getConfig() == null) {
            return;
        }
        this.requirePrintContext = PluginUtil.getConfigBoolean(pluginConfig.getConfig(), "requirePrintContext", false);
    }

    public void setPrintContext(Context context) {
        this.printContext = context;
    }

    public Context getPrintContext() {
        return this.printContext;
    }

    public boolean requirePrintContext() {
        return this.requirePrintContext;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "PrintPlugin";
    }

    public void setPrintPluginListener(PrintPluginListener printPluginListener) {
        this.printPluginListener = printPluginListener;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public Map<String, CallbackHandler> getWebMessageHandlers() {
        this.webMessageHandlers.put("print", this.printCallbackHandler);
        return this.webMessageHandlers;
    }
}
