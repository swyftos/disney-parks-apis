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
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u0017*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u001b*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u001f*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0017\u0010\"\u001a\u0004\u0018\u00010#*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0017\u0010&\u001a\u0004\u0018\u00010'*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u0017\u0010*\u001a\u0004\u0018\u00010+*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b,\u0010-\"\u0017\u0010.\u001a\u0004\u0018\u00010/*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b0\u00101\"\u0017\u00102\u001a\u0004\u0018\u000103*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0017\u00106\u001a\u0004\u0018\u000107*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b8\u00109\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006:"}, d2 = {"response", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Response;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/ResponseKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeresponse", "copy", "userOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$User;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;", "getUserOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$User;", "usersOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$Users;", "getUsersOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$Users;", "localesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$Locales;", "getLocalesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$Locales;", "connectionDetailsOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$ConnectionDetails;", "getConnectionDetailsOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$ConnectionDetails;", "centralInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "getCentralInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "deviceInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "getDeviceInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "deviceConfigurationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceConfiguration;", "getDeviceConfigurationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceConfiguration;", "deviceFeaturesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;", "getDeviceFeaturesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;", "firmwareComponentOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareComponent;", "getFirmwareComponentOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareComponent;", "firmwareInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "getFirmwareInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "firmwareUpdatePreferencesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareUpdatePreferences;", "getFirmwareUpdatePreferencesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareUpdatePreferences;", "stateOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$State;", "getStateOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$State;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResponseKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResponseKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/ResponseKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,378:1\n1#2:379\n*E\n"})
public final class ResponseKtKt {
    @JvmName(name = "-initializeresponse")
    @NotNull
    /* JADX INFO: renamed from: -initializeresponse, reason: not valid java name */
    public static final Accessories.Response m4436initializeresponse(@NotNull Function1<? super ResponseKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        ResponseKt.Dsl.Companion companion = ResponseKt.Dsl.INSTANCE;
        Accessories.Response.Builder builderNewBuilder = Accessories.Response.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        ResponseKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Accessories.Response copy(Accessories.Response response, Function1<? super ResponseKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ResponseKt.Dsl.Companion companion = ResponseKt.Dsl.INSTANCE;
        Accessories.Response.Builder builderM2752toBuilder = response.m2752toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM2752toBuilder, "toBuilder(...)");
        ResponseKt.Dsl dsl_create = companion._create(builderM2752toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final Central.CentralInformation getCentralInformationOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasCentralInformation()) {
            return responseOrBuilder.getCentralInformation();
        }
        return null;
    }

    @Nullable
    public static final Transport.ConnectionDetails getConnectionDetailsOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasConnectionDetails()) {
            return responseOrBuilder.getConnectionDetails();
        }
        return null;
    }

    @Nullable
    public static final Device.DeviceConfiguration getDeviceConfigurationOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasDeviceConfiguration()) {
            return responseOrBuilder.getDeviceConfiguration();
        }
        return null;
    }

    @Nullable
    public static final Device.DeviceFeatures getDeviceFeaturesOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasDeviceFeatures()) {
            return responseOrBuilder.getDeviceFeatures();
        }
        return null;
    }

    @Nullable
    public static final Device.DeviceInformation getDeviceInformationOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasDeviceInformation()) {
            return responseOrBuilder.getDeviceInformation();
        }
        return null;
    }

    @Nullable
    public static final Firmware.FirmwareComponent getFirmwareComponentOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasFirmwareComponent()) {
            return responseOrBuilder.getFirmwareComponent();
        }
        return null;
    }

    @Nullable
    public static final Firmware.FirmwareInformation getFirmwareInformationOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasFirmwareInformation()) {
            return responseOrBuilder.getFirmwareInformation();
        }
        return null;
    }

    @Nullable
    public static final Firmware.FirmwareUpdatePreferences getFirmwareUpdatePreferencesOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasFirmwareUpdatePreferences()) {
            return responseOrBuilder.getFirmwareUpdatePreferences();
        }
        return null;
    }

    @Nullable
    public static final System.Locales getLocalesOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasLocales()) {
            return responseOrBuilder.getLocales();
        }
        return null;
    }

    @Nullable
    public static final StateOuterClass.State getStateOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasState()) {
            return responseOrBuilder.getState();
        }
        return null;
    }

    @Nullable
    public static final System.User getUserOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasUser()) {
            return responseOrBuilder.getUser();
        }
        return null;
    }

    @Nullable
    public static final System.Users getUsersOrNull(@NotNull Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasUsers()) {
            return responseOrBuilder.getUsers();
        }
        return null;
    }
}
