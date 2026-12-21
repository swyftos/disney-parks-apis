package com.onetrust.otpublishers.headless.cmp.consent;

import android.content.Context;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.c;
import com.onetrust.otpublishers.headless.Internal.Helper.d;
import com.onetrust.otpublishers.headless.Internal.Helper.l;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.cmp.h;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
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
    public final JSONObject j;
    public final SharedPreferences k;
    public final Lazy l;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.consent.a$a, reason: collision with other inner class name */
    public static final class C0064a extends Lambda implements Function0<com.onetrust.otpublishers.headless.cmp.a> {
        public final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0064a(Context context) {
            super(0);
            this.a = context;
        }

        public final Object invoke() {
            return new com.onetrust.otpublishers.headless.cmp.a(this.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:13:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:14:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:17:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:18:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:34:0x0129  */
    /* JADX WARN: Code duplicated, block: B:36:0x012d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0133  */
    /* JADX WARN: Code duplicated, block: B:40:0x0144  */
    /* JADX WARN: Code duplicated, block: B:41:0x0151  */
    public a(Context context) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        g gVar;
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
        this.j = new JSONObject();
        this.l = LazyKt.lazy(new C0064a(context));
        this.b = new JSONObject();
        this.c = new JSONObject();
        this.a = context;
        boolean z2 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = h.a;
        g gVar2 = null;
        if (z3) {
            if (d.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    gVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        this.k = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = h.a;
        if (z4) {
            if (d.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                } else {
                    aVar2 = null;
                }
            }
            z2 = true;
        } else {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar2 = new g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z2 = true;
            } else {
                aVar2 = null;
            }
        }
        if (h.a && z2) {
            sharedPreferences2 = aVar2;
        } else if (z2) {
            sharedPreferences2 = gVar2;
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
            this.i = new JSONObject(string5);
        }
        String string6 = sharedPreferences2.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", "");
        if (string6 != null && string6.length() != 0) {
            this.j = new JSONObject(string6);
        }
        String string7 = sharedPreferences2.getString("OT_CMP_ALWAYS_ACTIVE_SDKS", "");
        if (string7 != null && string7.length() != 0) {
            this.f = new JSONObject(string7);
        }
        String string8 = sharedPreferences2.getString("OT_CMP_NO_TOGGLE_SDKS", "");
        if (string8 == null || string8.length() == 0) {
            return;
        }
        this.g = new JSONObject(string8);
    }

    public final void a(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "groupId");
        if (this.d.has(str) && !this.j.has(str) && ((com.onetrust.otpublishers.headless.cmp.a) this.l.getValue()).a(str)) {
            this.b.put(str, z);
            OTLogger.a("OTCMP", "updateConsentStatus: " + z + " for " + str + " , " + this.b);
        }
    }

    public final void b(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "groupId");
        if (!this.e.has(str) || this.j.has(str) || !((com.onetrust.otpublishers.headless.cmp.a) this.l.getValue()).a(str) || this.e.optInt(str, -1) == -1) {
            return;
        }
        this.c.put(str, z);
        OTLogger.a("OTCMP", "updateLegIntStatus: " + z + " for " + str);
    }

    public final void c(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "sdkId");
        if (!this.i.has(str) || this.f.has(str) || this.g.has(str)) {
            return;
        }
        this.h.put(str, z);
        OTLogger.a("OTCMP", "updateSDKConsentStatus: " + z + " for " + str + " , " + this.h);
    }

    public final void a(JSONArray jSONArray, boolean z) {
        Intrinsics.checkNotNullParameter(jSONArray, "sdkIdObject");
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                c(jSONArray.get(i).toString(), z);
            }
            OTLogger.d("OTCMP", "Updated All SDK status for  - " + this.h);
        } catch (JSONException e) {
            OTLogger.c("OTCMP", "Error while updating all sdk status " + e.getMessage());
        }
    }

    public final int a(String str) {
        Intrinsics.checkNotNullParameter(str, "sdkId");
        if (this.h.has(str)) {
            return b.a(this.h.optBoolean(str));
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
        JSONArray jSONArrayB = new l(this.a).b(str);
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
                a(next, i, jSONObject, this.d);
                if (!this.j.has(next) || ((com.onetrust.otpublishers.headless.cmp.a) this.l.getValue()).a(next)) {
                    this.d.put(next, i);
                }
            }
            Iterator<String> itKeys2 = this.e.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                if (this.e.optInt(next2, -1) != -1 || ((com.onetrust.otpublishers.headless.cmp.a) this.l.getValue()).a(next2)) {
                    if (i == 1 || !z2) {
                        this.e.put(next2, i);
                    }
                }
            }
            Iterator<String> itKeys3 = this.i.keys();
            while (itKeys3.hasNext()) {
                String next3 = itKeys3.next();
                a(next3, i, jSONObject2, this.i);
                if (!this.f.has(next3) && !this.g.has(next3)) {
                    this.i.put(next3, i);
                }
            }
        } else {
            Iterator<String> itKeys4 = this.b.keys();
            while (itKeys4.hasNext()) {
                String next4 = itKeys4.next();
                boolean zOptBoolean = this.b.optBoolean(next4, false);
                a(next4, zOptBoolean ? 1 : 0, jSONObject, this.d);
                if (!this.j.has(next4) || ((com.onetrust.otpublishers.headless.cmp.a) this.l.getValue()).a(next4)) {
                    this.d.put(next4, zOptBoolean ? 1 : 0);
                }
            }
            Iterator<String> itKeys5 = this.c.keys();
            while (itKeys5.hasNext()) {
                String next5 = itKeys5.next();
                boolean zOptBoolean2 = this.c.optBoolean(next5, false);
                if (this.e.optInt(next5, -1) != -1 || ((com.onetrust.otpublishers.headless.cmp.a) this.l.getValue()).a(next5)) {
                    this.e.put(next5, zOptBoolean2 ? 1 : 0);
                }
            }
            Iterator<String> itKeys6 = this.h.keys();
            while (itKeys6.hasNext()) {
                String next6 = itKeys6.next();
                boolean zOptBoolean3 = this.h.optBoolean(next6, false);
                a(next6, i, jSONObject2, this.i);
                if (!this.f.has(next6) && !this.g.has(next6)) {
                    this.i.put(next6, zOptBoolean3 ? 1 : 0);
                }
            }
        }
        SharedPreferences sharedPreferences = this.k;
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (editorEdit != null) {
            JSONObject jSONObject3 = this.d;
            editorEdit.putString("OT_CMP_CONSENT_STATUS_MAP", jSONObject3 == null ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3));
            JSONObject jSONObject4 = this.e;
            editorEdit.putString("OT_CMP_LI_STATUS_MAP", jSONObject4 == null ? jSONObject4.toString() : JSONObjectInstrumentation.toString(jSONObject4));
            JSONObject jSONObject5 = this.i;
            editorEdit.putString("OT_CMP_SDK_IDS", jSONObject5 == null ? jSONObject5.toString() : JSONObjectInstrumentation.toString(jSONObject5));
            editorEdit.apply();
        }
        c cVar = new c(this.a);
        cVar.b(jSONObject);
        cVar.a(jSONObject2);
    }

    public final void a(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if ((i == 0 && (this.f.has(str) || this.j.has(str))) || this.g.has(str) || !((com.onetrust.otpublishers.headless.cmp.a) this.l.getValue()).a(str) || !jSONObject2.has(str) || jSONObject2.getInt(str) == i) {
            return;
        }
        jSONObject.put(str, i);
    }
}
