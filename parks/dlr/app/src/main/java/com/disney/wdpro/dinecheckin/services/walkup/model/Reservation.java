package com.disney.wdpro.dinecheckin.services.walkup.model;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineTimeStatus;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "Ljava/io/Serializable;", CheckInServiceConstantsKt.BODY_RESERVATION_ID, "", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "reservationStatus", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineTimeStatus;", "restaurantId", "reservationCreationDateTime", "reservationTime", "partySize", "", "quotedWaitTime", "waitTime", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "links", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineTimeStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;Ljava/util/Map;)V", "getReservationId", "()Ljava/lang/String;", "getConfirmationNumber", "getReservationStatus", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineTimeStatus;", "getRestaurantId", "getReservationCreationDateTime", "getReservationTime", "getPartySize", "()I", "getQuotedWaitTime", "getWaitTime", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "getLinks", "()Ljava/util/Map;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Reservation implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final String confirmationNumber;

    @Nullable
    private final Map<String, String> links;
    private final int partySize;

    @NotNull
    private final String quotedWaitTime;

    @NotNull
    private final String reservationCreationDateTime;

    @NotNull
    private final String reservationId;

    @NotNull
    private final DineTimeStatus reservationStatus;

    @NotNull
    private final String reservationTime;

    @NotNull
    private final String restaurantId;

    @NotNull
    private final LocationWaitTime waitTime;

    public Reservation(@NotNull String str, @NotNull String str2, @NotNull DineTimeStatus dineTimeStatus, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, @NotNull String str6, @NotNull LocationWaitTime locationWaitTime, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.BODY_RESERVATION_ID);
        Intrinsics.checkNotNullParameter(str2, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        Intrinsics.checkNotNullParameter(dineTimeStatus, "reservationStatus");
        Intrinsics.checkNotNullParameter(str3, "restaurantId");
        Intrinsics.checkNotNullParameter(str4, "reservationCreationDateTime");
        Intrinsics.checkNotNullParameter(str5, "reservationTime");
        Intrinsics.checkNotNullParameter(str6, "quotedWaitTime");
        Intrinsics.checkNotNullParameter(locationWaitTime, "waitTime");
        this.reservationId = str;
        this.confirmationNumber = str2;
        this.reservationStatus = dineTimeStatus;
        this.restaurantId = str3;
        this.reservationCreationDateTime = str4;
        this.reservationTime = str5;
        this.partySize = i;
        this.quotedWaitTime = str6;
        this.waitTime = locationWaitTime;
        this.links = map;
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final Map<String, String> getLinks() {
        return this.links;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getQuotedWaitTime() {
        return this.quotedWaitTime;
    }

    @NotNull
    public final String getReservationCreationDateTime() {
        return this.reservationCreationDateTime;
    }

    @NotNull
    public final String getReservationId() {
        return this.reservationId;
    }

    @NotNull
    public final DineTimeStatus getReservationStatus() {
        return this.reservationStatus;
    }

    @NotNull
    public final String getReservationTime() {
        return this.reservationTime;
    }

    @NotNull
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    public final LocationWaitTime getWaitTime() {
        return this.waitTime;
    }
}
