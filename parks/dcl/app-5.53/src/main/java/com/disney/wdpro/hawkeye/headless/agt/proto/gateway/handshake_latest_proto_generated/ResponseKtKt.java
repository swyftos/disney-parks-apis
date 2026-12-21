package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResponseKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u00101\u001a\u0002022\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020604¢\u0006\u0002\b7H\u0087\bø\u0001\u0000¢\u0006\u0002\b8\u001a)\u00109\u001a\u000202*\u0002022\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020604¢\u0006\u0002\b7H\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0017\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001e*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0017\u0010!\u001a\u0004\u0018\u00010\"*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u0017\u0010%\u001a\u0004\u0018\u00010&*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u0017\u0010)\u001a\u0004\u0018\u00010**\u00020\u00028F¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0017\u0010-\u001a\u0004\u0018\u00010.*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b/\u00100\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006:"}, d2 = {"centralInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;", "getCentralInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$CentralInformation;", "connectionDetailsOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$ConnectionDetails;", "getConnectionDetailsOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$ConnectionDetails;", "deviceConfigurationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceConfiguration;", "getDeviceConfigurationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceConfiguration;", "deviceFeaturesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;", "getDeviceFeaturesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceFeatures;", "deviceInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "getDeviceInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$DeviceInformation;", "firmwareComponentOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareComponent;", "getFirmwareComponentOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareComponent;", "firmwareInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "getFirmwareInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareInformation;", "firmwareUpdatePreferencesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareUpdatePreferences;", "getFirmwareUpdatePreferencesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$FirmwareUpdatePreferences;", "localesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$Locales;", "getLocalesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$Locales;", "stateOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$State;", "getStateOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$State;", "userOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$User;", "getUserOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$User;", "usersOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$Users;", "getUsersOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ResponseOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$Users;", "response", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Response;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/ResponseKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeresponse", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ResponseKtKt {
    @JvmName(name = "-initializeresponse")
    /* JADX INFO: renamed from: -initializeresponse, reason: not valid java name */
    public static final Accessories.Response m4533initializeresponse(Function1<? super ResponseKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ResponseKt.Dsl.Companion companion = ResponseKt.Dsl.INSTANCE;
        Accessories.Response.Builder builderNewBuilder = Accessories.Response.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        ResponseKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Accessories.Response copy(Accessories.Response response, Function1<? super ResponseKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ResponseKt.Dsl.Companion companion = ResponseKt.Dsl.INSTANCE;
        Accessories.Response.Builder builderM2764toBuilder = response.m2764toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM2764toBuilder, "this.toBuilder()");
        ResponseKt.Dsl dsl_create = companion._create(builderM2764toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final System.User getUserOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasUser()) {
            return responseOrBuilder.getUser();
        }
        return null;
    }

    public static final System.Users getUsersOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasUsers()) {
            return responseOrBuilder.getUsers();
        }
        return null;
    }

    public static final System.Locales getLocalesOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasLocales()) {
            return responseOrBuilder.getLocales();
        }
        return null;
    }

    public static final Transport.ConnectionDetails getConnectionDetailsOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasConnectionDetails()) {
            return responseOrBuilder.getConnectionDetails();
        }
        return null;
    }

    public static final Central.CentralInformation getCentralInformationOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasCentralInformation()) {
            return responseOrBuilder.getCentralInformation();
        }
        return null;
    }

    public static final Device.DeviceInformation getDeviceInformationOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasDeviceInformation()) {
            return responseOrBuilder.getDeviceInformation();
        }
        return null;
    }

    public static final Device.DeviceConfiguration getDeviceConfigurationOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasDeviceConfiguration()) {
            return responseOrBuilder.getDeviceConfiguration();
        }
        return null;
    }

    public static final Device.DeviceFeatures getDeviceFeaturesOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasDeviceFeatures()) {
            return responseOrBuilder.getDeviceFeatures();
        }
        return null;
    }

    public static final Firmware.FirmwareComponent getFirmwareComponentOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasFirmwareComponent()) {
            return responseOrBuilder.getFirmwareComponent();
        }
        return null;
    }

    public static final Firmware.FirmwareInformation getFirmwareInformationOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasFirmwareInformation()) {
            return responseOrBuilder.getFirmwareInformation();
        }
        return null;
    }

    public static final Firmware.FirmwareUpdatePreferences getFirmwareUpdatePreferencesOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasFirmwareUpdatePreferences()) {
            return responseOrBuilder.getFirmwareUpdatePreferences();
        }
        return null;
    }

    public static final StateOuterClass.State getStateOrNull(Accessories.ResponseOrBuilder responseOrBuilder) {
        Intrinsics.checkNotNullParameter(responseOrBuilder, "<this>");
        if (responseOrBuilder.hasState()) {
            return responseOrBuilder.getState();
        }
        return null;
    }
}
