package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ot.OnCharacteristicChanged;
import zm0.h0;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0004J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ4\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rH¦@¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H¦@¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0017\u0010\u0004J \u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H¦@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&¢\u0006\u0004\b\u001f\u0010 J \u0010#\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H¦@¢\u0006\u0004\b#\u0010$R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010)R\u0016\u00106\u001a\u0004\u0018\u0001038&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00108\u001a\u0002038&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00105ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00069À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/h;", StringUtils.EMPTY, StringUtils.EMPTY, "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "Ljava/util/UUID;", "serverUuid", "charaUuid", "Landroid/bluetooth/BluetoothGattCharacteristic;", "n", "(Ljava/util/UUID;Ljava/util/UUID;)Landroid/bluetooth/BluetoothGattCharacteristic;", "T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "transaction", "l", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwt/a;", StringUtils.EMPTY, "a", "c", "()V", "m", "characteristic", StringUtils.EMPTY, "payload", "h", "(Landroid/bluetooth/BluetoothGattCharacteristic;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzm0/i;", "Lot/k;", "j", "()Lzm0/i;", "Landroid/bluetooth/BluetoothGattDescriptor;", "descriptor", "e", "(Landroid/bluetooth/BluetoothGattCharacteristic;Landroid/bluetooth/BluetoothGattDescriptor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzm0/h0;", StringUtils.EMPTY, "Landroid/bluetooth/BluetoothGattService;", "d", "()Lzm0/h0;", "servicesDiscovered", "Lkotlinx/coroutines/flow/StateFlow;", "Lot/a;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "Lcom/disney/wdpro/hawkeye/headless/ble/m;", "i", "bondState", StringUtils.EMPTY, "b", "()Ljava/lang/String;", "deviceName", "k", "deviceAddress", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface h {
    @Nullable
    Object a(@NotNull Continuation<? super wt.a<Unit>> continuation);

    @Nullable
    String b();

    void c();

    @NotNull
    h0<List<BluetoothGattService>> d();

    @Nullable
    Object e(@NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic, @NotNull BluetoothGattDescriptor bluetoothGattDescriptor, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object f(@NotNull Continuation<? super Boolean> continuation);

    @Nullable
    Object g(@NotNull Continuation<? super Boolean> continuation);

    @NotNull
    StateFlow<ot.a> getState();

    @Nullable
    Object h(@NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic, @NotNull byte[] bArr, @NotNull Continuation<? super Boolean> continuation);

    @NotNull
    h0<m> i();

    @NotNull
    zm0.i<OnCharacteristicChanged> j();

    @NotNull
    String k();

    @Nullable
    <T> Object l(@NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation);

    @Nullable
    Object m(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    BluetoothGattCharacteristic n(@NotNull UUID serverUuid, @NotNull UUID charaUuid);
}
