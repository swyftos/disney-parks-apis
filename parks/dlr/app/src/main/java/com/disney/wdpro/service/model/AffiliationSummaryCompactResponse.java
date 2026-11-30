package com.disney.wdpro.service.model;

import java.io.Serializable;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0003J1\u0010\u000e\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/service/model/AffiliationSummaryCompactResponse;", "Ljava/io/Serializable;", AffiliationSummaryCompactResponseDeserializer.AFFILIATION_TYPE_COMPACT_FIELD, "", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", AffiliationSummaryCompactResponseDeserializer.COMPACT_AFFILIATIONS_SUBTYPES_FIELD, "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationWithSubtypes;", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getAffiliationTypeCompact", "()Ljava/util/Set;", "getCompactAffiliationsSubtypes", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AffiliationSummaryCompactResponse implements Serializable {

    @Nullable
    private final Set<Affiliations.Affiliation.AffiliationType> affiliationTypeCompact;

    @Nullable
    private final Set<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes;

    /* JADX WARN: Multi-variable type inference failed */
    public AffiliationSummaryCompactResponse(@Nullable Set<? extends Affiliations.Affiliation.AffiliationType> set, @Nullable Set<Affiliations.Affiliation.AffiliationWithSubtypes> set2) {
        this.affiliationTypeCompact = set;
        this.compactAffiliationsSubtypes = set2;
    }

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

    @Nullable
    public final Set<Affiliations.Affiliation.AffiliationType> component1() {
        return this.affiliationTypeCompact;
    }

    @Nullable
    public final Set<Affiliations.Affiliation.AffiliationWithSubtypes> component2() {
        return this.compactAffiliationsSubtypes;
    }

    @NotNull
    public final AffiliationSummaryCompactResponse copy(@Nullable Set<? extends Affiliations.Affiliation.AffiliationType> affiliationTypeCompact, @Nullable Set<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes) {
        return new AffiliationSummaryCompactResponse(affiliationTypeCompact, compactAffiliationsSubtypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliationSummaryCompactResponse)) {
            return false;
        }
        AffiliationSummaryCompactResponse affiliationSummaryCompactResponse = (AffiliationSummaryCompactResponse) other;
        return Intrinsics.areEqual(this.affiliationTypeCompact, affiliationSummaryCompactResponse.affiliationTypeCompact) && Intrinsics.areEqual(this.compactAffiliationsSubtypes, affiliationSummaryCompactResponse.compactAffiliationsSubtypes);
    }

    @Nullable
    public final Set<Affiliations.Affiliation.AffiliationType> getAffiliationTypeCompact() {
        return this.affiliationTypeCompact;
    }

    @Nullable
    public final Set<Affiliations.Affiliation.AffiliationWithSubtypes> getCompactAffiliationsSubtypes() {
        return this.compactAffiliationsSubtypes;
    }

    public int hashCode() {
        Set<Affiliations.Affiliation.AffiliationType> set = this.affiliationTypeCompact;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Set<Affiliations.Affiliation.AffiliationWithSubtypes> set2 = this.compactAffiliationsSubtypes;
        return iHashCode + (set2 != null ? set2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AffiliationSummaryCompactResponse(affiliationTypeCompact=" + this.affiliationTypeCompact + ", compactAffiliationsSubtypes=" + this.compactAffiliationsSubtypes + ")";
    }
}
