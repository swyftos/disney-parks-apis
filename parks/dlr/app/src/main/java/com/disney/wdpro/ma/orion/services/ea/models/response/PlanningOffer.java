package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOffer;", "", "offerId", "", "offerType", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOffer$OfferType;", "experienceId", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOffer$OfferType;Ljava/lang/String;)V", "getOfferId", "()Ljava/lang/String;", "getOfferType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOffer$OfferType;", "getExperienceId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "OfferType", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOffer {

    @Nullable
    private final String experienceId;

    @Nullable
    private final String offerId;

    @Nullable
    private final OfferType offerType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOffer$OfferType;", "", "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OfferType {
        INDIVIDUAL,
        FLEX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OfferType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningOffer(@Nullable String str, @Nullable OfferType offerType, @Nullable String str2) {
        this.offerId = str;
        this.offerType = offerType;
        this.experienceId = str2;
    }

    public static /* synthetic */ PlanningOffer copy$default(PlanningOffer planningOffer, String str, OfferType offerType, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningOffer.offerId;
        }
        if ((i & 2) != 0) {
            offerType = planningOffer.offerType;
        }
        if ((i & 4) != 0) {
            str2 = planningOffer.experienceId;
        }
        return planningOffer.copy(str, offerType, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OfferType getOfferType() {
        return this.offerType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @NotNull
    public final PlanningOffer copy(@Nullable String offerId, @Nullable OfferType offerType, @Nullable String experienceId) {
        return new PlanningOffer(offerId, offerType, experienceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOffer)) {
            return false;
        }
        PlanningOffer planningOffer = (PlanningOffer) other;
        return Intrinsics.areEqual(this.offerId, planningOffer.offerId) && this.offerType == planningOffer.offerType && Intrinsics.areEqual(this.experienceId, planningOffer.experienceId);
    }

    @Nullable
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    public final OfferType getOfferType() {
        return this.offerType;
    }

    public int hashCode() {
        String str = this.offerId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        OfferType offerType = this.offerType;
        int iHashCode2 = (iHashCode + (offerType == null ? 0 : offerType.hashCode())) * 31;
        String str2 = this.experienceId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOffer(offerId=" + this.offerId + ", offerType=" + this.offerType + ", experienceId=" + this.experienceId + ")";
    }
}
