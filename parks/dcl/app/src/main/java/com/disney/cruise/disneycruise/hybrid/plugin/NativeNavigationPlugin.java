package com.disney.cruise.disneycruise.hybrid.plugin;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.commands.packet.AdHocCommandData;

/* JADX INFO: compiled from: NativeNavigationPlugin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0016J\u001a\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00160\u0014H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00160\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeNavigationPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "handler", "Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeNavigationPluginHandler;", "getHandler", "()Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeNavigationPluginHandler;", "setHandler", "(Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeNavigationPluginHandler;)V", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "setAppMetricsHelper", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "webMessageHandlers", "", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "reportNewRelic", "", AdHocCommandData.ELEMENT, "jsonData", "parsedData", "Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeNavigateCmdData;", "getId", "getWebMessageHandlers", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeNavigationPlugin extends Plugin implements WebMessageReceivable {
    private AppMetricsHelper appMetricsHelper;
    private NativeNavigationPluginHandler handler;
    private Map<String, CallbackHandler<String>> webMessageHandlers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeNavigationPlugin(PluginConfig config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.webMessageHandlers = linkedHashMap;
        linkedHashMap.put(WebConstants.HYBRID_PLUGIN_CMD_NAVIGATE, new CallbackHandler<String>() { // from class: com.disney.cruise.disneycruise.hybrid.plugin.NativeNavigationPlugin.1
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String commandName, String data) {
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                Intrinsics.checkNotNullParameter(data, "data");
                try {
                    Object objFromJson = GsonInstrumentation.fromJson(new Gson(), data, (Class<Object>) NativeNavigateCmdData.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    NativeNavigateCmdData nativeNavigateCmdData = (NativeNavigateCmdData) objFromJson;
                    NativeNavigationPlugin.this.reportNewRelic(commandName, data, nativeNavigateCmdData);
                    NativeNavigationPluginHandler handler = NativeNavigationPlugin.this.getHandler();
                    if (handler != null) {
                        handler.onNativeNavigate(commandName, nativeNavigateCmdData);
                    }
                } catch (Exception e) {
                    HashMap mapNewHashMap = Maps.newHashMap();
                    Intrinsics.checkNotNullExpressionValue(mapNewHashMap, "newHashMap(...)");
                    mapNewHashMap.put(OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_ERROR_INFO, String.valueOf(e.getMessage()));
                    AppMetricsHelper appMetricsHelper = NativeNavigationPlugin.this.getAppMetricsHelper();
                    if (appMetricsHelper != null) {
                        appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_EVENT, "", mapNewHashMap);
                    }
                }
            }
        });
    }

    public final NativeNavigationPluginHandler getHandler() {
        return this.handler;
    }

    public final void setHandler(NativeNavigationPluginHandler nativeNavigationPluginHandler) {
        this.handler = nativeNavigationPluginHandler;
    }

    public final AppMetricsHelper getAppMetricsHelper() {
        return this.appMetricsHelper;
    }

    public final void setAppMetricsHelper(AppMetricsHelper appMetricsHelper) {
        this.appMetricsHelper = appMetricsHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportNewRelic(String command, String jsonData, NativeNavigateCmdData parsedData) {
        AppMetricsHelper appMetricsHelper;
        if (command.length() == 0 || !Intrinsics.areEqual(command, "NativeNavigationPlugin.navigate")) {
            HashMap mapNewHashMap = Maps.newHashMap();
            Intrinsics.checkNotNullExpressionValue(mapNewHashMap, "newHashMap(...)");
            mapNewHashMap.put(OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_ERROR_INFO, command);
            AppMetricsHelper appMetricsHelper2 = this.appMetricsHelper;
            if (appMetricsHelper2 != null) {
                appMetricsHelper2.recordCustomEvent(OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_EVENT, OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_INVALID_COMMAND, mapNewHashMap);
            }
        }
        HashMap mapNewHashMap2 = Maps.newHashMap();
        Intrinsics.checkNotNullExpressionValue(mapNewHashMap2, "newHashMap(...)");
        if (!StringsKt.contains$default((CharSequence) jsonData, (CharSequence) OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, false, 2, (Object) null) || parsedData.getDeeplinkKey().length() == 0 || !Intrinsics.areEqual(parsedData.getDeeplinkKey(), "dcl://myplans")) {
            mapNewHashMap2.put("typeValue", OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK);
        }
        if (StringsKt.contains$default((CharSequence) jsonData, (CharSequence) OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DISMISS, false, 2, (Object) null)) {
            parsedData.getDismissWebFlowKey();
        } else if (mapNewHashMap2.containsKey("typeValue")) {
            mapNewHashMap2.put("typeValue", mapNewHashMap2.get("typeValue") + " | dismissWebFlow");
        } else {
            mapNewHashMap2.put("typeValue", OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DISMISS);
        }
        if (mapNewHashMap2.isEmpty() || (appMetricsHelper = this.appMetricsHelper) == null) {
            return;
        }
        appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_EVENT, "missing.required.parameters", mapNewHashMap2);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "NativeNavigationPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public Map<String, CallbackHandler<String>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }
}
