package ot;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import ym0.y;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010!\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0014J'\u0010#\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0012J'\u0010%\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0012J\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020.018\u0006¢\u0006\f\n\u0004\b\u001a\u00102\u001a\u0004\b3\u00104R\u001d\u00106\u001a\b\u0012\u0004\u0012\u0002050-8\u0006¢\u0006\f\n\u0004\b6\u00100\u001a\u0004\b7\u00108R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020*098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lot/d;", "Landroid/bluetooth/BluetoothGattCallback;", "Lpt/c;", "bleLogger", "<init>", "(Lpt/c;)V", "Landroid/bluetooth/BluetoothGatt;", "gatt", StringUtils.EMPTY, "txPhy", "rxPhy", "status", StringUtils.EMPTY, "onPhyUpdate", "(Landroid/bluetooth/BluetoothGatt;III)V", "onPhyRead", "newState", "onConnectionStateChange", "(Landroid/bluetooth/BluetoothGatt;II)V", "onServicesDiscovered", "(Landroid/bluetooth/BluetoothGatt;I)V", "Landroid/bluetooth/BluetoothGattCharacteristic;", "characteristic", "onCharacteristicRead", "(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattCharacteristic;I)V", "onCharacteristicWrite", "onCharacteristicChanged", "(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattCharacteristic;)V", "Landroid/bluetooth/BluetoothGattDescriptor;", "descriptor", "onDescriptorRead", "(Landroid/bluetooth/BluetoothGatt;Landroid/bluetooth/BluetoothGattDescriptor;I)V", "onDescriptorWrite", "onReliableWriteCompleted", "rssi", "onReadRemoteRssi", "mtu", "onMtuChanged", "f", "()V", "Lpt/c;", "Lzm0/d0;", "Lot/i;", "_connectionStateFlow", "Lzm0/d0;", "Lym0/g;", "Lot/k;", "_onCharacteristicChanged", "Lym0/g;", "Lzm0/i;", "Lzm0/i;", "d", "()Lzm0/i;", "Lot/m;", "onResponse", "e", "()Lym0/g;", "Lkotlinx/coroutines/flow/StateFlow;", "c", "()Lkotlinx/coroutines/flow/StateFlow;", "connectionStateFlow", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d extends BluetoothGattCallback {

    @NotNull
    private final d0<i> _connectionStateFlow;

    @NotNull
    private final ym0.g<OnCharacteristicChanged> _onCharacteristicChanged;

    @NotNull
    private final pt.c bleLogger;

    @NotNull
    private final zm0.i<OnCharacteristicChanged> onCharacteristicChanged;

    @NotNull
    private final ym0.g<m> onResponse;

    public d(@NotNull pt.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "bleLogger");
        this.bleLogger = cVar;
        this._connectionStateFlow = s0.a(new i.Disconnected(null, 1, null));
        ym0.g<OnCharacteristicChanged> gVarB = ym0.j.b(Integer.MAX_VALUE, (ym0.a) null, new Function1() { // from class: ot.c
            public final Object invoke(Object obj) {
                return d.b(this.a, (OnCharacteristicChanged) obj);
            }
        }, 2, (Object) null);
        this._onCharacteristicChanged = gVarB;
        this.onCharacteristicChanged = zm0.k.r(gVarB);
        this.onResponse = ym0.j.b(-1, (ym0.a) null, (Function1) null, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(d dVar, OnCharacteristicChanged onCharacteristicChanged) {
        Intrinsics.checkNotNullParameter(onCharacteristicChanged, "it");
        dVar.bleLogger.a(new pt.b.CharacteristicChangeNotDelivered("characteristic: " + onCharacteristicChanged.getCharacteristic().getUuid()));
        return Unit.INSTANCE;
    }

    @NotNull
    public final StateFlow<i> c() {
        return this._connectionStateFlow;
    }

    @NotNull
    public final zm0.i<OnCharacteristicChanged> d() {
        return this.onCharacteristicChanged;
    }

    @NotNull
    public final ym0.g<m> e() {
        return this.onResponse;
    }

    public final void f() {
        y.a.a(this.onResponse, (Throwable) null, 1, (Object) null);
        y.a.a(this._onCharacteristicChanged, (Throwable) null, 1, (Object) null);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(@NotNull BluetoothGatt gatt, @NotNull BluetoothGattCharacteristic characteristic) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        byte[] value = characteristic.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this._onCharacteristicChanged.e(new OnCharacteristicChanged(characteristic, value));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicRead(@NotNull BluetoothGatt gatt, @NotNull BluetoothGattCharacteristic characteristic, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        byte[] value = characteristic.getValue();
        ym0.g<m> gVar = this.onResponse;
        Intrinsics.checkNotNull(value);
        gVar.e(new m.OnCharacteristicRead(characteristic, value, h.b(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicWrite(@NotNull BluetoothGatt gatt, @NotNull BluetoothGattCharacteristic characteristic, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(characteristic, "characteristic");
        this.onResponse.e(new m.OnCharacteristicWrite(characteristic, h.b(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(@NotNull BluetoothGatt gatt, int status, int newState) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        if (status == 0 && newState == 2) {
            this._connectionStateFlow.setValue(new i.Connected(gatt));
        } else if (newState == 0 || status == 133) {
            this._connectionStateFlow.setValue(new i.Disconnected(e.b(status)));
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorRead(@NotNull BluetoothGatt gatt, @NotNull BluetoothGattDescriptor descriptor, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        ym0.g<m> gVar = this.onResponse;
        byte[] value = descriptor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        gVar.e(new m.OnDescriptorRead(descriptor, value, h.b(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onDescriptorWrite(@NotNull BluetoothGatt gatt, @NotNull BluetoothGattDescriptor descriptor, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.onResponse.e(new m.OnDescriptorWrite(descriptor, h.b(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(@NotNull BluetoothGatt gatt, int mtu, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        this.onResponse.e(new m.OnMtuChanged(mtu, h.b(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onPhyRead(@NotNull BluetoothGatt gatt, int txPhy, int rxPhy, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onPhyUpdate(@NotNull BluetoothGatt gatt, int txPhy, int rxPhy, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReadRemoteRssi(@NotNull BluetoothGatt gatt, int rssi, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        this.onResponse.e(new m.OnReadRemoteRssi(rssi, h.b(status), null));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReliableWriteCompleted(@NotNull BluetoothGatt gatt, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(@NotNull BluetoothGatt gatt, int status) {
        Intrinsics.checkNotNullParameter(gatt, "gatt");
        this.onResponse.e(new m.OnServicesDiscovered(h.b(status), null));
    }
}
