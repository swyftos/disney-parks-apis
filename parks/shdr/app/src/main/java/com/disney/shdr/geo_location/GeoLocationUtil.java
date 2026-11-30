package com.disney.shdr.geo_location;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationManager;
import android.os.SystemClock;
import com.disney.shdr.geo_location.manager.GeofenceManager;
import com.disney.shdr.geo_location.manager.LocalNotificationHelper;
import com.disney.shdr.geo_location.model.POIInfo;
import com.disney.shdr.geo_location.model.POIList;
import com.disney.shdr.geo_location.service.GeofencingJobService;
import com.disney.shdr.geo_location.service.GeofencingTimerService;
import com.disney.shdr.geo_location.service.POIApiClient;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GeoLocationUtil {
    public static boolean ENABLE_REPEAT_GEOFENCING = false;
    public static final long GEOFENCING_JOB_SERVICVE_INTERVAL = 1800000;
    public static long GEOFENCING_TIMER_INTERVAL = 60000;
    public static final int GEO_FENCE_MAXIMUM_LIMIT = 10;
    public static final String GUEST_POSITION_POI_LIST_KEY = "guest_position_poi_list";
    public static final String POI_LIST_CREATE_DATE_KEY = "poi_list_create_date";
    public static final String POI_LIST_KEY = "poi_list";
    public static final long RECENT_UPDATE_THRESHOLD_IN_MILLIS = 60000;
    public static final long RECENT_UPDATE_THRESHOLD_IN_NANOS = 60000000000L;
    public static final String TAG = "com.disney.shdr.geo_location.GeoLocationUtil";
    public static final String ZOOTOPIA = "zootopia";
    LocationMonitor LocationMonitor;
    long MS_TO_NS = 1000000;
    GeoLocationConfiguration geoLocationConfiguration;
    GeoLocationServiceEnvironment geoLocationServiceEnvironment;
    Intent intentTimerService;
    LocationManager locationManager;
    POIApiClient poiApiClient;

    @Inject
    public GeoLocationUtil(POIApiClient pOIApiClient, GeoLocationServiceEnvironment geoLocationServiceEnvironment, GeoLocationConfiguration geoLocationConfiguration, LocationMonitor locationMonitor) {
        this.poiApiClient = pOIApiClient;
        this.geoLocationServiceEnvironment = geoLocationServiceEnvironment;
        this.geoLocationConfiguration = geoLocationConfiguration;
        this.LocationMonitor = locationMonitor;
    }

    private Location getBestLastLocation(Context context) {
        if (SharedPreferenceUtility.getBoolean(context, "homepageLocationToggle", false)) {
            return null;
        }
        if (this.locationManager == null) {
            this.locationManager = (LocationManager) context.getSystemService("location");
        }
        List<String> allProviders = this.locationManager.getAllProviders();
        long systemElapsedTimeInNanos = getSystemElapsedTimeInNanos() - RECENT_UPDATE_THRESHOLD_IN_NANOS;
        Iterator<String> it = allProviders.iterator();
        long j = Long.MIN_VALUE;
        float f = Float.MAX_VALUE;
        Location lastKnownLocation = null;
        while (it.hasNext()) {
            try {
                lastKnownLocation = this.locationManager.getLastKnownLocation(it.next());
                if (lastKnownLocation != null) {
                    float accuracy = lastKnownLocation.getAccuracy();
                    long elapsedTimeInNanos = getElapsedTimeInNanos(lastKnownLocation);
                    if (elapsedTimeInNanos > systemElapsedTimeInNanos && accuracy < f) {
                        f = accuracy;
                    } else if (elapsedTimeInNanos >= systemElapsedTimeInNanos || f != Float.MAX_VALUE || elapsedTimeInNanos <= j) {
                    }
                    j = elapsedTimeInNanos;
                }
            } catch (SecurityException unused) {
            }
        }
        if (lastKnownLocation == null || !new Time().isToday(lastKnownLocation.getTime())) {
            return null;
        }
        return lastKnownLocation;
    }

    private void startLocationJobSchedule(Context context) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        JobInfo jobInfoBuild = new JobInfo.Builder(R.drawable.ic_launcher, new ComponentName(context, (Class<?>) GeofencingJobService.class)).setPeriodic(GEOFENCING_JOB_SERVICVE_INTERVAL).build();
        if (jobScheduler == null) {
            LocalNotificationHelper.getInstance().sendLocalNotification(context, "Warning!", "jobScheduler == null");
        } else {
            jobScheduler.schedule(jobInfoBuild);
        }
    }

    public long getElapsedTimeInNanos(Location location) {
        return location.getElapsedRealtimeNanos();
    }

    public long getSystemElapsedTimeInNanos() {
        return SystemClock.elapsedRealtimeNanos();
    }

    public void initGeolocationService(final Context context, GeofenceEventsListener geofenceEventsListener) {
        final String geoLocationServiceUrl;
        GeoLocationConfiguration geoLocationConfiguration = this.geoLocationConfiguration;
        if (geoLocationConfiguration == null || !geoLocationConfiguration.isInParkTestModeEnabled()) {
            geoLocationServiceUrl = this.geoLocationServiceEnvironment.getGeoLocationServiceUrl();
            LocalNotificationHelper.isEnabled = false;
        } else {
            LocalNotificationHelper.isEnabled = true;
            geoLocationServiceUrl = "https://raw.githubusercontent.com/ruobin/json_faker/master";
        }
        GeofenceManager.setGeofenceEventListener(geofenceEventsListener);
        GeoLocationConfiguration geoLocationConfiguration2 = this.geoLocationConfiguration;
        if (geoLocationConfiguration2 != null) {
            GEOFENCING_TIMER_INTERVAL = geoLocationConfiguration2.geofencingInterval() * 1000;
            ENABLE_REPEAT_GEOFENCING = this.geoLocationConfiguration.repeatGeofencingEnabled();
        }
        this.locationManager = (LocationManager) context.getSystemService("location");
        final Location bestLastLocation = getBestLastLocation(context);
        POIList pOIList = (POIList) SharedPreferenceUtility.getObject(context, POI_LIST_KEY, null, POIList.class);
        if (!new Time().isToday(SharedPreferenceUtility.getLong(context, POI_LIST_CREATE_DATE_KEY, 0L))) {
            Executors.newSingleThreadExecutor().submit(new Runnable() { // from class: com.disney.shdr.geo_location.GeoLocationUtil.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        POIList pOIListDownloadPOIList = GeoLocationUtil.this.poiApiClient.downloadPOIList(geoLocationServiceUrl);
                        if (pOIListDownloadPOIList == null || pOIListDownloadPOIList.size() > 10) {
                            pOIListDownloadPOIList = new POIList();
                        }
                        LocalNotificationHelper.getInstance().sendLocalNotification(context, "POI Download", "total " + pOIListDownloadPOIList.size() + " POIs.", 0);
                        SharedPreferenceUtility.putObject(context, GeoLocationUtil.POI_LIST_KEY, pOIListDownloadPOIList, POIList.class);
                        SharedPreferenceUtility.putLong(context, GeoLocationUtil.POI_LIST_CREATE_DATE_KEY, new Date().getTime());
                        GeofenceManager.checkIsInGeofence(context, bestLastLocation, GeoLocationUtil.ENABLE_REPEAT_GEOFENCING);
                    } catch (IOException e) {
                        ExceptionHandler.io(e);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        if (pOIList != null && pOIList.size() > 0) {
            GeofenceManager.checkIsInGeofence(context, bestLastLocation, ENABLE_REPEAT_GEOFENCING);
        }
        Intent intent = new Intent(context, (Class<?>) GeofencingTimerService.class);
        this.intentTimerService = intent;
        context.startService(intent);
        startLocationJobSchedule(context);
    }

    public boolean isInParkBounds(Context context) {
        return GeofenceManager.checkInParkBounds(context, getBestLastLocation(context));
    }

    public boolean isInParkBounds(Context context, Location location) {
        return GeofenceManager.checkInParkBounds(context, location);
    }

    public boolean isInZootopia(Context context) {
        POIList pOIList = (POIList) SharedPreferenceUtility.getObject(context, GUEST_POSITION_POI_LIST_KEY, null, POIList.class);
        if (pOIList == null || pOIList.isEmpty()) {
            return false;
        }
        Iterator<POIInfo> it = pOIList.iterator();
        while (it.hasNext()) {
            if (it.next().getName().toLowerCase().contains(ZOOTOPIA)) {
                return true;
            }
        }
        return false;
    }

    public void modifyGeofencingTimerInterval(int i) {
        if (i > 0) {
            GEOFENCING_TIMER_INTERVAL = ((long) i) * 1000;
        } else {
            GEOFENCING_TIMER_INTERVAL = 60000L;
        }
    }

    public void restoreGeofencingTimerInterval() {
        GeoLocationConfiguration geoLocationConfiguration = this.geoLocationConfiguration;
        if (geoLocationConfiguration != null) {
            GEOFENCING_TIMER_INTERVAL = ((long) geoLocationConfiguration.geofencingInterval()) * 1000;
        } else {
            GEOFENCING_TIMER_INTERVAL = 60000L;
        }
    }

    public void stopGeofencingTimerService(Context context) {
        Intent intent = this.intentTimerService;
        if (intent != null) {
            context.stopService(intent);
            this.intentTimerService = null;
        }
    }
}
