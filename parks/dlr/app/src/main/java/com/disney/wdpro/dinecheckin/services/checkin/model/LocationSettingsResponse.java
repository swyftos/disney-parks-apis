package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.commons.monitor.CoordinatesExtKt;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010#\u001a\u0004\b$\u0010\"R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010#\u001a\u0004\b%\u0010\"¨\u0006)"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "Ljava/io/Serializable;", "checkinEnabled", "", "checkinSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInSettings;", "walkupSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "waitTimesIdleTimeInMinutes", "", "dynamicContent", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/DynamicContent;", "locationOverrides", "", "", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationOverrides;", "partyMixInfantVariation", "partyMixChildVariation", "partyMixAdultVariation", "<init>", "(ZLcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInSettings;Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;ILcom/disney/wdpro/dinecheckin/services/checkin/model/DynamicContent;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCheckinEnabled", "()Z", "getCheckinSettings", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInSettings;", "getWalkupSettings", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "getWaitTimesIdleTimeInMinutes", "()I", "getDynamicContent", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/DynamicContent;", "getLocationOverrides", "()Ljava/util/Map;", "getPartyMixInfantVariation", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPartyMixChildVariation", "getPartyMixAdultVariation", "getWalkUpLocationOverrides", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "oneSourceFacilityId", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationSettingsResponse implements Serializable {
    public static final int $stable = 8;
    private final boolean checkinEnabled;

    @NotNull
    private final CheckInSettings checkinSettings;

    @Nullable
    private final DynamicContent dynamicContent;

    @Nullable
    private final Map<String, LocationOverrides> locationOverrides;

    @Nullable
    private final Integer partyMixAdultVariation;

    @Nullable
    private final Integer partyMixChildVariation;

    @Nullable
    private final Integer partyMixInfantVariation;
    private final int waitTimesIdleTimeInMinutes;

    @NotNull
    private final WalkUpSettings walkupSettings;

    public LocationSettingsResponse(boolean z, @NotNull CheckInSettings checkInSettings, @NotNull WalkUpSettings walkUpSettings, int i, @Nullable DynamicContent dynamicContent, @Nullable Map<String, LocationOverrides> map, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        Intrinsics.checkNotNullParameter(checkInSettings, "checkinSettings");
        Intrinsics.checkNotNullParameter(walkUpSettings, "walkupSettings");
        this.checkinEnabled = z;
        this.checkinSettings = checkInSettings;
        this.walkupSettings = walkUpSettings;
        this.waitTimesIdleTimeInMinutes = i;
        this.dynamicContent = dynamicContent;
        this.locationOverrides = map;
        this.partyMixInfantVariation = num;
        this.partyMixChildVariation = num2;
        this.partyMixAdultVariation = num3;
    }

    public final boolean getCheckinEnabled() {
        return this.checkinEnabled;
    }

    @NotNull
    public final CheckInSettings getCheckinSettings() {
        return this.checkinSettings;
    }

    @Nullable
    public final DynamicContent getDynamicContent() {
        return this.dynamicContent;
    }

    @Nullable
    public final Map<String, LocationOverrides> getLocationOverrides() {
        return this.locationOverrides;
    }

    @Nullable
    public final Integer getPartyMixAdultVariation() {
        return this.partyMixAdultVariation;
    }

    @Nullable
    public final Integer getPartyMixChildVariation() {
        return this.partyMixChildVariation;
    }

    @Nullable
    public final Integer getPartyMixInfantVariation() {
        return this.partyMixInfantVariation;
    }

    public final int getWaitTimesIdleTimeInMinutes() {
        return this.waitTimesIdleTimeInMinutes;
    }

    @Nullable
    public final com.disney.wdpro.fnb.commons.geolocation.model.Coordinates getWalkUpLocationOverrides(@NotNull String oneSourceFacilityId) {
        LocationOverrides locationOverrides;
        Coordinates walkUpCoordinates;
        Intrinsics.checkNotNullParameter(oneSourceFacilityId, "oneSourceFacilityId");
        Map<String, LocationOverrides> map = this.locationOverrides;
        if (map == null || (locationOverrides = map.get(oneSourceFacilityId)) == null || (walkUpCoordinates = locationOverrides.getWalkUpCoordinates()) == null) {
            return null;
        }
        return CoordinatesExtKt.toLocationCoordinates(walkUpCoordinates);
    }

    @NotNull
    public final WalkUpSettings getWalkupSettings() {
        return this.walkupSettings;
    }
}
