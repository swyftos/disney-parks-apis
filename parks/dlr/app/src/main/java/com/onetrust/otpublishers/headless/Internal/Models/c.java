package com.onetrust.otpublishers.headless.Internal.Models;

import android.content.Context;
import android.content.pm.PackageManager;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class c {
    public final JSONObject a = new JSONObject();
    public final e b;
    public final Context c;

    public c(Context context) {
        this.b = new e(context, "OTT_DEFAULT_USER");
        this.c = context;
    }

    public final void a(String str, String str2, String str3, JSONObject jSONObject) {
        String str4;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            this.a.put("InteractionType", str);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            this.a.put("Country", str2);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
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
                    b0.a(e, new StringBuilder("Error on merging appendedCustomDSElements. Error msg = "), 6, "DsDataElementPayload");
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
            OTLogger.a("DsDataElementPayload", 6, "Error on getting Application versionName. Error msg = " + e2.getMessage());
            str4 = "";
        }
        sb.append(str4);
        String str5 = sb.toString() + EADetailsManagerImpl.NAME_SPACER + System.getProperty("http.agent");
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str5)) {
            this.a.put("UserAgent", str5);
        }
        jSONObject.put("dsDataElements", this.a);
        OTLogger.a("DsDataElementPayload", 4, "DS DataElement Object : " + jSONObject.getJSONObject("dsDataElements"));
    }
}
