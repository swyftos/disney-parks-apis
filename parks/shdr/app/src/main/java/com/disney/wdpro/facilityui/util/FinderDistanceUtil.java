package com.disney.wdpro.facilityui.util;

import android.content.Context;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.utils.DistanceUtil;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.LocationManager;
import com.disney.wdpro.tangram.util.TangramUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u001a\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0007J\u001a\u0010\t\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\"\u0010\t\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0012\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0007J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/util/FinderDistanceUtil;", "", "<init>", "()V", "isValidLatLng", "", "latitude", "", "longitude", "shouldShowDistance", "context", "Landroid/content/Context;", "distance", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "geoLocationUtil", "Lcom/disney/shdr/geo_location/GeoLocationUtil;", "isLocationPermissionGranted", "hasLocationPermissionAndEnteredPark", "getDistanceFromUser", "targetLocation", "Lcom/baidu/mapapi/model/LatLng;", "getFormatDistance", "", "getNearbyFacilityFormatDistance", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderDistanceUtil {
    public static final FinderDistanceUtil INSTANCE = new FinderDistanceUtil();

    private FinderDistanceUtil() {
    }

    public static final double getDistanceFromUser(LatLng targetLocation) {
        DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
        LatLng latLng = new LatLng(distancesUtils.getUSER_LAT(), distancesUtils.getUSER_LNG());
        if (isValidLatLng(latLng.latitude, latLng.longitude) && targetLocation != null && isValidLatLng(targetLocation.latitude, targetLocation.longitude)) {
            return DistanceUtil.getDistance(latLng, targetLocation);
        }
        return -1.0d;
    }

    public static final String getFormatDistance(Context context, double distance) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = (int) distance;
        if (i <= 1000) {
            return context.getString(R.string.item_distance, String.valueOf(i));
        }
        try {
            int i2 = R.string.item_distances;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i / 1000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return context.getString(i2, str);
        } catch (NumberFormatException e) {
            ExceptionHandler.normal(e).handleException();
            return "";
        }
    }

    public static final String getNearbyFacilityFormatDistance(Context context, double distance) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = (int) distance;
        if (i <= 1000) {
            return context.getString(R.string.finder_detail_nearby_item_distance, String.valueOf(i));
        }
        try {
            int i2 = R.string.finder_detail_nearby_item_distances;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i / 1000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return context.getString(i2, str);
        } catch (NumberFormatException e) {
            ExceptionHandler.normal(e).handleException();
            return "";
        }
    }

    public static final boolean hasLocationPermissionAndEnteredPark(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isLocationPermissionGranted(context) && LocationManager.INSTANCE.getInstance().getInPark();
    }

    public static final boolean isLocationPermissionGranted(Context context) {
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        Intrinsics.checkNotNull(context);
        return finderUtils.hasPermission(context, "android.permission.ACCESS_FINE_LOCATION");
    }

    public static final boolean isValidLatLng(double latitude, double longitude) {
        return -90.0d <= latitude && latitude <= 90.0d && -180.0d <= longitude && longitude <= 180.0d && !Double.isNaN(latitude) && !Double.isNaN(longitude) && !Double.isInfinite(latitude) && !Double.isInfinite(longitude);
    }

    public static final boolean shouldShowDistance(Context context, double distance) {
        return isLocationPermissionGranted(context) && LocationManager.INSTANCE.getInstance().getInPark() && distance >= TangramUtils.DEFAULT_ZERO_MARGIN;
    }

    public static final boolean shouldShowDistance(FinderItem finderItem, Context context) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return isLocationPermissionGranted(context) && isValidLatLng(finderItem.getLatitude(), finderItem.getLongitude()) && LocationManager.INSTANCE.getInstance().getInPark();
    }

    public static final boolean shouldShowDistance(FinderItem finderItem, Context context, GeoLocationUtil geoLocationUtil) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(geoLocationUtil, "geoLocationUtil");
        return isLocationPermissionGranted(context) && isValidLatLng(finderItem.getLatitude(), finderItem.getLongitude()) && geoLocationUtil.isInParkBounds(context);
    }
}
