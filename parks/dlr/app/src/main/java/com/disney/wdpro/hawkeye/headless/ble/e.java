package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothDevice;
import java.util.Set;
import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/e;", StringUtils.EMPTY, "Lwt/a;", "Lzm0/i;", "Lcom/disney/wdpro/hawkeye/headless/ble/a;", "a", "()Lwt/a;", "advertisements", StringUtils.EMPTY, "Landroid/bluetooth/BluetoothDevice;", "b", "bondedDevices", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface e {
    @NotNull
    wt.a<zm0.i<Advertisement>> a();

    @NotNull
    wt.a<Set<BluetoothDevice>> b();
}
