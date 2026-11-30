package com.onetrust.otpublishers.headless.cmp.consent;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.K;
import com.onetrust.otpublishers.headless.Internal.Helper.r;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.cmp.g;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public final Context a;
    public final JSONObject b;
    public final JSONObject c;
    public final JSONObject d;
    public final JSONObject e;
    public final JSONObject f;
    public final JSONObject g;
    public final JSONObject h;
    public final JSONObject i;
    public final SharedPreferences j;

    /* JADX WARN: Code duplicated, block: B:10:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:12:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:13:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:16:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:18:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:33:0x0118  */
    /* JADX WARN: Code duplicated, block: B:35:0x011c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0122  */
    /* JADX WARN: Code duplicated, block: B:39:0x0133  */
    /* JADX WARN: Code duplicated, block: B:41:0x0141  */
    public a(Context context) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        Intrinsics.checkNotNullParameter(context, "ctx");
        this.b = new JSONObject();
        this.c = new JSONObject();
        this.d = new JSONObject();
        this.e = new JSONObject();
        this.f = new JSONObject();
        this.g = new JSONObject();
        this.h = new JSONObject();
        this.i = new JSONObject();
        this.b = new JSONObject();
        this.c = new JSONObject();
        this.a = context;
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = g.a;
        h hVar2 = null;
        if (z3) {
            if (C0158h.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            z = true;
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        this.j = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = g.a;
        if (z4) {
            if (C0158h.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (g.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                } else {
                    aVar2 = null;
                }
            }
            z2 = true;
        } else {
            if (g.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar2 = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z2 = true;
            } else {
                aVar2 = null;
            }
        }
        if (g.a && z2) {
            sharedPreferences2 = aVar2;
        } else if (z2) {
            sharedPreferences2 = hVar2;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
        String string3 = sharedPreferences2.getString("OT_CMP_CONSENT_STATUS_MAP", "");
        if (string3 != null && string3.length() != 0) {
            this.d = new JSONObject(string3);
        }
        String string4 = sharedPreferences2.getString("OT_CMP_LI_STATUS_MAP", "");
        if (string4 != null && string4.length() != 0) {
            this.e = new JSONObject(string4);
        }
        String string5 = sharedPreferences2.getString("OT_CMP_SDK_IDS", "");
        if (string5 != null && string5.length() != 0) {
            this.h = new JSONObject(string5);
        }
        String string6 = sharedPreferences2.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", "");
        if (string6 != null && string6.length() != 0) {
            this.i = new JSONObject(string6);
        }
        String string7 = sharedPreferences2.getString("OT_CMP_ALWAYS_ACTIVE_SDKS", "");
        if (string7 == null || string7.length() == 0) {
            return;
        }
        this.f = new JSONObject(string7);
    }

    public final void a(String str, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "groupId");
        if (!this.d.has(str) || this.i.has(str)) {
            return;
        }
        this.b.put(str, z);
        OTLogger.a("OTCMP", "updateConsentStatus: " + z + " for " + str + " , " + this.b);
    }

    public final void b(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "groupId");
        if (!this.e.has(str) || this.i.has(str) || this.e.optInt(str, -1) == -1) {
            return;
        }
        this.c.put(str, z);
        OTLogger.a("OTCMP", "updateLegIntStatus: " + z + " for " + str);
    }

    public final void c(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "sdkId");
        if (!this.h.has(str) || this.f.has(str)) {
            return;
        }
        this.g.put(str, z);
        OTLogger.a("OTCMP", "updateSDKConsentStatus: " + z + " for " + str + " , " + this.g);
    }

    public final void a(JSONArray jSONArray, boolean z) {
        Intrinsics.checkNotNullParameter(jSONArray, "sdkIdObject");
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                c(jSONArray.get(i).toString(), z);
            }
            OTLogger.d("OTCMP", "Updated All SDK status for  - " + this.g);
        } catch (JSONException e) {
            OTLogger.c("OTCMP", "Error while updating all sdk status " + e.getMessage());
        }
    }

    public final int a(String str) {
        Intrinsics.checkNotNullParameter(str, "sdkId");
        if (this.g.has(str)) {
            return b.a(this.g.optBoolean(str));
        }
        String string = new e(this.a, ".OT_CMP_DEFAULT_USER").b().getString("OT_CMP_SDK_IDS", "");
        JSONObject jSONObject = new JSONObject();
        if (string != null && string.length() != 0) {
            jSONObject = new JSONObject(string);
        }
        OTLogger.d("OneTrust", "SDK Status Object - " + jSONObject);
        if (jSONObject.has(str)) {
            return b.a(jSONObject.getInt(str));
        }
        return -1;
    }

    public final void a(JSONArray jSONArray, boolean z, boolean z2, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        Intrinsics.checkNotNullParameter(jSONArray, "subGroups");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "sdk");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            boolean z3 = jSONObject.optInt("consentToggleStatus") != 2 && jSONObject.optInt("consentStatus") > -1;
            String string = jSONObject.getString("groupId");
            if (z2) {
                if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(string) >= 0) {
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(string, z);
                }
            } else if (z3) {
                oTPublishersHeadlessSDK.updatePurposeConsent(string, z);
                Intrinsics.checkNotNull(string);
                a(oTPublishersHeadlessSDK, string, z);
            }
        }
    }

    public final void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "groupId");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "sdk");
        JSONArray jSONArrayB = new K(this.a).b(str);
        OTLogger.d("OneTrust", "SDKs of group : " + str + " is " + jSONArrayB);
        int length = jSONArrayB.length();
        for (int i = 0; i < length; i++) {
            try {
                oTPublishersHeadlessSDK.updateSDKConsentStatus(jSONArrayB.get(i).toString(), z);
            } catch (JSONException e) {
                OTLogger.c("OneTrust", "Error in setting group sdk status " + e.getMessage());
            }
        }
    }

    public final void a(int i, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            Iterator<String> itKeys = this.d.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                a(i, next, jSONObject, this.d);
                if (!this.i.has(next)) {
                    this.d.put(next, i);
                }
            }
            Iterator<String> itKeys2 = this.e.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                if (this.e.optInt(next2, -1) != -1 && (i == 1 || !z2)) {
                    this.e.put(next2, i);
                }
            }
            Iterator<String> itKeys3 = this.h.keys();
            while (itKeys3.hasNext()) {
                String next3 = itKeys3.next();
                a(i, next3, jSONObject2, this.h);
                if (!this.f.has(next3)) {
                    this.h.put(next3, i);
                }
            }
        } else {
            Iterator<String> itKeys4 = this.b.keys();
            while (itKeys4.hasNext()) {
                String next4 = itKeys4.next();
                boolean zOptBoolean = this.b.optBoolean(next4, false);
                a(zOptBoolean ? 1 : 0, next4, jSONObject, this.d);
                if (!this.i.has(next4)) {
                    this.d.put(next4, zOptBoolean ? 1 : 0);
                }
            }
            Iterator<String> itKeys5 = this.c.keys();
            while (itKeys5.hasNext()) {
                String next5 = itKeys5.next();
                boolean zOptBoolean2 = this.c.optBoolean(next5, false);
                if (this.e.optInt(next5, -1) != -1) {
                    this.e.put(next5, zOptBoolean2 ? 1 : 0);
                }
            }
            Iterator<String> itKeys6 = this.g.keys();
            while (itKeys6.hasNext()) {
                String next6 = itKeys6.next();
                boolean zOptBoolean3 = this.g.optBoolean(next6, false);
                a(i, next6, jSONObject2, this.h);
                if (!this.f.has(next6)) {
                    this.h.put(next6, zOptBoolean3 ? 1 : 0);
                }
            }
        }
        SharedPreferences sharedPreferences = this.j;
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (editorEdit != null) {
            JSONObject jSONObject3 = this.d;
            editorEdit.putString("OT_CMP_CONSENT_STATUS_MAP", !(jSONObject3 instanceof JSONObject) ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3));
            JSONObject jSONObject4 = this.e;
            editorEdit.putString("OT_CMP_LI_STATUS_MAP", !(jSONObject4 instanceof JSONObject) ? jSONObject4.toString() : JSONObjectInstrumentation.toString(jSONObject4));
            JSONObject jSONObject5 = this.h;
            editorEdit.putString("OT_CMP_SDK_IDS", !(jSONObject5 instanceof JSONObject) ? jSONObject5.toString() : JSONObjectInstrumentation.toString(jSONObject5));
            editorEdit.apply();
        }
        r rVar = new r(this.a);
        rVar.c(jSONObject);
        rVar.a(jSONObject2);
    }

    public final void a(int i, String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if ((i == 0 && (this.f.has(str) || this.i.has(str))) || !jSONObject2.has(str) || jSONObject2.getInt(str) == i) {
            return;
        }
        jSONObject.put(str, i);
    }
}
