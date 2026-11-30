package com.disney.wdpro.general_ticket_sales_ui.plugins;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.general_ticket_sales_ui.ui.utils.HybridUtilities;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class AvailCalendarNavigationPlugin extends Plugin implements WebMessageReceivable {
    public static final String ID = "AvailCalendarNavigationPlugin";
    protected AvailCalendarNavigationPluginListener listener;
    private Map<String, CallbackHandler> webMessageHandlers;

    public interface AvailCalendarNavigationPluginListener {
        void navigateBack();
    }

    public AvailCalendarNavigationPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.webMessageHandlers = new HashMap();
        this.webMessageHandlers.put(HybridUtilities.KEY_NAME_DISMISS_BUTTON, new CallbackHandler<String>() { // from class: com.disney.wdpro.general_ticket_sales_ui.plugins.AvailCalendarNavigationPlugin.1
            public void onMessage(String str, String str2) {
                if (HybridUtilities.COMMAND_NAME_DISMISS_BUTTON.equals(str)) {
                    AvailCalendarNavigationPlugin.this.navigateBack();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$navigateBack$0() {
        this.listener.navigateBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void navigateBack() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.general_ticket_sales_ui.plugins.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$navigateBack$0();
            }
        });
    }

    private void runOnUIThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    public String getId() {
        return "AvailCalendarNavigationPlugin";
    }

    public Map<String, CallbackHandler> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public void setListener(AvailCalendarNavigationPluginListener availCalendarNavigationPluginListener) {
        this.listener = availCalendarNavigationPluginListener;
    }
}
