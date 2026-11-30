package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BW\u00122\u0010\u0002\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0003j\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u0001`\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR=\u0010\u0002\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0003j\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "Ljava/io/Serializable;", "links", "Ljava/util/ArrayList;", "", "", "Lkotlin/collections/ArrayList;", "guestInfo", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/GuestInfo;", CheckInServiceConstantsKt.PROPERTY_RESERVATION_DETAILS, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/ReservationDetails;", "checkinDetails", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInDetails;", "<init>", "(Ljava/util/ArrayList;Lcom/disney/wdpro/dinecheckin/services/checkin/model/GuestInfo;Lcom/disney/wdpro/dinecheckin/services/checkin/model/ReservationDetails;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInDetails;)V", "getLinks", "()Ljava/util/ArrayList;", "getGuestInfo", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/GuestInfo;", "getReservationDetails", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/ReservationDetails;", "getCheckinDetails", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInDetails;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInStatusResponse implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final CheckInDetails checkinDetails;

    @Nullable
    private final GuestInfo guestInfo;

    @Nullable
    private final ArrayList<Map<String, String>> links;

    @Nullable
    private final ReservationDetails reservationDetails;

    public CheckInStatusResponse(@Nullable ArrayList<Map<String, String>> arrayList, @Nullable GuestInfo guestInfo, @Nullable ReservationDetails reservationDetails, @NotNull CheckInDetails checkInDetails) {
        Intrinsics.checkNotNullParameter(checkInDetails, "checkinDetails");
        this.links = arrayList;
        this.guestInfo = guestInfo;
        this.reservationDetails = reservationDetails;
        this.checkinDetails = checkInDetails;
    }

    @NotNull
    public final CheckInDetails getCheckinDetails() {
        return this.checkinDetails;
    }

    @Nullable
    public final GuestInfo getGuestInfo() {
        return this.guestInfo;
    }

    @Nullable
    public final ArrayList<Map<String, String>> getLinks() {
        return this.links;
    }

    @Nullable
    public final ReservationDetails getReservationDetails() {
        return this.reservationDetails;
    }
}
