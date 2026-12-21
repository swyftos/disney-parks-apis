package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.io.Serializable;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AffiliationSummaryCompactResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0003J1\u0010\r\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/service/model/AffiliationSummaryCompactResponse;", "Ljava/io/Serializable;", AffiliationSummaryCompactResponseDeserializer.AFFILIATION_TYPE_COMPACT_FIELD, "", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", AffiliationSummaryCompactResponseDeserializer.COMPACT_AFFILIATIONS_SUBTYPES_FIELD, "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationWithSubtypes;", "(Ljava/util/Set;Ljava/util/Set;)V", "getAffiliationTypeCompact", "()Ljava/util/Set;", "getCompactAffiliationsSubtypes", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AffiliationSummaryCompactResponse implements Serializable {
    private final Set<Affiliations.Affiliation.AffiliationType> affiliationTypeCompact;
    private final Set<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AffiliationSummaryCompactResponse copy$default(AffiliationSummaryCompactResponse affiliationSummaryCompactResponse, Set set, Set set2, int i, Object obj) {
        if ((i & 1) != 0) {
            set = affiliationSummaryCompactResponse.affiliationTypeCompact;
        }
        if ((i & 2) != 0) {
            set2 = affiliationSummaryCompactResponse.compactAffiliationsSubtypes;
        }
        return affiliationSummaryCompactResponse.copy(set, set2);
    }

    public final Set<Affiliations.Affiliation.AffiliationType> component1() {
        return this.affiliationTypeCompact;
    }

    public final Set<Affiliations.Affiliation.AffiliationWithSubtypes> component2() {
        return this.compactAffiliationsSubtypes;
    }

    public final AffiliationSummaryCompactResponse copy(Set<? extends Affiliations.Affiliation.AffiliationType> affiliationTypeCompact, Set<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes) {
        return new AffiliationSummaryCompactResponse(affiliationTypeCompact, compactAffiliationsSubtypes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliationSummaryCompactResponse)) {
            return false;
        }
        AffiliationSummaryCompactResponse affiliationSummaryCompactResponse = (AffiliationSummaryCompactResponse) other;
        return Intrinsics.areEqual(this.affiliationTypeCompact, affiliationSummaryCompactResponse.affiliationTypeCompact) && Intrinsics.areEqual(this.compactAffiliationsSubtypes, affiliationSummaryCompactResponse.compactAffiliationsSubtypes);
    }

    public int hashCode() {
        Set<Affiliations.Affiliation.AffiliationType> set = this.affiliationTypeCompact;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Set<Affiliations.Affiliation.AffiliationWithSubtypes> set2 = this.compactAffiliationsSubtypes;
        return iHashCode + (set2 != null ? set2.hashCode() : 0);
    }

    public String toString() {
        return "AffiliationSummaryCompactResponse(affiliationTypeCompact=" + this.affiliationTypeCompact + ", compactAffiliationsSubtypes=" + this.compactAffiliationsSubtypes + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AffiliationSummaryCompactResponse(Set<? extends Affiliations.Affiliation.AffiliationType> set, Set<Affiliations.Affiliation.AffiliationWithSubtypes> set2) {
        this.affiliationTypeCompact = set;
        this.compactAffiliationsSubtypes = set2;
    }

    public final Set<Affiliations.Affiliation.AffiliationType> getAffiliationTypeCompact() {
        return this.affiliationTypeCompact;
    }

    public final Set<Affiliations.Affiliation.AffiliationWithSubtypes> getCompactAffiliationsSubtypes() {
        return this.compactAffiliationsSubtypes;
    }
}
