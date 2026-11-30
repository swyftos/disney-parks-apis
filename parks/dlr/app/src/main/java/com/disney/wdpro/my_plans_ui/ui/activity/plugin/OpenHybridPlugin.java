package com.disney.wdpro.my_plans_ui.ui.activity.plugin;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u000f\u001a\u00020\u000bH\u0016J\u001a\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\nH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/plugin/OpenHybridPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "config", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "listener", "Lcom/disney/wdpro/my_plans_ui/ui/activity/plugin/OpenHybridPluginListener;", "webMessageHandlers", "", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "setListener", "", "getId", "getWebMessageHandlers", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OpenHybridPlugin extends Plugin implements WebMessageReceivable {

    @NotNull
    private static final String CHARGE_TO_ROOM_COMMAND_NAME = "chargeToRoom";

    @NotNull
    private static final String CLAIMING_COMMAND_NAME = "claiming";

    @NotNull
    private static final String DEEP_LINK_COMMAND_MESSAGE = "deepLink";

    @NotNull
    public static final String ID = "OpenHybridPlugin";

    @NotNull
    private static final String OLCI_COMMAND_NAME = "olci";

    @NotNull
    private static final String OLCO_COMMAND_NAME = "olco";

    @NotNull
    private static final String VIEW_DETAILS_COMMAND_NAME = "details";

    @Nullable
    private OpenHybridPluginListener listener;

    @NotNull
    private Map<String, CallbackHandler<String>> webMessageHandlers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenHybridPlugin(@NotNull PluginConfig pluginConfig) {
        super(pluginConfig);
        Intrinsics.checkNotNullParameter(pluginConfig, "config");
        this.webMessageHandlers = new LinkedHashMap();
        CallbackHandler<String> callbackHandler = new CallbackHandler<String>() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.plugin.OpenHybridPlugin$handler$1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public void onMessage(String commandName, String data) {
                Object obj;
                OpenHybridPluginListener openHybridPluginListener;
                Object obj2;
                OpenHybridPluginListener openHybridPluginListener2;
                Object obj3;
                OpenHybridPluginListener openHybridPluginListener3;
                Object obj4;
                OpenHybridPluginListener openHybridPluginListener4;
                Object obj5;
                OpenHybridPluginListener openHybridPluginListener5;
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                Intrinsics.checkNotNullParameter(data, "data");
                Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.plugin.OpenHybridPlugin$handler$1$onMessage$type$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                Object objFromJson = GsonInstrumentation.fromJson(new Gson(), data, type);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                Map map = (Map) objFromJson;
                switch (commandName.hashCode()) {
                    case -2001117192:
                        if (commandName.equals("OpenHybridPlugin.olci") && (obj = map.get("deepLink")) != null && (openHybridPluginListener = this.this$0.listener) != null) {
                            openHybridPluginListener.olciCta(obj.toString());
                        }
                        break;
                    case -2001117186:
                        if (commandName.equals("OpenHybridPlugin.olco") && (obj2 = map.get("deepLink")) != null && (openHybridPluginListener2 = this.this$0.listener) != null) {
                            openHybridPluginListener2.olcoCta(obj2.toString());
                        }
                        break;
                    case -1523775041:
                        if (commandName.equals("OpenHybridPlugin.chargeToRoom") && (obj3 = map.get("deepLink")) != null && (openHybridPluginListener3 = this.this$0.listener) != null) {
                            openHybridPluginListener3.chargeToRoomCta(obj3.toString());
                        }
                        break;
                    case -355205989:
                        if (commandName.equals("OpenHybridPlugin.claiming") && (obj4 = map.get("deepLink")) != null && (openHybridPluginListener4 = this.this$0.listener) != null) {
                            openHybridPluginListener4.claimingCta(obj4.toString());
                        }
                        break;
                    case 1801324845:
                        if (commandName.equals("OpenHybridPlugin.details") && (obj5 = map.get("deepLink")) != null && (openHybridPluginListener5 = this.this$0.listener) != null) {
                            openHybridPluginListener5.viewDetailsCta(obj5.toString());
                        }
                        break;
                }
            }
        };
        this.webMessageHandlers.put(OLCI_COMMAND_NAME, callbackHandler);
        this.webMessageHandlers.put(OLCO_COMMAND_NAME, callbackHandler);
        this.webMessageHandlers.put(CHARGE_TO_ROOM_COMMAND_NAME, callbackHandler);
        this.webMessageHandlers.put(CLAIMING_COMMAND_NAME, callbackHandler);
        this.webMessageHandlers.put(VIEW_DETAILS_COMMAND_NAME, callbackHandler);
    }

    @NotNull
    public String getId() {
        return ID;
    }

    @NotNull
    public Map<String, CallbackHandler<String>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void setListener(@NotNull OpenHybridPluginListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
