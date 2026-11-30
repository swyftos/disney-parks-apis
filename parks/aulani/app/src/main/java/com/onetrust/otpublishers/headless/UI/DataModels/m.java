package com.onetrust.otpublishers.headless.UI.DataModels;

import com.onetrust.otpublishers.headless.UI.UIProperty.A;
import com.onetrust.otpublishers.headless.UI.UIProperty.B;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.v;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class m {
    public final String a;
    public final A b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final C0202c i;
    public final String j;
    public final C k;
    public final String l;
    public final boolean m;
    public final B n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final v u;
    public final C v;
    public final u w;
    public final String x;

    public m(String str, A a, String str2, String str3, String str4, String str5, String str6, String str7, C0202c c0202c, String str8, C c, String str9, boolean z, B b, String str10, String str11, String str12, String str13, String str14, String str15, v vVar, C c2, u uVar, String str16) {
        Intrinsics.checkNotNullParameter(a, "vendorListUIProperty");
        Intrinsics.checkNotNullParameter(c0202c, "confirmMyChoiceProperty");
        Intrinsics.checkNotNullParameter(c, "vlTitleTextProperty");
        Intrinsics.checkNotNullParameter(b, "searchBarProperty");
        Intrinsics.checkNotNullParameter(vVar, "vlPageHeaderTitle");
        Intrinsics.checkNotNullParameter(c2, "allowAllToggleTextProperty");
        this.a = str;
        this.b = a;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = c0202c;
        this.j = str8;
        this.k = c;
        this.l = str9;
        this.m = z;
        this.n = b;
        this.o = str10;
        this.p = str11;
        this.q = str12;
        this.r = str13;
        this.s = str14;
        this.t = str15;
        this.u = vVar;
        this.v = c2;
        this.w = uVar;
        this.x = str16;
    }

    public final String a() {
        return this.c;
    }

    public final u b() {
        return this.w;
    }

    public final A c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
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
        u uVar = this.w;
        int iHashCode17 = (iHashCode16 + (uVar == null ? 0 : uVar.hashCode())) * 31;
        String str16 = this.x;
        return iHashCode17 + (str16 != null ? str16.hashCode() : 0);
    }

    public final String toString() {
        return "VendorListData(pcBackgroundColor=" + this.a + ", vendorListUIProperty=" + this.b + ", filterOnColor=" + this.c + ", filterOffColor=" + this.d + ", dividerColor=" + this.e + ", toggleTrackColor=" + this.f + ", toggleThumbOnColor=" + this.g + ", toggleThumbOffColor=" + this.h + ", confirmMyChoiceProperty=" + this.i + ", pcButtonTextColor=" + this.j + ", vlTitleTextProperty=" + this.k + ", pcTextColor=" + this.l + ", isGeneralVendorToggleEnabled=" + this.m + ", searchBarProperty=" + this.n + ", iabVendorsTitle=" + this.o + ", googleVendorsTitle=" + this.p + ", generalVendorsTitle=" + this.q + ", consentLabel=" + this.r + ", backButtonColor=" + this.s + ", pcButtonColor=" + this.t + ", vlPageHeaderTitle=" + this.u + ", allowAllToggleTextProperty=" + this.v + ", otPCUIProperty=" + this.w + ", rightChevronColor=" + this.x + ")";
    }
}
