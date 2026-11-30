package com.disney.shdr.geo_location.service;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.Renderer;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.shdr.geo_location.manager.GeofenceManager;
import com.disney.shdr.geo_location.manager.LocalNotificationHelper;
import com.disney.wdpro.support.permission.Permission;
import com.google.common.net.HttpHeaders;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GeofencingTask {
    private static GeofencingTask instance;
    private Context context;
    private Handler mainThreadHandler = new Handler(Looper.getMainLooper());

    public GeofencingTask(Context context) {
        this.context = context;
    }

    public static GeofencingTask start(Context context) {
        if (instance == null) {
            GeofencingTask geofencingTask = new GeofencingTask(context);
            instance = geofencingTask;
            geofencingTask.start();
        }
        return instance;
    }

    public void getCurrentLocation(final String str, final Context context) {
        if (ContextCompat.checkSelfPermission(context.getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") != 0 && ContextCompat.checkSelfPermission(context, Permission.ACCESS_COARSE_LOCATION) != 0) {
            LocalNotificationHelper.getInstance().sendLocalNotification(context.getApplicationContext(), HttpHeaders.WARNING, "Permission is denied!");
            return;
        }
        final LocationManager locationManager = (LocationManager) context.getApplicationContext().getSystemService("location");
        if (!locationManager.isProviderEnabled(str)) {
            LocalNotificationHelper.getInstance().sendLocalNotification(context, HttpHeaders.WARNING, "Provider is disabled!");
            return;
        }
        final LocationListener locationListener = new LocationListener() { // from class: com.disney.shdr.geo_location.service.GeofencingTask.2
            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                locationManager.removeUpdates(this);
                LocalNotificationHelper.getInstance().sendLocalNotification(context, str + " provider: onLocationChanged", "latitude:" + location.getLatitude() + ", longitude:" + location.getLongitude());
                GeofenceManager.checkIsInGeofence(context.getApplicationContext(), location, GeoLocationUtil.ENABLE_REPEAT_GEOFENCING);
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str2) {
                LocalNotificationHelper.getInstance().sendLocalNotification(context, "onProviderDisabled", "onProviderDisabled:" + str2);
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str2) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str2, int i, Bundle bundle) {
            }
        };
        locationManager.requestLocationUpdates(str, 0L, 0.0f, locationListener);
        this.mainThreadHandler.postDelayed(new Runnable() { // from class: com.disney.shdr.geo_location.service.GeofencingTask.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                locationManager.removeUpdates(locationListener);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
        this.mainThreadHandler.postDelayed(new Runnable() { // from class: com.disney.shdr.geo_location.service.GeofencingTask.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LocalNotificationHelper.getInstance().sendLocalNotification(context.getApplicationContext(), "GeofencingTask", "mainThreadHandler.postDelayed");
                GeofencingTask.this.getCurrentLocation("gps", context.getApplicationContext());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, GeoLocationUtil.GEOFENCING_TIMER_INTERVAL);
    }

    public void start() {
        this.mainThreadHandler.postDelayed(new Runnable() { // from class: com.disney.shdr.geo_location.service.GeofencingTask.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LocalNotificationHelper.getInstance().sendLocalNotification(GeofencingTask.this.context, "GeofencingTask", "run~");
                GeofencingTask geofencingTask = GeofencingTask.this;
                geofencingTask.getCurrentLocation("gps", geofencingTask.context.getApplicationContext());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, GeoLocationUtil.GEOFENCING_TIMER_INTERVAL);
    }
}
