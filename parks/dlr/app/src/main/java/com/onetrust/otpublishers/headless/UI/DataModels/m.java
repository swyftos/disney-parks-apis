package com.onetrust.otpublishers.headless.UI.DataModels;

import com.onetrust.otpublishers.headless.UI.UIProperty.a0;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class m {

    @Nullable
    public final String a;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.UIProperty.a b;

    @Nullable
    public final String c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;

    @Nullable
    public final String h;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.UIProperty.h i;

    @Nullable
    public final String j;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.UIProperty.c k;

    @Nullable
    public final String l;
    public final boolean m;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.UIProperty.b n;

    @Nullable
    public final String o;

    @Nullable
    public final String p;

    @Nullable
    public final String q;

    @Nullable
    public final String r;

    @Nullable
    public final String s;

    @Nullable
    public final String t;

    @NotNull
    public final a0 u;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.UIProperty.c v;

    @Nullable
    public final z w;

    @Nullable
    public final String x;

    public m(@Nullable String str, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.a aVar, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, @Nullable String str8, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, @Nullable String str9, boolean z, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.b bVar, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @NotNull a0 a0Var, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2, @Nullable z zVar, @Nullable String str16) {
        Intrinsics.checkNotNullParameter(aVar, "vendorListUIProperty");
        Intrinsics.checkNotNullParameter(hVar, "confirmMyChoiceProperty");
        Intrinsics.checkNotNullParameter(cVar, "vlTitleTextProperty");
        Intrinsics.checkNotNullParameter(bVar, "searchBarProperty");
        Intrinsics.checkNotNullParameter(a0Var, "vlPageHeaderTitle");
        Intrinsics.checkNotNullParameter(cVar2, "allowAllToggleTextProperty");
        this.a = str;
        this.b = aVar;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = hVar;
        this.j = str8;
        this.k = cVar;
        this.l = str9;
        this.m = z;
        this.n = bVar;
        this.o = str10;
        this.p = str11;
        this.q = str12;
        this.r = str13;
        this.s = str14;
        this.t = str15;
        this.u = a0Var;
        this.v = cVar2;
        this.w = zVar;
        this.x = str16;
    }

    @Nullable
    public final String a() {
        return this.c;
    }

    @Nullable
    public final z b() {
        return this.w;
    }

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.UIProperty.a c() {
        return this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.a, mVar.a) && Intrinsics.areEqual(this.b, mVar.b) && Intrinsics.areEqual(this.c, mVar.c) && Intrinsics.areEqual(this.d, mVar.d) && Intrinsics.areEqual(this.e, mVar.e) && Intrinsics.areEqual(this.f, mVar.f) && Intrinsics.areEqual(this.g, mVar.g) && Intrinsics.areEqual(this.h, mVar.h) && Intrinsics.areEqual(this.i, mVar.i) && Intrinsics.areEqual(this.j, mVar.j) && Intrinsics.areEqual(this.k, mVar.k) && Intrinsics.areEqual(this.l, mVar.l) && this.m == mVar.m && Intrinsics.areEqual(this.n, mVar.n) && Intrinsics.areEqual(this.o, mVar.o) && Intrinsics.areEqual(this.p, mVar.p) && Intrinsics.areEqual(this.q, mVar.q) && Intrinsics.areEqual(this.r, mVar.r) && Intrinsics.areEqual(this.s, mVar.s) && Intrinsics.areEqual(this.t, mVar.t) && Intrinsics.areEqual(this.u, mVar.u) && Intrinsics.areEqual(this.v, mVar.v) && Intrinsics.areEqual(this.w, mVar.w) && Intrinsics.areEqual(this.x, mVar.x);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [int] */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.h;
        int iHashCode7 = (this.i.hashCode() + ((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31)) * 31;
        String str8 = this.j;
        int iHashCode8 = (this.k.hashCode() + ((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31)) * 31;
        String str9 = this.l;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        boolean z = this.m;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode10 = (this.n.hashCode() + ((iHashCode9 + r0) * 31)) * 31;
        String str10 = this.o;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.p;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.q;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.r;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.s;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.t;
        int iHashCode16 = (this.v.hashCode() + ((this.u.hashCode() + ((iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31)) * 31)) * 31;
        z zVar = this.w;
        int iHashCode17 = (iHashCode16 + (zVar == null ? 0 : zVar.hashCode())) * 31;
        String str16 = this.x;
        return iHashCode17 + (str16 != null ? str16.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "VendorListData(pcBackgroundColor=" + this.a + ", vendorListUIProperty=" + this.b + ", filterOnColor=" + this.c + ", filterOffColor=" + this.d + ", dividerColor=" + this.e + ", toggleTrackColor=" + this.f + ", toggleThumbOnColor=" + this.g + ", toggleThumbOffColor=" + this.h + ", confirmMyChoiceProperty=" + this.i + ", pcButtonTextColor=" + this.j + ", vlTitleTextProperty=" + this.k + ", pcTextColor=" + this.l + ", isGeneralVendorToggleEnabled=" + this.m + ", searchBarProperty=" + this.n + ", iabVendorsTitle=" + this.o + ", googleVendorsTitle=" + this.p + ", generalVendorsTitle=" + this.q + ", consentLabel=" + this.r + ", backButtonColor=" + this.s + ", pcButtonColor=" + this.t + ", vlPageHeaderTitle=" + this.u + ", allowAllToggleTextProperty=" + this.v + ", otPCUIProperty=" + this.w + ", rightChevronColor=" + this.x + ")";
    }
}
