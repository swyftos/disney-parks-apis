package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0007\u001a\u00020\u0004*\u0004\u0018\u00010\u0002\u001a\f\u0010\b\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\t\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\n"}, d2 = {"isAutoSelectArrivalWindow", "", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/GetFacilitySettingsResponse;", "getDistanceInMeters", "", "geolocationValidationEnabled", "byPassGeolocationEnabled", "getGifLoopCount", "inventoryCheckEnabled", "isImHereDoubleConfirmEnabled", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class GetFacilitySettingsResponseKt {
    public static final boolean byPassGeolocationEnabled(@Nullable GetFacilitySettingsResponse getFacilitySettingsResponse) {
        Boolean enableQRCodeBypassForGeolocationValidation;
        if (getFacilitySettingsResponse == null || (enableQRCodeBypassForGeolocationValidation = getFacilitySettingsResponse.getEnableQRCodeBypassForGeolocationValidation()) == null) {
            return false;
        }
        return enableQRCodeBypassForGeolocationValidation.booleanValue();
    }

    public static final boolean geolocationValidationEnabled(@Nullable GetFacilitySettingsResponse getFacilitySettingsResponse) {
        Boolean enableGeolocationValidation;
        if (getFacilitySettingsResponse == null || (enableGeolocationValidation = getFacilitySettingsResponse.getEnableGeolocationValidation()) == null) {
            return false;
        }
        return enableGeolocationValidation.booleanValue();
    }

    public static final int getDistanceInMeters(@Nullable GetFacilitySettingsResponse getFacilitySettingsResponse) {
        Integer distanceInMeters;
        if (getFacilitySettingsResponse == null || (distanceInMeters = getFacilitySettingsResponse.getDistanceInMeters()) == null) {
            return 0;
        }
        return distanceInMeters.intValue();
    }

    public static final int getGifLoopCount(@Nullable GetFacilitySettingsResponse getFacilitySettingsResponse) {
        Integer gifLoopCount;
        if (getFacilitySettingsResponse == null || (gifLoopCount = getFacilitySettingsResponse.getGifLoopCount()) == null) {
            return -1;
        }
        return gifLoopCount.intValue();
    }

    public static final boolean inventoryCheckEnabled(@Nullable GetFacilitySettingsResponse getFacilitySettingsResponse) {
        if (getFacilitySettingsResponse != null) {
            return Intrinsics.areEqual(getFacilitySettingsResponse.getInventoryCheck(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean isAutoSelectArrivalWindow(@Nullable GetFacilitySettingsResponse getFacilitySettingsResponse) {
        Boolean autoSelectArrivalWindow;
        if (getFacilitySettingsResponse == null || (autoSelectArrivalWindow = getFacilitySettingsResponse.getAutoSelectArrivalWindow()) == null) {
            return false;
        }
        return autoSelectArrivalWindow.booleanValue();
    }

    public static final boolean isImHereDoubleConfirmEnabled(@Nullable GetFacilitySettingsResponse getFacilitySettingsResponse) {
        if (getFacilitySettingsResponse != null) {
            return Intrinsics.areEqual(getFacilitySettingsResponse.getEnablePopupModal(), Boolean.TRUE);
        }
        return false;
    }
}
