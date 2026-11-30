package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.utils.HybridUtilities;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0002\u001b\u001cB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000f\u001a\u00020\tH\u0016J\u001c\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\n0\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ \u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\"\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECDetailPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "webMessageHandlers", "", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECDetailPlugin$EECDetailPluginListener;", "parser", "Lcom/google/gson/JsonParser;", "getId", "getWebMessageHandlers", "", "setListener", "", "navigateFinderDetail", "facilityId", "entityType", EnchantingExtrasConstants.DETAIL_FLOW_KEY, "runOnUIThread", "runnable", "Ljava/lang/Runnable;", "EECDetailPluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EECDetailPlugin extends Plugin implements WebMessageReceivable {

    @NotNull
    public static final String Id = "EECDetailPlugin";

    @Nullable
    private EECDetailPluginListener listener;

    @NotNull
    private final JsonParser parser;

    @NotNull
    private final Map<String, CallbackHandler<String>> webMessageHandlers;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECDetailPlugin$EECDetailPluginListener;", "", "navigateFinderDetail", "", "facilityId", "", "entityType", EnchantingExtrasConstants.DETAIL_FLOW_KEY, "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EECDetailPluginListener {
        void navigateFinderDetail(@NotNull String facilityId, @NotNull String entityType, @NotNull String detailFlow);
    }

    public EECDetailPlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        this.parser = new JsonParser();
        HashMap map = new HashMap();
        this.webMessageHandlers = map;
        map.put(HybridUtilities.KEY_NAME_DETAIL, new CallbackHandler<String>() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECDetailPlugin$callBackHandler$1
            public void onMessage(String commandName, String data) {
                try {
                    JsonObject jsonObject = this.this$0.parser.parse(data);
                    Intrinsics.checkNotNull(jsonObject, "null cannot be cast to non-null type com.google.gson.JsonObject");
                    JsonObject jsonObject2 = jsonObject;
                    String asString = jsonObject2.get("facilityId").getAsString();
                    String asString2 = jsonObject2.get("entityType").getAsString();
                    String asString3 = jsonObject2.get(EnchantingExtrasConstants.DETAIL_FLOW_KEY).getAsString();
                    EECDetailPlugin eECDetailPlugin = this.this$0;
                    Intrinsics.checkNotNull(asString);
                    Intrinsics.checkNotNull(asString2);
                    Intrinsics.checkNotNull(asString3);
                    eECDetailPlugin.navigateFinderDetail(asString, asString2, asString3);
                    LogInstrumentation.d("EECDetailPlugin", "callback working. CommandName: " + commandName + " , data: " + data);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateFinderDetail(final String facilityId, final String entityType, final String detailFlow) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.a
            @Override // java.lang.Runnable
            public final void run() {
                EECDetailPlugin.navigateFinderDetail$lambda$0(this.a, facilityId, entityType, detailFlow);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateFinderDetail$lambda$0(EECDetailPlugin eECDetailPlugin, String str, String str2, String str3) {
        EECDetailPluginListener eECDetailPluginListener = eECDetailPlugin.listener;
        Intrinsics.checkNotNull(eECDetailPluginListener);
        eECDetailPluginListener.navigateFinderDetail(str, str2, str3);
    }

    private final void runOnUIThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    @NotNull
    public String getId() {
        return "EECDetailPlugin";
    }

    @NotNull
    public Map<String, CallbackHandler<String>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void setListener(@Nullable EECDetailPluginListener listener) {
        this.listener = listener;
    }
}
