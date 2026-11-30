package com.disney.wdpro.dinecheckin.service.manager.reservation;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationManager;", "", "shouldDisplayCheckInCta", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "", "getCheckInCtaLink", "fetchWalkUpReservation", "Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationWalkUpCard;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DiningReservationManager {
    @Nullable
    DiningReservationWalkUpCard fetchWalkUpReservation();

    @Nullable
    String getCheckInCtaLink(@NotNull String confirmationNumber);

    boolean shouldDisplayCheckInCta(@NotNull String confirmationNumber);
}
