package com.disney.wdpro.facilityui.util;

import android.location.Location;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.utils.DistanceUtil;
import com.disney.wdpro.tangram.util.TangramUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J&\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/facilityui/util/DistancesUtils;", "", "<init>", "()V", "EARTH_RADIUS", "", "MAX_REFRESH_DISTANCE_VALUE", "", "USER_LAT", "getUSER_LAT", "()D", "setUSER_LAT", "(D)V", "USER_LNG", "getUSER_LNG", "setUSER_LNG", "rad", "d", "DistanceOfTwoPoints", "lat1", "lng1", "lat2", "lng2", "lastLatLng", "Lcom/baidu/mapapi/model/LatLng;", "isRefreshDistances", "", "userLocation", "Landroid/location/Location;", "isOutDistance", "distances", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DistancesUtils {
    private static final double EARTH_RADIUS = 6378137.0d;
    private static final int MAX_REFRESH_DISTANCE_VALUE = 50;
    private static double USER_LAT;
    private static double USER_LNG;
    public static final DistancesUtils INSTANCE = new DistancesUtils();
    private static LatLng lastLatLng = new LatLng(TangramUtils.DEFAULT_ZERO_MARGIN, TangramUtils.DEFAULT_ZERO_MARGIN);

    private DistancesUtils() {
    }

    public static final boolean isOutDistance(double distances) {
        return distances >= 50.0d;
    }

    public static final boolean isRefreshDistances(Location userLocation) {
        Intrinsics.checkNotNullParameter(userLocation, "userLocation");
        LatLng latLng = new LatLng(userLocation.getLatitude(), userLocation.getLongitude());
        if (!isOutDistance(DistanceUtil.getDistance(lastLatLng, latLng))) {
            return false;
        }
        lastLatLng = latLng;
        return true;
    }

    private final double rad(double d) {
        return (d * 3.141592653589793d) / 180.0d;
    }

    public final double DistanceOfTwoPoints(double lat1, double lng1, double lat2, double lng2) {
        return DistanceUtil.getDistance(new LatLng(lat1, lng1), new LatLng(lat2, lng2));
    }

    public final double getUSER_LAT() {
        return USER_LAT;
    }

    public final double getUSER_LNG() {
        return USER_LNG;
    }

    public final void setUSER_LAT(double d) {
        USER_LAT = d;
    }

    public final void setUSER_LNG(double d) {
        USER_LNG = d;
    }
}
