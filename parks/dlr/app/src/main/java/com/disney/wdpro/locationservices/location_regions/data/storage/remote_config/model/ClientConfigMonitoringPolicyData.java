package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigMonitoringPolicyData;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "policyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "locationMovementMonitoringRadiusInMeters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "locationPollingDistanceFilterInMeters", "locationPollingFrequencyInSeconds", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;III)V", "getPolicyPrecision", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientMonitoringPolicyPrecisionData;", "getLocationMovementMonitoringRadiusInMeters", "()I", "getLocationPollingDistanceFilterInMeters", "getLocationPollingFrequencyInSeconds", "component1", "component2", "component3", "component4", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ClientConfigMonitoringPolicyData {
    private final int locationMovementMonitoringRadiusInMeters;
    private final int locationPollingDistanceFilterInMeters;
    private final int locationPollingFrequencyInSeconds;

    @NotNull
    private final ClientMonitoringPolicyPrecisionData policyPrecision;

    public ClientConfigMonitoringPolicyData(@NotNull ClientMonitoringPolicyPrecisionData clientMonitoringPolicyPrecisionData, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(clientMonitoringPolicyPrecisionData, "policyPrecision");
        this.policyPrecision = clientMonitoringPolicyPrecisionData;
        this.locationMovementMonitoringRadiusInMeters = i;
        this.locationPollingDistanceFilterInMeters = i2;
        this.locationPollingFrequencyInSeconds = i3;
    }

    public static /* synthetic */ ClientConfigMonitoringPolicyData copy$default(ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData, ClientMonitoringPolicyPrecisionData clientMonitoringPolicyPrecisionData, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            clientMonitoringPolicyPrecisionData = clientConfigMonitoringPolicyData.policyPrecision;
        }
        if ((i4 & 2) != 0) {
            i = clientConfigMonitoringPolicyData.locationMovementMonitoringRadiusInMeters;
        }
        if ((i4 & 4) != 0) {
            i2 = clientConfigMonitoringPolicyData.locationPollingDistanceFilterInMeters;
        }
        if ((i4 & 8) != 0) {
            i3 = clientConfigMonitoringPolicyData.locationPollingFrequencyInSeconds;
        }
        return clientConfigMonitoringPolicyData.copy(clientMonitoringPolicyPrecisionData, i, i2, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ClientMonitoringPolicyPrecisionData getPolicyPrecision() {
        return this.policyPrecision;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLocationMovementMonitoringRadiusInMeters() {
        return this.locationMovementMonitoringRadiusInMeters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLocationPollingDistanceFilterInMeters() {
        return this.locationPollingDistanceFilterInMeters;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLocationPollingFrequencyInSeconds() {
        return this.locationPollingFrequencyInSeconds;
    }

    @NotNull
    public final ClientConfigMonitoringPolicyData copy(@NotNull ClientMonitoringPolicyPrecisionData policyPrecision, int locationMovementMonitoringRadiusInMeters, int locationPollingDistanceFilterInMeters, int locationPollingFrequencyInSeconds) {
        Intrinsics.checkNotNullParameter(policyPrecision, "policyPrecision");
        return new ClientConfigMonitoringPolicyData(policyPrecision, locationMovementMonitoringRadiusInMeters, locationPollingDistanceFilterInMeters, locationPollingFrequencyInSeconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientConfigMonitoringPolicyData)) {
            return false;
        }
        ClientConfigMonitoringPolicyData clientConfigMonitoringPolicyData = (ClientConfigMonitoringPolicyData) other;
        return this.policyPrecision == clientConfigMonitoringPolicyData.policyPrecision && this.locationMovementMonitoringRadiusInMeters == clientConfigMonitoringPolicyData.locationMovementMonitoringRadiusInMeters && this.locationPollingDistanceFilterInMeters == clientConfigMonitoringPolicyData.locationPollingDistanceFilterInMeters && this.locationPollingFrequencyInSeconds == clientConfigMonitoringPolicyData.locationPollingFrequencyInSeconds;
    }

    public final int getLocationMovementMonitoringRadiusInMeters() {
        return this.locationMovementMonitoringRadiusInMeters;
    }

    public final int getLocationPollingDistanceFilterInMeters() {
        return this.locationPollingDistanceFilterInMeters;
    }

    public final int getLocationPollingFrequencyInSeconds() {
        return this.locationPollingFrequencyInSeconds;
    }

    @NotNull
    public final ClientMonitoringPolicyPrecisionData getPolicyPrecision() {
        return this.policyPrecision;
    }

    public int hashCode() {
        return (((((this.policyPrecision.hashCode() * 31) + Integer.hashCode(this.locationMovementMonitoringRadiusInMeters)) * 31) + Integer.hashCode(this.locationPollingDistanceFilterInMeters)) * 31) + Integer.hashCode(this.locationPollingFrequencyInSeconds);
    }

    @NotNull
    public String toString() {
        return "ClientConfigMonitoringPolicyData(policyPrecision=" + this.policyPrecision + ", locationMovementMonitoringRadiusInMeters=" + this.locationMovementMonitoringRadiusInMeters + ", locationPollingDistanceFilterInMeters=" + this.locationPollingDistanceFilterInMeters + ", locationPollingFrequencyInSeconds=" + this.locationPollingFrequencyInSeconds + ")";
    }
}
