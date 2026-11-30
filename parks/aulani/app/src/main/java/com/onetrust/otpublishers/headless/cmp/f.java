package com.onetrust.otpublishers.headless.cmp;

import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Collection;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class f {
    public static final com.onetrust.otpublishers.headless.cmp.ui.datamodels.b a(JSONObject jSONObject) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        boolean z2 = jSONObject.optInt("consentToggleStatus") == 2;
        boolean zOptBoolean = jSONObject.optBoolean("isIabPurpose");
        String strOptString = jSONObject.optString("descriptionLegal", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String str = strOptString.length() > 0 ? "legal" : "user_friendly";
        String strOptString2 = jSONObject.optString("groupId");
        boolean z3 = !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray("children"));
        boolean z4 = jSONObject.optInt("consentToggleStatus") > -1;
        boolean z5 = jSONObject.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) > -1;
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray("firstPartyCookies")) || !jSONObject.optBoolean("showSDKListLink")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
            if (jSONArrayOptJSONArray != null) {
                Collection collectionUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
                if (!(collectionUntil instanceof Collection) || !collectionUntil.isEmpty()) {
                    IntIterator it = collectionUntil.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(it.nextInt());
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.optJSONArray("firstPartyCookies")) && jSONObject2.optBoolean("showSDKListLink")) {
                                z = true;
                            }
                        }
                    }
                }
            }
            z = false;
        } else {
            z = true;
        }
        String strOptString3 = jSONObject.optString("purposeId");
        String strOptString4 = jSONObject.optString("type");
        boolean z6 = !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray("iabIllustrations"));
        boolean z7 = !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray("firstPartyCookies"));
        Intrinsics.checkNotNull(strOptString2);
        Intrinsics.checkNotNull(strOptString3);
        Intrinsics.checkNotNull(strOptString4);
        return new com.onetrust.otpublishers.headless.cmp.ui.datamodels.b(z2, str, z5, z4, z3, zOptBoolean, strOptString2, z, strOptString3, strOptString4, z6, z7);
    }
}
