package com.disney.wdpro.ma.orion.domain.repositories.offer.model;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u0082\u0001\u0001\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionModificationOffer;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "date", "Ljava/time/LocalDate;", "getDate", "()Ljava/time/LocalDate;", "startTime", "Ljava/time/LocalTime;", "getStartTime", "()Ljava/time/LocalTime;", "endTime", "getEndTime", "changeStatus", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "getChangeStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "status", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;", "getStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;", "OrionFlexModificationOffer", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionModificationOffer$OrionFlexModificationOffer;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionModificationOffer {

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003Je\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001f¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionModificationOffer$OrionFlexModificationOffer;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionModificationOffer;", "id", "", "date", "Ljava/time/LocalDate;", "startTime", "Ljava/time/LocalTime;", "endTime", "changeStatus", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "status", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;", "eligibleParty", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "ineligibleParty", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;Ljava/util/Set;Ljava/util/Set;)V", "getId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "getChangeStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "getStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;", "getEligibleParty", "()Ljava/util/Set;", "getIneligibleParty", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexModificationOffer extends OrionModificationOffer {

        @NotNull
        private final OfferChangeStatusDTO changeStatus;

        @NotNull
        private final LocalDate date;

        @NotNull
        private final Set<OrionGuestModel> eligibleParty;

        @NotNull
        private final LocalTime endTime;

        @NotNull
        private final String id;

        @NotNull
        private final Set<OrionGuestModel> ineligibleParty;

        @NotNull
        private final LocalTime startTime;

        @NotNull
        private final OfferStatusDTO status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrionFlexModificationOffer(@NotNull String str, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2, @NotNull OfferChangeStatusDTO offerChangeStatusDTO, @NotNull OfferStatusDTO offerStatusDTO, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(localDate, "date");
            Intrinsics.checkNotNullParameter(localTime, "startTime");
            Intrinsics.checkNotNullParameter(localTime2, "endTime");
            Intrinsics.checkNotNullParameter(offerChangeStatusDTO, "changeStatus");
            Intrinsics.checkNotNullParameter(offerStatusDTO, "status");
            Intrinsics.checkNotNullParameter(set, "eligibleParty");
            Intrinsics.checkNotNullParameter(set2, "ineligibleParty");
            this.id = str;
            this.date = localDate;
            this.startTime = localTime;
            this.endTime = localTime2;
            this.changeStatus = offerChangeStatusDTO;
            this.status = offerStatusDTO;
            this.eligibleParty = set;
            this.ineligibleParty = set2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionFlexModificationOffer copy$default(OrionFlexModificationOffer orionFlexModificationOffer, String str, LocalDate localDate, LocalTime localTime, LocalTime localTime2, OfferChangeStatusDTO offerChangeStatusDTO, OfferStatusDTO offerStatusDTO, Set set, Set set2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionFlexModificationOffer.id;
            }
            if ((i & 2) != 0) {
                localDate = orionFlexModificationOffer.date;
            }
            if ((i & 4) != 0) {
                localTime = orionFlexModificationOffer.startTime;
            }
            if ((i & 8) != 0) {
                localTime2 = orionFlexModificationOffer.endTime;
            }
            if ((i & 16) != 0) {
                offerChangeStatusDTO = orionFlexModificationOffer.changeStatus;
            }
            if ((i & 32) != 0) {
                offerStatusDTO = orionFlexModificationOffer.status;
            }
            if ((i & 64) != 0) {
                set = orionFlexModificationOffer.eligibleParty;
            }
            if ((i & 128) != 0) {
                set2 = orionFlexModificationOffer.ineligibleParty;
            }
            Set set3 = set;
            Set set4 = set2;
            OfferChangeStatusDTO offerChangeStatusDTO2 = offerChangeStatusDTO;
            OfferStatusDTO offerStatusDTO2 = offerStatusDTO;
            return orionFlexModificationOffer.copy(str, localDate, localTime, localTime2, offerChangeStatusDTO2, offerStatusDTO2, set3, set4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalTime getEndTime() {
            return this.endTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final OfferChangeStatusDTO getChangeStatus() {
            return this.changeStatus;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final OfferStatusDTO getStatus() {
            return this.status;
        }

        @NotNull
        public final Set<OrionGuestModel> component7() {
            return this.eligibleParty;
        }

        @NotNull
        public final Set<OrionGuestModel> component8() {
            return this.ineligibleParty;
        }

        @NotNull
        public final OrionFlexModificationOffer copy(@NotNull String id, @NotNull LocalDate date, @NotNull LocalTime startTime, @NotNull LocalTime endTime, @NotNull OfferChangeStatusDTO changeStatus, @NotNull OfferStatusDTO status, @NotNull Set<OrionGuestModel> eligibleParty, @NotNull Set<OrionGuestModel> ineligibleParty) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            Intrinsics.checkNotNullParameter(changeStatus, "changeStatus");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(eligibleParty, "eligibleParty");
            Intrinsics.checkNotNullParameter(ineligibleParty, "ineligibleParty");
            return new OrionFlexModificationOffer(id, date, startTime, endTime, changeStatus, status, eligibleParty, ineligibleParty);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexModificationOffer)) {
                return false;
            }
            OrionFlexModificationOffer orionFlexModificationOffer = (OrionFlexModificationOffer) other;
            return Intrinsics.areEqual(this.id, orionFlexModificationOffer.id) && Intrinsics.areEqual(this.date, orionFlexModificationOffer.date) && Intrinsics.areEqual(this.startTime, orionFlexModificationOffer.startTime) && Intrinsics.areEqual(this.endTime, orionFlexModificationOffer.endTime) && this.changeStatus == orionFlexModificationOffer.changeStatus && this.status == orionFlexModificationOffer.status && Intrinsics.areEqual(this.eligibleParty, orionFlexModificationOffer.eligibleParty) && Intrinsics.areEqual(this.ineligibleParty, orionFlexModificationOffer.ineligibleParty);
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionModificationOffer
        @NotNull
        public OfferChangeStatusDTO getChangeStatus() {
            return this.changeStatus;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionModificationOffer
        @NotNull
        public LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleParty() {
            return this.eligibleParty;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionModificationOffer
        @NotNull
        public LocalTime getEndTime() {
            return this.endTime;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionModificationOffer
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleParty() {
            return this.ineligibleParty;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionModificationOffer
        @NotNull
        public LocalTime getStartTime() {
            return this.startTime;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionModificationOffer
        @NotNull
        public OfferStatusDTO getStatus() {
            return this.status;
        }

        public int hashCode() {
            return (((((((((((((this.id.hashCode() * 31) + this.date.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.changeStatus.hashCode()) * 31) + this.status.hashCode()) * 31) + this.eligibleParty.hashCode()) * 31) + this.ineligibleParty.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionFlexModificationOffer(id=" + this.id + ", date=" + this.date + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", changeStatus=" + this.changeStatus + ", status=" + this.status + ", eligibleParty=" + this.eligibleParty + ", ineligibleParty=" + this.ineligibleParty + ")";
        }
    }

    public /* synthetic */ OrionModificationOffer(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract OfferChangeStatusDTO getChangeStatus();

    @NotNull
    public abstract LocalDate getDate();

    @NotNull
    public abstract LocalTime getEndTime();

    @NotNull
    public abstract String getId();

    @NotNull
    public abstract LocalTime getStartTime();

    @NotNull
    public abstract OfferStatusDTO getStatus();

    private OrionModificationOffer() {
    }
}
