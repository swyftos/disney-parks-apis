package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionState;
import com.disney.wdpro.hawkeye.headless.ble.gatt.OnCharacteristicChanged;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BluetoothPeripheral.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rH¦@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H¦@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0013H¦@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0004J#\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H¦@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H¦@ø\u0001\u0000¢\u0006\u0004\b#\u0010$R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010)R\u0014\u00106\u001a\u0002038&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00108\u001a\u0002038&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00105\u0082\u0002\u0004\n\u0002\b\u0019¨\u00069"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "", "", "isConnected", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBonded", "Ljava/util/UUID;", "serverUuid", "charaUuid", "Landroid/bluetooth/BluetoothGattCharacteristic;", "getCharacteristic", "(Ljava/util/UUID;Ljava/util/UUID;)Landroid/bluetooth/BluetoothGattCharacteristic;", "T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "transaction", "executeHighBandwidthTransaction", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "connect", "recycle", "()V", "disconnect", "characteristic", "", "payload", "write", "(Landroid/bluetooth/BluetoothGattCharacteristic;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/OnCharacteristicChanged;", "startObserve", "()Lkotlinx/coroutines/flow/Flow;", "Landroid/bluetooth/BluetoothGattDescriptor;", "descriptor", "setNotificationDescriptor", "(Landroid/bluetooth/BluetoothGattCharacteristic;Landroid/bluetooth/BluetoothGattDescriptor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/SharedFlow;", "", "Landroid/bluetooth/BluetoothGattService;", "getServicesDiscovered", "()Lkotlinx/coroutines/flow/SharedFlow;", "servicesDiscovered", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "Lcom/disney/wdpro/hawkeye/headless/ble/BondState;", "getBondState", "bondState", "", "getDeviceName", "()Ljava/lang/String;", "deviceName", "getDeviceAddress", "deviceAddress", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface BluetoothPeripheral {
    Object connect(Continuation<? super HawkeyeResult<Unit>> continuation);

    Object disconnect(Continuation<? super Unit> continuation);

    <T> Object executeHighBandwidthTransaction(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation);

    SharedFlow<BondState> getBondState();

    BluetoothGattCharacteristic getCharacteristic(UUID serverUuid, UUID charaUuid);

    String getDeviceAddress();

    String getDeviceName();

    SharedFlow<List<BluetoothGattService>> getServicesDiscovered();

    StateFlow<BleGattConnectionState> getState();

    Object isBonded(Continuation<? super Boolean> continuation);

    Object isConnected(Continuation<? super Boolean> continuation);

    void recycle();

    Object setNotificationDescriptor(BluetoothGattCharacteristic bluetoothGattCharacteristic, BluetoothGattDescriptor bluetoothGattDescriptor, Continuation<? super Unit> continuation);

    Flow<OnCharacteristicChanged> startObserve();

    Object write(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, Continuation<? super Boolean> continuation);
}
