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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u000f\u001a\u00020\u000bH\u0016J\u001a\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\nH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/plugin/ItineraryPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "config", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "listener", "Lcom/disney/wdpro/my_plans_ui/ui/activity/plugin/ItineraryPluginListener;", "webMessageHandlers", "", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "setListener", "", "getId", "getWebMessageHandlers", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItineraryPlugin extends Plugin implements WebMessageReceivable {

    @NotNull
    private static final String CLEAR_CACHE_COMMAND_NAME = "clearCache";

    @NotNull
    private static final String DISABLE_SPINNER_COMMAND_NAME = "disableSpinner";

    @NotNull
    private static final String ENABLE_SPINNER_COMMAND_NAME = "enableSpinner";

    @NotNull
    public static final String ID = "ItineraryPlugin";

    @NotNull
    private static final String UNLOCK_DOOR_COMMAND_MESSAGE = "deepLink";

    @NotNull
    private static final String UNLOCK_DOOR_COMMAND_NAME = "unlockDoor";

    @Nullable
    private ItineraryPluginListener listener;

    @NotNull
    private Map<String, CallbackHandler<String>> webMessageHandlers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItineraryPlugin(@NotNull PluginConfig pluginConfig) {
        super(pluginConfig);
        Intrinsics.checkNotNullParameter(pluginConfig, "config");
        this.webMessageHandlers = new LinkedHashMap();
        CallbackHandler<String> callbackHandler = new CallbackHandler<String>() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.plugin.ItineraryPlugin$handler$1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public void onMessage(String commandName, String data) {
                ItineraryPluginListener itineraryPluginListener;
                ItineraryPluginListener itineraryPluginListener2;
                ItineraryPluginListener itineraryPluginListener3;
                ItineraryPluginListener itineraryPluginListener4;
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                Intrinsics.checkNotNullParameter(data, "data");
                switch (commandName.hashCode()) {
                    case -2144038618:
                        if (commandName.equals("ItineraryPlugin.enableSpinner") && (itineraryPluginListener = this.this$0.listener) != null) {
                            itineraryPluginListener.enableSpinner();
                        }
                        break;
                    case -1662953214:
                        if (commandName.equals("ItineraryPlugin.unlockDoor")) {
                            Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.plugin.ItineraryPlugin$handler$1$onMessage$type$1
                            }.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                            Object objFromJson = GsonInstrumentation.fromJson(new Gson(), data, type);
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                            Object obj = ((Map) objFromJson).get("deepLink");
                            if (obj != null && (itineraryPluginListener2 = this.this$0.listener) != null) {
                                itineraryPluginListener2.unlockDoor(obj.toString());
                                break;
                            }
                        }
                        break;
                    case -1562307291:
                        if (commandName.equals("ItineraryPlugin.clearCache") && (itineraryPluginListener3 = this.this$0.listener) != null) {
                            itineraryPluginListener3.clearCache();
                        }
                        break;
                    case -805945855:
                        if (commandName.equals("ItineraryPlugin.disableSpinner") && (itineraryPluginListener4 = this.this$0.listener) != null) {
                            itineraryPluginListener4.disableSpinner();
                        }
                        break;
                }
            }
        };
        this.webMessageHandlers.put(CLEAR_CACHE_COMMAND_NAME, callbackHandler);
        this.webMessageHandlers.put(ENABLE_SPINNER_COMMAND_NAME, callbackHandler);
        this.webMessageHandlers.put(DISABLE_SPINNER_COMMAND_NAME, callbackHandler);
        this.webMessageHandlers.put(UNLOCK_DOOR_COMMAND_NAME, callbackHandler);
    }

    @NotNull
    public String getId() {
        return ID;
    }

    @NotNull
    public Map<String, CallbackHandler<String>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void setListener(@NotNull ItineraryPluginListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
