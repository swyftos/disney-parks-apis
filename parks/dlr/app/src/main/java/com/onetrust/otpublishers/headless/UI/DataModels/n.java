package com.onetrust.otpublishers.headless.UI.DataModels;

import com.onetrust.otpublishers.headless.UI.UIProperty.a0;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nVendorListDataAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VendorListDataAdapter.kt\ncom/onetrust/otpublishers/headless/UI/DataModels/VendorListDataAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
public final class n {

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.h a;

    @Nullable
    public final JSONObject b;

    @NotNull
    public final com.onetrust.otpublishers.headless.Internal.Preferences.g c;

    @NotNull
    public final z d;

    public n(@NotNull com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar, @Nullable JSONObject jSONObject, @NotNull com.onetrust.otpublishers.headless.Internal.Preferences.g gVar, @NotNull z zVar) {
        Intrinsics.checkNotNullParameter(hVar, "vlDataConfig");
        Intrinsics.checkNotNullParameter(gVar, "otSharedPreferenceUtils");
        Intrinsics.checkNotNullParameter(zVar, "otPcUiProperty");
        this.a = hVar;
        this.b = jSONObject;
        this.c = gVar;
        this.d = zVar;
    }

    @NotNull
    public final m a() throws JSONException {
        com.onetrust.otpublishers.headless.UI.UIProperty.b bVar;
        String string;
        com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar = this.a;
        String str = hVar.h;
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar = hVar.b;
        Intrinsics.checkNotNullExpressionValue(aVar, "getVendorListUIProperty(...)");
        com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar2 = this.a;
        String str2 = hVar2.l;
        String str3 = hVar2.m;
        String str4 = hVar2.o;
        String str5 = hVar2.k;
        String str6 = hVar2.i;
        String str7 = hVar2.j;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3 = hVar2.g;
        Intrinsics.checkNotNullExpressionValue(hVar3, "getConfirmMyChoiceProperty(...)");
        JSONObject jSONObject = this.b;
        String strC = jSONObject != null ? com.onetrust.otpublishers.headless.UI.extensions.i.c("PcButtonTextColor", jSONObject) : null;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.a.d;
        Intrinsics.checkNotNullExpressionValue(cVar, "getVlTitleTextProperty(...)");
        JSONObject jSONObject2 = this.b;
        String strC2 = jSONObject2 != null ? com.onetrust.otpublishers.headless.UI.extensions.i.c("PcTextColor", jSONObject2) : null;
        boolean z = this.c.c.a.b().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false);
        com.onetrust.otpublishers.headless.UI.UIProperty.b bVar2 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(bVar2, "getSearchBarProperty(...)");
        JSONObject jSONObject3 = this.b;
        String str8 = "";
        if (jSONObject3 != null) {
            bVar = bVar2;
            if (jSONObject3.has("PCIABVendorsText")) {
                string = jSONObject3.getString("PCIABVendorsText");
            } else {
                string = jSONObject3.has("PCenterVendorsListText") ? jSONObject3.getString("PCenterVendorsListText") : "";
            }
        } else {
            bVar = bVar2;
            string = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar4 = this.a;
        String strA = com.onetrust.otpublishers.headless.cmp.h.a ? hVar4.b.k : com.onetrust.otpublishers.headless.Internal.Helper.e.a(hVar4.q);
        String str9 = string;
        com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar5 = this.a;
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            str8 = hVar5.b.l;
        }
        String str10 = hVar5.r;
        String str11 = hVar5.p;
        JSONObject jSONObject4 = this.b;
        String strC3 = jSONObject4 != null ? com.onetrust.otpublishers.headless.UI.extensions.i.c("PcButtonColor", jSONObject4) : null;
        a0 a0Var = this.a.c;
        String str12 = strC3;
        Intrinsics.checkNotNullExpressionValue(a0Var, "getVlPageHeaderTitle(...)");
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.a.e;
        Intrinsics.checkNotNullExpressionValue(cVar2, "getAllowAllToggleTextProperty(...)");
        return new m(str, aVar, str2, str3, str4, str5, str6, str7, hVar3, strC, cVar, strC2, z, bVar, str9, strA, str8, str10, str11, str12, a0Var, cVar2, this.d, this.a.n);
    }
}
