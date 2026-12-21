package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase;

import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMBPlusConnectionUsecase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionStatus;", "", "<init>", "()V", AnalyticsConstants.INTERNET_CONNECTED, "NotConnected", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionStatus$Connected;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionStatus$NotConnected;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class HawkeyeMBPlusConnectionStatus {
    public /* synthetic */ HawkeyeMBPlusConnectionStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private HawkeyeMBPlusConnectionStatus() {
    }

    /* JADX INFO: compiled from: HawkeyeMBPlusConnectionUsecase.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionStatus$Connected;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionStatus;", "", "vid", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "hub", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "deviceStatus", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVid", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "getHub", "()Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "getDeviceStatus", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Connected extends HawkeyeMBPlusConnectionStatus {
        private final HawkeyePeripheralDeviceStatus deviceStatus;
        private final MagicBandPlusHub hub;
        private final String vid;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Connected)) {
                return false;
            }
            Connected connected = (Connected) other;
            return Intrinsics.areEqual(this.vid, connected.vid) && Intrinsics.areEqual(this.hub, connected.hub) && Intrinsics.areEqual(this.deviceStatus, connected.deviceStatus);
        }

        public int hashCode() {
            return (((this.vid.hashCode() * 31) + this.hub.hashCode()) * 31) + this.deviceStatus.hashCode();
        }

        public String toString() {
            return "Connected(vid=" + this.vid + ", hub=" + this.hub + ", deviceStatus=" + this.deviceStatus + ")";
        }

        public final MagicBandPlusHub getHub() {
            return this.hub;
        }

        public final HawkeyePeripheralDeviceStatus getDeviceStatus() {
            return this.deviceStatus;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connected(String str, MagicBandPlusHub magicBandPlusHub, HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "vid");
            Intrinsics.checkNotNullParameter(magicBandPlusHub, "hub");
            Intrinsics.checkNotNullParameter(hawkeyePeripheralDeviceStatus, "deviceStatus");
            this.vid = str;
            this.hub = magicBandPlusHub;
            this.deviceStatus = hawkeyePeripheralDeviceStatus;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMBPlusConnectionUsecase.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionStatus$NotConnected;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/usecase/HawkeyeMBPlusConnectionStatus;", "", "vid", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVid", "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class NotConnected extends HawkeyeMBPlusConnectionStatus {
        private final Exception exception;
        private final String vid;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotConnected)) {
                return false;
            }
            NotConnected notConnected = (NotConnected) other;
            return Intrinsics.areEqual(this.vid, notConnected.vid) && Intrinsics.areEqual(this.exception, notConnected.exception);
        }

        public int hashCode() {
            return (this.vid.hashCode() * 31) + this.exception.hashCode();
        }

        public String toString() {
            return "NotConnected(vid=" + this.vid + ", exception=" + this.exception + ")";
        }

        public final Exception getException() {
            return this.exception;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotConnected(String str, Exception exc) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "vid");
            Intrinsics.checkNotNullParameter(exc, "exception");
            this.vid = str;
            this.exception = exc;
        }
    }
}
