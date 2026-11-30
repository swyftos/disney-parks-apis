package com.disney.hkdlprofile.rahybrid;

import android.app.Activity;
import android.content.Intent;
import com.disney.hkdlprofile.constants.APIConstants;
import com.google.gson.JsonParser;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class HKDLHybridPlugin extends Plugin implements WebMessageReceivable {
    public static final String ID = "HKDLHybridPlugin";
    String TAG;
    public Activity myActivity;
    private Map<String, CallbackHandler> webMessageHandlers;

    public HKDLHybridPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.TAG = HKDLHybridPlugin.class.getSimpleName();
        HashMap map = new HashMap();
        this.webMessageHandlers = map;
        map.put(APIConstants.ServerResponseKey.SHOW_SHARE_SHEET, new CallbackHandler<String>() { // from class: com.disney.hkdlprofile.rahybrid.HKDLHybridPlugin.1
            public void onMessage(String str, String str2) {
                if (str2 == null || str2.isEmpty()) {
                    return;
                }
                String strReplaceAll = new JsonParser().parse(str2).getAsJsonObject().get("url").toString().replaceAll("\"", "");
                Intent intent = new Intent();
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", strReplaceAll);
                intent.setType("text/plain");
                HKDLHybridPlugin.this.myActivity.startActivity(Intent.createChooser(intent, null));
            }
        });
    }

    public String getId() {
        return ID;
    }

    public Map<String, CallbackHandler> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }
}
