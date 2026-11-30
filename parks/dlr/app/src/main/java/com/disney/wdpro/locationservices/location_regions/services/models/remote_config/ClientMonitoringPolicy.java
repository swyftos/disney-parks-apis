package com.disney.wdpro.locationservices.location_regions.services.models.remote_config;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J8\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicy;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "policyPrecision", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;", "locationMovementMonitoringRadiusInMeters", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "locationPollingDistanceFilterInMeters", "locationPollingFrequencyInSeconds", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;Ljava/lang/Integer;II)V", "getPolicyPrecision", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;", "getLocationMovementMonitoringRadiusInMeters", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLocationPollingDistanceFilterInMeters", "()I", "getLocationPollingFrequencyInSeconds", "component1", "component2", "component3", "component4", "copy", "(Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicyPrecision;Ljava/lang/Integer;II)Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientMonitoringPolicy;", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ClientMonitoringPolicy {

    @Nullable
    private final Integer locationMovementMonitoringRadiusInMeters;
    private final int locationPollingDistanceFilterInMeters;
    private final int locationPollingFrequencyInSeconds;

    @NotNull
    private final ClientMonitoringPolicyPrecision policyPrecision;

    public ClientMonitoringPolicy(@NotNull ClientMonitoringPolicyPrecision clientMonitoringPolicyPrecision, @Nullable Integer num, int i, int i2) {
        Intrinsics.checkNotNullParameter(clientMonitoringPolicyPrecision, "policyPrecision");
        this.policyPrecision = clientMonitoringPolicyPrecision;
        this.locationMovementMonitoringRadiusInMeters = num;
        this.locationPollingDistanceFilterInMeters = i;
        this.locationPollingFrequencyInSeconds = i2;
    }

    public static /* synthetic */ ClientMonitoringPolicy copy$default(ClientMonitoringPolicy clientMonitoringPolicy, ClientMonitoringPolicyPrecision clientMonitoringPolicyPrecision, Integer num, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            clientMonitoringPolicyPrecision = clientMonitoringPolicy.policyPrecision;
        }
        if ((i3 & 2) != 0) {
            num = clientMonitoringPolicy.locationMovementMonitoringRadiusInMeters;
        }
        if ((i3 & 4) != 0) {
            i = clientMonitoringPolicy.locationPollingDistanceFilterInMeters;
        }
        if ((i3 & 8) != 0) {
            i2 = clientMonitoringPolicy.locationPollingFrequencyInSeconds;
        }
        return clientMonitoringPolicy.copy(clientMonitoringPolicyPrecision, num, i, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ClientMonitoringPolicyPrecision getPolicyPrecision() {
        return this.policyPrecision;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getLocationMovementMonitoringRadiusInMeters() {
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
    public final ClientMonitoringPolicy copy(@NotNull ClientMonitoringPolicyPrecision policyPrecision, @Nullable Integer locationMovementMonitoringRadiusInMeters, int locationPollingDistanceFilterInMeters, int locationPollingFrequencyInSeconds) {
        Intrinsics.checkNotNullParameter(policyPrecision, "policyPrecision");
        return new ClientMonitoringPolicy(policyPrecision, locationMovementMonitoringRadiusInMeters, locationPollingDistanceFilterInMeters, locationPollingFrequencyInSeconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientMonitoringPolicy)) {
            return false;
        }
        ClientMonitoringPolicy clientMonitoringPolicy = (ClientMonitoringPolicy) other;
        return this.policyPrecision == clientMonitoringPolicy.policyPrecision && Intrinsics.areEqual(this.locationMovementMonitoringRadiusInMeters, clientMonitoringPolicy.locationMovementMonitoringRadiusInMeters) && this.locationPollingDistanceFilterInMeters == clientMonitoringPolicy.locationPollingDistanceFilterInMeters && this.locationPollingFrequencyInSeconds == clientMonitoringPolicy.locationPollingFrequencyInSeconds;
    }

    @Nullable
    public final Integer getLocationMovementMonitoringRadiusInMeters() {
        return this.locationMovementMonitoringRadiusInMeters;
    }

    public final int getLocationPollingDistanceFilterInMeters() {
        return this.locationPollingDistanceFilterInMeters;
    }

    public final int getLocationPollingFrequencyInSeconds() {
        return this.locationPollingFrequencyInSeconds;
    }

    @NotNull
    public final ClientMonitoringPolicyPrecision getPolicyPrecision() {
        return this.policyPrecision;
    }

    public int hashCode() {
        int iHashCode = this.policyPrecision.hashCode() * 31;
        Integer num = this.locationMovementMonitoringRadiusInMeters;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.locationPollingDistanceFilterInMeters)) * 31) + Integer.hashCode(this.locationPollingFrequencyInSeconds);
    }

    @NotNull
    public String toString() {
        return "ClientMonitoringPolicy(policyPrecision=" + this.policyPrecision + ", locationMovementMonitoringRadiusInMeters=" + this.locationMovementMonitoringRadiusInMeters + ", locationPollingDistanceFilterInMeters=" + this.locationPollingDistanceFilterInMeters + ", locationPollingFrequencyInSeconds=" + this.locationPollingFrequencyInSeconds + ")";
    }
}
