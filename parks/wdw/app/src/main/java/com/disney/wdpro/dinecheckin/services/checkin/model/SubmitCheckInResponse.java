package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInResponse;", "Ljava/io/Serializable;", "checkinReservationNumber", "", "checkinReservationStatus", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCheckinReservationNumber", "()Ljava/lang/String;", "getCheckinReservationStatus", "getReservationNumber", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SubmitCheckInResponse implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String checkinReservationNumber;

    @NotNull
    private final String checkinReservationStatus;

    @NotNull
    private final String reservationNumber;

    public SubmitCheckInResponse(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "checkinReservationNumber");
        Intrinsics.checkNotNullParameter(str2, "checkinReservationStatus");
        Intrinsics.checkNotNullParameter(str3, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
        this.checkinReservationNumber = str;
        this.checkinReservationStatus = str2;
        this.reservationNumber = str3;
    }

    @NotNull
    public final String getCheckinReservationNumber() {
        return this.checkinReservationNumber;
    }

    @NotNull
    public final String getCheckinReservationStatus() {
        return this.checkinReservationStatus;
    }

    @NotNull
    public final String getReservationNumber() {
        return this.reservationNumber;
    }
}
