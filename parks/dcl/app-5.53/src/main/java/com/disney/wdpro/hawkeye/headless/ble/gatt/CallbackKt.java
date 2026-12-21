package com.disney.wdpro.hawkeye.headless.ble.gatt;

import kotlin.Metadata;

/* JADX INFO: compiled from: Callback.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toStatus", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeDisconnectionReason;", "", "hawkeye-headless-ble_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class CallbackKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeDisconnectionReason toStatus(int i) {
        if (i == 0) {
            return null;
        }
        if (i != 5) {
            if (i == 8) {
                return HawkeyeDisconnectionReason.Timeout.INSTANCE;
            }
            if (i != 15) {
                if (i == 19) {
                    return HawkeyeDisconnectionReason.PeripheralDisconnected.INSTANCE;
                }
                if (i == 62 || i == 133) {
                    return HawkeyeDisconnectionReason.Failed.INSTANCE;
                }
                if (i == 256) {
                    return HawkeyeDisconnectionReason.Cancelled.INSTANCE;
                }
                return new HawkeyeDisconnectionReason.Unknown(i);
            }
        }
        return HawkeyeDisconnectionReason.BondingNeeded.INSTANCE;
    }
}
