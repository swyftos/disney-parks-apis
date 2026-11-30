package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigOutOfRegionMonitoringPolicyData;", C4Constants.LogDomain.DEFAULT, "locationPollingDistanceFilterInMeters", C4Constants.LogDomain.DEFAULT, "locationPollingFrequencyInSeconds", "<init>", "(II)V", "getLocationPollingDistanceFilterInMeters", "()I", "getLocationPollingFrequencyInSeconds", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ClientConfigOutOfRegionMonitoringPolicyData {
    private final int locationPollingDistanceFilterInMeters;
    private final int locationPollingFrequencyInSeconds;

    public ClientConfigOutOfRegionMonitoringPolicyData(int i, int i2) {
        this.locationPollingDistanceFilterInMeters = i;
        this.locationPollingFrequencyInSeconds = i2;
    }

    public static /* synthetic */ ClientConfigOutOfRegionMonitoringPolicyData copy$default(ClientConfigOutOfRegionMonitoringPolicyData clientConfigOutOfRegionMonitoringPolicyData, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = clientConfigOutOfRegionMonitoringPolicyData.locationPollingDistanceFilterInMeters;
        }
        if ((i3 & 2) != 0) {
            i2 = clientConfigOutOfRegionMonitoringPolicyData.locationPollingFrequencyInSeconds;
        }
        return clientConfigOutOfRegionMonitoringPolicyData.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLocationPollingDistanceFilterInMeters() {
        return this.locationPollingDistanceFilterInMeters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLocationPollingFrequencyInSeconds() {
        return this.locationPollingFrequencyInSeconds;
    }

    public final ClientConfigOutOfRegionMonitoringPolicyData copy(int locationPollingDistanceFilterInMeters, int locationPollingFrequencyInSeconds) {
        return new ClientConfigOutOfRegionMonitoringPolicyData(locationPollingDistanceFilterInMeters, locationPollingFrequencyInSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientConfigOutOfRegionMonitoringPolicyData)) {
            return false;
        }
        ClientConfigOutOfRegionMonitoringPolicyData clientConfigOutOfRegionMonitoringPolicyData = (ClientConfigOutOfRegionMonitoringPolicyData) other;
        return this.locationPollingDistanceFilterInMeters == clientConfigOutOfRegionMonitoringPolicyData.locationPollingDistanceFilterInMeters && this.locationPollingFrequencyInSeconds == clientConfigOutOfRegionMonitoringPolicyData.locationPollingFrequencyInSeconds;
    }

    public final int getLocationPollingDistanceFilterInMeters() {
        return this.locationPollingDistanceFilterInMeters;
    }

    public final int getLocationPollingFrequencyInSeconds() {
        return this.locationPollingFrequencyInSeconds;
    }

    public int hashCode() {
        return (Integer.hashCode(this.locationPollingDistanceFilterInMeters) * 31) + Integer.hashCode(this.locationPollingFrequencyInSeconds);
    }

    public String toString() {
        return "ClientConfigOutOfRegionMonitoringPolicyData(locationPollingDistanceFilterInMeters=" + this.locationPollingDistanceFilterInMeters + ", locationPollingFrequencyInSeconds=" + this.locationPollingFrequencyInSeconds + ")";
    }
}
