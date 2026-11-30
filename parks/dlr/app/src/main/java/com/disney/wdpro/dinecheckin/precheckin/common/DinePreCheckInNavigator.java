package com.disney.wdpro.dinecheckin.precheckin.common;

import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.support.permissions.s;
import jm.f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0010\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u001c\u0010\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInNavigator;", "Lcom/disney/wdpro/support/permissions/s;", "", "isLocationPermissionGranted", "()Z", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "", "navigateToReservation", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "navigateToLoading", "()V", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "subtitle", "headerTitle", "navigateToLocationServices", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "errorMessage", "navigateToError", "(Ljava/lang/String;)V", "restaurantId", "navigateToRestaurantDetail", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "navigateToCheckInFlow", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "navigateToWalkUpFlow", "navigateToRestaurantDetailsFlow", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DinePreCheckInNavigator extends s {
    static /* synthetic */ void navigateToError$default(DinePreCheckInNavigator dinePreCheckInNavigator, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToError");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        dinePreCheckInNavigator.navigateToError(str);
    }

    /* bridge */ /* synthetic */ default void denied(@NotNull f fVar) {
        super.denied(fVar);
    }

    /* bridge */ /* synthetic */ default void deniedPermanently(@NotNull f fVar) {
        super.deniedPermanently(fVar);
    }

    /* bridge */ /* synthetic */ default void granted(@NotNull f fVar) {
        super.granted(fVar);
    }

    boolean isLocationPermissionGranted();

    void navigateToCheckInFlow(@NotNull CheckInSession checkInSession);

    void navigateToError(@Nullable String errorMessage);

    void navigateToLoading();

    void navigateToLocationServices(@Nullable DiningItem diningItem, @NotNull String title, @NotNull String subtitle, @NotNull String headerTitle);

    void navigateToReservation(@NotNull DiningItem diningItem);

    void navigateToRestaurantDetail(@Nullable String restaurantId);

    void navigateToRestaurantDetailsFlow(@NotNull CheckInSession checkInSession);

    void navigateToWalkUpFlow(@NotNull CheckInSession checkInSession);
}
