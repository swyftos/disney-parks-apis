package com.disney.shdr.geo_location.manager;

import android.content.Context;
import android.location.Location;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.utils.CoordinateConverter;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.shdr.geo_location.GeofenceEventsListener;
import com.disney.shdr.geo_location.model.POIInfo;
import com.disney.shdr.geo_location.model.POIList;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.google.gson.Gson;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GeofenceManager {
    private static GeofenceEventsListener geofenceEventsListener;

    public static boolean checkInParkBounds(Context context, Location location) {
        if (location == null) {
            return false;
        }
        LatLng latLngConvertLocationToLatLng = convertLocationToLatLng(location);
        POIList pOIList = null;
        RemoteConfig remoteConfig = (RemoteConfig) SharedPreferenceUtility.getObject(context, RemoteConfig.class.getSimpleName(), null, RemoteConfig.class);
        if (remoteConfig != null && remoteConfig.getValues() != null && remoteConfig.getValues().getInParkBounds() != null) {
            pOIList = (POIList) new Gson().fromJson(remoteConfig.getValues().getInParkBounds(), POIList.class);
        }
        SharedPreferenceUtility.remove(context, GeoLocationUtil.GUEST_POSITION_POI_LIST_KEY);
        if (pOIList == null || pOIList.size() <= 0) {
            return false;
        }
        POIList pOIList2 = new POIList();
        for (int i = 0; i < pOIList.size(); i++) {
            POIInfo pOIInfo = pOIList.get(i);
            float[] fArr = new float[5];
            Location.distanceBetween(latLngConvertLocationToLatLng.latitude, latLngConvertLocationToLatLng.longitude, pOIInfo.getLatitude(), pOIInfo.getLongitude(), fArr);
            if (fArr[0] < pOIInfo.getRadius()) {
                pOIList2.add(pOIInfo);
            }
        }
        SharedPreferenceUtility.putObject(context, GeoLocationUtil.GUEST_POSITION_POI_LIST_KEY, pOIList2, POIList.class);
        boolean z = !pOIList2.isEmpty();
        GeofenceEventsListener geofenceEventsListener2 = geofenceEventsListener;
        if (geofenceEventsListener2 != null) {
            geofenceEventsListener2.onInParkBounds(z);
        }
        return z;
    }

    public static void checkIsInGeofence(Context context, Location location, boolean z) {
        if (location == null) {
            return;
        }
        checkInParkBounds(context, location);
        checkOnEnterGeofence(context, location, z);
    }

    private static void checkOnEnterGeofence(Context context, Location location, boolean z) {
        try {
            POIList pOIList = (POIList) SharedPreferenceUtility.getObject(context, GeoLocationUtil.POI_LIST_KEY, null, POIList.class);
            if (pOIList == null || pOIList.size() <= 0) {
                return;
            }
            for (int size = pOIList.size() - 1; size >= 0; size--) {
                POIInfo pOIInfo = pOIList.get(size);
                float[] fArr = new float[5];
                Location.distanceBetween(location.getLatitude(), location.getLongitude(), pOIInfo.getGPSLatitude(), pOIInfo.getGPSLongitude(), fArr);
                if (fArr[0] < pOIInfo.getRadius()) {
                    LocalNotificationHelper.getInstance().sendLocalNotification(context, "Geofencing Check", "Entered geofence with ID:" + pOIInfo.getAid());
                    onEnterGeofence(pOIInfo.getAid());
                }
            }
            if (z) {
                return;
            }
            SharedPreferenceUtility.putObject(context, GeoLocationUtil.POI_LIST_KEY, pOIList, POIList.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static LatLng convertLocationToLatLng(Location location) {
        CoordinateConverter coordinateConverter = new CoordinateConverter();
        coordinateConverter.from(CoordinateConverter.CoordType.GPS);
        coordinateConverter.coord(new LatLng(location.getLatitude(), location.getLongitude()));
        return coordinateConverter.convert();
    }

    public static void onEnterGeofence(String str) {
        GeofenceEventsListener geofenceEventsListener2 = geofenceEventsListener;
        if (geofenceEventsListener2 != null) {
            geofenceEventsListener2.onEnterGeofence(str);
        }
    }

    public static void setGeofenceEventListener(GeofenceEventsListener geofenceEventsListener2) {
        geofenceEventsListener = geofenceEventsListener2;
    }
}
