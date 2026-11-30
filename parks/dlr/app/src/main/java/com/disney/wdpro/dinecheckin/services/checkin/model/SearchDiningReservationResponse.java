package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001BG\u0012.\u0010\u0002\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR9\u0010\u0002\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;", "Ljava/io/Serializable;", "links", "Ljava/util/ArrayList;", "", "", "Lkotlin/collections/ArrayList;", "guestInfo", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/GuestInfo;", CheckInServiceConstantsKt.PROPERTY_RESERVATION_DETAILS, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationDetails;", "<init>", "(Ljava/util/ArrayList;Lcom/disney/wdpro/dinecheckin/services/checkin/model/GuestInfo;Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationDetails;)V", "getLinks", "()Ljava/util/ArrayList;", "getGuestInfo", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/GuestInfo;", "getReservationDetails", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationDetails;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SearchDiningReservationResponse implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final GuestInfo guestInfo;

    @NotNull
    private final ArrayList<Map<String, String>> links;

    @NotNull
    private final SearchDiningReservationDetails reservationDetails;

    public SearchDiningReservationResponse(@NotNull ArrayList<Map<String, String>> arrayList, @NotNull GuestInfo guestInfo, @NotNull SearchDiningReservationDetails searchDiningReservationDetails) {
        Intrinsics.checkNotNullParameter(arrayList, "links");
        Intrinsics.checkNotNullParameter(guestInfo, "guestInfo");
        Intrinsics.checkNotNullParameter(searchDiningReservationDetails, CheckInServiceConstantsKt.PROPERTY_RESERVATION_DETAILS);
        this.links = arrayList;
        this.guestInfo = guestInfo;
        this.reservationDetails = searchDiningReservationDetails;
    }

    @NotNull
    public final GuestInfo getGuestInfo() {
        return this.guestInfo;
    }

    @NotNull
    public final ArrayList<Map<String, String>> getLinks() {
        return this.links;
    }

    @NotNull
    public final SearchDiningReservationDetails getReservationDetails() {
        return this.reservationDetails;
    }
}
