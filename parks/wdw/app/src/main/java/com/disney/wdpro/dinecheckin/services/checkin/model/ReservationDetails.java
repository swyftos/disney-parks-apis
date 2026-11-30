package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/ReservationDetails;", "Ljava/io/Serializable;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", EventConstantsKt.CHECK_IN_STATUS, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineTimeStatus;", "partySize", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineTimeStatus;I)V", "getReservationNumber", "()Ljava/lang/String;", "getStatus", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineTimeStatus;", "getPartySize", "()I", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationDetails implements Serializable {
    public static final int $stable = 0;
    private final int partySize;

    @NotNull
    private final String reservationNumber;

    @NotNull
    private final DineTimeStatus status;

    public ReservationDetails(@NotNull String str, @NotNull DineTimeStatus dineTimeStatus, int i) {
        Intrinsics.checkNotNullParameter(str, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
        Intrinsics.checkNotNullParameter(dineTimeStatus, EventConstantsKt.CHECK_IN_STATUS);
        this.reservationNumber = str;
        this.status = dineTimeStatus;
        this.partySize = i;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getReservationNumber() {
        return this.reservationNumber;
    }

    @NotNull
    public final DineTimeStatus getStatus() {
        return this.status;
    }
}
