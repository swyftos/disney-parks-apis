package com.wdpr.ee.ra.rahybrid.plugin.analytics;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.ra.rahybrid.util.CustomMapDeserializer;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class WebAnalyticsPlugin extends Plugin implements WebMessageReceivable {
    private static final String TAG = "WebAnalyticsPlugin";

    @Deprecated
    public CallbackHandler<String> callbackHandler;
    public CallbackHandler<String> callbackHandlerForTrackAction;
    public CallbackHandler<String> callbackHandlerForTrackState;
    private WebAnalyticsPluginListener webAnalyticsPluginListener;
    private Map<String, CallbackHandler> webMessageHandlers;

    public WebAnalyticsPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.callbackHandler = new CallbackHandler<String>() { // from class: com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin.1
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String str, String str2) {
                if (WebAnalyticsPlugin.this.webAnalyticsPluginListener != null) {
                    WebAnalyticsPlugin.this.webAnalyticsPluginListener.onReceivedData(WebAnalyticsPlugin.this, str2);
                }
            }
        };
        this.callbackHandlerForTrackState = new CallbackHandler<String>() { // from class: com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin.2
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String str, String str2) {
                if (WebAnalyticsPlugin.this.webAnalyticsPluginListener != null) {
                    WebAnalyticsPluginListener webAnalyticsPluginListener = WebAnalyticsPlugin.this.webAnalyticsPluginListener;
                    WebAnalyticsPlugin webAnalyticsPlugin = WebAnalyticsPlugin.this;
                    webAnalyticsPluginListener.onReceivedTrackStateData(webAnalyticsPlugin, webAnalyticsPlugin.getTrackStateTitle(str2), WebAnalyticsPlugin.this.getContextDataMap(str2));
                }
            }
        };
        this.callbackHandlerForTrackAction = new CallbackHandler<String>() { // from class: com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin.3
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String str, String str2) {
                if (WebAnalyticsPlugin.this.webAnalyticsPluginListener != null) {
                    WebAnalyticsPluginListener webAnalyticsPluginListener = WebAnalyticsPlugin.this.webAnalyticsPluginListener;
                    WebAnalyticsPlugin webAnalyticsPlugin = WebAnalyticsPlugin.this;
                    webAnalyticsPluginListener.onReceivedTrackActionData(webAnalyticsPlugin, webAnalyticsPlugin.getTrackStateTitle(str2), WebAnalyticsPlugin.this.getContextDataMap(str2));
                }
            }
        };
        this.webMessageHandlers = new HashMap();
    }

    public void setWebAnalyticsPluginListener(WebAnalyticsPluginListener webAnalyticsPluginListener) {
        this.webAnalyticsPluginListener = webAnalyticsPluginListener;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "AnalyticsPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public Map<String, CallbackHandler> getWebMessageHandlers() {
        this.webMessageHandlers.put("sendAnalyticsData", this.callbackHandler);
        this.webMessageHandlers.put("trackState", this.callbackHandlerForTrackState);
        this.webMessageHandlers.put("trackAction", this.callbackHandlerForTrackAction);
        return this.webMessageHandlers;
    }

    public HashMap<String, Object> getContextDataMap(String str) {
        try {
            String string = new JSONObject(str).get("contextData").toString();
            Gson gsonCreate = new GsonBuilder().registerTypeAdapter(new TypeToken<Map<String, Object>>() { // from class: com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin.4
            }.getType(), new CustomMapDeserializer()).create();
            Type type = new TypeToken<Map<String, Object>>() { // from class: com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin.5
            }.getType();
            return (HashMap) (gsonCreate == null ? gsonCreate.fromJson(string, type) : GsonInstrumentation.fromJson(gsonCreate, string, type));
        } catch (JSONException | JsonSyntaxException e) {
            e.printStackTrace();
            RAHybridLog.e(TAG, "getContextDataMap() Exception: " + e.getMessage(), e);
            return null;
        }
    }

    public String getTrackStateTitle(String str) {
        try {
            return new JSONObject(str).get("state").toString();
        } catch (JSONException | JsonSyntaxException e) {
            e.printStackTrace();
            RAHybridLog.e(TAG, "getTrackStateTitle() Exception: " + e.getMessage(), e);
            return null;
        }
    }
}
