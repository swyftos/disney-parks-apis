package com.onetrust.otpublishers.headless.UI.DataModels;

import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class k {
    public static ArrayList a(JSONObject jSONObject, boolean z, String str, int i) throws JSONException {
        j jVar;
        int i2;
        char c;
        l lVar;
        int i3;
        l lVar2;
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
                    String strA = com.onetrust.otpublishers.headless.UI.extensions.i.a(jSONObject2, com.onetrust.otpublishers.headless.cmp.h.a ? "name" : "Name", "");
                    l.a aVar = l.a;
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
                        lVar2 = l.Deny;
                    } else if (i3 != 1) {
                        lVar2 = i3 != 2 ? l.NoToggle : l.AlwaysActive;
                    } else {
                        lVar2 = l.Grant;
                    }
                    jVar = new j(string, strA, lVar2);
                    c = 2;
                } else {
                    Intrinsics.checkNotNull(jSONObject2);
                    String strA2 = com.onetrust.otpublishers.headless.UI.extensions.i.a(jSONObject2, DistributedTracing.NR_ID_ATTRIBUTE, "-1");
                    String strA3 = com.onetrust.otpublishers.headless.UI.extensions.i.a(jSONObject2, "name", "");
                    l.a aVar2 = l.a;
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
                        lVar = l.Deny;
                    } else if (i2 != 1) {
                        c = 2;
                        lVar = i2 != 2 ? l.NoToggle : l.AlwaysActive;
                    } else {
                        c = 2;
                        lVar = l.Grant;
                    }
                    jVar = new j(strA2, strA3, lVar);
                }
                arrayList.add(jVar);
                i4++;
                z2 = z2;
            }
        }
        return arrayList;
    }

    public static final JSONObject b(boolean z, String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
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
