package com.disney.wdpro.locationservices.location_core;

import android.content.Context;
import androidx.core.content.a;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0002J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/LocationPermissionChecker;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "FOREGROUND_LOCATION_PERMISSIONS", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getFOREGROUND_LOCATION_PERMISSIONS", "()Ljava/util/Set;", "BACKGROUND_LOCATION_PERMISSIONS", "getLocationPermissionsGranted", "appContext", "Landroid/content/Context;", "getAvailableLocationPermissions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hasMinimumLocationPermissions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "permissions", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationPermissionChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationPermissionChecker.kt\ncom/disney/wdpro/locationservices/location_core/LocationPermissionChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n774#2:54\n865#2,2:55\n1740#2,3:57\n*S KotlinDebug\n*F\n+ 1 LocationPermissionChecker.kt\ncom/disney/wdpro/locationservices/location_core/LocationPermissionChecker\n*L\n25#1:54\n25#1:55,2\n49#1:57,3\n*E\n"})
public final class LocationPermissionChecker {

    @NotNull
    public static final LocationPermissionChecker INSTANCE = new LocationPermissionChecker();

    @NotNull
    private static final Set<String> FOREGROUND_LOCATION_PERMISSIONS = SetsKt.setOf(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});

    @NotNull
    private static final Set<String> BACKGROUND_LOCATION_PERMISSIONS = SetsKt.setOf("android.permission.ACCESS_BACKGROUND_LOCATION");

    private LocationPermissionChecker() {
    }

    private final List<String> getAvailableLocationPermissions() {
        return CollectionsKt.toList(SetsKt.plus(FOREGROUND_LOCATION_PERMISSIONS, BACKGROUND_LOCATION_PERMISSIONS));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean hasMinimumLocationPermissions$default(LocationPermissionChecker locationPermissionChecker, Context context, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.listOf(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
        }
        return locationPermissionChecker.hasMinimumLocationPermissions(context, list);
    }

    @NotNull
    public final Set<String> getFOREGROUND_LOCATION_PERMISSIONS() {
        return FOREGROUND_LOCATION_PERMISSIONS;
    }

    @NotNull
    public final Set<String> getLocationPermissionsGranted(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        List<String> availableLocationPermissions = getAvailableLocationPermissions();
        ArrayList arrayList = new ArrayList();
        for (Object obj : availableLocationPermissions) {
            if (a.checkSelfPermission(appContext, (String) obj) == 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSet(arrayList);
    }

    public final boolean hasMinimumLocationPermissions(@NotNull Context appContext, @NotNull List<String> permissions) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        List<String> list = permissions;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (a.checkSelfPermission(appContext, (String) it.next()) != 0) {
                return false;
            }
        }
        return true;
    }
}
