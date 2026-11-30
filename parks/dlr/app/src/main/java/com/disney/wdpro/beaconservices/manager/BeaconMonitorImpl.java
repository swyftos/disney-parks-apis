package com.disney.wdpro.beaconservices.manager;

import android.content.Context;
import android.os.RemoteException;
import com.disney.wdpro.beaconservices.model.ScanConfig;
import com.disney.wdpro.beaconservices.service.BeaconGeofenceTransitionWorker;
import com.disney.wdpro.beaconservices.util.LogUtils;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.Region;
import org.json.JSONObject;
import pn0.c;
import pn0.i;
import xn0.a;
import xn0.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Singleton
@Instrumented
public class BeaconMonitorImpl implements BeaconMonitor, BeaconConfig.Listener, BeaconGeofenceTransitionWorker.TransitionHandler, a, i {
    private static final String IBEACON_FORMAT = "m:2-3=0215,i:4-19,i:20-21,i:22-23,p:24-24";
    private static final String SCAN_CONFIG = "configAndroid";
    private final tn0.a backgroundPowerSaver;
    private final GeofenceManager geofenceManager;
    private b regionBootstrap;
    private WeakReference<Context> weakContext;
    private final Map<String, BeaconMonitor.Notifier> notifiers = new HashMap();
    private final Map<String, Set<String>> notifiersRegionIds = new HashMap();
    private final Map<String, Date> regionsRangeDate = new HashMap();

    @Inject
    public BeaconMonitorImpl(Context context, BeaconConfig beaconConfig, GeofenceManager geofenceManager) {
        Context applicationContext = context.getApplicationContext();
        this.weakContext = new WeakReference<>(applicationContext);
        this.geofenceManager = geofenceManager;
        this.backgroundPowerSaver = new tn0.a(applicationContext);
        c cVarD = c.D(applicationContext);
        cVarD.u().add(new org.altbeacon.beacon.b().w(IBEACON_FORMAT));
        cVarD.h(this);
        beaconConfig.registerListener(SCAN_CONFIG, this);
        if (beaconConfig.getConfig(SCAN_CONFIG) == null) {
            setScanConfig(null);
        }
    }

