package org.altbeacon.beacon.service;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.Intent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import org.altbeacon.beacon.Beacon;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.BeaconParser;
import org.altbeacon.beacon.Region;
import org.altbeacon.beacon.logging.LogManager;
import org.altbeacon.beacon.service.scanner.CycledLeScanCallback;
import org.altbeacon.beacon.service.scanner.CycledLeScanner;
import org.altbeacon.beacon.service.scanner.DistinctPacketDetector;
import org.altbeacon.beacon.service.scanner.NonBeaconLeScanCallback;
import org.altbeacon.beacon.service.scanner.ScanFilterUtils;
import org.altbeacon.beacon.startup.StartupBroadcastReceiver;
import org.altbeacon.bluetooth.BluetoothCrashResolver;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Instrumented
class ScanHelper {
    private static final String TAG = "ScanHelper";
    private BeaconManager mBeaconManager;
    private Context mContext;
    private CycledLeScanner mCycledScanner;
    private ExecutorService mExecutor;
    private MonitoringStatus mMonitoringStatus;
    private final Map<Region, RangeState> mRangedRegionState = new HashMap();
    private DistinctPacketDetector mDistinctPacketDetector = new DistinctPacketDetector();
    private ExtraDataBeaconTracker mExtraDataBeaconTracker = new ExtraDataBeaconTracker();
    private Set<BeaconParser> mBeaconParsers = new HashSet();
    private List<Beacon> mSimulatedScanData = null;
    private final CycledLeScanCallback mCycledLeScanCallback = new CycledLeScanCallback() { // from class: org.altbeacon.beacon.service.ScanHelper.1
        @Override // org.altbeacon.beacon.service.scanner.CycledLeScanCallback
        @TargetApi(11)
        public void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr, long j) {
            ScanHelper.this.processScanResult(bluetoothDevice, i, bArr, j);
        }

