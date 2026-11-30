package com.disney.wdpro.dinecheckin.services.walkup.model;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineTimeStatus;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "Ljava/io/Serializable;", "reservationStatus", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineTimeStatus;", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "", CheckInServiceConstantsKt.BODY_RESERVATION_ID, "restaurantId", "waitTime", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "<init>", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineTimeStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;)V", "getReservationStatus", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineTimeStatus;", "getConfirmationNumber", "()Ljava/lang/String;", "getReservationId", "getRestaurantId", "getWaitTime", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddWalkUpResponse implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String confirmationNumber;

    @NotNull
    private final String reservationId;

    @NotNull
    private final DineTimeStatus reservationStatus;

    @NotNull
    private final String restaurantId;

    @NotNull
    private final LocationWaitTime waitTime;

    public AddWalkUpResponse(@NotNull DineTimeStatus dineTimeStatus, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull LocationWaitTime locationWaitTime) {
        Intrinsics.checkNotNullParameter(dineTimeStatus, "reservationStatus");
        Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        Intrinsics.checkNotNullParameter(str2, CheckInServiceConstantsKt.BODY_RESERVATION_ID);
        Intrinsics.checkNotNullParameter(str3, "restaurantId");
        Intrinsics.checkNotNullParameter(locationWaitTime, "waitTime");
        this.reservationStatus = dineTimeStatus;
        this.confirmationNumber = str;
        this.reservationId = str2;
        this.restaurantId = str3;
        this.waitTime = locationWaitTime;
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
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
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    public final LocationWaitTime getWaitTime() {
        return this.waitTime;
    }
}
