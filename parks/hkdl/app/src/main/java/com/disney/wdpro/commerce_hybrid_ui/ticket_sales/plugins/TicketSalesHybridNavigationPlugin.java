package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins;

import com.disney.hkdlreservation.analytics.AnalyticsConstants;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u001a$B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR$\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageSendable;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "getId", "()Ljava/lang/String;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "getWebMessageHandlers", "()Ljava/util/Map;", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "getMessageSender", "()Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "messageSender", "", "setMessageSender", "(Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;)V", "c", "()V", "d", "data", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "", "webMessageHandlers", "Ljava/util/Map;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin$b;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin$b;", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketSalesHybridNavigationPlugin extends Plugin implements WebMessageReceivable, WebMessageSendable {
    private b listener;
    private WebMessageSender messageSender;
    private final Map<String, CallbackHandler<?>> webMessageHandlers;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin$b;", "", "", "dismiss", "()V", "", "analyticsPageName", "P1", "(Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void P1(String analyticsPageName);

        void dismiss();
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin$c", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "", "commandName", "data", "", "onMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends CallbackHandler<String> {
        c() {
        }

        public void onMessage(String commandName, String data) {
            Intrinsics.checkNotNullParameter(commandName, "commandName");
            if (Intrinsics.areEqual(commandName, "TixSalesNavigationPlugin.dismissButton")) {
                b bVar = TicketSalesHybridNavigationPlugin.this.listener;
                Intrinsics.checkNotNull(bVar);
                bVar.dismiss();
            } else if (Intrinsics.areEqual(commandName, "TixSalesNavigationPlugin.triggerNavigationAnalytics")) {
                b bVar2 = TicketSalesHybridNavigationPlugin.this.listener;
                Intrinsics.checkNotNull(bVar2);
                bVar2.P1(TicketSalesHybridNavigationPlugin.this.b(data));
            }
        }
    }

    public TicketSalesHybridNavigationPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        HashMap map = new HashMap();
        this.webMessageHandlers = map;
        c cVar = new c();
        map.put("dismissButton", cVar);
        map.put("triggerNavigationAnalytics", cVar);
    }

    public final String b(String data) {
        try {
            return new JSONObject(data).get(AnalyticsConstants.tag.PAGE_NAME).toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public final void c() {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            Intrinsics.checkNotNull(webMessageSender);
            webMessageSender.send("callbackTixSales", new String[]{"{\"callbackType\": \"loginDidFail\"}"});
        }
    }

    public final void d() {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            Intrinsics.checkNotNull(webMessageSender);
            webMessageSender.send("callbackTixSales", new String[]{"{\"callbackType\": \"nativeBackButtonEvent\"}"});
        }
    }

    public String getId() {
        return "TixSalesNavigationPlugin";
    }

    public WebMessageSender getMessageSender() {
        return null;
    }

    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public void setMessageSender(WebMessageSender messageSender) {
        Intrinsics.checkNotNullParameter(messageSender, "messageSender");
        this.messageSender = messageSender;
    }
}
