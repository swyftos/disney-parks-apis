package com.disney.wdpro.locationservices.ma_beacons.models;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nHÆ\u0003JK\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/models/ScanConfig;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "backgroundBetweenScanPeriod", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "backgroundScanPeriod", "foregroundBetweenScanPeriod", "foregroundScanPeriod", "beaconFormats", "Ljava/util/HashSet;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/collections/HashSet;", "<init>", "(JJJJLjava/util/HashSet;)V", "getBackgroundBetweenScanPeriod", "()J", "getBackgroundScanPeriod", "getForegroundBetweenScanPeriod", "getForegroundScanPeriod", "getBeaconFormats", "()Ljava/util/HashSet;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "Companion", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ScanConfig {

    @NotNull
    public static final String ALTBEACON_LAYOUT = "m:2-3=beac,i:4-19,i:20-21,i:22-23,p:24-24,d:25-25";
    public static final long DEFAULT_BACKGROUND_BETWEEN_SCAN_PERIOD = 300000;
    public static final long DEFAULT_BACKGROUND_SCAN_PERIOD = 10000;
    public static final long DEFAULT_FOREGROUND_BETWEEN_SCAN_PERIOD = 0;
    public static final long DEFAULT_FOREGROUND_SCAN_PERIOD = 1100;

    @NotNull
    public static final String DISNEY_BEACON_FORMAT = "m:2-3=0215,i:4-19,i:20-21,i:22-23,p:24-24";
    private final long backgroundBetweenScanPeriod;
    private final long backgroundScanPeriod;

    @NotNull
    private final HashSet<String> beaconFormats;
    private final long foregroundBetweenScanPeriod;
    private final long foregroundScanPeriod;

    public ScanConfig() {
        this(0L, 0L, 0L, 0L, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanConfig copy$default(ScanConfig scanConfig, long j, long j2, long j3, long j4, HashSet hashSet, int i, Object obj) {
        if ((i & 1) != 0) {
            j = scanConfig.backgroundBetweenScanPeriod;
        }
        long j5 = j;
        if ((i & 2) != 0) {
            j2 = scanConfig.backgroundScanPeriod;
        }
        return scanConfig.copy(j5, j2, (i & 4) != 0 ? scanConfig.foregroundBetweenScanPeriod : j3, (i & 8) != 0 ? scanConfig.foregroundScanPeriod : j4, (i & 16) != 0 ? scanConfig.beaconFormats : hashSet);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getBackgroundBetweenScanPeriod() {
        return this.backgroundBetweenScanPeriod;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getBackgroundScanPeriod() {
        return this.backgroundScanPeriod;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getForegroundBetweenScanPeriod() {
        return this.foregroundBetweenScanPeriod;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getForegroundScanPeriod() {
        return this.foregroundScanPeriod;
    }

    @NotNull
    public final HashSet<String> component5() {
        return this.beaconFormats;
    }

    @NotNull
    public final ScanConfig copy(long backgroundBetweenScanPeriod, long backgroundScanPeriod, long foregroundBetweenScanPeriod, long foregroundScanPeriod, @NotNull HashSet<String> beaconFormats) {
        Intrinsics.checkNotNullParameter(beaconFormats, "beaconFormats");
        return new ScanConfig(backgroundBetweenScanPeriod, backgroundScanPeriod, foregroundBetweenScanPeriod, foregroundScanPeriod, beaconFormats);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanConfig)) {
            return false;
        }
        ScanConfig scanConfig = (ScanConfig) other;
        return this.backgroundBetweenScanPeriod == scanConfig.backgroundBetweenScanPeriod && this.backgroundScanPeriod == scanConfig.backgroundScanPeriod && this.foregroundBetweenScanPeriod == scanConfig.foregroundBetweenScanPeriod && this.foregroundScanPeriod == scanConfig.foregroundScanPeriod && Intrinsics.areEqual(this.beaconFormats, scanConfig.beaconFormats);
    }

    public final long getBackgroundBetweenScanPeriod() {
        return this.backgroundBetweenScanPeriod;
    }

    public final long getBackgroundScanPeriod() {
        return this.backgroundScanPeriod;
    }

    @NotNull
    public final HashSet<String> getBeaconFormats() {
        return this.beaconFormats;
    }

    public final long getForegroundBetweenScanPeriod() {
        return this.foregroundBetweenScanPeriod;
    }

    public final long getForegroundScanPeriod() {
        return this.foregroundScanPeriod;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.backgroundBetweenScanPeriod) * 31) + Long.hashCode(this.backgroundScanPeriod)) * 31) + Long.hashCode(this.foregroundBetweenScanPeriod)) * 31) + Long.hashCode(this.foregroundScanPeriod)) * 31) + this.beaconFormats.hashCode();
    }

    @NotNull
    public String toString() {
        return "ScanConfig(backgroundBetweenScanPeriod=" + this.backgroundBetweenScanPeriod + ", backgroundScanPeriod=" + this.backgroundScanPeriod + ", foregroundBetweenScanPeriod=" + this.foregroundBetweenScanPeriod + ", foregroundScanPeriod=" + this.foregroundScanPeriod + ", beaconFormats=" + this.beaconFormats + ")";
    }

    public ScanConfig(long j, long j2, long j3, long j4, @NotNull HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "beaconFormats");
        this.backgroundBetweenScanPeriod = j;
        this.backgroundScanPeriod = j2;
        this.foregroundBetweenScanPeriod = j3;
        this.foregroundScanPeriod = j4;
        this.beaconFormats = hashSet;
    }

    public /* synthetic */ ScanConfig(long j, long j2, long j3, long j4, HashSet hashSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DEFAULT_BACKGROUND_BETWEEN_SCAN_PERIOD : j, (i & 2) != 0 ? 10000L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? DEFAULT_FOREGROUND_SCAN_PERIOD : j4, (i & 16) != 0 ? SetsKt.hashSetOf(new String[]{DISNEY_BEACON_FORMAT}) : hashSet);
    }
}
