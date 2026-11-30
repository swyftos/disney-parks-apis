package com.disney.wdpro.locationservices.location_regions.analytics;

import android.annotation.SuppressLint;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.LocationPermissionChecker;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003J\u0016\u0010\u000b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0016\u0010\f\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsPermissionStatusMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionAnalyticConstants$Values$PermissionStatus;", "deviceInfo", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;)V", "getPermissionStatusForQAndAbove", "input", "getPermissionStatueForLessThanQ", "map", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationRegionsAnalyticsPermissionStatusMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationRegionsAnalyticsPermissionStatusMapper.kt\ncom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsPermissionStatusMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1761#2,3:67\n1761#2,3:70\n*S KotlinDebug\n*F\n+ 1 LocationRegionsAnalyticsPermissionStatusMapper.kt\ncom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsPermissionStatusMapper\n*L\n32#1:67,3\n46#1:70,3\n*E\n"})
public final class LocationRegionsAnalyticsPermissionStatusMapper implements Mapper<Set<? extends String>, LocationRegionAnalyticConstants.Values.PermissionStatus> {

    @NotNull
    private final DeviceInfo deviceInfo;

    @Inject
    public LocationRegionsAnalyticsPermissionStatusMapper(@NotNull DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.deviceInfo = deviceInfo;
    }

    private final LocationRegionAnalyticConstants.Values.PermissionStatus getPermissionStatueForLessThanQ(Set<String> input) {
        Set<String> set = input;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (LocationPermissionChecker.INSTANCE.getFOREGROUND_LOCATION_PERMISSIONS().contains((String) it.next())) {
                    return LocationRegionAnalyticConstants.Values.PermissionStatus.ALWAYS;
                }
            }
        }
        return LocationRegionAnalyticConstants.Values.PermissionStatus.NO_PERMISSIONS;
    }

    private final LocationRegionAnalyticConstants.Values.PermissionStatus getPermissionStatusForQAndAbove(Set<String> input) {
        if (input.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
            return LocationRegionAnalyticConstants.Values.PermissionStatus.ALWAYS;
        }
        Set<String> set = input;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (LocationPermissionChecker.INSTANCE.getFOREGROUND_LOCATION_PERMISSIONS().contains((String) it.next())) {
                    return LocationRegionAnalyticConstants.Values.PermissionStatus.FOREGROUND_ONLY;
                }
            }
        }
        return LocationRegionAnalyticConstants.Values.PermissionStatus.NO_PERMISSIONS;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper
    public /* bridge */ /* synthetic */ LocationRegionAnalyticConstants.Values.PermissionStatus map(Set<? extends String> set) {
        return map2((Set<String>) set);
    }

    @SuppressLint({"NewApi"})
    @NotNull
    /* JADX INFO: renamed from: map, reason: avoid collision after fix types in other method */
    public LocationRegionAnalyticConstants.Values.PermissionStatus map2(@NotNull Set<String> input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.deviceInfo.getVersionCode() >= 29 ? getPermissionStatusForQAndAbove(input) : getPermissionStatueForLessThanQ(input);
    }
}
