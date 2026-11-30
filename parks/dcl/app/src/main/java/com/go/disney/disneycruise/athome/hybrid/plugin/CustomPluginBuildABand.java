package com.go.disney.disneycruise.athome.hybrid.plugin;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomPluginBuildABand.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0016J,\u0010\u0015\u001a&\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000ej\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010`\u0011H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR2\u0010\r\u001a&\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000ej\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/athome/hybrid/plugin/CustomPluginBuildABand;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "handler", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/BabEventHandler;", "getHandler", "()Lcom/go/disney/disneycruise/athome/hybrid/plugin/BabEventHandler;", "setHandler", "(Lcom/go/disney/disneycruise/athome/hybrid/plugin/BabEventHandler;)V", "webMessageHandlers", "Ljava/util/HashMap;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "Lkotlin/collections/HashMap;", "registerHandlers", "", "getId", "getWebMessageHandlers", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomPluginBuildABand extends Plugin implements WebMessageReceivable {
    public static final String ID = "CustomPluginBuildABand";
    private BabEventHandler handler;
    private final HashMap<String, CallbackHandler<?>> webMessageHandlers;
    public static final int $stable = 8;

    public CustomPluginBuildABand(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.webMessageHandlers = new HashMap<>();
        registerHandlers();
    }

    public final BabEventHandler getHandler() {
        return this.handler;
    }

    public final void setHandler(BabEventHandler babEventHandler) {
        this.handler = babEventHandler;
    }

    private final void registerHandlers() {
        this.webMessageHandlers.put(WebConstants.SEND_COMPLETED_MB_TRANSACTION_MESSAGE, new CallbackHandler<String>() { // from class: com.go.disney.disneycruise.athome.hybrid.plugin.CustomPluginBuildABand.registerHandlers.1
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String commandName, String data) {
                BabEventHandler handler;
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                Intrinsics.checkNotNullParameter(data, "data");
                super.onMessage(commandName, data);
                if (CustomPluginBuildABand.this.getHandler() == null || (handler = CustomPluginBuildABand.this.getHandler()) == null) {
                    return;
                }
                handler.onCompletedMBTransactionMessage();
            }

            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onError(String commandName, Throwable cause) {
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                Intrinsics.checkNotNullParameter(cause, "cause");
                super.onError(commandName, cause);
            }
        });
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return ID;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public HashMap<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }
}