        @Override // org.altbeacon.beacon.service.scanner.CycledLeScanCallback
        @SuppressLint({"WrongThread"})
        public void onCycleEnd() {
            BeaconManager.getBeaconSimulator();
            if (LogManager.isVerboseLoggingEnabled()) {
                LogManager.d(ScanHelper.TAG, "Beacon simulator not enabled", new Object[0]);
            }
            ScanHelper.this.mDistinctPacketDetector.clearDetections();
            ScanHelper.this.mMonitoringStatus.updateNewlyOutside();
            ScanHelper.this.processRangeData();
        }
    };

    ScanHelper(Context context) {
        LogManager.d(TAG, "new ScanHelper", new Object[0]);
        this.mContext = context;
        this.mBeaconManager = BeaconManager.getInstanceForApplication(context);
    }

    private ExecutorService getExecutor() {
        ExecutorService executorService = this.mExecutor;
        if (executorService != null && executorService.isShutdown()) {
            LogManager.w(TAG, "ThreadPoolExecutor unexpectedly shut down", new Object[0]);
        }
        if (this.mExecutor == null) {
            LogManager.d(TAG, "ThreadPoolExecutor created", new Object[0]);
            this.mExecutor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() + 1);
        }
        return this.mExecutor;
    }

    void terminateThreads() {
        ExecutorService executorService = this.mExecutor;
        if (executorService != null) {
            executorService.shutdown();
            try {
                if (!this.mExecutor.awaitTermination(10L, TimeUnit.MILLISECONDS)) {
                    LogManager.e(TAG, "Can't stop beacon parsing thread.", new Object[0]);
                }
            } catch (InterruptedException unused) {
                LogManager.e(TAG, "Interrupted waiting to stop beacon parsing thread.", new Object[0]);
            }
            this.mExecutor = null;
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        terminateThreads();
    }

    CycledLeScanner getCycledScanner() {
        return this.mCycledScanner;
    }

    MonitoringStatus getMonitoringStatus() {
        return this.mMonitoringStatus;
    }

    void setMonitoringStatus(MonitoringStatus monitoringStatus) {
        this.mMonitoringStatus = monitoringStatus;
    }

    Map<Region, RangeState> getRangedRegionState() {
        return this.mRangedRegionState;
    }

    void setRangedRegionState(Map<Region, RangeState> map) {
        LogManager.d(TAG, "rangeRegionState updated with %d regions", Integer.valueOf(map.size()));
        synchronized (this.mRangedRegionState) {
            this.mRangedRegionState.clear();
            this.mRangedRegionState.putAll(map);
        }
    }

    void setExtraDataBeaconTracker(ExtraDataBeaconTracker extraDataBeaconTracker) {
        this.mExtraDataBeaconTracker = extraDataBeaconTracker;
    }

    void setBeaconParsers(Set<BeaconParser> set) {
        String str = TAG;
        LogInstrumentation.d(str, "BeaconParsers set to  count: " + set.size());
        if (set.size() > 0) {
            LogInstrumentation.d(str, "First parser layout: " + set.iterator().next().getLayout());
        }
        this.mBeaconParsers = set;
    }

    void setSimulatedScanData(List<Beacon> list) {
        this.mSimulatedScanData = list;
    }

    void createCycledLeScanner(boolean z, BluetoothCrashResolver bluetoothCrashResolver) {
        this.mCycledScanner = CycledLeScanner.createScanner(this.mContext, 1100L, 0L, z, this.mCycledLeScanCallback, bluetoothCrashResolver);
    }

    @TargetApi(11)
    void processScanResult(BluetoothDevice bluetoothDevice, int i, byte[] bArr, long j) {
        this.mBeaconManager.getNonBeaconLeScanCallback();
        try {
            getExecutor().execute(new ScanProcessorRunnable(null, new ScanData(bluetoothDevice, i, bArr, j)));
        } catch (OutOfMemoryError unused) {
            LogManager.w(TAG, "Ignoring scan result because we cannot start a thread to keep up.", new Object[0]);
        } catch (RejectedExecutionException unused2) {
            LogManager.w(TAG, "Ignoring scan result because we cannot keep up.", new Object[0]);
        }
    }

    void reloadParsers() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.mBeaconManager.getBeaconParsers());
        boolean z = true;
        for (BeaconParser beaconParser : this.mBeaconManager.getBeaconParsers()) {
            if (beaconParser.getExtraDataParsers().size() > 0) {
                hashSet.addAll(beaconParser.getExtraDataParsers());
                z = false;
            }
        }
        this.mBeaconParsers = hashSet;
        this.mExtraDataBeaconTracker = new ExtraDataBeaconTracker(z);
    }

    void startAndroidOBackgroundScan(Set<BeaconParser> set) {
        startAndroidOBackgroundScan(set, null);
    }

    void startAndroidOBackgroundScan(Set<BeaconParser> set, List<Region> list) {
        ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(0).build();
        List<ScanFilter> listCreateScanFiltersForBeaconParsers = new ScanFilterUtils().createScanFiltersForBeaconParsers(new ArrayList(set), list);
        try {
            BluetoothAdapter adapter = ((BluetoothManager) this.mContext.getApplicationContext().getSystemService("bluetooth")).getAdapter();
            if (adapter == null) {
                LogManager.w(TAG, "Failed to construct a BluetoothAdapter", new Object[0]);
                return;
            }
            if (!adapter.isEnabled()) {
                LogManager.w(TAG, "Failed to start background scan on Android O: BluetoothAdapter is not enabled", new Object[0]);
                return;
            }
            BluetoothLeScanner bluetoothLeScanner = adapter.getBluetoothLeScanner();
            if (bluetoothLeScanner != null) {
                int iStartScan = bluetoothLeScanner.startScan(listCreateScanFiltersForBeaconParsers, scanSettingsBuild, getScanCallbackIntent());
                if (iStartScan != 0) {
                    LogManager.e(TAG, "Failed to start background scan on Android O.  Code: " + iStartScan, new Object[0]);
                    return;
                }
                LogManager.d(TAG, "Started passive beacon scan", new Object[0]);
                return;
            }
            LogManager.e(TAG, "Failed to start background scan on Android O: scanner is null", new Object[0]);
        } catch (NullPointerException e) {
            LogManager.e(TAG, "NullPointerException starting Android O background scanner", e);
        } catch (SecurityException unused) {
            LogManager.e(TAG, "SecurityException making Android O background scanner", new Object[0]);
        } catch (RuntimeException e2) {
            LogManager.e(TAG, "Unexpected runtime exception starting Android O background scanner", e2);
        }
    }

    void stopAndroidOBackgroundScan() {
        try {
            BluetoothAdapter adapter = ((BluetoothManager) this.mContext.getApplicationContext().getSystemService("bluetooth")).getAdapter();
            if (adapter == null) {
                LogManager.w(TAG, "Failed to construct a BluetoothAdapter", new Object[0]);
                return;
            }
            if (!adapter.isEnabled()) {
                LogManager.w(TAG, "BluetoothAdapter is not enabled", new Object[0]);
                return;
            }
            BluetoothLeScanner bluetoothLeScanner = adapter.getBluetoothLeScanner();
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(getScanCallbackIntent());
            }
        } catch (NullPointerException e) {
            LogManager.e(TAG, "NullPointerException stopping Android O background scanner", e);
        } catch (SecurityException unused) {
            LogManager.e(TAG, "SecurityException stopping Android O background scanner", new Object[0]);
        } catch (RuntimeException e2) {
            LogManager.e(TAG, "Unexpected runtime exception stopping Android O background scanner", e2);
        }
    }

    @SuppressLint({"WrongConstant"})
    PendingIntent getScanCallbackIntent() {
        Intent intent = new Intent(this.mContext, (Class<?>) StartupBroadcastReceiver.class);
        intent.putExtra("o-scan", true);
        return PendingIntent.getBroadcast(this.mContext, 0, intent, 167772160);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processRangeData() {
        synchronized (this.mRangedRegionState) {
            try {
                for (Region region : this.mRangedRegionState.keySet()) {
                    RangeState rangeState = this.mRangedRegionState.get(region);
                    LogManager.d(TAG, "Calling ranging callback", new Object[0]);
                    rangeState.getCallback().call(this.mContext, "rangingData", new RangingData(rangeState.finalizeBeacons(), region).toBundle());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processBeaconFromScan(Beacon beacon) {
        if (Stats.getInstance().isEnabled()) {
            Stats.getInstance().log(beacon);
        }
        if (LogManager.isVerboseLoggingEnabled()) {
            LogManager.d(TAG, "beacon detected : %s", beacon.toString());
        }
        Beacon beaconTrack = this.mExtraDataBeaconTracker.track(beacon);
        if (beaconTrack == null) {
            if (LogManager.isVerboseLoggingEnabled()) {
                LogManager.d(TAG, "not processing detections for GATT extra data beacon", new Object[0]);
                return;
            }
            return;
        }
        this.mMonitoringStatus.updateNewlyInsideInRegionsContaining(beaconTrack);
        LogManager.d(TAG, "looking for ranging region matches for this beacon", new Object[0]);
        synchronized (this.mRangedRegionState) {
            try {
                for (Region region : matchingRegions(beaconTrack, this.mRangedRegionState.keySet())) {
                    LogManager.d(TAG, "matches ranging region: %s", region);
                    RangeState rangeState = this.mRangedRegionState.get(region);
                    if (rangeState != null) {
                        rangeState.addBeacon(beaconTrack);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private class ScanData {
        BluetoothDevice device;
        final int rssi;
        byte[] scanRecord;
        long timestampMs;

        ScanData(BluetoothDevice bluetoothDevice, int i, byte[] bArr, long j) {
            this.device = bluetoothDevice;
            this.rssi = i;
            this.scanRecord = bArr;
            this.timestampMs = j;
        }
    }

    private class ScanProcessorRunnable implements Runnable {
        DetectionTracker detectionTracker = DetectionTracker.getInstance();
        ScanData scanData;

        ScanProcessorRunnable(NonBeaconLeScanCallback nonBeaconLeScanCallback, ScanData scanData) {
            this.scanData = scanData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LogManager.isVerboseLoggingEnabled()) {
                LogManager.d(ScanHelper.TAG, "Processing packet", new Object[0]);
            }
            if (ScanHelper.this.mBeaconParsers.size() > 0) {
                LogManager.d(ScanHelper.TAG, "Decoding beacon. First parser layout: " + ((BeaconParser) ScanHelper.this.mBeaconParsers.iterator().next()).getLayout(), new Object[0]);
            } else {
                LogManager.w(ScanHelper.TAG, "API No beacon parsers registered when decoding beacon", new Object[0]);
            }
            Beacon beaconFromScanData = null;
            for (BeaconParser beaconParser : ScanHelper.this.mBeaconParsers) {
                ScanData scanData = this.scanData;
                beaconFromScanData = beaconParser.fromScanData(scanData.scanRecord, scanData.rssi, scanData.device, scanData.timestampMs);
                if (beaconFromScanData != null) {
                    break;
                }
            }
            if (beaconFromScanData != null) {
                if (LogManager.isVerboseLoggingEnabled()) {
                    LogManager.d(ScanHelper.TAG, "Beacon packet detected for: " + beaconFromScanData + " with rssi " + beaconFromScanData.getRssi(), new Object[0]);
                }
                this.detectionTracker.recordDetection();
                if (ScanHelper.this.mCycledScanner != null && !ScanHelper.this.mCycledScanner.getDistinctPacketsDetectedPerScan() && !ScanHelper.this.mDistinctPacketDetector.isPacketDistinct(this.scanData.device.getAddress(), this.scanData.scanRecord)) {
                    LogManager.i(ScanHelper.TAG, "Non-distinct packets detected in a single scan.  Restarting scans unecessary.", new Object[0]);
                    ScanHelper.this.mCycledScanner.setDistinctPacketsDetectedPerScan(true);
                }
                ScanHelper.this.processBeaconFromScan(beaconFromScanData);
            }
        }
    }

    private List<Region> matchingRegions(Beacon beacon, Collection<Region> collection) {
        ArrayList arrayList = new ArrayList();
        for (Region region : collection) {
            if (region != null) {
                if (region.matchesBeacon(beacon)) {
                    arrayList.add(region);
                } else {
                    LogManager.d(TAG, "This region (%s) does not match beacon: %s", region, beacon);
                }
            }
        }
        return arrayList;
    }
}
