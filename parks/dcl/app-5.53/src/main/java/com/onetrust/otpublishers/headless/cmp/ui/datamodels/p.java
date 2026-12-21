package com.onetrust.otpublishers.headless.cmp.ui.datamodels;

import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.B;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nVendorListDataAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VendorListDataAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/datamodels/VendorListDataAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
public final class p {
    public final com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e a;
    public final JSONObject b;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.f c;
    public final u d;
    public final boolean e;

    public p(com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e eVar, JSONObject jSONObject, com.onetrust.otpublishers.headless.Internal.Preferences.f fVar, u uVar, boolean z) {
        Intrinsics.checkNotNullParameter(eVar, "vlDataConfig");
        Intrinsics.checkNotNullParameter(fVar, "otSharedPreferenceUtils");
        Intrinsics.checkNotNullParameter(uVar, "otPcUiProperty");
        this.a = eVar;
        this.b = jSONObject;
        this.c = fVar;
        this.d = uVar;
        this.e = z;
    }

    public final o a() throws JSONException {
        B b;
        String string;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e eVar = this.a;
        String str = eVar.h;
        A a = eVar.b;
        Intrinsics.checkNotNullExpressionValue(a, "getVendorListUIProperty(...)");
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e eVar2 = this.a;
        String str2 = eVar2.l;
        String str3 = eVar2.m;
        String str4 = eVar2.o;
        String str5 = eVar2.k;
        String str6 = eVar2.i;
        String str7 = eVar2.j;
        C0150c c0150c = eVar2.g;
        Intrinsics.checkNotNullExpressionValue(c0150c, "getConfirmMyChoiceProperty(...)");
        JSONObject jSONObject = this.b;
        String strB = jSONObject != null ? com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("PcButtonTextColor", jSONObject) : null;
        C c = this.a.d;
        Intrinsics.checkNotNullExpressionValue(c, "getVlTitleTextProperty(...)");
        JSONObject jSONObject2 = this.b;
        String strB2 = jSONObject2 != null ? com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("PcTextColor", jSONObject2) : null;
        boolean z = this.c.c.a.b().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false);
        B b2 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(b2, "getSearchBarProperty(...)");
        JSONObject jSONObject3 = this.b;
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
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e eVar3 = this.a;
        String str8 = string;
        A a2 = eVar3.b;
        String str9 = a2.k;
        String str10 = a2.l;
        String str11 = eVar3.q;
        String str12 = eVar3.p;
        JSONObject jSONObject4 = this.b;
        String strB3 = jSONObject4 != null ? com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("PcButtonColor", jSONObject4) : null;
        v vVar = this.a.c;
        String str13 = strB3;
        Intrinsics.checkNotNullExpressionValue(vVar, "getVlPageHeaderTitle(...)");
        C c2 = this.a.e;
        Intrinsics.checkNotNullExpressionValue(c2, "getAllowAllToggleTextProperty(...)");
        return new o(str, a, str2, str3, str4, str5, str6, str7, c0150c, strB, c, strB2, z, b, str8, str9, str10, str11, str12, str13, vVar, c2, this.d, this.a.n, this.e);
    }
}
