package com.onetrust.otpublishers.headless.cmp.consent;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.l;
import com.onetrust.otpublishers.headless.Internal.Helper.l0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Instrumented
public final class a {

    @NotNull
    public final Context a;

    @NotNull
    public final JSONObject b;

    @NotNull
    public final JSONObject c;

    @NotNull
    public final JSONObject d;

    @NotNull
    public final JSONObject e;

    @NotNull
    public final JSONObject f;

    @NotNull
    public final JSONObject g;

    @NotNull
    public final JSONObject h;

    @NotNull
    public final JSONObject i;

    @Nullable
    public final SharedPreferences j;

    /* JADX WARN: Code duplicated, block: B:11:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:13:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:14:0x00af  */
    /* JADX WARN: Code duplicated, block: B:17:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:18:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:34:0x0117  */
    /* JADX WARN: Code duplicated, block: B:36:0x011b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0121  */
    /* JADX WARN: Code duplicated, block: B:40:0x0132  */
    /* JADX WARN: Code duplicated, block: B:41:0x013f  */
    public a(@NotNull Context context) {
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
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        h hVar2 = null;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        this.j = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z4) {
            if (a0.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                } else {
                    aVar2 = null;
                }
            }
            z2 = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar2 = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z2 = true;
            } else {
                aVar2 = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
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

    public final int a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "sdkId");
        if (this.g.has(str)) {
            return b.b(this.g.optBoolean(str));
        }
        String string = new e(this.a, ".OT_CMP_DEFAULT_USER").b().getString("OT_CMP_SDK_IDS", "");
        JSONObject jSONObject = new JSONObject();
        if (string != null && string.length() != 0) {
            jSONObject = new JSONObject(string);
        }
        OTLogger.h("OneTrust", "SDK Status Object - " + jSONObject);
        if (jSONObject.has(str)) {
            return b.a(jSONObject.getInt(str));
        }
        return -1;
    }

    public final void b(int i, boolean z) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (z) {
            Iterator<String> itKeys = this.b.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                boolean zOptBoolean = this.b.optBoolean(next, false);
                JSONObject jSONObject3 = this.d;
                if (jSONObject3.has(next) && jSONObject3.getInt(next) != zOptBoolean) {
                    jSONObject.put(next, zOptBoolean ? 1 : 0);
                }
                this.d.put(next, zOptBoolean ? 1 : 0);
            }
            Iterator<String> itKeys2 = this.c.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                this.e.put(next2, this.c.optBoolean(next2, false) ? 1 : 0);
            }
            Iterator<String> itKeys3 = this.g.keys();
            while (itKeys3.hasNext()) {
                String next3 = itKeys3.next();
                boolean zOptBoolean2 = this.g.optBoolean(next3, false);
                JSONObject jSONObject4 = this.h;
                if (jSONObject4.has(next3) && jSONObject4.getInt(next3) != i) {
                    jSONObject2.put(next3, i);
                }
                this.h.put(next3, zOptBoolean2 ? 1 : 0);
            }
        } else {
            Iterator<String> itKeys4 = this.d.keys();
            while (itKeys4.hasNext()) {
                String next4 = itKeys4.next();
                JSONObject jSONObject5 = this.d;
                if (jSONObject5.has(next4) && jSONObject5.getInt(next4) != i) {
                    jSONObject.put(next4, i);
                }
                this.d.put(next4, i);
            }
            Iterator<String> itKeys5 = this.e.keys();
            while (itKeys5.hasNext()) {
                this.e.put(itKeys5.next(), i);
            }
            Iterator<String> itKeys6 = this.h.keys();
            while (itKeys6.hasNext()) {
                String next5 = itKeys6.next();
                JSONObject jSONObject6 = this.h;
                if (jSONObject6.has(next5) && jSONObject6.getInt(next5) != i) {
                    jSONObject2.put(next5, i);
                }
                this.h.put(next5, i);
            }
        }
        SharedPreferences sharedPreferences = this.j;
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (editorEdit != null) {
            JSONObject jSONObject7 = this.d;
            editorEdit.putString("OT_CMP_CONSENT_STATUS_MAP", jSONObject7 == null ? jSONObject7.toString() : JSONObjectInstrumentation.toString(jSONObject7));
            JSONObject jSONObject8 = this.e;
            editorEdit.putString("OT_CMP_LI_STATUS_MAP", jSONObject8 == null ? jSONObject8.toString() : JSONObjectInstrumentation.toString(jSONObject8));
            JSONObject jSONObject9 = this.h;
            editorEdit.putString("OT_CMP_SDK_IDS", jSONObject9 == null ? jSONObject9.toString() : JSONObjectInstrumentation.toString(jSONObject9));
            editorEdit.apply();
        }
        l0 l0Var = new l0(this.a);
        l0Var.f(jSONObject);
        l0Var.d(jSONObject2);
    }

    public final void c(@NotNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "groupId");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "sdk");
        JSONArray jSONArrayH = new l(this.a).h(str);
        OTLogger.h("OneTrust", "SDKs of group : " + str + " is " + jSONArrayH);
        int length = jSONArrayH.length();
        for (int i = 0; i < length; i++) {
            try {
                oTPublishersHeadlessSDK.updateSDKConsentStatus(jSONArrayH.get(i).toString(), z);
            } catch (JSONException e) {
                OTLogger.g("OneTrust", "Error in setting group sdk status " + e.getMessage());
            }
        }
    }

    public final void d(@NotNull String str, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "groupId");
        if (!this.d.has(str) || this.i.has(str)) {
            return;
        }
        this.b.put(str, z);
        OTLogger.c("OTCMP", "updateConsentStatus: " + z + " for " + str + " , " + this.b);
    }

    public final void e(@NotNull JSONArray jSONArray, boolean z) {
        Intrinsics.checkNotNullParameter(jSONArray, "sdkIdObject");
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                h(jSONArray.get(i).toString(), z);
            }
            OTLogger.h("OTCMP", "Updated All SDK status for  - " + this.g);
        } catch (JSONException e) {
            OTLogger.g("OTCMP", "Error while updating all sdk status " + e.getMessage());
        }
    }

    public final void f(@NotNull JSONArray jSONArray, boolean z, boolean z2, @NotNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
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
                c(oTPublishersHeadlessSDK, string, z);
            }
        }
    }

    public final void g(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "groupId");
        if (!this.e.has(str) || this.i.has(str)) {
            return;
        }
        this.c.put(str, z);
        OTLogger.c("OTCMP", "updateLegIntStatus: " + z + " for " + str);
    }

    public final void h(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "sdkId");
        if (!this.h.has(str) || this.f.has(str)) {
            return;
        }
        this.g.put(str, z);
        OTLogger.c("OTCMP", "updateSDKConsentStatus: " + z + " for " + str + " , " + this.g);
    }
}
