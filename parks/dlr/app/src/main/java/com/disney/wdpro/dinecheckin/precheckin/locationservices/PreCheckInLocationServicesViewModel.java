package com.disney.wdpro.dinecheckin.precheckin.locationservices;

import androidx.lifecycle.r1;
import com.disney.wdpro.dinecheckin.analytics.CheckInAnalyticsHelper;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivityNavigator;
import com.disney.wdpro.service.model.dining.DiningItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0010J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/locationservices/PreCheckInLocationServicesViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivityNavigator;", "navigator", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;", "checkInAnalyticsHelper", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "eventRecorder", "<init>", "(Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivityNavigator;Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;)V", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "", "toReservationDetail", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "navigateToLoading", "()V", "trackEnableLocationServiceAction", "", "alertMessage", "trackNotSoFastState", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;)V", "recordPermissionDisabledEvent", "recordPermissionEnabledEvent", "recordPermissionDeniedEvent", "Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivityNavigator;", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PreCheckInLocationServicesViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final CheckInAnalyticsHelper checkInAnalyticsHelper;

    @Nullable
    private DiningItem diningItem;

    @NotNull
    private final DineCheckInGeolocationEventRecorder eventRecorder;

    @NotNull
    private final DinePreCheckInActivityNavigator navigator;

    @Inject
    public PreCheckInLocationServicesViewModel(@NotNull DinePreCheckInActivityNavigator dinePreCheckInActivityNavigator, @NotNull CheckInAnalyticsHelper checkInAnalyticsHelper, @NotNull DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder) {
        Intrinsics.checkNotNullParameter(dinePreCheckInActivityNavigator, "navigator");
        Intrinsics.checkNotNullParameter(checkInAnalyticsHelper, "checkInAnalyticsHelper");
        Intrinsics.checkNotNullParameter(dineCheckInGeolocationEventRecorder, "eventRecorder");
        this.navigator = dinePreCheckInActivityNavigator;
        this.checkInAnalyticsHelper = checkInAnalyticsHelper;
        this.eventRecorder = dineCheckInGeolocationEventRecorder;
    }

    public final void navigateToLoading() {
        this.navigator.navigateToLoading();
    }

    public final void recordPermissionDeniedEvent() {
        DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder = this.eventRecorder;
        DiningItem diningItem = this.diningItem;
        String facilityId = diningItem != null ? diningItem.getFacilityId() : null;
        if (facilityId == null) {
            facilityId = "";
        }
        dineCheckInGeolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.PermissionDenied(null, null, facilityId, 3, null));
    }

    public final void recordPermissionDisabledEvent() {
        DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder = this.eventRecorder;
        DiningItem diningItem = this.diningItem;
        String facilityId = diningItem != null ? diningItem.getFacilityId() : null;
        if (facilityId == null) {
            facilityId = "";
        }
        dineCheckInGeolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.LocationDisabled(null, null, facilityId, 3, null));
    }

    public final void recordPermissionEnabledEvent() {
        DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder = this.eventRecorder;
        DiningItem diningItem = this.diningItem;
        String facilityId = diningItem != null ? diningItem.getFacilityId() : null;
        if (facilityId == null) {
            facilityId = "";
        }
        dineCheckInGeolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.LocationEnabled(null, null, facilityId, 3, null));
    }

    public final void toReservationDetail(@NotNull DiningItem diningItem) {
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        this.navigator.navigateToReservation(diningItem);
    }

    public final void trackEnableLocationServiceAction() {
        this.checkInAnalyticsHelper.trackActionEnableLocationServices();
    }

    public final void trackNotSoFastState(@Nullable DiningItem diningItem, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        this.diningItem = diningItem;
        this.checkInAnalyticsHelper.trackNotSoFastState(diningItem, alertMessage);
    }
}
