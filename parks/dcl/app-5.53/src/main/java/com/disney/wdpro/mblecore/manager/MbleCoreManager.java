package com.disney.wdpro.mblecore.manager;

import com.disney.wdpro.mblecore.events.MbleBaseEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: MbleCoreManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0003\b\t\nJ\u001b\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "", "", "requestCode", "", "turnOn", "(Ljava/lang/Integer;)V", "turnOff", "MbleStopAdvertisingEvent", "MbleStartAdvertisingEvent", "MbleTokenFetchEvent", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MbleCoreManager {

    /* JADX INFO: compiled from: MbleCoreManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleStopAdvertisingEvent;", "Lcom/disney/wdpro/mblecore/events/MbleBaseEvent;", "<init>", "()V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MbleStopAdvertisingEvent extends MbleBaseEvent {
    }

    /* JADX INFO: compiled from: MbleCoreManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleTokenFetchEvent;", "Lcom/disney/wdpro/mblecore/events/MbleBaseEvent;", "<init>", "()V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MbleTokenFetchEvent extends MbleBaseEvent {
    }

    void turnOff(Integer requestCode);

    void turnOn(Integer requestCode);

    static /* synthetic */ void turnOn$default(MbleCoreManager mbleCoreManager, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: turnOn");
        }
        if ((i & 1) != 0) {
            num = -1;
        }
        mbleCoreManager.turnOn(num);
    }

    /* JADX INFO: compiled from: MbleCoreManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleStartAdvertisingEvent;", "Lcom/disney/wdpro/mblecore/events/MbleBaseEvent;", "<init>", "()V", "", "errorMessage", "Ljava/lang/String;", "getErrorMessage", "()Ljava/lang/String;", "setErrorMessage", "(Ljava/lang/String;)V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MbleStartAdvertisingEvent extends MbleBaseEvent {
        private String errorMessage;

        public final void setErrorMessage(String str) {
            this.errorMessage = str;
        }
    }
}
