package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"deviceInformation", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializedeviceInformation", "copy", "batteryOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceBattery;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformationOrBuilder;", "getBatteryOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformationOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceBattery;", "statusOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceStatus;", "getStatusOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformationOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceStatus;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceInformationKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceInformationKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,434:1\n1#2:435\n*E\n"})
public final class DeviceInformationKtKt {
    @JvmName(name = "-initializedeviceInformation")
    @NotNull
    /* JADX INFO: renamed from: -initializedeviceInformation, reason: not valid java name */
    public static final Device.DeviceInformation m3809initializedeviceInformation(@NotNull Function1<? super DeviceInformationKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        DeviceInformationKt.Dsl.Companion companion = DeviceInformationKt.Dsl.INSTANCE;
        Device.DeviceInformation.Builder builderNewBuilder = Device.DeviceInformation.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        DeviceInformationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Device.DeviceInformation copy(Device.DeviceInformation deviceInformation, Function1<? super DeviceInformationKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(deviceInformation, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        DeviceInformationKt.Dsl.Companion companion = DeviceInformationKt.Dsl.INSTANCE;
        Device.DeviceInformation.Builder builderM3349toBuilder = deviceInformation.m3349toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM3349toBuilder, "toBuilder(...)");
        DeviceInformationKt.Dsl dsl_create = companion._create(builderM3349toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final Device.DeviceBattery getBatteryOrNull(@NotNull Device.DeviceInformationOrBuilder deviceInformationOrBuilder) {
        Intrinsics.checkNotNullParameter(deviceInformationOrBuilder, "<this>");
        if (deviceInformationOrBuilder.hasBattery()) {
            return deviceInformationOrBuilder.getBattery();
        }
        return null;
    }

    @Nullable
    public static final Device.DeviceStatus getStatusOrNull(@NotNull Device.DeviceInformationOrBuilder deviceInformationOrBuilder) {
        Intrinsics.checkNotNullParameter(deviceInformationOrBuilder, "<this>");
        if (deviceInformationOrBuilder.hasStatus()) {
            return deviceInformationOrBuilder.getStatus();
        }
        return null;
    }
}
