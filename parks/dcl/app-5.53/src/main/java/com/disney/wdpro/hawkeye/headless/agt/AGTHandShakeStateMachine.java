package com.disney.wdpro.hawkeye.headless.agt;

import com.disney.wdpro.hawkeye.headless.agt.model.Gadget;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtPayloadAssembler;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.CentralInformationKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Common;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.google.protobuf.InvalidProtocolBufferException;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: AGTHandShakeStateMachine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001 B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\"\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\"\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\"\u0010\u0018\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J%\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u001fR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine;", "", "stage", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "payloadAssembler", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadAssembler;", "(Lkotlinx/coroutines/flow/MutableStateFlow;Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadAssembler;)V", "lastKnownState", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State;", "getCentralInformationResponse", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$LinkInformation;", "previousState", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeaturesAndFirmware;", "getDeviceFeature", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeatures;", "responseBuffer", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "deviceInfo", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfo;", "byteArrayExtra", "", "getDeviceFirmwareInformationQuery", "deviceInfoWithFeatures", "getDeviceInfo", "protocolVersion", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$ProtocolVersion;", "getProtocolVersion", "process", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "payload", "process$hawkeye_headless_agt_release", "State", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AGTHandShakeStateMachine {
    private State lastKnownState;
    private final HawkeyeAgtPayloadAssembler payloadAssembler;
    private final MutableStateFlow<HandshakeStage> stage;

    /* JADX INFO: compiled from: AGTHandShakeStateMachine.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HandshakeStage.values().length];
            try {
                iArr[HandshakeStage.EXPECTING_PV_PACKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HandshakeStage.EXPECTING_DEVICE_INFO_QUERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HandshakeStage.EXPECTING_DEVICE_FEATURE_QUERY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HandshakeStage.EXPECTING_DEVICE_FIRMWARE_INFORMATION_QUERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HandshakeStage.EXPECT_CENTRAL_INFORMATION_QUERY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[HandshakeStage.HANDSHAKE_FAILURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[HandshakeStage.READY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final State.LinkInformation getCentralInformationResponse(State.DeviceInfoWithFeaturesAndFirmware previousState) {
        CentralInformationKt.Dsl.Companion companion = CentralInformationKt.Dsl.INSTANCE;
        Central.CentralInformation.Builder builderNewBuilder = Central.CentralInformation.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        CentralInformationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setName("Hawkeye Headless");
        dsl_create.setPlatform(Central.Platform.ANDROID);
        return new State.LinkInformation(dsl_create._build(), previousState.getDeviceInfoWithFeatures(), previousState.getDeviceFirmware());
    }

    public AGTHandShakeStateMachine(MutableStateFlow<HandshakeStage> stage, HawkeyeAgtPayloadAssembler payloadAssembler) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(payloadAssembler, "payloadAssembler");
        this.stage = stage;
        this.payloadAssembler = payloadAssembler;
    }

    /* JADX INFO: compiled from: AGTHandShakeStateMachine.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State;", "", "()V", "DeviceInfo", "DeviceInfoWithFeatures", "DeviceInfoWithFeaturesAndFirmware", "LinkInformation", "ProtocolVersion", "Ready", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfo;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeatures;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeaturesAndFirmware;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$LinkInformation;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$ProtocolVersion;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$Ready;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class State {
        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: AGTHandShakeStateMachine.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$ProtocolVersion;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State;", "", "mtu", "maxTransactionalSize", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMtu", "getMaxTransactionalSize", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class ProtocolVersion extends State {
            private final int maxTransactionalSize;
            private final int mtu;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProtocolVersion)) {
                    return false;
                }
                ProtocolVersion protocolVersion = (ProtocolVersion) other;
                return this.mtu == protocolVersion.mtu && this.maxTransactionalSize == protocolVersion.maxTransactionalSize;
            }

            public int hashCode() {
                return (Integer.hashCode(this.mtu) * 31) + Integer.hashCode(this.maxTransactionalSize);
            }

            public String toString() {
                return "ProtocolVersion(mtu=" + this.mtu + ", maxTransactionalSize=" + this.maxTransactionalSize + ')';
            }

            public ProtocolVersion(int i, int i2) {
                super(null);
                this.mtu = i;
                this.maxTransactionalSize = i2;
            }

            public final int getMaxTransactionalSize() {
                return this.maxTransactionalSize;
            }

            public final int getMtu() {
                return this.mtu;
            }
        }

        private State() {
        }

        /* JADX INFO: compiled from: AGTHandShakeStateMachine.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfo;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$ProtocolVersion;", "protocolVersion", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "device", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$ProtocolVersion;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$ProtocolVersion;", "getProtocolVersion", "()Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$ProtocolVersion;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "getDevice", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class DeviceInfo extends State {
            private final Device.DeviceInformation device;
            private final ProtocolVersion protocolVersion;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DeviceInfo)) {
                    return false;
                }
                DeviceInfo deviceInfo = (DeviceInfo) other;
                return Intrinsics.areEqual(this.protocolVersion, deviceInfo.protocolVersion) && Intrinsics.areEqual(this.device, deviceInfo.device);
            }

            public int hashCode() {
                return (this.protocolVersion.hashCode() * 31) + this.device.hashCode();
            }

            public String toString() {
                return "DeviceInfo(protocolVersion=" + this.protocolVersion + ", device=" + this.device + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeviceInfo(ProtocolVersion protocolVersion, Device.DeviceInformation device) {
                super(null);
                Intrinsics.checkNotNullParameter(protocolVersion, "protocolVersion");
                Intrinsics.checkNotNullParameter(device, "device");
                this.protocolVersion = protocolVersion;
                this.device = device;
            }

            public final Device.DeviceInformation getDevice() {
                return this.device;
            }

            public final ProtocolVersion getProtocolVersion() {
                return this.protocolVersion;
            }
        }

        /* JADX INFO: compiled from: AGTHandShakeStateMachine.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeatures;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfo;", "deviceInfo", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;", "deviceFeatures", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfo;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfo;", "getDeviceInfo", "()Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfo;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;", "getDeviceFeatures", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class DeviceInfoWithFeatures extends State {
            private final Device.DeviceFeatures deviceFeatures;
            private final DeviceInfo deviceInfo;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DeviceInfoWithFeatures)) {
                    return false;
                }
                DeviceInfoWithFeatures deviceInfoWithFeatures = (DeviceInfoWithFeatures) other;
                return Intrinsics.areEqual(this.deviceInfo, deviceInfoWithFeatures.deviceInfo) && Intrinsics.areEqual(this.deviceFeatures, deviceInfoWithFeatures.deviceFeatures);
            }

            public int hashCode() {
                return (this.deviceInfo.hashCode() * 31) + this.deviceFeatures.hashCode();
            }

            public String toString() {
                return "DeviceInfoWithFeatures(deviceInfo=" + this.deviceInfo + ", deviceFeatures=" + this.deviceFeatures + ')';
            }

            public final DeviceInfo getDeviceInfo() {
                return this.deviceInfo;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeviceInfoWithFeatures(DeviceInfo deviceInfo, Device.DeviceFeatures deviceFeatures) {
                super(null);
                Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
                Intrinsics.checkNotNullParameter(deviceFeatures, "deviceFeatures");
                this.deviceInfo = deviceInfo;
                this.deviceFeatures = deviceFeatures;
            }
        }

        /* JADX INFO: compiled from: AGTHandShakeStateMachine.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeaturesAndFirmware;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeatures;", "deviceInfoWithFeatures", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "deviceFirmware", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeatures;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeatures;", "getDeviceInfoWithFeatures", "()Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeatures;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "getDeviceFirmware", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class DeviceInfoWithFeaturesAndFirmware extends State {
            private final Firmware.FirmwareInformation deviceFirmware;
            private final DeviceInfoWithFeatures deviceInfoWithFeatures;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DeviceInfoWithFeaturesAndFirmware)) {
                    return false;
                }
                DeviceInfoWithFeaturesAndFirmware deviceInfoWithFeaturesAndFirmware = (DeviceInfoWithFeaturesAndFirmware) other;
                return Intrinsics.areEqual(this.deviceInfoWithFeatures, deviceInfoWithFeaturesAndFirmware.deviceInfoWithFeatures) && Intrinsics.areEqual(this.deviceFirmware, deviceInfoWithFeaturesAndFirmware.deviceFirmware);
            }

            public int hashCode() {
                return (this.deviceInfoWithFeatures.hashCode() * 31) + this.deviceFirmware.hashCode();
            }

            public String toString() {
                return "DeviceInfoWithFeaturesAndFirmware(deviceInfoWithFeatures=" + this.deviceInfoWithFeatures + ", deviceFirmware=" + this.deviceFirmware + ')';
            }

            public final DeviceInfoWithFeatures getDeviceInfoWithFeatures() {
                return this.deviceInfoWithFeatures;
            }

            public final Firmware.FirmwareInformation getDeviceFirmware() {
                return this.deviceFirmware;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeviceInfoWithFeaturesAndFirmware(DeviceInfoWithFeatures deviceInfoWithFeatures, Firmware.FirmwareInformation deviceFirmware) {
                super(null);
                Intrinsics.checkNotNullParameter(deviceInfoWithFeatures, "deviceInfoWithFeatures");
                Intrinsics.checkNotNullParameter(deviceFirmware, "deviceFirmware");
                this.deviceInfoWithFeatures = deviceInfoWithFeatures;
                this.deviceFirmware = deviceFirmware;
            }
        }

        /* JADX INFO: compiled from: AGTHandShakeStateMachine.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$LinkInformation;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "information", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeatures;", "deviceInfoWithFeatures", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "deviceFirmware", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeatures;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "getInformation", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeatures;", "getDeviceInfoWithFeatures", "()Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$DeviceInfoWithFeatures;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "getDeviceFirmware", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class LinkInformation extends State {
            private final Firmware.FirmwareInformation deviceFirmware;
            private final DeviceInfoWithFeatures deviceInfoWithFeatures;
            private final Central.CentralInformation information;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LinkInformation)) {
                    return false;
                }
                LinkInformation linkInformation = (LinkInformation) other;
                return Intrinsics.areEqual(this.information, linkInformation.information) && Intrinsics.areEqual(this.deviceInfoWithFeatures, linkInformation.deviceInfoWithFeatures) && Intrinsics.areEqual(this.deviceFirmware, linkInformation.deviceFirmware);
            }

            public int hashCode() {
                return (((this.information.hashCode() * 31) + this.deviceInfoWithFeatures.hashCode()) * 31) + this.deviceFirmware.hashCode();
            }

            public String toString() {
                return "LinkInformation(information=" + this.information + ", deviceInfoWithFeatures=" + this.deviceInfoWithFeatures + ", deviceFirmware=" + this.deviceFirmware + ')';
            }

            public final Central.CentralInformation getInformation() {
                return this.information;
            }

            public final DeviceInfoWithFeatures getDeviceInfoWithFeatures() {
                return this.deviceInfoWithFeatures;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LinkInformation(Central.CentralInformation information, DeviceInfoWithFeatures deviceInfoWithFeatures, Firmware.FirmwareInformation deviceFirmware) {
                super(null);
                Intrinsics.checkNotNullParameter(information, "information");
                Intrinsics.checkNotNullParameter(deviceInfoWithFeatures, "deviceInfoWithFeatures");
                Intrinsics.checkNotNullParameter(deviceFirmware, "deviceFirmware");
                this.information = information;
                this.deviceInfoWithFeatures = deviceInfoWithFeatures;
                this.deviceFirmware = deviceFirmware;
            }
        }

        /* JADX INFO: compiled from: AGTHandShakeStateMachine.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State$Ready;", "Lcom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine$State;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class Ready extends State {
            private final Gadget gadget;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Ready) && Intrinsics.areEqual(this.gadget, ((Ready) other).gadget);
            }

            public int hashCode() {
                return this.gadget.hashCode();
            }

            public String toString() {
                return "Ready(gadget=" + this.gadget + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ready(Gadget gadget) {
                super(null);
                Intrinsics.checkNotNullParameter(gadget, "gadget");
                this.gadget = gadget;
            }

            public final Gadget getGadget() {
                return this.gadget;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final HawkeyeResult<State> process$hawkeye_headless_agt_release(byte[] payload, HawkeyeAgtResponseBuffer responseBuffer) throws InvalidProtocolBufferException, NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(responseBuffer, "responseBuffer");
        int i = WhenMappings.$EnumSwitchMapping$0[((HandshakeStage) this.stage.getValue()).ordinal()];
        if (i == 1) {
            State.ProtocolVersion protocolVersion = getProtocolVersion(payload);
            if (protocolVersion != null) {
                this.stage.setValue(HandshakeStage.EXPECTING_DEVICE_INFO_QUERY);
                this.lastKnownState = protocolVersion;
                return new HawkeyeResult.Success(protocolVersion);
            }
            this.stage.setValue(HandshakeStage.HANDSHAKE_FAILURE);
            return null;
        }
        if (i == 2) {
            State state = this.lastKnownState;
            if (!(state instanceof State.ProtocolVersion)) {
                return null;
            }
            State.DeviceInfo deviceInfo = getDeviceInfo(responseBuffer, (State.ProtocolVersion) state, payload);
            if (deviceInfo != null) {
                this.stage.setValue(HandshakeStage.EXPECTING_DEVICE_FEATURE_QUERY);
                this.lastKnownState = deviceInfo;
                return new HawkeyeResult.Success(deviceInfo);
            }
            this.stage.setValue(HandshakeStage.HANDSHAKE_FAILURE);
            return null;
        }
        if (i == 3) {
            State state2 = this.lastKnownState;
            if (!(state2 instanceof State.DeviceInfo)) {
                return null;
            }
            State.DeviceInfoWithFeatures deviceFeature = getDeviceFeature(responseBuffer, (State.DeviceInfo) state2, payload);
            if (deviceFeature != null) {
                this.stage.setValue(HandshakeStage.EXPECTING_DEVICE_FIRMWARE_INFORMATION_QUERY);
                this.lastKnownState = deviceFeature;
                return new HawkeyeResult.Success(deviceFeature);
            }
            this.stage.setValue(HandshakeStage.HANDSHAKE_FAILURE);
            return null;
        }
        if (i == 4) {
            State state3 = this.lastKnownState;
            if (!(state3 instanceof State.DeviceInfoWithFeatures)) {
                return null;
            }
            State.DeviceInfoWithFeaturesAndFirmware deviceFirmwareInformationQuery = getDeviceFirmwareInformationQuery(responseBuffer, (State.DeviceInfoWithFeatures) state3, payload);
            if (deviceFirmwareInformationQuery != null) {
                this.stage.setValue(HandshakeStage.EXPECT_CENTRAL_INFORMATION_QUERY);
                this.lastKnownState = deviceFirmwareInformationQuery;
                return new HawkeyeResult.Success(deviceFirmwareInformationQuery);
            }
            this.stage.setValue(HandshakeStage.HANDSHAKE_FAILURE);
            return null;
        }
        if (i == 5) {
            State state4 = this.lastKnownState;
            if (!(state4 instanceof State.DeviceInfoWithFeaturesAndFirmware)) {
                return null;
            }
            State.LinkInformation centralInformationResponse = getCentralInformationResponse((State.DeviceInfoWithFeaturesAndFirmware) state4);
            this.stage.setValue(HandshakeStage.READY);
            this.lastKnownState = centralInformationResponse;
            return new HawkeyeResult.Success(centralInformationResponse);
        }
        if (i != 7) {
            return null;
        }
        State state5 = this.lastKnownState;
        if (!(state5 instanceof State.LinkInformation)) {
            return null;
        }
        State.LinkInformation linkInformation = (State.LinkInformation) state5;
        String serialNumber = linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getDevice().getSerialNumber();
        Intrinsics.checkNotNullExpressionValue(serialNumber, "currentState.deviceInfoW…eInfo.device.serialNumber");
        int mtu = linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMtu();
        int maxTransactionalSize = linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMaxTransactionalSize();
        String serialNumber2 = linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getDevice().getSerialNumber();
        Intrinsics.checkNotNullExpressionValue(serialNumber2, "currentState.deviceInfoW…eInfo.device.serialNumber");
        return new HawkeyeResult.Success(new State.Ready(new Gadget(serialNumber, mtu, maxTransactionalSize, serialNumber2)));
    }

    private final State.ProtocolVersion getProtocolVersion(byte[] byteArrayExtra) {
        if (byteArrayExtra.length != 20 || byteArrayExtra[0] != -2 || byteArrayExtra[1] != 3 || byteArrayExtra[2] != 3 || byteArrayExtra[3] != 0) {
            return null;
        }
        int length = byteArrayExtra.length;
        for (int i = 8; i < length; i++) {
            if (byteArrayExtra[i] != 0) {
                return null;
            }
        }
        return new State.ProtocolVersion(new BigInteger(ArraysKt.copyOfRange(byteArrayExtra, 4, 6)).intValue(), new BigInteger(ArraysKt.copyOfRange(byteArrayExtra, 6, 8)).intValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final State.DeviceInfo getDeviceInfo(HawkeyeAgtResponseBuffer responseBuffer, State.ProtocolVersion protocolVersion, byte[] byteArrayExtra) throws InvalidProtocolBufferException, NoWhenBranchMatchedException {
        HawkeyeResult<byte[]> hawkeyeResultExtractPayload = this.payloadAssembler.extractPayload(responseBuffer, byteArrayExtra);
        if (hawkeyeResultExtractPayload instanceof HawkeyeResult.Failure) {
            return null;
        }
        if (hawkeyeResultExtractPayload instanceof HawkeyeResult.Success) {
            Accessories.ControlEnvelope from = Accessories.ControlEnvelope.parseFrom((byte[]) ((HawkeyeResult.Success) hawkeyeResultExtractPayload).getData());
            Accessories.Response response = from.getResponse();
            if (from.getCommand() != Accessories.Command.GET_DEVICE_INFORMATION || response.getErrorCode() != Common.ErrorCode.SUCCESS) {
                return null;
            }
            Device.DeviceInformation deviceInformation = response.getDeviceInformation();
            Intrinsics.checkNotNullExpressionValue(deviceInformation, "response.deviceInformation");
            return new State.DeviceInfo(protocolVersion, deviceInformation);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final State.DeviceInfoWithFeatures getDeviceFeature(HawkeyeAgtResponseBuffer responseBuffer, State.DeviceInfo deviceInfo, byte[] byteArrayExtra) throws InvalidProtocolBufferException, NoWhenBranchMatchedException {
        HawkeyeResult<byte[]> hawkeyeResultExtractPayload = this.payloadAssembler.extractPayload(responseBuffer, byteArrayExtra);
        if (hawkeyeResultExtractPayload instanceof HawkeyeResult.Failure) {
            return null;
        }
        if (hawkeyeResultExtractPayload instanceof HawkeyeResult.Success) {
            Accessories.ControlEnvelope from = Accessories.ControlEnvelope.parseFrom((byte[]) ((HawkeyeResult.Success) hawkeyeResultExtractPayload).getData());
            Accessories.Response response = from.getResponse();
            if (from.getCommand() != Accessories.Command.GET_DEVICE_FEATURES || response.getErrorCode() != Common.ErrorCode.SUCCESS) {
                return null;
            }
            Device.DeviceFeatures deviceFeatures = response.getDeviceFeatures();
            Intrinsics.checkNotNullExpressionValue(deviceFeatures, "response.deviceFeatures");
            return new State.DeviceInfoWithFeatures(deviceInfo, deviceFeatures);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final State.DeviceInfoWithFeaturesAndFirmware getDeviceFirmwareInformationQuery(HawkeyeAgtResponseBuffer responseBuffer, State.DeviceInfoWithFeatures deviceInfoWithFeatures, byte[] byteArrayExtra) throws InvalidProtocolBufferException, NoWhenBranchMatchedException {
        HawkeyeResult<byte[]> hawkeyeResultExtractPayload = this.payloadAssembler.extractPayload(responseBuffer, byteArrayExtra);
        if (hawkeyeResultExtractPayload instanceof HawkeyeResult.Failure) {
            return null;
        }
        if (hawkeyeResultExtractPayload instanceof HawkeyeResult.Success) {
            Accessories.ControlEnvelope from = Accessories.ControlEnvelope.parseFrom((byte[]) ((HawkeyeResult.Success) hawkeyeResultExtractPayload).getData());
            Accessories.Response response = from.getResponse();
            if (from.getCommand() != Accessories.Command.GET_FIRMWARE_INFORMATION || response.getErrorCode() != Common.ErrorCode.SUCCESS) {
                return null;
            }
            Firmware.FirmwareInformation firmwareInformation = response.getFirmwareInformation();
            Intrinsics.checkNotNullExpressionValue(firmwareInformation, "response.firmwareInformation");
            return new State.DeviceInfoWithFeaturesAndFirmware(deviceInfoWithFeatures, firmwareInformation);
        }
        throw new NoWhenBranchMatchedException();
    }
}
