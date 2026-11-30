package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins;

import android.os.Handler;
import android.os.Looper;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECDetailPlugin;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0002\"#B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00150\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECDetailPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "facilityId", "entityType", "detailFlow", "", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Runnable;", "runnable", "runOnUIThread", "(Ljava/lang/Runnable;)V", "getId", "()Ljava/lang/String;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "getWebMessageHandlers", "()Ljava/util/Map;", "", "webMessageHandlers", "Ljava/util/Map;", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECDetailPlugin$b;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECDetailPlugin$b;", "Lcom/google/gson/JsonParser;", "parser", "Lcom/google/gson/JsonParser;", "Companion", "b", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EECDetailPlugin extends Plugin implements WebMessageReceivable {
    private b listener;
    private final JsonParser parser;
    private final Map<String, CallbackHandler<String>> webMessageHandlers;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECDetailPlugin$b;", "", "", "facilityId", "entityType", "detailFlow", "", "i2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void i2(String facilityId, String entityType, String detailFlow);
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECDetailPlugin$c", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "", "commandName", "data", "", "onMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class c extends CallbackHandler<String> {
        c() {
        }

        public void onMessage(String commandName, String data) {
            try {
                JsonObject jsonObject = EECDetailPlugin.this.parser.parse(data);
                Intrinsics.checkNotNull(jsonObject, "null cannot be cast to non-null type com.google.gson.JsonObject");
                JsonObject jsonObject2 = jsonObject;
                String asString = jsonObject2.get("facilityId").getAsString();
                String asString2 = jsonObject2.get("entityType").getAsString();
                String asString3 = jsonObject2.get("detailFlow").getAsString();
                EECDetailPlugin eECDetailPlugin = EECDetailPlugin.this;
                Intrinsics.checkNotNull(asString);
                Intrinsics.checkNotNull(asString2);
                Intrinsics.checkNotNull(asString3);
                eECDetailPlugin.d(asString, asString2, asString3);
                LogInstrumentation.d("EECDetailPlugin", "callback working. CommandName: " + commandName + " , data: " + data);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public EECDetailPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.parser = new JsonParser();
        HashMap map = new HashMap();
        this.webMessageHandlers = map;
        map.put(UXProxyConstants.Telemetry.DETAIL_KEY, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(final String facilityId, final String entityType, final String detailFlow) {
        runOnUIThread(new Runnable() { // from class: rn.a
            @Override // java.lang.Runnable
            public final void run() {
                EECDetailPlugin.e(this.a, facilityId, entityType, detailFlow);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(EECDetailPlugin eECDetailPlugin, String str, String str2, String str3) {
        b bVar = eECDetailPlugin.listener;
        Intrinsics.checkNotNull(bVar);
        bVar.i2(str, str2, str3);
    }

    private final void runOnUIThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    public String getId() {
        return "EECDetailPlugin";
    }

    public Map<String, CallbackHandler<String>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }
}
