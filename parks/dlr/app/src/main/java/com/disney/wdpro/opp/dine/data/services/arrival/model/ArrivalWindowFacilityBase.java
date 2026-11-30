package com.disney.wdpro.opp.dine.data.services.arrival.model;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b'\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowFacilityBase;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowBaseModel;", "<init>", "()V", "requestId", "", "getRequestId", "()Ljava/lang/String;", OrionCommonAnalyticsConstants.KEY_STATUS, "getStatus", "facilityId", "getFacilityId", "setFacilityId", "(Ljava/lang/String;)V", "facilityType", "getFacilityType", ServicesConstants.URL_PARAM_LOCATION_ID, "getLocationId", "locationType", "getLocationType", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ArrivalWindowFacilityBase extends ArrivalWindowBaseModel {
    private static final long serialVersionUID = 1;

    @Nullable
    private String facilityId;

    @Nullable
    private final String facilityType;

    @Nullable
    private final String locationId;

    @Nullable
    private final String locationType;

    @Nullable
    private final String requestId;

    @Nullable
    private final String status;
    public static final int $stable = 8;

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getFacilityType() {
        return this.facilityType;
    }

    @Nullable
    public final String getLocationId() {
        return this.locationId;
    }

    @Nullable
    public final String getLocationType() {
        return this.locationType;
    }

    @Nullable
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    public final void setFacilityId(@Nullable String str) {
        this.facilityId = str;
    }
}
