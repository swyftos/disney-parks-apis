package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class w {
    public SharedPreferences a;
    public com.onetrust.otpublishers.headless.Internal.Preferences.e b;
    public JSONObject c = new JSONObject();
    public Context d;

    public w(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        this.d = context;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.a = z ? fVar : sharedPreferences;
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.d);
    }

    public String a(String str) {
        String str2 = "";
        try {
            JSONObject jSONObject = new JSONObject(this.a.getString("OTT_INTERNAL_SDK_GROUP_MAP", ""));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject.get(next).toString().contains(str)) {
                    str2 = next;
                }
            }
            return str2;
        } catch (JSONException e) {
            OTLogger.a(6, "SdkListHelper", "Error while fetching groupId by sdkId : " + e.getMessage());
            return str2;
        }
    }

    public JSONArray b(String str) {
        String string = this.a.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has(str)) {
                    return new JSONArray(jSONObject.get(str).toString());
                }
            } catch (JSONException e) {
                OTLogger.a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e.getMessage());
            }
        }
        return jSONArray;
    }

    public void c(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
            try {
                a(this.c, jSONObject);
            } catch (JSONException e) {
                e = e;
                OTLogger.a(6, "SdkListHelper", "Error while Saving sdk status " + e.getMessage());
            }
        } catch (JSONException e2) {
            e = e2;
            jSONObject = null;
        }
        if (jSONObject != null) {
            this.a.edit().putString("OT_INTERNAL_SDK_STATUS_MAP", JSONObjectInstrumentation.toString(jSONObject)).apply();
        }
    }

    public int a(String str, boolean z) {
        String string = this.a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        OTLogger.a(4, "SdkListHelper", "SDK Status Object - " + string);
        try {
            JSONObject jSONObject = this.c;
            return (jSONObject == null || !jSONObject.has(str)) ? a(str, z, string) : this.c.getInt(str);
        } catch (JSONException e) {
            OTLogger.a(6, "SdkListHelper", "Error while getting sdk status " + e.getMessage());
            return -1;
        }
    }

    public boolean b(String str, boolean z) {
        JSONArray jSONArrayB = b(str);
        boolean z2 = false;
        for (int i = 0; i < jSONArrayB.length(); i++) {
            try {
                c(jSONArrayB.get(i).toString(), z);
                z2 = true;
            } catch (JSONException e) {
                OTLogger.a(6, "SdkListHelper", "Error while Updating consent of SDK " + e.getMessage());
            }
        }
        return z2;
    }

    public void c(String str, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject(this.a.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
            if (!jSONObject.has(str) || 2 == jSONObject.getInt(str)) {
                return;
            }
            this.c.put(str, z ? 1 : 0);
            OTLogger.a(4, "SdkListHelper", "Updated SDK status for  - " + str + " To " + this.c.get(str));
        } catch (JSONException e) {
            OTLogger.a(6, "SdkListHelper", "Error while updating sdk status " + e.getMessage());
        }
    }

    public final int a(String str, boolean z, String str2) {
        Integer numValueOf;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
            JSONObject jSONObject = new JSONObject(str2);
            if (!str2.contains(str)) {
                String strA = a(str);
                numValueOf = strA != null ? Integer.valueOf(this.b.a(strA)) : null;
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                OTLogger.a(4, "SdkListHelper", "Invalid SDK_ID passed - " + str);
                return -1;
            }
            if (jSONObject.getInt(str) == 2) {
                return z ? 2 : 1;
            }
            OTLogger.a(4, "SdkListHelper", "SDK_ID " + str + "  Status " + jSONObject.get(str));
            return jSONObject.getInt(str);
        }
        String strA2 = a(str);
        numValueOf = strA2 != null ? Integer.valueOf(this.b.a(strA2)) : null;
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            int i = jSONObject.getInt(next);
            if (jSONObject2.has(next)) {
                int i2 = jSONObject2.getInt(next);
                Context context = this.d;
                boolean z = false;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    fVar = null;
                }
                if (z) {
                    sharedPreferences = fVar;
                }
                String string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0");
                if (0 == (com.onetrust.otpublishers.headless.Internal.b.c(string) ? 0L : Long.parseLong(string))) {
                    jSONObject2.put(next, i);
                    Context context2 = this.d;
                    OTLogger.a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i);
                    Intent intent = new Intent(next);
                    intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i);
                    intent.setPackage(context2.getApplicationContext().getPackageName());
                    context2.sendBroadcast(intent);
                } else if (i2 != i) {
                    jSONObject2.put(next, i);
                    Context context3 = this.d;
                    OTLogger.a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i);
                    Intent intent2 = new Intent(next);
                    intent2.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i);
                    intent2.setPackage(context3.getApplicationContext().getPackageName());
                    context3.sendBroadcast(intent2);
                }
            }
        }
    }
}
