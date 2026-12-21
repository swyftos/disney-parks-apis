package com.go.disney.disneycruise.athome.hybrid.plugin;

import com.go.disney.disneycruise.athome.model.hybrid.ExternalLinkResponse;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DCLAtHomeHybridPlugin extends Plugin implements WebMessageReceivable {
    public static final String ID = "DCLAtHomeHybridPlugin";
    public DCLEventHandler handler;
    private Map<String, CallbackHandler> webMessageHandlers;

    public DCLAtHomeHybridPlugin(PluginConfig config) {
        super(config);
        this.webMessageHandlers = new HashMap();
        registerHandlers();
    }

    public void registerHandlers() {
        this.webMessageHandlers.put(WebConstants.SEND_LOAD_MESSAGE, new CallbackHandler<Object>() { // from class: com.go.disney.disneycruise.athome.hybrid.plugin.DCLAtHomeHybridPlugin.1
            public void onMessage(String commandName, final Object data) {
                super.onMessage(commandName, data);
                DCLEventHandler dCLEventHandler = DCLAtHomeHybridPlugin.this.handler;
                if (dCLEventHandler != null) {
                    dCLEventHandler.showProgressDialog(true);
                }
            }

            public void onError(String commandName, Throwable cause) {
                super.onError(commandName, cause);
                DCLEventHandler dCLEventHandler = DCLAtHomeHybridPlugin.this.handler;
                if (dCLEventHandler != null) {
                    dCLEventHandler.showProgressDialog(false);
                }
            }
        });
        this.webMessageHandlers.put(WebConstants.SEND_SUCCESS_MESSAGE, new CallbackHandler<Object>() { // from class: com.go.disney.disneycruise.athome.hybrid.plugin.DCLAtHomeHybridPlugin.2
            public void onMessage(String commandName, final Object data) {
                super.onMessage(commandName, data);
                DCLEventHandler dCLEventHandler = DCLAtHomeHybridPlugin.this.handler;
                if (dCLEventHandler != null) {
                    dCLEventHandler.showProgressDialog(false);
                    DCLAtHomeHybridPlugin.this.handler.showConfirmation(data);
                }
            }

            public void onError(String commandName, Throwable cause) {
                super.onError(commandName, cause);
                DCLEventHandler dCLEventHandler = DCLAtHomeHybridPlugin.this.handler;
                if (dCLEventHandler != null) {
                    dCLEventHandler.showProgressDialog(false);
                }
            }
        });
        this.webMessageHandlers.put(WebConstants.SEND_EXTERNAL_LINK, new CallbackHandler<Object>() { // from class: com.go.disney.disneycruise.athome.hybrid.plugin.DCLAtHomeHybridPlugin.3
            public void onMessage(String commandName, final Object data) {
                super.onMessage(commandName, data);
                if (DCLAtHomeHybridPlugin.this.handler != null) {
                    DCLAtHomeHybridPlugin.this.handler.showExternalBrowserLink(((ExternalLinkResponse) GsonInstrumentation.fromJson(new Gson(), data.toString(), ExternalLinkResponse.class)).getUrl());
                }
            }

            public void onError(String commandName, Throwable cause) {
                super.onError(commandName, cause);
            }
        });
        this.webMessageHandlers.put(WebConstants.SEND_LOAD_COMPLETE, new CallbackHandler<String>() { // from class: com.go.disney.disneycruise.athome.hybrid.plugin.DCLAtHomeHybridPlugin.4
            public void onMessage(String commandName, final String data) {
                super.onMessage(commandName, data);
                DCLEventHandler dCLEventHandler = DCLAtHomeHybridPlugin.this.handler;
                if (dCLEventHandler != null) {
                    dCLEventHandler.showProgressDialog(false);
                }
            }

            public void onError(String commandName, Throwable cause) {
                super.onError(commandName, cause);
            }
        });
    }

    public String getId() {
        return "DCLAtHomeHybridPlugin";
    }

    public Map<String, CallbackHandler> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }
}
