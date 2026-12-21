package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import com.disney.wdpro.hawkeye.headless.ble.gatt.Connection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Connection.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Z"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$write$lambda$5$$inlined$execute$default$1", f = "BluetoothPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class BluetoothPeripheralImpl$write$lambda$5$$inlined$execute$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ BluetoothGattCharacteristic $characteristic$inlined;
    final /* synthetic */ byte[] $payload$inlined;
    int label;
    final /* synthetic */ Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothPeripheralImpl$write$lambda$5$$inlined$execute$default$1(Connection connection, Continuation continuation, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        super(2, continuation);
        this.this$0 = connection;
        this.$characteristic$inlined = bluetoothGattCharacteristic;
        this.$payload$inlined = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BluetoothPeripheralImpl$write$lambda$5$$inlined$execute$default$1(this.this$0, continuation, this.$characteristic$inlined, this.$payload$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BluetoothPeripheralImpl$write$lambda$5$$inlined$execute$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BluetoothGatt bluetoothGatt = this.this$0.getBluetoothGatt();
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.$characteristic$inlined;
        bluetoothGattCharacteristic.setValue(this.$payload$inlined);
        bluetoothGattCharacteristic.setWriteType(2);
        if (bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic)) {
            return Boxing.boxBoolean(true);
        }
        throw new Connection.GattRequestRejectedException();
    }
}
