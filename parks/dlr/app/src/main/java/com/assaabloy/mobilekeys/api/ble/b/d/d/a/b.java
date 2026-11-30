package com.assaabloy.mobilekeys.api.ble.b.d.d.a;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.b.a.d;
import com.assaabloy.mobilekeys.api.ble.b.d.d.a;
import com.assaabloy.mobilekeys.api.ble.b.d.d.c.c;
import com.assaabloy.mobilekeys.api.internal.e.h;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context, @NotNull h hVar, @NotNull Map<UUID, UUID> map, @NotNull a aVar, @NotNull d dVar, @NotNull d.a aVar2) {
        super(context, hVar, map, aVar, dVar, aVar2);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(hVar, "");
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(dVar, "");
        Intrinsics.checkNotNullParameter(aVar2, "");
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.c.c, com.assaabloy.mobilekeys.api.ble.b.d.d.e.b, com.assaabloy.mobilekeys.api.ble.b.d.d.d.d, com.assaabloy.mobilekeys.api.ble.b.d.d.b
    @Nullable
    public final BluetoothGatt a(@NotNull BluetoothDevice bluetoothDevice, @NotNull BluetoothGattCallback bluetoothGattCallback) {
        Intrinsics.checkNotNullParameter(bluetoothDevice, "");
        Intrinsics.checkNotNullParameter(bluetoothGattCallback, "");
        return bluetoothDevice.connectGatt(b(), c().autoConnect(), bluetoothGattCallback, c().transportFlags(), c().physicalFlags());
    }
}
