package com.onetrust.otpublishers.headless.cmp.ui.datamodels;

import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class m {
    public static ArrayList a(JSONObject jSONObject, boolean z, String str, int i) throws JSONException {
        l lVar;
        int i2;
        char c;
        n nVar;
        int i3;
        n nVar2;
        int i4 = 0;
        boolean z2 = (i & 1) != 0 ? false : z;
        String str2 = (i & 2) != 0 ? OTVendorUtils.CONSENT_TYPE : str;
        Intrinsics.checkNotNullParameter(str2, "consentKey");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames != null) {
            int length = jSONArrayNames.length();
            while (i4 < length) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONArrayNames.get(i4).toString());
                if (z2) {
                    Intrinsics.checkNotNull(jSONObject2);
                    String string = jSONArrayNames.get(i4).toString();
                    Intrinsics.checkNotNullParameter("Name", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("name", "cmpKeyName");
                    String strA = com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(jSONObject2, com.onetrust.otpublishers.headless.cmp.h.a ? "name" : "Name", "");
                    n.a aVar = n.a;
                    Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("toggleStatus", "cmpKeyName");
                    String str3 = com.onetrust.otpublishers.headless.cmp.h.a ? "toggleStatus" : OTVendorUtils.CONSENT_TYPE;
                    Intrinsics.checkNotNullParameter(jSONObject2, "<this>");
                    Intrinsics.checkNotNullParameter(str3, "key");
                    try {
                        i3 = jSONObject2.getInt(str3);
                    } catch (Exception unused) {
                        i3 = -1;
                    }
                    aVar.getClass();
                    if (i3 == 0) {
                        nVar2 = n.Deny;
                    } else if (i3 != 1) {
                        nVar2 = i3 != 2 ? n.NoToggle : n.AlwaysActive;
                    } else {
                        nVar2 = n.Grant;
                    }
                    lVar = new l(string, strA, nVar2);
                    c = 2;
                } else {
                    Intrinsics.checkNotNull(jSONObject2);
                    String strA2 = com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(jSONObject2, DistributedTracing.NR_ID_ATTRIBUTE, "-1");
                    String strA3 = com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(jSONObject2, "name", "");
                    n.a aVar2 = n.a;
                    Intrinsics.checkNotNullParameter(jSONObject2, "<this>");
                    Intrinsics.checkNotNullParameter(str2, "key");
                    try {
                        i2 = jSONObject2.getInt(str2);
                    } catch (Exception unused2) {
                        i2 = -1;
                    }
                    aVar2.getClass();
                    if (i2 == 0) {
                        c = 2;
                        nVar = n.Deny;
                    } else if (i2 != 1) {
                        c = 2;
                        nVar = i2 != 2 ? n.NoToggle : n.AlwaysActive;
                    } else {
                        c = 2;
                        nVar = n.Grant;
                    }
                    lVar = new l(strA2, strA3, nVar);
                }
                arrayList.add(lVar);
                i4++;
                z2 = z2;
            }
        }
        return arrayList;
    }

    public static final JSONObject a(boolean z, String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONArray jSONArrayNames;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "searchQuery");
        Intrinsics.checkNotNullParameter(jSONObject2, "vendorObject");
        JSONObject jSONObject3 = new JSONObject();
        if (str.length() == 0 || (jSONArrayNames = jSONObject2.names()) == null) {
            return jSONObject2;
        }
        String str2 = "name";
        if (z) {
            Intrinsics.checkNotNullParameter("Name", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("name", "cmpKeyName");
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                str2 = "Name";
            }
        }
        int length = jSONArrayNames.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArrayNames.getString(i);
            JSONObject jSONObject4 = jSONObject2.getJSONObject(string);
            String string2 = jSONObject4.getString(str2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Locale locale = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale, "ENGLISH");
            String lowerCase = string2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (StringsKt.contains(lowerCase, str, true)) {
                jSONObject3.put(string, jSONObject4);
            }
        }
        return jSONObject3;
    }
}
