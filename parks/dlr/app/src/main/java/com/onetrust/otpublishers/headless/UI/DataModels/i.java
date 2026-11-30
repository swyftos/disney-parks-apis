package com.onetrust.otpublishers.headless.UI.DataModels;

import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class i {

    @NotNull
    public final JSONObject a;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.a b;

    @NotNull
    public final b0 c;

    @Nullable
    public final com.onetrust.otpublishers.headless.UI.UIProperty.a d;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.e e;

    public i(@NotNull JSONObject jSONObject, @NotNull com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar, @NotNull b0 b0Var, @Nullable com.onetrust.otpublishers.headless.UI.UIProperty.a aVar2, @NotNull com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar, @NotNull com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar) {
        Intrinsics.checkNotNullParameter(jSONObject, "pcData");
        Intrinsics.checkNotNullParameter(aVar, "otDataConfigUtils");
        Intrinsics.checkNotNullParameter(b0Var, "otSdkListUIProperty");
        Intrinsics.checkNotNullParameter(hVar, "vlDataConfig");
        Intrinsics.checkNotNullParameter(eVar, "pcDataConfig");
        this.a = jSONObject;
        this.b = aVar;
        this.c = b0Var;
        this.d = aVar2;
        this.e = eVar;
    }

    @NotNull
    public final h a() {
        String strA;
        String strA2;
        String strA3;
        String strA4;
        boolean zB = !com.onetrust.otpublishers.headless.cmp.h.a ? com.onetrust.otpublishers.headless.UI.extensions.i.b("PCShowCookieDescription", this.a) : true;
        String str = this.c.e;
        if (str == null || str.length() == 0) {
            strA = null;
        } else {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar = this.b;
            String str2 = this.c.e;
            Intrinsics.checkNotNull(str2);
            strA = aVar.a(str2, com.onetrust.otpublishers.headless.UI.extensions.i.a(this.a, "PcTextColor", ""), "#696969", "#FFFFFF");
        }
        String str3 = this.c.a;
        if (str3 == null || str3.length() == 0) {
            strA2 = null;
        } else {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar2 = this.b;
            String str4 = this.c.a;
            Intrinsics.checkNotNull(str4);
            strA2 = aVar2.a(str4, com.onetrust.otpublishers.headless.UI.extensions.i.a(this.a, "PcBackgroundColor", ""), "#696969", "#FFFFFF");
        }
        String str5 = this.c.c;
        if (str5 == null || str5.length() == 0) {
            strA3 = null;
        } else {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar3 = this.b;
            String str6 = this.c.c;
            Intrinsics.checkNotNull(str6);
            strA3 = aVar3.a(str6, com.onetrust.otpublishers.headless.UI.extensions.i.a(this.a, "PcButtonColor", ""), "#6CC04A", "#80BE5A");
        }
        String str7 = this.c.d;
        if (str7 == null || str7.length() == 0) {
            strA4 = null;
        } else {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar4 = this.b;
            String str8 = this.c.d;
            Intrinsics.checkNotNull(str8);
            strA4 = aVar4.a(str8, com.onetrust.otpublishers.headless.UI.extensions.i.a(this.a, "PcTextColor", ""), "#696969", "#FFFFFF");
        }
        String strB = com.onetrust.otpublishers.headless.UI.mobiledatautils.a.b(this.c.b, null);
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar5 = this.d;
        String str9 = aVar5 != null ? aVar5.c : null;
        String str10 = aVar5 != null ? aVar5.d : null;
        String str11 = aVar5 != null ? aVar5.e : null;
        String strA5 = com.onetrust.otpublishers.headless.UI.extensions.i.a(this.a, "BConsentText", "");
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB = com.onetrust.otpublishers.headless.UI.mobiledatautils.h.b(this.a, this.c.k, "Name", true);
        Intrinsics.checkNotNullExpressionValue(cVarB, "getTextProperty(...)");
        boolean z = zB;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB2 = com.onetrust.otpublishers.headless.UI.mobiledatautils.h.b(this.a, this.c.l, "Description", true);
        Intrinsics.checkNotNullExpressionValue(cVarB2, "getTextProperty(...)");
        b0 b0Var = this.c;
        com.onetrust.otpublishers.headless.UI.UIProperty.b bVarA = com.onetrust.otpublishers.headless.UI.mobiledatautils.h.a(b0Var.n, b0Var.a);
        Intrinsics.checkNotNullExpressionValue(bVarA, "getSearchBarProperty(...)");
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB3 = com.onetrust.otpublishers.headless.UI.mobiledatautils.h.b(this.a, this.c.m, "PCenterAllowAllConsentText", false);
        Intrinsics.checkNotNullExpressionValue(cVarB3, "getTextProperty(...)");
        return new h(z, strA, strA2, strA3, strA4, strB, str9, str10, str11, strA5, cVarB, cVarB2, bVarA, cVarB3, this.c, this.e.u);
    }
}
