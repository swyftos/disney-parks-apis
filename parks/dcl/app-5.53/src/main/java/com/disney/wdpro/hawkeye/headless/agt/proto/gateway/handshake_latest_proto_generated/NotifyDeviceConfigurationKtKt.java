package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotifyDeviceConfigurationKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0087\bø\u0001\u0000¢\u0006\u0002\b\f\u001a)\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"deviceConfigurationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceConfiguration;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceConfigurationOrBuilder;", "getDeviceConfigurationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceConfigurationOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceConfiguration;", "notifyDeviceConfiguration", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceConfiguration;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/NotifyDeviceConfigurationKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializenotifyDeviceConfiguration", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class NotifyDeviceConfigurationKtKt {
    @JvmName(name = "-initializenotifyDeviceConfiguration")
    /* JADX INFO: renamed from: -initializenotifyDeviceConfiguration, reason: not valid java name */
    public static final Device.NotifyDeviceConfiguration m4523initializenotifyDeviceConfiguration(Function1<? super NotifyDeviceConfigurationKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        NotifyDeviceConfigurationKt.Dsl.Companion companion = NotifyDeviceConfigurationKt.Dsl.INSTANCE;
        Device.NotifyDeviceConfiguration.Builder builderNewBuilder = Device.NotifyDeviceConfiguration.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        NotifyDeviceConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Device.NotifyDeviceConfiguration copy(Device.NotifyDeviceConfiguration notifyDeviceConfiguration, Function1<? super NotifyDeviceConfigurationKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(notifyDeviceConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        NotifyDeviceConfigurationKt.Dsl.Companion companion = NotifyDeviceConfigurationKt.Dsl.INSTANCE;
        Device.NotifyDeviceConfiguration.Builder builderM3660toBuilder = notifyDeviceConfiguration.m3660toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM3660toBuilder, "this.toBuilder()");
        NotifyDeviceConfigurationKt.Dsl dsl_create = companion._create(builderM3660toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Device.DeviceConfiguration getDeviceConfigurationOrNull(Device.NotifyDeviceConfigurationOrBuilder notifyDeviceConfigurationOrBuilder) {
        Intrinsics.checkNotNullParameter(notifyDeviceConfigurationOrBuilder, "<this>");
        if (notifyDeviceConfigurationOrBuilder.hasDeviceConfiguration()) {
            return notifyDeviceConfigurationOrBuilder.getDeviceConfiguration();
        }
        return null;
    }
}
