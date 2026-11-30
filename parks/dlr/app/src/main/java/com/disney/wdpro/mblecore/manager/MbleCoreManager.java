package com.disney.wdpro.mblecore.manager;

import com.disney.wdpro.mblecore.events.MbleBaseEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\r\u000e\u000fJ\u0019\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH&J\u0019\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "", "turnOn", "", "requestCode", "", "(Ljava/lang/Integer;)V", "turnOff", "startAdvertising", "stopAdvertising", "isValidTokensAvailable", "", "fetchTokens", "MbleStopAdvertisingEvent", "MbleStartAdvertisingEvent", "MbleTokenFetchEvent", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MbleCoreManager {

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleStartAdvertisingEvent;", "Lcom/disney/wdpro/mblecore/events/MbleBaseEvent;", "<init>", "()V", "errorMessage", "", "getErrorMessage", "()Ljava/lang/String;", "setErrorMessage", "(Ljava/lang/String;)V", "advertisingErrorCode", "", "getAdvertisingErrorCode", "()Ljava/lang/Integer;", "setAdvertisingErrorCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MbleStartAdvertisingEvent extends MbleBaseEvent {

        @Nullable
        private Integer advertisingErrorCode;

        @Nullable
        private String errorMessage;

        @Nullable
        public final Integer getAdvertisingErrorCode() {
            return this.advertisingErrorCode;
        }

        @Nullable
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final void setAdvertisingErrorCode(@Nullable Integer num) {
            this.advertisingErrorCode = num;
        }

        public final void setErrorMessage(@Nullable String str) {
            this.errorMessage = str;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleStopAdvertisingEvent;", "Lcom/disney/wdpro/mblecore/events/MbleBaseEvent;", "<init>", "()V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MbleStopAdvertisingEvent extends MbleBaseEvent {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleTokenFetchEvent;", "Lcom/disney/wdpro/mblecore/events/MbleBaseEvent;", "<init>", "()V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MbleTokenFetchEvent extends MbleBaseEvent {
    }

    static /* synthetic */ void fetchTokens$default(MbleCoreManager mbleCoreManager, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTokens");
        }
        if ((i & 1) != 0) {
            num = -1;
        }
        mbleCoreManager.fetchTokens(num);
    }

    static /* synthetic */ void startAdvertising$default(MbleCoreManager mbleCoreManager, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAdvertising");
        }
        if ((i & 1) != 0) {
            num = -1;
        }
        mbleCoreManager.startAdvertising(num);
    }

    static /* synthetic */ void stopAdvertising$default(MbleCoreManager mbleCoreManager, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopAdvertising");
        }
        if ((i & 1) != 0) {
            num = -1;
        }
        mbleCoreManager.stopAdvertising(num);
    }

    static /* synthetic */ void turnOff$default(MbleCoreManager mbleCoreManager, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: turnOff");
        }
        if ((i & 1) != 0) {
            num = -1;
        }
        mbleCoreManager.turnOff(num);
    }

    static /* synthetic */ void turnOn$default(MbleCoreManager mbleCoreManager, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: turnOn");
        }
        if ((i & 1) != 0) {
            num = -1;
        }
        mbleCoreManager.turnOn(num);
    }

    void fetchTokens(@Nullable Integer requestCode);

    boolean isValidTokensAvailable();

    void startAdvertising(@Nullable Integer requestCode);

    void stopAdvertising(@Nullable Integer requestCode);

    void turnOff(@Nullable Integer requestCode);

    void turnOn(@Nullable Integer requestCode);
}
