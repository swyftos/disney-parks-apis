package com.onetrust.otpublishers.headless.Internal.Models;

import android.content.Context;
import android.content.pm.PackageManager;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    public JSONObject a = new JSONObject();
    public com.onetrust.otpublishers.headless.Internal.Preferences.d b;
    public Context c;

    public c(Context context) {
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
        this.c = context;
    }

    public void a(String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
            return;
        }
        this.a.put(str, str2);
    }

    public void a(JSONObject jSONObject, String str, String str2, String str3) {
        String str4;
        a("InteractionType", str);
        a("Country", str2);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str3)) {
            JSONObject jSONObject2 = new JSONObject(str3);
            if (jSONObject2.has("InteractionType") || jSONObject2.has("Country")) {
                jSONObject2.remove("InteractionType");
                jSONObject2.remove("Country");
            }
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    this.a.put(next, jSONObject2.get(next));
                } catch (JSONException e) {
                    OTLogger.a(6, "DsDataElementPayload", "Error on merging appendedCustomDSElements. Error msg = " + e.getMessage());
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        Context context = this.c;
        sb.append(context.getApplicationInfo().loadLabel(context.getPackageManager()).toString());
        sb.append("/");
        Context context2 = this.c;
        try {
            str4 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 1).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            OTLogger.a(6, "DsDataElementPayload", "Error on getting Application versionName. Error msg = " + e2.getMessage());
            str4 = "";
        }
        sb.append(str4);
        a("UserAgent", sb.toString() + " " + System.getProperty("http.agent"));
        jSONObject.put("dsDataElements", this.a);
        OTLogger.a(4, "DsDataElementPayload", "DS DataElement Object : " + jSONObject.getJSONObject("dsDataElements"));
    }
}
