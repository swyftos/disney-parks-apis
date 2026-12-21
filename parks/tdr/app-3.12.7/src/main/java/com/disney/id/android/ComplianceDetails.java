package com.disney.id.android;

import androidx.annotation.Keep;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OneIDData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J\t\u0010\u001a\u001a\u00020\fHÆ\u0003JQ\u0010\u001b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\nHÖ\u0001R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006!"}, d2 = {"Lcom/disney/id/android/ComplianceDetails;", "", "legal", "", "Lcom/disney/id/android/LegalDetail;", "marketing", "Lcom/disney/id/android/MarketingDetail;", "countries", "Lcom/disney/id/android/Country;", "defaultCountry", "", "allowGALC", "", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "getAllowGALC", "()Z", "getCountries", "()Ljava/util/List;", "getDefaultCountry", "()Ljava/lang/String;", "getLegal", "getMarketing", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class ComplianceDetails {
    private final boolean allowGALC;
    private final List<Country> countries;
    private final String defaultCountry;
    private final List<LegalDetail> legal;
    private final List<MarketingDetail> marketing;

    public ComplianceDetails(List<LegalDetail> list, List<MarketingDetail> list2, List<Country> countries, String defaultCountry, boolean z10) {
        C4448t.f(countries, "countries");
        C4448t.f(defaultCountry, "defaultCountry");
        this.legal = list;
        this.marketing = list2;
        this.countries = countries;
        this.defaultCountry = defaultCountry;
        this.allowGALC = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ComplianceDetails copy$default(ComplianceDetails complianceDetails, List list, List list2, List list3, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = complianceDetails.legal;
        }
        if ((i10 & 2) != 0) {
            list2 = complianceDetails.marketing;
        }
        if ((i10 & 4) != 0) {
            list3 = complianceDetails.countries;
        }
        if ((i10 & 8) != 0) {
            str = complianceDetails.defaultCountry;
        }
        if ((i10 & 16) != 0) {
            z10 = complianceDetails.allowGALC;
        }
        boolean z11 = z10;
        List list4 = list3;
        return complianceDetails.copy(list, list2, list4, str, z11);
    }

    public final List<LegalDetail> component1() {
        return this.legal;
    }

    public final List<MarketingDetail> component2() {
        return this.marketing;
    }

    public final List<Country> component3() {
        return this.countries;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDefaultCountry() {
        return this.defaultCountry;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAllowGALC() {
        return this.allowGALC;
    }

    public final ComplianceDetails copy(List<LegalDetail> legal, List<MarketingDetail> marketing, List<Country> countries, String defaultCountry, boolean allowGALC) {
        C4448t.f(countries, "countries");
        C4448t.f(defaultCountry, "defaultCountry");
        return new ComplianceDetails(legal, marketing, countries, defaultCountry, allowGALC);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComplianceDetails)) {
            return false;
        }
        ComplianceDetails complianceDetails = (ComplianceDetails) other;
        return C4448t.a(this.legal, complianceDetails.legal) && C4448t.a(this.marketing, complianceDetails.marketing) && C4448t.a(this.countries, complianceDetails.countries) && C4448t.a(this.defaultCountry, complianceDetails.defaultCountry) && this.allowGALC == complianceDetails.allowGALC;
    }

    public final boolean getAllowGALC() {
        return this.allowGALC;
    }

    public final List<Country> getCountries() {
        return this.countries;
    }

    public final String getDefaultCountry() {
        return this.defaultCountry;
    }

    public final List<LegalDetail> getLegal() {
        return this.legal;
    }

    public final List<MarketingDetail> getMarketing() {
        return this.marketing;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public int hashCode() {
        List<LegalDetail> list = this.legal;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<MarketingDetail> list2 = this.marketing;
        int iHashCode2 = (((((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.countries.hashCode()) * 31) + this.defaultCountry.hashCode()) * 31;
        boolean z10 = this.allowGALC;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode2 + r10;
    }

    public String toString() {
        return "ComplianceDetails(legal=" + this.legal + ", marketing=" + this.marketing + ", countries=" + this.countries + ", defaultCountry=" + this.defaultCountry + ", allowGALC=" + this.allowGALC + ")";
    }
}
