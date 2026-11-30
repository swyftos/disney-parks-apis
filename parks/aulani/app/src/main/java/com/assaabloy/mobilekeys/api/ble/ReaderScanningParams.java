package com.assaabloy.mobilekeys.api.ble;

import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ReaderScanningParams {
    public static final long DEFAULT_READER_SCAN_TIMEOUT = 10000;
    public static final int DEFAULT_SCAN_CLEANUP_INTERVAL = 2000;
    public static final int MINIMUM_SCAN_CLEANUP_INTERVAL = 500;
    private int mScanCleanupInterval = 2000;
    private long mScanTimeout = 10000;
    private ScanSettings scanSettings = null;
    private ScanFilter.Builder scanFilterBuilder = null;
    private SignalFilterCreator signalFilterCreator = new SignalFilterCreator() { // from class: com.assaabloy.mobilekeys.api.ble.ReaderScanningParams$$ExternalSyntheticLambda0
        @Override // com.assaabloy.mobilekeys.api.ble.SignalFilterCreator
        public final SignalFilter createFilter(String str) {
            return ReaderScanningParams.lambda$new$0(str);
        }
    };

    static /* synthetic */ SignalFilter lambda$new$0(String str) {
        return new AmnesiacArmaSignalFilter(0.6d, AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME);
    }

    public int getScanCleanupInterval() {
        return this.mScanCleanupInterval;
    }

    public ScanFilter.Builder getScanFilterBuilder() {
        return this.scanFilterBuilder;
    }

    public ScanSettings getScanSettings() {
        return this.scanSettings;
    }

    public long getScanTimeout() {
        return this.mScanTimeout;
    }

    public SignalFilterCreator getSignalFilterCreator() {
        return this.signalFilterCreator;
    }

    public void setScanCleanupInterval(int i) {
        this.mScanCleanupInterval = Math.max(i, 500);
    }

    public void setScanFilterBuilder(ScanFilter.Builder builder) {
        this.scanFilterBuilder = builder;
    }

    public void setScanSettings(ScanSettings scanSettings) {
        this.scanSettings = scanSettings;
    }

    public void setScanTimeout(long j) {
        this.mScanTimeout = Math.max(this.mScanCleanupInterval, j);
    }

    public void setSignalFilterCreator(SignalFilterCreator signalFilterCreator) {
        this.signalFilterCreator = signalFilterCreator;
    }
}
