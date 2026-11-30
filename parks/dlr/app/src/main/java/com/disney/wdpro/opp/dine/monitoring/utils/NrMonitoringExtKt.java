package com.disney.wdpro.opp.dine.monitoring.utils;

import com.disney.wdpro.fnb.commons.geolocation.o;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.opp.dine.common.DinePlanStatus;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderPickupGeolocation;
import com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "", "mapToEvent", "(Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;)Ljava/lang/String;", "", "toOrderStateLabel", "(Ljava/lang/Integer;)Ljava/lang/String;", "Lcom/disney/wdpro/fnb/commons/geolocation/o;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidationErrorType;", "toGeofenceValidationErrorType", "(Lcom/disney/wdpro/fnb/commons/geolocation/o;)Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidationErrorType;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "", "configuredRadiusMeters", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)Ljava/lang/Double;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class NrMonitoringExtKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[o.values().length];
            try {
                iArr[o.TOO_FAR_AWAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.LOCATION_SERVICES_DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o.PRECISE_LOCATION_DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public static final Double configuredRadiusMeters(@Nullable OppOrder oppOrder) {
        OrderPickupGeolocation orderPickupGeolocationFromOppOrder = OrderPickupGeolocation.INSTANCE.fromOppOrder(oppOrder);
        if (orderPickupGeolocationFromOppOrder == null) {
            return null;
        }
        return Double.valueOf(orderPickupGeolocationFromOppOrder.getDistanceMeters());
    }

    @NotNull
    public static final String mapToEvent(@Nullable DinePlanStatus dinePlanStatus) {
        if (dinePlanStatus == null) {
            return "unknown";
        }
        int dinePlanGuestStatus = dinePlanStatus.getDinePlanGuestStatus();
        int dinePlanFacilityStatus = dinePlanStatus.getDinePlanFacilityStatus();
        if (dinePlanGuestStatus == 4) {
            return "accepted";
        }
        if (dinePlanGuestStatus == 0) {
            return "unknown";
        }
        if (dinePlanGuestStatus == 1) {
            return "none";
        }
        if (dinePlanGuestStatus == 2) {
            return "zeroBalance";
        }
        if (dinePlanGuestStatus == 3) {
            return "denied";
        }
        return dinePlanFacilityStatus == 1 ? "doubleEntitlement" : "unknown";
    }

    @NotNull
    public static final WasabiFoodPodEventRecorder.GeofenceValidationErrorType toGeofenceValidationErrorType(@Nullable o oVar) {
        int i = oVar == null ? -1 : WhenMappings.$EnumSwitchMapping$0[oVar.ordinal()];
        if (i == 1) {
            return WasabiFoodPodEventRecorder.GeofenceValidationErrorType.NOT_IN_RANGE;
        }
        if (i != 2) {
            return i != 3 ? WasabiFoodPodEventRecorder.GeofenceValidationErrorType.SERVICE : WasabiFoodPodEventRecorder.GeofenceValidationErrorType.PRECISE_LOCATION_OFF;
        }
        return WasabiFoodPodEventRecorder.GeofenceValidationErrorType.LOCATION_SERVICES_OFF;
    }

    @NotNull
    public static final String toOrderStateLabel(@Nullable Integer num) {
        if (num != null && num.intValue() == 1) {
            return "Placed";
        }
        if (num != null && num.intValue() == 2) {
            return "Being prepared";
        }
        if (num != null && num.intValue() == 3) {
            return "Ready for pickup";
        }
        if (num != null && num.intValue() == 4) {
            return "Fulfilled";
        }
        if (num != null && num.intValue() == 6) {
            return "Canceled";
        }
        if (num != null && num.intValue() == 7) {
            return "Refunded";
        }
        if (num != null && num.intValue() == 8) {
            return "Partially refunded";
        }
        if (num != null && num.intValue() == 9) {
            return "Refund failed";
        }
        if (num != null && num.intValue() == 10) {
            return "Settlement failed";
        }
        return (num != null && num.intValue() == 11) ? "Not collected" : OrionExperienceAnalyticsConstants.VALUE_PAGE_VARIANT_UNKNOWN;
    }
}
