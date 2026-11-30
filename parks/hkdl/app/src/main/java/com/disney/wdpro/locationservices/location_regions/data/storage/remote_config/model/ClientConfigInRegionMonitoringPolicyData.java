package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigInRegionMonitoringPolicyData;", C4Constants.LogDomain.DEFAULT, "locationMovementMonitoringRadiusInMeters", C4Constants.LogDomain.DEFAULT, "locationPollingDistanceFilterInMeters", "locationPollingFrequencyInSeconds", "<init>", "(III)V", "getLocationMovementMonitoringRadiusInMeters", "()I", "getLocationPollingDistanceFilterInMeters", "getLocationPollingFrequencyInSeconds", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ClientConfigInRegionMonitoringPolicyData {
    private final int locationMovementMonitoringRadiusInMeters;
    private final int locationPollingDistanceFilterInMeters;
    private final int locationPollingFrequencyInSeconds;

    public ClientConfigInRegionMonitoringPolicyData(int i, int i2, int i3) {
        this.locationMovementMonitoringRadiusInMeters = i;
        this.locationPollingDistanceFilterInMeters = i2;
        this.locationPollingFrequencyInSeconds = i3;
    }

    public static /* synthetic */ ClientConfigInRegionMonitoringPolicyData copy$default(ClientConfigInRegionMonitoringPolicyData clientConfigInRegionMonitoringPolicyData, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = clientConfigInRegionMonitoringPolicyData.locationMovementMonitoringRadiusInMeters;
        }
        if ((i4 & 2) != 0) {
            i2 = clientConfigInRegionMonitoringPolicyData.locationPollingDistanceFilterInMeters;
        }
        if ((i4 & 4) != 0) {
            i3 = clientConfigInRegionMonitoringPolicyData.locationPollingFrequencyInSeconds;
        }
        return clientConfigInRegionMonitoringPolicyData.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLocationMovementMonitoringRadiusInMeters() {
        return this.locationMovementMonitoringRadiusInMeters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLocationPollingDistanceFilterInMeters() {
        return this.locationPollingDistanceFilterInMeters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLocationPollingFrequencyInSeconds() {
        return this.locationPollingFrequencyInSeconds;
    }

    public final ClientConfigInRegionMonitoringPolicyData copy(int locationMovementMonitoringRadiusInMeters, int locationPollingDistanceFilterInMeters, int locationPollingFrequencyInSeconds) {
        return new ClientConfigInRegionMonitoringPolicyData(locationMovementMonitoringRadiusInMeters, locationPollingDistanceFilterInMeters, locationPollingFrequencyInSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientConfigInRegionMonitoringPolicyData)) {
            return false;
        }
        ClientConfigInRegionMonitoringPolicyData clientConfigInRegionMonitoringPolicyData = (ClientConfigInRegionMonitoringPolicyData) other;
        return this.locationMovementMonitoringRadiusInMeters == clientConfigInRegionMonitoringPolicyData.locationMovementMonitoringRadiusInMeters && this.locationPollingDistanceFilterInMeters == clientConfigInRegionMonitoringPolicyData.locationPollingDistanceFilterInMeters && this.locationPollingFrequencyInSeconds == clientConfigInRegionMonitoringPolicyData.locationPollingFrequencyInSeconds;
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

    public int hashCode() {
        return (((Integer.hashCode(this.locationMovementMonitoringRadiusInMeters) * 31) + Integer.hashCode(this.locationPollingDistanceFilterInMeters)) * 31) + Integer.hashCode(this.locationPollingFrequencyInSeconds);
    }

    public String toString() {
        return "ClientConfigInRegionMonitoringPolicyData(locationMovementMonitoringRadiusInMeters=" + this.locationMovementMonitoringRadiusInMeters + ", locationPollingDistanceFilterInMeters=" + this.locationPollingDistanceFilterInMeters + ", locationPollingFrequencyInSeconds=" + this.locationPollingFrequencyInSeconds + ")";
    }
}
