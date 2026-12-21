package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothDevice;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.Set;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: BleScanner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/BleScanner;", "", "advertisements", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/wdpro/hawkeye/headless/ble/Advertisement;", "getAdvertisements", "()Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "bondedDevices", "", "Landroid/bluetooth/BluetoothDevice;", "getBondedDevices", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface BleScanner {
    HawkeyeResult<Flow<Advertisement>> getAdvertisements();

    HawkeyeResult<Set<BluetoothDevice>> getBondedDevices();
}
