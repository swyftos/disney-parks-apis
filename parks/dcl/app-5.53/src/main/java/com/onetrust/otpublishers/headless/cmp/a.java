package com.onetrust.otpublishers.headless.cmp;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.ProfileAgeRange;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
@SourceDebugExtension({"SMAP\nAgeGateRangeHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AgeGateRangeHandler.kt\ncom/onetrust/otpublishers/headless/cmp/AgeGateRangeHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1#2:152\n*E\n"})
public final class a {
    public final Context a;
    public final SharedPreferences b;

    /* JADX WARN: Code duplicated, block: B:11:0x0059  */
    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0063  */
    /* JADX WARN: Code duplicated, block: B:17:0x0074  */
    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    public a(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.b = sharedPreferences;
    }

    public final boolean a(ProfileAgeRange profileAgeRange) throws JSONException {
        ProfileAgeRange profileAgeRangeA = a();
        if (profileAgeRange == null) {
            if (profileAgeRangeA == null) {
                return false;
            }
            this.b.edit().remove("OT_AgeGate").apply();
            OTLogger.a("OTCMP", "AgeGate: cleared stored age range");
            return true;
        }
        if (profileAgeRangeA != null && Intrinsics.areEqual(profileAgeRangeA.upperBound, profileAgeRange.upperBound) && Intrinsics.areEqual(profileAgeRangeA.lowerBound, profileAgeRange.lowerBound)) {
            OTLogger.a("OTCMP", "AgeGate: stored age range unchanged (" + profileAgeRange + ")");
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        Integer num = profileAgeRange.upperBound;
        if (num != null) {
            jSONObject.put("upperBound", num.intValue());
        }
        Integer num2 = profileAgeRange.lowerBound;
        if (num2 != null) {
            jSONObject.put("lowerBound", num2.intValue());
        }
        jSONObject.put("lastUpdated", System.currentTimeMillis());
        this.b.edit().putString("OT_AgeGate", JSONObjectInstrumentation.toString(jSONObject)).apply();
        OTLogger.a("OTCMP", "AgeGate: stored new age range " + profileAgeRange);
        return true;
    }

    public final ProfileAgeRange a() {
        String string = this.b.getString("OT_AgeGate", null);
        if (string != null && string.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                boolean z = false;
                boolean z2 = jSONObject.has("upperBound") && !jSONObject.isNull("upperBound");
                if (jSONObject.has("lowerBound") && !jSONObject.isNull("lowerBound")) {
                    z = true;
                }
                if (!z2 && !z) {
                    return null;
                }
                return new ProfileAgeRange(z ? Integer.valueOf(jSONObject.getInt("lowerBound")) : null, z2 ? Integer.valueOf(jSONObject.getInt("upperBound")) : null);
            } catch (IllegalArgumentException e) {
                OTLogger.c("OTCMP", "AgeGate: invalid stored range: " + e.getMessage());
            } catch (JSONException e2) {
                OTLogger.c("OTCMP", "AgeGate: error parsing stored range: " + e2.getMessage());
            }
        }
        return null;
    }

    public final boolean a(String str) {
        ProfileAgeRange profileAgeRangeA;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONArray jSONArrayOptJSONArray;
        if (str == null || str.length() == 0 || (profileAgeRangeA = a()) == null) {
            return true;
        }
        JSONObject jSONObjectH = new b(this.a).h();
        if (jSONObjectH == null || (jSONObjectOptJSONObject2 = jSONObjectH.optJSONObject("ageGate")) == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("linkedCategories")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("list")) == null) {
            jSONObjectOptJSONObject = null;
            break;
        }
        int length = jSONArrayOptJSONArray.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                jSONObjectOptJSONObject = null;
                break;
            }
            jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("groupId", "");
                String strOptString2 = jSONObjectOptJSONObject.optString("CustomGroupId", "");
                if (StringsKt.equals(strOptString, str, true) || StringsKt.equals(strOptString2, str, true)) {
                    break;
                }
            }
            i++;
        }
        if (jSONObjectOptJSONObject == null) {
            return true;
        }
        Integer num = profileAgeRangeA.lowerBound;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = profileAgeRangeA.upperBound;
        int iIntValue2 = num2 != null ? num2.intValue() : Integer.MAX_VALUE;
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("ageGroups");
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject4 != null) {
                    int iOptInt = jSONObjectOptJSONObject4.has("lowerBound") ? jSONObjectOptJSONObject4.optInt("lowerBound", 0) : 0;
                    if (iIntValue <= (jSONObjectOptJSONObject4.has("upperBound") ? jSONObjectOptJSONObject4.optInt("upperBound", Reader.READ_DONE) : Integer.MAX_VALUE) && iIntValue2 >= iOptInt) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
