package com.disney.hkdlreservation.plugin;

import androidx.lifecycle.u1;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdlreservation.activities.ReservationHybridWebViewActivity;
import com.disney.hkdlreservation.camera.ReservationQRCodeScanActivity;
import com.disney.hkdlreservation.common.HKDLBaseViewModel;
import com.disney.wdpro.support.activities.d;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.WebMessageSender;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ReservationHybridPlugin extends Plugin implements WebMessageReceivable, WebMessageSendable {
    public static final String ID = "ReservationHybridPlugin";
    private String REQUEST_MEDIA_DEVICES;
    private String SEND_PAGE_TITLE;
    String TAG;
    private WebMessageSender messageSender;
    public d myActivity;
    private HKDLBaseViewModel viewModel;
    private Map<String, CallbackHandler> webMessageHandlers;

    public ReservationHybridPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.TAG = ReservationHybridPlugin.class.getSimpleName();
        this.REQUEST_MEDIA_DEVICES = "requestMediaDevices";
        this.SEND_PAGE_TITLE = HKDLProfileConstants.APIConstants.ServerResponseKey.SEND_PAGE_TITLE_KEY;
        this.myActivity = this.myActivity;
        HashMap map = new HashMap();
        this.webMessageHandlers = map;
        map.put(this.SEND_PAGE_TITLE, new CallbackHandler<String>() { // from class: com.disney.hkdlreservation.plugin.ReservationHybridPlugin.1
            public void onMessage(String str, String str2) {
                LogInstrumentation.d(ReservationHybridPlugin.this.TAG, "webMessageHandlers: " + str + " : " + str2);
                try {
                    String string = new JSONObject(str2).getString("titleKey");
                    LogInstrumentation.d(ReservationHybridPlugin.this.TAG, "titleKey: " + string);
                    if (string == null || string == "null") {
                        return;
                    }
                    ReservationHybridPlugin.this.viewModel = new u1(ReservationHybridPlugin.this.myActivity).a(HKDLBaseViewModel.class);
                    ReservationHybridPlugin reservationHybridPlugin = ReservationHybridPlugin.this;
                    ((ReservationHybridWebViewActivity) reservationHybridPlugin.myActivity).setPageTitle(reservationHybridPlugin.viewModel.localize(string));
                } catch (JSONException e) {
                    LogInstrumentation.d("Error", e.toString());
                }
            }
        });
        this.webMessageHandlers.put(this.REQUEST_MEDIA_DEVICES, new CallbackHandler<String>() { // from class: com.disney.hkdlreservation.plugin.ReservationHybridPlugin.2
            public void onMessage(String str, String str2) {
                d dVar = ReservationHybridPlugin.this.myActivity;
                dVar.startActivityForResult(ReservationQRCodeScanActivity.createIntent(dVar), 1);
            }
        });
        ReservationHybridPluginExtensionKt.registerCreateCalendarCommand(this);
    }

    public String getId() {
        return ID;
    }

    public WebMessageSender getMessageSender() {
        return this.messageSender;
    }

    public Map<String, CallbackHandler> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public void sendMessage(String str, String str2) {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            webMessageSender.send(str, new String[]{str2});
        }
    }

    public void setMessageSender(WebMessageSender webMessageSender) {
        this.messageSender = webMessageSender;
    }
}
