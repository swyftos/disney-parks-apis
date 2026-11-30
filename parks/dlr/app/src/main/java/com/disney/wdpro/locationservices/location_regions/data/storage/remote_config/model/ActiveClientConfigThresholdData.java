package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ActiveClientConfigThresholdData;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hasChanged", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "clientConfigThreshold", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigThresholdData;", "<init>", "(ZLcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigThresholdData;)V", "getHasChanged", "()Z", "getClientConfigThreshold", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigThresholdData;", "component1", "component2", "copy", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ActiveClientConfigThresholdData {

    @NotNull
    private final ClientConfigThresholdData clientConfigThreshold;
    private final boolean hasChanged;

    public ActiveClientConfigThresholdData(boolean z, @NotNull ClientConfigThresholdData clientConfigThresholdData) {
        Intrinsics.checkNotNullParameter(clientConfigThresholdData, "clientConfigThreshold");
        this.hasChanged = z;
        this.clientConfigThreshold = clientConfigThresholdData;
    }

    public static /* synthetic */ ActiveClientConfigThresholdData copy$default(ActiveClientConfigThresholdData activeClientConfigThresholdData, boolean z, ClientConfigThresholdData clientConfigThresholdData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = activeClientConfigThresholdData.hasChanged;
        }
        if ((i & 2) != 0) {
            clientConfigThresholdData = activeClientConfigThresholdData.clientConfigThreshold;
        }
        return activeClientConfigThresholdData.copy(z, clientConfigThresholdData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasChanged() {
        return this.hasChanged;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ClientConfigThresholdData getClientConfigThreshold() {
        return this.clientConfigThreshold;
    }

    @NotNull
    public final ActiveClientConfigThresholdData copy(boolean hasChanged, @NotNull ClientConfigThresholdData clientConfigThreshold) {
        Intrinsics.checkNotNullParameter(clientConfigThreshold, "clientConfigThreshold");
        return new ActiveClientConfigThresholdData(hasChanged, clientConfigThreshold);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveClientConfigThresholdData)) {
            return false;
        }
        ActiveClientConfigThresholdData activeClientConfigThresholdData = (ActiveClientConfigThresholdData) other;
        return this.hasChanged == activeClientConfigThresholdData.hasChanged && Intrinsics.areEqual(this.clientConfigThreshold, activeClientConfigThresholdData.clientConfigThreshold);
    }

    @NotNull
    public final ClientConfigThresholdData getClientConfigThreshold() {
        return this.clientConfigThreshold;
    }

    public final boolean getHasChanged() {
        return this.hasChanged;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.hasChanged) * 31) + this.clientConfigThreshold.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActiveClientConfigThresholdData(hasChanged=" + this.hasChanged + ", clientConfigThreshold=" + this.clientConfigThreshold + ")";
    }
}
