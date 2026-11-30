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
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"notifyDeviceConfiguration", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceConfiguration;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/NotifyDeviceConfigurationKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializenotifyDeviceConfiguration", "copy", "deviceConfigurationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceConfiguration;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceConfigurationOrBuilder;", "getDeviceConfigurationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceConfigurationOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceConfiguration;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotifyDeviceConfigurationKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotifyDeviceConfigurationKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/NotifyDeviceConfigurationKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class NotifyDeviceConfigurationKtKt {
    @JvmName(name = "-initializenotifyDeviceConfiguration")
    @NotNull
    /* JADX INFO: renamed from: -initializenotifyDeviceConfiguration, reason: not valid java name */
    public static final Device.NotifyDeviceConfiguration m4426initializenotifyDeviceConfiguration(@NotNull Function1<? super NotifyDeviceConfigurationKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        NotifyDeviceConfigurationKt.Dsl.Companion companion = NotifyDeviceConfigurationKt.Dsl.INSTANCE;
        Device.NotifyDeviceConfiguration.Builder builderNewBuilder = Device.NotifyDeviceConfiguration.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        NotifyDeviceConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Device.NotifyDeviceConfiguration copy(Device.NotifyDeviceConfiguration notifyDeviceConfiguration, Function1<? super NotifyDeviceConfigurationKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(notifyDeviceConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        NotifyDeviceConfigurationKt.Dsl.Companion companion = NotifyDeviceConfigurationKt.Dsl.INSTANCE;
        Device.NotifyDeviceConfiguration.Builder builderM3601toBuilder = notifyDeviceConfiguration.m3601toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM3601toBuilder, "toBuilder(...)");
        NotifyDeviceConfigurationKt.Dsl dsl_create = companion._create(builderM3601toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final Device.DeviceConfiguration getDeviceConfigurationOrNull(@NotNull Device.NotifyDeviceConfigurationOrBuilder notifyDeviceConfigurationOrBuilder) {
        Intrinsics.checkNotNullParameter(notifyDeviceConfigurationOrBuilder, "<this>");
        if (notifyDeviceConfigurationOrBuilder.hasDeviceConfiguration()) {
            return notifyDeviceConfigurationOrBuilder.getDeviceConfiguration();
        }
        return null;
    }
}
