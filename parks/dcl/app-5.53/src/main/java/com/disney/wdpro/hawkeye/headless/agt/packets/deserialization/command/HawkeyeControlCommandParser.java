package com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.command;

import com.disney.wdpro.hawkeye.headless.agt.control.HawkeyeAGTControlResponse;
import com.disney.wdpro.hawkeye.headless.agt.control.HawkeyeAGTLogBusyException;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Common;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: HawkeyeControlCommandParser.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/command/HawkeyeControlCommandParser;", "", "()V", "parse", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse;", "payload", "", "HawkeyeUnableToParseControlResponseException", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class HawkeyeControlCommandParser {

    /* JADX INFO: compiled from: HawkeyeControlCommandParser.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Accessories.Command.values().length];
            try {
                iArr[Accessories.Command.UPDATE_COMPONENT_SEGMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Accessories.Command.GET_DEVICE_INFORMATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Accessories.Command.GET_BULK_DATA_MANIFEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Accessories.Command.BULK_DATA_MANIFEST_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Accessories.Command.REQUEST_BULK_DATA_TRANSFER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Accessories.Command.BULK_DATA_TRANSFER_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Accessories.Command.BULK_DATA_TRANSFER_COMPLETE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final HawkeyeResult<HawkeyeAGTControlResponse> parse(byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Accessories.ControlEnvelope from = Accessories.ControlEnvelope.parseFrom(payload);
        LogInstrumentation.d(Reflection.getOrCreateKotlinClass(HawkeyeControlCommandParser.class).getSimpleName(), "***parsing " + from.getCommand());
        Accessories.Command command = from.getCommand();
        switch (command == null ? -1 : WhenMappings.$EnumSwitchMapping$0[command.ordinal()]) {
            case 1:
                Common.ErrorCode errorCode = from.getResponse().getErrorCode();
                Intrinsics.checkNotNullExpressionValue(errorCode, "envelope.response.errorCode");
                return new HawkeyeResult.Success(new HawkeyeAGTControlResponse.UpdateSegmentCommandResponse(errorCode));
            case 2:
                Device.DeviceInformation deviceInformation = from.getResponse().getDeviceInformation();
                Intrinsics.checkNotNullExpressionValue(deviceInformation, "envelope.response.deviceInformation");
                return new HawkeyeResult.Success(new HawkeyeAGTControlResponse.DeviceInformationResponse(deviceInformation));
            case 3:
                if (from.getResponse().getErrorCode() != Common.ErrorCode.SUCCESS) {
                    return new HawkeyeResult.Failure(new HawkeyeAGTLogBusyException());
                }
                return new HawkeyeResult.Success(HawkeyeAGTControlResponse.GetBulkDataManifestAck.INSTANCE);
            case 4:
                Bulkdata.BulkDataManifestEntry bulkDataManifestEntry = from.getBulkDataManifestEntry();
                Intrinsics.checkNotNullExpressionValue(bulkDataManifestEntry, "envelope.bulkDataManifestEntry");
                return new HawkeyeResult.Success(new HawkeyeAGTControlResponse.BulkManifestEntry(bulkDataManifestEntry));
            case 5:
                return new HawkeyeResult.Success(HawkeyeAGTControlResponse.RequestBulkDataTransferAck.INSTANCE);
            case 6:
                Bulkdata.BulkDataTransferStart bulkDataTransferStart = from.getBulkDataTransferStart();
                Intrinsics.checkNotNullExpressionValue(bulkDataTransferStart, "envelope.bulkDataTransferStart");
                return new HawkeyeResult.Success(new HawkeyeAGTControlResponse.BulkDataTransferStart(bulkDataTransferStart));
            case 7:
                return new HawkeyeResult.Success(HawkeyeAGTControlResponse.BulkDataTransferCompleteAck.INSTANCE);
            default:
                return new HawkeyeResult.Failure(new HawkeyeUnableToParseControlResponseException(from.getCommand().name()));
        }
    }

    /* JADX INFO: compiled from: HawkeyeControlCommandParser.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/command/HawkeyeControlCommandParser$HawkeyeUnableToParseControlResponseException;", "Ljava/lang/Exception;", "commandName", "", "(Ljava/lang/String;)V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HawkeyeUnableToParseControlResponseException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HawkeyeUnableToParseControlResponseException(String commandName) {
            super("Control command couldn't be parsed: " + commandName);
            Intrinsics.checkNotNullParameter(commandName, "commandName");
        }
    }
}
