package com.wdpr.ee.ra.rahybrid.plugin.accesscontrol;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.wdpr.ee.ra.rahybrid.WhiteList;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AccessControlPlugin extends Plugin implements NavigationActionDecidable {
    private static final List<String> ALLOWED_ACCESS_SCHEMES = Arrays.asList("http", "https", "about");
    private static final String TAG = "AccessControlPlugin";
    private WhiteList accessWhiteList;
    private Activity activity;
    private WhiteList intentWhiteList;

    public AccessControlPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        if (pluginConfig.getConfig() != null) {
            Map<String, Object> config = pluginConfig.getConfig();
            if (config.get("access") != null) {
                ArrayList arrayList = (ArrayList) config.get("access");
                this.accessWhiteList = new WhiteList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        this.accessWhiteList.addWhiteListEntry((String) it.next());
                    } catch (Exception unused) {
                        RAHybridLog.e(TAG, "Unable to add pattern to whitelist");
                    }
                }
            }
            if (config.get("intent") != null) {
                ArrayList arrayList2 = (ArrayList) config.get("intent");
                this.intentWhiteList = new WhiteList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    try {
                        this.intentWhiteList.addWhiteListEntry((String) it2.next());
                    } catch (Exception unused2) {
                        RAHybridLog.e(TAG, "Unable to add pattern to whitelist");
                    }
                }
            }
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "AccessControlPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable
    public int decidePolicy(String str) {
        if (str == null) {
            return 0;
        }
        String scheme = Uri.parse(str).getScheme();
        if (scheme == null) {
            scheme = "https";
        }
        if (ALLOWED_ACCESS_SCHEMES.contains(scheme)) {
            WhiteList whiteList = this.accessWhiteList;
            return (whiteList == null || !whiteList.isUrlWhiteListed(str)) ? 0 : 1;
        }
        WhiteList whiteList2 = this.intentWhiteList;
        if (whiteList2 == null || whiteList2.isUrlWhiteListed(str)) {
            handleIntentRequireOpeningForURL(str);
        }
        return 0;
    }

    private void handleIntentRequireOpeningForURL(String str) {
        if (this.activity != null && !TextUtils.isEmpty(str)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (intent.resolveActivity(this.activity.getPackageManager()) != null) {
                this.activity.startActivity(intent);
                return;
            }
            RAHybridLog.e(TAG, "Cannot open intent: " + str);
            return;
        }
        RAHybridLog.e(TAG, "You didn't set activity, Please call setActivity(Activity) from your app");
    }
}
