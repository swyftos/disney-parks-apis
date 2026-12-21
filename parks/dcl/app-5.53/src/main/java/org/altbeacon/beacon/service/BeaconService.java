package org.altbeacon.beacon.service;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.BeaconLocalBroadcastProcessor;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.distance.ModelSpecificDistanceCalculator;
import org.altbeacon.beacon.logging.LogManager;
import org.altbeacon.beacon.startup.StartupBroadcastReceiver;
import org.altbeacon.beacon.utils.ProcessUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class BeaconService extends Service {
    private BeaconLocalBroadcastProcessor mBeaconNotificationProcessor;
    private ScanHelper mScanHelper;
    private final Handler handler = new Handler();
    final Messenger mMessenger = new Messenger(new IncomingHandler(this));

    static class IncomingHandler extends Handler {
        private final WeakReference<BeaconService> mService;

        IncomingHandler(BeaconService beaconService) {
            super(Looper.getMainLooper());
            this.mService = new WeakReference<>(beaconService);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            BeaconService beaconService = this.mService.get();
            if (beaconService != null) {
                StartRMData startRMDataFromBundle = StartRMData.fromBundle(message.getData());
                if (startRMDataFromBundle != null) {
                    int i = message.what;
                    if (i == 2) {
                        LogManager.i("BeaconService", "start ranging received", new Object[0]);
                        beaconService.startRangingBeaconsInRegion(startRMDataFromBundle.getRegionData(), new Callback(startRMDataFromBundle.getCallbackPackageName()));
                        beaconService.setScanPeriods(startRMDataFromBundle.getScanPeriod(), startRMDataFromBundle.getBetweenScanPeriod(), startRMDataFromBundle.getBackgroundFlag());
                        return;
                    }
                    if (i == 3) {
                        LogManager.i("BeaconService", "stop ranging received", new Object[0]);
                        beaconService.stopRangingBeaconsInRegion(startRMDataFromBundle.getRegionData());
                        beaconService.setScanPeriods(startRMDataFromBundle.getScanPeriod(), startRMDataFromBundle.getBetweenScanPeriod(), startRMDataFromBundle.getBackgroundFlag());
                        return;
                    }
                    if (i == 4) {
                        LogManager.i("BeaconService", "start monitoring received", new Object[0]);
                        beaconService.startMonitoringBeaconsInRegion(startRMDataFromBundle.getRegionData(), new Callback(startRMDataFromBundle.getCallbackPackageName()));
                        beaconService.setScanPeriods(startRMDataFromBundle.getScanPeriod(), startRMDataFromBundle.getBetweenScanPeriod(), startRMDataFromBundle.getBackgroundFlag());
                        return;
                    } else if (i == 5) {
                        LogManager.i("BeaconService", "stop monitoring received", new Object[0]);
                        beaconService.stopMonitoringBeaconsInRegion(startRMDataFromBundle.getRegionData());
                        beaconService.setScanPeriods(startRMDataFromBundle.getScanPeriod(), startRMDataFromBundle.getBetweenScanPeriod(), startRMDataFromBundle.getBackgroundFlag());
                        return;
                    } else if (i == 6) {
                        LogManager.i("BeaconService", "set scan intervals received", new Object[0]);
                        beaconService.setScanPeriods(startRMDataFromBundle.getScanPeriod(), startRMDataFromBundle.getBetweenScanPeriod(), startRMDataFromBundle.getBackgroundFlag());
                        return;
                    } else {
                        super.handleMessage(message);
                        return;
                    }
                }
                if (message.what == 7) {
                    LogManager.i("BeaconService", "Received settings update", new Object[0]);
                    SettingsData settingsDataFromBundle = SettingsData.fromBundle(message.getData());
                    if (settingsDataFromBundle == null) {
                        LogManager.w("BeaconService", "Settings data missing", new Object[0]);
                        return;
                    } else {
                        settingsDataFromBundle.apply(beaconService);
                        return;
                    }
                }
                LogManager.i("BeaconService", "Received unknown message from other process : " + message.what, new Object[0]);
            }
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        startForegroundIfConfigured();
        ScanHelper scanHelper = new ScanHelper(this);
        this.mScanHelper = scanHelper;
        if (scanHelper.getCycledScanner() == null) {
            this.mScanHelper.createCycledLeScanner(false, null);
        }
        this.mScanHelper.setMonitoringStatus(MonitoringStatus.getInstanceForApplication(this));
        this.mScanHelper.setRangedRegionState(new HashMap());
        this.mScanHelper.setBeaconParsers(new HashSet());
        this.mScanHelper.setExtraDataBeaconTracker(new ExtraDataBeaconTracker());
        BeaconManager instanceForApplication = BeaconManager.getInstanceForApplication(getApplicationContext());
        instanceForApplication.setScannerInSameProcess(true);
        if (instanceForApplication.isMainProcess()) {
            LogManager.i("BeaconService", "beaconService version %s is starting up on the main process", "2.19.5");
            ensureNotificationProcessorSetup();
        } else {
            LogManager.i("BeaconService", "beaconService version %s is starting up on a separate process", "2.19.5");
            ProcessUtils processUtils = new ProcessUtils(this);
            LogManager.i("BeaconService", "beaconService PID is " + processUtils.getPid() + " with process name " + processUtils.getProcessName(), new Object[0]);
        }
        String manifestMetadataValue = getManifestMetadataValue("longScanForcingEnabled");
        if (manifestMetadataValue != null && manifestMetadataValue.equals("true")) {
            LogManager.i("BeaconService", "longScanForcingEnabled to keep scans going on Android N for > 30 minutes", new Object[0]);
            if (this.mScanHelper.getCycledScanner() != null) {
                this.mScanHelper.getCycledScanner().setLongScanForcingEnabled(true);
            }
        }
        this.mScanHelper.reloadParsers();
        Beacon.setDistanceCalculator(new ModelSpecificDistanceCalculator(this, BeaconManager.getDistanceModelUpdateUrl()));
        try {
            this.mScanHelper.setSimulatedScanData((List) Class.forName("org.altbeacon.beacon.SimulatedScanData").getField("beacons").get(null));
        } catch (ClassNotFoundException unused) {
            LogManager.d("BeaconService", "No org.altbeacon.beacon.SimulatedScanData class exists.", new Object[0]);
        } catch (Exception e) {
            LogManager.e(e, "BeaconService", "Cannot get simulated Scan data.  Make sure your org.altbeacon.beacon.SimulatedScanData class defines a field with the signature 'public static List<Beacon> beacons'", new Object[0]);
        }
    }

    private void ensureNotificationProcessorSetup() {
        if (this.mBeaconNotificationProcessor == null) {
            BeaconLocalBroadcastProcessor beaconLocalBroadcastProcessor = BeaconLocalBroadcastProcessor.getInstance(this);
            this.mBeaconNotificationProcessor = beaconLocalBroadcastProcessor;
            beaconLocalBroadcastProcessor.register();
        }
    }

    private void startForegroundIfConfigured() {
        BeaconManager instanceForApplication = BeaconManager.getInstanceForApplication(getApplicationContext());
        Notification foregroundServiceNotification = instanceForApplication.getForegroundServiceNotification();
        int foregroundServiceNotificationId = instanceForApplication.getForegroundServiceNotificationId();
        if (foregroundServiceNotification != null) {
            startForeground(foregroundServiceNotificationId, foregroundServiceNotification);
        }
    }

    private String getManifestMetadataValue(String str) {
        Bundle bundle;
        try {
            ServiceInfo serviceInfo = getPackageManager().getServiceInfo(new ComponentName(this, (Class<?>) BeaconService.class), 128);
            if (serviceInfo == null || (bundle = ((PackageItemInfo) serviceInfo).metaData) == null || bundle.get(str) == null) {
                return null;
            }
            return ((PackageItemInfo) serviceInfo).metaData.get(str).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String str;
        if (intent == null) {
            str = "starting with null intent";
        } else {
            str = "starting with intent " + intent.toString();
        }
        LogManager.i("BeaconService", str, new Object[0]);
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        LogManager.i("BeaconService", "binding", new Object[0]);
        return this.mMessenger.getBinder();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        LogManager.i("BeaconService", "unbinding so destroying self", new Object[0]);
        stopForeground(true);
        stopSelf();
        return false;
    }

    @Override // android.app.Service
    public void onDestroy() {
        LogManager.e("BeaconService", "onDestroy()", new Object[0]);
        BeaconLocalBroadcastProcessor beaconLocalBroadcastProcessor = this.mBeaconNotificationProcessor;
        if (beaconLocalBroadcastProcessor != null) {
            beaconLocalBroadcastProcessor.unregister();
        }
        LogManager.i("BeaconService", "onDestroy called.  stopping scanning", new Object[0]);
        this.handler.removeCallbacksAndMessages(null);
        if (this.mScanHelper.getCycledScanner() != null) {
            this.mScanHelper.getCycledScanner().stop();
            this.mScanHelper.getCycledScanner().destroy();
        }
        this.mScanHelper.getMonitoringStatus().stopStatusPreservation();
        this.mScanHelper.terminateThreads();
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        LogManager.d("BeaconService", "task removed", new Object[0]);
        String str = Build.VERSION.RELEASE;
        if (str.contains("4.4.1") || str.contains("4.4.2") || str.contains("4.4.3")) {
            ((AlarmManager) getApplicationContext().getSystemService("alarm")).set(0, System.currentTimeMillis() + 1000, getRestartIntent());
            LogManager.d("BeaconService", "Setting a wakeup alarm to go off due to Android 4.4.2 service restarting bug.", new Object[0]);
        }
    }

    private PendingIntent getRestartIntent() {
        return PendingIntent.getBroadcast(getApplicationContext(), 1, new Intent(getApplicationContext(), (Class<?>) StartupBroadcastReceiver.class), 1140850688);
    }

    public void startRangingBeaconsInRegion(Region region, Callback callback) {
        synchronized (this.mScanHelper.getRangedRegionState()) {
            try {
                if (this.mScanHelper.getRangedRegionState().containsKey(region)) {
                    LogManager.i("BeaconService", "Already ranging that region -- will replace existing region.", new Object[0]);
                    this.mScanHelper.getRangedRegionState().remove(region);
                }
                this.mScanHelper.getRangedRegionState().put(region, new RangeState(callback));
                LogManager.d("BeaconService", "Currently ranging %s regions.", Integer.valueOf(this.mScanHelper.getRangedRegionState().size()));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.mScanHelper.getCycledScanner() != null) {
            this.mScanHelper.getCycledScanner().start();
        }
    }

    public void stopRangingBeaconsInRegion(Region region) {
        int size;
        synchronized (this.mScanHelper.getRangedRegionState()) {
            this.mScanHelper.getRangedRegionState().remove(region);
            size = this.mScanHelper.getRangedRegionState().size();
            LogManager.d("BeaconService", "Currently ranging %s regions.", Integer.valueOf(this.mScanHelper.getRangedRegionState().size()));
        }
        if (size == 0 && this.mScanHelper.getMonitoringStatus().regionsCount() == 0 && this.mScanHelper.getCycledScanner() != null) {
            this.mScanHelper.getCycledScanner().stop();
        }
    }

    public void startMonitoringBeaconsInRegion(Region region, Callback callback) {
        LogManager.d("BeaconService", "startMonitoring called", new Object[0]);
        this.mScanHelper.getMonitoringStatus().addRegion(region, callback);
        LogManager.d("BeaconService", "Currently monitoring %s regions.", Integer.valueOf(this.mScanHelper.getMonitoringStatus().regionsCount()));
        if (this.mScanHelper.getCycledScanner() != null) {
            this.mScanHelper.getCycledScanner().start();
        }
    }

    public void stopMonitoringBeaconsInRegion(Region region) {
        LogManager.d("BeaconService", "stopMonitoring called", new Object[0]);
        this.mScanHelper.getMonitoringStatus().removeRegion(region);
        LogManager.d("BeaconService", "Currently monitoring %s regions.", Integer.valueOf(this.mScanHelper.getMonitoringStatus().regionsCount()));
        if (this.mScanHelper.getMonitoringStatus().regionsCount() == 0 && this.mScanHelper.getRangedRegionState().size() == 0 && this.mScanHelper.getCycledScanner() != null) {
            this.mScanHelper.getCycledScanner().stop();
        }
    }

    public void setScanPeriods(long j, long j2, boolean z) {
        if (this.mScanHelper.getCycledScanner() != null) {
            this.mScanHelper.getCycledScanner().setScanPeriods(j, j2, z);
        }
    }

    public void reloadParsers() {
        this.mScanHelper.reloadParsers();
    }
}