    private void logFailedToRangeException(String str, Region region, RemoteException remoteException) {
        LogUtils.e(remoteException, str + region, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    private void setScanConfig(Object obj) {
        ScanConfig scanConfig;
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            if (obj == null) {
                scanConfig = null;
            } else if (obj instanceof ScanConfig) {
                scanConfig = (ScanConfig) obj;
            } else if (obj instanceof JSONObject) {
                try {
                    scanConfig = (ScanConfig) GsonInstrumentation.fromJson(new Gson(), obj.toString(), ScanConfig.class);
                } catch (JsonSyntaxException unused) {
                    scanConfig = null;
                }
            } else {
                scanConfig = null;
            }
            if (scanConfig == null) {
                scanConfig = new ScanConfig();
            }
            c cVarD = c.D(applicationContext);
            cVarD.i0(scanConfig.getForegroundScanPeriod());
            cVarD.h0(scanConfig.getForegroundBetweenScanPeriod());
            cVarD.f0(scanConfig.getBackgroundScanPeriod());
            cVarD.c0(scanConfig.getBackgroundBetweenScanPeriod());
        }
    }

    private synchronized void startMonitoring() {
        try {
            if (this.regionBootstrap != null) {
                return;
            }
            this.notifiersRegionIds.clear();
            HashSet hashSet = new HashSet();
            for (String str : this.notifiers.keySet()) {
                HashSet hashSet2 = new HashSet();
                for (Region region : this.notifiers.get(str).getRegions()) {
                    hashSet.add(region);
                    hashSet2.add(region.e());
                }
                if (!hashSet2.isEmpty()) {
                    this.notifiersRegionIds.put(str, hashSet2);
                }
            }
            if (!hashSet.isEmpty()) {
                this.regionBootstrap = new b(this, new ArrayList(hashSet));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void stopMonitoring() {
        b bVar = this.regionBootstrap;
        if (bVar == null) {
            return;
        }
        bVar.g();
        this.regionBootstrap = null;
        this.notifiersRegionIds.clear();
        this.regionsRangeDate.clear();
    }

    public void didDetermineStateForRegion(int i, Region region) {
    }

    public void didEnterRegion(Region region) {
        LogUtils.d("didEnterRegion: %s", region != null ? region : "");
        boolean z = false;
        for (BeaconMonitor.Notifier notifier : new ArrayList(this.notifiers.values())) {
            if (notifier.getRegions().contains(region)) {
                notifier.didEnterRegion(region);
                if (!z && notifier.getRangingDuration(region) > 0) {
                    z = true;
                }
            }
        }
        Context applicationContext = getApplicationContext();
        if (!z || applicationContext == null || this.regionBootstrap == null) {
            return;
        }
        try {
            c.D(applicationContext).n0(region);
            this.regionsRangeDate.put(region.e(), new Date());
        } catch (RemoteException e) {
            logFailedToRangeException("Failed to start ranging beacon region: ", region, e);
        }
    }

    public void didExitRegion(Region region) {
        LogUtils.d("didExitRegion: %s", region != null ? region : "");
        Context applicationContext = getApplicationContext();
        if (applicationContext != null && this.regionBootstrap != null) {
            try {
                c.D(applicationContext).p0(region);
                this.regionsRangeDate.remove(region.e());
            } catch (RemoteException e) {
                logFailedToRangeException("Failed to stop ranging beacon region: ", region, e);
            }
        }
        for (BeaconMonitor.Notifier notifier : new ArrayList(this.notifiers.values())) {
            if (notifier.getRegions().contains(region)) {
                notifier.didExitRegion(region);
            }
        }
    }

    public void didRangeBeaconsInRegion(Collection<Beacon> collection, Region region) {
        Date date = this.regionsRangeDate.get(region.e());
        boolean z = true;
        if (date != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - date.getTime();
            for (BeaconMonitor.Notifier notifier : new ArrayList(this.notifiers.values())) {
                if (notifier.getRegions().contains(region) && jCurrentTimeMillis <= notifier.getRangingDuration(region)) {
                    notifier.didRangeBeaconsInRegion(collection, region);
                    z = false;
                }
            }
        }
        Context applicationContext = getApplicationContext();
        if (!z || applicationContext == null || this.regionBootstrap == null) {
            return;
        }
        try {
            c.D(applicationContext).p0(region);
            this.regionsRangeDate.remove(region.e());
        } catch (RemoteException e) {
            logFailedToRangeException("Failed to stop ranging beacon region: ", region, e);
        }
    }

    public Context getApplicationContext() {
        return this.weakContext.get();
    }

    @Override // com.disney.wdpro.beaconservices.service.BeaconGeofenceTransitionWorker.TransitionHandler
    public void onBeaconGeofenceTransition(String str, int i) {
        Set<String> enteredGeofences = this.geofenceManager.getEnteredGeofences();
        if (enteredGeofences.contains(str)) {
            startMonitoring();
        } else if (enteredGeofences.isEmpty()) {
            stopMonitoring();
        }
    }

    @Override // com.disney.wdpro.beaconservices.manager.BeaconConfig.Listener
    public void onHandleConfig(Object obj) {
        setScanConfig(obj);
    }

    @Override // com.disney.wdpro.beaconservices.manager.BeaconMonitor
    public synchronized BeaconMonitor.Notifier registerNotifier(String str, BeaconMonitor.Notifier notifier) {
        BeaconMonitor.Notifier notifierUnregisterNotifier;
        try {
            notifierUnregisterNotifier = unregisterNotifier(str);
            this.notifiers.put(str, notifier);
            if (this.regionBootstrap != null) {
                HashSet hashSet = new HashSet();
                for (Region region : notifier.getRegions()) {
                    this.regionBootstrap.f(region);
                    hashSet.add(region.e());
                }
                if (!hashSet.isEmpty()) {
                    this.notifiersRegionIds.put(str, hashSet);
                }
            } else if (!this.geofenceManager.getEnteredGeofences().isEmpty()) {
                startMonitoring();
            }
        } catch (Throwable th) {
            throw th;
        }
        return notifierUnregisterNotifier;
    }

    @Override // com.disney.wdpro.beaconservices.manager.BeaconMonitor
    public synchronized BeaconMonitor.Notifier unregisterNotifier(String str) {
        BeaconMonitor.Notifier notifierRemove = this.notifiers.remove(str);
        if (notifierRemove != null && this.regionBootstrap != null) {
            if (this.notifiers.isEmpty()) {
                stopMonitoring();
                return notifierRemove;
            }
            Set<String> setRemove = this.notifiersRegionIds.remove(str);
            if (setRemove == null) {
                return notifierRemove;
            }
            Iterator<Set<String>> it = this.notifiersRegionIds.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    if (setRemove.remove(it2.next()) && setRemove.isEmpty()) {
                        return notifierRemove;
                    }
                }
            }
            Context applicationContext = getApplicationContext();
            if (applicationContext == null) {
                return notifierRemove;
            }
            for (Region region : c.D(applicationContext).F()) {
                if (setRemove.remove(region.e())) {
                    this.regionBootstrap.h(region);
                    this.regionsRangeDate.remove(region.e());
                    if (setRemove.isEmpty()) {
                        return notifierRemove;
                    }
                }
            }
            return notifierRemove;
        }
        return notifierRemove;
    }
}
