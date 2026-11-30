package com.disney.wdpro.magicble.utils;

import android.content.Context;
import android.location.Location;
import androidx.core.content.a;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.magicble.beacon.model.MbleBeacon;
import com.disney.wdpro.magicble.common.MbleGeofence;
import com.disney.wdpro.magicble.common.config.MbleCastAreaConfig;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManager;
import com.disney.wdpro.mblecore.common.MbleErrorCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00162\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010#\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/magicble/utils/MbleUtils;", "", "<init>", "()V", "", "msg", "", "showLog", "(Ljava/lang/String;)V", "showInfoLog", "Landroid/content/Context;", "context", "", "isLocationPermissionGranted", "(Landroid/content/Context;)Z", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "isUserOptIn", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Z", "Landroid/location/Location;", "location", "", "Lcom/disney/wdpro/magicble/common/MbleGeofence;", "geofenceRegionList", "isLocationWithinGeofence", "(Landroid/location/Location;Ljava/util/List;)Z", "mbleGeofence", "isGeofenceAreaWithinGeofence", "(Lcom/disney/wdpro/magicble/common/MbleGeofence;Ljava/util/List;)Z", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "configProvider", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "mbleLocalStorageManager", "isAdvertisingDisabledInCastArea", "(Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;)Z", "", "errorCode", "mapMbleCoreErrorCodeToDescription", "(I)Ljava/lang/String;", "LOG_TAG", "Ljava/lang/String;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleUtils {

    @NotNull
    public static final MbleUtils INSTANCE = new MbleUtils();

    @NotNull
    public static final String LOG_TAG = "MBLE";

    private MbleUtils() {
    }

    public final boolean isAdvertisingDisabledInCastArea(@NotNull MbleConfigProvider configProvider, @NotNull x time, @NotNull MbleLocalStorageManager mbleLocalStorageManager) {
        List<MbleBeacon> beacons;
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(mbleLocalStorageManager, "mbleLocalStorageManager");
        MbleCastAreaConfig castAreaConfig = configProvider.getCastAreaConfig();
        if (castAreaConfig.getDisableAdvertForHours() != 0 && (beacons = castAreaConfig.getBeacons()) != null && !beacons.isEmpty()) {
            long castAreaLastScanTimestamp = mbleLocalStorageManager.getCastAreaLastScanTimestamp();
            if (castAreaLastScanTimestamp > 0 && time.i().getTimeInMillis() - castAreaLastScanTimestamp < x.I(castAreaConfig.getDisableAdvertForHours())) {
                return true;
            }
        }
        return false;
    }

    public final boolean isGeofenceAreaWithinGeofence(@NotNull MbleGeofence mbleGeofence, @Nullable List<MbleGeofence> geofenceRegionList) {
        Intrinsics.checkNotNullParameter(mbleGeofence, "mbleGeofence");
        if (geofenceRegionList != null) {
            for (MbleGeofence mbleGeofence2 : geofenceRegionList) {
                float[] fArr = new float[1];
                Location.distanceBetween(mbleGeofence.getLat(), mbleGeofence.getLon(), mbleGeofence2.getLat(), mbleGeofence2.getLon(), fArr);
                if (fArr[0] + mbleGeofence.getRadius() <= mbleGeofence2.getRadius()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isLocationPermissionGranted(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return a.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public final boolean isLocationWithinGeofence(@NotNull Location location, @Nullable List<MbleGeofence> geofenceRegionList) {
        Intrinsics.checkNotNullParameter(location, "location");
        if (geofenceRegionList != null) {
            for (MbleGeofence mbleGeofence : geofenceRegionList) {
                if (mbleGeofence != null) {
                    float[] fArr = new float[1];
                    Location.distanceBetween(location.getLatitude(), location.getLongitude(), mbleGeofence.getLat(), mbleGeofence.getLon(), fArr);
                    if (fArr[0] <= mbleGeofence.getRadius()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean isUserOptIn(@NotNull Context context, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return authenticationManager.isUserAuthenticated() && isLocationPermissionGranted(context);
    }

    @NotNull
    public final String mapMbleCoreErrorCodeToDescription(int errorCode) {
        MbleErrorCode.Companion companion = MbleErrorCode.INSTANCE;
        if (errorCode == companion.getMBLE_ADVERTISING_FAILED_ERROR()) {
            return "ADVERTISING_FAILED_ERROR";
        }
        if (errorCode == companion.getMBLE_BLUETOOTH_NOT_ENABLED_ERROR()) {
            return "BLUETOOTH_NOT_ENABLED_ERROR";
        }
        if (errorCode == companion.getMBLE_INVALID_SWID_ERROR()) {
            return "INVALID_SWID_ERROR";
        }
        if (errorCode == companion.getMBLE_TOKEN_NOT_SAVED_ERROR()) {
            return "TOKEN_NOT_SAVED_ERROR";
        }
        if (errorCode == companion.getMBLE_ADVERTISING_NO_DATA_ERROR()) {
            return "ADVERTISING_NO_DATA_ERROR";
        }
        if (errorCode == companion.getMBLE_START_ADVERTISING_NOT_ALLOWED_ERROR()) {
            return "START_ADVERTISING_NOT_ALLOWED_ERROR";
        }
        return errorCode == companion.getMBLE_TOKEN_NOT_FETCHED_ERROR() ? "TOKEN_NOT_FETCHED_ERROR" : "UNKNOWN_ERROR";
    }

    public final void showInfoLog(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void showLog(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
