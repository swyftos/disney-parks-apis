package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceInformationKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\t\u001a\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0010\u001a)\u0010\u0011\u001a\u00020\n*\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"batteryOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceBattery;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformationOrBuilder;", "getBatteryOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformationOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceBattery;", "statusOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceStatus;", "getStatusOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformationOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceStatus;", "deviceInformation", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/DeviceInformationKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializedeviceInformation", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class DeviceInformationKtKt {
    @JvmName(name = "-initializedeviceInformation")
    /* JADX INFO: renamed from: -initializedeviceInformation, reason: not valid java name */
    public static final Device.DeviceInformation m3877initializedeviceInformation(Function1<? super DeviceInformationKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        DeviceInformationKt.Dsl.Companion companion = DeviceInformationKt.Dsl.INSTANCE;
        Device.DeviceInformation.Builder builderNewBuilder = Device.DeviceInformation.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        DeviceInformationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Device.DeviceInformation copy(Device.DeviceInformation deviceInformation, Function1<? super DeviceInformationKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(deviceInformation, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        DeviceInformationKt.Dsl.Companion companion = DeviceInformationKt.Dsl.INSTANCE;
        Device.DeviceInformation.Builder builderM3395toBuilder = deviceInformation.m3395toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM3395toBuilder, "this.toBuilder()");
        DeviceInformationKt.Dsl dsl_create = companion._create(builderM3395toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Device.DeviceBattery getBatteryOrNull(Device.DeviceInformationOrBuilder deviceInformationOrBuilder) {
        Intrinsics.checkNotNullParameter(deviceInformationOrBuilder, "<this>");
        if (deviceInformationOrBuilder.hasBattery()) {
            return deviceInformationOrBuilder.getBattery();
        }
        return null;
    }

    public static final Device.DeviceStatus getStatusOrNull(Device.DeviceInformationOrBuilder deviceInformationOrBuilder) {
        Intrinsics.checkNotNullParameter(deviceInformationOrBuilder, "<this>");
        if (deviceInformationOrBuilder.hasStatus()) {
            return deviceInformationOrBuilder.getStatus();
        }
        return null;
    }
}
