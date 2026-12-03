package com.braze.location;

import Ka.l;
import Xa.a0;
import Xa.p0;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.LocationProviderName;
import com.braze.location.BrazeInternalLocationApi;
import com.braze.models.IBrazeLocation;
import com.braze.models.outgoing.BrazeLocation;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.PermissionUtils;
import java.util.EnumSet;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: compiled from: BrazeInternalLocationApi.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\"\u0010\u0015\u001a\u00020\u00148\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010$R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/braze/location/BrazeInternalLocationApi;", "Lcom/braze/location/IBrazeLocationApi;", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/EnumSet;", "Lcom/braze/enums/LocationProviderName;", "allowedProviders", "Lcom/braze/configuration/BrazeConfigurationProvider;", "appConfigurationProvider", "Lza/G;", "initWithContext", "(Landroid/content/Context;Ljava/util/EnumSet;Lcom/braze/configuration/BrazeConfigurationProvider;)V", "Lkotlin/Function1;", "Lcom/braze/models/IBrazeLocation;", "locationUpdateCallback", "", "requestSingleLocationUpdate", "(LKa/l;)Z", "Landroid/location/LocationManager;", "locationManager", "hasFinePermission", "hasCoarsePermission", "", "getSuitableLocationProvider", "(Landroid/location/LocationManager;Ljava/util/EnumSet;ZZ)Ljava/lang/String;", "Landroid/location/Location;", "getLastKnownGpsLocationIfValid", "(Landroid/location/LocationManager;)Landroid/location/Location;", "Landroid/content/Context;", "Landroid/location/LocationManager;", "getLocationManager$android_sdk_location_release", "()Landroid/location/LocationManager;", "setLocationManager$android_sdk_location_release", "(Landroid/location/LocationManager;)V", "Lcom/braze/configuration/BrazeConfigurationProvider;", "allowedLocationProviders", "Ljava/util/EnumSet;", "Companion", "android-sdk-location_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BrazeInternalLocationApi implements IBrazeLocationApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private EnumSet<LocationProviderName> allowedLocationProviders;
    private BrazeConfigurationProvider appConfigurationProvider;
    private Context context;
    public LocationManager locationManager;

    /* JADX INFO: compiled from: BrazeInternalLocationApi.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/braze/location/BrazeInternalLocationApi$Companion;", "", "<init>", "()V", "LAST_KNOWN_GPS_LOCATION_MAX_AGE_MS", "", "android-sdk-location_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLastKnownGpsLocationIfValid$lambda$8(long j5) {
        return "Last known GPS location is too old and will not be used. Age ms: " + j5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLastKnownGpsLocationIfValid$lambda$9(Location location) {
        return "Using last known GPS location: " + location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestSingleLocationUpdate$lambda$0() {
        return "Did not request single location update. Neither fine nor coarse location permissions found.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestSingleLocationUpdate$lambda$1(Location location) {
        return "Setting user location to last known GPS location: " + location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestSingleLocationUpdate$lambda$2() {
        return "Could not request single location update. Could not find suitable location provider.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestSingleLocationUpdate$lambda$3(String str) {
        return "Requesting single location update with provider: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void requestSingleLocationUpdate$lambda$5(BrazeInternalLocationApi brazeInternalLocationApi, l lVar, final Location location) throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInternalLocationApi, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.t
            public final Object invoke() {
                return BrazeInternalLocationApi.requestSingleLocationUpdate$lambda$5$lambda$4(location);
            }
        }, 7, (Object) null);
        if (location != null) {
            lVar.invoke(new BrazeLocation(location));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestSingleLocationUpdate$lambda$5$lambda$4(Location location) {
        return "Location manager getCurrentLocation got location: " + location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestSingleLocationUpdate$lambda$6() {
        return "Failed to request single location update due to security exception from insufficient permissions.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestSingleLocationUpdate$lambda$7() {
        return "Failed to request single location update due to exception.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Location getLastKnownGpsLocationIfValid(LocationManager locationManager) throws NoWhenBranchMatchedException {
        final Location lastKnownLocation;
        t.f(locationManager, "locationManager");
        if (!locationManager.isProviderEnabled("gps") || (lastKnownLocation = locationManager.getLastKnownLocation("gps")) == null) {
            return null;
        }
        final long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds() - lastKnownLocation.getTime();
        if (jNowInMilliseconds > 600000) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.u
                public final Object invoke() {
                    return BrazeInternalLocationApi.getLastKnownGpsLocationIfValid$lambda$8(jNowInMilliseconds);
                }
            }, 6, (Object) null);
            return null;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.v
            public final Object invoke() {
                return BrazeInternalLocationApi.getLastKnownGpsLocationIfValid$lambda$9(lastKnownLocation);
            }
        }, 7, (Object) null);
        return lastKnownLocation;
    }

    public final LocationManager getLocationManager$android_sdk_location_release() {
        LocationManager locationManager = this.locationManager;
        if (locationManager != null) {
            return locationManager;
        }
        t.w("locationManager");
        return null;
    }

    public final String getSuitableLocationProvider(LocationManager locationManager, EnumSet<LocationProviderName> allowedProviders, boolean hasFinePermission, boolean hasCoarsePermission) {
        t.f(locationManager, "locationManager");
        t.f(allowedProviders, "allowedProviders");
        if (hasFinePermission && allowedProviders.contains(LocationProviderName.GPS) && locationManager.isProviderEnabled("gps")) {
            return "gps";
        }
        if ((hasCoarsePermission || hasFinePermission) && allowedProviders.contains(LocationProviderName.NETWORK) && locationManager.isProviderEnabled("network")) {
            return "network";
        }
        if (hasFinePermission && allowedProviders.contains(LocationProviderName.PASSIVE) && locationManager.isProviderEnabled("passive")) {
            return "passive";
        }
        return null;
    }

    @Override // com.braze.location.IBrazeLocationApi
    public void initWithContext(Context context, EnumSet<LocationProviderName> allowedProviders, BrazeConfigurationProvider appConfigurationProvider) {
        t.f(context, "context");
        t.f(allowedProviders, "allowedProviders");
        t.f(appConfigurationProvider, "appConfigurationProvider");
        this.context = context;
        this.appConfigurationProvider = appConfigurationProvider;
        this.allowedLocationProviders = allowedProviders;
        Object systemService = context.getSystemService("location");
        t.d(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        setLocationManager$android_sdk_location_release((LocationManager) systemService);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.location.IBrazeLocationApi
    public boolean requestSingleLocationUpdate(final l<? super IBrazeLocation, G> locationUpdateCallback) throws NoWhenBranchMatchedException {
        final Location lastKnownGpsLocationIfValid;
        t.f(locationUpdateCallback, "locationUpdateCallback");
        Context context = this.context;
        if (context == null) {
            t.w("context");
            context = null;
        }
        boolean zHasPermission = PermissionUtils.hasPermission(context, "android.permission.ACCESS_FINE_LOCATION");
        Context context2 = this.context;
        if (context2 == null) {
            t.w("context");
            context2 = null;
        }
        boolean zHasPermission2 = PermissionUtils.hasPermission(context2, "android.permission.ACCESS_COARSE_LOCATION");
        if (!zHasPermission2 && !zHasPermission) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: L2.m
                public final Object invoke() {
                    return BrazeInternalLocationApi.requestSingleLocationUpdate$lambda$0();
                }
            }, 6, (Object) null);
            return false;
        }
        if (zHasPermission && (lastKnownGpsLocationIfValid = getLastKnownGpsLocationIfValid(getLocationManager$android_sdk_location_release())) != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.n
                public final Object invoke() {
                    return BrazeInternalLocationApi.requestSingleLocationUpdate$lambda$1(lastKnownGpsLocationIfValid);
                }
            }, 7, (Object) null);
            locationUpdateCallback.invoke(new BrazeLocation(lastKnownGpsLocationIfValid));
            return true;
        }
        LocationManager locationManager$android_sdk_location_release = getLocationManager$android_sdk_location_release();
        EnumSet<LocationProviderName> enumSet = this.allowedLocationProviders;
        if (enumSet == null) {
            t.w("allowedLocationProviders");
            enumSet = null;
        }
        final String suitableLocationProvider = getSuitableLocationProvider(locationManager$android_sdk_location_release, enumSet, zHasPermission, zHasPermission2);
        if (suitableLocationProvider == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.o
                public final Object invoke() {
                    return BrazeInternalLocationApi.requestSingleLocationUpdate$lambda$2();
                }
            }, 7, (Object) null);
            return false;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.p
            public final Object invoke() {
                return BrazeInternalLocationApi.requestSingleLocationUpdate$lambda$3(suitableLocationProvider);
            }
        }, 7, (Object) null);
        try {
            getLocationManager$android_sdk_location_release().getCurrentLocation(suitableLocationProvider, null, p0.a(a0.b()), new Consumer() { // from class: L2.q
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // java.util.function.Consumer
                public final void accept(Object obj) throws NoWhenBranchMatchedException {
                    BrazeInternalLocationApi.requestSingleLocationUpdate$lambda$5(this.f2762a, locationUpdateCallback, (Location) obj);
                }
            });
            return true;
        } catch (SecurityException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: L2.r
                public final Object invoke() {
                    return BrazeInternalLocationApi.requestSingleLocationUpdate$lambda$6();
                }
            }, 4, (Object) null);
            return false;
        } catch (Exception e6) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: L2.s
                public final Object invoke() {
                    return BrazeInternalLocationApi.requestSingleLocationUpdate$lambda$7();
                }
            }, 4, (Object) null);
            return false;
        }
    }

    public final void setLocationManager$android_sdk_location_release(LocationManager locationManager) {
        t.f(locationManager, "<set-?>");
        this.locationManager = locationManager;
    }
}
