package com.disney.wdpro.hawkeye.headless.agt;

import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.CentralInformationKt;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Common;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware;
import com.google.protobuf.n0;
import ct.Gadget;
import java.math.BigInteger;
import jt.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/a;", StringUtils.EMPTY, "Lzm0/d0;", "Lcom/disney/wdpro/hawkeye/headless/agt/c;", "stage", "Ljt/d;", "payloadAssembler", "<init>", "(Lzm0/d0;Ljt/d;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$c;", "previousState", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$d;", "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/a$a$c;)Lcom/disney/wdpro/hawkeye/headless/agt/a$a$d;", StringUtils.EMPTY, "byteArrayExtra", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$e;", "e", "([B)Lcom/disney/wdpro/hawkeye/headless/agt/a$a$e;", "Ljt/g;", "responseBuffer", "protocolVersion", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$a;", "d", "(Ljt/g;Lcom/disney/wdpro/hawkeye/headless/agt/a$a$e;[B)Lcom/disney/wdpro/hawkeye/headless/agt/a$a$a;", "deviceInfo", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;", "b", "(Ljt/g;Lcom/disney/wdpro/hawkeye/headless/agt/a$a$a;[B)Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;", "deviceInfoWithFeatures", "c", "(Ljt/g;Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;[B)Lcom/disney/wdpro/hawkeye/headless/agt/a$a$c;", "payload", "Lwt/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a;", "f", "([BLjt/g;)Lwt/a;", "Lzm0/d0;", "Ljt/d;", "lastKnownState", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAGTHandShakeStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AGTHandShakeStateMachine.kt\ncom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine\n+ 2 CentralInformationKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/CentralInformationKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n8#2:241\n1#3:242\n*S KotlinDebug\n*F\n+ 1 AGTHandShakeStateMachine.kt\ncom/disney/wdpro/hawkeye/headless/agt/AGTHandShakeStateMachine\n*L\n153#1:241\n153#1:242\n*E\n"})
public final class a {

    @Nullable
    private AbstractC0028a lastKnownState;

    @NotNull
    private final jt.d payloadAssembler;

    @NotNull
    private final d0<c> stage;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/a$a;", StringUtils.EMPTY, "<init>", "()V", "e", "a", "b", "c", "d", "f", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$c;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$d;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$e;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$f;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractC0028a {

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.a$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/a$a$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$e;", "protocolVersion", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "device", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/a$a$e;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$e;", "b", "()Lcom/disney/wdpro/hawkeye/headless/agt/a$a$e;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DeviceInfo extends AbstractC0028a {

            @NotNull
            private final Device.DeviceInformation device;

            @NotNull
            private final ProtocolVersion protocolVersion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeviceInfo(@NotNull ProtocolVersion protocolVersion, @NotNull Device.DeviceInformation deviceInformation) {
                super(null);
                Intrinsics.checkNotNullParameter(protocolVersion, "protocolVersion");
                Intrinsics.checkNotNullParameter(deviceInformation, "device");
                this.protocolVersion = protocolVersion;
                this.device = deviceInformation;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final Device.DeviceInformation getDevice() {
                return this.device;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final ProtocolVersion getProtocolVersion() {
                return this.protocolVersion;
            }

            public boolean equals(@Nullable Object other) {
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

            @NotNull
            public String toString() {
                return "DeviceInfo(protocolVersion=" + this.protocolVersion + ", device=" + this.device + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.a$a$b, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$a;", "deviceInfo", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;", "deviceFeatures", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/a$a$a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$a;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/a$a$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;", "getDeviceFeatures", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DeviceInfoWithFeatures extends AbstractC0028a {

            @NotNull
            private final Device.DeviceFeatures deviceFeatures;

            @NotNull
            private final DeviceInfo deviceInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeviceInfoWithFeatures(@NotNull DeviceInfo deviceInfo, @NotNull Device.DeviceFeatures deviceFeatures) {
                super(null);
                Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
                Intrinsics.checkNotNullParameter(deviceFeatures, "deviceFeatures");
                this.deviceInfo = deviceInfo;
                this.deviceFeatures = deviceFeatures;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final DeviceInfo getDeviceInfo() {
                return this.deviceInfo;
            }

            public boolean equals(@Nullable Object other) {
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

            @NotNull
            public String toString() {
                return "DeviceInfoWithFeatures(deviceInfo=" + this.deviceInfo + ", deviceFeatures=" + this.deviceFeatures + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.a$a$c, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/a$a$c;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;", "deviceInfoWithFeatures", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "deviceFirmware", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;", "b", "()Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DeviceInfoWithFeaturesAndFirmware extends AbstractC0028a {

            @NotNull
            private final Firmware.FirmwareInformation deviceFirmware;

            @NotNull
            private final DeviceInfoWithFeatures deviceInfoWithFeatures;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeviceInfoWithFeaturesAndFirmware(@NotNull DeviceInfoWithFeatures deviceInfoWithFeatures, @NotNull Firmware.FirmwareInformation firmwareInformation) {
                super(null);
                Intrinsics.checkNotNullParameter(deviceInfoWithFeatures, "deviceInfoWithFeatures");
                Intrinsics.checkNotNullParameter(firmwareInformation, "deviceFirmware");
                this.deviceInfoWithFeatures = deviceInfoWithFeatures;
                this.deviceFirmware = firmwareInformation;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final Firmware.FirmwareInformation getDeviceFirmware() {
                return this.deviceFirmware;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final DeviceInfoWithFeatures getDeviceInfoWithFeatures() {
                return this.deviceInfoWithFeatures;
            }

            public boolean equals(@Nullable Object other) {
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

            @NotNull
            public String toString() {
                return "DeviceInfoWithFeaturesAndFirmware(deviceInfoWithFeatures=" + this.deviceInfoWithFeatures + ", deviceFirmware=" + this.deviceFirmware + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.a$a$d, reason: from toString */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/a$a$d;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "information", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;", "deviceInfoWithFeatures", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "deviceFirmware", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "b", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/a$a$b;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "getDeviceFirmware", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LinkInformation extends AbstractC0028a {

            @NotNull
            private final Firmware.FirmwareInformation deviceFirmware;

            @NotNull
            private final DeviceInfoWithFeatures deviceInfoWithFeatures;

            @NotNull
            private final Central.CentralInformation information;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LinkInformation(@NotNull Central.CentralInformation centralInformation, @NotNull DeviceInfoWithFeatures deviceInfoWithFeatures, @NotNull Firmware.FirmwareInformation firmwareInformation) {
                super(null);
                Intrinsics.checkNotNullParameter(centralInformation, "information");
                Intrinsics.checkNotNullParameter(deviceInfoWithFeatures, "deviceInfoWithFeatures");
                Intrinsics.checkNotNullParameter(firmwareInformation, "deviceFirmware");
                this.information = centralInformation;
                this.deviceInfoWithFeatures = deviceInfoWithFeatures;
                this.deviceFirmware = firmwareInformation;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final DeviceInfoWithFeatures getDeviceInfoWithFeatures() {
                return this.deviceInfoWithFeatures;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final Central.CentralInformation getInformation() {
                return this.information;
            }

            public boolean equals(@Nullable Object other) {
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

            @NotNull
            public String toString() {
                return "LinkInformation(information=" + this.information + ", deviceInfoWithFeatures=" + this.deviceInfoWithFeatures + ", deviceFirmware=" + this.deviceFirmware + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.a$a$e, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/a$a$e;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a;", StringUtils.EMPTY, "mtu", "maxTransactionalSize", "<init>", "(II)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "I", "b", "a", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ProtocolVersion extends AbstractC0028a {
            private final int maxTransactionalSize;
            private final int mtu;

            public ProtocolVersion(int i, int i2) {
                super(null);
                this.mtu = i;
                this.maxTransactionalSize = i2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getMaxTransactionalSize() {
                return this.maxTransactionalSize;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getMtu() {
                return this.mtu;
            }

            public boolean equals(@Nullable Object other) {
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

            @NotNull
            public String toString() {
                return "ProtocolVersion(mtu=" + this.mtu + ", maxTransactionalSize=" + this.maxTransactionalSize + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.a$a$f, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/a$a$f;", "Lcom/disney/wdpro/hawkeye/headless/agt/a$a;", "Lct/b;", "gadget", "<init>", "(Lct/b;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "a", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Ready extends AbstractC0028a {

            @NotNull
            private final Gadget gadget;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ready(@NotNull Gadget gadget) {
                super(null);
                Intrinsics.checkNotNullParameter(gadget, "gadget");
                this.gadget = gadget;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final Gadget getGadget() {
                return this.gadget;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Ready) && Intrinsics.areEqual(this.gadget, ((Ready) other).gadget);
            }

            public int hashCode() {
                return this.gadget.hashCode();
            }

            @NotNull
            public String toString() {
                return "Ready(gadget=" + this.gadget + ")";
            }
        }

        public /* synthetic */ AbstractC0028a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AbstractC0028a() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.EXPECTING_PV_PACKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.EXPECTING_DEVICE_INFO_QUERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.EXPECTING_DEVICE_FEATURE_QUERY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.EXPECTING_DEVICE_FIRMWARE_INFORMATION_QUERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.EXPECT_CENTRAL_INFORMATION_QUERY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c.HANDSHAKE_FAILURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[c.READY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public a(@NotNull d0<c> d0Var, @NotNull jt.d dVar) {
        Intrinsics.checkNotNullParameter(d0Var, "stage");
        Intrinsics.checkNotNullParameter(dVar, "payloadAssembler");
        this.stage = d0Var;
        this.payloadAssembler = dVar;
    }

    private final AbstractC0028a.LinkInformation a(AbstractC0028a.DeviceInfoWithFeaturesAndFirmware previousState) {
        CentralInformationKt.Dsl.Companion companion = CentralInformationKt.Dsl.INSTANCE;
        Central.CentralInformation.Builder builderNewBuilder = Central.CentralInformation.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        CentralInformationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setName("Hawkeye Headless");
        dsl_create.setPlatform(Central.Platform.ANDROID);
        return new AbstractC0028a.LinkInformation(dsl_create._build(), previousState.getDeviceInfoWithFeatures(), previousState.getDeviceFirmware());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final AbstractC0028a.DeviceInfoWithFeatures b(g responseBuffer, AbstractC0028a.DeviceInfo deviceInfo, byte[] byteArrayExtra) throws NoWhenBranchMatchedException, n0 {
        wt.a<byte[]> aVarA = this.payloadAssembler.a(responseBuffer, byteArrayExtra);
        if (aVarA instanceof wt.a.Failure) {
            return null;
        }
        if (!(aVarA instanceof wt.a.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        Accessories.ControlEnvelope from = Accessories.ControlEnvelope.parseFrom((byte[]) ((wt.a.Success) aVarA).a());
        Accessories.Response response = from.getResponse();
        if (from.getCommand() != Accessories.Command.GET_DEVICE_FEATURES || response.getErrorCode() != Common.ErrorCode.SUCCESS) {
            return null;
        }
        Device.DeviceFeatures deviceFeatures = response.getDeviceFeatures();
        Intrinsics.checkNotNullExpressionValue(deviceFeatures, "getDeviceFeatures(...)");
        return new AbstractC0028a.DeviceInfoWithFeatures(deviceInfo, deviceFeatures);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final AbstractC0028a.DeviceInfoWithFeaturesAndFirmware c(g responseBuffer, AbstractC0028a.DeviceInfoWithFeatures deviceInfoWithFeatures, byte[] byteArrayExtra) throws NoWhenBranchMatchedException, n0 {
        wt.a<byte[]> aVarA = this.payloadAssembler.a(responseBuffer, byteArrayExtra);
        if (aVarA instanceof wt.a.Failure) {
            return null;
        }
        if (!(aVarA instanceof wt.a.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        Accessories.ControlEnvelope from = Accessories.ControlEnvelope.parseFrom((byte[]) ((wt.a.Success) aVarA).a());
        Accessories.Response response = from.getResponse();
        if (from.getCommand() != Accessories.Command.GET_FIRMWARE_INFORMATION || response.getErrorCode() != Common.ErrorCode.SUCCESS) {
            return null;
        }
        Firmware.FirmwareInformation firmwareInformation = response.getFirmwareInformation();
        Intrinsics.checkNotNullExpressionValue(firmwareInformation, "getFirmwareInformation(...)");
        return new AbstractC0028a.DeviceInfoWithFeaturesAndFirmware(deviceInfoWithFeatures, firmwareInformation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final AbstractC0028a.DeviceInfo d(g responseBuffer, AbstractC0028a.ProtocolVersion protocolVersion, byte[] byteArrayExtra) throws NoWhenBranchMatchedException, n0 {
        wt.a<byte[]> aVarA = this.payloadAssembler.a(responseBuffer, byteArrayExtra);
        if (aVarA instanceof wt.a.Failure) {
            return null;
        }
        if (!(aVarA instanceof wt.a.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        Accessories.ControlEnvelope from = Accessories.ControlEnvelope.parseFrom((byte[]) ((wt.a.Success) aVarA).a());
        Accessories.Response response = from.getResponse();
        if (from.getCommand() != Accessories.Command.GET_DEVICE_INFORMATION || response.getErrorCode() != Common.ErrorCode.SUCCESS) {
            return null;
        }
        Device.DeviceInformation deviceInformation = response.getDeviceInformation();
        Intrinsics.checkNotNullExpressionValue(deviceInformation, "getDeviceInformation(...)");
        return new AbstractC0028a.DeviceInfo(protocolVersion, deviceInformation);
    }

    private final AbstractC0028a.ProtocolVersion e(byte[] byteArrayExtra) {
        if (byteArrayExtra.length != 20 || byteArrayExtra[0] != -2 || byteArrayExtra[1] != 3 || byteArrayExtra[2] != 3 || byteArrayExtra[3] != 0) {
            return null;
        }
        int length = byteArrayExtra.length;
        for (int i = 8; i < length; i++) {
            if (byteArrayExtra[i] != 0) {
                return null;
            }
        }
        return new AbstractC0028a.ProtocolVersion(new BigInteger(ArraysKt.copyOfRange(byteArrayExtra, 4, 6)).intValue(), new BigInteger(ArraysKt.copyOfRange(byteArrayExtra, 6, 8)).intValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final wt.a<AbstractC0028a> f(@NotNull byte[] payload, @NotNull g responseBuffer) throws NoWhenBranchMatchedException, n0 {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(responseBuffer, "responseBuffer");
        switch (b.$EnumSwitchMapping$0[((c) this.stage.getValue()).ordinal()]) {
            case 1:
                AbstractC0028a.ProtocolVersion protocolVersionE = e(payload);
                if (protocolVersionE == null) {
                    this.stage.setValue(c.HANDSHAKE_FAILURE);
                    return null;
                }
                this.stage.setValue(c.EXPECTING_DEVICE_INFO_QUERY);
                this.lastKnownState = protocolVersionE;
                return new wt.a.Success(protocolVersionE);
            case 2:
                AbstractC0028a abstractC0028a = this.lastKnownState;
                if (abstractC0028a instanceof AbstractC0028a.ProtocolVersion) {
                    AbstractC0028a.DeviceInfo deviceInfoD = d(responseBuffer, (AbstractC0028a.ProtocolVersion) abstractC0028a, payload);
                    if (deviceInfoD != null) {
                        this.stage.setValue(c.EXPECTING_DEVICE_FEATURE_QUERY);
                        this.lastKnownState = deviceInfoD;
                        return new wt.a.Success(deviceInfoD);
                    }
                    this.stage.setValue(c.HANDSHAKE_FAILURE);
                }
                return null;
            case 3:
                AbstractC0028a abstractC0028a2 = this.lastKnownState;
                if (abstractC0028a2 instanceof AbstractC0028a.DeviceInfo) {
                    AbstractC0028a.DeviceInfoWithFeatures deviceInfoWithFeaturesB = b(responseBuffer, (AbstractC0028a.DeviceInfo) abstractC0028a2, payload);
                    if (deviceInfoWithFeaturesB != null) {
                        this.stage.setValue(c.EXPECTING_DEVICE_FIRMWARE_INFORMATION_QUERY);
                        this.lastKnownState = deviceInfoWithFeaturesB;
                        return new wt.a.Success(deviceInfoWithFeaturesB);
                    }
                    this.stage.setValue(c.HANDSHAKE_FAILURE);
                }
                return null;
            case 4:
                AbstractC0028a abstractC0028a3 = this.lastKnownState;
                if (abstractC0028a3 instanceof AbstractC0028a.DeviceInfoWithFeatures) {
                    AbstractC0028a.DeviceInfoWithFeaturesAndFirmware deviceInfoWithFeaturesAndFirmwareC = c(responseBuffer, (AbstractC0028a.DeviceInfoWithFeatures) abstractC0028a3, payload);
                    if (deviceInfoWithFeaturesAndFirmwareC != null) {
                        this.stage.setValue(c.EXPECT_CENTRAL_INFORMATION_QUERY);
                        this.lastKnownState = deviceInfoWithFeaturesAndFirmwareC;
                        return new wt.a.Success(deviceInfoWithFeaturesAndFirmwareC);
                    }
                    this.stage.setValue(c.HANDSHAKE_FAILURE);
                }
                return null;
            case 5:
                AbstractC0028a abstractC0028a4 = this.lastKnownState;
                if (abstractC0028a4 instanceof AbstractC0028a.DeviceInfoWithFeaturesAndFirmware) {
                    AbstractC0028a.LinkInformation linkInformationA = a((AbstractC0028a.DeviceInfoWithFeaturesAndFirmware) abstractC0028a4);
                    this.stage.setValue(c.READY);
                    this.lastKnownState = linkInformationA;
                    return new wt.a.Success(linkInformationA);
                }
                return null;
            case 6:
                return null;
            case 7:
                AbstractC0028a abstractC0028a5 = this.lastKnownState;
                if (abstractC0028a5 instanceof AbstractC0028a.LinkInformation) {
                    AbstractC0028a.LinkInformation linkInformation = (AbstractC0028a.LinkInformation) abstractC0028a5;
                    String serialNumber = linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getDevice().getSerialNumber();
                    Intrinsics.checkNotNullExpressionValue(serialNumber, "getSerialNumber(...)");
                    int mtu = linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMtu();
                    int maxTransactionalSize = linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getProtocolVersion().getMaxTransactionalSize();
                    String serialNumber2 = linkInformation.getDeviceInfoWithFeatures().getDeviceInfo().getDevice().getSerialNumber();
                    Intrinsics.checkNotNullExpressionValue(serialNumber2, "getSerialNumber(...)");
                    return new wt.a.Success(new AbstractC0028a.Ready(new Gadget(serialNumber, mtu, maxTransactionalSize, serialNumber2)));
                }
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
