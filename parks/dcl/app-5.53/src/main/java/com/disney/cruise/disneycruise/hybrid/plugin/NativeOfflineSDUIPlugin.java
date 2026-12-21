package com.disney.cruise.disneycruise.hybrid.plugin;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.wdpro.dlog.DLog;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeOfflineSDUIPlugin.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u001a\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00100\u000eH\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00100\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeOfflineSDUIPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "config", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "handler", "Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeOfflineSDUIPluginHandler;", "getHandler", "()Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeOfflineSDUIPluginHandler;", "setHandler", "(Lcom/disney/cruise/disneycruise/hybrid/plugin/NativeOfflineSDUIPluginHandler;)V", "webMessageHandlers", "", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "getId", "getWebMessageHandlers", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NativeOfflineSDUIPlugin extends Plugin implements WebMessageReceivable {
    private NativeOfflineSDUIPluginHandler handler;
    private Map<String, CallbackHandler<String>> webMessageHandlers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeOfflineSDUIPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        Intrinsics.checkNotNullParameter(pluginConfig, "config");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.webMessageHandlers = linkedHashMap;
        linkedHashMap.put("offline", new CallbackHandler<String>() { // from class: com.disney.cruise.disneycruise.hybrid.plugin.NativeOfflineSDUIPlugin.1
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String commandName, String data) {
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                Intrinsics.checkNotNullParameter(data, Guest.DATA);
                try {
                    Object objFromJson = GsonInstrumentation.fromJson(new Gson(), data, NativeOfflineSDUICmdData.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    NativeOfflineSDUICmdData nativeOfflineSDUICmdData = (NativeOfflineSDUICmdData) objFromJson;
                    NativeOfflineSDUIPluginHandler handler = NativeOfflineSDUIPlugin.this.getHandler();
                    if (handler != null) {
                        handler.onNativeOfflineSDUIMessage(commandName, nativeOfflineSDUICmdData);
                    }
                } catch (Exception e) {
                    DLog.e(e.getMessage(), new Object[0]);
                }
            }
        });
    }

    public final NativeOfflineSDUIPluginHandler getHandler() {
        return this.handler;
    }

    public final void setHandler(NativeOfflineSDUIPluginHandler nativeOfflineSDUIPluginHandler) {
        this.handler = nativeOfflineSDUIPluginHandler;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "NativeOfflineSDUIPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public Map<String, CallbackHandler<String>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }
}
