package org.altbeacon.beacon.service.scanner;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.ParcelUuid;
import android.os.PowerManager;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.logging.LogManager;
import org.altbeacon.beacon.service.DetectionTracker;
import org.altbeacon.bluetooth.BluetoothCrashResolver;
import org.altbeacon.bluetooth.BluetoothMedic;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@TargetApi(21)
public class CycledLeScannerForLollipop extends CycledLeScanner {
    private ScanCallback leScanCallback;
    private long mBackgroundLScanFirstDetectionTime;
    private long mBackgroundLScanStartTime;
    private final BeaconManager mBeaconManager;
    private boolean mMainScanCycleActive;
    private final PowerManager mPowerManager;
    private BroadcastReceiver mSamsungScreenOffReceiver;
    private BluetoothLeScanner mScanner;

    public CycledLeScannerForLollipop(Context context, long j, long j2, boolean z, CycledLeScanCallback cycledLeScanCallback, BluetoothCrashResolver bluetoothCrashResolver) {
        super(context, j, j2, z, cycledLeScanCallback, bluetoothCrashResolver);
        this.mBackgroundLScanStartTime = 0L;
        this.mBackgroundLScanFirstDetectionTime = 0L;
        this.mMainScanCycleActive = false;
        this.mSamsungScreenOffReceiver = new BroadcastReceiver() { // from class: org.altbeacon.beacon.service.scanner.CycledLeScannerForLollipop.5
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (!CycledLeScannerForLollipop.this.mMainScanCycleActive) {
                    LogManager.d("CycledLeScannerForLollipop", "Screen has gone off while outside the main scan cycle on Samsung.  We will do nothing.", new Object[0]);
                    return;
                }
                LogManager.d("CycledLeScannerForLollipop", "Screen has gone off while using a wildcard scan filter on Samsung.  Restarting scanner with non-empty filters.", new Object[0]);
                CycledLeScannerForLollipop.this.stopScan();
                CycledLeScannerForLollipop.this.startScan();
            }
        };
        this.mBeaconManager = BeaconManager.getInstanceForApplication(this.mContext);
        this.mPowerManager = (PowerManager) context.getSystemService("power");
    }

    @Override // org.altbeacon.beacon.service.scanner.CycledLeScanner
    protected void stopScan() {
        postStopLeScan();
    }

    @Override // org.altbeacon.beacon.service.scanner.CycledLeScanner
    protected boolean deferScanIfNeeded() {
        long jElapsedRealtime = this.mNextScanCycleStartTime - SystemClock.elapsedRealtime();
        boolean z = jElapsedRealtime > 0;
        boolean z2 = this.mMainScanCycleActive;
        this.mMainScanCycleActive = !z;
        if (!z) {
            if (this.mBackgroundLScanStartTime > 0) {
                stopScan();
                this.mBackgroundLScanStartTime = 0L;
            }
            return z;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - DetectionTracker.getInstance().getLastDetectionTime();
        if (z2) {
            if (jElapsedRealtime2 <= 10000) {
                LogManager.d("CycledLeScannerForLollipop", "This is Android L, but we last saw a beacon only %s ago, so we will not keep scanning in background.", Long.valueOf(jElapsedRealtime2));
            } else {
                this.mBackgroundLScanStartTime = SystemClock.elapsedRealtime();
                this.mBackgroundLScanFirstDetectionTime = 0L;
                LogManager.d("CycledLeScannerForLollipop", "This is Android L. Preparing to do a filtered scan for the background.", new Object[0]);
                if (this.mBetweenScanPeriod <= 6000) {
                    LogManager.d("CycledLeScannerForLollipop", "Suppressing scan between cycles because the between scan cycle is too short.", new Object[0]);
                } else {
                    startScan();
                }
            }
        }
        if (this.mBackgroundLScanStartTime > 0 && DetectionTracker.getInstance().getLastDetectionTime() > this.mBackgroundLScanStartTime) {
            if (this.mBackgroundLScanFirstDetectionTime == 0) {
                this.mBackgroundLScanFirstDetectionTime = DetectionTracker.getInstance().getLastDetectionTime();
            }
            if (SystemClock.elapsedRealtime() - this.mBackgroundLScanFirstDetectionTime >= 10000) {
                LogManager.d("CycledLeScannerForLollipop", "We've been detecting for a bit.  Stopping Android L background scanning", new Object[0]);
                stopScan();
                this.mBackgroundLScanStartTime = 0L;
            } else {
                LogManager.d("CycledLeScannerForLollipop", "Delivering Android L background scanning results", new Object[0]);
                this.mCycledLeScanCallback.onCycleEnd();
            }
        }
        LogManager.d("CycledLeScannerForLollipop", "Waiting to start full Bluetooth scan for another %s milliseconds", Long.valueOf(jElapsedRealtime));
        if (z2 && this.mBackgroundFlag) {
            setWakeUpAlarm();
        }
        Handler handler = this.mHandler;
        Runnable runnable = new Runnable() { // from class: org.altbeacon.beacon.service.scanner.CycledLeScannerForLollipop.1
            @Override // java.lang.Runnable
            public void run() {
                CycledLeScannerForLollipop.this.scanLeDevice(Boolean.TRUE);
            }
        };
        if (jElapsedRealtime > 1000) {
            jElapsedRealtime = 1000;
        }
        handler.postDelayed(runnable, jElapsedRealtime);
        return z;
    }

    @Override // org.altbeacon.beacon.service.scanner.CycledLeScanner
    protected void startScan() {
        ScanSettings scanSettingsBuild;
        List<ScanFilter> listCreateWildcardScanFilters;
        if (!isBluetoothOn()) {
            LogManager.d("CycledLeScannerForLollipop", "Not starting scan because bluetooth is off", new Object[0]);
            return;
        }
        new ArrayList();
        if (!this.mMainScanCycleActive) {
            LogManager.d("CycledLeScannerForLollipop", "starting filtered scan in SCAN_MODE_LOW_POWER", new Object[0]);
            scanSettingsBuild = new ScanSettings.Builder().setScanMode(0).build();
            listCreateWildcardScanFilters = new ScanFilterUtils().createScanFiltersForBeaconParsers(this.mBeaconManager.getBeaconParsers());
        } else {
            LogManager.d("CycledLeScannerForLollipop", "starting a scan in SCAN_MODE_LOW_LATENCY", new Object[0]);
            scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).build();
            String str = Build.MANUFACTURER;
            if (str.equalsIgnoreCase("samsung") && !this.mPowerManager.isInteractive()) {
                LogManager.d("CycledLeScannerForLollipop", "Using a non-empty scan filter since this is Samsung 8.1+", new Object[0]);
                listCreateWildcardScanFilters = new ScanFilterUtils().createScanFiltersForBeaconParsers(this.mBeaconManager.getBeaconParsers());
            } else {
                if (str.equalsIgnoreCase("samsung")) {
                    LogManager.d("CycledLeScannerForLollipop", "Using a wildcard scan filter on Samsung because the screen is on.  We will switch to a non-empty filter if the screen goes off", new Object[0]);
                    this.mContext.getApplicationContext().registerReceiver(this.mSamsungScreenOffReceiver, new IntentFilter("android.intent.action.SCREEN_OFF"));
                    LogManager.d("CycledLeScannerForLollipop", "registering SamsungScreenOffReceiver " + this.mSamsungScreenOffReceiver, new Object[0]);
                } else {
                    LogManager.d("CycledLeScannerForLollipop", "Using an empty scan filter since this is 8.1+ on Non-Samsung", new Object[0]);
                }
                listCreateWildcardScanFilters = new ScanFilterUtils().createWildcardScanFilters();
            }
        }
        if (scanSettingsBuild != null) {
            postStartLeScan(listCreateWildcardScanFilters, scanSettingsBuild);
        }
    }

    @Override // org.altbeacon.beacon.service.scanner.CycledLeScanner
    public void stop() {
        super.stop();
        LogManager.d("CycledLeScannerForLollipop", "unregistering SamsungScreenOffReceiver as we stop the cycled scanner", new Object[0]);
        try {
            this.mContext.getApplicationContext().unregisterReceiver(this.mSamsungScreenOffReceiver);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // org.altbeacon.beacon.service.scanner.CycledLeScanner
    protected void finishScan() {
        LogManager.d("CycledLeScannerForLollipop", "Stopping scan", new Object[0]);
        stopScan();
        this.mScanningPaused = true;
    }

    private void postStartLeScan(final List<ScanFilter> list, final ScanSettings scanSettings) {
        final BluetoothLeScanner scanner = getScanner();
        if (scanner == null) {
            return;
        }
        final ScanCallback newLeScanCallback = getNewLeScanCallback();
        this.mScanHandler.removeCallbacksAndMessages(null);
        this.mScanHandler.post(new Runnable() { // from class: org.altbeacon.beacon.service.scanner.CycledLeScannerForLollipop.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    scanner.startScan(list, scanSettings, newLeScanCallback);
                } catch (IllegalStateException unused) {
                    LogManager.w("CycledLeScannerForLollipop", "Cannot start scan. Bluetooth may be turned off.", new Object[0]);
                } catch (NullPointerException e) {
                    LogManager.e(e, "CycledLeScannerForLollipop", "Cannot start scan. Unexpected NPE.", new Object[0]);
                } catch (SecurityException e2) {
                    LogManager.e("CycledLeScannerForLollipop", "Cannot start scan.  Security Exception: " + e2.getMessage(), e2);
                }
            }
        });
    }

    private void postStopLeScan() {
        if (!isBluetoothOn()) {
            LogManager.d("CycledLeScannerForLollipop", "Not stopping scan because bluetooth is off", new Object[0]);
            return;
        }
        final BluetoothLeScanner scanner = getScanner();
        if (scanner == null) {
            return;
        }
        final ScanCallback newLeScanCallback = getNewLeScanCallback();
        this.mScanHandler.removeCallbacksAndMessages(null);
        this.mScanHandler.post(new Runnable() { // from class: org.altbeacon.beacon.service.scanner.CycledLeScannerForLollipop.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    LogManager.d("CycledLeScannerForLollipop", "Stopping LE scan on scan handler", new Object[0]);
                    scanner.stopScan(newLeScanCallback);
                } catch (IllegalStateException unused) {
                    LogManager.w("CycledLeScannerForLollipop", "Cannot stop scan. Bluetooth may be turned off.", new Object[0]);
                } catch (NullPointerException e) {
                    LogManager.e(e, "CycledLeScannerForLollipop", "Cannot stop scan. Unexpected NPE.", new Object[0]);
                } catch (SecurityException e2) {
                    LogManager.e("CycledLeScannerForLollipop", "Cannot stop scan.  Security Exception", e2);
                }
            }
        });
    }

    private boolean isBluetoothOn() {
        try {
            BluetoothAdapter bluetoothAdapter = getBluetoothAdapter();
            if (bluetoothAdapter != null) {
                return bluetoothAdapter.getState() == 12;
            }
            LogManager.w("CycledLeScannerForLollipop", "Cannot get bluetooth adapter", new Object[0]);
            return false;
        } catch (SecurityException e) {
            LogManager.w("CycledLeScannerForLollipop", "SecurityException checking if bluetooth is on", e);
        }
    }

    private BluetoothLeScanner getScanner() {
        try {
            if (this.mScanner == null) {
                LogManager.d("CycledLeScannerForLollipop", "Making new Android L scanner", new Object[0]);
                if (getBluetoothAdapter() != null) {
                    this.mScanner = getBluetoothAdapter().getBluetoothLeScanner();
                }
                if (this.mScanner == null) {
                    LogManager.w("CycledLeScannerForLollipop", "Failed to make new Android L scanner", new Object[0]);
                }
            }
        } catch (SecurityException e) {
            LogManager.w("CycledLeScannerForLollipop", "SecurityException making new Android L scanner", e);
        }
        return this.mScanner;
    }

    private ScanCallback getNewLeScanCallback() {
        if (this.leScanCallback == null) {
            this.leScanCallback = new ScanCallback() { // from class: org.altbeacon.beacon.service.scanner.CycledLeScannerForLollipop.4
                @Override // android.bluetooth.le.ScanCallback
                public void onScanResult(int i, ScanResult scanResult) {
                    if (LogManager.isVerboseLoggingEnabled()) {
                        LogManager.d("CycledLeScannerForLollipop", "got record", new Object[0]);
                        List<ParcelUuid> serviceUuids = scanResult.getScanRecord().getServiceUuids();
                        if (serviceUuids != null) {
                            Iterator<ParcelUuid> it = serviceUuids.iterator();
                            while (it.hasNext()) {
                                LogManager.d("CycledLeScannerForLollipop", "with service uuid: " + it.next(), new Object[0]);
                            }
                        }
                    }
                    CycledLeScannerForLollipop.this.mCycledLeScanCallback.onLeScan(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes(), (System.currentTimeMillis() - SystemClock.elapsedRealtime()) + (scanResult.getTimestampNanos() / 1000000));
                    if (CycledLeScannerForLollipop.this.mBackgroundLScanStartTime > 0) {
                        LogManager.d("CycledLeScannerForLollipop", "got a filtered scan result in the background.", new Object[0]);
                    }
                }

                @Override // android.bluetooth.le.ScanCallback
                public void onBatchScanResults(List<ScanResult> list) {
                    LogManager.d("CycledLeScannerForLollipop", "got batch records", new Object[0]);
                    for (ScanResult scanResult : list) {
                        CycledLeScannerForLollipop.this.mCycledLeScanCallback.onLeScan(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes(), (System.currentTimeMillis() - SystemClock.elapsedRealtime()) + (scanResult.getTimestampNanos() / 1000000));
                    }
                    if (CycledLeScannerForLollipop.this.mBackgroundLScanStartTime > 0) {
                        LogManager.d("CycledLeScannerForLollipop", "got a filtered batch scan result in the background.", new Object[0]);
                    }
                }

                @Override // android.bluetooth.le.ScanCallback
                public void onScanFailed(int i) {
                    BluetoothMedic.getInstance().processMedicAction("onScanFailed", i);
                    if (i == 1) {
                        LogManager.e("CycledLeScannerForLollipop", "Scan failed: a BLE scan with the same settings is already started by the app", new Object[0]);
                        return;
                    }
                    if (i == 2) {
                        LogManager.e("CycledLeScannerForLollipop", "Scan failed: app cannot be registered", new Object[0]);
                        return;
                    }
                    if (i == 3) {
                        LogManager.e("CycledLeScannerForLollipop", "Scan failed: internal error", new Object[0]);
                        return;
                    }
                    if (i == 4) {
                        LogManager.e("CycledLeScannerForLollipop", "Scan failed: power optimized scan feature is not supported", new Object[0]);
                        return;
                    }
                    LogManager.e("CycledLeScannerForLollipop", "Scan failed with unknown error (errorCode=" + i + ")", new Object[0]);
                }
            };
        }
        return this.leScanCallback;
    }
}
