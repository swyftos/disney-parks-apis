package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins;

import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0002\u0011\u001bB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R@\u0010\u0015\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b0\u0013j\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u001c\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/NativeBridgeNotificationPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "getId", "()Ljava/lang/String;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "getWebMessageHandlers", "()Ljava/util/Map;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/NativeBridgeNotificationPlugin$b;", "listener", "", "b", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/NativeBridgeNotificationPlugin$b;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "webMessageHandlers", "Ljava/util/HashMap;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/NativeBridgeNotificationPlugin$b;", "callBackHandler", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NativeBridgeNotificationPlugin extends Plugin implements WebMessageReceivable {
    private CallbackHandler<?> callBackHandler;
    private b listener;
    private final HashMap<String, CallbackHandler<?>> webMessageHandlers;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/NativeBridgeNotificationPlugin$b;", "", "", "isModalOpened", "", "i", "(Z)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void i(boolean isModalOpened);
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/NativeBridgeNotificationPlugin$c", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "", "commandName", "data", "", "onMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends CallbackHandler<String> {
        c() {
        }

        public void onMessage(String commandName, String data) {
            Intrinsics.checkNotNullParameter(commandName, "commandName");
            if (Intrinsics.areEqual(commandName, "nativeBridgeNotification.webModalOpened")) {
                b bVar = NativeBridgeNotificationPlugin.this.listener;
                if (bVar != null) {
                    bVar.i(true);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(commandName, "nativeBridgeNotification.webModalClosed")) {
                b bVar2 = NativeBridgeNotificationPlugin.this.listener;
                if (bVar2 != null) {
                    bVar2.i(false);
                    return;
                }
                return;
            }
            b bVar3 = NativeBridgeNotificationPlugin.this.listener;
            if (bVar3 != null) {
                bVar3.i(false);
            }
        }
    }

    public NativeBridgeNotificationPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        HashMap<String, CallbackHandler<?>> map = new HashMap<>();
        this.webMessageHandlers = map;
        c cVar = new c();
        this.callBackHandler = cVar;
        map.put("webModalOpened", cVar);
        map.put("webModalClosed", this.callBackHandler);
    }

    public final void b(b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public String getId() {
        return "nativeBridgeNotification";
    }

    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }
}
