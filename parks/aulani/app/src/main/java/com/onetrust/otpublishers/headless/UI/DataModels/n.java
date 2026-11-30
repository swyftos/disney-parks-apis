package com.onetrust.otpublishers.headless.UI.DataModels;

import com.onetrust.otpublishers.headless.Internal.Helper.D;
import com.onetrust.otpublishers.headless.UI.UIProperty.A;
import com.onetrust.otpublishers.headless.UI.UIProperty.B;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.v;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class n {
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.h a;
    public final JSONObject b;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.g c;
    public final u d;

    public n(com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar, JSONObject jSONObject, com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, u uVar) {
        Intrinsics.checkNotNullParameter(hVar, "vlDataConfig");
        Intrinsics.checkNotNullParameter(gVar, "otSharedPreferenceUtils");
        Intrinsics.checkNotNullParameter(uVar, "otPcUiProperty");
        this.a = hVar;
        this.b = jSONObject;
        this.c = gVar;
        this.d = uVar;
    }

    public final m a() throws JSONException {
        B b;
        String string;
        com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar = this.a;
        String str = hVar.h;
        A a = hVar.b;
        Intrinsics.checkNotNullExpressionValue(a, "getVendorListUIProperty(...)");
        com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar2 = this.a;
        String str2 = hVar2.l;
        String str3 = hVar2.m;
        String str4 = hVar2.o;
        String str5 = hVar2.k;
        String str6 = hVar2.i;
        String str7 = hVar2.j;
        C0202c c0202c = hVar2.g;
        Intrinsics.checkNotNullExpressionValue(c0202c, "getConfirmMyChoiceProperty(...)");
        JSONObject jSONObject = this.b;
        String strB = jSONObject != null ? com.onetrust.otpublishers.headless.UI.extensions.h.b("PcButtonTextColor", jSONObject) : null;
        C c = this.a.d;
        Intrinsics.checkNotNullExpressionValue(c, "getVlTitleTextProperty(...)");
        JSONObject jSONObject2 = this.b;
        String strB2 = jSONObject2 != null ? com.onetrust.otpublishers.headless.UI.extensions.h.b("PcTextColor", jSONObject2) : null;
        boolean z = this.c.c.a.b().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false);
        B b2 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(b2, "getSearchBarProperty(...)");
        JSONObject jSONObject3 = this.b;
        String str8 = "";
        if (jSONObject3 != null) {
            b = b2;
            if (jSONObject3.has("PCIABVendorsText")) {
                string = jSONObject3.getString("PCIABVendorsText");
            } else {
                string = jSONObject3.has("PCenterVendorsListText") ? jSONObject3.getString("PCenterVendorsListText") : "";
            }
        } else {
            b = b2;
            string = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar3 = this.a;
        String strA = com.onetrust.otpublishers.headless.cmp.g.a ? hVar3.b.k : D.a(hVar3.q);
        String str9 = string;
        com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar4 = this.a;
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            str8 = hVar4.b.l;
        }
        String str10 = hVar4.r;
        String str11 = hVar4.p;
        JSONObject jSONObject4 = this.b;
        String strB3 = jSONObject4 != null ? com.onetrust.otpublishers.headless.UI.extensions.h.b("PcButtonColor", jSONObject4) : null;
        v vVar = this.a.c;
        String str12 = strB3;
        Intrinsics.checkNotNullExpressionValue(vVar, "getVlPageHeaderTitle(...)");
        C c2 = this.a.e;
        Intrinsics.checkNotNullExpressionValue(c2, "getAllowAllToggleTextProperty(...)");
        return new m(str, a, str2, str3, str4, str5, str6, str7, c0202c, strB, c, strB2, z, b, str9, strA, str8, str10, str11, str12, vVar, c2, this.d, this.a.n);
    }
}
