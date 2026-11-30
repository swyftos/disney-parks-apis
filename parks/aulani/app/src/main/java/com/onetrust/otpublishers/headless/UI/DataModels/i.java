package com.onetrust.otpublishers.headless.UI.DataModels;

import com.onetrust.otpublishers.headless.UI.UIProperty.A;
import com.onetrust.otpublishers.headless.UI.UIProperty.B;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.w;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class i {
    public final JSONObject a;
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.a b;
    public final w c;
    public final A d;
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.e e;

    public i(JSONObject jSONObject, com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar, w wVar, A a, com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar, com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar) {
        Intrinsics.checkNotNullParameter(jSONObject, "pcData");
        Intrinsics.checkNotNullParameter(aVar, "otDataConfigUtils");
        Intrinsics.checkNotNullParameter(wVar, "otSdkListUIProperty");
        Intrinsics.checkNotNullParameter(hVar, "vlDataConfig");
        Intrinsics.checkNotNullParameter(eVar, "pcDataConfig");
        this.a = jSONObject;
        this.b = aVar;
        this.c = wVar;
        this.d = a;
        this.e = eVar;
    }

    public final h a() {
        String strA;
        String strA2;
        String strA3;
        String strA4;
        boolean zA = !com.onetrust.otpublishers.headless.cmp.g.a ? com.onetrust.otpublishers.headless.UI.extensions.h.a("PCShowCookieDescription", this.a) : true;
        String str = this.c.e;
        if (str == null || str.length() == 0) {
            strA = null;
        } else {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar = this.b;
            String str2 = this.c.e;
            Intrinsics.checkNotNull(str2);
            strA = aVar.a(str2, com.onetrust.otpublishers.headless.UI.extensions.h.a(this.a, "PcTextColor", ""), "#696969", "#FFFFFF");
        }
        String str3 = this.c.a;
        if (str3 == null || str3.length() == 0) {
            strA2 = null;
        } else {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar2 = this.b;
            String str4 = this.c.a;
            Intrinsics.checkNotNull(str4);
            strA2 = aVar2.a(str4, com.onetrust.otpublishers.headless.UI.extensions.h.a(this.a, "PcBackgroundColor", ""), "#696969", "#FFFFFF");
        }
        String str5 = this.c.c;
        if (str5 == null || str5.length() == 0) {
            strA3 = null;
        } else {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar3 = this.b;
            String str6 = this.c.c;
            Intrinsics.checkNotNull(str6);
            strA3 = aVar3.a(str6, com.onetrust.otpublishers.headless.UI.extensions.h.a(this.a, "PcButtonColor", ""), "#6CC04A", "#80BE5A");
        }
        String str7 = this.c.d;
        if (str7 == null || str7.length() == 0) {
            strA4 = null;
        } else {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar4 = this.b;
            String str8 = this.c.d;
            Intrinsics.checkNotNull(str8);
            strA4 = aVar4.a(str8, com.onetrust.otpublishers.headless.UI.extensions.h.a(this.a, "PcTextColor", ""), "#696969", "#FFFFFF");
        }
        String strA5 = com.onetrust.otpublishers.headless.UI.mobiledatautils.a.a(this.c.b, null);
        A a = this.d;
        String str9 = a != null ? a.c : null;
        String str10 = a != null ? a.d : null;
        String str11 = a != null ? a.e : null;
        String strA6 = com.onetrust.otpublishers.headless.UI.extensions.h.a(this.a, "BConsentText", "");
        C cA = com.onetrust.otpublishers.headless.UI.mobiledatautils.h.a(this.a, this.c.k, "Name", true);
        Intrinsics.checkNotNullExpressionValue(cA, "getTextProperty(...)");
        boolean z = zA;
        C cA2 = com.onetrust.otpublishers.headless.UI.mobiledatautils.h.a(this.a, this.c.l, "Description", true);
        Intrinsics.checkNotNullExpressionValue(cA2, "getTextProperty(...)");
        w wVar = this.c;
        B bA = com.onetrust.otpublishers.headless.UI.mobiledatautils.h.a(wVar.n, wVar.a);
        Intrinsics.checkNotNullExpressionValue(bA, "getSearchBarProperty(...)");
        C cA3 = com.onetrust.otpublishers.headless.UI.mobiledatautils.h.a(this.a, this.c.m, "PCenterAllowAllConsentText", false);
        Intrinsics.checkNotNullExpressionValue(cA3, "getTextProperty(...)");
        return new h(z, strA, strA2, strA3, strA4, strA5, str9, str10, str11, strA6, cA, cA2, bA, cA3, this.c, this.e.u);
    }
}
