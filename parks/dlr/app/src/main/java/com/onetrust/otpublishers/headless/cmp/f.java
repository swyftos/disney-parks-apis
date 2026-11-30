package com.onetrust.otpublishers.headless.cmp;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Collection;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nOTCMPUIDataParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPUIDataParser.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPUIDataParserKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1042:1\n1747#2,3:1043\n*S KotlinDebug\n*F\n+ 1 OTCMPUIDataParser.kt\ncom/onetrust/otpublishers/headless/cmp/OTCMPUIDataParserKt\n*L\n1031#1:1043,3\n*E\n"})
public final class f {
    @NotNull
    public static final com.onetrust.otpublishers.headless.cmp.ui.datamodels.b a(@NotNull JSONObject jSONObject) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        boolean z2 = jSONObject.optInt("consentToggleStatus") == 2;
        boolean zOptBoolean = jSONObject.optBoolean("isIabPurpose");
        String strOptString = jSONObject.optString("descriptionLegal", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String str = strOptString.length() > 0 ? "legal" : "user_friendly";
        String strOptString2 = jSONObject.optString("groupId");
        boolean z3 = !com.onetrust.otpublishers.headless.Internal.a.c(jSONObject.optJSONArray("children"));
        boolean z4 = jSONObject.optInt("consentToggleStatus") > -1;
        boolean z5 = jSONObject.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) > -1;
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        if (com.onetrust.otpublishers.headless.Internal.a.c(jSONObject.optJSONArray("firstPartyCookies")) || !jSONObject.optBoolean("showSDKListLink")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
            if (jSONArrayOptJSONArray != null) {
                Collection collectionUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
                if (!(collectionUntil instanceof Collection) || !collectionUntil.isEmpty()) {
                    IntIterator it = collectionUntil.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(it.nextInt());
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                            if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONObject2.optJSONArray("firstPartyCookies")) && jSONObject2.optBoolean("showSDKListLink")) {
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
        String strOptString4 = jSONObject.optString(EADetailsManagerImpl.TYPE);
        boolean z6 = !com.onetrust.otpublishers.headless.Internal.a.c(jSONObject.optJSONArray("iabIllustrations"));
        boolean z7 = !com.onetrust.otpublishers.headless.Internal.a.c(jSONObject.optJSONArray("firstPartyCookies"));
        Intrinsics.checkNotNull(strOptString2);
        Intrinsics.checkNotNull(strOptString3);
        Intrinsics.checkNotNull(strOptString4);
        return new com.onetrust.otpublishers.headless.cmp.ui.datamodels.b(z2, str, z5, z4, z3, zOptBoolean, strOptString2, z, strOptString3, strOptString4, z6, z7);
    }
}
