package gt;

import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Common;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import vs.c;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lgt/a;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "payload", "Lwt/a;", "Lvs/b;", "a", "([B)Lwt/a;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class a {

    /* JADX INFO: renamed from: gt.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lgt/a$a;", "Ljava/lang/Exception;", StringUtils.EMPTY, "commandName", "<init>", "(Ljava/lang/String;)V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0084a extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0084a(@NotNull String str) {
            super("Control command couldn't be parsed: " + str);
            Intrinsics.checkNotNullParameter(str, "commandName");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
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

    @NotNull
    public final wt.a<vs.b> a(@NotNull byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Accessories.ControlEnvelope from = Accessories.ControlEnvelope.parseFrom(payload);
        LogInstrumentation.d(Reflection.getOrCreateKotlinClass(a.class).getSimpleName(), "***parsing " + from.getCommand());
        Accessories.Command command = from.getCommand();
        switch (command == null ? -1 : b.$EnumSwitchMapping$0[command.ordinal()]) {
            case 1:
                Common.ErrorCode errorCode = from.getResponse().getErrorCode();
                Intrinsics.checkNotNullExpressionValue(errorCode, "getErrorCode(...)");
                return new wt.a.Success(new vs.b.UpdateSegmentCommandResponse(errorCode));
            case 2:
                Device.DeviceInformation deviceInformation = from.getResponse().getDeviceInformation();
                Intrinsics.checkNotNullExpressionValue(deviceInformation, "getDeviceInformation(...)");
                return new wt.a.Success(new vs.b.DeviceInformationResponse(deviceInformation));
            case 3:
                return from.getResponse().getErrorCode() != Common.ErrorCode.SUCCESS ? new wt.a.Failure(new c()) : new wt.a.Success(vs.b.e.INSTANCE);
            case 4:
                Bulkdata.BulkDataManifestEntry bulkDataManifestEntry = from.getBulkDataManifestEntry();
                Intrinsics.checkNotNullExpressionValue(bulkDataManifestEntry, "getBulkDataManifestEntry(...)");
                return new wt.a.Success(new vs.b.BulkManifestEntry(bulkDataManifestEntry));
            case 5:
                return new wt.a.Success(vs.b.f.INSTANCE);
            case 6:
                Bulkdata.BulkDataTransferStart bulkDataTransferStart = from.getBulkDataTransferStart();
                Intrinsics.checkNotNullExpressionValue(bulkDataTransferStart, "getBulkDataTransferStart(...)");
                return new wt.a.Success(new vs.b.BulkDataTransferStart(bulkDataTransferStart));
            case 7:
                return new wt.a.Success(vs.b.a.INSTANCE);
            default:
                return new wt.a.Failure(new C0084a(from.getCommand().name()));
        }
    }
}
