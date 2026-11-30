package com.disney.wdpro.magicble.manager;

import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "", "getCastAreaLastScanTimestamp", "", "updateCastAreaLastScanTimestamp", "", "clearCastAreaLastScanTimestamp", "getFastPingModeLastScanTimestamp", "updateFastPingModeLastScanTimestamp", "clearFastPingModeLastScanTimestamp", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MbleLocalStorageManager {
    void clearCastAreaLastScanTimestamp();

    void clearFastPingModeLastScanTimestamp();

    long getCastAreaLastScanTimestamp();

    long getFastPingModeLastScanTimestamp();

    void updateCastAreaLastScanTimestamp();

    void updateFastPingModeLastScanTimestamp();
}
