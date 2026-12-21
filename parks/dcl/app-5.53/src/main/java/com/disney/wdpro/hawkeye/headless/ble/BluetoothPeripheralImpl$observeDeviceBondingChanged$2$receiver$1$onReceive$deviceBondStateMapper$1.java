package com.disney.wdpro.hawkeye.headless.ble;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: BluetoothPeripheral.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class BluetoothPeripheralImpl$observeDeviceBondingChanged$2$receiver$1$onReceive$deviceBondStateMapper$1 extends FunctionReferenceImpl implements Function1<Integer, BondState> {
    BluetoothPeripheralImpl$observeDeviceBondingChanged$2$receiver$1$onReceive$deviceBondStateMapper$1(Object obj) {
        super(1, obj, BluetoothPeripheralImpl.class, "getDeviceBondState", "getDeviceBondState(I)Lcom/disney/wdpro/hawkeye/headless/ble/BondState;", 0);
    }

    public final BondState invoke(int i) {
        return ((BluetoothPeripheralImpl) this.receiver).getDeviceBondState(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ BondState invoke(Integer num) {
        return invoke(num.intValue());
    }
}
