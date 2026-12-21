package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ControlEnvelopeKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000è\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010¥\u0001\u001a\u00030¦\u00012\u001c\u0010§\u0001\u001a\u0017\u0012\u0005\u0012\u00030©\u0001\u0012\u0005\u0012\u00030ª\u00010¨\u0001¢\u0006\u0003\b«\u0001H\u0087\bø\u0001\u0000¢\u0006\u0003\b¬\u0001\u001a1\u0010\u00ad\u0001\u001a\u00030¦\u0001*\u00030¦\u00012\u001c\u0010§\u0001\u001a\u0017\u0012\u0005\u0012\u00030©\u0001\u0012\u0005\u0012\u00030ª\u00010¨\u0001¢\u0006\u0003\b«\u0001H\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0017\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0017\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001e*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0017\u0010!\u001a\u0004\u0018\u00010\"*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u0017\u0010%\u001a\u0004\u0018\u00010&*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u0017\u0010)\u001a\u0004\u0018\u00010**\u00020\u00028F¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0017\u0010-\u001a\u0004\u0018\u00010.*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b/\u00100\"\u0017\u00101\u001a\u0004\u0018\u000102*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b3\u00104\"\u0017\u00105\u001a\u0004\u0018\u000106*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b7\u00108\"\u0017\u00109\u001a\u0004\u0018\u00010:*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b;\u0010<\"\u0017\u0010=\u001a\u0004\u0018\u00010>*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b?\u0010@\"\u0017\u0010A\u001a\u0004\u0018\u00010B*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bC\u0010D\"\u0017\u0010E\u001a\u0004\u0018\u00010F*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bG\u0010H\"\u0017\u0010I\u001a\u0004\u0018\u00010J*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bK\u0010L\"\u0017\u0010M\u001a\u0004\u0018\u00010N*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bO\u0010P\"\u0017\u0010Q\u001a\u0004\u0018\u00010R*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bS\u0010T\"\u0017\u0010U\u001a\u0004\u0018\u00010V*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bW\u0010X\"\u0017\u0010Y\u001a\u0004\u0018\u00010Z*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b[\u0010\\\"\u0017\u0010]\u001a\u0004\u0018\u00010^*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b_\u0010`\"\u0017\u0010a\u001a\u0004\u0018\u00010b*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bc\u0010d\"\u0017\u0010e\u001a\u0004\u0018\u00010f*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bg\u0010h\"\u0017\u0010i\u001a\u0004\u0018\u00010j*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bk\u0010l\"\u0017\u0010m\u001a\u0004\u0018\u00010n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bo\u0010p\"\u0017\u0010q\u001a\u0004\u0018\u00010r*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bs\u0010t\"\u0017\u0010u\u001a\u0004\u0018\u00010v*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bw\u0010x\"\u0017\u0010y\u001a\u0004\u0018\u00010z*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b{\u0010|\"\u0018\u0010}\u001a\u0004\u0018\u00010~*\u00020\u00028F¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u001b\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u0001*\u00020\u00028F¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u001b\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u0001*\u00020\u00028F¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u001b\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u008a\u0001*\u00020\u00028F¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u001b\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u0001*\u00020\u00028F¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u001b\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u0001*\u00020\u00028F¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u001b\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u0001*\u00020\u00028F¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u001b\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u009a\u0001*\u00020\u00028F¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u001b\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009e\u0001*\u00020\u00028F¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u001b\u0010¡\u0001\u001a\u0005\u0018\u00010¢\u0001*\u00020\u00028F¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006®\u0001"}, d2 = {"applyFirmwareOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$ApplyFirmware;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;", "getApplyFirmwareOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$ApplyFirmware;", "bulkDataManifestEntryOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry;", "getBulkDataManifestEntryOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataManifestEntry;", "bulkDataTransferCompleteOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferComplete;", "getBulkDataTransferCompleteOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferComplete;", "bulkDataTransferStartOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferStart;", "getBulkDataTransferStartOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$BulkDataTransferStart;", "completeSetupOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$CompleteSetup;", "getCompleteSetupOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$CompleteSetup;", "getBulkDataManifestOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$GetBulkDataManifest;", "getGetBulkDataManifestOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$GetBulkDataManifest;", "getCachedComponentOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetCachedComponent;", "getGetCachedComponentOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetCachedComponent;", "getCentralInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$GetCentralInformation;", "getGetCentralInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Central$GetCentralInformation;", "getCurrentUserOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetCurrentUser;", "getGetCurrentUserOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetCurrentUser;", "getDeviceConfigurationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceConfiguration;", "getGetDeviceConfigurationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceConfiguration;", "getDeviceFeaturesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceFeatures;", "getGetDeviceFeaturesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceFeatures;", "getDeviceInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceInformation;", "getGetDeviceInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$GetDeviceInformation;", "getFirmwareInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareInformation;", "getGetFirmwareInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareInformation;", "getFirmwareUpdatePreferencesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareUpdatePreferences;", "getGetFirmwareUpdatePreferencesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$GetFirmwareUpdatePreferences;", "getLocalesOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetLocales;", "getGetLocalesOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetLocales;", "getStateOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$GetState;", "getGetStateOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$GetState;", "getUsersOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetUsers;", "getGetUsersOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$GetUsers;", "keepAliveOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$KeepAlive;", "getKeepAliveOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$KeepAlive;", "launchAppOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$LaunchApp;", "getLaunchAppOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$LaunchApp;", "notifyBulkDataAvailableOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$NotifyBulkDataAvailable;", "getNotifyBulkDataAvailableOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$NotifyBulkDataAvailable;", "notifyDeviceConfigurationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceConfiguration;", "getNotifyDeviceConfigurationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceConfiguration;", "notifyDeviceInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceInformation;", "getNotifyDeviceInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$NotifyDeviceInformation;", "overrideAssistantOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$OverrideAssistant;", "getOverrideAssistantOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$OverrideAssistant;", "pushMetricsOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Metrics$PushMetrics;", "getPushMetricsOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Metrics$PushMetrics;", "removeDeviceOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$RemoveDevice;", "getRemoveDeviceOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$RemoveDevice;", "requestBulkDataTransferOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$RequestBulkDataTransfer;", "getRequestBulkDataTransferOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$RequestBulkDataTransfer;", "resetCachedComponentOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$ResetCachedComponent;", "getResetCachedComponentOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$ResetCachedComponent;", "resetConnectionOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$ResetConnection;", "getResetConnectionOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$ResetConnection;", "responseOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Response;", "getResponseOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$Response;", "setLocaleOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SetLocale;", "getSetLocaleOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SetLocale;", "setStateOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SetState;", "getSetStateOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SetState;", "startSetupOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$StartSetup;", "getStartSetupOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$StartSetup;", "stopBulkDataTransferOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$StopBulkDataTransfer;", "getStopBulkDataTransferOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Bulkdata$StopBulkDataTransfer;", "switchCurrentUserOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SwitchCurrentUser;", "getSwitchCurrentUserOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SwitchCurrentUser;", "switchTransportOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$SwitchTransport;", "getSwitchTransportOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$SwitchTransport;", "synchronizeSettingsOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SynchronizeSettings;", "getSynchronizeSettingsOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/System$SynchronizeSettings;", "synchronizeStateOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SynchronizeState;", "getSynchronizeStateOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/StateOuterClass$SynchronizeState;", "updateComponentSegmentOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$UpdateComponentSegment;", "getUpdateComponentSegmentOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Firmware$UpdateComponentSegment;", "updateDeviceInformationOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$UpdateDeviceInformation;", "getUpdateDeviceInformationOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Device$UpdateDeviceInformation;", "updateMetricsMapOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Metrics$UpdateMetricsMap;", "getUpdateMetricsMapOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Metrics$UpdateMetricsMap;", "upgradeTransportOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$UpgradeTransport;", "getUpgradeTransportOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelopeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Transport$UpgradeTransport;", "controlEnvelope", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/Accessories$ControlEnvelope;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/gateway/handshake_latest_proto_generated/ControlEnvelopeKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializecontrolEnvelope", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ControlEnvelopeKtKt {
    @JvmName(name = "-initializecontrolEnvelope")
    /* JADX INFO: renamed from: -initializecontrolEnvelope, reason: not valid java name */
    public static final Accessories.ControlEnvelope m3209initializecontrolEnvelope(Function1<? super ControlEnvelopeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ControlEnvelopeKt.Dsl.Companion companion = ControlEnvelopeKt.Dsl.INSTANCE;
        Accessories.ControlEnvelope.Builder builderNewBuilder = Accessories.ControlEnvelope.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        ControlEnvelopeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Accessories.ControlEnvelope copy(Accessories.ControlEnvelope controlEnvelope, Function1<? super ControlEnvelopeKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(controlEnvelope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ControlEnvelopeKt.Dsl.Companion companion = ControlEnvelopeKt.Dsl.INSTANCE;
        Accessories.ControlEnvelope.Builder builderM2720toBuilder = controlEnvelope.m2720toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM2720toBuilder, "this.toBuilder()");
        ControlEnvelopeKt.Dsl dsl_create = companion._create(builderM2720toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Accessories.Response getResponseOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasResponse()) {
            return controlEnvelopeOrBuilder.getResponse();
        }
        return null;
    }

    public static final System.ResetConnection getResetConnectionOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasResetConnection()) {
            return controlEnvelopeOrBuilder.getResetConnection();
        }
        return null;
    }

    public static final System.SynchronizeSettings getSynchronizeSettingsOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSynchronizeSettings()) {
            return controlEnvelopeOrBuilder.getSynchronizeSettings();
        }
        return null;
    }

    public static final System.KeepAlive getKeepAliveOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasKeepAlive()) {
            return controlEnvelopeOrBuilder.getKeepAlive();
        }
        return null;
    }

    public static final System.RemoveDevice getRemoveDeviceOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasRemoveDevice()) {
            return controlEnvelopeOrBuilder.getRemoveDevice();
        }
        return null;
    }

    public static final System.GetUsers getGetUsersOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetUsers()) {
            return controlEnvelopeOrBuilder.getGetUsers();
        }
        return null;
    }

    public static final System.GetCurrentUser getGetCurrentUserOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetCurrentUser()) {
            return controlEnvelopeOrBuilder.getGetCurrentUser();
        }
        return null;
    }

    public static final System.SwitchCurrentUser getSwitchCurrentUserOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSwitchCurrentUser()) {
            return controlEnvelopeOrBuilder.getSwitchCurrentUser();
        }
        return null;
    }

    public static final System.GetLocales getGetLocalesOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetLocales()) {
            return controlEnvelopeOrBuilder.getGetLocales();
        }
        return null;
    }

    public static final System.SetLocale getSetLocaleOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSetLocale()) {
            return controlEnvelopeOrBuilder.getSetLocale();
        }
        return null;
    }

    public static final System.LaunchApp getLaunchAppOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasLaunchApp()) {
            return controlEnvelopeOrBuilder.getLaunchApp();
        }
        return null;
    }

    public static final Transport.UpgradeTransport getUpgradeTransportOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasUpgradeTransport()) {
            return controlEnvelopeOrBuilder.getUpgradeTransport();
        }
        return null;
    }

    public static final Transport.SwitchTransport getSwitchTransportOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSwitchTransport()) {
            return controlEnvelopeOrBuilder.getSwitchTransport();
        }
        return null;
    }

    public static final Central.GetCentralInformation getGetCentralInformationOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetCentralInformation()) {
            return controlEnvelopeOrBuilder.getGetCentralInformation();
        }
        return null;
    }

    public static final Device.GetDeviceInformation getGetDeviceInformationOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetDeviceInformation()) {
            return controlEnvelopeOrBuilder.getGetDeviceInformation();
        }
        return null;
    }

    public static final Device.GetDeviceConfiguration getGetDeviceConfigurationOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetDeviceConfiguration()) {
            return controlEnvelopeOrBuilder.getGetDeviceConfiguration();
        }
        return null;
    }

    public static final Device.OverrideAssistant getOverrideAssistantOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasOverrideAssistant()) {
            return controlEnvelopeOrBuilder.getOverrideAssistant();
        }
        return null;
    }

    public static final Device.StartSetup getStartSetupOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasStartSetup()) {
            return controlEnvelopeOrBuilder.getStartSetup();
        }
        return null;
    }

    public static final Device.CompleteSetup getCompleteSetupOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasCompleteSetup()) {
            return controlEnvelopeOrBuilder.getCompleteSetup();
        }
        return null;
    }

    public static final Device.NotifyDeviceConfiguration getNotifyDeviceConfigurationOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasNotifyDeviceConfiguration()) {
            return controlEnvelopeOrBuilder.getNotifyDeviceConfiguration();
        }
        return null;
    }

    public static final Device.UpdateDeviceInformation getUpdateDeviceInformationOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasUpdateDeviceInformation()) {
            return controlEnvelopeOrBuilder.getUpdateDeviceInformation();
        }
        return null;
    }

    public static final Device.NotifyDeviceInformation getNotifyDeviceInformationOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasNotifyDeviceInformation()) {
            return controlEnvelopeOrBuilder.getNotifyDeviceInformation();
        }
        return null;
    }

    public static final Device.GetDeviceFeatures getGetDeviceFeaturesOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetDeviceFeatures()) {
            return controlEnvelopeOrBuilder.getGetDeviceFeatures();
        }
        return null;
    }

    public static final Firmware.GetFirmwareInformation getGetFirmwareInformationOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetFirmwareInformation()) {
            return controlEnvelopeOrBuilder.getGetFirmwareInformation();
        }
        return null;
    }

    public static final Firmware.GetCachedComponent getGetCachedComponentOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetCachedComponent()) {
            return controlEnvelopeOrBuilder.getGetCachedComponent();
        }
        return null;
    }

    public static final Firmware.ResetCachedComponent getResetCachedComponentOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasResetCachedComponent()) {
            return controlEnvelopeOrBuilder.getResetCachedComponent();
        }
        return null;
    }

    public static final Firmware.UpdateComponentSegment getUpdateComponentSegmentOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasUpdateComponentSegment()) {
            return controlEnvelopeOrBuilder.getUpdateComponentSegment();
        }
        return null;
    }

    public static final Firmware.ApplyFirmware getApplyFirmwareOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasApplyFirmware()) {
            return controlEnvelopeOrBuilder.getApplyFirmware();
        }
        return null;
    }

    public static final Firmware.GetFirmwareUpdatePreferences getGetFirmwareUpdatePreferencesOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetFirmwareUpdatePreferences()) {
            return controlEnvelopeOrBuilder.getGetFirmwareUpdatePreferences();
        }
        return null;
    }

    public static final Metrics.PushMetrics getPushMetricsOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasPushMetrics()) {
            return controlEnvelopeOrBuilder.getPushMetrics();
        }
        return null;
    }

    public static final Metrics.UpdateMetricsMap getUpdateMetricsMapOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasUpdateMetricsMap()) {
            return controlEnvelopeOrBuilder.getUpdateMetricsMap();
        }
        return null;
    }

    public static final StateOuterClass.GetState getGetStateOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetState()) {
            return controlEnvelopeOrBuilder.getGetState();
        }
        return null;
    }

    public static final StateOuterClass.SetState getSetStateOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSetState()) {
            return controlEnvelopeOrBuilder.getSetState();
        }
        return null;
    }

    public static final StateOuterClass.SynchronizeState getSynchronizeStateOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasSynchronizeState()) {
            return controlEnvelopeOrBuilder.getSynchronizeState();
        }
        return null;
    }

    public static final Bulkdata.GetBulkDataManifest getGetBulkDataManifestOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasGetBulkDataManifest()) {
            return controlEnvelopeOrBuilder.getGetBulkDataManifest();
        }
        return null;
    }

    public static final Bulkdata.BulkDataManifestEntry getBulkDataManifestEntryOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasBulkDataManifestEntry()) {
            return controlEnvelopeOrBuilder.getBulkDataManifestEntry();
        }
        return null;
    }

    public static final Bulkdata.RequestBulkDataTransfer getRequestBulkDataTransferOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasRequestBulkDataTransfer()) {
            return controlEnvelopeOrBuilder.getRequestBulkDataTransfer();
        }
        return null;
    }

    public static final Bulkdata.BulkDataTransferStart getBulkDataTransferStartOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasBulkDataTransferStart()) {
            return controlEnvelopeOrBuilder.getBulkDataTransferStart();
        }
        return null;
    }

    public static final Bulkdata.BulkDataTransferComplete getBulkDataTransferCompleteOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasBulkDataTransferComplete()) {
            return controlEnvelopeOrBuilder.getBulkDataTransferComplete();
        }
        return null;
    }

    public static final Bulkdata.StopBulkDataTransfer getStopBulkDataTransferOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasStopBulkDataTransfer()) {
            return controlEnvelopeOrBuilder.getStopBulkDataTransfer();
        }
        return null;
    }

    public static final Bulkdata.NotifyBulkDataAvailable getNotifyBulkDataAvailableOrNull(Accessories.ControlEnvelopeOrBuilder controlEnvelopeOrBuilder) {
        Intrinsics.checkNotNullParameter(controlEnvelopeOrBuilder, "<this>");
        if (controlEnvelopeOrBuilder.hasNotifyBulkDataAvailable()) {
            return controlEnvelopeOrBuilder.getNotifyBulkDataAvailable();
        }
        return null;
    }
}
