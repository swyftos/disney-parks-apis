package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001f¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationDetails;", "Ljava/io/Serializable;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "travelPlanId", "bookingDate", CheckInServiceConstantsKt.QUERY_PARAM_RESERVATION_DATE_TIME, EventConstantsKt.CHECK_IN_STATUS, "partySize", "", "partyMix", "", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/PartyMix;", "locationId", "product", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/BookableProduct;", "specialNeeds", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SpecialNeeds;", EventConstantsKt.CHECK_IN_ALLERGIES, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/Allergy;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/BookableProduct;Ljava/util/List;Ljava/util/List;)V", "getReservationNumber", "()Ljava/lang/String;", "getTravelPlanId", "getBookingDate", "getReservationDate", "getStatus", "getPartySize", "()I", "getPartyMix", "()Ljava/util/List;", "getLocationId", "getProduct", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/BookableProduct;", "getSpecialNeeds", "getAllergies", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SearchDiningReservationDetails implements Serializable {
    public static final int $stable = 8;

    @Nullable
    private final List<Allergy> allergies;

    @NotNull
    private final String bookingDate;

    @NotNull
    private final String locationId;

    @NotNull
    private final List<PartyMix> partyMix;
    private final int partySize;

    @NotNull
    private final BookableProduct product;

    @NotNull
    private final String reservationDate;

    @NotNull
    private final String reservationNumber;

    @Nullable
    private final List<SpecialNeeds> specialNeeds;

    @NotNull
    private final String status;

    @Nullable
    private final String travelPlanId;

    public SearchDiningReservationDetails(@NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, @NotNull List<PartyMix> list, @NotNull String str6, @NotNull BookableProduct bookableProduct, @Nullable List<SpecialNeeds> list2, @Nullable List<Allergy> list3) {
        Intrinsics.checkNotNullParameter(str, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
        Intrinsics.checkNotNullParameter(str3, "bookingDate");
        Intrinsics.checkNotNullParameter(str4, CheckInServiceConstantsKt.QUERY_PARAM_RESERVATION_DATE_TIME);
        Intrinsics.checkNotNullParameter(str5, EventConstantsKt.CHECK_IN_STATUS);
        Intrinsics.checkNotNullParameter(list, "partyMix");
        Intrinsics.checkNotNullParameter(str6, "locationId");
        Intrinsics.checkNotNullParameter(bookableProduct, "product");
        this.reservationNumber = str;
        this.travelPlanId = str2;
        this.bookingDate = str3;
        this.reservationDate = str4;
        this.status = str5;
        this.partySize = i;
        this.partyMix = list;
        this.locationId = str6;
        this.product = bookableProduct;
        this.specialNeeds = list2;
        this.allergies = list3;
    }

    @Nullable
    public final List<Allergy> getAllergies() {
        return this.allergies;
    }

    @NotNull
    public final String getBookingDate() {
        return this.bookingDate;
    }

    @NotNull
    public final String getLocationId() {
        return this.locationId;
    }

    @NotNull
    public final List<PartyMix> getPartyMix() {
        return this.partyMix;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final BookableProduct getProduct() {
        return this.product;
    }

    @NotNull
    public final String getReservationDate() {
        return this.reservationDate;
    }

    @NotNull
    public final String getReservationNumber() {
        return this.reservationNumber;
    }

    @Nullable
    public final List<SpecialNeeds> getSpecialNeeds() {
        return this.specialNeeds;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getTravelPlanId() {
        return this.travelPlanId;
    }
}
