package com.disney.wdpro.my_plans_ui.ui.activity.plugin;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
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

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u000f\u001a\u00020\u000bH\u0016J\u001a\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\nH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/plugin/NavTitlePlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "config", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "pluginListener", "Lcom/disney/wdpro/my_plans_ui/ui/activity/plugin/NavTitlePluginListener;", "webMessageHandlers", "", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "setListener", "", "getId", "getWebMessageHandlers", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NavTitlePlugin extends Plugin implements WebMessageReceivable {

    @NotNull
    public static final String ID = "NavTitlePlugin";

    @NotNull
    private static final String SET_TITLE_COMMAND_MESSAGE = "title";

    @NotNull
    private static final String SET_TITLE_COMMAND_NAME = "setTitle";

    @Nullable
    private NavTitlePluginListener pluginListener;

    @NotNull
    private Map<String, CallbackHandler<String>> webMessageHandlers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavTitlePlugin(@NotNull PluginConfig pluginConfig) {
        super(pluginConfig);
        Intrinsics.checkNotNullParameter(pluginConfig, "config");
        this.webMessageHandlers = new LinkedHashMap();
        this.webMessageHandlers.put(SET_TITLE_COMMAND_NAME, new CallbackHandler<String>() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.plugin.NavTitlePlugin$handler$1
            public void onMessage(String commandName, String data) {
                NavTitlePluginListener navTitlePluginListener;
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                Intrinsics.checkNotNullParameter(data, "data");
                if (Intrinsics.areEqual(commandName, "NavTitlePlugin.setTitle")) {
                    Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.plugin.NavTitlePlugin$handler$1$onMessage$type$1
                    }.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    Object objFromJson = GsonInstrumentation.fromJson(new Gson(), data, type);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    Object obj = ((Map) objFromJson).get(ItineraryHybridActivity.TITlE_PARAM);
                    if (obj == null || (navTitlePluginListener = this.this$0.pluginListener) == null) {
                        return;
                    }
                    navTitlePluginListener.updateTitle(obj.toString());
                }
            }
        });
    }

    @NotNull
    public String getId() {
        return ID;
    }

    @NotNull
    public Map<String, CallbackHandler<String>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void setListener(@NotNull NavTitlePluginListener pluginListener) {
        Intrinsics.checkNotNullParameter(pluginListener, "pluginListener");
        this.pluginListener = pluginListener;
    }
}
