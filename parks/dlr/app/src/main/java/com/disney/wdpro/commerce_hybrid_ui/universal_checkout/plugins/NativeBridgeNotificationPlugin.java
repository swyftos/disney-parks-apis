package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins;

import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0002\u0014\u0015B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000f\u001a\u00020\tH\u0016J\u001e\u0010\u0010\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\n\u0018\u00010\u0011H\u0016J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rR:\u0010\u0007\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\n0\bj\u0016\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/NativeBridgeNotificationPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "webMessageHandlers", "Ljava/util/HashMap;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "Lkotlin/collections/HashMap;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/NativeBridgeNotificationPlugin$NativeBridgeNotificationPluginListener;", "callBackHandler", "getId", "getWebMessageHandlers", "", "setListener", "", "NativeBridgeNotificationPluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NativeBridgeNotificationPlugin extends Plugin implements WebMessageReceivable {

    @NotNull
    public static final String Id = "nativeBridgeNotification";

    @Nullable
    private CallbackHandler<?> callBackHandler;

    @Nullable
    private NativeBridgeNotificationPluginListener listener;

    @NotNull
    private final HashMap<String, CallbackHandler<?>> webMessageHandlers;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/NativeBridgeNotificationPlugin$NativeBridgeNotificationPluginListener;", "", "setModalOpened", "", "isModalOpened", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface NativeBridgeNotificationPluginListener {
        void setModalOpened(boolean isModalOpened);
    }

    public NativeBridgeNotificationPlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        HashMap<String, CallbackHandler<?>> map = new HashMap<>();
        this.webMessageHandlers = map;
        CallbackHandler<String> callbackHandler = new CallbackHandler<String>() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.NativeBridgeNotificationPlugin$callBackHandler$1
            public void onMessage(String commandName, String data) {
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                if (Intrinsics.areEqual(commandName, HybridUtilities.COMMAND_NAME_WEB_MODAL_OPENED)) {
                    NativeBridgeNotificationPlugin.NativeBridgeNotificationPluginListener nativeBridgeNotificationPluginListener = this.this$0.listener;
                    if (nativeBridgeNotificationPluginListener != null) {
                        nativeBridgeNotificationPluginListener.setModalOpened(true);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(commandName, HybridUtilities.COMMAND_NAME_WEB_MODAL_CLOSED)) {
                    NativeBridgeNotificationPlugin.NativeBridgeNotificationPluginListener nativeBridgeNotificationPluginListener2 = this.this$0.listener;
                    if (nativeBridgeNotificationPluginListener2 != null) {
                        nativeBridgeNotificationPluginListener2.setModalOpened(false);
                        return;
                    }
                    return;
                }
                NativeBridgeNotificationPlugin.NativeBridgeNotificationPluginListener nativeBridgeNotificationPluginListener3 = this.this$0.listener;
                if (nativeBridgeNotificationPluginListener3 != null) {
                    nativeBridgeNotificationPluginListener3.setModalOpened(false);
                }
            }
        };
        this.callBackHandler = callbackHandler;
        map.put(HybridUtilities.KEY_NAME_WEB_MODAL_OPENED, callbackHandler);
        map.put(HybridUtilities.KEY_NAME_WEB_MODAL_CLOSED, this.callBackHandler);
    }

    @NotNull
    public String getId() {
        return "nativeBridgeNotification";
    }

    @Nullable
    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void setListener(@NotNull NativeBridgeNotificationPluginListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
