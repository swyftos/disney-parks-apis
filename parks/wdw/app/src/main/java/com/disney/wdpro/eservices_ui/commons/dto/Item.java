package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.service.model.itinerary.Link;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.OlciEligibility;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\f\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\f\u0012\u0006\u0010\u001a\u001a\u00020\f\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\u0015\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\fHÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0013HÆ\u0003J\t\u0010D\u001a\u00020\fHÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\fHÆ\u0003J\t\u0010H\u001a\u00020\fHÆ\u0003J\t\u0010I\u001a\u00020\u001cHÆ\u0003JÑ\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u001cHÆ\u0001J\u0013\u0010K\u001a\u00020\f2\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010(R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0014\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0011\u0010\u0019\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(R\u0011\u0010\u001a\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b5\u0010(R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006P"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/Item;", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "", "type", "startDateTime", "Ljava/util/Date;", "endDateTime", "links", "", "Lcom/disney/wdpro/service/model/itinerary/Link;", "manageable", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, EventConstantsKt.CHECK_IN_STATUS, "externalConfirmationNumber", "travelPlanId", "olciEligibility", "Lcom/disney/wdpro/service/model/resort/OlciEligibility;", "hasDME", "accommodations", "", "Lcom/disney/wdpro/service/model/resort/Accommodation;", "ownerId", "balanceDue", "batched", "travelAgency", "Lcom/disney/wdpro/eservices_ui/commons/dto/Agency;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/disney/wdpro/service/model/resort/OlciEligibility;ZLjava/util/List;Ljava/lang/String;ZZLcom/disney/wdpro/eservices_ui/commons/dto/Agency;)V", "getId", "()Ljava/lang/String;", "getType", "getStartDateTime", "()Ljava/util/Date;", "getEndDateTime", "getLinks", "()Ljava/util/Map;", "getManageable", "()Z", "getReservationNumber", "getConfirmationNumber", "getStatus", "getExternalConfirmationNumber", "getTravelPlanId", "getOlciEligibility", "()Lcom/disney/wdpro/service/model/resort/OlciEligibility;", "getHasDME", "getAccommodations", "()Ljava/util/List;", "getOwnerId", "getBalanceDue", "getBatched", "getTravelAgency", "()Lcom/disney/wdpro/eservices_ui/commons/dto/Agency;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Item {

    @NotNull
    private final List<Accommodation> accommodations;
    private final boolean balanceDue;
    private final boolean batched;

    @NotNull
    private final String confirmationNumber;

    @NotNull
    private final Date endDateTime;
    private final boolean externalConfirmationNumber;
    private final boolean hasDME;

    @NotNull
    private final String id;

    @NotNull
    private final Map<String, Link> links;
    private final boolean manageable;

    @NotNull
    private final OlciEligibility olciEligibility;

    @NotNull
    private final String ownerId;

    @Nullable
    private final String reservationNumber;

    @NotNull
    private final Date startDateTime;

    @NotNull
    private final String status;

    @NotNull
    private final Agency travelAgency;

    @NotNull
    private final String travelPlanId;

    @NotNull
    private final String type;

    public Item(@NotNull String str, @NotNull String str2, @NotNull Date date, @NotNull Date date2, @NotNull Map<String, ? extends Link> map, boolean z, @Nullable String str3, @NotNull String str4, @NotNull String str5, boolean z2, @NotNull String str6, @NotNull OlciEligibility olciEligibility, boolean z3, @NotNull List<? extends Accommodation> list, @NotNull String str7, boolean z4, boolean z5, @NotNull Agency agency) {
        Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(date, "startDateTime");
        Intrinsics.checkNotNullParameter(date2, "endDateTime");
        Intrinsics.checkNotNullParameter(map, "links");
        Intrinsics.checkNotNullParameter(str4, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        Intrinsics.checkNotNullParameter(str5, EventConstantsKt.CHECK_IN_STATUS);
        Intrinsics.checkNotNullParameter(str6, "travelPlanId");
        Intrinsics.checkNotNullParameter(olciEligibility, "olciEligibility");
        Intrinsics.checkNotNullParameter(list, "accommodations");
        Intrinsics.checkNotNullParameter(str7, "ownerId");
        Intrinsics.checkNotNullParameter(agency, "travelAgency");
        this.id = str;
        this.type = str2;
        this.startDateTime = date;
        this.endDateTime = date2;
        this.links = map;
        this.manageable = z;
        this.reservationNumber = str3;
        this.confirmationNumber = str4;
        this.status = str5;
        this.externalConfirmationNumber = z2;
        this.travelPlanId = str6;
        this.olciEligibility = olciEligibility;
        this.hasDME = z3;
        this.accommodations = list;
        this.ownerId = str7;
        this.balanceDue = z4;
        this.batched = z5;
        this.travelAgency = agency;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Item copy$default(Item item, String str, String str2, Date date, Date date2, Map map, boolean z, String str3, String str4, String str5, boolean z2, String str6, OlciEligibility olciEligibility, boolean z3, List list, String str7, boolean z4, boolean z5, Agency agency, int i, Object obj) {
        Agency agency2;
        boolean z6;
        String str8 = (i & 1) != 0 ? item.id : str;
        String str9 = (i & 2) != 0 ? item.type : str2;
        Date date3 = (i & 4) != 0 ? item.startDateTime : date;
        Date date4 = (i & 8) != 0 ? item.endDateTime : date2;
        Map map2 = (i & 16) != 0 ? item.links : map;
        boolean z7 = (i & 32) != 0 ? item.manageable : z;
        String str10 = (i & 64) != 0 ? item.reservationNumber : str3;
        String str11 = (i & 128) != 0 ? item.confirmationNumber : str4;
        String str12 = (i & 256) != 0 ? item.status : str5;
        boolean z8 = (i & 512) != 0 ? item.externalConfirmationNumber : z2;
        String str13 = (i & 1024) != 0 ? item.travelPlanId : str6;
        OlciEligibility olciEligibility2 = (i & 2048) != 0 ? item.olciEligibility : olciEligibility;
        boolean z9 = (i & 4096) != 0 ? item.hasDME : z3;
        List list2 = (i & 8192) != 0 ? item.accommodations : list;
        String str14 = str8;
        String str15 = (i & 16384) != 0 ? item.ownerId : str7;
        boolean z10 = (i & 32768) != 0 ? item.balanceDue : z4;
        boolean z11 = (i & 65536) != 0 ? item.batched : z5;
        if ((i & 131072) != 0) {
            z6 = z11;
            agency2 = item.travelAgency;
        } else {
            agency2 = agency;
            z6 = z11;
        }
        return item.copy(str14, str9, date3, date4, map2, z7, str10, str11, str12, z8, str13, olciEligibility2, z9, list2, str15, z10, z6, agency2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getExternalConfirmationNumber() {
        return this.externalConfirmationNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTravelPlanId() {
        return this.travelPlanId;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final OlciEligibility getOlciEligibility() {
        return this.olciEligibility;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getHasDME() {
        return this.hasDME;
    }

    @NotNull
    public final List<Accommodation> component14() {
        return this.accommodations;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getOwnerId() {
        return this.ownerId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getBalanceDue() {
        return this.balanceDue;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getBatched() {
        return this.batched;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Agency getTravelAgency() {
        return this.travelAgency;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final Map<String, Link> component5() {
        return this.links;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getManageable() {
        return this.manageable;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReservationNumber() {
        return this.reservationNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final Item copy(@NotNull String id, @NotNull String type, @NotNull Date startDateTime, @NotNull Date endDateTime, @NotNull Map<String, ? extends Link> links, boolean manageable, @Nullable String reservationNumber, @NotNull String confirmationNumber, @NotNull String status, boolean externalConfirmationNumber, @NotNull String travelPlanId, @NotNull OlciEligibility olciEligibility, boolean hasDME, @NotNull List<? extends Accommodation> accommodations, @NotNull String ownerId, boolean balanceDue, boolean batched, @NotNull Agency travelAgency) {
        Intrinsics.checkNotNullParameter(id, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        Intrinsics.checkNotNullParameter(status, EventConstantsKt.CHECK_IN_STATUS);
        Intrinsics.checkNotNullParameter(travelPlanId, "travelPlanId");
        Intrinsics.checkNotNullParameter(olciEligibility, "olciEligibility");
        Intrinsics.checkNotNullParameter(accommodations, "accommodations");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(travelAgency, "travelAgency");
        return new Item(id, type, startDateTime, endDateTime, links, manageable, reservationNumber, confirmationNumber, status, externalConfirmationNumber, travelPlanId, olciEligibility, hasDME, accommodations, ownerId, balanceDue, batched, travelAgency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Item)) {
            return false;
        }
        Item item = (Item) other;
        return Intrinsics.areEqual(this.id, item.id) && Intrinsics.areEqual(this.type, item.type) && Intrinsics.areEqual(this.startDateTime, item.startDateTime) && Intrinsics.areEqual(this.endDateTime, item.endDateTime) && Intrinsics.areEqual(this.links, item.links) && this.manageable == item.manageable && Intrinsics.areEqual(this.reservationNumber, item.reservationNumber) && Intrinsics.areEqual(this.confirmationNumber, item.confirmationNumber) && Intrinsics.areEqual(this.status, item.status) && this.externalConfirmationNumber == item.externalConfirmationNumber && Intrinsics.areEqual(this.travelPlanId, item.travelPlanId) && Intrinsics.areEqual(this.olciEligibility, item.olciEligibility) && this.hasDME == item.hasDME && Intrinsics.areEqual(this.accommodations, item.accommodations) && Intrinsics.areEqual(this.ownerId, item.ownerId) && this.balanceDue == item.balanceDue && this.batched == item.batched && Intrinsics.areEqual(this.travelAgency, item.travelAgency);
    }

    @NotNull
    public final List<Accommodation> getAccommodations() {
        return this.accommodations;
    }

    public final boolean getBalanceDue() {
        return this.balanceDue;
    }

    public final boolean getBatched() {
        return this.batched;
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final Date getEndDateTime() {
        return this.endDateTime;
    }

    public final boolean getExternalConfirmationNumber() {
        return this.externalConfirmationNumber;
    }

    public final boolean getHasDME() {
        return this.hasDME;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final Map<String, Link> getLinks() {
        return this.links;
    }

    public final boolean getManageable() {
        return this.manageable;
    }

    @NotNull
    public final OlciEligibility getOlciEligibility() {
        return this.olciEligibility;
    }

    @NotNull
    public final String getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final String getReservationNumber() {
        return this.reservationNumber;
    }

    @NotNull
    public final Date getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final Agency getTravelAgency() {
        return this.travelAgency;
    }

    @NotNull
    public final String getTravelPlanId() {
        return this.travelPlanId;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode()) * 31) + this.links.hashCode()) * 31) + Boolean.hashCode(this.manageable)) * 31;
        String str = this.reservationNumber;
        return ((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.confirmationNumber.hashCode()) * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.externalConfirmationNumber)) * 31) + this.travelPlanId.hashCode()) * 31) + this.olciEligibility.hashCode()) * 31) + Boolean.hashCode(this.hasDME)) * 31) + this.accommodations.hashCode()) * 31) + this.ownerId.hashCode()) * 31) + Boolean.hashCode(this.balanceDue)) * 31) + Boolean.hashCode(this.batched)) * 31) + this.travelAgency.hashCode();
    }

    @NotNull
    public String toString() {
        return "Item(id=" + this.id + ", type=" + this.type + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", links=" + this.links + ", manageable=" + this.manageable + ", reservationNumber=" + this.reservationNumber + ", confirmationNumber=" + this.confirmationNumber + ", status=" + this.status + ", externalConfirmationNumber=" + this.externalConfirmationNumber + ", travelPlanId=" + this.travelPlanId + ", olciEligibility=" + this.olciEligibility + ", hasDME=" + this.hasDME + ", accommodations=" + this.accommodations + ", ownerId=" + this.ownerId + ", balanceDue=" + this.balanceDue + ", batched=" + this.batched + ", travelAgency=" + this.travelAgency + ")";
    }
}
