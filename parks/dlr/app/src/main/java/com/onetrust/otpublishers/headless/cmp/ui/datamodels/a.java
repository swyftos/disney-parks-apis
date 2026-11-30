package com.onetrust.otpublishers.headless.cmp.ui.datamodels;

import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class a {
    public final boolean a;
    public final boolean b;

    @Nullable
    public final String c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;
    public final boolean g;

    @Nullable
    public final String h;
    public final boolean i;
    public final boolean j;

    @NotNull
    public z k;

    @Nullable
    public y l;

    @Nullable
    public e0 m;

    @Nullable
    public b n;

    public a(boolean z, boolean z2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, boolean z3, @Nullable String str5, boolean z4, boolean z5, @NotNull z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "pcUIProperty");
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = z3;
        this.h = str5;
        this.i = z4;
        this.j = z5;
        this.k = zVar;
        this.l = null;
        this.m = null;
        this.n = null;
    }

    @Nullable
    public final y a() {
        return this.l;
    }

    @NotNull
    public final z b() {
        return this.k;
    }

    @Nullable
    public final b c() {
        return this.n;
    }

    public final boolean d() {
        return this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f) && this.g == aVar.g && Intrinsics.areEqual(this.h, aVar.h) && this.i == aVar.i && this.j == aVar.j && Intrinsics.areEqual(this.k, aVar.k) && Intrinsics.areEqual(this.l, aVar.l) && Intrinsics.areEqual(this.m, aVar.m) && Intrinsics.areEqual(this.n, aVar.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.b;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        String str = this.c;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        boolean z3 = this.g;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i3 = (iHashCode4 + r3) * 31;
        String str5 = this.h;
        int iHashCode5 = (i3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        boolean z4 = this.i;
        ?? r4 = z4;
        if (z4) {
            r4 = 1;
        }
        int i4 = (iHashCode5 + r4) * 31;
        boolean z5 = this.j;
        int iHashCode6 = (this.k.hashCode() + ((i4 + (z5 ? 1 : z5)) * 31)) * 31;
        y yVar = this.l;
        int iHashCode7 = (iHashCode6 + (yVar == null ? 0 : yVar.hashCode())) * 31;
        e0 e0Var = this.m;
        int iHashCode8 = (iHashCode7 + (e0Var == null ? 0 : e0Var.hashCode())) * 31;
        b bVar = this.n;
        return iHashCode8 + (bVar != null ? bVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "PCData(useRTL=" + this.a + ", isIabV2Template=" + this.b + ", consentText=" + this.c + ", legIntText=" + this.d + ", illustrationsTitleText=" + this.e + ", allowAllConsentText=" + this.f + ", sdkLevelOptOutShow=" + this.g + ", sdkListLabel=" + this.h + ", buttonBorderShow=" + this.i + ", showOTLogo=" + this.j + ", pcUIProperty=" + this.k + ", pcDetailProperty=" + this.l + ", illustrationProperty=" + this.m + ", purposeData=" + this.n + ")";
    }
}
