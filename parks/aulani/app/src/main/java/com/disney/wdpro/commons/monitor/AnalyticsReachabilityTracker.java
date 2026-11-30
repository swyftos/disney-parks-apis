package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Singleton
public class AnalyticsReachabilityTracker {
    private final AnalyticsHelper analyticsHelper;
    private final Bus bus;
    private final Context context;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    private final OnSingleLocationUpdateListener locationListener = new OnSingleLocationUpdateListener();
    private final LocationMonitor locationMonitor;
    private NetworkInfo previousEvent;
    private final ReachabilityMonitor reachabilityMonitor;

    @Inject
    public AnalyticsReachabilityTracker(Context context, Bus bus, ReachabilityMonitor reachabilityMonitor, LocationMonitor locationMonitor, AnalyticsHelper analyticsHelper) {
        this.context = context;
        this.locationMonitor = locationMonitor;
        this.analyticsHelper = analyticsHelper;
        this.reachabilityMonitor = reachabilityMonitor;
        this.bus = bus;
    }

    @Subscribe
    public void onNetworkReachabilityEvent(ReachabilityMonitor.NetworkReachabilityEvent networkReachabilityEvent) {
        if (networkReachabilityEvent.getChangeEvent() != null) {
            handleNetworkReachabilityChange(networkReachabilityEvent.getChangeEvent().getActiveNetworkInfo());
        }
    }

    private class OnSingleLocationUpdateListener {
        private AtomicBoolean registered;

        private OnSingleLocationUpdateListener() {
            this.registered = new AtomicBoolean(false);
        }

        @Subscribe
        public void onLocationUpdateEvent(LocationMonitorEventListener.LocationUpdateEvent locationUpdateEvent) {
            locationEventAction();
        }

        @Subscribe
        public void onNoLocationEvent(LocationMonitorEventListener.LocationNoProviderEvent locationNoProviderEvent) {
            locationEventAction();
        }

        @Subscribe
        public void onLocationUnchangedEvent(LocationMonitorEventListener.LocationUnchangedEvent locationUnchangedEvent) {
            locationEventAction();
        }

        private void locationEventAction() {
            if (AnalyticsReachabilityTracker.this.locationListener.registered.getAndSet(false)) {
                AnalyticsReachabilityTracker.this.bus.unregister(AnalyticsReachabilityTracker.this.locationListener);
            }
            AnalyticsReachabilityTracker.this.handleNetworkReachabilityChange(((ConnectivityManager) AnalyticsReachabilityTracker.this.context.getSystemService("connectivity")).getActiveNetworkInfo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleNetworkReachabilityChange(NetworkInfo networkInfo) {
        Location lastKnownLocation = this.locationMonitor.getLastKnownLocation(true);
        HashMap map = (HashMap) this.analyticsHelper.getDefaultContext();
        map.put("previous.reachability", getConnectionStatus(this.previousEvent));
        if (lastKnownLocation != null) {
            map.put("lat", String.valueOf(lastKnownLocation.getLatitude()));
            map.put("long", String.valueOf(lastKnownLocation.getLongitude()));
        }
        map.put("connectivity", (networkInfo == null || !networkInfo.isConnected()) ? EndpointInfo.UNPERSONALIZED_ENDPOINT_ID : AdobeNotificationTrackingHelper.ACTION_OPENED);
        map.put("reachability", getConnectionStatus(networkInfo));
        this.analyticsHelper.trackLocation(lastKnownLocation, map);
        this.previousEvent = networkInfo;
    }

    private String getConnectionStatus(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnected()) {
            return "Unreachable";
        }
        return networkInfo.getType() == 1 ? "WiFi" : "Phone Carrier";
    }

    public void startTracking() {
        if (this.isRunning.getAndSet(true)) {
            return;
        }
        this.bus.register(this);
        this.reachabilityMonitor.startMonitor();
    }

    public void stopTracking() {
        if (this.isRunning.getAndSet(false)) {
            this.bus.unregister(this);
            this.reachabilityMonitor.stopMonitor();
        }
    }

    public void trackNetworkAndLocationInfo() {
        trackNetworkAndLocationInfo(false);
    }

    public void trackNetworkAndLocationInfo(boolean z) {
        if (!this.locationListener.registered.getAndSet(true)) {
            this.bus.register(this.locationListener);
        }
        this.locationMonitor.scheduleSingleLocationUpdate(z);
    }
}
