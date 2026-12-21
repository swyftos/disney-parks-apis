package com.disney.wdpro.hawkeye.headless.agt.control;

import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Common;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAGTControlResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse;", "", "()V", "BulkDataTransferCompleteAck", "BulkDataTransferStart", "BulkManifestEntry", "DeviceInformationResponse", "GetBulkDataManifestAck", "RequestBulkDataTransferAck", "UpdateSegmentCommandResponse", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$BulkDataTransferCompleteAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$BulkDataTransferStart;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$BulkManifestEntry;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$DeviceInformationResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$GetBulkDataManifestAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$RequestBulkDataTransferAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$UpdateSegmentCommandResponse;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class HawkeyeAGTControlResponse {
    public /* synthetic */ HawkeyeAGTControlResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: HawkeyeAGTControlResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$UpdateSegmentCommandResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Common$ErrorCode;", "error", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Common$ErrorCode;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Common$ErrorCode;", "getError", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Common$ErrorCode;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class UpdateSegmentCommandResponse extends HawkeyeAGTControlResponse {
        private final Common.ErrorCode error;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateSegmentCommandResponse) && this.error == ((UpdateSegmentCommandResponse) other).error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "UpdateSegmentCommandResponse(error=" + this.error + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateSegmentCommandResponse(Common.ErrorCode error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final Common.ErrorCode getError() {
            return this.error;
        }
    }

    private HawkeyeAGTControlResponse() {
    }

    /* JADX INFO: compiled from: HawkeyeAGTControlResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$DeviceInformationResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "deviceInfo", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "getDeviceInfo", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DeviceInformationResponse extends HawkeyeAGTControlResponse {
        private final Device.DeviceInformation deviceInfo;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeviceInformationResponse) && Intrinsics.areEqual(this.deviceInfo, ((DeviceInformationResponse) other).deviceInfo);
        }

        public int hashCode() {
            return this.deviceInfo.hashCode();
        }

        public String toString() {
            return "DeviceInformationResponse(deviceInfo=" + this.deviceInfo + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeviceInformationResponse(Device.DeviceInformation deviceInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
            this.deviceInfo = deviceInfo;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTControlResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$GetBulkDataManifestAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GetBulkDataManifestAck extends HawkeyeAGTControlResponse {
        public static final GetBulkDataManifestAck INSTANCE = new GetBulkDataManifestAck();

        private GetBulkDataManifestAck() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTControlResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$BulkManifestEntry;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry;", "bulkDataManifestEntry", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry;", "getBulkDataManifestEntry", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class BulkManifestEntry extends HawkeyeAGTControlResponse {
        private final Bulkdata.BulkDataManifestEntry bulkDataManifestEntry;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BulkManifestEntry) && Intrinsics.areEqual(this.bulkDataManifestEntry, ((BulkManifestEntry) other).bulkDataManifestEntry);
        }

        public int hashCode() {
            return this.bulkDataManifestEntry.hashCode();
        }

        public String toString() {
            return "BulkManifestEntry(bulkDataManifestEntry=" + this.bulkDataManifestEntry + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BulkManifestEntry(Bulkdata.BulkDataManifestEntry bulkDataManifestEntry) {
            super(null);
            Intrinsics.checkNotNullParameter(bulkDataManifestEntry, "bulkDataManifestEntry");
            this.bulkDataManifestEntry = bulkDataManifestEntry;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTControlResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$RequestBulkDataTransferAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class RequestBulkDataTransferAck extends HawkeyeAGTControlResponse {
        public static final RequestBulkDataTransferAck INSTANCE = new RequestBulkDataTransferAck();

        private RequestBulkDataTransferAck() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTControlResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$BulkDataTransferStart;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferStart;", "transferStartResponse", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferStart;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferStart;", "getTransferStartResponse", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferStart;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class BulkDataTransferStart extends HawkeyeAGTControlResponse {
        private final Bulkdata.BulkDataTransferStart transferStartResponse;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BulkDataTransferStart) && Intrinsics.areEqual(this.transferStartResponse, ((BulkDataTransferStart) other).transferStartResponse);
        }

        public int hashCode() {
            return this.transferStartResponse.hashCode();
        }

        public String toString() {
            return "BulkDataTransferStart(transferStartResponse=" + this.transferStartResponse + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BulkDataTransferStart(Bulkdata.BulkDataTransferStart transferStartResponse) {
            super(null);
            Intrinsics.checkNotNullParameter(transferStartResponse, "transferStartResponse");
            this.transferStartResponse = transferStartResponse;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTControlResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse$BulkDataTransferCompleteAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BulkDataTransferCompleteAck extends HawkeyeAGTControlResponse {
        public static final BulkDataTransferCompleteAck INSTANCE = new BulkDataTransferCompleteAck();

        private BulkDataTransferCompleteAck() {
            super(null);
        }
    }
}
