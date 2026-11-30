package com.disney.wdpro.ma.orion.domain.repositories.offer.model;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOneClickConfiguration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u0082\u0001\u0002\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "date", "Ljava/time/LocalDate;", "getDate", "()Ljava/time/LocalDate;", "startTime", "Ljava/time/LocalTime;", "getStartTime", "()Ljava/time/LocalTime;", "endTime", "getEndTime", "changeStatus", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "getChangeStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "status", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;", "getStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;", "OrionSinglePurchaseOffer", "OrionFlexBookingOffer", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionFlexBookingOffer;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionSinglePurchaseOffer;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionOffer {

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003Je\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001f¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionFlexBookingOffer;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer;", "id", "", "date", "Ljava/time/LocalDate;", "startTime", "Ljava/time/LocalTime;", "endTime", "changeStatus", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "status", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;", "eligibleParty", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "ineligibleParty", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;Ljava/util/Set;Ljava/util/Set;)V", "getId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "getChangeStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "getStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;", "getEligibleParty", "()Ljava/util/Set;", "getIneligibleParty", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexBookingOffer extends OrionOffer {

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
        public OrionFlexBookingOffer(@NotNull String str, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2, @NotNull OfferChangeStatusDTO offerChangeStatusDTO, @NotNull OfferStatusDTO offerStatusDTO, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2) {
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
        public static /* synthetic */ OrionFlexBookingOffer copy$default(OrionFlexBookingOffer orionFlexBookingOffer, String str, LocalDate localDate, LocalTime localTime, LocalTime localTime2, OfferChangeStatusDTO offerChangeStatusDTO, OfferStatusDTO offerStatusDTO, Set set, Set set2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionFlexBookingOffer.id;
            }
            if ((i & 2) != 0) {
                localDate = orionFlexBookingOffer.date;
            }
            if ((i & 4) != 0) {
                localTime = orionFlexBookingOffer.startTime;
            }
            if ((i & 8) != 0) {
                localTime2 = orionFlexBookingOffer.endTime;
            }
            if ((i & 16) != 0) {
                offerChangeStatusDTO = orionFlexBookingOffer.changeStatus;
            }
            if ((i & 32) != 0) {
                offerStatusDTO = orionFlexBookingOffer.status;
            }
            if ((i & 64) != 0) {
                set = orionFlexBookingOffer.eligibleParty;
            }
            if ((i & 128) != 0) {
                set2 = orionFlexBookingOffer.ineligibleParty;
            }
            Set set3 = set;
            Set set4 = set2;
            OfferChangeStatusDTO offerChangeStatusDTO2 = offerChangeStatusDTO;
            OfferStatusDTO offerStatusDTO2 = offerStatusDTO;
            return orionFlexBookingOffer.copy(str, localDate, localTime, localTime2, offerChangeStatusDTO2, offerStatusDTO2, set3, set4);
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
        public final OrionFlexBookingOffer copy(@NotNull String id, @NotNull LocalDate date, @NotNull LocalTime startTime, @NotNull LocalTime endTime, @NotNull OfferChangeStatusDTO changeStatus, @NotNull OfferStatusDTO status, @NotNull Set<OrionGuestModel> eligibleParty, @NotNull Set<OrionGuestModel> ineligibleParty) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            Intrinsics.checkNotNullParameter(changeStatus, "changeStatus");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(eligibleParty, "eligibleParty");
            Intrinsics.checkNotNullParameter(ineligibleParty, "ineligibleParty");
            return new OrionFlexBookingOffer(id, date, startTime, endTime, changeStatus, status, eligibleParty, ineligibleParty);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexBookingOffer)) {
                return false;
            }
            OrionFlexBookingOffer orionFlexBookingOffer = (OrionFlexBookingOffer) other;
            return Intrinsics.areEqual(this.id, orionFlexBookingOffer.id) && Intrinsics.areEqual(this.date, orionFlexBookingOffer.date) && Intrinsics.areEqual(this.startTime, orionFlexBookingOffer.startTime) && Intrinsics.areEqual(this.endTime, orionFlexBookingOffer.endTime) && this.changeStatus == orionFlexBookingOffer.changeStatus && this.status == orionFlexBookingOffer.status && Intrinsics.areEqual(this.eligibleParty, orionFlexBookingOffer.eligibleParty) && Intrinsics.areEqual(this.ineligibleParty, orionFlexBookingOffer.ineligibleParty);
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public OfferChangeStatusDTO getChangeStatus() {
            return this.changeStatus;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleParty() {
            return this.eligibleParty;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public LocalTime getEndTime() {
            return this.endTime;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleParty() {
            return this.ineligibleParty;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public LocalTime getStartTime() {
            return this.startTime;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public OfferStatusDTO getStatus() {
            return this.status;
        }

        public int hashCode() {
            return (((((((((((((this.id.hashCode() * 31) + this.date.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.changeStatus.hashCode()) * 31) + this.status.hashCode()) * 31) + this.eligibleParty.hashCode()) * 31) + this.ineligibleParty.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionFlexBookingOffer(id=" + this.id + ", date=" + this.date + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", changeStatus=" + this.changeStatus + ", status=" + this.status + ", eligibleParty=" + this.eligibleParty + ", ineligibleParty=" + this.ineligibleParty + ")";
        }
    }

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u00107\u001a\u00020\u0012HÆ\u0003J\t\u00108\u001a\u00020\u0012HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0017HÆ\u0003J\u0097\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020BHÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer$OrionSinglePurchaseOffer;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionOffer;", "id", "", "date", "Ljava/time/LocalDate;", "startTime", "Ljava/time/LocalTime;", "endTime", "changeStatus", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "status", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;", "eligibleParty", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "ineligibleParty", "pricePer", "", "totalPrice", "displayPricePer", "displayTotalPrice", "oneClickConfiguration", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOneClickConfiguration;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;Ljava/util/Set;Ljava/util/Set;FFLjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOneClickConfiguration;)V", "getId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "getChangeStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "getStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferStatusDTO;", "getEligibleParty", "()Ljava/util/Set;", "getIneligibleParty", "getPricePer", "()F", "getTotalPrice", "getDisplayPricePer", "getDisplayTotalPrice", "getOneClickConfiguration", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOneClickConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSinglePurchaseOffer extends OrionOffer {

        @NotNull
        private final OfferChangeStatusDTO changeStatus;

        @NotNull
        private final LocalDate date;

        @NotNull
        private final String displayPricePer;

        @NotNull
        private final String displayTotalPrice;

        @NotNull
        private final Set<OrionGuestModel> eligibleParty;

        @NotNull
        private final LocalTime endTime;

        @NotNull
        private final String id;

        @NotNull
        private final Set<OrionGuestModel> ineligibleParty;

        @NotNull
        private final OrionOneClickConfiguration oneClickConfiguration;
        private final float pricePer;

        @NotNull
        private final LocalTime startTime;

        @NotNull
        private final OfferStatusDTO status;
        private final float totalPrice;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrionSinglePurchaseOffer(@NotNull String str, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2, @NotNull OfferChangeStatusDTO offerChangeStatusDTO, @NotNull OfferStatusDTO offerStatusDTO, @NotNull Set<OrionGuestModel> set, @NotNull Set<OrionGuestModel> set2, float f, float f2, @NotNull String str2, @NotNull String str3, @NotNull OrionOneClickConfiguration orionOneClickConfiguration) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(localDate, "date");
            Intrinsics.checkNotNullParameter(localTime, "startTime");
            Intrinsics.checkNotNullParameter(localTime2, "endTime");
            Intrinsics.checkNotNullParameter(offerChangeStatusDTO, "changeStatus");
            Intrinsics.checkNotNullParameter(offerStatusDTO, "status");
            Intrinsics.checkNotNullParameter(set, "eligibleParty");
            Intrinsics.checkNotNullParameter(set2, "ineligibleParty");
            Intrinsics.checkNotNullParameter(str2, "displayPricePer");
            Intrinsics.checkNotNullParameter(str3, "displayTotalPrice");
            Intrinsics.checkNotNullParameter(orionOneClickConfiguration, "oneClickConfiguration");
            this.id = str;
            this.date = localDate;
            this.startTime = localTime;
            this.endTime = localTime2;
            this.changeStatus = offerChangeStatusDTO;
            this.status = offerStatusDTO;
            this.eligibleParty = set;
            this.ineligibleParty = set2;
            this.pricePer = f;
            this.totalPrice = f2;
            this.displayPricePer = str2;
            this.displayTotalPrice = str3;
            this.oneClickConfiguration = orionOneClickConfiguration;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionSinglePurchaseOffer copy$default(OrionSinglePurchaseOffer orionSinglePurchaseOffer, String str, LocalDate localDate, LocalTime localTime, LocalTime localTime2, OfferChangeStatusDTO offerChangeStatusDTO, OfferStatusDTO offerStatusDTO, Set set, Set set2, float f, float f2, String str2, String str3, OrionOneClickConfiguration orionOneClickConfiguration, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionSinglePurchaseOffer.id;
            }
            return orionSinglePurchaseOffer.copy(str, (i & 2) != 0 ? orionSinglePurchaseOffer.date : localDate, (i & 4) != 0 ? orionSinglePurchaseOffer.startTime : localTime, (i & 8) != 0 ? orionSinglePurchaseOffer.endTime : localTime2, (i & 16) != 0 ? orionSinglePurchaseOffer.changeStatus : offerChangeStatusDTO, (i & 32) != 0 ? orionSinglePurchaseOffer.status : offerStatusDTO, (i & 64) != 0 ? orionSinglePurchaseOffer.eligibleParty : set, (i & 128) != 0 ? orionSinglePurchaseOffer.ineligibleParty : set2, (i & 256) != 0 ? orionSinglePurchaseOffer.pricePer : f, (i & 512) != 0 ? orionSinglePurchaseOffer.totalPrice : f2, (i & NewHope.POLY_SIZE) != 0 ? orionSinglePurchaseOffer.displayPricePer : str2, (i & NewHope.SENDB_BYTES) != 0 ? orionSinglePurchaseOffer.displayTotalPrice : str3, (i & 4096) != 0 ? orionSinglePurchaseOffer.oneClickConfiguration : orionOneClickConfiguration);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final float getTotalPrice() {
            return this.totalPrice;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getDisplayPricePer() {
            return this.displayPricePer;
        }

        @NotNull
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getDisplayTotalPrice() {
            return this.displayTotalPrice;
        }

        @NotNull
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final OrionOneClickConfiguration getOneClickConfiguration() {
            return this.oneClickConfiguration;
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

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final float getPricePer() {
            return this.pricePer;
        }

        @NotNull
        public final OrionSinglePurchaseOffer copy(@NotNull String id, @NotNull LocalDate date, @NotNull LocalTime startTime, @NotNull LocalTime endTime, @NotNull OfferChangeStatusDTO changeStatus, @NotNull OfferStatusDTO status, @NotNull Set<OrionGuestModel> eligibleParty, @NotNull Set<OrionGuestModel> ineligibleParty, float pricePer, float totalPrice, @NotNull String displayPricePer, @NotNull String displayTotalPrice, @NotNull OrionOneClickConfiguration oneClickConfiguration) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            Intrinsics.checkNotNullParameter(changeStatus, "changeStatus");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(eligibleParty, "eligibleParty");
            Intrinsics.checkNotNullParameter(ineligibleParty, "ineligibleParty");
            Intrinsics.checkNotNullParameter(displayPricePer, "displayPricePer");
            Intrinsics.checkNotNullParameter(displayTotalPrice, "displayTotalPrice");
            Intrinsics.checkNotNullParameter(oneClickConfiguration, "oneClickConfiguration");
            return new OrionSinglePurchaseOffer(id, date, startTime, endTime, changeStatus, status, eligibleParty, ineligibleParty, pricePer, totalPrice, displayPricePer, displayTotalPrice, oneClickConfiguration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionSinglePurchaseOffer)) {
                return false;
            }
            OrionSinglePurchaseOffer orionSinglePurchaseOffer = (OrionSinglePurchaseOffer) other;
            return Intrinsics.areEqual(this.id, orionSinglePurchaseOffer.id) && Intrinsics.areEqual(this.date, orionSinglePurchaseOffer.date) && Intrinsics.areEqual(this.startTime, orionSinglePurchaseOffer.startTime) && Intrinsics.areEqual(this.endTime, orionSinglePurchaseOffer.endTime) && this.changeStatus == orionSinglePurchaseOffer.changeStatus && this.status == orionSinglePurchaseOffer.status && Intrinsics.areEqual(this.eligibleParty, orionSinglePurchaseOffer.eligibleParty) && Intrinsics.areEqual(this.ineligibleParty, orionSinglePurchaseOffer.ineligibleParty) && Float.compare(this.pricePer, orionSinglePurchaseOffer.pricePer) == 0 && Float.compare(this.totalPrice, orionSinglePurchaseOffer.totalPrice) == 0 && Intrinsics.areEqual(this.displayPricePer, orionSinglePurchaseOffer.displayPricePer) && Intrinsics.areEqual(this.displayTotalPrice, orionSinglePurchaseOffer.displayTotalPrice) && Intrinsics.areEqual(this.oneClickConfiguration, orionSinglePurchaseOffer.oneClickConfiguration);
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public OfferChangeStatusDTO getChangeStatus() {
            return this.changeStatus;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final String getDisplayPricePer() {
            return this.displayPricePer;
        }

        @NotNull
        public final String getDisplayTotalPrice() {
            return this.displayTotalPrice;
        }

        @NotNull
        public final Set<OrionGuestModel> getEligibleParty() {
            return this.eligibleParty;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public LocalTime getEndTime() {
            return this.endTime;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public String getId() {
            return this.id;
        }

        @NotNull
        public final Set<OrionGuestModel> getIneligibleParty() {
            return this.ineligibleParty;
        }

        @NotNull
        public final OrionOneClickConfiguration getOneClickConfiguration() {
            return this.oneClickConfiguration;
        }

        public final float getPricePer() {
            return this.pricePer;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public LocalTime getStartTime() {
            return this.startTime;
        }

        @Override // com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionOffer
        @NotNull
        public OfferStatusDTO getStatus() {
            return this.status;
        }

        public final float getTotalPrice() {
            return this.totalPrice;
        }

        public int hashCode() {
            return (((((((((((((((((((((((this.id.hashCode() * 31) + this.date.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.changeStatus.hashCode()) * 31) + this.status.hashCode()) * 31) + this.eligibleParty.hashCode()) * 31) + this.ineligibleParty.hashCode()) * 31) + Float.hashCode(this.pricePer)) * 31) + Float.hashCode(this.totalPrice)) * 31) + this.displayPricePer.hashCode()) * 31) + this.displayTotalPrice.hashCode()) * 31) + this.oneClickConfiguration.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionSinglePurchaseOffer(id=" + this.id + ", date=" + this.date + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", changeStatus=" + this.changeStatus + ", status=" + this.status + ", eligibleParty=" + this.eligibleParty + ", ineligibleParty=" + this.ineligibleParty + ", pricePer=" + this.pricePer + ", totalPrice=" + this.totalPrice + ", displayPricePer=" + this.displayPricePer + ", displayTotalPrice=" + this.displayTotalPrice + ", oneClickConfiguration=" + this.oneClickConfiguration + ")";
        }
    }

    public /* synthetic */ OrionOffer(DefaultConstructorMarker defaultConstructorMarker) {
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

    private OrionOffer() {
    }
}
