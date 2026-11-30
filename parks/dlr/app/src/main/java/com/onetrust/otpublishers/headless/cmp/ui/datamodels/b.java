package com.onetrust.otpublishers.headless.cmp.ui.datamodels;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class b {
    public final boolean a;

    @NotNull
    public String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    @NotNull
    public String g;

    @NotNull
    public final String h;
    public final boolean i;

    @NotNull
    public final String j;

    @NotNull
    public final String k;
    public final boolean l;
    public final boolean m;

    @NotNull
    public String n;

    public b(boolean z, String str, boolean z2, boolean z3, boolean z4, boolean z5, String str2, boolean z6, String str3, String str4, boolean z7, boolean z8) {
        Intrinsics.checkNotNullParameter(str, "descriptionType");
        Intrinsics.checkNotNullParameter("bottom", "groupDescriptionPosition");
        Intrinsics.checkNotNullParameter(str2, "groupId");
        Intrinsics.checkNotNullParameter(str3, "purposeId");
        Intrinsics.checkNotNullParameter(str4, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter("", "generalVendorLinkText");
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = "bottom";
        this.h = str2;
        this.i = z6;
        this.j = str3;
        this.k = str4;
        this.l = z7;
        this.m = z8;
        this.n = "";
    }

    public final boolean a() {
        return this.d;
    }

    public final boolean b() {
        return this.l;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean d() {
        return this.e;
    }

    @NotNull
    public final String e() {
        return this.k;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && Intrinsics.areEqual(this.b, bVar.b) && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e && this.f == bVar.f && Intrinsics.areEqual(this.g, bVar.g) && Intrinsics.areEqual(this.h, bVar.h) && this.i == bVar.i && Intrinsics.areEqual(this.j, bVar.j) && Intrinsics.areEqual(this.k, bVar.k) && this.l == bVar.l && this.m == bVar.m && Intrinsics.areEqual(this.n, bVar.n);
    }

    public final boolean f() {
        return this.a;
    }

    public final boolean g() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = (this.b.hashCode() + (r0 * 31)) * 31;
        boolean z2 = this.c;
        ?? r1 = z2;
        if (z2) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z3 = this.d;
        ?? r2 = z3;
        if (z3) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z4 = this.e;
        ?? r3 = z4;
        if (z4) {
            r3 = 1;
        }
        int i3 = (i2 + r3) * 31;
        boolean z5 = this.f;
        ?? r4 = z5;
        if (z5) {
            r4 = 1;
        }
        int iHashCode2 = (this.h.hashCode() + ((this.g.hashCode() + ((i3 + r4) * 31)) * 31)) * 31;
        boolean z6 = this.i;
        ?? r5 = z6;
        if (z6) {
            r5 = 1;
        }
        int iHashCode3 = (this.k.hashCode() + ((this.j.hashCode() + ((iHashCode2 + r5) * 31)) * 31)) * 31;
        boolean z7 = this.l;
        ?? r6 = z7;
        if (z7) {
            r6 = 1;
        }
        int i4 = (iHashCode3 + r6) * 31;
        boolean z8 = this.m;
        return this.n.hashCode() + ((i4 + (z8 ? 1 : z8)) * 31);
    }

    @NotNull
    public final String toString() {
        return "PurposeData(isAlwaysActive=" + this.a + ", descriptionType=" + this.b + ", hasLegIntOptOut=" + this.c + ", hasConsentOptOut=" + this.d + ", hasSubgroups=" + this.e + ", isIabPurpose=" + this.f + ", groupDescriptionPosition=" + this.g + ", groupId=" + this.h + ", showSDKListLink=" + this.i + ", purposeId=" + this.j + ", type=" + this.k + ", hasIllustrations=" + this.l + ", hasFirstPartyCookies=" + this.m + ", generalVendorLinkText=" + this.n + ")";
    }
}
