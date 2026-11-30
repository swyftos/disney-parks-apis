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
@Metadata(d1 = {"\u0000è\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u0017*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u001b*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u001f*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0017\u0010\"\u001a\u0004\u0018\u00010#*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0017\u0010&\u001a\u0004\u0018\u00010'*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u0017\u0010*\u001a\u0004\u0018\u00010+*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b,\u0010-\"\u0017\u0010.\u001a\u0004\u0018\u00010/*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b0\u00101\"\u0017\u00102\u001a\u0004\u0018\u000103*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0017\u00106\u001a\u0004\u0018\u000107*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b8\u00109\"\u0017\u0010:\u001a\u0004\u0018\u00010;*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b<\u0010=\"\u0017\u0010>\u001a\u0004\u0018\u00010?*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b@\u0010A\"\u0017\u0010B\u001a\u0004\u0018\u00010C*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bD\u0010E\"\u0017\u0010F\u001a\u0004\u0018\u00010G*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bH\u0010I\"\u0017\u0010J\u001a\u0004\u0018\u00010K*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bL\u0010M\"\u0017\u0010N\u001a\u0004\u0018\u00010O*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bP\u0010Q\"\u0017\u0010R\u001a\u0004\u0018\u00010S*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bT\u0010U\"\u0017\u0010V\u001a\u0004\u0018\u00010W*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bX\u0010Y\"\u0017\u0010Z\u001a\u0004\u0018\u00010[*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\\\u0010]\"\u0017\u0010^\u001a\u0004\u0018\u00010_*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b`\u0010a\"\u0017\u0010b\u001a\u0004\u0018\u00010c*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bd\u0010e\"\u0017\u0010f\u001a\u0004\u0018\u00010g*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bh\u0010i\"\u0017\u0010j\u001a\u0004\u0018\u00010k*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bl\u0010m\"\u0017\u0010n\u001a\u0004\u0018\u00010o*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bp\u0010q\"\u0017\u0010r\u001a\u0004\u0018\u00010s*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bt\u0010u\"\u0017\u0010v\u001a\u0004\u0018\u00010w*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bx\u0010y\"\u0017\u0010z\u001a\u0004\u0018\u00010{*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b|\u0010}\"\u0019\u0010~\u001a\u0004\u0018\u00010\u007f*\u00020\u000b8F¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u001b\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u0001*\u00020\u000b8F¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u001b\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001*\u00020\u000b8F¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u001b\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001*\u00020\u000b8F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u001b\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001*\u00020\u000b8F¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u001b\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001*\u00020\u000b8F¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u001b\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001*\u00020\u000b8F¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u001b\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u0001*\u00020\u000b8F¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u001b\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009f\u0001*\u00020\u000b8F¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001\"\u001b\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001*\u00020\u000b8F¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u001b\u0010¦\u0001\u001a\u0005\u0018\u00010§\u0001*\u00020\u000b8F¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001\"\u001b\u0010ª\u0001\u001a\u0005\u0018\u00010«\u0001*\u00020\u000b8F¢\u0006\b\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006®\u0001"}, d2 = {"controlEnvelope", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelope;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/ControlEnvelopeKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializecontrolEnvelope", "copy", "responseOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Response;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;", "getResponseOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Response;", "resetConnectionOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$ResetConnection;", "getResetConnectionOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$ResetConnection;", "synchronizeSettingsOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SynchronizeSettings;", "getSynchronizeSettingsOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SynchronizeSettings;", "keepAliveOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$KeepAlive;", "getKeepAliveOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$KeepAlive;", "removeDeviceOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$RemoveDevice;", "getRemoveDeviceOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$RemoveDevice;", "getUsersOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetUsers;", "getGetUsersOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetUsers;", "getCurrentUserOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetCurrentUser;", "getGetCurrentUserOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetCurrentUser;", "switchCurrentUserOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SwitchCurrentUser;", "getSwitchCurrentUserOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SwitchCurrentUser;", "getLocalesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetLocales;", "getGetLocalesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetLocales;", "setLocaleOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SetLocale;", "getSetLocaleOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SetLocale;", "launchAppOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$LaunchApp;", "getLaunchAppOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$LaunchApp;", "upgradeTransportOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$UpgradeTransport;", "getUpgradeTransportOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$UpgradeTransport;", "switchTransportOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$SwitchTransport;", "getSwitchTransportOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$SwitchTransport;", "getCentralInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$GetCentralInformation;", "getGetCentralInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$GetCentralInformation;", "getDeviceInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceInformation;", "getGetDeviceInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceInformation;", "getDeviceConfigurationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceConfiguration;", "getGetDeviceConfigurationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceConfiguration;", "overrideAssistantOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$OverrideAssistant;", "getOverrideAssistantOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$OverrideAssistant;", "startSetupOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$StartSetup;", "getStartSetupOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$StartSetup;", "completeSetupOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$CompleteSetup;", "getCompleteSetupOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$CompleteSetup;", "notifyDeviceConfigurationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceConfiguration;", "getNotifyDeviceConfigurationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceConfiguration;", "updateDeviceInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$UpdateDeviceInformation;", "getUpdateDeviceInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$UpdateDeviceInformation;", "notifyDeviceInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceInformation;", "getNotifyDeviceInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceInformation;", "getDeviceFeaturesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceFeatures;", "getGetDeviceFeaturesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceFeatures;", "getFirmwareInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareInformation;", "getGetFirmwareInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareInformation;", "getCachedComponentOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetCachedComponent;", "getGetCachedComponentOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetCachedComponent;", "resetCachedComponentOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$ResetCachedComponent;", "getResetCachedComponentOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$ResetCachedComponent;", "updateComponentSegmentOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$UpdateComponentSegment;", "getUpdateComponentSegmentOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$UpdateComponentSegment;", "applyFirmwareOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$ApplyFirmware;", "getApplyFirmwareOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$ApplyFirmware;", "getFirmwareUpdatePreferencesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareUpdatePreferences;", "getGetFirmwareUpdatePreferencesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareUpdatePreferences;", "pushMetricsOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Metrics$PushMetrics;", "getPushMetricsOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Metrics$PushMetrics;", "updateMetricsMapOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Metrics$UpdateMetricsMap;", "getUpdateMetricsMapOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Metrics$UpdateMetricsMap;", "getStateOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$GetState;", "getGetStateOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$GetState;", "setStateOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SetState;", "getSetStateOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SetState;", "synchronizeStateOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SynchronizeState;", "getSynchronizeStateOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SynchronizeState;", "getBulkDataManifestOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$GetBulkDataManifest;", "getGetBulkDataManifestOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$GetBulkDataManifest;", "bulkDataManifestEntryOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry;", "getBulkDataManifestEntryOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry;", "requestBulkDataTransferOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$RequestBulkDataTransfer;", "getRequestBulkDataTransferOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$RequestBulkDataTransfer;", "bulkDataTransferStartOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferStart;", "getBulkDataTransferStartOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferStart;", "bulkDataTransferCompleteOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferComplete;", "getBulkDataTransferCompleteOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferComplete;", "stopBulkDataTransferOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$StopBulkDataTransfer;", "getStopBulkDataTransferOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$StopBulkDataTransfer;", "notifyBulkDataAvailableOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$NotifyBulkDataAvailable;", "getNotifyBulkDataAvailableOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$NotifyBulkDataAvailable;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nControlEnvelopeKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ControlEnvelopeKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/ControlEnvelopeKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1161:1\n1#2:1162\n*E\n"})
public final class ControlEnvelopeKtKt {
    @JvmName(name = "-initializecontrolEnvelope")
    @NotNull
    /* JADX INFO: renamed from: -initializecontrolEnvelope, reason: not valid java name */
    public static final Accessories.ControlEnvelope m3174initializecontrolEnvelope(@NotNull Function1<? super ControlEnvelopeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        ControlEnvelopeKt.Dsl.Companion companion = ControlEnvelopeKt.Dsl.INSTANCE;
        Accessories.ControlEnvelope.Builder builderNewBuilder = Accessories.ControlEnvelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        ControlEnvelopeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Accessories.ControlEnvelope copy(Accessories.ControlEnvelope controlEnvelope, Function1<? super ControlEnvelopeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(controlEnvelope, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        ControlEnvelopeKt.Dsl.Companion companion = ControlEnvelopeKt.Dsl.INSTANCE;
        Accessories.ControlEnvelope.Builder builderM2710toBuilder = controlEnvelope.m2710toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM2710toBuilder, "toBuilder(...)");
        ControlEnvelopeKt.Dsl dsl_create = companion._create(builderM2710toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final Firmware.ApplyFirmware getApplyFirmwareOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasApplyFirmware()) {
            return controlEnvelopeOrBuilder.getApplyFirmware();
        }
        return null;
    }

    @Nullable
    public static final Bulkdata.BulkDataManifestEntry getBulkDataManifestEntryOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasBulkDataManifestEntry()) {
            return controlEnvelopeOrBuilder.getBulkDataManifestEntry();
        }
        return null;
    }

    @Nullable
    public static final Bulkdata.BulkDataTransferComplete getBulkDataTransferCompleteOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasBulkDataTransferComplete()) {
            return controlEnvelopeOrBuilder.getBulkDataTransferComplete();
        }
        return null;
    }

    @Nullable
    public static final Bulkdata.BulkDataTransferStart getBulkDataTransferStartOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasBulkDataTransferStart()) {
            return controlEnvelopeOrBuilder.getBulkDataTransferStart();
        }
        return null;
    }

    @Nullable
    public static final Device.CompleteSetup getCompleteSetupOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasCompleteSetup()) {
            return controlEnvelopeOrBuilder.getCompleteSetup();
        }
        return null;
    }

    @Nullable
    public static final Bulkdata.GetBulkDataManifest getGetBulkDataManifestOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetBulkDataManifest()) {
            return controlEnvelopeOrBuilder.getGetBulkDataManifest();
        }
        return null;
    }

    @Nullable
    public static final Firmware.GetCachedComponent getGetCachedComponentOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetCachedComponent()) {
            return controlEnvelopeOrBuilder.getGetCachedComponent();
        }
        return null;
    }

    @Nullable
    public static final Central.GetCentralInformation getGetCentralInformationOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetCentralInformation()) {
            return controlEnvelopeOrBuilder.getGetCentralInformation();
        }
        return null;
    }

    @Nullable
    public static final System.GetCurrentUser getGetCurrentUserOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetCurrentUser()) {
            return controlEnvelopeOrBuilder.getGetCurrentUser();
        }
        return null;
    }

    @Nullable
    public static final Device.GetDeviceConfiguration getGetDeviceConfigurationOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetDeviceConfiguration()) {
            return controlEnvelopeOrBuilder.getGetDeviceConfiguration();
        }
        return null;
    }

    @Nullable
    public static final Device.GetDeviceFeatures getGetDeviceFeaturesOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetDeviceFeatures()) {
            return controlEnvelopeOrBuilder.getGetDeviceFeatures();
        }
        return null;
    }

    @Nullable
    public static final Device.GetDeviceInformation getGetDeviceInformationOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetDeviceInformation()) {
            return controlEnvelopeOrBuilder.getGetDeviceInformation();
        }
        return null;
    }

    @Nullable
    public static final Firmware.GetFirmwareInformation getGetFirmwareInformationOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetFirmwareInformation()) {
            return controlEnvelopeOrBuilder.getGetFirmwareInformation();
        }
        return null;
    }

    @Nullable
    public static final Firmware.GetFirmwareUpdatePreferences getGetFirmwareUpdatePreferencesOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetFirmwareUpdatePreferences()) {
            return controlEnvelopeOrBuilder.getGetFirmwareUpdatePreferences();
        }
        return null;
    }

    @Nullable
    public static final System.GetLocales getGetLocalesOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetLocales()) {
            return controlEnvelopeOrBuilder.getGetLocales();
        }
        return null;
    }

    @Nullable
    public static final StateOuterClass.GetState getGetStateOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetState()) {
            return controlEnvelopeOrBuilder.getGetState();
        }
        return null;
    }

    @Nullable
    public static final System.GetUsers getGetUsersOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetUsers()) {
            return controlEnvelopeOrBuilder.getGetUsers();
        }
        return null;
    }

    @Nullable
    public static final System.KeepAlive getKeepAliveOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasKeepAlive()) {
            return controlEnvelopeOrBuilder.getKeepAlive();
        }
        return null;
    }

    @Nullable
    public static final System.LaunchApp getLaunchAppOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasLaunchApp()) {
            return controlEnvelopeOrBuilder.getLaunchApp();
        }
        return null;
    }

    @Nullable
    public static final Bulkdata.NotifyBulkDataAvailable getNotifyBulkDataAvailableOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasNotifyBulkDataAvailable()) {
            return controlEnvelopeOrBuilder.getNotifyBulkDataAvailable();
        }
        return null;
    }

    @Nullable
    public static final Device.NotifyDeviceConfiguration getNotifyDeviceConfigurationOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasNotifyDeviceConfiguration()) {
            return controlEnvelopeOrBuilder.getNotifyDeviceConfiguration();
        }
        return null;
    }

    @Nullable
    public static final Device.NotifyDeviceInformation getNotifyDeviceInformationOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasNotifyDeviceInformation()) {
            return controlEnvelopeOrBuilder.getNotifyDeviceInformation();
        }
        return null;
    }

    @Nullable
    public static final Device.OverrideAssistant getOverrideAssistantOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasOverrideAssistant()) {
            return controlEnvelopeOrBuilder.getOverrideAssistant();
        }
        return null;
    }

    @Nullable
    public static final Metrics.PushMetrics getPushMetricsOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasPushMetrics()) {
            return controlEnvelopeOrBuilder.getPushMetrics();
        }
        return null;
    }

    @Nullable
    public static final System.RemoveDevice getRemoveDeviceOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasRemoveDevice()) {
            return controlEnvelopeOrBuilder.getRemoveDevice();
        }
        return null;
    }

    @Nullable
    public static final Bulkdata.RequestBulkDataTransfer getRequestBulkDataTransferOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasRequestBulkDataTransfer()) {
            return controlEnvelopeOrBuilder.getRequestBulkDataTransfer();
        }
        return null;
    }

    @Nullable
    public static final Firmware.ResetCachedComponent getResetCachedComponentOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasResetCachedComponent()) {
            return controlEnvelopeOrBuilder.getResetCachedComponent();
        }
        return null;
    }

    @Nullable
    public static final System.ResetConnection getResetConnectionOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasResetConnection()) {
            return controlEnvelopeOrBuilder.getResetConnection();
        }
        return null;
    }

    @Nullable
    public static final Accessories.Response getResponseOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasResponse()) {
            return controlEnvelopeOrBuilder.getResponse();
        }
        return null;
    }

    @Nullable
    public static final System.SetLocale getSetLocaleOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSetLocale()) {
            return controlEnvelopeOrBuilder.getSetLocale();
        }
        return null;
    }

    @Nullable
    public static final StateOuterClass.SetState getSetStateOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSetState()) {
            return controlEnvelopeOrBuilder.getSetState();
        }
        return null;
    }

    @Nullable
    public static final Device.StartSetup getStartSetupOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasStartSetup()) {
            return controlEnvelopeOrBuilder.getStartSetup();
        }
        return null;
    }

    @Nullable
    public static final Bulkdata.StopBulkDataTransfer getStopBulkDataTransferOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasStopBulkDataTransfer()) {
            return controlEnvelopeOrBuilder.getStopBulkDataTransfer();
        }
        return null;
    }

    @Nullable
    public static final System.SwitchCurrentUser getSwitchCurrentUserOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSwitchCurrentUser()) {
            return controlEnvelopeOrBuilder.getSwitchCurrentUser();
        }
        return null;
    }

    @Nullable
    public static final Transport.SwitchTransport getSwitchTransportOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSwitchTransport()) {
            return controlEnvelopeOrBuilder.getSwitchTransport();
        }
        return null;
    }

    @Nullable
    public static final System.SynchronizeSettings getSynchronizeSettingsOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSynchronizeSettings()) {
            return controlEnvelopeOrBuilder.getSynchronizeSettings();
        }
        return null;
    }

    @Nullable
    public static final StateOuterClass.SynchronizeState getSynchronizeStateOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSynchronizeState()) {
            return controlEnvelopeOrBuilder.getSynchronizeState();
        }
        return null;
    }

    @Nullable
    public static final Firmware.UpdateComponentSegment getUpdateComponentSegmentOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasUpdateComponentSegment()) {
            return controlEnvelopeOrBuilder.getUpdateComponentSegment();
        }
        return null;
    }

    @Nullable
    public static final Device.UpdateDeviceInformation getUpdateDeviceInformationOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasUpdateDeviceInformation()) {
            return controlEnvelopeOrBuilder.getUpdateDeviceInformation();
        }
        return null;
    }

    @Nullable
    public static final Metrics.UpdateMetricsMap getUpdateMetricsMapOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasUpdateMetricsMap()) {
            return controlEnvelopeOrBuilder.getUpdateMetricsMap();
        }
        return null;
    }

    @Nullable
    public static final Transport.UpgradeTransport getUpgradeTransportOrNull(@NotNull Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasUpgradeTransport()) {
            return controlEnvelopeOrBuilder.getUpgradeTransport();
        }
        return null;
    }
}
