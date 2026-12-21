package com.disney.wdpro.hawkeye.headless.ble.gatt;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLogEvent;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: Callback.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J \u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J \u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J \u0010 \u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001eH\u0016J \u0010\"\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J \u0010%\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J \u0010&\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J(\u0010(\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J(\u0010+\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J \u0010,\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0018\u0010.\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0018\u0010/\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0006\u00100\u001a\u00020\u0017R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u00061"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Callback;", "Landroid/bluetooth/BluetoothGattCallback;", "bleLogger", "Lcom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLogger;", "(Lcom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLogger;)V", "_connectionStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeConnectionState;", "_onCharacteristicChanged", "Lkotlinx/coroutines/channels/Channel;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/OnCharacteristicChanged;", "connectionStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getConnectionStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "onCharacteristicChanged", "Lkotlinx/coroutines/flow/Flow;", "getOnCharacteristicChanged", "()Lkotlinx/coroutines/flow/Flow;", "onResponse", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Response;", "getOnResponse", "()Lkotlinx/coroutines/channels/Channel;", "", "gatt", "Landroid/bluetooth/BluetoothGatt;", "characteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "onCharacteristicRead", "status", "", "onCharacteristicWrite", "onConnectionStateChange", "newState", "onDescriptorRead", "descriptor", "Landroid/bluetooth/BluetoothGattDescriptor;", "onDescriptorWrite", "onMtuChanged", "mtu", "onPhyRead", "txPhy", "rxPhy", "onPhyUpdate", "onReadRemoteRssi", "rssi", "onReliableWriteCompleted", "onServicesDiscovered", "recycle", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Callback extends BluetoothGattCallback {
    private final MutableStateFlow<HawkeyeConnectionState> _connectionStateFlow;
    private final Channel<OnCharacteristicChanged> _onCharacteristicChanged;
    private final HawkeyeBleLogger bleLogger;
    private final Flow<OnCharacteristicChanged> onCharacteristicChanged;
    private final Channel<Response> onResponse;

    @Override // android.bluetooth.BluetoothGattCallback
    public void onPhyRead(BluetoothGatt gatt, int txPhy, int rxPhy, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onPhyUpdate(BluetoothGatt gatt, int txPhy, int rxPhy, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReliableWriteCompleted(BluetoothGatt gatt, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
    }

    public Callback(HawkeyeBleLogger bleLogger) {
        Intrinsics.checkNotNullParameter(bleLogger, "bleLogger");
        this.bleLogger = bleLogger;
        this._connectionStateFlow = StateFlowKt.MutableStateFlow(new HawkeyeConnectionState.Disconnected(null, 1, null));
        Channel<OnCharacteristicChanged> channelChannel$default = ChannelKt.Channel$default(IntCompanionObject.MAX_VALUE, (BufferOverflow) null, new Function1<OnCharacteristicChanged, Unit>() { // from class: com.disney.wdpro.hawkeye.headless.ble.gatt.Callback$_onCharacteristicChanged$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OnCharacteristicChanged onCharacteristicChanged) {
                invoke2(onCharacteristicChanged);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OnCharacteristicChanged it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.bleLogger.log(new HawkeyeBleLogEvent.CharacteristicChangeNotDelivered("characteristic: " + it.getCharacteristic().getUuid()));
            }
        }, 2, (Object) null);
        this._onCharacteristicChanged = channelChannel$default;
        this.onCharacteristicChanged = FlowKt.consumeAsFlow(channelChannel$default);
        this.onResponse = ChannelKt.Channel$default(-1, (BufferOverflow) null, (Function1) null, 6, (Object) null);
    }

    public final StateFlow<HawkeyeConnectionState> getConnectionStateFlow() {
        return this._connectionStateFlow;
    }

    public final Flow<OnCharacteristicChanged> getOnCharacteristicChanged() {
        return this.onCharacteristicChanged;
    }

    public final Channel<Response> getOnResponse() {
        return this.onResponse;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(BluetoothGatt gatt, int status, int newState) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        if (status == 0 && newState == 2) {
            this._connectionStateFlow.setValue(new HawkeyeConnectionState.Connected(gatt));
        } else if (newState == 0 || status == 133) {
            this._connectionStateFlow.setValue(new HawkeyeConnectionState.Disconnected(CallbackKt.toStatus(status)));
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(BluetoothGatt gatt, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        this.onResponse.trySend-JP2dKIU(new Response.OnServicesDiscovered(GattStatus.m9726constructorimpl(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicRead(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        byte[] value = characteristic.getValue();
        Channel<Response> channel = this.onResponse;
        Intrinsics.checkNotNullExpressionValue(value, "value");
        channel.trySend-JP2dKIU(new Response.OnCharacteristicRead(characteristic, value, GattStatus.m9726constructorimpl(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicWrite(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        this.onResponse.trySend-JP2dKIU(new Response.OnCharacteristicWrite(characteristic, GattStatus.m9726constructorimpl(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        byte[] value = characteristic.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "characteristic.value");
        this._onCharacteristicChanged.trySend-JP2dKIU(new OnCharacteristicChanged(characteristic, value));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorRead(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Channel<Response> channel = this.onResponse;
        byte[] value = descriptor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "descriptor.value");
        channel.trySend-JP2dKIU(new Response.OnDescriptorRead(descriptor, value, GattStatus.m9726constructorimpl(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorWrite(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.onResponse.trySend-JP2dKIU(new Response.OnDescriptorWrite(descriptor, GattStatus.m9726constructorimpl(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReadRemoteRssi(BluetoothGatt gatt, int rssi, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        this.onResponse.trySend-JP2dKIU(new Response.OnReadRemoteRssi(rssi, GattStatus.m9726constructorimpl(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt gatt, int mtu, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        this.onResponse.trySend-JP2dKIU(new Response.OnMtuChanged(mtu, GattStatus.m9726constructorimpl(status), null));
    }

    public final void recycle() {
        SendChannel.DefaultImpls.close$default(this.onResponse, (Throwable) null, 1, (Object) null);
        SendChannel.DefaultImpls.close$default(this._onCharacteristicChanged, (Throwable) null, 1, (Object) null);
    }
}
