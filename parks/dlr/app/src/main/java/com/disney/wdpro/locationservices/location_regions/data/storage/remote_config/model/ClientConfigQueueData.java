package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigQueueData;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "flushIntervalInSeconds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "flushSize", "maxAgeInSeconds", "maxSize", "<init>", "(IIII)V", "getFlushIntervalInSeconds", "()I", "getFlushSize", "getMaxAgeInSeconds", "getMaxSize", "component1", "component2", "component3", "component4", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ClientConfigQueueData {
    private final int flushIntervalInSeconds;
    private final int flushSize;
    private final int maxAgeInSeconds;
    private final int maxSize;

    public ClientConfigQueueData(int i, int i2, int i3, int i4) {
        this.flushIntervalInSeconds = i;
        this.flushSize = i2;
        this.maxAgeInSeconds = i3;
        this.maxSize = i4;
    }

    public static /* synthetic */ ClientConfigQueueData copy$default(ClientConfigQueueData clientConfigQueueData, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = clientConfigQueueData.flushIntervalInSeconds;
        }
        if ((i5 & 2) != 0) {
            i2 = clientConfigQueueData.flushSize;
        }
        if ((i5 & 4) != 0) {
            i3 = clientConfigQueueData.maxAgeInSeconds;
        }
        if ((i5 & 8) != 0) {
            i4 = clientConfigQueueData.maxSize;
        }
        return clientConfigQueueData.copy(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFlushIntervalInSeconds() {
        return this.flushIntervalInSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFlushSize() {
        return this.flushSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxAgeInSeconds() {
        return this.maxAgeInSeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMaxSize() {
        return this.maxSize;
    }

    @NotNull
    public final ClientConfigQueueData copy(int flushIntervalInSeconds, int flushSize, int maxAgeInSeconds, int maxSize) {
        return new ClientConfigQueueData(flushIntervalInSeconds, flushSize, maxAgeInSeconds, maxSize);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientConfigQueueData)) {
            return false;
        }
        ClientConfigQueueData clientConfigQueueData = (ClientConfigQueueData) other;
        return this.flushIntervalInSeconds == clientConfigQueueData.flushIntervalInSeconds && this.flushSize == clientConfigQueueData.flushSize && this.maxAgeInSeconds == clientConfigQueueData.maxAgeInSeconds && this.maxSize == clientConfigQueueData.maxSize;
    }

    public final int getFlushIntervalInSeconds() {
        return this.flushIntervalInSeconds;
    }

    public final int getFlushSize() {
        return this.flushSize;
    }

    public final int getMaxAgeInSeconds() {
        return this.maxAgeInSeconds;
    }

    public final int getMaxSize() {
        return this.maxSize;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.flushIntervalInSeconds) * 31) + Integer.hashCode(this.flushSize)) * 31) + Integer.hashCode(this.maxAgeInSeconds)) * 31) + Integer.hashCode(this.maxSize);
    }

    @NotNull
    public String toString() {
        return "ClientConfigQueueData(flushIntervalInSeconds=" + this.flushIntervalInSeconds + ", flushSize=" + this.flushSize + ", maxAgeInSeconds=" + this.maxAgeInSeconds + ", maxSize=" + this.maxSize + ")";
    }
}
