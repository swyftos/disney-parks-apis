package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins;

import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.utils.HybridUtilities;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.WebMessageSender;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u001c2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u001b\u001cB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\n\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\tH\u0016J\u0006\u0010\u0017\u001a\u00020\u0014J\u0006\u0010\u0018\u001a\u00020\u0014J\u0010\u0010\u0019\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\fR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageSendable;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "messageSender", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "webMessageHandlers", "", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin$TicketSalesHybridNavigationPluginListener;", "getId", "getWebMessageHandlers", "", "setListener", "", "getMessageSender", "setMessageSender", "loginFailed", "sendWebBackWasPressed", "getPageName", "data", "TicketSalesHybridNavigationPluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketSalesHybridNavigationPlugin extends Plugin implements WebMessageReceivable, WebMessageSendable {

    @NotNull
    public static final String Id = "TixSalesNavigationPlugin";

    @Nullable
    private TicketSalesHybridNavigationPluginListener listener;

    @Nullable
    private WebMessageSender messageSender;

    @NotNull
    private final Map<String, CallbackHandler<?>> webMessageHandlers;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin$TicketSalesHybridNavigationPluginListener;", "", "navigateBack", "", "dismiss", "navigateToLogin", HybridUtilities.KEY_NAME_TRIGGER_NAVIGATION_ANALYTICS, "analyticsPageName", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TicketSalesHybridNavigationPluginListener {
        void dismiss();

        void navigateBack();

        void navigateToLogin();

        void triggerNavigationAnalytics(@Nullable String analyticsPageName);
    }

    public TicketSalesHybridNavigationPlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        HashMap map = new HashMap();
        this.webMessageHandlers = map;
        CallbackHandler<String> callbackHandler = new CallbackHandler<String>() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridNavigationPlugin$callBackHandler$1
            public void onMessage(String commandName, String data) {
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                if (Intrinsics.areEqual(commandName, HybridUtilities.COMMAND_NAME_TICKET_SALES_DISMISS_BUTTON)) {
                    TicketSalesHybridNavigationPlugin.TicketSalesHybridNavigationPluginListener ticketSalesHybridNavigationPluginListener = this.this$0.listener;
                    Intrinsics.checkNotNull(ticketSalesHybridNavigationPluginListener);
                    ticketSalesHybridNavigationPluginListener.dismiss();
                } else if (Intrinsics.areEqual(commandName, HybridUtilities.COMMAND_NAME_TICKET_SALES_TRIGGER_NAVIGATION_ANALYTICS)) {
                    TicketSalesHybridNavigationPlugin.TicketSalesHybridNavigationPluginListener ticketSalesHybridNavigationPluginListener2 = this.this$0.listener;
                    Intrinsics.checkNotNull(ticketSalesHybridNavigationPluginListener2);
                    ticketSalesHybridNavigationPluginListener2.triggerNavigationAnalytics(this.this$0.getPageName(data));
                }
            }
        };
        map.put("dismissButton", callbackHandler);
        map.put(HybridUtilities.KEY_NAME_TRIGGER_NAVIGATION_ANALYTICS, callbackHandler);
    }

    @NotNull
    public String getId() {
        return "TixSalesNavigationPlugin";
    }

    @Nullable
    public WebMessageSender getMessageSender() {
        return null;
    }

    @NotNull
    public final String getPageName(@Nullable String data) {
        try {
            return new JSONObject(data).get("pageName").toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    @NotNull
    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void loginFailed() {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            Intrinsics.checkNotNull(webMessageSender);
            webMessageSender.send(HybridUtilities.CALLBACK_TIX_SALES, new String[]{HybridUtilities.LOGIN_DID_FAIL});
        }
    }

    public final void sendWebBackWasPressed() {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            Intrinsics.checkNotNull(webMessageSender);
            webMessageSender.send(HybridUtilities.CALLBACK_TIX_SALES, new String[]{HybridUtilities.NATIVE_BACK_BUTTON_EVENT});
        }
    }

    public final void setListener(@Nullable TicketSalesHybridNavigationPluginListener listener) {
        this.listener = listener;
    }

    public void setMessageSender(@NotNull WebMessageSender messageSender) {
        Intrinsics.checkNotNullParameter(messageSender, "messageSender");
        this.messageSender = messageSender;
    }
}
