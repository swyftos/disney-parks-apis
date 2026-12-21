package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.Intent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class c {
    public final Context a;

    public c(Context context) {
        this.a = context;
    }

    public final void a(JSONObject jSONObject) {
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                int i = jSONObject.getInt(next);
                if (2 == i) {
                    i = 1;
                }
                OTLogger.a("OTConsentChanges", 4, "Sending " + next + " broadcast, value = " + i);
                Intent intent = new Intent(next);
                intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i);
                intent.setPackage(this.a.getApplicationContext().getPackageName());
                this.a.sendBroadcast(intent);
            }
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("error in broadcasting SDK status. err = ");
            sb.append(e.getMessage());
            sb.append(" changedConsents = ");
            sb.append(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
            OTLogger.a("OTConsentChanges", 6, sb.toString());
        }
    }

    public final void b(JSONObject jSONObject) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                int i = jSONObject.getInt(next);
                OTLogger.a("OTConsentChanges", 4, "Sending " + next + " broadcast, value = " + i);
                Intent intent = new Intent(next);
                intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i);
                intent.setPackage(this.a.getApplicationContext().getPackageName());
                this.a.sendBroadcast(intent);
            }
        } catch (Exception e) {
            OTLogger.a("Error : ", 6, "Send Broadcasts Failed " + e);
        }
    }

    public final void a(String str) {
        if (!OTConsentInteractionType.BANNER_BACK.equalsIgnoreCase(str) && !OTConsentInteractionType.PC_CLOSE.equalsIgnoreCase(str) && !OTConsentInteractionType.UC_PC_CONFIRM.equalsIgnoreCase(str)) {
            OTLogger.a("OTConsentChanges", 4, "Sending OTConsentUpdated action broadcast. Interaction type = " + str);
            Intent intent = new Intent();
            intent.setAction(OTBroadcastServiceKeys.OT_CONSENT_UPDATED);
            intent.setPackage(this.a.getApplicationContext().getPackageName());
            this.a.sendBroadcast(intent);
            return;
        }
        b.a("Not sending OTConsentUpdated broadcast. Interaction type = ", 3, str, "OTConsentChanges");
    }
}
