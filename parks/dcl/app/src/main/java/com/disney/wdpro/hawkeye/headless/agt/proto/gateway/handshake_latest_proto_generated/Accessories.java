package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: classes4.dex */
public final class Accessories {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0011accessories.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\u001a\fcommon.proto\u001a\fsystem.proto\u001a\u000ftransport.proto\u001a\rcentral.proto\u001a\fdevice.proto\u001a\u000efirmware.proto\u001a\rmetrics.proto\u001a\u000bstate.proto\u001a\u000ebulkdata.proto\"\u0098\r\n\bResponse\u0012s\n\nerror_code\u0018\u0001 \u0001(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ErrorCode\u0012j\n\u0004user\u0018\f \u0001(\u000b2Z.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UserH\u0000\u0012l\n\u0005users\u0018\u000b \u0001(\u000b2[.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UsersH\u0000\u0012p\n\u0007locales\u0018\u0015 \u0001(\u000b2].com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.LocalesH\u0000\u0012\u0085\u0001\n\u0012connection_details\u0018\b \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ConnectionDetailsH\u0000\u0012\u0087\u0001\n\u0013central_information\u0018\r \u0001(\u000b2h.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.CentralInformationH\u0000\u0012\u0085\u0001\n\u0012device_information\u0018\u0003 \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceInformationH\u0000\u0012\u0089\u0001\n\u0014device_configuration\u0018\n \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceConfigurationH\u0000\u0012\u007f\n\u000fdevice_features\u0018\u001c \u0001(\u000b2d.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceFeaturesH\u0000\u0012\u0085\u0001\n\u0012firmware_component\u0018\u0002 \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareComponentH\u0000\u0012\u0089\u0001\n\u0014firmware_information\u0018\u0005 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareInformationH\u0000\u0012\u0096\u0001\n\u001bfirmware_update_preferences\u0018\u0006 \u0001(\u000b2o.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareUpdatePreferencesH\u0000\u0012l\n\u0005state\u0018\u0007 \u0001(\u000b2[.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateH\u0000B\t\n\u0007payload\"Ó,\n\u000fControlEnvelope\u0012n\n\u0007command\u0018\u0001 \u0001(\u000e2].com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Command\u0012r\n\bresponse\u0018\t \u0001(\u000b2^.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ResponseH\u0000\u0012\u0081\u0001\n\u0010reset_connection\u00183 \u0001(\u000b2e.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ResetConnectionH\u0000\u0012\u0089\u0001\n\u0014synchronize_settings\u00182 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SynchronizeSettingsH\u0000\u0012u\n\nkeep_alive\u00187 \u0001(\u000b2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.KeepAliveH\u0000\u0012{\n\rremove_device\u00188 \u0001(\u000b2b.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.RemoveDeviceH\u0000\u0012s\n\tget_users\u00184 \u0001(\u000b2^.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetUsersH\u0000\u0012\u0080\u0001\n\u0010get_current_user\u00186 \u0001(\u000b2d.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetCurrentUserH\u0000\u0012\u0086\u0001\n\u0013switch_current_user\u00185 \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SwitchCurrentUserH\u0000\u0012w\n\u000bget_locales\u00189 \u0001(\u000b2`.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetLocalesH\u0000\u0012u\n\nset_locale\u0018: \u0001(\u000b2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SetLocaleH\u0000\u0012u\n\nlaunch_app\u0018; \u0001(\u000b2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.LaunchAppH\u0000\u0012\u0083\u0001\n\u0011upgrade_transport\u0018\u001e \u0001(\u000b2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UpgradeTransportH\u0000\u0012\u0081\u0001\n\u0010switch_transport\u0018\u001f \u0001(\u000b2e.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SwitchTransportH\u0000\u0012\u008e\u0001\n\u0017get_central_information\u0018g \u0001(\u000b2k.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetCentralInformationH\u0000\u0012\u008c\u0001\n\u0016get_device_information\u0018\u0014 \u0001(\u000b2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetDeviceInformationH\u0000\u0012\u0090\u0001\n\u0018get_device_configuration\u0018\u0015 \u0001(\u000b2l.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetDeviceConfigurationH\u0000\u0012\u0085\u0001\n\u0012override_assistant\u0018\u0016 \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.OverrideAssistantH\u0000\u0012w\n\u000bstart_setup\u0018\u0017 \u0001(\u000b2`.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StartSetupH\u0000\u0012}\n\u000ecomplete_setup\u0018\u0018 \u0001(\u000b2c.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.CompleteSetupH\u0000\u0012\u0096\u0001\n\u001bnotify_device_configuration\u0018\u0019 \u0001(\u000b2o.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.NotifyDeviceConfigurationH\u0000\u0012\u0092\u0001\n\u0019update_device_information\u0018\u001a \u0001(\u000b2m.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UpdateDeviceInformationH\u0000\u0012\u0092\u0001\n\u0019notify_device_information\u0018\u001b \u0001(\u000b2m.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.NotifyDeviceInformationH\u0000\u0012\u0086\u0001\n\u0013get_device_features\u0018\u001c \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetDeviceFeaturesH\u0000\u0012\u0090\u0001\n\u0018get_firmware_information\u0018Z \u0001(\u000b2l.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetFirmwareInformationH\u0000\u0012\u0088\u0001\n\u0014get_cached_component\u0018\\ \u0001(\u000b2h.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetCachedComponentH\u0000\u0012\u008c\u0001\n\u0016reset_cached_component\u0018] \u0001(\u000b2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ResetCachedComponentH\u0000\u0012\u0090\u0001\n\u0018update_component_segment\u0018^ \u0001(\u000b2l.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UpdateComponentSegmentH\u0000\u0012}\n\u000eapply_firmware\u0018_ \u0001(\u000b2c.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ApplyFirmwareH\u0000\u0012\u009d\u0001\n\u001fget_firmware_update_preferences\u0018[ \u0001(\u000b2r.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetFirmwareUpdatePreferencesH\u0000\u0012y\n\fpush_metrics\u0018x \u0001(\u000b2a.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.PushMetricsH\u0000\u0012\u0084\u0001\n\u0012update_metrics_map\u0018y \u0001(\u000b2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UpdateMetricsMapH\u0000\u0012s\n\tget_state\u0018d \u0001(\u000b2^.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetStateH\u0000\u0012s\n\tset_state\u0018e \u0001(\u000b2^.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SetStateH\u0000\u0012\u0083\u0001\n\u0011synchronize_state\u0018f \u0001(\u000b2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SynchronizeStateH\u0000\u0012\u008c\u0001\n\u0016get_bulk_data_manifest\u0018´\u0001 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetBulkDataManifestH\u0000\u0012\u0090\u0001\n\u0018bulk_data_manifest_entry\u0018µ\u0001 \u0001(\u000b2k.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.BulkDataManifestEntryH\u0000\u0012\u0094\u0001\n\u001arequest_bulk_data_transfer\u0018¶\u0001 \u0001(\u000b2m.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.RequestBulkDataTransferH\u0000\u0012\u0090\u0001\n\u0018bulk_data_transfer_start\u0018·\u0001 \u0001(\u000b2k.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.BulkDataTransferStartH\u0000\u0012\u0096\u0001\n\u001bbulk_data_transfer_complete\u0018¸\u0001 \u0001(\u000b2n.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.BulkDataTransferCompleteH\u0000\u0012\u008e\u0001\n\u0017stop_bulk_data_transfer\u0018¹\u0001 \u0001(\u000b2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StopBulkDataTransferH\u0000\u0012\u0094\u0001\n\u001anotify_bulk_data_available\u0018º\u0001 \u0001(\u000b2m.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.NotifyBulkDataAvailableH\u0000B\t\n\u0007payload*õ\u0007\n\u0007Command\u0012\b\n\u0004NONE\u0010\u0000\u0012\u0014\n\u0010RESET_CONNECTION\u00103\u0012\u0018\n\u0014SYNCHRONIZE_SETTINGS\u00102\u0012\u000e\n\nKEEP_ALIVE\u00107\u0012\u0011\n\rREMOVE_DEVICE\u00108\u0012\r\n\tGET_USERS\u00104\u0012\u0014\n\u0010GET_CURRENT_USER\u00106\u0012\u0017\n\u0013SWITCH_CURRENT_USER\u00105\u0012\u000f\n\u000bGET_LOCALES\u00109\u0012\u000e\n\nSET_LOCALE\u0010:\u0012\u000e\n\nLAUNCH_APP\u0010;\u0012\u0015\n\u0011UPGRADE_TRANSPORT\u0010\u001e\u0012\u0014\n\u0010SWITCH_TRANSPORT\u0010\u001f\u0012\u001b\n\u0017GET_CENTRAL_INFORMATION\u0010g\u0012\u001a\n\u0016GET_DEVICE_INFORMATION\u0010\u0014\u0012\u001c\n\u0018GET_DEVICE_CONFIGURATION\u0010\u0015\u0012\u0016\n\u0012OVERRIDE_ASSISTANT\u0010\u0016\u0012\u000f\n\u000bSTART_SETUP\u0010\u0017\u0012\u0012\n\u000eCOMPLETE_SETUP\u0010\u0018\u0012\u001f\n\u001bNOTIFY_DEVICE_CONFIGURATION\u0010\u0019\u0012\u001d\n\u0019UPDATE_DEVICE_INFORMATION\u0010\u001a\u0012\u001d\n\u0019NOTIFY_DEVICE_INFORMATION\u0010\u001b\u0012\u0017\n\u0013GET_DEVICE_FEATURES\u0010\u001c\u0012\u001c\n\u0018GET_FIRMWARE_INFORMATION\u0010Z\u0012\u0018\n\u0014GET_CACHED_COMPONENT\u0010\\\u0012\u001a\n\u0016RESET_CACHED_COMPONENT\u0010]\u0012\u001c\n\u0018UPDATE_COMPONENT_SEGMENT\u0010^\u0012\u0012\n\u000eAPPLY_FIRMWARE\u0010_\u0012#\n\u001fGET_FIRMWARE_UPDATE_PREFERENCES\u0010[\u0012\u0010\n\fPUSH_METRICS\u0010x\u0012\u0016\n\u0012UPDATE_METRICS_MAP\u0010y\u0012\r\n\tGET_STATE\u0010d\u0012\r\n\tSET_STATE\u0010e\u0012\u0015\n\u0011SYNCHRONIZE_STATE\u0010f\u0012\u001b\n\u0016GET_BULK_DATA_MANIFEST\u0010´\u0001\u0012\u001d\n\u0018BULK_DATA_MANIFEST_ENTRY\u0010µ\u0001\u0012\u001f\n\u001aREQUEST_BULK_DATA_TRANSFER\u0010¶\u0001\u0012\u001d\n\u0018BULK_DATA_TRANSFER_START\u0010·\u0001\u0012 \n\u001bBULK_DATA_TRANSFER_COMPLETE\u0010¸\u0001\u0012\u001c\n\u0017STOP_BULK_DATA_TRANSFER\u0010¹\u0001\u0012\u001f\n\u001aNOTIFY_BULK_DATA_AVAILABLE\u0010º\u0001b\u0006proto3"}, new Descriptors.FileDescriptor[]{Common.getDescriptor(), System.getDescriptor(), Transport.getDescriptor(), Central.getDescriptor(), Device.getDescriptor(), Firmware.getDescriptor(), Metrics.getDescriptor(), StateOuterClass.getDescriptor(), Bulkdata.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_fieldAccessorTable;

    public interface ControlEnvelopeOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        Firmware.ApplyFirmware getApplyFirmware();

        Firmware.ApplyFirmwareOrBuilder getApplyFirmwareOrBuilder();

        Bulkdata.BulkDataManifestEntry getBulkDataManifestEntry();

        Bulkdata.BulkDataManifestEntryOrBuilder getBulkDataManifestEntryOrBuilder();

        Bulkdata.BulkDataTransferComplete getBulkDataTransferComplete();

        Bulkdata.BulkDataTransferCompleteOrBuilder getBulkDataTransferCompleteOrBuilder();

        Bulkdata.BulkDataTransferStart getBulkDataTransferStart();

        Bulkdata.BulkDataTransferStartOrBuilder getBulkDataTransferStartOrBuilder();

        Command getCommand();

        int getCommandValue();

        Device.CompleteSetup getCompleteSetup();

        Device.CompleteSetupOrBuilder getCompleteSetupOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        Bulkdata.GetBulkDataManifest getGetBulkDataManifest();

        Bulkdata.GetBulkDataManifestOrBuilder getGetBulkDataManifestOrBuilder();

        Firmware.GetCachedComponent getGetCachedComponent();

        Firmware.GetCachedComponentOrBuilder getGetCachedComponentOrBuilder();

        Central.GetCentralInformation getGetCentralInformation();

        Central.GetCentralInformationOrBuilder getGetCentralInformationOrBuilder();

        System.GetCurrentUser getGetCurrentUser();

        System.GetCurrentUserOrBuilder getGetCurrentUserOrBuilder();

        Device.GetDeviceConfiguration getGetDeviceConfiguration();

        Device.GetDeviceConfigurationOrBuilder getGetDeviceConfigurationOrBuilder();

        Device.GetDeviceFeatures getGetDeviceFeatures();

        Device.GetDeviceFeaturesOrBuilder getGetDeviceFeaturesOrBuilder();

        Device.GetDeviceInformation getGetDeviceInformation();

        Device.GetDeviceInformationOrBuilder getGetDeviceInformationOrBuilder();

        Firmware.GetFirmwareInformation getGetFirmwareInformation();

        Firmware.GetFirmwareInformationOrBuilder getGetFirmwareInformationOrBuilder();

        Firmware.GetFirmwareUpdatePreferences getGetFirmwareUpdatePreferences();

        Firmware.GetFirmwareUpdatePreferencesOrBuilder getGetFirmwareUpdatePreferencesOrBuilder();

        System.GetLocales getGetLocales();

        System.GetLocalesOrBuilder getGetLocalesOrBuilder();

        StateOuterClass.GetState getGetState();

        StateOuterClass.GetStateOrBuilder getGetStateOrBuilder();

        System.GetUsers getGetUsers();

        System.GetUsersOrBuilder getGetUsersOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        System.KeepAlive getKeepAlive();

        System.KeepAliveOrBuilder getKeepAliveOrBuilder();

        System.LaunchApp getLaunchApp();

        System.LaunchAppOrBuilder getLaunchAppOrBuilder();

        Bulkdata.NotifyBulkDataAvailable getNotifyBulkDataAvailable();

        Bulkdata.NotifyBulkDataAvailableOrBuilder getNotifyBulkDataAvailableOrBuilder();

        Device.NotifyDeviceConfiguration getNotifyDeviceConfiguration();

        Device.NotifyDeviceConfigurationOrBuilder getNotifyDeviceConfigurationOrBuilder();

        Device.NotifyDeviceInformation getNotifyDeviceInformation();

        Device.NotifyDeviceInformationOrBuilder getNotifyDeviceInformationOrBuilder();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        Device.OverrideAssistant getOverrideAssistant();

        Device.OverrideAssistantOrBuilder getOverrideAssistantOrBuilder();

        ControlEnvelope.PayloadCase getPayloadCase();

        Metrics.PushMetrics getPushMetrics();

        Metrics.PushMetricsOrBuilder getPushMetricsOrBuilder();

        System.RemoveDevice getRemoveDevice();

        System.RemoveDeviceOrBuilder getRemoveDeviceOrBuilder();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        Bulkdata.RequestBulkDataTransfer getRequestBulkDataTransfer();

        Bulkdata.RequestBulkDataTransferOrBuilder getRequestBulkDataTransferOrBuilder();

        Firmware.ResetCachedComponent getResetCachedComponent();

        Firmware.ResetCachedComponentOrBuilder getResetCachedComponentOrBuilder();

        System.ResetConnection getResetConnection();

        System.ResetConnectionOrBuilder getResetConnectionOrBuilder();

        Response getResponse();

        ResponseOrBuilder getResponseOrBuilder();

        System.SetLocale getSetLocale();

        System.SetLocaleOrBuilder getSetLocaleOrBuilder();

        StateOuterClass.SetState getSetState();

        StateOuterClass.SetStateOrBuilder getSetStateOrBuilder();

        Device.StartSetup getStartSetup();

        Device.StartSetupOrBuilder getStartSetupOrBuilder();

        Bulkdata.StopBulkDataTransfer getStopBulkDataTransfer();

        Bulkdata.StopBulkDataTransferOrBuilder getStopBulkDataTransferOrBuilder();

        System.SwitchCurrentUser getSwitchCurrentUser();

        System.SwitchCurrentUserOrBuilder getSwitchCurrentUserOrBuilder();

        Transport.SwitchTransport getSwitchTransport();

        Transport.SwitchTransportOrBuilder getSwitchTransportOrBuilder();

        System.SynchronizeSettings getSynchronizeSettings();

        System.SynchronizeSettingsOrBuilder getSynchronizeSettingsOrBuilder();

        StateOuterClass.SynchronizeState getSynchronizeState();

        StateOuterClass.SynchronizeStateOrBuilder getSynchronizeStateOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        Firmware.UpdateComponentSegment getUpdateComponentSegment();

        Firmware.UpdateComponentSegmentOrBuilder getUpdateComponentSegmentOrBuilder();

        Device.UpdateDeviceInformation getUpdateDeviceInformation();

        Device.UpdateDeviceInformationOrBuilder getUpdateDeviceInformationOrBuilder();

        Metrics.UpdateMetricsMap getUpdateMetricsMap();

        Metrics.UpdateMetricsMapOrBuilder getUpdateMetricsMapOrBuilder();

        Transport.UpgradeTransport getUpgradeTransport();

        Transport.UpgradeTransportOrBuilder getUpgradeTransportOrBuilder();

        boolean hasApplyFirmware();

        boolean hasBulkDataManifestEntry();

        boolean hasBulkDataTransferComplete();

        boolean hasBulkDataTransferStart();

        boolean hasCompleteSetup();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        boolean hasGetBulkDataManifest();

        boolean hasGetCachedComponent();

        boolean hasGetCentralInformation();

        boolean hasGetCurrentUser();

        boolean hasGetDeviceConfiguration();

        boolean hasGetDeviceFeatures();

        boolean hasGetDeviceInformation();

        boolean hasGetFirmwareInformation();

        boolean hasGetFirmwareUpdatePreferences();

        boolean hasGetLocales();

        boolean hasGetState();

        boolean hasGetUsers();

        boolean hasKeepAlive();

        boolean hasLaunchApp();

        boolean hasNotifyBulkDataAvailable();

        boolean hasNotifyDeviceConfiguration();

        boolean hasNotifyDeviceInformation();

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasOverrideAssistant();

        boolean hasPushMetrics();

        boolean hasRemoveDevice();

        boolean hasRequestBulkDataTransfer();

        boolean hasResetCachedComponent();

        boolean hasResetConnection();

        boolean hasResponse();

        boolean hasSetLocale();

        boolean hasSetState();

        boolean hasStartSetup();

        boolean hasStopBulkDataTransfer();

        boolean hasSwitchCurrentUser();

        boolean hasSwitchTransport();

        boolean hasSynchronizeSettings();

        boolean hasSynchronizeState();

        boolean hasUpdateComponentSegment();

        boolean hasUpdateDeviceInformation();

        boolean hasUpdateMetricsMap();

        boolean hasUpgradeTransport();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface ResponseOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        Central.CentralInformation getCentralInformation();

        Central.CentralInformationOrBuilder getCentralInformationOrBuilder();

        Transport.ConnectionDetails getConnectionDetails();

        Transport.ConnectionDetailsOrBuilder getConnectionDetailsOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Device.DeviceConfiguration getDeviceConfiguration();

        Device.DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder();

        Device.DeviceFeatures getDeviceFeatures();

        Device.DeviceFeaturesOrBuilder getDeviceFeaturesOrBuilder();

        Device.DeviceInformation getDeviceInformation();

        Device.DeviceInformationOrBuilder getDeviceInformationOrBuilder();

        Common.ErrorCode getErrorCode();

        int getErrorCodeValue();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        Firmware.FirmwareComponent getFirmwareComponent();

        Firmware.FirmwareComponentOrBuilder getFirmwareComponentOrBuilder();

        Firmware.FirmwareInformation getFirmwareInformation();

        Firmware.FirmwareInformationOrBuilder getFirmwareInformationOrBuilder();

        Firmware.FirmwareUpdatePreferences getFirmwareUpdatePreferences();

        Firmware.FirmwareUpdatePreferencesOrBuilder getFirmwareUpdatePreferencesOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        System.Locales getLocales();

        System.LocalesOrBuilder getLocalesOrBuilder();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        Response.PayloadCase getPayloadCase();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        StateOuterClass.State getState();

        StateOuterClass.StateOrBuilder getStateOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        System.User getUser();

        System.UserOrBuilder getUserOrBuilder();

        System.Users getUsers();

        System.UsersOrBuilder getUsersOrBuilder();

        boolean hasCentralInformation();

        boolean hasConnectionDetails();

        boolean hasDeviceConfiguration();

        boolean hasDeviceFeatures();

        boolean hasDeviceInformation();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        boolean hasFirmwareComponent();

        boolean hasFirmwareInformation();

        boolean hasFirmwareUpdatePreferences();

        boolean hasLocales();

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasState();

        boolean hasUser();

        boolean hasUsers();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private Accessories() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public enum Command implements Internal.EnumLite {
        NONE(0),
        RESET_CONNECTION(51),
        SYNCHRONIZE_SETTINGS(50),
        KEEP_ALIVE(55),
        REMOVE_DEVICE(56),
        GET_USERS(52),
        GET_CURRENT_USER(54),
        SWITCH_CURRENT_USER(53),
        GET_LOCALES(57),
        SET_LOCALE(58),
        LAUNCH_APP(59),
        UPGRADE_TRANSPORT(30),
        SWITCH_TRANSPORT(31),
        GET_CENTRAL_INFORMATION(103),
        GET_DEVICE_INFORMATION(20),
        GET_DEVICE_CONFIGURATION(21),
        OVERRIDE_ASSISTANT(22),
        START_SETUP(23),
        COMPLETE_SETUP(24),
        NOTIFY_DEVICE_CONFIGURATION(25),
        UPDATE_DEVICE_INFORMATION(26),
        NOTIFY_DEVICE_INFORMATION(27),
        GET_DEVICE_FEATURES(28),
        GET_FIRMWARE_INFORMATION(90),
        GET_CACHED_COMPONENT(92),
        RESET_CACHED_COMPONENT(93),
        UPDATE_COMPONENT_SEGMENT(94),
        APPLY_FIRMWARE(95),
        GET_FIRMWARE_UPDATE_PREFERENCES(91),
        PUSH_METRICS(120),
        UPDATE_METRICS_MAP(121),
        GET_STATE(100),
        SET_STATE(101),
        SYNCHRONIZE_STATE(102),
        GET_BULK_DATA_MANIFEST(180),
        BULK_DATA_MANIFEST_ENTRY(181),
        REQUEST_BULK_DATA_TRANSFER(182),
        BULK_DATA_TRANSFER_START(183),
        BULK_DATA_TRANSFER_COMPLETE(184),
        STOP_BULK_DATA_TRANSFER(185),
        NOTIFY_BULK_DATA_AVAILABLE(186),
        UNRECOGNIZED(-1);

        public static final int APPLY_FIRMWARE_VALUE = 95;
        public static final int BULK_DATA_MANIFEST_ENTRY_VALUE = 181;
        public static final int BULK_DATA_TRANSFER_COMPLETE_VALUE = 184;
        public static final int BULK_DATA_TRANSFER_START_VALUE = 183;
        public static final int COMPLETE_SETUP_VALUE = 24;
        public static final int GET_BULK_DATA_MANIFEST_VALUE = 180;
        public static final int GET_CACHED_COMPONENT_VALUE = 92;
        public static final int GET_CENTRAL_INFORMATION_VALUE = 103;
        public static final int GET_CURRENT_USER_VALUE = 54;
        public static final int GET_DEVICE_CONFIGURATION_VALUE = 21;
        public static final int GET_DEVICE_FEATURES_VALUE = 28;
        public static final int GET_DEVICE_INFORMATION_VALUE = 20;
        public static final int GET_FIRMWARE_INFORMATION_VALUE = 90;
        public static final int GET_FIRMWARE_UPDATE_PREFERENCES_VALUE = 91;
        public static final int GET_LOCALES_VALUE = 57;
        public static final int GET_STATE_VALUE = 100;
        public static final int GET_USERS_VALUE = 52;
        public static final int KEEP_ALIVE_VALUE = 55;
        public static final int LAUNCH_APP_VALUE = 59;
        public static final int NONE_VALUE = 0;
        public static final int NOTIFY_BULK_DATA_AVAILABLE_VALUE = 186;
        public static final int NOTIFY_DEVICE_CONFIGURATION_VALUE = 25;
        public static final int NOTIFY_DEVICE_INFORMATION_VALUE = 27;
        public static final int OVERRIDE_ASSISTANT_VALUE = 22;
        public static final int PUSH_METRICS_VALUE = 120;
        public static final int REMOVE_DEVICE_VALUE = 56;
        public static final int REQUEST_BULK_DATA_TRANSFER_VALUE = 182;
        public static final int RESET_CACHED_COMPONENT_VALUE = 93;
        public static final int RESET_CONNECTION_VALUE = 51;
        public static final int SET_LOCALE_VALUE = 58;
        public static final int SET_STATE_VALUE = 101;
        public static final int START_SETUP_VALUE = 23;
        public static final int STOP_BULK_DATA_TRANSFER_VALUE = 185;
        public static final int SWITCH_CURRENT_USER_VALUE = 53;
        public static final int SWITCH_TRANSPORT_VALUE = 31;
        public static final int SYNCHRONIZE_SETTINGS_VALUE = 50;
        public static final int SYNCHRONIZE_STATE_VALUE = 102;
        public static final int UPDATE_COMPONENT_SEGMENT_VALUE = 94;
        public static final int UPDATE_DEVICE_INFORMATION_VALUE = 26;
        public static final int UPDATE_METRICS_MAP_VALUE = 121;
        public static final int UPGRADE_TRANSPORT_VALUE = 30;
        private final int value;
        private static final Internal.EnumLiteMap<Command> internalValueMap = new Internal.EnumLiteMap<Command>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.Command.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Command findValueByNumber(int i) {
                return Command.forNumber(i);
            }
        };
        private static final Command[] VALUES = values();

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static Command valueOf(int i) {
            return forNumber(i);
        }

        public static Command forNumber(int i) {
            if (i == 0) {
                return NONE;
            }
            if (i == 30) {
                return UPGRADE_TRANSPORT;
            }
            if (i == 31) {
                return SWITCH_TRANSPORT;
            }
            if (i == 120) {
                return PUSH_METRICS;
            }
            if (i != 121) {
                switch (i) {
                    case 20:
                        return GET_DEVICE_INFORMATION;
                    case 21:
                        return GET_DEVICE_CONFIGURATION;
                    case 22:
                        return OVERRIDE_ASSISTANT;
                    case 23:
                        return START_SETUP;
                    case 24:
                        return COMPLETE_SETUP;
                    case 25:
                        return NOTIFY_DEVICE_CONFIGURATION;
                    case 26:
                        return UPDATE_DEVICE_INFORMATION;
                    case 27:
                        return NOTIFY_DEVICE_INFORMATION;
                    case 28:
                        return GET_DEVICE_FEATURES;
                    default:
                        switch (i) {
                            case 50:
                                return SYNCHRONIZE_SETTINGS;
                            case 51:
                                return RESET_CONNECTION;
                            case 52:
                                return GET_USERS;
                            case 53:
                                return SWITCH_CURRENT_USER;
                            case 54:
                                return GET_CURRENT_USER;
                            case 55:
                                return KEEP_ALIVE;
                            case 56:
                                return REMOVE_DEVICE;
                            case 57:
                                return GET_LOCALES;
                            case 58:
                                return SET_LOCALE;
                            case 59:
                                return LAUNCH_APP;
                            default:
                                switch (i) {
                                    case 90:
                                        return GET_FIRMWARE_INFORMATION;
                                    case 91:
                                        return GET_FIRMWARE_UPDATE_PREFERENCES;
                                    case 92:
                                        return GET_CACHED_COMPONENT;
                                    case 93:
                                        return RESET_CACHED_COMPONENT;
                                    case 94:
                                        return UPDATE_COMPONENT_SEGMENT;
                                    case 95:
                                        return APPLY_FIRMWARE;
                                    default:
                                        switch (i) {
                                            case 100:
                                                return GET_STATE;
                                            case 101:
                                                return SET_STATE;
                                            case 102:
                                                return SYNCHRONIZE_STATE;
                                            case 103:
                                                return GET_CENTRAL_INFORMATION;
                                            default:
                                                switch (i) {
                                                    case 180:
                                                        return GET_BULK_DATA_MANIFEST;
                                                    case 181:
                                                        return BULK_DATA_MANIFEST_ENTRY;
                                                    case 182:
                                                        return REQUEST_BULK_DATA_TRANSFER;
                                                    case 183:
                                                        return BULK_DATA_TRANSFER_START;
                                                    case 184:
                                                        return BULK_DATA_TRANSFER_COMPLETE;
                                                    case 185:
                                                        return STOP_BULK_DATA_TRANSFER;
                                                    case 186:
                                                        return NOTIFY_BULK_DATA_AVAILABLE;
                                                    default:
                                                        return null;
                                                }
                                        }
                                }
                        }
                }
            }
            return UPDATE_METRICS_MAP;
        }

        public static Internal.EnumLiteMap<Command> internalGetValueMap() {
            return internalValueMap;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return getDescriptor().getValues().get(ordinal());
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Accessories.getDescriptor().getEnumTypes().get(0);
        }

        public static Command valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        Command(int i) {
            this.value = i;
        }
    }

    public static final class Response extends GeneratedMessageV3 implements ResponseOrBuilder {
        public static final int CENTRAL_INFORMATION_FIELD_NUMBER = 13;
        public static final int CONNECTION_DETAILS_FIELD_NUMBER = 8;
        public static final int DEVICE_CONFIGURATION_FIELD_NUMBER = 10;
        public static final int DEVICE_FEATURES_FIELD_NUMBER = 28;
        public static final int DEVICE_INFORMATION_FIELD_NUMBER = 3;
        public static final int ERROR_CODE_FIELD_NUMBER = 1;
        public static final int FIRMWARE_COMPONENT_FIELD_NUMBER = 2;
        public static final int FIRMWARE_INFORMATION_FIELD_NUMBER = 5;
        public static final int FIRMWARE_UPDATE_PREFERENCES_FIELD_NUMBER = 6;
        public static final int LOCALES_FIELD_NUMBER = 21;
        public static final int STATE_FIELD_NUMBER = 7;
        public static final int USERS_FIELD_NUMBER = 11;
        public static final int USER_FIELD_NUMBER = 12;
        private static final long serialVersionUID = 0;
        private int errorCode_;
        private byte memoizedIsInitialized;
        private int payloadCase_;
        private Object payload_;
        private static final Response DEFAULT_INSTANCE = new Response();
        private static final Parser<Response> PARSER = new AbstractParser<Response>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.Response.1
            @Override // com.google.protobuf.Parser
            public Response parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Response.newBuilder();
                try {
                    builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                }
            }
        };

        /* synthetic */ Response(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
            this(builder);
        }

        private Response(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.payloadCase_ = 0;
            this.errorCode_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private Response() {
            this.payloadCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.errorCode_ = 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Response();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_fieldAccessorTable.ensureFieldAccessorsInitialized(Response.class, Builder.class);
        }

        public enum PayloadCase implements Internal.EnumLite {
            USER(12),
            USERS(11),
            LOCALES(21),
            CONNECTION_DETAILS(8),
            CENTRAL_INFORMATION(13),
            DEVICE_INFORMATION(3),
            DEVICE_CONFIGURATION(10),
            DEVICE_FEATURES(28),
            FIRMWARE_COMPONENT(2),
            FIRMWARE_INFORMATION(5),
            FIRMWARE_UPDATE_PREFERENCES(6),
            STATE(7),
            PAYLOAD_NOT_SET(0);

            private final int value;

            PayloadCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static PayloadCase valueOf(int i) {
                return forNumber(i);
            }

            public static PayloadCase forNumber(int i) {
                if (i == 0) {
                    return PAYLOAD_NOT_SET;
                }
                if (i == 21) {
                    return LOCALES;
                }
                if (i == 28) {
                    return DEVICE_FEATURES;
                }
                if (i == 2) {
                    return FIRMWARE_COMPONENT;
                }
                if (i == 3) {
                    return DEVICE_INFORMATION;
                }
                if (i == 5) {
                    return FIRMWARE_INFORMATION;
                }
                if (i == 6) {
                    return FIRMWARE_UPDATE_PREFERENCES;
                }
                if (i == 7) {
                    return STATE;
                }
                if (i == 8) {
                    return CONNECTION_DETAILS;
                }
                switch (i) {
                    case 10:
                        return DEVICE_CONFIGURATION;
                    case 11:
                        return USERS;
                    case 12:
                        return USER;
                    case 13:
                        return CENTRAL_INFORMATION;
                    default:
                        return null;
                }
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public int getNumber() {
                return this.value;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public PayloadCase getPayloadCase() {
            return PayloadCase.forNumber(this.payloadCase_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public int getErrorCodeValue() {
            return this.errorCode_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Common.ErrorCode getErrorCode() {
            Common.ErrorCode errorCodeForNumber = Common.ErrorCode.forNumber(this.errorCode_);
            return errorCodeForNumber == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasUser() {
            return this.payloadCase_ == 12;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.User getUser() {
            if (this.payloadCase_ == 12) {
                return (System.User) this.payload_;
            }
            return System.User.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.UserOrBuilder getUserOrBuilder() {
            if (this.payloadCase_ == 12) {
                return (System.User) this.payload_;
            }
            return System.User.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasUsers() {
            return this.payloadCase_ == 11;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.Users getUsers() {
            if (this.payloadCase_ == 11) {
                return (System.Users) this.payload_;
            }
            return System.Users.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.UsersOrBuilder getUsersOrBuilder() {
            if (this.payloadCase_ == 11) {
                return (System.Users) this.payload_;
            }
            return System.Users.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasLocales() {
            return this.payloadCase_ == 21;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.Locales getLocales() {
            if (this.payloadCase_ == 21) {
                return (System.Locales) this.payload_;
            }
            return System.Locales.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.LocalesOrBuilder getLocalesOrBuilder() {
            if (this.payloadCase_ == 21) {
                return (System.Locales) this.payload_;
            }
            return System.Locales.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasConnectionDetails() {
            return this.payloadCase_ == 8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Transport.ConnectionDetails getConnectionDetails() {
            if (this.payloadCase_ == 8) {
                return (Transport.ConnectionDetails) this.payload_;
            }
            return Transport.ConnectionDetails.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Transport.ConnectionDetailsOrBuilder getConnectionDetailsOrBuilder() {
            if (this.payloadCase_ == 8) {
                return (Transport.ConnectionDetails) this.payload_;
            }
            return Transport.ConnectionDetails.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasCentralInformation() {
            return this.payloadCase_ == 13;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Central.CentralInformation getCentralInformation() {
            if (this.payloadCase_ == 13) {
                return (Central.CentralInformation) this.payload_;
            }
            return Central.CentralInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Central.CentralInformationOrBuilder getCentralInformationOrBuilder() {
            if (this.payloadCase_ == 13) {
                return (Central.CentralInformation) this.payload_;
            }
            return Central.CentralInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasDeviceInformation() {
            return this.payloadCase_ == 3;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceInformation getDeviceInformation() {
            if (this.payloadCase_ == 3) {
                return (Device.DeviceInformation) this.payload_;
            }
            return Device.DeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceInformationOrBuilder getDeviceInformationOrBuilder() {
            if (this.payloadCase_ == 3) {
                return (Device.DeviceInformation) this.payload_;
            }
            return Device.DeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasDeviceConfiguration() {
            return this.payloadCase_ == 10;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceConfiguration getDeviceConfiguration() {
            if (this.payloadCase_ == 10) {
                return (Device.DeviceConfiguration) this.payload_;
            }
            return Device.DeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder() {
            if (this.payloadCase_ == 10) {
                return (Device.DeviceConfiguration) this.payload_;
            }
            return Device.DeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasDeviceFeatures() {
            return this.payloadCase_ == 28;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceFeatures getDeviceFeatures() {
            if (this.payloadCase_ == 28) {
                return (Device.DeviceFeatures) this.payload_;
            }
            return Device.DeviceFeatures.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceFeaturesOrBuilder getDeviceFeaturesOrBuilder() {
            if (this.payloadCase_ == 28) {
                return (Device.DeviceFeatures) this.payload_;
            }
            return Device.DeviceFeatures.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasFirmwareComponent() {
            return this.payloadCase_ == 2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareComponent getFirmwareComponent() {
            if (this.payloadCase_ == 2) {
                return (Firmware.FirmwareComponent) this.payload_;
            }
            return Firmware.FirmwareComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareComponentOrBuilder getFirmwareComponentOrBuilder() {
            if (this.payloadCase_ == 2) {
                return (Firmware.FirmwareComponent) this.payload_;
            }
            return Firmware.FirmwareComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasFirmwareInformation() {
            return this.payloadCase_ == 5;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareInformation getFirmwareInformation() {
            if (this.payloadCase_ == 5) {
                return (Firmware.FirmwareInformation) this.payload_;
            }
            return Firmware.FirmwareInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
            if (this.payloadCase_ == 5) {
                return (Firmware.FirmwareInformation) this.payload_;
            }
            return Firmware.FirmwareInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasFirmwareUpdatePreferences() {
            return this.payloadCase_ == 6;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareUpdatePreferences getFirmwareUpdatePreferences() {
            if (this.payloadCase_ == 6) {
                return (Firmware.FirmwareUpdatePreferences) this.payload_;
            }
            return Firmware.FirmwareUpdatePreferences.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareUpdatePreferencesOrBuilder getFirmwareUpdatePreferencesOrBuilder() {
            if (this.payloadCase_ == 6) {
                return (Firmware.FirmwareUpdatePreferences) this.payload_;
            }
            return Firmware.FirmwareUpdatePreferences.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasState() {
            return this.payloadCase_ == 7;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public StateOuterClass.State getState() {
            if (this.payloadCase_ == 7) {
                return (StateOuterClass.State) this.payload_;
            }
            return StateOuterClass.State.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public StateOuterClass.StateOrBuilder getStateOrBuilder() {
            if (this.payloadCase_ == 7) {
                return (StateOuterClass.State) this.payload_;
            }
            return StateOuterClass.State.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber()) {
                codedOutputStream.writeEnum(1, this.errorCode_);
            }
            if (this.payloadCase_ == 2) {
                codedOutputStream.writeMessage(2, (Firmware.FirmwareComponent) this.payload_);
            }
            if (this.payloadCase_ == 3) {
                codedOutputStream.writeMessage(3, (Device.DeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 5) {
                codedOutputStream.writeMessage(5, (Firmware.FirmwareInformation) this.payload_);
            }
            if (this.payloadCase_ == 6) {
                codedOutputStream.writeMessage(6, (Firmware.FirmwareUpdatePreferences) this.payload_);
            }
            if (this.payloadCase_ == 7) {
                codedOutputStream.writeMessage(7, (StateOuterClass.State) this.payload_);
            }
            if (this.payloadCase_ == 8) {
                codedOutputStream.writeMessage(8, (Transport.ConnectionDetails) this.payload_);
            }
            if (this.payloadCase_ == 10) {
                codedOutputStream.writeMessage(10, (Device.DeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 11) {
                codedOutputStream.writeMessage(11, (System.Users) this.payload_);
            }
            if (this.payloadCase_ == 12) {
                codedOutputStream.writeMessage(12, (System.User) this.payload_);
            }
            if (this.payloadCase_ == 13) {
                codedOutputStream.writeMessage(13, (Central.CentralInformation) this.payload_);
            }
            if (this.payloadCase_ == 21) {
                codedOutputStream.writeMessage(21, (System.Locales) this.payload_);
            }
            if (this.payloadCase_ == 28) {
                codedOutputStream.writeMessage(28, (Device.DeviceFeatures) this.payload_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber() ? CodedOutputStream.computeEnumSize(1, this.errorCode_) : 0;
            if (this.payloadCase_ == 2) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(2, (Firmware.FirmwareComponent) this.payload_);
            }
            if (this.payloadCase_ == 3) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(3, (Device.DeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 5) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(5, (Firmware.FirmwareInformation) this.payload_);
            }
            if (this.payloadCase_ == 6) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(6, (Firmware.FirmwareUpdatePreferences) this.payload_);
            }
            if (this.payloadCase_ == 7) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(7, (StateOuterClass.State) this.payload_);
            }
            if (this.payloadCase_ == 8) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(8, (Transport.ConnectionDetails) this.payload_);
            }
            if (this.payloadCase_ == 10) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(10, (Device.DeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 11) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(11, (System.Users) this.payload_);
            }
            if (this.payloadCase_ == 12) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(12, (System.User) this.payload_);
            }
            if (this.payloadCase_ == 13) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(13, (Central.CentralInformation) this.payload_);
            }
            if (this.payloadCase_ == 21) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(21, (System.Locales) this.payload_);
            }
            if (this.payloadCase_ == 28) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(28, (Device.DeviceFeatures) this.payload_);
            }
            int serializedSize = iComputeEnumSize + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Response)) {
                return super.equals(obj);
            }
            Response response = (Response) obj;
            if (this.errorCode_ != response.errorCode_ || !getPayloadCase().equals(response.getPayloadCase())) {
                return false;
            }
            int i = this.payloadCase_;
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i != 7) {
                                if (i != 8) {
                                    if (i != 21) {
                                        if (i != 28) {
                                            switch (i) {
                                                case 10:
                                                    if (!getDeviceConfiguration().equals(response.getDeviceConfiguration())) {
                                                        return false;
                                                    }
                                                    break;
                                                case 11:
                                                    if (!getUsers().equals(response.getUsers())) {
                                                        return false;
                                                    }
                                                    break;
                                                case 12:
                                                    if (!getUser().equals(response.getUser())) {
                                                        return false;
                                                    }
                                                    break;
                                                case 13:
                                                    if (!getCentralInformation().equals(response.getCentralInformation())) {
                                                        return false;
                                                    }
                                                    break;
                                            }
                                        } else if (!getDeviceFeatures().equals(response.getDeviceFeatures())) {
                                            return false;
                                        }
                                    } else if (!getLocales().equals(response.getLocales())) {
                                        return false;
                                    }
                                } else if (!getConnectionDetails().equals(response.getConnectionDetails())) {
                                    return false;
                                }
                            } else if (!getState().equals(response.getState())) {
                                return false;
                            }
                        } else if (!getFirmwareUpdatePreferences().equals(response.getFirmwareUpdatePreferences())) {
                            return false;
                        }
                    } else if (!getFirmwareInformation().equals(response.getFirmwareInformation())) {
                        return false;
                    }
                } else if (!getDeviceInformation().equals(response.getDeviceInformation())) {
                    return false;
                }
            } else if (!getFirmwareComponent().equals(response.getFirmwareComponent())) {
                return false;
            }
            return getUnknownFields().equals(response.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i;
            int iHashCode;
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode2 = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.errorCode_;
            int i3 = this.payloadCase_;
            if (i3 == 2) {
                i = ((iHashCode2 * 37) + 2) * 53;
                iHashCode = getFirmwareComponent().hashCode();
            } else if (i3 == 3) {
                i = ((iHashCode2 * 37) + 3) * 53;
                iHashCode = getDeviceInformation().hashCode();
            } else if (i3 == 5) {
                i = ((iHashCode2 * 37) + 5) * 53;
                iHashCode = getFirmwareInformation().hashCode();
            } else if (i3 == 6) {
                i = ((iHashCode2 * 37) + 6) * 53;
                iHashCode = getFirmwareUpdatePreferences().hashCode();
            } else if (i3 == 7) {
                i = ((iHashCode2 * 37) + 7) * 53;
                iHashCode = getState().hashCode();
            } else if (i3 == 8) {
                i = ((iHashCode2 * 37) + 8) * 53;
                iHashCode = getConnectionDetails().hashCode();
            } else if (i3 == 21) {
                i = ((iHashCode2 * 37) + 21) * 53;
                iHashCode = getLocales().hashCode();
            } else if (i3 != 28) {
                switch (i3) {
                    case 10:
                        i = ((iHashCode2 * 37) + 10) * 53;
                        iHashCode = getDeviceConfiguration().hashCode();
                        break;
                    case 11:
                        i = ((iHashCode2 * 37) + 11) * 53;
                        iHashCode = getUsers().hashCode();
                        break;
                    case 12:
                        i = ((iHashCode2 * 37) + 12) * 53;
                        iHashCode = getUser().hashCode();
                        break;
                    case 13:
                        i = ((iHashCode2 * 37) + 13) * 53;
                        iHashCode = getCentralInformation().hashCode();
                        break;
                }
            } else {
                i = ((iHashCode2 * 37) + 28) * 53;
                iHashCode = getDeviceFeatures().hashCode();
            }
            iHashCode2 = i + iHashCode;
            int iHashCode3 = (iHashCode2 * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        public static Response parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Response parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Response parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Response parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Response parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Response parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Response parseFrom(InputStream inputStream) throws IOException {
            return (Response) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Response parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Response) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Response parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Response) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Response parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Response) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Response parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Response) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Response parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Response) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Response response) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(response);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            AnonymousClass1 anonymousClass1 = null;
            return this == DEFAULT_INSTANCE ? new Builder(anonymousClass1) : new Builder(anonymousClass1).mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, null);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ResponseOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> centralInformationBuilder_;
            private SingleFieldBuilderV3<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> connectionDetailsBuilder_;
            private SingleFieldBuilderV3<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> deviceConfigurationBuilder_;
            private SingleFieldBuilderV3<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> deviceFeaturesBuilder_;
            private SingleFieldBuilderV3<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> deviceInformationBuilder_;
            private int errorCode_;
            private SingleFieldBuilderV3<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> firmwareComponentBuilder_;
            private SingleFieldBuilderV3<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> firmwareInformationBuilder_;
            private SingleFieldBuilderV3<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> firmwareUpdatePreferencesBuilder_;
            private SingleFieldBuilderV3<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> localesBuilder_;
            private int payloadCase_;
            private Object payload_;
            private SingleFieldBuilderV3<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> stateBuilder_;
            private SingleFieldBuilderV3<System.User, System.User.Builder, System.UserOrBuilder> userBuilder_;
            private SingleFieldBuilderV3<System.Users, System.Users.Builder, System.UsersOrBuilder> usersBuilder_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, AnonymousClass1 anonymousClass1) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_fieldAccessorTable.ensureFieldAccessorsInitialized(Response.class, Builder.class);
            }

            private Builder() {
                this.payloadCase_ = 0;
                this.errorCode_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.payloadCase_ = 0;
                this.errorCode_ = 0;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.errorCode_ = 0;
                SingleFieldBuilderV3<System.User, System.User.Builder, System.UserOrBuilder> singleFieldBuilderV3 = this.userBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.clear();
                }
                SingleFieldBuilderV3<System.Users, System.Users.Builder, System.UsersOrBuilder> singleFieldBuilderV4 = this.usersBuilder_;
                if (singleFieldBuilderV4 != null) {
                    singleFieldBuilderV4.clear();
                }
                SingleFieldBuilderV3<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> singleFieldBuilderV5 = this.localesBuilder_;
                if (singleFieldBuilderV5 != null) {
                    singleFieldBuilderV5.clear();
                }
                SingleFieldBuilderV3<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> singleFieldBuilderV6 = this.connectionDetailsBuilder_;
                if (singleFieldBuilderV6 != null) {
                    singleFieldBuilderV6.clear();
                }
                SingleFieldBuilderV3<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> singleFieldBuilderV7 = this.centralInformationBuilder_;
                if (singleFieldBuilderV7 != null) {
                    singleFieldBuilderV7.clear();
                }
                SingleFieldBuilderV3<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> singleFieldBuilderV8 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV8 != null) {
                    singleFieldBuilderV8.clear();
                }
                SingleFieldBuilderV3<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> singleFieldBuilderV9 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV9 != null) {
                    singleFieldBuilderV9.clear();
                }
                SingleFieldBuilderV3<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> singleFieldBuilderV10 = this.deviceFeaturesBuilder_;
                if (singleFieldBuilderV10 != null) {
                    singleFieldBuilderV10.clear();
                }
                SingleFieldBuilderV3<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> singleFieldBuilderV11 = this.firmwareComponentBuilder_;
                if (singleFieldBuilderV11 != null) {
                    singleFieldBuilderV11.clear();
                }
                SingleFieldBuilderV3<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> singleFieldBuilderV12 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV12 != null) {
                    singleFieldBuilderV12.clear();
                }
                SingleFieldBuilderV3<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV13 = this.firmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV13 != null) {
                    singleFieldBuilderV13.clear();
                }
                SingleFieldBuilderV3<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> singleFieldBuilderV14 = this.stateBuilder_;
                if (singleFieldBuilderV14 != null) {
                    singleFieldBuilderV14.clear();
                }
                this.payloadCase_ = 0;
                this.payload_ = null;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Response getDefaultInstanceForType() {
                return Response.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Response build() {
                Response responseBuildPartial = buildPartial();
                if (responseBuildPartial.isInitialized()) {
                    return responseBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) responseBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Response buildPartial() {
                Response response = new Response(this, null);
                if (this.bitField0_ != 0) {
                    buildPartial0(response);
                }
                buildPartialOneofs(response);
                onBuilt();
                return response;
            }

            private void buildPartial0(Response response) {
                if ((this.bitField0_ & 1) != 0) {
                    response.errorCode_ = this.errorCode_;
                }
            }

            private void buildPartialOneofs(Response response) {
                SingleFieldBuilderV3<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> singleFieldBuilderV3;
                SingleFieldBuilderV3<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV4;
                SingleFieldBuilderV3<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> singleFieldBuilderV5;
                SingleFieldBuilderV3<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> singleFieldBuilderV6;
                SingleFieldBuilderV3<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> singleFieldBuilderV7;
                SingleFieldBuilderV3<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> singleFieldBuilderV8;
                SingleFieldBuilderV3<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> singleFieldBuilderV9;
                SingleFieldBuilderV3<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> singleFieldBuilderV10;
                SingleFieldBuilderV3<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> singleFieldBuilderV11;
                SingleFieldBuilderV3<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> singleFieldBuilderV12;
                SingleFieldBuilderV3<System.Users, System.Users.Builder, System.UsersOrBuilder> singleFieldBuilderV13;
                SingleFieldBuilderV3<System.User, System.User.Builder, System.UserOrBuilder> singleFieldBuilderV14;
                response.payloadCase_ = this.payloadCase_;
                response.payload_ = this.payload_;
                if (this.payloadCase_ == 12 && (singleFieldBuilderV14 = this.userBuilder_) != null) {
                    response.payload_ = singleFieldBuilderV14.build();
                }
                if (this.payloadCase_ == 11 && (singleFieldBuilderV13 = this.usersBuilder_) != null) {
                    response.payload_ = singleFieldBuilderV13.build();
                }
                if (this.payloadCase_ == 21 && (singleFieldBuilderV12 = this.localesBuilder_) != null) {
                    response.payload_ = singleFieldBuilderV12.build();
                }
                if (this.payloadCase_ == 8 && (singleFieldBuilderV11 = this.connectionDetailsBuilder_) != null) {
                    response.payload_ = singleFieldBuilderV11.build();
                }
                if (this.payloadCase_ == 13 && (singleFieldBuilderV10 = this.centralInformationBuilder_) != null) {
                    response.payload_ = singleFieldBuilderV10.build();
                }
                if (this.payloadCase_ == 3 && (singleFieldBuilderV9 = this.deviceInformationBuilder_) != null) {
                    response.payload_ = singleFieldBuilderV9.build();
                }
                if (this.payloadCase_ == 10 && (singleFieldBuilderV8 = this.deviceConfigurationBuilder_) != null) {
                    response.payload_ = singleFieldBuilderV8.build();
                }
                if (this.payloadCase_ == 28 && (singleFieldBuilderV7 = this.deviceFeaturesBuilder_) != null) {
                    response.payload_ = singleFieldBuilderV7.build();
                }
                if (this.payloadCase_ == 2 && (singleFieldBuilderV6 = this.firmwareComponentBuilder_) != null) {
                    response.payload_ = singleFieldBuilderV6.build();
                }
                if (this.payloadCase_ == 5 && (singleFieldBuilderV5 = this.firmwareInformationBuilder_) != null) {
                    response.payload_ = singleFieldBuilderV5.build();
                }
                if (this.payloadCase_ == 6 && (singleFieldBuilderV4 = this.firmwareUpdatePreferencesBuilder_) != null) {
                    response.payload_ = singleFieldBuilderV4.build();
                }
                if (this.payloadCase_ != 7 || (singleFieldBuilderV3 = this.stateBuilder_) == null) {
                    return;
                }
                response.payload_ = singleFieldBuilderV3.build();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo3459clone() {
                return (Builder) super.mo3459clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo3458clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Response) {
                    return mergeFrom((Response) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Response response) {
                if (response == Response.getDefaultInstance()) {
                    return this;
                }
                if (response.errorCode_ != 0) {
                    setErrorCodeValue(response.getErrorCodeValue());
                }
                switch (AnonymousClass1.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[response.getPayloadCase().ordinal()]) {
                    case 1:
                        mergeUser(response.getUser());
                        break;
                    case 2:
                        mergeUsers(response.getUsers());
                        break;
                    case 3:
                        mergeLocales(response.getLocales());
                        break;
                    case 4:
                        mergeConnectionDetails(response.getConnectionDetails());
                        break;
                    case 5:
                        mergeCentralInformation(response.getCentralInformation());
                        break;
                    case 6:
                        mergeDeviceInformation(response.getDeviceInformation());
                        break;
                    case 7:
                        mergeDeviceConfiguration(response.getDeviceConfiguration());
                        break;
                    case 8:
                        mergeDeviceFeatures(response.getDeviceFeatures());
                        break;
                    case 9:
                        mergeFirmwareComponent(response.getFirmwareComponent());
                        break;
                    case 10:
                        mergeFirmwareInformation(response.getFirmwareInformation());
                        break;
                    case 11:
                        mergeFirmwareUpdatePreferences(response.getFirmwareUpdatePreferences());
                        break;
                    case 12:
                        mergeState(response.getState());
                        break;
                }
                mo3460mergeUnknownFields(response.getUnknownFields());
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            switch (tag) {
                                case 0:
                                    break;
                                case 8:
                                    this.errorCode_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 1;
                                    continue;
                                case 18:
                                    codedInputStream.readMessage(getFirmwareComponentFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 2;
                                    continue;
                                case 26:
                                    codedInputStream.readMessage(getDeviceInformationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 3;
                                    continue;
                                case 42:
                                    codedInputStream.readMessage(getFirmwareInformationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 5;
                                    continue;
                                case 50:
                                    codedInputStream.readMessage(getFirmwareUpdatePreferencesFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 6;
                                    continue;
                                case 58:
                                    codedInputStream.readMessage(getStateFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 7;
                                    continue;
                                case EACTags.ADDRESS /* 66 */:
                                    codedInputStream.readMessage(getConnectionDetailsFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 8;
                                    continue;
                                case 82:
                                    codedInputStream.readMessage(getDeviceConfigurationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 10;
                                    continue;
                                case 90:
                                    codedInputStream.readMessage(getUsersFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 11;
                                    continue;
                                case 98:
                                    codedInputStream.readMessage(getUserFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 12;
                                    continue;
                                case 106:
                                    codedInputStream.readMessage(getCentralInformationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 13;
                                    continue;
                                case 170:
                                    codedInputStream.readMessage(getLocalesFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 21;
                                    continue;
                                case 226:
                                    codedInputStream.readMessage(getDeviceFeaturesFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 28;
                                    continue;
                                default:
                                    if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                        break;
                                    }
                                    break;
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.unwrapIOException();
                        }
                    } catch (Throwable th) {
                        onChanged();
                        throw th;
                    }
                }
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public PayloadCase getPayloadCase() {
                return PayloadCase.forNumber(this.payloadCase_);
            }

            public Builder clearPayload() {
                this.payloadCase_ = 0;
                this.payload_ = null;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public int getErrorCodeValue() {
                return this.errorCode_;
            }

            public Builder setErrorCodeValue(int i) {
                this.errorCode_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Common.ErrorCode getErrorCode() {
                Common.ErrorCode errorCodeForNumber = Common.ErrorCode.forNumber(this.errorCode_);
                return errorCodeForNumber == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeForNumber;
            }

            public Builder setErrorCode(Common.ErrorCode errorCode) {
                errorCode.getClass();
                this.bitField0_ |= 1;
                this.errorCode_ = errorCode.getNumber();
                onChanged();
                return this;
            }

            public Builder clearErrorCode() {
                this.bitField0_ &= -2;
                this.errorCode_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasUser() {
                return this.payloadCase_ == 12;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.User getUser() {
                SingleFieldBuilderV3<System.User, System.User.Builder, System.UserOrBuilder> singleFieldBuilderV3 = this.userBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 12) {
                        return (System.User) this.payload_;
                    }
                    return System.User.getDefaultInstance();
                }
                if (this.payloadCase_ == 12) {
                    return (System.User) singleFieldBuilderV3.getMessage();
                }
                return System.User.getDefaultInstance();
            }

            public Builder setUser(System.User user) {
                SingleFieldBuilderV3<System.User, System.User.Builder, System.UserOrBuilder> singleFieldBuilderV3 = this.userBuilder_;
                if (singleFieldBuilderV3 == null) {
                    user.getClass();
                    this.payload_ = user;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(user);
                }
                this.payloadCase_ = 12;
                return this;
            }

            public Builder setUser(System.User.Builder builder) {
                SingleFieldBuilderV3<System.User, System.User.Builder, System.UserOrBuilder> singleFieldBuilderV3 = this.userBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 12;
                return this;
            }

            public Builder mergeUser(System.User user) {
                SingleFieldBuilderV3<System.User, System.User.Builder, System.UserOrBuilder> singleFieldBuilderV3 = this.userBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 12 && this.payload_ != System.User.getDefaultInstance()) {
                        this.payload_ = System.User.newBuilder((System.User) this.payload_).mergeFrom(user).buildPartial();
                    } else {
                        this.payload_ = user;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 12) {
                    singleFieldBuilderV3.mergeFrom(user);
                } else {
                    singleFieldBuilderV3.setMessage(user);
                }
                this.payloadCase_ = 12;
                return this;
            }

            public Builder clearUser() {
                SingleFieldBuilderV3<System.User, System.User.Builder, System.UserOrBuilder> singleFieldBuilderV3 = this.userBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 12) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 12) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.User.Builder getUserBuilder() {
                return (System.User.Builder) getUserFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.UserOrBuilder getUserOrBuilder() {
                SingleFieldBuilderV3<System.User, System.User.Builder, System.UserOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 12 && (singleFieldBuilderV3 = this.userBuilder_) != null) {
                    return (System.UserOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 12) {
                    return (System.User) this.payload_;
                }
                return System.User.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.User, System.User.Builder, System.UserOrBuilder> getUserFieldBuilder() {
                if (this.userBuilder_ == null) {
                    if (this.payloadCase_ != 12) {
                        this.payload_ = System.User.getDefaultInstance();
                    }
                    this.userBuilder_ = new SingleFieldBuilderV3<>((System.User) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 12;
                onChanged();
                return this.userBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasUsers() {
                return this.payloadCase_ == 11;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.Users getUsers() {
                SingleFieldBuilderV3<System.Users, System.Users.Builder, System.UsersOrBuilder> singleFieldBuilderV3 = this.usersBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 11) {
                        return (System.Users) this.payload_;
                    }
                    return System.Users.getDefaultInstance();
                }
                if (this.payloadCase_ == 11) {
                    return (System.Users) singleFieldBuilderV3.getMessage();
                }
                return System.Users.getDefaultInstance();
            }

            public Builder setUsers(System.Users users) {
                SingleFieldBuilderV3<System.Users, System.Users.Builder, System.UsersOrBuilder> singleFieldBuilderV3 = this.usersBuilder_;
                if (singleFieldBuilderV3 == null) {
                    users.getClass();
                    this.payload_ = users;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(users);
                }
                this.payloadCase_ = 11;
                return this;
            }

            public Builder setUsers(System.Users.Builder builder) {
                SingleFieldBuilderV3<System.Users, System.Users.Builder, System.UsersOrBuilder> singleFieldBuilderV3 = this.usersBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 11;
                return this;
            }

            public Builder mergeUsers(System.Users users) {
                SingleFieldBuilderV3<System.Users, System.Users.Builder, System.UsersOrBuilder> singleFieldBuilderV3 = this.usersBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 11 && this.payload_ != System.Users.getDefaultInstance()) {
                        this.payload_ = System.Users.newBuilder((System.Users) this.payload_).mergeFrom(users).buildPartial();
                    } else {
                        this.payload_ = users;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 11) {
                    singleFieldBuilderV3.mergeFrom(users);
                } else {
                    singleFieldBuilderV3.setMessage(users);
                }
                this.payloadCase_ = 11;
                return this;
            }

            public Builder clearUsers() {
                SingleFieldBuilderV3<System.Users, System.Users.Builder, System.UsersOrBuilder> singleFieldBuilderV3 = this.usersBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 11) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 11) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.Users.Builder getUsersBuilder() {
                return (System.Users.Builder) getUsersFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.UsersOrBuilder getUsersOrBuilder() {
                SingleFieldBuilderV3<System.Users, System.Users.Builder, System.UsersOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 11 && (singleFieldBuilderV3 = this.usersBuilder_) != null) {
                    return (System.UsersOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 11) {
                    return (System.Users) this.payload_;
                }
                return System.Users.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.Users, System.Users.Builder, System.UsersOrBuilder> getUsersFieldBuilder() {
                if (this.usersBuilder_ == null) {
                    if (this.payloadCase_ != 11) {
                        this.payload_ = System.Users.getDefaultInstance();
                    }
                    this.usersBuilder_ = new SingleFieldBuilderV3<>((System.Users) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 11;
                onChanged();
                return this.usersBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasLocales() {
                return this.payloadCase_ == 21;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.Locales getLocales() {
                SingleFieldBuilderV3<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> singleFieldBuilderV3 = this.localesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 21) {
                        return (System.Locales) this.payload_;
                    }
                    return System.Locales.getDefaultInstance();
                }
                if (this.payloadCase_ == 21) {
                    return (System.Locales) singleFieldBuilderV3.getMessage();
                }
                return System.Locales.getDefaultInstance();
            }

            public Builder setLocales(System.Locales locales) {
                SingleFieldBuilderV3<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> singleFieldBuilderV3 = this.localesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    locales.getClass();
                    this.payload_ = locales;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(locales);
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder setLocales(System.Locales.Builder builder) {
                SingleFieldBuilderV3<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> singleFieldBuilderV3 = this.localesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder mergeLocales(System.Locales locales) {
                SingleFieldBuilderV3<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> singleFieldBuilderV3 = this.localesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 21 && this.payload_ != System.Locales.getDefaultInstance()) {
                        this.payload_ = System.Locales.newBuilder((System.Locales) this.payload_).mergeFrom(locales).buildPartial();
                    } else {
                        this.payload_ = locales;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 21) {
                    singleFieldBuilderV3.mergeFrom(locales);
                } else {
                    singleFieldBuilderV3.setMessage(locales);
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder clearLocales() {
                SingleFieldBuilderV3<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> singleFieldBuilderV3 = this.localesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 21) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 21) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.Locales.Builder getLocalesBuilder() {
                return (System.Locales.Builder) getLocalesFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.LocalesOrBuilder getLocalesOrBuilder() {
                SingleFieldBuilderV3<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 21 && (singleFieldBuilderV3 = this.localesBuilder_) != null) {
                    return (System.LocalesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 21) {
                    return (System.Locales) this.payload_;
                }
                return System.Locales.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> getLocalesFieldBuilder() {
                if (this.localesBuilder_ == null) {
                    if (this.payloadCase_ != 21) {
                        this.payload_ = System.Locales.getDefaultInstance();
                    }
                    this.localesBuilder_ = new SingleFieldBuilderV3<>((System.Locales) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 21;
                onChanged();
                return this.localesBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasConnectionDetails() {
                return this.payloadCase_ == 8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Transport.ConnectionDetails getConnectionDetails() {
                SingleFieldBuilderV3<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> singleFieldBuilderV3 = this.connectionDetailsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 8) {
                        return (Transport.ConnectionDetails) this.payload_;
                    }
                    return Transport.ConnectionDetails.getDefaultInstance();
                }
                if (this.payloadCase_ == 8) {
                    return (Transport.ConnectionDetails) singleFieldBuilderV3.getMessage();
                }
                return Transport.ConnectionDetails.getDefaultInstance();
            }

            public Builder setConnectionDetails(Transport.ConnectionDetails connectionDetails) {
                SingleFieldBuilderV3<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> singleFieldBuilderV3 = this.connectionDetailsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    connectionDetails.getClass();
                    this.payload_ = connectionDetails;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(connectionDetails);
                }
                this.payloadCase_ = 8;
                return this;
            }

            public Builder setConnectionDetails(Transport.ConnectionDetails.Builder builder) {
                SingleFieldBuilderV3<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> singleFieldBuilderV3 = this.connectionDetailsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 8;
                return this;
            }

            public Builder mergeConnectionDetails(Transport.ConnectionDetails connectionDetails) {
                SingleFieldBuilderV3<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> singleFieldBuilderV3 = this.connectionDetailsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 8 && this.payload_ != Transport.ConnectionDetails.getDefaultInstance()) {
                        this.payload_ = Transport.ConnectionDetails.newBuilder((Transport.ConnectionDetails) this.payload_).mergeFrom(connectionDetails).buildPartial();
                    } else {
                        this.payload_ = connectionDetails;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 8) {
                    singleFieldBuilderV3.mergeFrom(connectionDetails);
                } else {
                    singleFieldBuilderV3.setMessage(connectionDetails);
                }
                this.payloadCase_ = 8;
                return this;
            }

            public Builder clearConnectionDetails() {
                SingleFieldBuilderV3<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> singleFieldBuilderV3 = this.connectionDetailsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 8) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 8) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Transport.ConnectionDetails.Builder getConnectionDetailsBuilder() {
                return (Transport.ConnectionDetails.Builder) getConnectionDetailsFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Transport.ConnectionDetailsOrBuilder getConnectionDetailsOrBuilder() {
                SingleFieldBuilderV3<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 8 && (singleFieldBuilderV3 = this.connectionDetailsBuilder_) != null) {
                    return (Transport.ConnectionDetailsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 8) {
                    return (Transport.ConnectionDetails) this.payload_;
                }
                return Transport.ConnectionDetails.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> getConnectionDetailsFieldBuilder() {
                if (this.connectionDetailsBuilder_ == null) {
                    if (this.payloadCase_ != 8) {
                        this.payload_ = Transport.ConnectionDetails.getDefaultInstance();
                    }
                    this.connectionDetailsBuilder_ = new SingleFieldBuilderV3<>((Transport.ConnectionDetails) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 8;
                onChanged();
                return this.connectionDetailsBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasCentralInformation() {
                return this.payloadCase_ == 13;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Central.CentralInformation getCentralInformation() {
                SingleFieldBuilderV3<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> singleFieldBuilderV3 = this.centralInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 13) {
                        return (Central.CentralInformation) this.payload_;
                    }
                    return Central.CentralInformation.getDefaultInstance();
                }
                if (this.payloadCase_ == 13) {
                    return (Central.CentralInformation) singleFieldBuilderV3.getMessage();
                }
                return Central.CentralInformation.getDefaultInstance();
            }

            public Builder setCentralInformation(Central.CentralInformation centralInformation) {
                SingleFieldBuilderV3<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> singleFieldBuilderV3 = this.centralInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    centralInformation.getClass();
                    this.payload_ = centralInformation;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(centralInformation);
                }
                this.payloadCase_ = 13;
                return this;
            }

            public Builder setCentralInformation(Central.CentralInformation.Builder builder) {
                SingleFieldBuilderV3<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> singleFieldBuilderV3 = this.centralInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 13;
                return this;
            }

            public Builder mergeCentralInformation(Central.CentralInformation centralInformation) {
                SingleFieldBuilderV3<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> singleFieldBuilderV3 = this.centralInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 13 && this.payload_ != Central.CentralInformation.getDefaultInstance()) {
                        this.payload_ = Central.CentralInformation.newBuilder((Central.CentralInformation) this.payload_).mergeFrom(centralInformation).buildPartial();
                    } else {
                        this.payload_ = centralInformation;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 13) {
                    singleFieldBuilderV3.mergeFrom(centralInformation);
                } else {
                    singleFieldBuilderV3.setMessage(centralInformation);
                }
                this.payloadCase_ = 13;
                return this;
            }

            public Builder clearCentralInformation() {
                SingleFieldBuilderV3<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> singleFieldBuilderV3 = this.centralInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 13) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 13) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Central.CentralInformation.Builder getCentralInformationBuilder() {
                return (Central.CentralInformation.Builder) getCentralInformationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Central.CentralInformationOrBuilder getCentralInformationOrBuilder() {
                SingleFieldBuilderV3<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 13 && (singleFieldBuilderV3 = this.centralInformationBuilder_) != null) {
                    return (Central.CentralInformationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 13) {
                    return (Central.CentralInformation) this.payload_;
                }
                return Central.CentralInformation.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> getCentralInformationFieldBuilder() {
                if (this.centralInformationBuilder_ == null) {
                    if (this.payloadCase_ != 13) {
                        this.payload_ = Central.CentralInformation.getDefaultInstance();
                    }
                    this.centralInformationBuilder_ = new SingleFieldBuilderV3<>((Central.CentralInformation) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 13;
                onChanged();
                return this.centralInformationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasDeviceInformation() {
                return this.payloadCase_ == 3;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceInformation getDeviceInformation() {
                SingleFieldBuilderV3<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 3) {
                        return (Device.DeviceInformation) this.payload_;
                    }
                    return Device.DeviceInformation.getDefaultInstance();
                }
                if (this.payloadCase_ == 3) {
                    return (Device.DeviceInformation) singleFieldBuilderV3.getMessage();
                }
                return Device.DeviceInformation.getDefaultInstance();
            }

            public Builder setDeviceInformation(Device.DeviceInformation deviceInformation) {
                SingleFieldBuilderV3<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deviceInformation.getClass();
                    this.payload_ = deviceInformation;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(deviceInformation);
                }
                this.payloadCase_ = 3;
                return this;
            }

            public Builder setDeviceInformation(Device.DeviceInformation.Builder builder) {
                SingleFieldBuilderV3<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 3;
                return this;
            }

            public Builder mergeDeviceInformation(Device.DeviceInformation deviceInformation) {
                SingleFieldBuilderV3<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 3 && this.payload_ != Device.DeviceInformation.getDefaultInstance()) {
                        this.payload_ = Device.DeviceInformation.newBuilder((Device.DeviceInformation) this.payload_).mergeFrom(deviceInformation).buildPartial();
                    } else {
                        this.payload_ = deviceInformation;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 3) {
                    singleFieldBuilderV3.mergeFrom(deviceInformation);
                } else {
                    singleFieldBuilderV3.setMessage(deviceInformation);
                }
                this.payloadCase_ = 3;
                return this;
            }

            public Builder clearDeviceInformation() {
                SingleFieldBuilderV3<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 3) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 3) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.DeviceInformation.Builder getDeviceInformationBuilder() {
                return (Device.DeviceInformation.Builder) getDeviceInformationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceInformationOrBuilder getDeviceInformationOrBuilder() {
                SingleFieldBuilderV3<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 3 && (singleFieldBuilderV3 = this.deviceInformationBuilder_) != null) {
                    return (Device.DeviceInformationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 3) {
                    return (Device.DeviceInformation) this.payload_;
                }
                return Device.DeviceInformation.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> getDeviceInformationFieldBuilder() {
                if (this.deviceInformationBuilder_ == null) {
                    if (this.payloadCase_ != 3) {
                        this.payload_ = Device.DeviceInformation.getDefaultInstance();
                    }
                    this.deviceInformationBuilder_ = new SingleFieldBuilderV3<>((Device.DeviceInformation) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 3;
                onChanged();
                return this.deviceInformationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasDeviceConfiguration() {
                return this.payloadCase_ == 10;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceConfiguration getDeviceConfiguration() {
                SingleFieldBuilderV3<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 10) {
                        return (Device.DeviceConfiguration) this.payload_;
                    }
                    return Device.DeviceConfiguration.getDefaultInstance();
                }
                if (this.payloadCase_ == 10) {
                    return (Device.DeviceConfiguration) singleFieldBuilderV3.getMessage();
                }
                return Device.DeviceConfiguration.getDefaultInstance();
            }

            public Builder setDeviceConfiguration(Device.DeviceConfiguration deviceConfiguration) {
                SingleFieldBuilderV3<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deviceConfiguration.getClass();
                    this.payload_ = deviceConfiguration;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(deviceConfiguration);
                }
                this.payloadCase_ = 10;
                return this;
            }

            public Builder setDeviceConfiguration(Device.DeviceConfiguration.Builder builder) {
                SingleFieldBuilderV3<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 10;
                return this;
            }

            public Builder mergeDeviceConfiguration(Device.DeviceConfiguration deviceConfiguration) {
                SingleFieldBuilderV3<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 10 && this.payload_ != Device.DeviceConfiguration.getDefaultInstance()) {
                        this.payload_ = Device.DeviceConfiguration.newBuilder((Device.DeviceConfiguration) this.payload_).mergeFrom(deviceConfiguration).buildPartial();
                    } else {
                        this.payload_ = deviceConfiguration;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 10) {
                    singleFieldBuilderV3.mergeFrom(deviceConfiguration);
                } else {
                    singleFieldBuilderV3.setMessage(deviceConfiguration);
                }
                this.payloadCase_ = 10;
                return this;
            }

            public Builder clearDeviceConfiguration() {
                SingleFieldBuilderV3<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 10) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 10) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.DeviceConfiguration.Builder getDeviceConfigurationBuilder() {
                return (Device.DeviceConfiguration.Builder) getDeviceConfigurationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder() {
                SingleFieldBuilderV3<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 10 && (singleFieldBuilderV3 = this.deviceConfigurationBuilder_) != null) {
                    return (Device.DeviceConfigurationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 10) {
                    return (Device.DeviceConfiguration) this.payload_;
                }
                return Device.DeviceConfiguration.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> getDeviceConfigurationFieldBuilder() {
                if (this.deviceConfigurationBuilder_ == null) {
                    if (this.payloadCase_ != 10) {
                        this.payload_ = Device.DeviceConfiguration.getDefaultInstance();
                    }
                    this.deviceConfigurationBuilder_ = new SingleFieldBuilderV3<>((Device.DeviceConfiguration) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 10;
                onChanged();
                return this.deviceConfigurationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasDeviceFeatures() {
                return this.payloadCase_ == 28;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceFeatures getDeviceFeatures() {
                SingleFieldBuilderV3<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> singleFieldBuilderV3 = this.deviceFeaturesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 28) {
                        return (Device.DeviceFeatures) this.payload_;
                    }
                    return Device.DeviceFeatures.getDefaultInstance();
                }
                if (this.payloadCase_ == 28) {
                    return (Device.DeviceFeatures) singleFieldBuilderV3.getMessage();
                }
                return Device.DeviceFeatures.getDefaultInstance();
            }

            public Builder setDeviceFeatures(Device.DeviceFeatures deviceFeatures) {
                SingleFieldBuilderV3<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> singleFieldBuilderV3 = this.deviceFeaturesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deviceFeatures.getClass();
                    this.payload_ = deviceFeatures;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(deviceFeatures);
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder setDeviceFeatures(Device.DeviceFeatures.Builder builder) {
                SingleFieldBuilderV3<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> singleFieldBuilderV3 = this.deviceFeaturesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder mergeDeviceFeatures(Device.DeviceFeatures deviceFeatures) {
                SingleFieldBuilderV3<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> singleFieldBuilderV3 = this.deviceFeaturesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 28 && this.payload_ != Device.DeviceFeatures.getDefaultInstance()) {
                        this.payload_ = Device.DeviceFeatures.newBuilder((Device.DeviceFeatures) this.payload_).mergeFrom(deviceFeatures).buildPartial();
                    } else {
                        this.payload_ = deviceFeatures;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 28) {
                    singleFieldBuilderV3.mergeFrom(deviceFeatures);
                } else {
                    singleFieldBuilderV3.setMessage(deviceFeatures);
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder clearDeviceFeatures() {
                SingleFieldBuilderV3<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> singleFieldBuilderV3 = this.deviceFeaturesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 28) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 28) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.DeviceFeatures.Builder getDeviceFeaturesBuilder() {
                return (Device.DeviceFeatures.Builder) getDeviceFeaturesFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceFeaturesOrBuilder getDeviceFeaturesOrBuilder() {
                SingleFieldBuilderV3<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 28 && (singleFieldBuilderV3 = this.deviceFeaturesBuilder_) != null) {
                    return (Device.DeviceFeaturesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 28) {
                    return (Device.DeviceFeatures) this.payload_;
                }
                return Device.DeviceFeatures.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> getDeviceFeaturesFieldBuilder() {
                if (this.deviceFeaturesBuilder_ == null) {
                    if (this.payloadCase_ != 28) {
                        this.payload_ = Device.DeviceFeatures.getDefaultInstance();
                    }
                    this.deviceFeaturesBuilder_ = new SingleFieldBuilderV3<>((Device.DeviceFeatures) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 28;
                onChanged();
                return this.deviceFeaturesBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasFirmwareComponent() {
                return this.payloadCase_ == 2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareComponent getFirmwareComponent() {
                SingleFieldBuilderV3<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> singleFieldBuilderV3 = this.firmwareComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 2) {
                        return (Firmware.FirmwareComponent) this.payload_;
                    }
                    return Firmware.FirmwareComponent.getDefaultInstance();
                }
                if (this.payloadCase_ == 2) {
                    return (Firmware.FirmwareComponent) singleFieldBuilderV3.getMessage();
                }
                return Firmware.FirmwareComponent.getDefaultInstance();
            }

            public Builder setFirmwareComponent(Firmware.FirmwareComponent firmwareComponent) {
                SingleFieldBuilderV3<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> singleFieldBuilderV3 = this.firmwareComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    firmwareComponent.getClass();
                    this.payload_ = firmwareComponent;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(firmwareComponent);
                }
                this.payloadCase_ = 2;
                return this;
            }

            public Builder setFirmwareComponent(Firmware.FirmwareComponent.Builder builder) {
                SingleFieldBuilderV3<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> singleFieldBuilderV3 = this.firmwareComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 2;
                return this;
            }

            public Builder mergeFirmwareComponent(Firmware.FirmwareComponent firmwareComponent) {
                SingleFieldBuilderV3<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> singleFieldBuilderV3 = this.firmwareComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 2 && this.payload_ != Firmware.FirmwareComponent.getDefaultInstance()) {
                        this.payload_ = Firmware.FirmwareComponent.newBuilder((Firmware.FirmwareComponent) this.payload_).mergeFrom(firmwareComponent).buildPartial();
                    } else {
                        this.payload_ = firmwareComponent;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 2) {
                    singleFieldBuilderV3.mergeFrom(firmwareComponent);
                } else {
                    singleFieldBuilderV3.setMessage(firmwareComponent);
                }
                this.payloadCase_ = 2;
                return this;
            }

            public Builder clearFirmwareComponent() {
                SingleFieldBuilderV3<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> singleFieldBuilderV3 = this.firmwareComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 2) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 2) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Firmware.FirmwareComponent.Builder getFirmwareComponentBuilder() {
                return (Firmware.FirmwareComponent.Builder) getFirmwareComponentFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareComponentOrBuilder getFirmwareComponentOrBuilder() {
                SingleFieldBuilderV3<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 2 && (singleFieldBuilderV3 = this.firmwareComponentBuilder_) != null) {
                    return (Firmware.FirmwareComponentOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 2) {
                    return (Firmware.FirmwareComponent) this.payload_;
                }
                return Firmware.FirmwareComponent.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> getFirmwareComponentFieldBuilder() {
                if (this.firmwareComponentBuilder_ == null) {
                    if (this.payloadCase_ != 2) {
                        this.payload_ = Firmware.FirmwareComponent.getDefaultInstance();
                    }
                    this.firmwareComponentBuilder_ = new SingleFieldBuilderV3<>((Firmware.FirmwareComponent) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 2;
                onChanged();
                return this.firmwareComponentBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasFirmwareInformation() {
                return this.payloadCase_ == 5;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareInformation getFirmwareInformation() {
                SingleFieldBuilderV3<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 5) {
                        return (Firmware.FirmwareInformation) this.payload_;
                    }
                    return Firmware.FirmwareInformation.getDefaultInstance();
                }
                if (this.payloadCase_ == 5) {
                    return (Firmware.FirmwareInformation) singleFieldBuilderV3.getMessage();
                }
                return Firmware.FirmwareInformation.getDefaultInstance();
            }

            public Builder setFirmwareInformation(Firmware.FirmwareInformation firmwareInformation) {
                SingleFieldBuilderV3<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    firmwareInformation.getClass();
                    this.payload_ = firmwareInformation;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(firmwareInformation);
                }
                this.payloadCase_ = 5;
                return this;
            }

            public Builder setFirmwareInformation(Firmware.FirmwareInformation.Builder builder) {
                SingleFieldBuilderV3<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 5;
                return this;
            }

            public Builder mergeFirmwareInformation(Firmware.FirmwareInformation firmwareInformation) {
                SingleFieldBuilderV3<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 5 && this.payload_ != Firmware.FirmwareInformation.getDefaultInstance()) {
                        this.payload_ = Firmware.FirmwareInformation.newBuilder((Firmware.FirmwareInformation) this.payload_).mergeFrom(firmwareInformation).buildPartial();
                    } else {
                        this.payload_ = firmwareInformation;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 5) {
                    singleFieldBuilderV3.mergeFrom(firmwareInformation);
                } else {
                    singleFieldBuilderV3.setMessage(firmwareInformation);
                }
                this.payloadCase_ = 5;
                return this;
            }

            public Builder clearFirmwareInformation() {
                SingleFieldBuilderV3<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 5) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 5) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Firmware.FirmwareInformation.Builder getFirmwareInformationBuilder() {
                return (Firmware.FirmwareInformation.Builder) getFirmwareInformationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
                SingleFieldBuilderV3<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 5 && (singleFieldBuilderV3 = this.firmwareInformationBuilder_) != null) {
                    return (Firmware.FirmwareInformationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 5) {
                    return (Firmware.FirmwareInformation) this.payload_;
                }
                return Firmware.FirmwareInformation.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> getFirmwareInformationFieldBuilder() {
                if (this.firmwareInformationBuilder_ == null) {
                    if (this.payloadCase_ != 5) {
                        this.payload_ = Firmware.FirmwareInformation.getDefaultInstance();
                    }
                    this.firmwareInformationBuilder_ = new SingleFieldBuilderV3<>((Firmware.FirmwareInformation) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 5;
                onChanged();
                return this.firmwareInformationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasFirmwareUpdatePreferences() {
                return this.payloadCase_ == 6;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareUpdatePreferences getFirmwareUpdatePreferences() {
                SingleFieldBuilderV3<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3 = this.firmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 6) {
                        return (Firmware.FirmwareUpdatePreferences) this.payload_;
                    }
                    return Firmware.FirmwareUpdatePreferences.getDefaultInstance();
                }
                if (this.payloadCase_ == 6) {
                    return (Firmware.FirmwareUpdatePreferences) singleFieldBuilderV3.getMessage();
                }
                return Firmware.FirmwareUpdatePreferences.getDefaultInstance();
            }

            public Builder setFirmwareUpdatePreferences(Firmware.FirmwareUpdatePreferences firmwareUpdatePreferences) {
                SingleFieldBuilderV3<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3 = this.firmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    firmwareUpdatePreferences.getClass();
                    this.payload_ = firmwareUpdatePreferences;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(firmwareUpdatePreferences);
                }
                this.payloadCase_ = 6;
                return this;
            }

            public Builder setFirmwareUpdatePreferences(Firmware.FirmwareUpdatePreferences.Builder builder) {
                SingleFieldBuilderV3<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3 = this.firmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 6;
                return this;
            }

            public Builder mergeFirmwareUpdatePreferences(Firmware.FirmwareUpdatePreferences firmwareUpdatePreferences) {
                SingleFieldBuilderV3<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3 = this.firmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 6 && this.payload_ != Firmware.FirmwareUpdatePreferences.getDefaultInstance()) {
                        this.payload_ = Firmware.FirmwareUpdatePreferences.newBuilder((Firmware.FirmwareUpdatePreferences) this.payload_).mergeFrom(firmwareUpdatePreferences).buildPartial();
                    } else {
                        this.payload_ = firmwareUpdatePreferences;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 6) {
                    singleFieldBuilderV3.mergeFrom(firmwareUpdatePreferences);
                } else {
                    singleFieldBuilderV3.setMessage(firmwareUpdatePreferences);
                }
                this.payloadCase_ = 6;
                return this;
            }

            public Builder clearFirmwareUpdatePreferences() {
                SingleFieldBuilderV3<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3 = this.firmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 6) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 6) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Firmware.FirmwareUpdatePreferences.Builder getFirmwareUpdatePreferencesBuilder() {
                return (Firmware.FirmwareUpdatePreferences.Builder) getFirmwareUpdatePreferencesFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareUpdatePreferencesOrBuilder getFirmwareUpdatePreferencesOrBuilder() {
                SingleFieldBuilderV3<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 6 && (singleFieldBuilderV3 = this.firmwareUpdatePreferencesBuilder_) != null) {
                    return (Firmware.FirmwareUpdatePreferencesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 6) {
                    return (Firmware.FirmwareUpdatePreferences) this.payload_;
                }
                return Firmware.FirmwareUpdatePreferences.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> getFirmwareUpdatePreferencesFieldBuilder() {
                if (this.firmwareUpdatePreferencesBuilder_ == null) {
                    if (this.payloadCase_ != 6) {
                        this.payload_ = Firmware.FirmwareUpdatePreferences.getDefaultInstance();
                    }
                    this.firmwareUpdatePreferencesBuilder_ = new SingleFieldBuilderV3<>((Firmware.FirmwareUpdatePreferences) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 6;
                onChanged();
                return this.firmwareUpdatePreferencesBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasState() {
                return this.payloadCase_ == 7;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public StateOuterClass.State getState() {
                SingleFieldBuilderV3<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> singleFieldBuilderV3 = this.stateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 7) {
                        return (StateOuterClass.State) this.payload_;
                    }
                    return StateOuterClass.State.getDefaultInstance();
                }
                if (this.payloadCase_ == 7) {
                    return (StateOuterClass.State) singleFieldBuilderV3.getMessage();
                }
                return StateOuterClass.State.getDefaultInstance();
            }

            public Builder setState(StateOuterClass.State state) {
                SingleFieldBuilderV3<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> singleFieldBuilderV3 = this.stateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    state.getClass();
                    this.payload_ = state;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(state);
                }
                this.payloadCase_ = 7;
                return this;
            }

            public Builder setState(StateOuterClass.State.Builder builder) {
                SingleFieldBuilderV3<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> singleFieldBuilderV3 = this.stateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 7;
                return this;
            }

            public Builder mergeState(StateOuterClass.State state) {
                SingleFieldBuilderV3<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> singleFieldBuilderV3 = this.stateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 7 && this.payload_ != StateOuterClass.State.getDefaultInstance()) {
                        this.payload_ = StateOuterClass.State.newBuilder((StateOuterClass.State) this.payload_).mergeFrom(state).buildPartial();
                    } else {
                        this.payload_ = state;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 7) {
                    singleFieldBuilderV3.mergeFrom(state);
                } else {
                    singleFieldBuilderV3.setMessage(state);
                }
                this.payloadCase_ = 7;
                return this;
            }

            public Builder clearState() {
                SingleFieldBuilderV3<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> singleFieldBuilderV3 = this.stateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 7) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 7) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public StateOuterClass.State.Builder getStateBuilder() {
                return (StateOuterClass.State.Builder) getStateFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public StateOuterClass.StateOrBuilder getStateOrBuilder() {
                SingleFieldBuilderV3<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 7 && (singleFieldBuilderV3 = this.stateBuilder_) != null) {
                    return (StateOuterClass.StateOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 7) {
                    return (StateOuterClass.State) this.payload_;
                }
                return StateOuterClass.State.getDefaultInstance();
            }

            private SingleFieldBuilderV3<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> getStateFieldBuilder() {
                if (this.stateBuilder_ == null) {
                    if (this.payloadCase_ != 7) {
                        this.payload_ = StateOuterClass.State.getDefaultInstance();
                    }
                    this.stateBuilder_ = new SingleFieldBuilderV3<>((StateOuterClass.State) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 7;
                onChanged();
                return this.stateBuilder_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
            }
        }

        public static Response getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Response> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Response> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public Response getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class ControlEnvelope extends GeneratedMessageV3 implements ControlEnvelopeOrBuilder {
        public static final int APPLY_FIRMWARE_FIELD_NUMBER = 95;
        public static final int BULK_DATA_MANIFEST_ENTRY_FIELD_NUMBER = 181;
        public static final int BULK_DATA_TRANSFER_COMPLETE_FIELD_NUMBER = 184;
        public static final int BULK_DATA_TRANSFER_START_FIELD_NUMBER = 183;
        public static final int COMMAND_FIELD_NUMBER = 1;
        public static final int COMPLETE_SETUP_FIELD_NUMBER = 24;
        public static final int GET_BULK_DATA_MANIFEST_FIELD_NUMBER = 180;
        public static final int GET_CACHED_COMPONENT_FIELD_NUMBER = 92;
        public static final int GET_CENTRAL_INFORMATION_FIELD_NUMBER = 103;
        public static final int GET_CURRENT_USER_FIELD_NUMBER = 54;
        public static final int GET_DEVICE_CONFIGURATION_FIELD_NUMBER = 21;
        public static final int GET_DEVICE_FEATURES_FIELD_NUMBER = 28;
        public static final int GET_DEVICE_INFORMATION_FIELD_NUMBER = 20;
        public static final int GET_FIRMWARE_INFORMATION_FIELD_NUMBER = 90;
        public static final int GET_FIRMWARE_UPDATE_PREFERENCES_FIELD_NUMBER = 91;
        public static final int GET_LOCALES_FIELD_NUMBER = 57;
        public static final int GET_STATE_FIELD_NUMBER = 100;
        public static final int GET_USERS_FIELD_NUMBER = 52;
        public static final int KEEP_ALIVE_FIELD_NUMBER = 55;
        public static final int LAUNCH_APP_FIELD_NUMBER = 59;
        public static final int NOTIFY_BULK_DATA_AVAILABLE_FIELD_NUMBER = 186;
        public static final int NOTIFY_DEVICE_CONFIGURATION_FIELD_NUMBER = 25;
        public static final int NOTIFY_DEVICE_INFORMATION_FIELD_NUMBER = 27;
        public static final int OVERRIDE_ASSISTANT_FIELD_NUMBER = 22;
        public static final int PUSH_METRICS_FIELD_NUMBER = 120;
        public static final int REMOVE_DEVICE_FIELD_NUMBER = 56;
        public static final int REQUEST_BULK_DATA_TRANSFER_FIELD_NUMBER = 182;
        public static final int RESET_CACHED_COMPONENT_FIELD_NUMBER = 93;
        public static final int RESET_CONNECTION_FIELD_NUMBER = 51;
        public static final int RESPONSE_FIELD_NUMBER = 9;
        public static final int SET_LOCALE_FIELD_NUMBER = 58;
        public static final int SET_STATE_FIELD_NUMBER = 101;
        public static final int START_SETUP_FIELD_NUMBER = 23;
        public static final int STOP_BULK_DATA_TRANSFER_FIELD_NUMBER = 185;
        public static final int SWITCH_CURRENT_USER_FIELD_NUMBER = 53;
        public static final int SWITCH_TRANSPORT_FIELD_NUMBER = 31;
        public static final int SYNCHRONIZE_SETTINGS_FIELD_NUMBER = 50;
        public static final int SYNCHRONIZE_STATE_FIELD_NUMBER = 102;
        public static final int UPDATE_COMPONENT_SEGMENT_FIELD_NUMBER = 94;
        public static final int UPDATE_DEVICE_INFORMATION_FIELD_NUMBER = 26;
        public static final int UPDATE_METRICS_MAP_FIELD_NUMBER = 121;
        public static final int UPGRADE_TRANSPORT_FIELD_NUMBER = 30;
        private static final long serialVersionUID = 0;
        private int command_;
        private byte memoizedIsInitialized;
        private int payloadCase_;
        private Object payload_;
        private static final ControlEnvelope DEFAULT_INSTANCE = new ControlEnvelope();
        private static final Parser<ControlEnvelope> PARSER = new AbstractParser<ControlEnvelope>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelope.1
            @Override // com.google.protobuf.Parser
            public ControlEnvelope parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = ControlEnvelope.newBuilder();
                try {
                    builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                }
            }
        };

        /* synthetic */ ControlEnvelope(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
            this(builder);
        }

        private ControlEnvelope(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.payloadCase_ = 0;
            this.command_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private ControlEnvelope() {
            this.payloadCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.command_ = 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ControlEnvelope();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_fieldAccessorTable.ensureFieldAccessorsInitialized(ControlEnvelope.class, Builder.class);
        }

        public enum PayloadCase implements Internal.EnumLite {
            RESPONSE(9),
            RESET_CONNECTION(51),
            SYNCHRONIZE_SETTINGS(50),
            KEEP_ALIVE(55),
            REMOVE_DEVICE(56),
            GET_USERS(52),
            GET_CURRENT_USER(54),
            SWITCH_CURRENT_USER(53),
            GET_LOCALES(57),
            SET_LOCALE(58),
            LAUNCH_APP(59),
            UPGRADE_TRANSPORT(30),
            SWITCH_TRANSPORT(31),
            GET_CENTRAL_INFORMATION(103),
            GET_DEVICE_INFORMATION(20),
            GET_DEVICE_CONFIGURATION(21),
            OVERRIDE_ASSISTANT(22),
            START_SETUP(23),
            COMPLETE_SETUP(24),
            NOTIFY_DEVICE_CONFIGURATION(25),
            UPDATE_DEVICE_INFORMATION(26),
            NOTIFY_DEVICE_INFORMATION(27),
            GET_DEVICE_FEATURES(28),
            GET_FIRMWARE_INFORMATION(90),
            GET_CACHED_COMPONENT(92),
            RESET_CACHED_COMPONENT(93),
            UPDATE_COMPONENT_SEGMENT(94),
            APPLY_FIRMWARE(95),
            GET_FIRMWARE_UPDATE_PREFERENCES(91),
            PUSH_METRICS(120),
            UPDATE_METRICS_MAP(121),
            GET_STATE(100),
            SET_STATE(101),
            SYNCHRONIZE_STATE(102),
            GET_BULK_DATA_MANIFEST(180),
            BULK_DATA_MANIFEST_ENTRY(181),
            REQUEST_BULK_DATA_TRANSFER(182),
            BULK_DATA_TRANSFER_START(183),
            BULK_DATA_TRANSFER_COMPLETE(184),
            STOP_BULK_DATA_TRANSFER(185),
            NOTIFY_BULK_DATA_AVAILABLE(186),
            PAYLOAD_NOT_SET(0);

            private final int value;

            PayloadCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static PayloadCase valueOf(int i) {
                return forNumber(i);
            }

            public static PayloadCase forNumber(int i) {
                if (i == 0) {
                    return PAYLOAD_NOT_SET;
                }
                if (i == 9) {
                    return RESPONSE;
                }
                if (i == 30) {
                    return UPGRADE_TRANSPORT;
                }
                if (i == 31) {
                    return SWITCH_TRANSPORT;
                }
                if (i == 120) {
                    return PUSH_METRICS;
                }
                if (i != 121) {
                    switch (i) {
                        case 20:
                            return GET_DEVICE_INFORMATION;
                        case 21:
                            return GET_DEVICE_CONFIGURATION;
                        case 22:
                            return OVERRIDE_ASSISTANT;
                        case 23:
                            return START_SETUP;
                        case 24:
                            return COMPLETE_SETUP;
                        case 25:
                            return NOTIFY_DEVICE_CONFIGURATION;
                        case 26:
                            return UPDATE_DEVICE_INFORMATION;
                        case 27:
                            return NOTIFY_DEVICE_INFORMATION;
                        case 28:
                            return GET_DEVICE_FEATURES;
                        default:
                            switch (i) {
                                case 50:
                                    return SYNCHRONIZE_SETTINGS;
                                case 51:
                                    return RESET_CONNECTION;
                                case 52:
                                    return GET_USERS;
                                case 53:
                                    return SWITCH_CURRENT_USER;
                                case 54:
                                    return GET_CURRENT_USER;
                                case 55:
                                    return KEEP_ALIVE;
                                case 56:
                                    return REMOVE_DEVICE;
                                case 57:
                                    return GET_LOCALES;
                                case 58:
                                    return SET_LOCALE;
                                case 59:
                                    return LAUNCH_APP;
                                default:
                                    switch (i) {
                                        case 90:
                                            return GET_FIRMWARE_INFORMATION;
                                        case 91:
                                            return GET_FIRMWARE_UPDATE_PREFERENCES;
                                        case 92:
                                            return GET_CACHED_COMPONENT;
                                        case 93:
                                            return RESET_CACHED_COMPONENT;
                                        case 94:
                                            return UPDATE_COMPONENT_SEGMENT;
                                        case 95:
                                            return APPLY_FIRMWARE;
                                        default:
                                            switch (i) {
                                                case 100:
                                                    return GET_STATE;
                                                case 101:
                                                    return SET_STATE;
                                                case 102:
                                                    return SYNCHRONIZE_STATE;
                                                case 103:
                                                    return GET_CENTRAL_INFORMATION;
                                                default:
                                                    switch (i) {
                                                        case 180:
                                                            return GET_BULK_DATA_MANIFEST;
                                                        case 181:
                                                            return BULK_DATA_MANIFEST_ENTRY;
                                                        case 182:
                                                            return REQUEST_BULK_DATA_TRANSFER;
                                                        case 183:
                                                            return BULK_DATA_TRANSFER_START;
                                                        case 184:
                                                            return BULK_DATA_TRANSFER_COMPLETE;
                                                        case 185:
                                                            return STOP_BULK_DATA_TRANSFER;
                                                        case 186:
                                                            return NOTIFY_BULK_DATA_AVAILABLE;
                                                        default:
                                                            return null;
                                                    }
                                            }
                                    }
                            }
                    }
                }
                return UPDATE_METRICS_MAP;
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public int getNumber() {
                return this.value;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public PayloadCase getPayloadCase() {
            return PayloadCase.forNumber(this.payloadCase_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public int getCommandValue() {
            return this.command_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Command getCommand() {
            Command commandForNumber = Command.forNumber(this.command_);
            return commandForNumber == null ? Command.UNRECOGNIZED : commandForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasResponse() {
            return this.payloadCase_ == 9;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Response getResponse() {
            if (this.payloadCase_ == 9) {
                return (Response) this.payload_;
            }
            return Response.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public ResponseOrBuilder getResponseOrBuilder() {
            if (this.payloadCase_ == 9) {
                return (Response) this.payload_;
            }
            return Response.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasResetConnection() {
            return this.payloadCase_ == 51;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.ResetConnection getResetConnection() {
            if (this.payloadCase_ == 51) {
                return (System.ResetConnection) this.payload_;
            }
            return System.ResetConnection.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.ResetConnectionOrBuilder getResetConnectionOrBuilder() {
            if (this.payloadCase_ == 51) {
                return (System.ResetConnection) this.payload_;
            }
            return System.ResetConnection.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSynchronizeSettings() {
            return this.payloadCase_ == 50;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SynchronizeSettings getSynchronizeSettings() {
            if (this.payloadCase_ == 50) {
                return (System.SynchronizeSettings) this.payload_;
            }
            return System.SynchronizeSettings.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SynchronizeSettingsOrBuilder getSynchronizeSettingsOrBuilder() {
            if (this.payloadCase_ == 50) {
                return (System.SynchronizeSettings) this.payload_;
            }
            return System.SynchronizeSettings.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasKeepAlive() {
            return this.payloadCase_ == 55;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.KeepAlive getKeepAlive() {
            if (this.payloadCase_ == 55) {
                return (System.KeepAlive) this.payload_;
            }
            return System.KeepAlive.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.KeepAliveOrBuilder getKeepAliveOrBuilder() {
            if (this.payloadCase_ == 55) {
                return (System.KeepAlive) this.payload_;
            }
            return System.KeepAlive.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasRemoveDevice() {
            return this.payloadCase_ == 56;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.RemoveDevice getRemoveDevice() {
            if (this.payloadCase_ == 56) {
                return (System.RemoveDevice) this.payload_;
            }
            return System.RemoveDevice.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.RemoveDeviceOrBuilder getRemoveDeviceOrBuilder() {
            if (this.payloadCase_ == 56) {
                return (System.RemoveDevice) this.payload_;
            }
            return System.RemoveDevice.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetUsers() {
            return this.payloadCase_ == 52;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetUsers getGetUsers() {
            if (this.payloadCase_ == 52) {
                return (System.GetUsers) this.payload_;
            }
            return System.GetUsers.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetUsersOrBuilder getGetUsersOrBuilder() {
            if (this.payloadCase_ == 52) {
                return (System.GetUsers) this.payload_;
            }
            return System.GetUsers.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetCurrentUser() {
            return this.payloadCase_ == 54;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetCurrentUser getGetCurrentUser() {
            if (this.payloadCase_ == 54) {
                return (System.GetCurrentUser) this.payload_;
            }
            return System.GetCurrentUser.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetCurrentUserOrBuilder getGetCurrentUserOrBuilder() {
            if (this.payloadCase_ == 54) {
                return (System.GetCurrentUser) this.payload_;
            }
            return System.GetCurrentUser.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSwitchCurrentUser() {
            return this.payloadCase_ == 53;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SwitchCurrentUser getSwitchCurrentUser() {
            if (this.payloadCase_ == 53) {
                return (System.SwitchCurrentUser) this.payload_;
            }
            return System.SwitchCurrentUser.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SwitchCurrentUserOrBuilder getSwitchCurrentUserOrBuilder() {
            if (this.payloadCase_ == 53) {
                return (System.SwitchCurrentUser) this.payload_;
            }
            return System.SwitchCurrentUser.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetLocales() {
            return this.payloadCase_ == 57;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetLocales getGetLocales() {
            if (this.payloadCase_ == 57) {
                return (System.GetLocales) this.payload_;
            }
            return System.GetLocales.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetLocalesOrBuilder getGetLocalesOrBuilder() {
            if (this.payloadCase_ == 57) {
                return (System.GetLocales) this.payload_;
            }
            return System.GetLocales.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSetLocale() {
            return this.payloadCase_ == 58;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SetLocale getSetLocale() {
            if (this.payloadCase_ == 58) {
                return (System.SetLocale) this.payload_;
            }
            return System.SetLocale.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SetLocaleOrBuilder getSetLocaleOrBuilder() {
            if (this.payloadCase_ == 58) {
                return (System.SetLocale) this.payload_;
            }
            return System.SetLocale.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasLaunchApp() {
            return this.payloadCase_ == 59;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.LaunchApp getLaunchApp() {
            if (this.payloadCase_ == 59) {
                return (System.LaunchApp) this.payload_;
            }
            return System.LaunchApp.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.LaunchAppOrBuilder getLaunchAppOrBuilder() {
            if (this.payloadCase_ == 59) {
                return (System.LaunchApp) this.payload_;
            }
            return System.LaunchApp.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasUpgradeTransport() {
            return this.payloadCase_ == 30;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Transport.UpgradeTransport getUpgradeTransport() {
            if (this.payloadCase_ == 30) {
                return (Transport.UpgradeTransport) this.payload_;
            }
            return Transport.UpgradeTransport.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Transport.UpgradeTransportOrBuilder getUpgradeTransportOrBuilder() {
            if (this.payloadCase_ == 30) {
                return (Transport.UpgradeTransport) this.payload_;
            }
            return Transport.UpgradeTransport.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSwitchTransport() {
            return this.payloadCase_ == 31;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Transport.SwitchTransport getSwitchTransport() {
            if (this.payloadCase_ == 31) {
                return (Transport.SwitchTransport) this.payload_;
            }
            return Transport.SwitchTransport.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Transport.SwitchTransportOrBuilder getSwitchTransportOrBuilder() {
            if (this.payloadCase_ == 31) {
                return (Transport.SwitchTransport) this.payload_;
            }
            return Transport.SwitchTransport.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetCentralInformation() {
            return this.payloadCase_ == 103;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Central.GetCentralInformation getGetCentralInformation() {
            if (this.payloadCase_ == 103) {
                return (Central.GetCentralInformation) this.payload_;
            }
            return Central.GetCentralInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Central.GetCentralInformationOrBuilder getGetCentralInformationOrBuilder() {
            if (this.payloadCase_ == 103) {
                return (Central.GetCentralInformation) this.payload_;
            }
            return Central.GetCentralInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetDeviceInformation() {
            return this.payloadCase_ == 20;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceInformation getGetDeviceInformation() {
            if (this.payloadCase_ == 20) {
                return (Device.GetDeviceInformation) this.payload_;
            }
            return Device.GetDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceInformationOrBuilder getGetDeviceInformationOrBuilder() {
            if (this.payloadCase_ == 20) {
                return (Device.GetDeviceInformation) this.payload_;
            }
            return Device.GetDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetDeviceConfiguration() {
            return this.payloadCase_ == 21;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceConfiguration getGetDeviceConfiguration() {
            if (this.payloadCase_ == 21) {
                return (Device.GetDeviceConfiguration) this.payload_;
            }
            return Device.GetDeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceConfigurationOrBuilder getGetDeviceConfigurationOrBuilder() {
            if (this.payloadCase_ == 21) {
                return (Device.GetDeviceConfiguration) this.payload_;
            }
            return Device.GetDeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasOverrideAssistant() {
            return this.payloadCase_ == 22;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.OverrideAssistant getOverrideAssistant() {
            if (this.payloadCase_ == 22) {
                return (Device.OverrideAssistant) this.payload_;
            }
            return Device.OverrideAssistant.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.OverrideAssistantOrBuilder getOverrideAssistantOrBuilder() {
            if (this.payloadCase_ == 22) {
                return (Device.OverrideAssistant) this.payload_;
            }
            return Device.OverrideAssistant.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasStartSetup() {
            return this.payloadCase_ == 23;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.StartSetup getStartSetup() {
            if (this.payloadCase_ == 23) {
                return (Device.StartSetup) this.payload_;
            }
            return Device.StartSetup.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.StartSetupOrBuilder getStartSetupOrBuilder() {
            if (this.payloadCase_ == 23) {
                return (Device.StartSetup) this.payload_;
            }
            return Device.StartSetup.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasCompleteSetup() {
            return this.payloadCase_ == 24;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.CompleteSetup getCompleteSetup() {
            if (this.payloadCase_ == 24) {
                return (Device.CompleteSetup) this.payload_;
            }
            return Device.CompleteSetup.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.CompleteSetupOrBuilder getCompleteSetupOrBuilder() {
            if (this.payloadCase_ == 24) {
                return (Device.CompleteSetup) this.payload_;
            }
            return Device.CompleteSetup.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasNotifyDeviceConfiguration() {
            return this.payloadCase_ == 25;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.NotifyDeviceConfiguration getNotifyDeviceConfiguration() {
            if (this.payloadCase_ == 25) {
                return (Device.NotifyDeviceConfiguration) this.payload_;
            }
            return Device.NotifyDeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.NotifyDeviceConfigurationOrBuilder getNotifyDeviceConfigurationOrBuilder() {
            if (this.payloadCase_ == 25) {
                return (Device.NotifyDeviceConfiguration) this.payload_;
            }
            return Device.NotifyDeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasUpdateDeviceInformation() {
            return this.payloadCase_ == 26;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.UpdateDeviceInformation getUpdateDeviceInformation() {
            if (this.payloadCase_ == 26) {
                return (Device.UpdateDeviceInformation) this.payload_;
            }
            return Device.UpdateDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.UpdateDeviceInformationOrBuilder getUpdateDeviceInformationOrBuilder() {
            if (this.payloadCase_ == 26) {
                return (Device.UpdateDeviceInformation) this.payload_;
            }
            return Device.UpdateDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasNotifyDeviceInformation() {
            return this.payloadCase_ == 27;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.NotifyDeviceInformation getNotifyDeviceInformation() {
            if (this.payloadCase_ == 27) {
                return (Device.NotifyDeviceInformation) this.payload_;
            }
            return Device.NotifyDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.NotifyDeviceInformationOrBuilder getNotifyDeviceInformationOrBuilder() {
            if (this.payloadCase_ == 27) {
                return (Device.NotifyDeviceInformation) this.payload_;
            }
            return Device.NotifyDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetDeviceFeatures() {
            return this.payloadCase_ == 28;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceFeatures getGetDeviceFeatures() {
            if (this.payloadCase_ == 28) {
                return (Device.GetDeviceFeatures) this.payload_;
            }
            return Device.GetDeviceFeatures.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceFeaturesOrBuilder getGetDeviceFeaturesOrBuilder() {
            if (this.payloadCase_ == 28) {
                return (Device.GetDeviceFeatures) this.payload_;
            }
            return Device.GetDeviceFeatures.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetFirmwareInformation() {
            return this.payloadCase_ == 90;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetFirmwareInformation getGetFirmwareInformation() {
            if (this.payloadCase_ == 90) {
                return (Firmware.GetFirmwareInformation) this.payload_;
            }
            return Firmware.GetFirmwareInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetFirmwareInformationOrBuilder getGetFirmwareInformationOrBuilder() {
            if (this.payloadCase_ == 90) {
                return (Firmware.GetFirmwareInformation) this.payload_;
            }
            return Firmware.GetFirmwareInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetCachedComponent() {
            return this.payloadCase_ == 92;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetCachedComponent getGetCachedComponent() {
            if (this.payloadCase_ == 92) {
                return (Firmware.GetCachedComponent) this.payload_;
            }
            return Firmware.GetCachedComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetCachedComponentOrBuilder getGetCachedComponentOrBuilder() {
            if (this.payloadCase_ == 92) {
                return (Firmware.GetCachedComponent) this.payload_;
            }
            return Firmware.GetCachedComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasResetCachedComponent() {
            return this.payloadCase_ == 93;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.ResetCachedComponent getResetCachedComponent() {
            if (this.payloadCase_ == 93) {
                return (Firmware.ResetCachedComponent) this.payload_;
            }
            return Firmware.ResetCachedComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.ResetCachedComponentOrBuilder getResetCachedComponentOrBuilder() {
            if (this.payloadCase_ == 93) {
                return (Firmware.ResetCachedComponent) this.payload_;
            }
            return Firmware.ResetCachedComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasUpdateComponentSegment() {
            return this.payloadCase_ == 94;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.UpdateComponentSegment getUpdateComponentSegment() {
            if (this.payloadCase_ == 94) {
                return (Firmware.UpdateComponentSegment) this.payload_;
            }
            return Firmware.UpdateComponentSegment.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.UpdateComponentSegmentOrBuilder getUpdateComponentSegmentOrBuilder() {
            if (this.payloadCase_ == 94) {
                return (Firmware.UpdateComponentSegment) this.payload_;
            }
            return Firmware.UpdateComponentSegment.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasApplyFirmware() {
            return this.payloadCase_ == 95;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.ApplyFirmware getApplyFirmware() {
            if (this.payloadCase_ == 95) {
                return (Firmware.ApplyFirmware) this.payload_;
            }
            return Firmware.ApplyFirmware.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.ApplyFirmwareOrBuilder getApplyFirmwareOrBuilder() {
            if (this.payloadCase_ == 95) {
                return (Firmware.ApplyFirmware) this.payload_;
            }
            return Firmware.ApplyFirmware.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetFirmwareUpdatePreferences() {
            return this.payloadCase_ == 91;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetFirmwareUpdatePreferences getGetFirmwareUpdatePreferences() {
            if (this.payloadCase_ == 91) {
                return (Firmware.GetFirmwareUpdatePreferences) this.payload_;
            }
            return Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetFirmwareUpdatePreferencesOrBuilder getGetFirmwareUpdatePreferencesOrBuilder() {
            if (this.payloadCase_ == 91) {
                return (Firmware.GetFirmwareUpdatePreferences) this.payload_;
            }
            return Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasPushMetrics() {
            return this.payloadCase_ == 120;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Metrics.PushMetrics getPushMetrics() {
            if (this.payloadCase_ == 120) {
                return (Metrics.PushMetrics) this.payload_;
            }
            return Metrics.PushMetrics.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Metrics.PushMetricsOrBuilder getPushMetricsOrBuilder() {
            if (this.payloadCase_ == 120) {
                return (Metrics.PushMetrics) this.payload_;
            }
            return Metrics.PushMetrics.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasUpdateMetricsMap() {
            return this.payloadCase_ == 121;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Metrics.UpdateMetricsMap getUpdateMetricsMap() {
            if (this.payloadCase_ == 121) {
                return (Metrics.UpdateMetricsMap) this.payload_;
            }
            return Metrics.UpdateMetricsMap.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Metrics.UpdateMetricsMapOrBuilder getUpdateMetricsMapOrBuilder() {
            if (this.payloadCase_ == 121) {
                return (Metrics.UpdateMetricsMap) this.payload_;
            }
            return Metrics.UpdateMetricsMap.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetState() {
            return this.payloadCase_ == 100;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.GetState getGetState() {
            if (this.payloadCase_ == 100) {
                return (StateOuterClass.GetState) this.payload_;
            }
            return StateOuterClass.GetState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.GetStateOrBuilder getGetStateOrBuilder() {
            if (this.payloadCase_ == 100) {
                return (StateOuterClass.GetState) this.payload_;
            }
            return StateOuterClass.GetState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSetState() {
            return this.payloadCase_ == 101;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.SetState getSetState() {
            if (this.payloadCase_ == 101) {
                return (StateOuterClass.SetState) this.payload_;
            }
            return StateOuterClass.SetState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.SetStateOrBuilder getSetStateOrBuilder() {
            if (this.payloadCase_ == 101) {
                return (StateOuterClass.SetState) this.payload_;
            }
            return StateOuterClass.SetState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSynchronizeState() {
            return this.payloadCase_ == 102;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.SynchronizeState getSynchronizeState() {
            if (this.payloadCase_ == 102) {
                return (StateOuterClass.SynchronizeState) this.payload_;
            }
            return StateOuterClass.SynchronizeState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.SynchronizeStateOrBuilder getSynchronizeStateOrBuilder() {
            if (this.payloadCase_ == 102) {
                return (StateOuterClass.SynchronizeState) this.payload_;
            }
            return StateOuterClass.SynchronizeState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetBulkDataManifest() {
            return this.payloadCase_ == 180;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.GetBulkDataManifest getGetBulkDataManifest() {
            if (this.payloadCase_ == 180) {
                return (Bulkdata.GetBulkDataManifest) this.payload_;
            }
            return Bulkdata.GetBulkDataManifest.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.GetBulkDataManifestOrBuilder getGetBulkDataManifestOrBuilder() {
            if (this.payloadCase_ == 180) {
                return (Bulkdata.GetBulkDataManifest) this.payload_;
            }
            return Bulkdata.GetBulkDataManifest.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasBulkDataManifestEntry() {
            return this.payloadCase_ == 181;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataManifestEntry getBulkDataManifestEntry() {
            if (this.payloadCase_ == 181) {
                return (Bulkdata.BulkDataManifestEntry) this.payload_;
            }
            return Bulkdata.BulkDataManifestEntry.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataManifestEntryOrBuilder getBulkDataManifestEntryOrBuilder() {
            if (this.payloadCase_ == 181) {
                return (Bulkdata.BulkDataManifestEntry) this.payload_;
            }
            return Bulkdata.BulkDataManifestEntry.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasRequestBulkDataTransfer() {
            return this.payloadCase_ == 182;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.RequestBulkDataTransfer getRequestBulkDataTransfer() {
            if (this.payloadCase_ == 182) {
                return (Bulkdata.RequestBulkDataTransfer) this.payload_;
            }
            return Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.RequestBulkDataTransferOrBuilder getRequestBulkDataTransferOrBuilder() {
            if (this.payloadCase_ == 182) {
                return (Bulkdata.RequestBulkDataTransfer) this.payload_;
            }
            return Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasBulkDataTransferStart() {
            return this.payloadCase_ == 183;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataTransferStart getBulkDataTransferStart() {
            if (this.payloadCase_ == 183) {
                return (Bulkdata.BulkDataTransferStart) this.payload_;
            }
            return Bulkdata.BulkDataTransferStart.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataTransferStartOrBuilder getBulkDataTransferStartOrBuilder() {
            if (this.payloadCase_ == 183) {
                return (Bulkdata.BulkDataTransferStart) this.payload_;
            }
            return Bulkdata.BulkDataTransferStart.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasBulkDataTransferComplete() {
            return this.payloadCase_ == 184;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataTransferComplete getBulkDataTransferComplete() {
            if (this.payloadCase_ == 184) {
                return (Bulkdata.BulkDataTransferComplete) this.payload_;
            }
            return Bulkdata.BulkDataTransferComplete.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataTransferCompleteOrBuilder getBulkDataTransferCompleteOrBuilder() {
            if (this.payloadCase_ == 184) {
                return (Bulkdata.BulkDataTransferComplete) this.payload_;
            }
            return Bulkdata.BulkDataTransferComplete.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasStopBulkDataTransfer() {
            return this.payloadCase_ == 185;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.StopBulkDataTransfer getStopBulkDataTransfer() {
            if (this.payloadCase_ == 185) {
                return (Bulkdata.StopBulkDataTransfer) this.payload_;
            }
            return Bulkdata.StopBulkDataTransfer.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.StopBulkDataTransferOrBuilder getStopBulkDataTransferOrBuilder() {
            if (this.payloadCase_ == 185) {
                return (Bulkdata.StopBulkDataTransfer) this.payload_;
            }
            return Bulkdata.StopBulkDataTransfer.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasNotifyBulkDataAvailable() {
            return this.payloadCase_ == 186;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.NotifyBulkDataAvailable getNotifyBulkDataAvailable() {
            if (this.payloadCase_ == 186) {
                return (Bulkdata.NotifyBulkDataAvailable) this.payload_;
            }
            return Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.NotifyBulkDataAvailableOrBuilder getNotifyBulkDataAvailableOrBuilder() {
            if (this.payloadCase_ == 186) {
                return (Bulkdata.NotifyBulkDataAvailable) this.payload_;
            }
            return Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.command_ != Command.NONE.getNumber()) {
                codedOutputStream.writeEnum(1, this.command_);
            }
            if (this.payloadCase_ == 9) {
                codedOutputStream.writeMessage(9, (Response) this.payload_);
            }
            if (this.payloadCase_ == 20) {
                codedOutputStream.writeMessage(20, (Device.GetDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 21) {
                codedOutputStream.writeMessage(21, (Device.GetDeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 22) {
                codedOutputStream.writeMessage(22, (Device.OverrideAssistant) this.payload_);
            }
            if (this.payloadCase_ == 23) {
                codedOutputStream.writeMessage(23, (Device.StartSetup) this.payload_);
            }
            if (this.payloadCase_ == 24) {
                codedOutputStream.writeMessage(24, (Device.CompleteSetup) this.payload_);
            }
            if (this.payloadCase_ == 25) {
                codedOutputStream.writeMessage(25, (Device.NotifyDeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 26) {
                codedOutputStream.writeMessage(26, (Device.UpdateDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 27) {
                codedOutputStream.writeMessage(27, (Device.NotifyDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 28) {
                codedOutputStream.writeMessage(28, (Device.GetDeviceFeatures) this.payload_);
            }
            if (this.payloadCase_ == 30) {
                codedOutputStream.writeMessage(30, (Transport.UpgradeTransport) this.payload_);
            }
            if (this.payloadCase_ == 31) {
                codedOutputStream.writeMessage(31, (Transport.SwitchTransport) this.payload_);
            }
            if (this.payloadCase_ == 50) {
                codedOutputStream.writeMessage(50, (System.SynchronizeSettings) this.payload_);
            }
            if (this.payloadCase_ == 51) {
                codedOutputStream.writeMessage(51, (System.ResetConnection) this.payload_);
            }
            if (this.payloadCase_ == 52) {
                codedOutputStream.writeMessage(52, (System.GetUsers) this.payload_);
            }
            if (this.payloadCase_ == 53) {
                codedOutputStream.writeMessage(53, (System.SwitchCurrentUser) this.payload_);
            }
            if (this.payloadCase_ == 54) {
                codedOutputStream.writeMessage(54, (System.GetCurrentUser) this.payload_);
            }
            if (this.payloadCase_ == 55) {
                codedOutputStream.writeMessage(55, (System.KeepAlive) this.payload_);
            }
            if (this.payloadCase_ == 56) {
                codedOutputStream.writeMessage(56, (System.RemoveDevice) this.payload_);
            }
            if (this.payloadCase_ == 57) {
                codedOutputStream.writeMessage(57, (System.GetLocales) this.payload_);
            }
            if (this.payloadCase_ == 58) {
                codedOutputStream.writeMessage(58, (System.SetLocale) this.payload_);
            }
            if (this.payloadCase_ == 59) {
                codedOutputStream.writeMessage(59, (System.LaunchApp) this.payload_);
            }
            if (this.payloadCase_ == 90) {
                codedOutputStream.writeMessage(90, (Firmware.GetFirmwareInformation) this.payload_);
            }
            if (this.payloadCase_ == 91) {
                codedOutputStream.writeMessage(91, (Firmware.GetFirmwareUpdatePreferences) this.payload_);
            }
            if (this.payloadCase_ == 92) {
                codedOutputStream.writeMessage(92, (Firmware.GetCachedComponent) this.payload_);
            }
            if (this.payloadCase_ == 93) {
                codedOutputStream.writeMessage(93, (Firmware.ResetCachedComponent) this.payload_);
            }
            if (this.payloadCase_ == 94) {
                codedOutputStream.writeMessage(94, (Firmware.UpdateComponentSegment) this.payload_);
            }
            if (this.payloadCase_ == 95) {
                codedOutputStream.writeMessage(95, (Firmware.ApplyFirmware) this.payload_);
            }
            if (this.payloadCase_ == 100) {
                codedOutputStream.writeMessage(100, (StateOuterClass.GetState) this.payload_);
            }
            if (this.payloadCase_ == 101) {
                codedOutputStream.writeMessage(101, (StateOuterClass.SetState) this.payload_);
            }
            if (this.payloadCase_ == 102) {
                codedOutputStream.writeMessage(102, (StateOuterClass.SynchronizeState) this.payload_);
            }
            if (this.payloadCase_ == 103) {
                codedOutputStream.writeMessage(103, (Central.GetCentralInformation) this.payload_);
            }
            if (this.payloadCase_ == 120) {
                codedOutputStream.writeMessage(120, (Metrics.PushMetrics) this.payload_);
            }
            if (this.payloadCase_ == 121) {
                codedOutputStream.writeMessage(121, (Metrics.UpdateMetricsMap) this.payload_);
            }
            if (this.payloadCase_ == 180) {
                codedOutputStream.writeMessage(180, (Bulkdata.GetBulkDataManifest) this.payload_);
            }
            if (this.payloadCase_ == 181) {
                codedOutputStream.writeMessage(181, (Bulkdata.BulkDataManifestEntry) this.payload_);
            }
            if (this.payloadCase_ == 182) {
                codedOutputStream.writeMessage(182, (Bulkdata.RequestBulkDataTransfer) this.payload_);
            }
            if (this.payloadCase_ == 183) {
                codedOutputStream.writeMessage(183, (Bulkdata.BulkDataTransferStart) this.payload_);
            }
            if (this.payloadCase_ == 184) {
                codedOutputStream.writeMessage(184, (Bulkdata.BulkDataTransferComplete) this.payload_);
            }
            if (this.payloadCase_ == 185) {
                codedOutputStream.writeMessage(185, (Bulkdata.StopBulkDataTransfer) this.payload_);
            }
            if (this.payloadCase_ == 186) {
                codedOutputStream.writeMessage(186, (Bulkdata.NotifyBulkDataAvailable) this.payload_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = this.command_ != Command.NONE.getNumber() ? CodedOutputStream.computeEnumSize(1, this.command_) : 0;
            if (this.payloadCase_ == 9) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(9, (Response) this.payload_);
            }
            if (this.payloadCase_ == 20) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(20, (Device.GetDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 21) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(21, (Device.GetDeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 22) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(22, (Device.OverrideAssistant) this.payload_);
            }
            if (this.payloadCase_ == 23) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(23, (Device.StartSetup) this.payload_);
            }
            if (this.payloadCase_ == 24) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(24, (Device.CompleteSetup) this.payload_);
            }
            if (this.payloadCase_ == 25) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(25, (Device.NotifyDeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 26) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(26, (Device.UpdateDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 27) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(27, (Device.NotifyDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 28) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(28, (Device.GetDeviceFeatures) this.payload_);
            }
            if (this.payloadCase_ == 30) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(30, (Transport.UpgradeTransport) this.payload_);
            }
            if (this.payloadCase_ == 31) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(31, (Transport.SwitchTransport) this.payload_);
            }
            if (this.payloadCase_ == 50) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(50, (System.SynchronizeSettings) this.payload_);
            }
            if (this.payloadCase_ == 51) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(51, (System.ResetConnection) this.payload_);
            }
            if (this.payloadCase_ == 52) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(52, (System.GetUsers) this.payload_);
            }
            if (this.payloadCase_ == 53) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(53, (System.SwitchCurrentUser) this.payload_);
            }
            if (this.payloadCase_ == 54) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(54, (System.GetCurrentUser) this.payload_);
            }
            if (this.payloadCase_ == 55) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(55, (System.KeepAlive) this.payload_);
            }
            if (this.payloadCase_ == 56) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(56, (System.RemoveDevice) this.payload_);
            }
            if (this.payloadCase_ == 57) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(57, (System.GetLocales) this.payload_);
            }
            if (this.payloadCase_ == 58) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(58, (System.SetLocale) this.payload_);
            }
            if (this.payloadCase_ == 59) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(59, (System.LaunchApp) this.payload_);
            }
            if (this.payloadCase_ == 90) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(90, (Firmware.GetFirmwareInformation) this.payload_);
            }
            if (this.payloadCase_ == 91) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(91, (Firmware.GetFirmwareUpdatePreferences) this.payload_);
            }
            if (this.payloadCase_ == 92) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(92, (Firmware.GetCachedComponent) this.payload_);
            }
            if (this.payloadCase_ == 93) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(93, (Firmware.ResetCachedComponent) this.payload_);
            }
            if (this.payloadCase_ == 94) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(94, (Firmware.UpdateComponentSegment) this.payload_);
            }
            if (this.payloadCase_ == 95) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(95, (Firmware.ApplyFirmware) this.payload_);
            }
            if (this.payloadCase_ == 100) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(100, (StateOuterClass.GetState) this.payload_);
            }
            if (this.payloadCase_ == 101) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(101, (StateOuterClass.SetState) this.payload_);
            }
            if (this.payloadCase_ == 102) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(102, (StateOuterClass.SynchronizeState) this.payload_);
            }
            if (this.payloadCase_ == 103) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(103, (Central.GetCentralInformation) this.payload_);
            }
            if (this.payloadCase_ == 120) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(120, (Metrics.PushMetrics) this.payload_);
            }
            if (this.payloadCase_ == 121) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(121, (Metrics.UpdateMetricsMap) this.payload_);
            }
            if (this.payloadCase_ == 180) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(180, (Bulkdata.GetBulkDataManifest) this.payload_);
            }
            if (this.payloadCase_ == 181) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(181, (Bulkdata.BulkDataManifestEntry) this.payload_);
            }
            if (this.payloadCase_ == 182) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(182, (Bulkdata.RequestBulkDataTransfer) this.payload_);
            }
            if (this.payloadCase_ == 183) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(183, (Bulkdata.BulkDataTransferStart) this.payload_);
            }
            if (this.payloadCase_ == 184) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(184, (Bulkdata.BulkDataTransferComplete) this.payload_);
            }
            if (this.payloadCase_ == 185) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(185, (Bulkdata.StopBulkDataTransfer) this.payload_);
            }
            if (this.payloadCase_ == 186) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(186, (Bulkdata.NotifyBulkDataAvailable) this.payload_);
            }
            int serializedSize = iComputeEnumSize + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ControlEnvelope)) {
                return super.equals(obj);
            }
            ControlEnvelope controlEnvelope = (ControlEnvelope) obj;
            if (this.command_ != controlEnvelope.command_ || !getPayloadCase().equals(controlEnvelope.getPayloadCase())) {
                return false;
            }
            int i = this.payloadCase_;
            if (i != 9) {
                if (i != 30) {
                    if (i != 31) {
                        if (i != 120) {
                            if (i != 121) {
                                switch (i) {
                                    case 20:
                                        if (!getGetDeviceInformation().equals(controlEnvelope.getGetDeviceInformation())) {
                                            return false;
                                        }
                                        break;
                                    case 21:
                                        if (!getGetDeviceConfiguration().equals(controlEnvelope.getGetDeviceConfiguration())) {
                                            return false;
                                        }
                                        break;
                                    case 22:
                                        if (!getOverrideAssistant().equals(controlEnvelope.getOverrideAssistant())) {
                                            return false;
                                        }
                                        break;
                                    case 23:
                                        if (!getStartSetup().equals(controlEnvelope.getStartSetup())) {
                                            return false;
                                        }
                                        break;
                                    case 24:
                                        if (!getCompleteSetup().equals(controlEnvelope.getCompleteSetup())) {
                                            return false;
                                        }
                                        break;
                                    case 25:
                                        if (!getNotifyDeviceConfiguration().equals(controlEnvelope.getNotifyDeviceConfiguration())) {
                                            return false;
                                        }
                                        break;
                                    case 26:
                                        if (!getUpdateDeviceInformation().equals(controlEnvelope.getUpdateDeviceInformation())) {
                                            return false;
                                        }
                                        break;
                                    case 27:
                                        if (!getNotifyDeviceInformation().equals(controlEnvelope.getNotifyDeviceInformation())) {
                                            return false;
                                        }
                                        break;
                                    case 28:
                                        if (!getGetDeviceFeatures().equals(controlEnvelope.getGetDeviceFeatures())) {
                                            return false;
                                        }
                                        break;
                                    default:
                                        switch (i) {
                                            case 50:
                                                if (!getSynchronizeSettings().equals(controlEnvelope.getSynchronizeSettings())) {
                                                    return false;
                                                }
                                                break;
                                            case 51:
                                                if (!getResetConnection().equals(controlEnvelope.getResetConnection())) {
                                                    return false;
                                                }
                                                break;
                                            case 52:
                                                if (!getGetUsers().equals(controlEnvelope.getGetUsers())) {
                                                    return false;
                                                }
                                                break;
                                            case 53:
                                                if (!getSwitchCurrentUser().equals(controlEnvelope.getSwitchCurrentUser())) {
                                                    return false;
                                                }
                                                break;
                                            case 54:
                                                if (!getGetCurrentUser().equals(controlEnvelope.getGetCurrentUser())) {
                                                    return false;
                                                }
                                                break;
                                            case 55:
                                                if (!getKeepAlive().equals(controlEnvelope.getKeepAlive())) {
                                                    return false;
                                                }
                                                break;
                                            case 56:
                                                if (!getRemoveDevice().equals(controlEnvelope.getRemoveDevice())) {
                                                    return false;
                                                }
                                                break;
                                            case 57:
                                                if (!getGetLocales().equals(controlEnvelope.getGetLocales())) {
                                                    return false;
                                                }
                                                break;
                                            case 58:
                                                if (!getSetLocale().equals(controlEnvelope.getSetLocale())) {
                                                    return false;
                                                }
                                                break;
                                            case 59:
                                                if (!getLaunchApp().equals(controlEnvelope.getLaunchApp())) {
                                                    return false;
                                                }
                                                break;
                                            default:
                                                switch (i) {
                                                    case 90:
                                                        if (!getGetFirmwareInformation().equals(controlEnvelope.getGetFirmwareInformation())) {
                                                            return false;
                                                        }
                                                        break;
                                                    case 91:
                                                        if (!getGetFirmwareUpdatePreferences().equals(controlEnvelope.getGetFirmwareUpdatePreferences())) {
                                                            return false;
                                                        }
                                                        break;
                                                    case 92:
                                                        if (!getGetCachedComponent().equals(controlEnvelope.getGetCachedComponent())) {
                                                            return false;
                                                        }
                                                        break;
                                                    case 93:
                                                        if (!getResetCachedComponent().equals(controlEnvelope.getResetCachedComponent())) {
                                                            return false;
                                                        }
                                                        break;
                                                    case 94:
                                                        if (!getUpdateComponentSegment().equals(controlEnvelope.getUpdateComponentSegment())) {
                                                            return false;
                                                        }
                                                        break;
                                                    case 95:
                                                        if (!getApplyFirmware().equals(controlEnvelope.getApplyFirmware())) {
                                                            return false;
                                                        }
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case 100:
                                                                if (!getGetState().equals(controlEnvelope.getGetState())) {
                                                                    return false;
                                                                }
                                                                break;
                                                            case 101:
                                                                if (!getSetState().equals(controlEnvelope.getSetState())) {
                                                                    return false;
                                                                }
                                                                break;
                                                            case 102:
                                                                if (!getSynchronizeState().equals(controlEnvelope.getSynchronizeState())) {
                                                                    return false;
                                                                }
                                                                break;
                                                            case 103:
                                                                if (!getGetCentralInformation().equals(controlEnvelope.getGetCentralInformation())) {
                                                                    return false;
                                                                }
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case 180:
                                                                        if (!getGetBulkDataManifest().equals(controlEnvelope.getGetBulkDataManifest())) {
                                                                            return false;
                                                                        }
                                                                        break;
                                                                    case 181:
                                                                        if (!getBulkDataManifestEntry().equals(controlEnvelope.getBulkDataManifestEntry())) {
                                                                            return false;
                                                                        }
                                                                        break;
                                                                    case 182:
                                                                        if (!getRequestBulkDataTransfer().equals(controlEnvelope.getRequestBulkDataTransfer())) {
                                                                            return false;
                                                                        }
                                                                        break;
                                                                    case 183:
                                                                        if (!getBulkDataTransferStart().equals(controlEnvelope.getBulkDataTransferStart())) {
                                                                            return false;
                                                                        }
                                                                        break;
                                                                    case 184:
                                                                        if (!getBulkDataTransferComplete().equals(controlEnvelope.getBulkDataTransferComplete())) {
                                                                            return false;
                                                                        }
                                                                        break;
                                                                    case 185:
                                                                        if (!getStopBulkDataTransfer().equals(controlEnvelope.getStopBulkDataTransfer())) {
                                                                            return false;
                                                                        }
                                                                        break;
                                                                    case 186:
                                                                        if (!getNotifyBulkDataAvailable().equals(controlEnvelope.getNotifyBulkDataAvailable())) {
                                                                            return false;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                            } else if (!getUpdateMetricsMap().equals(controlEnvelope.getUpdateMetricsMap())) {
                                return false;
                            }
                        } else if (!getPushMetrics().equals(controlEnvelope.getPushMetrics())) {
                            return false;
                        }
                    } else if (!getSwitchTransport().equals(controlEnvelope.getSwitchTransport())) {
                        return false;
                    }
                } else if (!getUpgradeTransport().equals(controlEnvelope.getUpgradeTransport())) {
                    return false;
                }
            } else if (!getResponse().equals(controlEnvelope.getResponse())) {
                return false;
            }
            return getUnknownFields().equals(controlEnvelope.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i;
            int iHashCode;
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode2 = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.command_;
            int i3 = this.payloadCase_;
            if (i3 == 9) {
                i = ((iHashCode2 * 37) + 9) * 53;
                iHashCode = getResponse().hashCode();
            } else if (i3 == 30) {
                i = ((iHashCode2 * 37) + 30) * 53;
                iHashCode = getUpgradeTransport().hashCode();
            } else if (i3 == 31) {
                i = ((iHashCode2 * 37) + 31) * 53;
                iHashCode = getSwitchTransport().hashCode();
            } else if (i3 == 120) {
                i = ((iHashCode2 * 37) + 120) * 53;
                iHashCode = getPushMetrics().hashCode();
            } else {
                if (i3 != 121) {
                    switch (i3) {
                        case 20:
                            i = ((iHashCode2 * 37) + 20) * 53;
                            iHashCode = getGetDeviceInformation().hashCode();
                            break;
                        case 21:
                            i = ((iHashCode2 * 37) + 21) * 53;
                            iHashCode = getGetDeviceConfiguration().hashCode();
                            break;
                        case 22:
                            i = ((iHashCode2 * 37) + 22) * 53;
                            iHashCode = getOverrideAssistant().hashCode();
                            break;
                        case 23:
                            i = ((iHashCode2 * 37) + 23) * 53;
                            iHashCode = getStartSetup().hashCode();
                            break;
                        case 24:
                            i = ((iHashCode2 * 37) + 24) * 53;
                            iHashCode = getCompleteSetup().hashCode();
                            break;
                        case 25:
                            i = ((iHashCode2 * 37) + 25) * 53;
                            iHashCode = getNotifyDeviceConfiguration().hashCode();
                            break;
                        case 26:
                            i = ((iHashCode2 * 37) + 26) * 53;
                            iHashCode = getUpdateDeviceInformation().hashCode();
                            break;
                        case 27:
                            i = ((iHashCode2 * 37) + 27) * 53;
                            iHashCode = getNotifyDeviceInformation().hashCode();
                            break;
                        case 28:
                            i = ((iHashCode2 * 37) + 28) * 53;
                            iHashCode = getGetDeviceFeatures().hashCode();
                            break;
                        default:
                            switch (i3) {
                                case 50:
                                    i = ((iHashCode2 * 37) + 50) * 53;
                                    iHashCode = getSynchronizeSettings().hashCode();
                                    break;
                                case 51:
                                    i = ((iHashCode2 * 37) + 51) * 53;
                                    iHashCode = getResetConnection().hashCode();
                                    break;
                                case 52:
                                    i = ((iHashCode2 * 37) + 52) * 53;
                                    iHashCode = getGetUsers().hashCode();
                                    break;
                                case 53:
                                    i = ((iHashCode2 * 37) + 53) * 53;
                                    iHashCode = getSwitchCurrentUser().hashCode();
                                    break;
                                case 54:
                                    i = ((iHashCode2 * 37) + 54) * 53;
                                    iHashCode = getGetCurrentUser().hashCode();
                                    break;
                                case 55:
                                    i = ((iHashCode2 * 37) + 55) * 53;
                                    iHashCode = getKeepAlive().hashCode();
                                    break;
                                case 56:
                                    i = ((iHashCode2 * 37) + 56) * 53;
                                    iHashCode = getRemoveDevice().hashCode();
                                    break;
                                case 57:
                                    i = ((iHashCode2 * 37) + 57) * 53;
                                    iHashCode = getGetLocales().hashCode();
                                    break;
                                case 58:
                                    i = ((iHashCode2 * 37) + 58) * 53;
                                    iHashCode = getSetLocale().hashCode();
                                    break;
                                case 59:
                                    i = ((iHashCode2 * 37) + 59) * 53;
                                    iHashCode = getLaunchApp().hashCode();
                                    break;
                                default:
                                    switch (i3) {
                                        case 90:
                                            i = ((iHashCode2 * 37) + 90) * 53;
                                            iHashCode = getGetFirmwareInformation().hashCode();
                                            break;
                                        case 91:
                                            i = ((iHashCode2 * 37) + 91) * 53;
                                            iHashCode = getGetFirmwareUpdatePreferences().hashCode();
                                            break;
                                        case 92:
                                            i = ((iHashCode2 * 37) + 92) * 53;
                                            iHashCode = getGetCachedComponent().hashCode();
                                            break;
                                        case 93:
                                            i = ((iHashCode2 * 37) + 93) * 53;
                                            iHashCode = getResetCachedComponent().hashCode();
                                            break;
                                        case 94:
                                            i = ((iHashCode2 * 37) + 94) * 53;
                                            iHashCode = getUpdateComponentSegment().hashCode();
                                            break;
                                        case 95:
                                            i = ((iHashCode2 * 37) + 95) * 53;
                                            iHashCode = getApplyFirmware().hashCode();
                                            break;
                                        default:
                                            switch (i3) {
                                                case 100:
                                                    i = ((iHashCode2 * 37) + 100) * 53;
                                                    iHashCode = getGetState().hashCode();
                                                    break;
                                                case 101:
                                                    i = ((iHashCode2 * 37) + 101) * 53;
                                                    iHashCode = getSetState().hashCode();
                                                    break;
                                                case 102:
                                                    i = ((iHashCode2 * 37) + 102) * 53;
                                                    iHashCode = getSynchronizeState().hashCode();
                                                    break;
                                                case 103:
                                                    i = ((iHashCode2 * 37) + 103) * 53;
                                                    iHashCode = getGetCentralInformation().hashCode();
                                                    break;
                                                default:
                                                    switch (i3) {
                                                        case 180:
                                                            i = ((iHashCode2 * 37) + 180) * 53;
                                                            iHashCode = getGetBulkDataManifest().hashCode();
                                                            break;
                                                        case 181:
                                                            i = ((iHashCode2 * 37) + 181) * 53;
                                                            iHashCode = getBulkDataManifestEntry().hashCode();
                                                            break;
                                                        case 182:
                                                            i = ((iHashCode2 * 37) + 182) * 53;
                                                            iHashCode = getRequestBulkDataTransfer().hashCode();
                                                            break;
                                                        case 183:
                                                            i = ((iHashCode2 * 37) + 183) * 53;
                                                            iHashCode = getBulkDataTransferStart().hashCode();
                                                            break;
                                                        case 184:
                                                            i = ((iHashCode2 * 37) + 184) * 53;
                                                            iHashCode = getBulkDataTransferComplete().hashCode();
                                                            break;
                                                        case 185:
                                                            i = ((iHashCode2 * 37) + 185) * 53;
                                                            iHashCode = getStopBulkDataTransfer().hashCode();
                                                            break;
                                                        case 186:
                                                            i = ((iHashCode2 * 37) + 186) * 53;
                                                            iHashCode = getNotifyBulkDataAvailable().hashCode();
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    int iHashCode3 = (iHashCode2 * 29) + getUnknownFields().hashCode();
                    this.memoizedHashCode = iHashCode3;
                    return iHashCode3;
                }
                i = ((iHashCode2 * 37) + 121) * 53;
                iHashCode = getUpdateMetricsMap().hashCode();
            }
            iHashCode2 = i + iHashCode;
            int iHashCode4 = (iHashCode2 * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode4;
            return iHashCode4;
        }

        public static ControlEnvelope parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static ControlEnvelope parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ControlEnvelope parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static ControlEnvelope parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ControlEnvelope parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static ControlEnvelope parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ControlEnvelope parseFrom(InputStream inputStream) throws IOException {
            return (ControlEnvelope) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ControlEnvelope parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ControlEnvelope) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ControlEnvelope parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ControlEnvelope) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ControlEnvelope parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ControlEnvelope) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ControlEnvelope parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ControlEnvelope) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ControlEnvelope parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ControlEnvelope) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(ControlEnvelope controlEnvelope) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(controlEnvelope);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            AnonymousClass1 anonymousClass1 = null;
            return this == DEFAULT_INSTANCE ? new Builder(anonymousClass1) : new Builder(anonymousClass1).mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, null);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ControlEnvelopeOrBuilder {
            private SingleFieldBuilderV3<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> applyFirmwareBuilder_;
            private int bitField0_;
            private int bitField1_;
            private SingleFieldBuilderV3<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> bulkDataManifestEntryBuilder_;
            private SingleFieldBuilderV3<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> bulkDataTransferCompleteBuilder_;
            private SingleFieldBuilderV3<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> bulkDataTransferStartBuilder_;
            private int command_;
            private SingleFieldBuilderV3<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> completeSetupBuilder_;
            private SingleFieldBuilderV3<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> getBulkDataManifestBuilder_;
            private SingleFieldBuilderV3<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> getCachedComponentBuilder_;
            private SingleFieldBuilderV3<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> getCentralInformationBuilder_;
            private SingleFieldBuilderV3<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> getCurrentUserBuilder_;
            private SingleFieldBuilderV3<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> getDeviceConfigurationBuilder_;
            private SingleFieldBuilderV3<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> getDeviceFeaturesBuilder_;
            private SingleFieldBuilderV3<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> getDeviceInformationBuilder_;
            private SingleFieldBuilderV3<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> getFirmwareInformationBuilder_;
            private SingleFieldBuilderV3<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> getFirmwareUpdatePreferencesBuilder_;
            private SingleFieldBuilderV3<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> getLocalesBuilder_;
            private SingleFieldBuilderV3<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> getStateBuilder_;
            private SingleFieldBuilderV3<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> getUsersBuilder_;
            private SingleFieldBuilderV3<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> keepAliveBuilder_;
            private SingleFieldBuilderV3<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> launchAppBuilder_;
            private SingleFieldBuilderV3<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> notifyBulkDataAvailableBuilder_;
            private SingleFieldBuilderV3<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> notifyDeviceConfigurationBuilder_;
            private SingleFieldBuilderV3<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> notifyDeviceInformationBuilder_;
            private SingleFieldBuilderV3<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> overrideAssistantBuilder_;
            private int payloadCase_;
            private Object payload_;
            private SingleFieldBuilderV3<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> pushMetricsBuilder_;
            private SingleFieldBuilderV3<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> removeDeviceBuilder_;
            private SingleFieldBuilderV3<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> requestBulkDataTransferBuilder_;
            private SingleFieldBuilderV3<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> resetCachedComponentBuilder_;
            private SingleFieldBuilderV3<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> resetConnectionBuilder_;
            private SingleFieldBuilderV3<Response, Response.Builder, ResponseOrBuilder> responseBuilder_;
            private SingleFieldBuilderV3<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> setLocaleBuilder_;
            private SingleFieldBuilderV3<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> setStateBuilder_;
            private SingleFieldBuilderV3<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> startSetupBuilder_;
            private SingleFieldBuilderV3<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> stopBulkDataTransferBuilder_;
            private SingleFieldBuilderV3<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> switchCurrentUserBuilder_;
            private SingleFieldBuilderV3<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> switchTransportBuilder_;
            private SingleFieldBuilderV3<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> synchronizeSettingsBuilder_;
            private SingleFieldBuilderV3<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> synchronizeStateBuilder_;
            private SingleFieldBuilderV3<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> updateComponentSegmentBuilder_;
            private SingleFieldBuilderV3<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> updateDeviceInformationBuilder_;
            private SingleFieldBuilderV3<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> updateMetricsMapBuilder_;
            private SingleFieldBuilderV3<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> upgradeTransportBuilder_;

            private void buildPartial1(ControlEnvelope controlEnvelope) {
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, AnonymousClass1 anonymousClass1) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_fieldAccessorTable.ensureFieldAccessorsInitialized(ControlEnvelope.class, Builder.class);
            }

            private Builder() {
                this.payloadCase_ = 0;
                this.command_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.payloadCase_ = 0;
                this.command_ = 0;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.bitField1_ = 0;
                this.command_ = 0;
                SingleFieldBuilderV3<Response, Response.Builder, ResponseOrBuilder> singleFieldBuilderV3 = this.responseBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.clear();
                }
                SingleFieldBuilderV3<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> singleFieldBuilderV4 = this.resetConnectionBuilder_;
                if (singleFieldBuilderV4 != null) {
                    singleFieldBuilderV4.clear();
                }
                SingleFieldBuilderV3<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> singleFieldBuilderV5 = this.synchronizeSettingsBuilder_;
                if (singleFieldBuilderV5 != null) {
                    singleFieldBuilderV5.clear();
                }
                SingleFieldBuilderV3<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> singleFieldBuilderV6 = this.keepAliveBuilder_;
                if (singleFieldBuilderV6 != null) {
                    singleFieldBuilderV6.clear();
                }
                SingleFieldBuilderV3<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> singleFieldBuilderV7 = this.removeDeviceBuilder_;
                if (singleFieldBuilderV7 != null) {
                    singleFieldBuilderV7.clear();
                }
                SingleFieldBuilderV3<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> singleFieldBuilderV8 = this.getUsersBuilder_;
                if (singleFieldBuilderV8 != null) {
                    singleFieldBuilderV8.clear();
                }
                SingleFieldBuilderV3<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> singleFieldBuilderV9 = this.getCurrentUserBuilder_;
                if (singleFieldBuilderV9 != null) {
                    singleFieldBuilderV9.clear();
                }
                SingleFieldBuilderV3<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> singleFieldBuilderV10 = this.switchCurrentUserBuilder_;
                if (singleFieldBuilderV10 != null) {
                    singleFieldBuilderV10.clear();
                }
                SingleFieldBuilderV3<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> singleFieldBuilderV11 = this.getLocalesBuilder_;
                if (singleFieldBuilderV11 != null) {
                    singleFieldBuilderV11.clear();
                }
                SingleFieldBuilderV3<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> singleFieldBuilderV12 = this.setLocaleBuilder_;
                if (singleFieldBuilderV12 != null) {
                    singleFieldBuilderV12.clear();
                }
                SingleFieldBuilderV3<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> singleFieldBuilderV13 = this.launchAppBuilder_;
                if (singleFieldBuilderV13 != null) {
                    singleFieldBuilderV13.clear();
                }
                SingleFieldBuilderV3<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> singleFieldBuilderV14 = this.upgradeTransportBuilder_;
                if (singleFieldBuilderV14 != null) {
                    singleFieldBuilderV14.clear();
                }
                SingleFieldBuilderV3<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> singleFieldBuilderV15 = this.switchTransportBuilder_;
                if (singleFieldBuilderV15 != null) {
                    singleFieldBuilderV15.clear();
                }
                SingleFieldBuilderV3<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> singleFieldBuilderV16 = this.getCentralInformationBuilder_;
                if (singleFieldBuilderV16 != null) {
                    singleFieldBuilderV16.clear();
                }
                SingleFieldBuilderV3<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> singleFieldBuilderV17 = this.getDeviceInformationBuilder_;
                if (singleFieldBuilderV17 != null) {
                    singleFieldBuilderV17.clear();
                }
                SingleFieldBuilderV3<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> singleFieldBuilderV18 = this.getDeviceConfigurationBuilder_;
                if (singleFieldBuilderV18 != null) {
                    singleFieldBuilderV18.clear();
                }
                SingleFieldBuilderV3<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> singleFieldBuilderV19 = this.overrideAssistantBuilder_;
                if (singleFieldBuilderV19 != null) {
                    singleFieldBuilderV19.clear();
                }
                SingleFieldBuilderV3<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> singleFieldBuilderV20 = this.startSetupBuilder_;
                if (singleFieldBuilderV20 != null) {
                    singleFieldBuilderV20.clear();
                }
                SingleFieldBuilderV3<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> singleFieldBuilderV21 = this.completeSetupBuilder_;
                if (singleFieldBuilderV21 != null) {
                    singleFieldBuilderV21.clear();
                }
                SingleFieldBuilderV3<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> singleFieldBuilderV22 = this.notifyDeviceConfigurationBuilder_;
                if (singleFieldBuilderV22 != null) {
                    singleFieldBuilderV22.clear();
                }
                SingleFieldBuilderV3<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> singleFieldBuilderV23 = this.updateDeviceInformationBuilder_;
                if (singleFieldBuilderV23 != null) {
                    singleFieldBuilderV23.clear();
                }
                SingleFieldBuilderV3<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> singleFieldBuilderV24 = this.notifyDeviceInformationBuilder_;
                if (singleFieldBuilderV24 != null) {
                    singleFieldBuilderV24.clear();
                }
                SingleFieldBuilderV3<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> singleFieldBuilderV25 = this.getDeviceFeaturesBuilder_;
                if (singleFieldBuilderV25 != null) {
                    singleFieldBuilderV25.clear();
                }
                SingleFieldBuilderV3<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> singleFieldBuilderV26 = this.getFirmwareInformationBuilder_;
                if (singleFieldBuilderV26 != null) {
                    singleFieldBuilderV26.clear();
                }
                SingleFieldBuilderV3<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> singleFieldBuilderV27 = this.getCachedComponentBuilder_;
                if (singleFieldBuilderV27 != null) {
                    singleFieldBuilderV27.clear();
                }
                SingleFieldBuilderV3<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> singleFieldBuilderV28 = this.resetCachedComponentBuilder_;
                if (singleFieldBuilderV28 != null) {
                    singleFieldBuilderV28.clear();
                }
                SingleFieldBuilderV3<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> singleFieldBuilderV29 = this.updateComponentSegmentBuilder_;
                if (singleFieldBuilderV29 != null) {
                    singleFieldBuilderV29.clear();
                }
                SingleFieldBuilderV3<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> singleFieldBuilderV30 = this.applyFirmwareBuilder_;
                if (singleFieldBuilderV30 != null) {
                    singleFieldBuilderV30.clear();
                }
                SingleFieldBuilderV3<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV31 = this.getFirmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV31 != null) {
                    singleFieldBuilderV31.clear();
                }
                SingleFieldBuilderV3<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> singleFieldBuilderV32 = this.pushMetricsBuilder_;
                if (singleFieldBuilderV32 != null) {
                    singleFieldBuilderV32.clear();
                }
                SingleFieldBuilderV3<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> singleFieldBuilderV33 = this.updateMetricsMapBuilder_;
                if (singleFieldBuilderV33 != null) {
                    singleFieldBuilderV33.clear();
                }
                SingleFieldBuilderV3<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> singleFieldBuilderV34 = this.getStateBuilder_;
                if (singleFieldBuilderV34 != null) {
                    singleFieldBuilderV34.clear();
                }
                SingleFieldBuilderV3<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> singleFieldBuilderV35 = this.setStateBuilder_;
                if (singleFieldBuilderV35 != null) {
                    singleFieldBuilderV35.clear();
                }
                SingleFieldBuilderV3<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> singleFieldBuilderV36 = this.synchronizeStateBuilder_;
                if (singleFieldBuilderV36 != null) {
                    singleFieldBuilderV36.clear();
                }
                SingleFieldBuilderV3<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> singleFieldBuilderV37 = this.getBulkDataManifestBuilder_;
                if (singleFieldBuilderV37 != null) {
                    singleFieldBuilderV37.clear();
                }
                SingleFieldBuilderV3<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> singleFieldBuilderV38 = this.bulkDataManifestEntryBuilder_;
                if (singleFieldBuilderV38 != null) {
                    singleFieldBuilderV38.clear();
                }
                SingleFieldBuilderV3<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> singleFieldBuilderV39 = this.requestBulkDataTransferBuilder_;
                if (singleFieldBuilderV39 != null) {
                    singleFieldBuilderV39.clear();
                }
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> singleFieldBuilderV40 = this.bulkDataTransferStartBuilder_;
                if (singleFieldBuilderV40 != null) {
                    singleFieldBuilderV40.clear();
                }
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> singleFieldBuilderV41 = this.bulkDataTransferCompleteBuilder_;
                if (singleFieldBuilderV41 != null) {
                    singleFieldBuilderV41.clear();
                }
                SingleFieldBuilderV3<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> singleFieldBuilderV42 = this.stopBulkDataTransferBuilder_;
                if (singleFieldBuilderV42 != null) {
                    singleFieldBuilderV42.clear();
                }
                SingleFieldBuilderV3<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> singleFieldBuilderV43 = this.notifyBulkDataAvailableBuilder_;
                if (singleFieldBuilderV43 != null) {
                    singleFieldBuilderV43.clear();
                }
                this.payloadCase_ = 0;
                this.payload_ = null;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public ControlEnvelope getDefaultInstanceForType() {
                return ControlEnvelope.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public ControlEnvelope build() {
                ControlEnvelope controlEnvelopeBuildPartial = buildPartial();
                if (controlEnvelopeBuildPartial.isInitialized()) {
                    return controlEnvelopeBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) controlEnvelopeBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public ControlEnvelope buildPartial() {
                ControlEnvelope controlEnvelope = new ControlEnvelope(this, null);
                if (this.bitField0_ != 0) {
                    buildPartial0(controlEnvelope);
                }
                if (this.bitField1_ != 0) {
                    buildPartial1(controlEnvelope);
                }
                buildPartialOneofs(controlEnvelope);
                onBuilt();
                return controlEnvelope;
            }

            private void buildPartial0(ControlEnvelope controlEnvelope) {
                if ((this.bitField0_ & 1) != 0) {
                    controlEnvelope.command_ = this.command_;
                }
            }

            private void buildPartialOneofs(ControlEnvelope controlEnvelope) {
                SingleFieldBuilderV3<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> singleFieldBuilderV3;
                SingleFieldBuilderV3<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> singleFieldBuilderV4;
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> singleFieldBuilderV5;
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> singleFieldBuilderV6;
                SingleFieldBuilderV3<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> singleFieldBuilderV7;
                SingleFieldBuilderV3<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> singleFieldBuilderV8;
                SingleFieldBuilderV3<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> singleFieldBuilderV9;
                SingleFieldBuilderV3<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> singleFieldBuilderV10;
                SingleFieldBuilderV3<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> singleFieldBuilderV11;
                SingleFieldBuilderV3<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> singleFieldBuilderV12;
                SingleFieldBuilderV3<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> singleFieldBuilderV13;
                SingleFieldBuilderV3<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> singleFieldBuilderV14;
                SingleFieldBuilderV3<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV15;
                SingleFieldBuilderV3<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> singleFieldBuilderV16;
                SingleFieldBuilderV3<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> singleFieldBuilderV17;
                SingleFieldBuilderV3<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> singleFieldBuilderV18;
                SingleFieldBuilderV3<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> singleFieldBuilderV19;
                SingleFieldBuilderV3<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> singleFieldBuilderV20;
                SingleFieldBuilderV3<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> singleFieldBuilderV21;
                SingleFieldBuilderV3<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> singleFieldBuilderV22;
                SingleFieldBuilderV3<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> singleFieldBuilderV23;
                SingleFieldBuilderV3<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> singleFieldBuilderV24;
                SingleFieldBuilderV3<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> singleFieldBuilderV25;
                SingleFieldBuilderV3<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> singleFieldBuilderV26;
                SingleFieldBuilderV3<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> singleFieldBuilderV27;
                SingleFieldBuilderV3<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> singleFieldBuilderV28;
                SingleFieldBuilderV3<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> singleFieldBuilderV29;
                SingleFieldBuilderV3<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> singleFieldBuilderV30;
                SingleFieldBuilderV3<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> singleFieldBuilderV31;
                SingleFieldBuilderV3<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> singleFieldBuilderV32;
                SingleFieldBuilderV3<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> singleFieldBuilderV33;
                SingleFieldBuilderV3<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> singleFieldBuilderV34;
                SingleFieldBuilderV3<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> singleFieldBuilderV35;
                SingleFieldBuilderV3<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> singleFieldBuilderV36;
                SingleFieldBuilderV3<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> singleFieldBuilderV37;
                SingleFieldBuilderV3<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> singleFieldBuilderV38;
                SingleFieldBuilderV3<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> singleFieldBuilderV39;
                SingleFieldBuilderV3<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> singleFieldBuilderV40;
                SingleFieldBuilderV3<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> singleFieldBuilderV41;
                SingleFieldBuilderV3<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> singleFieldBuilderV42;
                SingleFieldBuilderV3<Response, Response.Builder, ResponseOrBuilder> singleFieldBuilderV43;
                controlEnvelope.payloadCase_ = this.payloadCase_;
                controlEnvelope.payload_ = this.payload_;
                if (this.payloadCase_ == 9 && (singleFieldBuilderV43 = this.responseBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV43.build();
                }
                if (this.payloadCase_ == 51 && (singleFieldBuilderV42 = this.resetConnectionBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV42.build();
                }
                if (this.payloadCase_ == 50 && (singleFieldBuilderV41 = this.synchronizeSettingsBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV41.build();
                }
                if (this.payloadCase_ == 55 && (singleFieldBuilderV40 = this.keepAliveBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV40.build();
                }
                if (this.payloadCase_ == 56 && (singleFieldBuilderV39 = this.removeDeviceBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV39.build();
                }
                if (this.payloadCase_ == 52 && (singleFieldBuilderV38 = this.getUsersBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV38.build();
                }
                if (this.payloadCase_ == 54 && (singleFieldBuilderV37 = this.getCurrentUserBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV37.build();
                }
                if (this.payloadCase_ == 53 && (singleFieldBuilderV36 = this.switchCurrentUserBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV36.build();
                }
                if (this.payloadCase_ == 57 && (singleFieldBuilderV35 = this.getLocalesBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV35.build();
                }
                if (this.payloadCase_ == 58 && (singleFieldBuilderV34 = this.setLocaleBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV34.build();
                }
                if (this.payloadCase_ == 59 && (singleFieldBuilderV33 = this.launchAppBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV33.build();
                }
                if (this.payloadCase_ == 30 && (singleFieldBuilderV32 = this.upgradeTransportBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV32.build();
                }
                if (this.payloadCase_ == 31 && (singleFieldBuilderV31 = this.switchTransportBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV31.build();
                }
                if (this.payloadCase_ == 103 && (singleFieldBuilderV30 = this.getCentralInformationBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV30.build();
                }
                if (this.payloadCase_ == 20 && (singleFieldBuilderV29 = this.getDeviceInformationBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV29.build();
                }
                if (this.payloadCase_ == 21 && (singleFieldBuilderV28 = this.getDeviceConfigurationBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV28.build();
                }
                if (this.payloadCase_ == 22 && (singleFieldBuilderV27 = this.overrideAssistantBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV27.build();
                }
                if (this.payloadCase_ == 23 && (singleFieldBuilderV26 = this.startSetupBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV26.build();
                }
                if (this.payloadCase_ == 24 && (singleFieldBuilderV25 = this.completeSetupBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV25.build();
                }
                if (this.payloadCase_ == 25 && (singleFieldBuilderV24 = this.notifyDeviceConfigurationBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV24.build();
                }
                if (this.payloadCase_ == 26 && (singleFieldBuilderV23 = this.updateDeviceInformationBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV23.build();
                }
                if (this.payloadCase_ == 27 && (singleFieldBuilderV22 = this.notifyDeviceInformationBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV22.build();
                }
                if (this.payloadCase_ == 28 && (singleFieldBuilderV21 = this.getDeviceFeaturesBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV21.build();
                }
                if (this.payloadCase_ == 90 && (singleFieldBuilderV20 = this.getFirmwareInformationBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV20.build();
                }
                if (this.payloadCase_ == 92 && (singleFieldBuilderV19 = this.getCachedComponentBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV19.build();
                }
                if (this.payloadCase_ == 93 && (singleFieldBuilderV18 = this.resetCachedComponentBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV18.build();
                }
                if (this.payloadCase_ == 94 && (singleFieldBuilderV17 = this.updateComponentSegmentBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV17.build();
                }
                if (this.payloadCase_ == 95 && (singleFieldBuilderV16 = this.applyFirmwareBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV16.build();
                }
                if (this.payloadCase_ == 91 && (singleFieldBuilderV15 = this.getFirmwareUpdatePreferencesBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV15.build();
                }
                if (this.payloadCase_ == 120 && (singleFieldBuilderV14 = this.pushMetricsBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV14.build();
                }
                if (this.payloadCase_ == 121 && (singleFieldBuilderV13 = this.updateMetricsMapBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV13.build();
                }
                if (this.payloadCase_ == 100 && (singleFieldBuilderV12 = this.getStateBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV12.build();
                }
                if (this.payloadCase_ == 101 && (singleFieldBuilderV11 = this.setStateBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV11.build();
                }
                if (this.payloadCase_ == 102 && (singleFieldBuilderV10 = this.synchronizeStateBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV10.build();
                }
                if (this.payloadCase_ == 180 && (singleFieldBuilderV9 = this.getBulkDataManifestBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV9.build();
                }
                if (this.payloadCase_ == 181 && (singleFieldBuilderV8 = this.bulkDataManifestEntryBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV8.build();
                }
                if (this.payloadCase_ == 182 && (singleFieldBuilderV7 = this.requestBulkDataTransferBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV7.build();
                }
                if (this.payloadCase_ == 183 && (singleFieldBuilderV6 = this.bulkDataTransferStartBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV6.build();
                }
                if (this.payloadCase_ == 184 && (singleFieldBuilderV5 = this.bulkDataTransferCompleteBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV5.build();
                }
                if (this.payloadCase_ == 185 && (singleFieldBuilderV4 = this.stopBulkDataTransferBuilder_) != null) {
                    controlEnvelope.payload_ = singleFieldBuilderV4.build();
                }
                if (this.payloadCase_ != 186 || (singleFieldBuilderV3 = this.notifyBulkDataAvailableBuilder_) == null) {
                    return;
                }
                controlEnvelope.payload_ = singleFieldBuilderV3.build();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo3459clone() {
                return (Builder) super.mo3459clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo3458clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof ControlEnvelope) {
                    return mergeFrom((ControlEnvelope) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ControlEnvelope controlEnvelope) {
                if (controlEnvelope == ControlEnvelope.getDefaultInstance()) {
                    return this;
                }
                if (controlEnvelope.command_ != 0) {
                    setCommandValue(controlEnvelope.getCommandValue());
                }
                switch (AnonymousClass1.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[controlEnvelope.getPayloadCase().ordinal()]) {
                    case 1:
                        mergeResponse(controlEnvelope.getResponse());
                        break;
                    case 2:
                        mergeResetConnection(controlEnvelope.getResetConnection());
                        break;
                    case 3:
                        mergeSynchronizeSettings(controlEnvelope.getSynchronizeSettings());
                        break;
                    case 4:
                        mergeKeepAlive(controlEnvelope.getKeepAlive());
                        break;
                    case 5:
                        mergeRemoveDevice(controlEnvelope.getRemoveDevice());
                        break;
                    case 6:
                        mergeGetUsers(controlEnvelope.getGetUsers());
                        break;
                    case 7:
                        mergeGetCurrentUser(controlEnvelope.getGetCurrentUser());
                        break;
                    case 8:
                        mergeSwitchCurrentUser(controlEnvelope.getSwitchCurrentUser());
                        break;
                    case 9:
                        mergeGetLocales(controlEnvelope.getGetLocales());
                        break;
                    case 10:
                        mergeSetLocale(controlEnvelope.getSetLocale());
                        break;
                    case 11:
                        mergeLaunchApp(controlEnvelope.getLaunchApp());
                        break;
                    case 12:
                        mergeUpgradeTransport(controlEnvelope.getUpgradeTransport());
                        break;
                    case 13:
                        mergeSwitchTransport(controlEnvelope.getSwitchTransport());
                        break;
                    case 14:
                        mergeGetCentralInformation(controlEnvelope.getGetCentralInformation());
                        break;
                    case 15:
                        mergeGetDeviceInformation(controlEnvelope.getGetDeviceInformation());
                        break;
                    case 16:
                        mergeGetDeviceConfiguration(controlEnvelope.getGetDeviceConfiguration());
                        break;
                    case 17:
                        mergeOverrideAssistant(controlEnvelope.getOverrideAssistant());
                        break;
                    case 18:
                        mergeStartSetup(controlEnvelope.getStartSetup());
                        break;
                    case 19:
                        mergeCompleteSetup(controlEnvelope.getCompleteSetup());
                        break;
                    case 20:
                        mergeNotifyDeviceConfiguration(controlEnvelope.getNotifyDeviceConfiguration());
                        break;
                    case 21:
                        mergeUpdateDeviceInformation(controlEnvelope.getUpdateDeviceInformation());
                        break;
                    case 22:
                        mergeNotifyDeviceInformation(controlEnvelope.getNotifyDeviceInformation());
                        break;
                    case 23:
                        mergeGetDeviceFeatures(controlEnvelope.getGetDeviceFeatures());
                        break;
                    case 24:
                        mergeGetFirmwareInformation(controlEnvelope.getGetFirmwareInformation());
                        break;
                    case 25:
                        mergeGetCachedComponent(controlEnvelope.getGetCachedComponent());
                        break;
                    case 26:
                        mergeResetCachedComponent(controlEnvelope.getResetCachedComponent());
                        break;
                    case 27:
                        mergeUpdateComponentSegment(controlEnvelope.getUpdateComponentSegment());
                        break;
                    case 28:
                        mergeApplyFirmware(controlEnvelope.getApplyFirmware());
                        break;
                    case 29:
                        mergeGetFirmwareUpdatePreferences(controlEnvelope.getGetFirmwareUpdatePreferences());
                        break;
                    case 30:
                        mergePushMetrics(controlEnvelope.getPushMetrics());
                        break;
                    case 31:
                        mergeUpdateMetricsMap(controlEnvelope.getUpdateMetricsMap());
                        break;
                    case 32:
                        mergeGetState(controlEnvelope.getGetState());
                        break;
                    case 33:
                        mergeSetState(controlEnvelope.getSetState());
                        break;
                    case 34:
                        mergeSynchronizeState(controlEnvelope.getSynchronizeState());
                        break;
                    case 35:
                        mergeGetBulkDataManifest(controlEnvelope.getGetBulkDataManifest());
                        break;
                    case 36:
                        mergeBulkDataManifestEntry(controlEnvelope.getBulkDataManifestEntry());
                        break;
                    case 37:
                        mergeRequestBulkDataTransfer(controlEnvelope.getRequestBulkDataTransfer());
                        break;
                    case 38:
                        mergeBulkDataTransferStart(controlEnvelope.getBulkDataTransferStart());
                        break;
                    case 39:
                        mergeBulkDataTransferComplete(controlEnvelope.getBulkDataTransferComplete());
                        break;
                    case 40:
                        mergeStopBulkDataTransfer(controlEnvelope.getStopBulkDataTransfer());
                        break;
                    case 41:
                        mergeNotifyBulkDataAvailable(controlEnvelope.getNotifyBulkDataAvailable());
                        break;
                }
                mo3460mergeUnknownFields(controlEnvelope.getUnknownFields());
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            switch (tag) {
                                case 0:
                                    break;
                                case 8:
                                    this.command_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 1;
                                    continue;
                                case EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY /* 74 */:
                                    codedInputStream.readMessage(getResponseFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 9;
                                    continue;
                                case 162:
                                    codedInputStream.readMessage(getGetDeviceInformationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 20;
                                    continue;
                                case 170:
                                    codedInputStream.readMessage(getGetDeviceConfigurationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 21;
                                    continue;
                                case 178:
                                    codedInputStream.readMessage(getOverrideAssistantFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 22;
                                    continue;
                                case 186:
                                    codedInputStream.readMessage(getStartSetupFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 23;
                                    continue;
                                case 194:
                                    codedInputStream.readMessage(getCompleteSetupFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 24;
                                    continue;
                                case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT /* 202 */:
                                    codedInputStream.readMessage(getNotifyDeviceConfigurationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 25;
                                    continue;
                                case OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED /* 210 */:
                                    codedInputStream.readMessage(getUpdateDeviceInformationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 26;
                                    continue;
                                case 218:
                                    codedInputStream.readMessage(getNotifyDeviceInformationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 27;
                                    continue;
                                case 226:
                                    codedInputStream.readMessage(getGetDeviceFeaturesFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 28;
                                    continue;
                                case 242:
                                    codedInputStream.readMessage(getUpgradeTransportFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 30;
                                    continue;
                                case 250:
                                    codedInputStream.readMessage(getSwitchTransportFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 31;
                                    continue;
                                case 402:
                                    codedInputStream.readMessage(getSynchronizeSettingsFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 50;
                                    continue;
                                case 410:
                                    codedInputStream.readMessage(getResetConnectionFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 51;
                                    continue;
                                case C4Constants.HttpError.IM_A_TEAPOT /* 418 */:
                                    codedInputStream.readMessage(getGetUsersFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 52;
                                    continue;
                                case 426:
                                    codedInputStream.readMessage(getSwitchCurrentUserFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 53;
                                    continue;
                                case 434:
                                    codedInputStream.readMessage(getGetCurrentUserFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 54;
                                    continue;
                                case 442:
                                    codedInputStream.readMessage(getKeepAliveFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 55;
                                    continue;
                                case 450:
                                    codedInputStream.readMessage(getRemoveDeviceFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 56;
                                    continue;
                                case 458:
                                    codedInputStream.readMessage(getGetLocalesFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 57;
                                    continue;
                                case 466:
                                    codedInputStream.readMessage(getSetLocaleFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 58;
                                    continue;
                                case 474:
                                    codedInputStream.readMessage(getLaunchAppFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 59;
                                    continue;
                                case 722:
                                    codedInputStream.readMessage(getGetFirmwareInformationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 90;
                                    continue;
                                case 730:
                                    codedInputStream.readMessage(getGetFirmwareUpdatePreferencesFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 91;
                                    continue;
                                case 738:
                                    codedInputStream.readMessage(getGetCachedComponentFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 92;
                                    continue;
                                case 746:
                                    codedInputStream.readMessage(getResetCachedComponentFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 93;
                                    continue;
                                case 754:
                                    codedInputStream.readMessage(getUpdateComponentSegmentFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 94;
                                    continue;
                                case 762:
                                    codedInputStream.readMessage(getApplyFirmwareFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 95;
                                    continue;
                                case 802:
                                    codedInputStream.readMessage(getGetStateFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 100;
                                    continue;
                                case 810:
                                    codedInputStream.readMessage(getSetStateFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 101;
                                    continue;
                                case 818:
                                    codedInputStream.readMessage(getSynchronizeStateFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 102;
                                    continue;
                                case 826:
                                    codedInputStream.readMessage(getGetCentralInformationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 103;
                                    continue;
                                case 962:
                                    codedInputStream.readMessage(getPushMetricsFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 120;
                                    continue;
                                case 970:
                                    codedInputStream.readMessage(getUpdateMetricsMapFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 121;
                                    continue;
                                case 1442:
                                    codedInputStream.readMessage(getGetBulkDataManifestFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 180;
                                    continue;
                                case 1450:
                                    codedInputStream.readMessage(getBulkDataManifestEntryFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 181;
                                    continue;
                                case 1458:
                                    codedInputStream.readMessage(getRequestBulkDataTransferFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 182;
                                    continue;
                                case 1466:
                                    codedInputStream.readMessage(getBulkDataTransferStartFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 183;
                                    continue;
                                case 1474:
                                    codedInputStream.readMessage(getBulkDataTransferCompleteFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 184;
                                    continue;
                                case 1482:
                                    codedInputStream.readMessage(getStopBulkDataTransferFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 185;
                                    continue;
                                case 1490:
                                    codedInputStream.readMessage(getNotifyBulkDataAvailableFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.payloadCase_ = 186;
                                    continue;
                                default:
                                    if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                        break;
                                    }
                                    break;
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.unwrapIOException();
                        }
                    } catch (Throwable th) {
                        onChanged();
                        throw th;
                    }
                }
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public PayloadCase getPayloadCase() {
                return PayloadCase.forNumber(this.payloadCase_);
            }

            public Builder clearPayload() {
                this.payloadCase_ = 0;
                this.payload_ = null;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public int getCommandValue() {
                return this.command_;
            }

            public Builder setCommandValue(int i) {
                this.command_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Command getCommand() {
                Command commandForNumber = Command.forNumber(this.command_);
                return commandForNumber == null ? Command.UNRECOGNIZED : commandForNumber;
            }

            public Builder setCommand(Command command) {
                command.getClass();
                this.bitField0_ |= 1;
                this.command_ = command.getNumber();
                onChanged();
                return this;
            }

            public Builder clearCommand() {
                this.bitField0_ &= -2;
                this.command_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasResponse() {
                return this.payloadCase_ == 9;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Response getResponse() {
                SingleFieldBuilderV3<Response, Response.Builder, ResponseOrBuilder> singleFieldBuilderV3 = this.responseBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 9) {
                        return (Response) this.payload_;
                    }
                    return Response.getDefaultInstance();
                }
                if (this.payloadCase_ == 9) {
                    return (Response) singleFieldBuilderV3.getMessage();
                }
                return Response.getDefaultInstance();
            }

            public Builder setResponse(Response response) {
                SingleFieldBuilderV3<Response, Response.Builder, ResponseOrBuilder> singleFieldBuilderV3 = this.responseBuilder_;
                if (singleFieldBuilderV3 == null) {
                    response.getClass();
                    this.payload_ = response;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(response);
                }
                this.payloadCase_ = 9;
                return this;
            }

            public Builder setResponse(Response.Builder builder) {
                SingleFieldBuilderV3<Response, Response.Builder, ResponseOrBuilder> singleFieldBuilderV3 = this.responseBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 9;
                return this;
            }

            public Builder mergeResponse(Response response) {
                SingleFieldBuilderV3<Response, Response.Builder, ResponseOrBuilder> singleFieldBuilderV3 = this.responseBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 9 && this.payload_ != Response.getDefaultInstance()) {
                        this.payload_ = Response.newBuilder((Response) this.payload_).mergeFrom(response).buildPartial();
                    } else {
                        this.payload_ = response;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 9) {
                    singleFieldBuilderV3.mergeFrom(response);
                } else {
                    singleFieldBuilderV3.setMessage(response);
                }
                this.payloadCase_ = 9;
                return this;
            }

            public Builder clearResponse() {
                SingleFieldBuilderV3<Response, Response.Builder, ResponseOrBuilder> singleFieldBuilderV3 = this.responseBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 9) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 9) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Response.Builder getResponseBuilder() {
                return (Response.Builder) getResponseFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public ResponseOrBuilder getResponseOrBuilder() {
                SingleFieldBuilderV3<Response, Response.Builder, ResponseOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 9 && (singleFieldBuilderV3 = this.responseBuilder_) != null) {
                    return (ResponseOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 9) {
                    return (Response) this.payload_;
                }
                return Response.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Response, Response.Builder, ResponseOrBuilder> getResponseFieldBuilder() {
                if (this.responseBuilder_ == null) {
                    if (this.payloadCase_ != 9) {
                        this.payload_ = Response.getDefaultInstance();
                    }
                    this.responseBuilder_ = new SingleFieldBuilderV3<>((Response) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 9;
                onChanged();
                return this.responseBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasResetConnection() {
                return this.payloadCase_ == 51;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.ResetConnection getResetConnection() {
                SingleFieldBuilderV3<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> singleFieldBuilderV3 = this.resetConnectionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 51) {
                        return (System.ResetConnection) this.payload_;
                    }
                    return System.ResetConnection.getDefaultInstance();
                }
                if (this.payloadCase_ == 51) {
                    return (System.ResetConnection) singleFieldBuilderV3.getMessage();
                }
                return System.ResetConnection.getDefaultInstance();
            }

            public Builder setResetConnection(System.ResetConnection resetConnection) {
                SingleFieldBuilderV3<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> singleFieldBuilderV3 = this.resetConnectionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    resetConnection.getClass();
                    this.payload_ = resetConnection;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(resetConnection);
                }
                this.payloadCase_ = 51;
                return this;
            }

            public Builder setResetConnection(System.ResetConnection.Builder builder) {
                SingleFieldBuilderV3<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> singleFieldBuilderV3 = this.resetConnectionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 51;
                return this;
            }

            public Builder mergeResetConnection(System.ResetConnection resetConnection) {
                SingleFieldBuilderV3<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> singleFieldBuilderV3 = this.resetConnectionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 51 && this.payload_ != System.ResetConnection.getDefaultInstance()) {
                        this.payload_ = System.ResetConnection.newBuilder((System.ResetConnection) this.payload_).mergeFrom(resetConnection).buildPartial();
                    } else {
                        this.payload_ = resetConnection;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 51) {
                    singleFieldBuilderV3.mergeFrom(resetConnection);
                } else {
                    singleFieldBuilderV3.setMessage(resetConnection);
                }
                this.payloadCase_ = 51;
                return this;
            }

            public Builder clearResetConnection() {
                SingleFieldBuilderV3<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> singleFieldBuilderV3 = this.resetConnectionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 51) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 51) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.ResetConnection.Builder getResetConnectionBuilder() {
                return (System.ResetConnection.Builder) getResetConnectionFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.ResetConnectionOrBuilder getResetConnectionOrBuilder() {
                SingleFieldBuilderV3<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 51 && (singleFieldBuilderV3 = this.resetConnectionBuilder_) != null) {
                    return (System.ResetConnectionOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 51) {
                    return (System.ResetConnection) this.payload_;
                }
                return System.ResetConnection.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> getResetConnectionFieldBuilder() {
                if (this.resetConnectionBuilder_ == null) {
                    if (this.payloadCase_ != 51) {
                        this.payload_ = System.ResetConnection.getDefaultInstance();
                    }
                    this.resetConnectionBuilder_ = new SingleFieldBuilderV3<>((System.ResetConnection) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 51;
                onChanged();
                return this.resetConnectionBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSynchronizeSettings() {
                return this.payloadCase_ == 50;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SynchronizeSettings getSynchronizeSettings() {
                SingleFieldBuilderV3<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> singleFieldBuilderV3 = this.synchronizeSettingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 50) {
                        return (System.SynchronizeSettings) this.payload_;
                    }
                    return System.SynchronizeSettings.getDefaultInstance();
                }
                if (this.payloadCase_ == 50) {
                    return (System.SynchronizeSettings) singleFieldBuilderV3.getMessage();
                }
                return System.SynchronizeSettings.getDefaultInstance();
            }

            public Builder setSynchronizeSettings(System.SynchronizeSettings synchronizeSettings) {
                SingleFieldBuilderV3<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> singleFieldBuilderV3 = this.synchronizeSettingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    synchronizeSettings.getClass();
                    this.payload_ = synchronizeSettings;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(synchronizeSettings);
                }
                this.payloadCase_ = 50;
                return this;
            }

            public Builder setSynchronizeSettings(System.SynchronizeSettings.Builder builder) {
                SingleFieldBuilderV3<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> singleFieldBuilderV3 = this.synchronizeSettingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 50;
                return this;
            }

            public Builder mergeSynchronizeSettings(System.SynchronizeSettings synchronizeSettings) {
                SingleFieldBuilderV3<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> singleFieldBuilderV3 = this.synchronizeSettingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 50 && this.payload_ != System.SynchronizeSettings.getDefaultInstance()) {
                        this.payload_ = System.SynchronizeSettings.newBuilder((System.SynchronizeSettings) this.payload_).mergeFrom(synchronizeSettings).buildPartial();
                    } else {
                        this.payload_ = synchronizeSettings;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 50) {
                    singleFieldBuilderV3.mergeFrom(synchronizeSettings);
                } else {
                    singleFieldBuilderV3.setMessage(synchronizeSettings);
                }
                this.payloadCase_ = 50;
                return this;
            }

            public Builder clearSynchronizeSettings() {
                SingleFieldBuilderV3<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> singleFieldBuilderV3 = this.synchronizeSettingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 50) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 50) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.SynchronizeSettings.Builder getSynchronizeSettingsBuilder() {
                return (System.SynchronizeSettings.Builder) getSynchronizeSettingsFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SynchronizeSettingsOrBuilder getSynchronizeSettingsOrBuilder() {
                SingleFieldBuilderV3<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 50 && (singleFieldBuilderV3 = this.synchronizeSettingsBuilder_) != null) {
                    return (System.SynchronizeSettingsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 50) {
                    return (System.SynchronizeSettings) this.payload_;
                }
                return System.SynchronizeSettings.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> getSynchronizeSettingsFieldBuilder() {
                if (this.synchronizeSettingsBuilder_ == null) {
                    if (this.payloadCase_ != 50) {
                        this.payload_ = System.SynchronizeSettings.getDefaultInstance();
                    }
                    this.synchronizeSettingsBuilder_ = new SingleFieldBuilderV3<>((System.SynchronizeSettings) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 50;
                onChanged();
                return this.synchronizeSettingsBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasKeepAlive() {
                return this.payloadCase_ == 55;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.KeepAlive getKeepAlive() {
                SingleFieldBuilderV3<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> singleFieldBuilderV3 = this.keepAliveBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 55) {
                        return (System.KeepAlive) this.payload_;
                    }
                    return System.KeepAlive.getDefaultInstance();
                }
                if (this.payloadCase_ == 55) {
                    return (System.KeepAlive) singleFieldBuilderV3.getMessage();
                }
                return System.KeepAlive.getDefaultInstance();
            }

            public Builder setKeepAlive(System.KeepAlive keepAlive) {
                SingleFieldBuilderV3<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> singleFieldBuilderV3 = this.keepAliveBuilder_;
                if (singleFieldBuilderV3 == null) {
                    keepAlive.getClass();
                    this.payload_ = keepAlive;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(keepAlive);
                }
                this.payloadCase_ = 55;
                return this;
            }

            public Builder setKeepAlive(System.KeepAlive.Builder builder) {
                SingleFieldBuilderV3<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> singleFieldBuilderV3 = this.keepAliveBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 55;
                return this;
            }

            public Builder mergeKeepAlive(System.KeepAlive keepAlive) {
                SingleFieldBuilderV3<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> singleFieldBuilderV3 = this.keepAliveBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 55 && this.payload_ != System.KeepAlive.getDefaultInstance()) {
                        this.payload_ = System.KeepAlive.newBuilder((System.KeepAlive) this.payload_).mergeFrom(keepAlive).buildPartial();
                    } else {
                        this.payload_ = keepAlive;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 55) {
                    singleFieldBuilderV3.mergeFrom(keepAlive);
                } else {
                    singleFieldBuilderV3.setMessage(keepAlive);
                }
                this.payloadCase_ = 55;
                return this;
            }

            public Builder clearKeepAlive() {
                SingleFieldBuilderV3<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> singleFieldBuilderV3 = this.keepAliveBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 55) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 55) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.KeepAlive.Builder getKeepAliveBuilder() {
                return (System.KeepAlive.Builder) getKeepAliveFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.KeepAliveOrBuilder getKeepAliveOrBuilder() {
                SingleFieldBuilderV3<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 55 && (singleFieldBuilderV3 = this.keepAliveBuilder_) != null) {
                    return (System.KeepAliveOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 55) {
                    return (System.KeepAlive) this.payload_;
                }
                return System.KeepAlive.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> getKeepAliveFieldBuilder() {
                if (this.keepAliveBuilder_ == null) {
                    if (this.payloadCase_ != 55) {
                        this.payload_ = System.KeepAlive.getDefaultInstance();
                    }
                    this.keepAliveBuilder_ = new SingleFieldBuilderV3<>((System.KeepAlive) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 55;
                onChanged();
                return this.keepAliveBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasRemoveDevice() {
                return this.payloadCase_ == 56;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.RemoveDevice getRemoveDevice() {
                SingleFieldBuilderV3<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> singleFieldBuilderV3 = this.removeDeviceBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 56) {
                        return (System.RemoveDevice) this.payload_;
                    }
                    return System.RemoveDevice.getDefaultInstance();
                }
                if (this.payloadCase_ == 56) {
                    return (System.RemoveDevice) singleFieldBuilderV3.getMessage();
                }
                return System.RemoveDevice.getDefaultInstance();
            }

            public Builder setRemoveDevice(System.RemoveDevice removeDevice) {
                SingleFieldBuilderV3<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> singleFieldBuilderV3 = this.removeDeviceBuilder_;
                if (singleFieldBuilderV3 == null) {
                    removeDevice.getClass();
                    this.payload_ = removeDevice;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(removeDevice);
                }
                this.payloadCase_ = 56;
                return this;
            }

            public Builder setRemoveDevice(System.RemoveDevice.Builder builder) {
                SingleFieldBuilderV3<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> singleFieldBuilderV3 = this.removeDeviceBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 56;
                return this;
            }

            public Builder mergeRemoveDevice(System.RemoveDevice removeDevice) {
                SingleFieldBuilderV3<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> singleFieldBuilderV3 = this.removeDeviceBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 56 && this.payload_ != System.RemoveDevice.getDefaultInstance()) {
                        this.payload_ = System.RemoveDevice.newBuilder((System.RemoveDevice) this.payload_).mergeFrom(removeDevice).buildPartial();
                    } else {
                        this.payload_ = removeDevice;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 56) {
                    singleFieldBuilderV3.mergeFrom(removeDevice);
                } else {
                    singleFieldBuilderV3.setMessage(removeDevice);
                }
                this.payloadCase_ = 56;
                return this;
            }

            public Builder clearRemoveDevice() {
                SingleFieldBuilderV3<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> singleFieldBuilderV3 = this.removeDeviceBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 56) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 56) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.RemoveDevice.Builder getRemoveDeviceBuilder() {
                return (System.RemoveDevice.Builder) getRemoveDeviceFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.RemoveDeviceOrBuilder getRemoveDeviceOrBuilder() {
                SingleFieldBuilderV3<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 56 && (singleFieldBuilderV3 = this.removeDeviceBuilder_) != null) {
                    return (System.RemoveDeviceOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 56) {
                    return (System.RemoveDevice) this.payload_;
                }
                return System.RemoveDevice.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> getRemoveDeviceFieldBuilder() {
                if (this.removeDeviceBuilder_ == null) {
                    if (this.payloadCase_ != 56) {
                        this.payload_ = System.RemoveDevice.getDefaultInstance();
                    }
                    this.removeDeviceBuilder_ = new SingleFieldBuilderV3<>((System.RemoveDevice) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 56;
                onChanged();
                return this.removeDeviceBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetUsers() {
                return this.payloadCase_ == 52;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetUsers getGetUsers() {
                SingleFieldBuilderV3<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> singleFieldBuilderV3 = this.getUsersBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 52) {
                        return (System.GetUsers) this.payload_;
                    }
                    return System.GetUsers.getDefaultInstance();
                }
                if (this.payloadCase_ == 52) {
                    return (System.GetUsers) singleFieldBuilderV3.getMessage();
                }
                return System.GetUsers.getDefaultInstance();
            }

            public Builder setGetUsers(System.GetUsers getUsers) {
                SingleFieldBuilderV3<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> singleFieldBuilderV3 = this.getUsersBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getUsers.getClass();
                    this.payload_ = getUsers;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getUsers);
                }
                this.payloadCase_ = 52;
                return this;
            }

            public Builder setGetUsers(System.GetUsers.Builder builder) {
                SingleFieldBuilderV3<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> singleFieldBuilderV3 = this.getUsersBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 52;
                return this;
            }

            public Builder mergeGetUsers(System.GetUsers getUsers) {
                SingleFieldBuilderV3<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> singleFieldBuilderV3 = this.getUsersBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 52 && this.payload_ != System.GetUsers.getDefaultInstance()) {
                        this.payload_ = System.GetUsers.newBuilder((System.GetUsers) this.payload_).mergeFrom(getUsers).buildPartial();
                    } else {
                        this.payload_ = getUsers;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 52) {
                    singleFieldBuilderV3.mergeFrom(getUsers);
                } else {
                    singleFieldBuilderV3.setMessage(getUsers);
                }
                this.payloadCase_ = 52;
                return this;
            }

            public Builder clearGetUsers() {
                SingleFieldBuilderV3<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> singleFieldBuilderV3 = this.getUsersBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 52) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 52) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.GetUsers.Builder getGetUsersBuilder() {
                return (System.GetUsers.Builder) getGetUsersFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetUsersOrBuilder getGetUsersOrBuilder() {
                SingleFieldBuilderV3<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 52 && (singleFieldBuilderV3 = this.getUsersBuilder_) != null) {
                    return (System.GetUsersOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 52) {
                    return (System.GetUsers) this.payload_;
                }
                return System.GetUsers.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> getGetUsersFieldBuilder() {
                if (this.getUsersBuilder_ == null) {
                    if (this.payloadCase_ != 52) {
                        this.payload_ = System.GetUsers.getDefaultInstance();
                    }
                    this.getUsersBuilder_ = new SingleFieldBuilderV3<>((System.GetUsers) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 52;
                onChanged();
                return this.getUsersBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetCurrentUser() {
                return this.payloadCase_ == 54;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetCurrentUser getGetCurrentUser() {
                SingleFieldBuilderV3<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> singleFieldBuilderV3 = this.getCurrentUserBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 54) {
                        return (System.GetCurrentUser) this.payload_;
                    }
                    return System.GetCurrentUser.getDefaultInstance();
                }
                if (this.payloadCase_ == 54) {
                    return (System.GetCurrentUser) singleFieldBuilderV3.getMessage();
                }
                return System.GetCurrentUser.getDefaultInstance();
            }

            public Builder setGetCurrentUser(System.GetCurrentUser getCurrentUser) {
                SingleFieldBuilderV3<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> singleFieldBuilderV3 = this.getCurrentUserBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getCurrentUser.getClass();
                    this.payload_ = getCurrentUser;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getCurrentUser);
                }
                this.payloadCase_ = 54;
                return this;
            }

            public Builder setGetCurrentUser(System.GetCurrentUser.Builder builder) {
                SingleFieldBuilderV3<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> singleFieldBuilderV3 = this.getCurrentUserBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 54;
                return this;
            }

            public Builder mergeGetCurrentUser(System.GetCurrentUser getCurrentUser) {
                SingleFieldBuilderV3<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> singleFieldBuilderV3 = this.getCurrentUserBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 54 && this.payload_ != System.GetCurrentUser.getDefaultInstance()) {
                        this.payload_ = System.GetCurrentUser.newBuilder((System.GetCurrentUser) this.payload_).mergeFrom(getCurrentUser).buildPartial();
                    } else {
                        this.payload_ = getCurrentUser;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 54) {
                    singleFieldBuilderV3.mergeFrom(getCurrentUser);
                } else {
                    singleFieldBuilderV3.setMessage(getCurrentUser);
                }
                this.payloadCase_ = 54;
                return this;
            }

            public Builder clearGetCurrentUser() {
                SingleFieldBuilderV3<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> singleFieldBuilderV3 = this.getCurrentUserBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 54) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 54) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.GetCurrentUser.Builder getGetCurrentUserBuilder() {
                return (System.GetCurrentUser.Builder) getGetCurrentUserFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetCurrentUserOrBuilder getGetCurrentUserOrBuilder() {
                SingleFieldBuilderV3<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 54 && (singleFieldBuilderV3 = this.getCurrentUserBuilder_) != null) {
                    return (System.GetCurrentUserOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 54) {
                    return (System.GetCurrentUser) this.payload_;
                }
                return System.GetCurrentUser.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> getGetCurrentUserFieldBuilder() {
                if (this.getCurrentUserBuilder_ == null) {
                    if (this.payloadCase_ != 54) {
                        this.payload_ = System.GetCurrentUser.getDefaultInstance();
                    }
                    this.getCurrentUserBuilder_ = new SingleFieldBuilderV3<>((System.GetCurrentUser) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 54;
                onChanged();
                return this.getCurrentUserBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSwitchCurrentUser() {
                return this.payloadCase_ == 53;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SwitchCurrentUser getSwitchCurrentUser() {
                SingleFieldBuilderV3<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> singleFieldBuilderV3 = this.switchCurrentUserBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 53) {
                        return (System.SwitchCurrentUser) this.payload_;
                    }
                    return System.SwitchCurrentUser.getDefaultInstance();
                }
                if (this.payloadCase_ == 53) {
                    return (System.SwitchCurrentUser) singleFieldBuilderV3.getMessage();
                }
                return System.SwitchCurrentUser.getDefaultInstance();
            }

            public Builder setSwitchCurrentUser(System.SwitchCurrentUser switchCurrentUser) {
                SingleFieldBuilderV3<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> singleFieldBuilderV3 = this.switchCurrentUserBuilder_;
                if (singleFieldBuilderV3 == null) {
                    switchCurrentUser.getClass();
                    this.payload_ = switchCurrentUser;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(switchCurrentUser);
                }
                this.payloadCase_ = 53;
                return this;
            }

            public Builder setSwitchCurrentUser(System.SwitchCurrentUser.Builder builder) {
                SingleFieldBuilderV3<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> singleFieldBuilderV3 = this.switchCurrentUserBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 53;
                return this;
            }

            public Builder mergeSwitchCurrentUser(System.SwitchCurrentUser switchCurrentUser) {
                SingleFieldBuilderV3<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> singleFieldBuilderV3 = this.switchCurrentUserBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 53 && this.payload_ != System.SwitchCurrentUser.getDefaultInstance()) {
                        this.payload_ = System.SwitchCurrentUser.newBuilder((System.SwitchCurrentUser) this.payload_).mergeFrom(switchCurrentUser).buildPartial();
                    } else {
                        this.payload_ = switchCurrentUser;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 53) {
                    singleFieldBuilderV3.mergeFrom(switchCurrentUser);
                } else {
                    singleFieldBuilderV3.setMessage(switchCurrentUser);
                }
                this.payloadCase_ = 53;
                return this;
            }

            public Builder clearSwitchCurrentUser() {
                SingleFieldBuilderV3<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> singleFieldBuilderV3 = this.switchCurrentUserBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 53) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 53) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.SwitchCurrentUser.Builder getSwitchCurrentUserBuilder() {
                return (System.SwitchCurrentUser.Builder) getSwitchCurrentUserFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SwitchCurrentUserOrBuilder getSwitchCurrentUserOrBuilder() {
                SingleFieldBuilderV3<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 53 && (singleFieldBuilderV3 = this.switchCurrentUserBuilder_) != null) {
                    return (System.SwitchCurrentUserOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 53) {
                    return (System.SwitchCurrentUser) this.payload_;
                }
                return System.SwitchCurrentUser.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> getSwitchCurrentUserFieldBuilder() {
                if (this.switchCurrentUserBuilder_ == null) {
                    if (this.payloadCase_ != 53) {
                        this.payload_ = System.SwitchCurrentUser.getDefaultInstance();
                    }
                    this.switchCurrentUserBuilder_ = new SingleFieldBuilderV3<>((System.SwitchCurrentUser) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 53;
                onChanged();
                return this.switchCurrentUserBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetLocales() {
                return this.payloadCase_ == 57;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetLocales getGetLocales() {
                SingleFieldBuilderV3<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> singleFieldBuilderV3 = this.getLocalesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 57) {
                        return (System.GetLocales) this.payload_;
                    }
                    return System.GetLocales.getDefaultInstance();
                }
                if (this.payloadCase_ == 57) {
                    return (System.GetLocales) singleFieldBuilderV3.getMessage();
                }
                return System.GetLocales.getDefaultInstance();
            }

            public Builder setGetLocales(System.GetLocales getLocales) {
                SingleFieldBuilderV3<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> singleFieldBuilderV3 = this.getLocalesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getLocales.getClass();
                    this.payload_ = getLocales;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getLocales);
                }
                this.payloadCase_ = 57;
                return this;
            }

            public Builder setGetLocales(System.GetLocales.Builder builder) {
                SingleFieldBuilderV3<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> singleFieldBuilderV3 = this.getLocalesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 57;
                return this;
            }

            public Builder mergeGetLocales(System.GetLocales getLocales) {
                SingleFieldBuilderV3<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> singleFieldBuilderV3 = this.getLocalesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 57 && this.payload_ != System.GetLocales.getDefaultInstance()) {
                        this.payload_ = System.GetLocales.newBuilder((System.GetLocales) this.payload_).mergeFrom(getLocales).buildPartial();
                    } else {
                        this.payload_ = getLocales;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 57) {
                    singleFieldBuilderV3.mergeFrom(getLocales);
                } else {
                    singleFieldBuilderV3.setMessage(getLocales);
                }
                this.payloadCase_ = 57;
                return this;
            }

            public Builder clearGetLocales() {
                SingleFieldBuilderV3<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> singleFieldBuilderV3 = this.getLocalesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 57) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 57) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.GetLocales.Builder getGetLocalesBuilder() {
                return (System.GetLocales.Builder) getGetLocalesFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetLocalesOrBuilder getGetLocalesOrBuilder() {
                SingleFieldBuilderV3<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 57 && (singleFieldBuilderV3 = this.getLocalesBuilder_) != null) {
                    return (System.GetLocalesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 57) {
                    return (System.GetLocales) this.payload_;
                }
                return System.GetLocales.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> getGetLocalesFieldBuilder() {
                if (this.getLocalesBuilder_ == null) {
                    if (this.payloadCase_ != 57) {
                        this.payload_ = System.GetLocales.getDefaultInstance();
                    }
                    this.getLocalesBuilder_ = new SingleFieldBuilderV3<>((System.GetLocales) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 57;
                onChanged();
                return this.getLocalesBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSetLocale() {
                return this.payloadCase_ == 58;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SetLocale getSetLocale() {
                SingleFieldBuilderV3<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> singleFieldBuilderV3 = this.setLocaleBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 58) {
                        return (System.SetLocale) this.payload_;
                    }
                    return System.SetLocale.getDefaultInstance();
                }
                if (this.payloadCase_ == 58) {
                    return (System.SetLocale) singleFieldBuilderV3.getMessage();
                }
                return System.SetLocale.getDefaultInstance();
            }

            public Builder setSetLocale(System.SetLocale setLocale) {
                SingleFieldBuilderV3<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> singleFieldBuilderV3 = this.setLocaleBuilder_;
                if (singleFieldBuilderV3 == null) {
                    setLocale.getClass();
                    this.payload_ = setLocale;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(setLocale);
                }
                this.payloadCase_ = 58;
                return this;
            }

            public Builder setSetLocale(System.SetLocale.Builder builder) {
                SingleFieldBuilderV3<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> singleFieldBuilderV3 = this.setLocaleBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 58;
                return this;
            }

            public Builder mergeSetLocale(System.SetLocale setLocale) {
                SingleFieldBuilderV3<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> singleFieldBuilderV3 = this.setLocaleBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 58 && this.payload_ != System.SetLocale.getDefaultInstance()) {
                        this.payload_ = System.SetLocale.newBuilder((System.SetLocale) this.payload_).mergeFrom(setLocale).buildPartial();
                    } else {
                        this.payload_ = setLocale;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 58) {
                    singleFieldBuilderV3.mergeFrom(setLocale);
                } else {
                    singleFieldBuilderV3.setMessage(setLocale);
                }
                this.payloadCase_ = 58;
                return this;
            }

            public Builder clearSetLocale() {
                SingleFieldBuilderV3<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> singleFieldBuilderV3 = this.setLocaleBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 58) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 58) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.SetLocale.Builder getSetLocaleBuilder() {
                return (System.SetLocale.Builder) getSetLocaleFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SetLocaleOrBuilder getSetLocaleOrBuilder() {
                SingleFieldBuilderV3<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 58 && (singleFieldBuilderV3 = this.setLocaleBuilder_) != null) {
                    return (System.SetLocaleOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 58) {
                    return (System.SetLocale) this.payload_;
                }
                return System.SetLocale.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> getSetLocaleFieldBuilder() {
                if (this.setLocaleBuilder_ == null) {
                    if (this.payloadCase_ != 58) {
                        this.payload_ = System.SetLocale.getDefaultInstance();
                    }
                    this.setLocaleBuilder_ = new SingleFieldBuilderV3<>((System.SetLocale) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 58;
                onChanged();
                return this.setLocaleBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasLaunchApp() {
                return this.payloadCase_ == 59;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.LaunchApp getLaunchApp() {
                SingleFieldBuilderV3<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> singleFieldBuilderV3 = this.launchAppBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 59) {
                        return (System.LaunchApp) this.payload_;
                    }
                    return System.LaunchApp.getDefaultInstance();
                }
                if (this.payloadCase_ == 59) {
                    return (System.LaunchApp) singleFieldBuilderV3.getMessage();
                }
                return System.LaunchApp.getDefaultInstance();
            }

            public Builder setLaunchApp(System.LaunchApp launchApp) {
                SingleFieldBuilderV3<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> singleFieldBuilderV3 = this.launchAppBuilder_;
                if (singleFieldBuilderV3 == null) {
                    launchApp.getClass();
                    this.payload_ = launchApp;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(launchApp);
                }
                this.payloadCase_ = 59;
                return this;
            }

            public Builder setLaunchApp(System.LaunchApp.Builder builder) {
                SingleFieldBuilderV3<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> singleFieldBuilderV3 = this.launchAppBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 59;
                return this;
            }

            public Builder mergeLaunchApp(System.LaunchApp launchApp) {
                SingleFieldBuilderV3<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> singleFieldBuilderV3 = this.launchAppBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 59 && this.payload_ != System.LaunchApp.getDefaultInstance()) {
                        this.payload_ = System.LaunchApp.newBuilder((System.LaunchApp) this.payload_).mergeFrom(launchApp).buildPartial();
                    } else {
                        this.payload_ = launchApp;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 59) {
                    singleFieldBuilderV3.mergeFrom(launchApp);
                } else {
                    singleFieldBuilderV3.setMessage(launchApp);
                }
                this.payloadCase_ = 59;
                return this;
            }

            public Builder clearLaunchApp() {
                SingleFieldBuilderV3<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> singleFieldBuilderV3 = this.launchAppBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 59) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 59) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public System.LaunchApp.Builder getLaunchAppBuilder() {
                return (System.LaunchApp.Builder) getLaunchAppFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.LaunchAppOrBuilder getLaunchAppOrBuilder() {
                SingleFieldBuilderV3<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 59 && (singleFieldBuilderV3 = this.launchAppBuilder_) != null) {
                    return (System.LaunchAppOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 59) {
                    return (System.LaunchApp) this.payload_;
                }
                return System.LaunchApp.getDefaultInstance();
            }

            private SingleFieldBuilderV3<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> getLaunchAppFieldBuilder() {
                if (this.launchAppBuilder_ == null) {
                    if (this.payloadCase_ != 59) {
                        this.payload_ = System.LaunchApp.getDefaultInstance();
                    }
                    this.launchAppBuilder_ = new SingleFieldBuilderV3<>((System.LaunchApp) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 59;
                onChanged();
                return this.launchAppBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasUpgradeTransport() {
                return this.payloadCase_ == 30;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Transport.UpgradeTransport getUpgradeTransport() {
                SingleFieldBuilderV3<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> singleFieldBuilderV3 = this.upgradeTransportBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 30) {
                        return (Transport.UpgradeTransport) this.payload_;
                    }
                    return Transport.UpgradeTransport.getDefaultInstance();
                }
                if (this.payloadCase_ == 30) {
                    return (Transport.UpgradeTransport) singleFieldBuilderV3.getMessage();
                }
                return Transport.UpgradeTransport.getDefaultInstance();
            }

            public Builder setUpgradeTransport(Transport.UpgradeTransport upgradeTransport) {
                SingleFieldBuilderV3<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> singleFieldBuilderV3 = this.upgradeTransportBuilder_;
                if (singleFieldBuilderV3 == null) {
                    upgradeTransport.getClass();
                    this.payload_ = upgradeTransport;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(upgradeTransport);
                }
                this.payloadCase_ = 30;
                return this;
            }

            public Builder setUpgradeTransport(Transport.UpgradeTransport.Builder builder) {
                SingleFieldBuilderV3<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> singleFieldBuilderV3 = this.upgradeTransportBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 30;
                return this;
            }

            public Builder mergeUpgradeTransport(Transport.UpgradeTransport upgradeTransport) {
                SingleFieldBuilderV3<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> singleFieldBuilderV3 = this.upgradeTransportBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 30 && this.payload_ != Transport.UpgradeTransport.getDefaultInstance()) {
                        this.payload_ = Transport.UpgradeTransport.newBuilder((Transport.UpgradeTransport) this.payload_).mergeFrom(upgradeTransport).buildPartial();
                    } else {
                        this.payload_ = upgradeTransport;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 30) {
                    singleFieldBuilderV3.mergeFrom(upgradeTransport);
                } else {
                    singleFieldBuilderV3.setMessage(upgradeTransport);
                }
                this.payloadCase_ = 30;
                return this;
            }

            public Builder clearUpgradeTransport() {
                SingleFieldBuilderV3<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> singleFieldBuilderV3 = this.upgradeTransportBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 30) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 30) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Transport.UpgradeTransport.Builder getUpgradeTransportBuilder() {
                return (Transport.UpgradeTransport.Builder) getUpgradeTransportFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Transport.UpgradeTransportOrBuilder getUpgradeTransportOrBuilder() {
                SingleFieldBuilderV3<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 30 && (singleFieldBuilderV3 = this.upgradeTransportBuilder_) != null) {
                    return (Transport.UpgradeTransportOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 30) {
                    return (Transport.UpgradeTransport) this.payload_;
                }
                return Transport.UpgradeTransport.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> getUpgradeTransportFieldBuilder() {
                if (this.upgradeTransportBuilder_ == null) {
                    if (this.payloadCase_ != 30) {
                        this.payload_ = Transport.UpgradeTransport.getDefaultInstance();
                    }
                    this.upgradeTransportBuilder_ = new SingleFieldBuilderV3<>((Transport.UpgradeTransport) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 30;
                onChanged();
                return this.upgradeTransportBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSwitchTransport() {
                return this.payloadCase_ == 31;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Transport.SwitchTransport getSwitchTransport() {
                SingleFieldBuilderV3<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> singleFieldBuilderV3 = this.switchTransportBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 31) {
                        return (Transport.SwitchTransport) this.payload_;
                    }
                    return Transport.SwitchTransport.getDefaultInstance();
                }
                if (this.payloadCase_ == 31) {
                    return (Transport.SwitchTransport) singleFieldBuilderV3.getMessage();
                }
                return Transport.SwitchTransport.getDefaultInstance();
            }

            public Builder setSwitchTransport(Transport.SwitchTransport switchTransport) {
                SingleFieldBuilderV3<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> singleFieldBuilderV3 = this.switchTransportBuilder_;
                if (singleFieldBuilderV3 == null) {
                    switchTransport.getClass();
                    this.payload_ = switchTransport;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(switchTransport);
                }
                this.payloadCase_ = 31;
                return this;
            }

            public Builder setSwitchTransport(Transport.SwitchTransport.Builder builder) {
                SingleFieldBuilderV3<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> singleFieldBuilderV3 = this.switchTransportBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 31;
                return this;
            }

            public Builder mergeSwitchTransport(Transport.SwitchTransport switchTransport) {
                SingleFieldBuilderV3<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> singleFieldBuilderV3 = this.switchTransportBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 31 && this.payload_ != Transport.SwitchTransport.getDefaultInstance()) {
                        this.payload_ = Transport.SwitchTransport.newBuilder((Transport.SwitchTransport) this.payload_).mergeFrom(switchTransport).buildPartial();
                    } else {
                        this.payload_ = switchTransport;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 31) {
                    singleFieldBuilderV3.mergeFrom(switchTransport);
                } else {
                    singleFieldBuilderV3.setMessage(switchTransport);
                }
                this.payloadCase_ = 31;
                return this;
            }

            public Builder clearSwitchTransport() {
                SingleFieldBuilderV3<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> singleFieldBuilderV3 = this.switchTransportBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 31) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 31) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Transport.SwitchTransport.Builder getSwitchTransportBuilder() {
                return (Transport.SwitchTransport.Builder) getSwitchTransportFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Transport.SwitchTransportOrBuilder getSwitchTransportOrBuilder() {
                SingleFieldBuilderV3<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 31 && (singleFieldBuilderV3 = this.switchTransportBuilder_) != null) {
                    return (Transport.SwitchTransportOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 31) {
                    return (Transport.SwitchTransport) this.payload_;
                }
                return Transport.SwitchTransport.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> getSwitchTransportFieldBuilder() {
                if (this.switchTransportBuilder_ == null) {
                    if (this.payloadCase_ != 31) {
                        this.payload_ = Transport.SwitchTransport.getDefaultInstance();
                    }
                    this.switchTransportBuilder_ = new SingleFieldBuilderV3<>((Transport.SwitchTransport) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 31;
                onChanged();
                return this.switchTransportBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetCentralInformation() {
                return this.payloadCase_ == 103;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Central.GetCentralInformation getGetCentralInformation() {
                SingleFieldBuilderV3<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> singleFieldBuilderV3 = this.getCentralInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 103) {
                        return (Central.GetCentralInformation) this.payload_;
                    }
                    return Central.GetCentralInformation.getDefaultInstance();
                }
                if (this.payloadCase_ == 103) {
                    return (Central.GetCentralInformation) singleFieldBuilderV3.getMessage();
                }
                return Central.GetCentralInformation.getDefaultInstance();
            }

            public Builder setGetCentralInformation(Central.GetCentralInformation getCentralInformation) {
                SingleFieldBuilderV3<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> singleFieldBuilderV3 = this.getCentralInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getCentralInformation.getClass();
                    this.payload_ = getCentralInformation;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getCentralInformation);
                }
                this.payloadCase_ = 103;
                return this;
            }

            public Builder setGetCentralInformation(Central.GetCentralInformation.Builder builder) {
                SingleFieldBuilderV3<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> singleFieldBuilderV3 = this.getCentralInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 103;
                return this;
            }

            public Builder mergeGetCentralInformation(Central.GetCentralInformation getCentralInformation) {
                SingleFieldBuilderV3<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> singleFieldBuilderV3 = this.getCentralInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 103 && this.payload_ != Central.GetCentralInformation.getDefaultInstance()) {
                        this.payload_ = Central.GetCentralInformation.newBuilder((Central.GetCentralInformation) this.payload_).mergeFrom(getCentralInformation).buildPartial();
                    } else {
                        this.payload_ = getCentralInformation;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 103) {
                    singleFieldBuilderV3.mergeFrom(getCentralInformation);
                } else {
                    singleFieldBuilderV3.setMessage(getCentralInformation);
                }
                this.payloadCase_ = 103;
                return this;
            }

            public Builder clearGetCentralInformation() {
                SingleFieldBuilderV3<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> singleFieldBuilderV3 = this.getCentralInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 103) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 103) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Central.GetCentralInformation.Builder getGetCentralInformationBuilder() {
                return (Central.GetCentralInformation.Builder) getGetCentralInformationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Central.GetCentralInformationOrBuilder getGetCentralInformationOrBuilder() {
                SingleFieldBuilderV3<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 103 && (singleFieldBuilderV3 = this.getCentralInformationBuilder_) != null) {
                    return (Central.GetCentralInformationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 103) {
                    return (Central.GetCentralInformation) this.payload_;
                }
                return Central.GetCentralInformation.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> getGetCentralInformationFieldBuilder() {
                if (this.getCentralInformationBuilder_ == null) {
                    if (this.payloadCase_ != 103) {
                        this.payload_ = Central.GetCentralInformation.getDefaultInstance();
                    }
                    this.getCentralInformationBuilder_ = new SingleFieldBuilderV3<>((Central.GetCentralInformation) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 103;
                onChanged();
                return this.getCentralInformationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetDeviceInformation() {
                return this.payloadCase_ == 20;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceInformation getGetDeviceInformation() {
                SingleFieldBuilderV3<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> singleFieldBuilderV3 = this.getDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 20) {
                        return (Device.GetDeviceInformation) this.payload_;
                    }
                    return Device.GetDeviceInformation.getDefaultInstance();
                }
                if (this.payloadCase_ == 20) {
                    return (Device.GetDeviceInformation) singleFieldBuilderV3.getMessage();
                }
                return Device.GetDeviceInformation.getDefaultInstance();
            }

            public Builder setGetDeviceInformation(Device.GetDeviceInformation getDeviceInformation) {
                SingleFieldBuilderV3<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> singleFieldBuilderV3 = this.getDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getDeviceInformation.getClass();
                    this.payload_ = getDeviceInformation;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getDeviceInformation);
                }
                this.payloadCase_ = 20;
                return this;
            }

            public Builder setGetDeviceInformation(Device.GetDeviceInformation.Builder builder) {
                SingleFieldBuilderV3<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> singleFieldBuilderV3 = this.getDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 20;
                return this;
            }

            public Builder mergeGetDeviceInformation(Device.GetDeviceInformation getDeviceInformation) {
                SingleFieldBuilderV3<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> singleFieldBuilderV3 = this.getDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 20 && this.payload_ != Device.GetDeviceInformation.getDefaultInstance()) {
                        this.payload_ = Device.GetDeviceInformation.newBuilder((Device.GetDeviceInformation) this.payload_).mergeFrom(getDeviceInformation).buildPartial();
                    } else {
                        this.payload_ = getDeviceInformation;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 20) {
                    singleFieldBuilderV3.mergeFrom(getDeviceInformation);
                } else {
                    singleFieldBuilderV3.setMessage(getDeviceInformation);
                }
                this.payloadCase_ = 20;
                return this;
            }

            public Builder clearGetDeviceInformation() {
                SingleFieldBuilderV3<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> singleFieldBuilderV3 = this.getDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 20) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 20) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.GetDeviceInformation.Builder getGetDeviceInformationBuilder() {
                return (Device.GetDeviceInformation.Builder) getGetDeviceInformationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceInformationOrBuilder getGetDeviceInformationOrBuilder() {
                SingleFieldBuilderV3<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 20 && (singleFieldBuilderV3 = this.getDeviceInformationBuilder_) != null) {
                    return (Device.GetDeviceInformationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 20) {
                    return (Device.GetDeviceInformation) this.payload_;
                }
                return Device.GetDeviceInformation.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> getGetDeviceInformationFieldBuilder() {
                if (this.getDeviceInformationBuilder_ == null) {
                    if (this.payloadCase_ != 20) {
                        this.payload_ = Device.GetDeviceInformation.getDefaultInstance();
                    }
                    this.getDeviceInformationBuilder_ = new SingleFieldBuilderV3<>((Device.GetDeviceInformation) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 20;
                onChanged();
                return this.getDeviceInformationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetDeviceConfiguration() {
                return this.payloadCase_ == 21;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceConfiguration getGetDeviceConfiguration() {
                SingleFieldBuilderV3<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.getDeviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 21) {
                        return (Device.GetDeviceConfiguration) this.payload_;
                    }
                    return Device.GetDeviceConfiguration.getDefaultInstance();
                }
                if (this.payloadCase_ == 21) {
                    return (Device.GetDeviceConfiguration) singleFieldBuilderV3.getMessage();
                }
                return Device.GetDeviceConfiguration.getDefaultInstance();
            }

            public Builder setGetDeviceConfiguration(Device.GetDeviceConfiguration getDeviceConfiguration) {
                SingleFieldBuilderV3<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.getDeviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getDeviceConfiguration.getClass();
                    this.payload_ = getDeviceConfiguration;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getDeviceConfiguration);
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder setGetDeviceConfiguration(Device.GetDeviceConfiguration.Builder builder) {
                SingleFieldBuilderV3<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.getDeviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder mergeGetDeviceConfiguration(Device.GetDeviceConfiguration getDeviceConfiguration) {
                SingleFieldBuilderV3<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.getDeviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 21 && this.payload_ != Device.GetDeviceConfiguration.getDefaultInstance()) {
                        this.payload_ = Device.GetDeviceConfiguration.newBuilder((Device.GetDeviceConfiguration) this.payload_).mergeFrom(getDeviceConfiguration).buildPartial();
                    } else {
                        this.payload_ = getDeviceConfiguration;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 21) {
                    singleFieldBuilderV3.mergeFrom(getDeviceConfiguration);
                } else {
                    singleFieldBuilderV3.setMessage(getDeviceConfiguration);
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder clearGetDeviceConfiguration() {
                SingleFieldBuilderV3<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.getDeviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 21) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 21) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.GetDeviceConfiguration.Builder getGetDeviceConfigurationBuilder() {
                return (Device.GetDeviceConfiguration.Builder) getGetDeviceConfigurationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceConfigurationOrBuilder getGetDeviceConfigurationOrBuilder() {
                SingleFieldBuilderV3<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 21 && (singleFieldBuilderV3 = this.getDeviceConfigurationBuilder_) != null) {
                    return (Device.GetDeviceConfigurationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 21) {
                    return (Device.GetDeviceConfiguration) this.payload_;
                }
                return Device.GetDeviceConfiguration.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> getGetDeviceConfigurationFieldBuilder() {
                if (this.getDeviceConfigurationBuilder_ == null) {
                    if (this.payloadCase_ != 21) {
                        this.payload_ = Device.GetDeviceConfiguration.getDefaultInstance();
                    }
                    this.getDeviceConfigurationBuilder_ = new SingleFieldBuilderV3<>((Device.GetDeviceConfiguration) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 21;
                onChanged();
                return this.getDeviceConfigurationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasOverrideAssistant() {
                return this.payloadCase_ == 22;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.OverrideAssistant getOverrideAssistant() {
                SingleFieldBuilderV3<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> singleFieldBuilderV3 = this.overrideAssistantBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 22) {
                        return (Device.OverrideAssistant) this.payload_;
                    }
                    return Device.OverrideAssistant.getDefaultInstance();
                }
                if (this.payloadCase_ == 22) {
                    return (Device.OverrideAssistant) singleFieldBuilderV3.getMessage();
                }
                return Device.OverrideAssistant.getDefaultInstance();
            }

            public Builder setOverrideAssistant(Device.OverrideAssistant overrideAssistant) {
                SingleFieldBuilderV3<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> singleFieldBuilderV3 = this.overrideAssistantBuilder_;
                if (singleFieldBuilderV3 == null) {
                    overrideAssistant.getClass();
                    this.payload_ = overrideAssistant;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(overrideAssistant);
                }
                this.payloadCase_ = 22;
                return this;
            }

            public Builder setOverrideAssistant(Device.OverrideAssistant.Builder builder) {
                SingleFieldBuilderV3<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> singleFieldBuilderV3 = this.overrideAssistantBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 22;
                return this;
            }

            public Builder mergeOverrideAssistant(Device.OverrideAssistant overrideAssistant) {
                SingleFieldBuilderV3<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> singleFieldBuilderV3 = this.overrideAssistantBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 22 && this.payload_ != Device.OverrideAssistant.getDefaultInstance()) {
                        this.payload_ = Device.OverrideAssistant.newBuilder((Device.OverrideAssistant) this.payload_).mergeFrom(overrideAssistant).buildPartial();
                    } else {
                        this.payload_ = overrideAssistant;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 22) {
                    singleFieldBuilderV3.mergeFrom(overrideAssistant);
                } else {
                    singleFieldBuilderV3.setMessage(overrideAssistant);
                }
                this.payloadCase_ = 22;
                return this;
            }

            public Builder clearOverrideAssistant() {
                SingleFieldBuilderV3<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> singleFieldBuilderV3 = this.overrideAssistantBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 22) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 22) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.OverrideAssistant.Builder getOverrideAssistantBuilder() {
                return (Device.OverrideAssistant.Builder) getOverrideAssistantFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.OverrideAssistantOrBuilder getOverrideAssistantOrBuilder() {
                SingleFieldBuilderV3<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 22 && (singleFieldBuilderV3 = this.overrideAssistantBuilder_) != null) {
                    return (Device.OverrideAssistantOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 22) {
                    return (Device.OverrideAssistant) this.payload_;
                }
                return Device.OverrideAssistant.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> getOverrideAssistantFieldBuilder() {
                if (this.overrideAssistantBuilder_ == null) {
                    if (this.payloadCase_ != 22) {
                        this.payload_ = Device.OverrideAssistant.getDefaultInstance();
                    }
                    this.overrideAssistantBuilder_ = new SingleFieldBuilderV3<>((Device.OverrideAssistant) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 22;
                onChanged();
                return this.overrideAssistantBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasStartSetup() {
                return this.payloadCase_ == 23;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.StartSetup getStartSetup() {
                SingleFieldBuilderV3<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> singleFieldBuilderV3 = this.startSetupBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 23) {
                        return (Device.StartSetup) this.payload_;
                    }
                    return Device.StartSetup.getDefaultInstance();
                }
                if (this.payloadCase_ == 23) {
                    return (Device.StartSetup) singleFieldBuilderV3.getMessage();
                }
                return Device.StartSetup.getDefaultInstance();
            }

            public Builder setStartSetup(Device.StartSetup startSetup) {
                SingleFieldBuilderV3<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> singleFieldBuilderV3 = this.startSetupBuilder_;
                if (singleFieldBuilderV3 == null) {
                    startSetup.getClass();
                    this.payload_ = startSetup;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(startSetup);
                }
                this.payloadCase_ = 23;
                return this;
            }

            public Builder setStartSetup(Device.StartSetup.Builder builder) {
                SingleFieldBuilderV3<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> singleFieldBuilderV3 = this.startSetupBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 23;
                return this;
            }

            public Builder mergeStartSetup(Device.StartSetup startSetup) {
                SingleFieldBuilderV3<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> singleFieldBuilderV3 = this.startSetupBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 23 && this.payload_ != Device.StartSetup.getDefaultInstance()) {
                        this.payload_ = Device.StartSetup.newBuilder((Device.StartSetup) this.payload_).mergeFrom(startSetup).buildPartial();
                    } else {
                        this.payload_ = startSetup;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 23) {
                    singleFieldBuilderV3.mergeFrom(startSetup);
                } else {
                    singleFieldBuilderV3.setMessage(startSetup);
                }
                this.payloadCase_ = 23;
                return this;
            }

            public Builder clearStartSetup() {
                SingleFieldBuilderV3<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> singleFieldBuilderV3 = this.startSetupBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 23) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 23) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.StartSetup.Builder getStartSetupBuilder() {
                return (Device.StartSetup.Builder) getStartSetupFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.StartSetupOrBuilder getStartSetupOrBuilder() {
                SingleFieldBuilderV3<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 23 && (singleFieldBuilderV3 = this.startSetupBuilder_) != null) {
                    return (Device.StartSetupOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 23) {
                    return (Device.StartSetup) this.payload_;
                }
                return Device.StartSetup.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> getStartSetupFieldBuilder() {
                if (this.startSetupBuilder_ == null) {
                    if (this.payloadCase_ != 23) {
                        this.payload_ = Device.StartSetup.getDefaultInstance();
                    }
                    this.startSetupBuilder_ = new SingleFieldBuilderV3<>((Device.StartSetup) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 23;
                onChanged();
                return this.startSetupBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasCompleteSetup() {
                return this.payloadCase_ == 24;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.CompleteSetup getCompleteSetup() {
                SingleFieldBuilderV3<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> singleFieldBuilderV3 = this.completeSetupBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 24) {
                        return (Device.CompleteSetup) this.payload_;
                    }
                    return Device.CompleteSetup.getDefaultInstance();
                }
                if (this.payloadCase_ == 24) {
                    return (Device.CompleteSetup) singleFieldBuilderV3.getMessage();
                }
                return Device.CompleteSetup.getDefaultInstance();
            }

            public Builder setCompleteSetup(Device.CompleteSetup completeSetup) {
                SingleFieldBuilderV3<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> singleFieldBuilderV3 = this.completeSetupBuilder_;
                if (singleFieldBuilderV3 == null) {
                    completeSetup.getClass();
                    this.payload_ = completeSetup;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(completeSetup);
                }
                this.payloadCase_ = 24;
                return this;
            }

            public Builder setCompleteSetup(Device.CompleteSetup.Builder builder) {
                SingleFieldBuilderV3<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> singleFieldBuilderV3 = this.completeSetupBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 24;
                return this;
            }

            public Builder mergeCompleteSetup(Device.CompleteSetup completeSetup) {
                SingleFieldBuilderV3<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> singleFieldBuilderV3 = this.completeSetupBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 24 && this.payload_ != Device.CompleteSetup.getDefaultInstance()) {
                        this.payload_ = Device.CompleteSetup.newBuilder((Device.CompleteSetup) this.payload_).mergeFrom(completeSetup).buildPartial();
                    } else {
                        this.payload_ = completeSetup;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 24) {
                    singleFieldBuilderV3.mergeFrom(completeSetup);
                } else {
                    singleFieldBuilderV3.setMessage(completeSetup);
                }
                this.payloadCase_ = 24;
                return this;
            }

            public Builder clearCompleteSetup() {
                SingleFieldBuilderV3<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> singleFieldBuilderV3 = this.completeSetupBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 24) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 24) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.CompleteSetup.Builder getCompleteSetupBuilder() {
                return (Device.CompleteSetup.Builder) getCompleteSetupFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.CompleteSetupOrBuilder getCompleteSetupOrBuilder() {
                SingleFieldBuilderV3<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 24 && (singleFieldBuilderV3 = this.completeSetupBuilder_) != null) {
                    return (Device.CompleteSetupOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 24) {
                    return (Device.CompleteSetup) this.payload_;
                }
                return Device.CompleteSetup.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> getCompleteSetupFieldBuilder() {
                if (this.completeSetupBuilder_ == null) {
                    if (this.payloadCase_ != 24) {
                        this.payload_ = Device.CompleteSetup.getDefaultInstance();
                    }
                    this.completeSetupBuilder_ = new SingleFieldBuilderV3<>((Device.CompleteSetup) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 24;
                onChanged();
                return this.completeSetupBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasNotifyDeviceConfiguration() {
                return this.payloadCase_ == 25;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.NotifyDeviceConfiguration getNotifyDeviceConfiguration() {
                SingleFieldBuilderV3<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.notifyDeviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 25) {
                        return (Device.NotifyDeviceConfiguration) this.payload_;
                    }
                    return Device.NotifyDeviceConfiguration.getDefaultInstance();
                }
                if (this.payloadCase_ == 25) {
                    return (Device.NotifyDeviceConfiguration) singleFieldBuilderV3.getMessage();
                }
                return Device.NotifyDeviceConfiguration.getDefaultInstance();
            }

            public Builder setNotifyDeviceConfiguration(Device.NotifyDeviceConfiguration notifyDeviceConfiguration) {
                SingleFieldBuilderV3<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.notifyDeviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    notifyDeviceConfiguration.getClass();
                    this.payload_ = notifyDeviceConfiguration;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(notifyDeviceConfiguration);
                }
                this.payloadCase_ = 25;
                return this;
            }

            public Builder setNotifyDeviceConfiguration(Device.NotifyDeviceConfiguration.Builder builder) {
                SingleFieldBuilderV3<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.notifyDeviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 25;
                return this;
            }

            public Builder mergeNotifyDeviceConfiguration(Device.NotifyDeviceConfiguration notifyDeviceConfiguration) {
                SingleFieldBuilderV3<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.notifyDeviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 25 && this.payload_ != Device.NotifyDeviceConfiguration.getDefaultInstance()) {
                        this.payload_ = Device.NotifyDeviceConfiguration.newBuilder((Device.NotifyDeviceConfiguration) this.payload_).mergeFrom(notifyDeviceConfiguration).buildPartial();
                    } else {
                        this.payload_ = notifyDeviceConfiguration;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 25) {
                    singleFieldBuilderV3.mergeFrom(notifyDeviceConfiguration);
                } else {
                    singleFieldBuilderV3.setMessage(notifyDeviceConfiguration);
                }
                this.payloadCase_ = 25;
                return this;
            }

            public Builder clearNotifyDeviceConfiguration() {
                SingleFieldBuilderV3<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.notifyDeviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 25) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 25) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.NotifyDeviceConfiguration.Builder getNotifyDeviceConfigurationBuilder() {
                return (Device.NotifyDeviceConfiguration.Builder) getNotifyDeviceConfigurationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.NotifyDeviceConfigurationOrBuilder getNotifyDeviceConfigurationOrBuilder() {
                SingleFieldBuilderV3<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 25 && (singleFieldBuilderV3 = this.notifyDeviceConfigurationBuilder_) != null) {
                    return (Device.NotifyDeviceConfigurationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 25) {
                    return (Device.NotifyDeviceConfiguration) this.payload_;
                }
                return Device.NotifyDeviceConfiguration.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> getNotifyDeviceConfigurationFieldBuilder() {
                if (this.notifyDeviceConfigurationBuilder_ == null) {
                    if (this.payloadCase_ != 25) {
                        this.payload_ = Device.NotifyDeviceConfiguration.getDefaultInstance();
                    }
                    this.notifyDeviceConfigurationBuilder_ = new SingleFieldBuilderV3<>((Device.NotifyDeviceConfiguration) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 25;
                onChanged();
                return this.notifyDeviceConfigurationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasUpdateDeviceInformation() {
                return this.payloadCase_ == 26;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.UpdateDeviceInformation getUpdateDeviceInformation() {
                SingleFieldBuilderV3<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> singleFieldBuilderV3 = this.updateDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 26) {
                        return (Device.UpdateDeviceInformation) this.payload_;
                    }
                    return Device.UpdateDeviceInformation.getDefaultInstance();
                }
                if (this.payloadCase_ == 26) {
                    return (Device.UpdateDeviceInformation) singleFieldBuilderV3.getMessage();
                }
                return Device.UpdateDeviceInformation.getDefaultInstance();
            }

            public Builder setUpdateDeviceInformation(Device.UpdateDeviceInformation updateDeviceInformation) {
                SingleFieldBuilderV3<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> singleFieldBuilderV3 = this.updateDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    updateDeviceInformation.getClass();
                    this.payload_ = updateDeviceInformation;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(updateDeviceInformation);
                }
                this.payloadCase_ = 26;
                return this;
            }

            public Builder setUpdateDeviceInformation(Device.UpdateDeviceInformation.Builder builder) {
                SingleFieldBuilderV3<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> singleFieldBuilderV3 = this.updateDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 26;
                return this;
            }

            public Builder mergeUpdateDeviceInformation(Device.UpdateDeviceInformation updateDeviceInformation) {
                SingleFieldBuilderV3<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> singleFieldBuilderV3 = this.updateDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 26 && this.payload_ != Device.UpdateDeviceInformation.getDefaultInstance()) {
                        this.payload_ = Device.UpdateDeviceInformation.newBuilder((Device.UpdateDeviceInformation) this.payload_).mergeFrom(updateDeviceInformation).buildPartial();
                    } else {
                        this.payload_ = updateDeviceInformation;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 26) {
                    singleFieldBuilderV3.mergeFrom(updateDeviceInformation);
                } else {
                    singleFieldBuilderV3.setMessage(updateDeviceInformation);
                }
                this.payloadCase_ = 26;
                return this;
            }

            public Builder clearUpdateDeviceInformation() {
                SingleFieldBuilderV3<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> singleFieldBuilderV3 = this.updateDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 26) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 26) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.UpdateDeviceInformation.Builder getUpdateDeviceInformationBuilder() {
                return (Device.UpdateDeviceInformation.Builder) getUpdateDeviceInformationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.UpdateDeviceInformationOrBuilder getUpdateDeviceInformationOrBuilder() {
                SingleFieldBuilderV3<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 26 && (singleFieldBuilderV3 = this.updateDeviceInformationBuilder_) != null) {
                    return (Device.UpdateDeviceInformationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 26) {
                    return (Device.UpdateDeviceInformation) this.payload_;
                }
                return Device.UpdateDeviceInformation.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> getUpdateDeviceInformationFieldBuilder() {
                if (this.updateDeviceInformationBuilder_ == null) {
                    if (this.payloadCase_ != 26) {
                        this.payload_ = Device.UpdateDeviceInformation.getDefaultInstance();
                    }
                    this.updateDeviceInformationBuilder_ = new SingleFieldBuilderV3<>((Device.UpdateDeviceInformation) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 26;
                onChanged();
                return this.updateDeviceInformationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasNotifyDeviceInformation() {
                return this.payloadCase_ == 27;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.NotifyDeviceInformation getNotifyDeviceInformation() {
                SingleFieldBuilderV3<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> singleFieldBuilderV3 = this.notifyDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 27) {
                        return (Device.NotifyDeviceInformation) this.payload_;
                    }
                    return Device.NotifyDeviceInformation.getDefaultInstance();
                }
                if (this.payloadCase_ == 27) {
                    return (Device.NotifyDeviceInformation) singleFieldBuilderV3.getMessage();
                }
                return Device.NotifyDeviceInformation.getDefaultInstance();
            }

            public Builder setNotifyDeviceInformation(Device.NotifyDeviceInformation notifyDeviceInformation) {
                SingleFieldBuilderV3<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> singleFieldBuilderV3 = this.notifyDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    notifyDeviceInformation.getClass();
                    this.payload_ = notifyDeviceInformation;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(notifyDeviceInformation);
                }
                this.payloadCase_ = 27;
                return this;
            }

            public Builder setNotifyDeviceInformation(Device.NotifyDeviceInformation.Builder builder) {
                SingleFieldBuilderV3<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> singleFieldBuilderV3 = this.notifyDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 27;
                return this;
            }

            public Builder mergeNotifyDeviceInformation(Device.NotifyDeviceInformation notifyDeviceInformation) {
                SingleFieldBuilderV3<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> singleFieldBuilderV3 = this.notifyDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 27 && this.payload_ != Device.NotifyDeviceInformation.getDefaultInstance()) {
                        this.payload_ = Device.NotifyDeviceInformation.newBuilder((Device.NotifyDeviceInformation) this.payload_).mergeFrom(notifyDeviceInformation).buildPartial();
                    } else {
                        this.payload_ = notifyDeviceInformation;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 27) {
                    singleFieldBuilderV3.mergeFrom(notifyDeviceInformation);
                } else {
                    singleFieldBuilderV3.setMessage(notifyDeviceInformation);
                }
                this.payloadCase_ = 27;
                return this;
            }

            public Builder clearNotifyDeviceInformation() {
                SingleFieldBuilderV3<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> singleFieldBuilderV3 = this.notifyDeviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 27) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 27) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.NotifyDeviceInformation.Builder getNotifyDeviceInformationBuilder() {
                return (Device.NotifyDeviceInformation.Builder) getNotifyDeviceInformationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.NotifyDeviceInformationOrBuilder getNotifyDeviceInformationOrBuilder() {
                SingleFieldBuilderV3<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 27 && (singleFieldBuilderV3 = this.notifyDeviceInformationBuilder_) != null) {
                    return (Device.NotifyDeviceInformationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 27) {
                    return (Device.NotifyDeviceInformation) this.payload_;
                }
                return Device.NotifyDeviceInformation.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> getNotifyDeviceInformationFieldBuilder() {
                if (this.notifyDeviceInformationBuilder_ == null) {
                    if (this.payloadCase_ != 27) {
                        this.payload_ = Device.NotifyDeviceInformation.getDefaultInstance();
                    }
                    this.notifyDeviceInformationBuilder_ = new SingleFieldBuilderV3<>((Device.NotifyDeviceInformation) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 27;
                onChanged();
                return this.notifyDeviceInformationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetDeviceFeatures() {
                return this.payloadCase_ == 28;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceFeatures getGetDeviceFeatures() {
                SingleFieldBuilderV3<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> singleFieldBuilderV3 = this.getDeviceFeaturesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 28) {
                        return (Device.GetDeviceFeatures) this.payload_;
                    }
                    return Device.GetDeviceFeatures.getDefaultInstance();
                }
                if (this.payloadCase_ == 28) {
                    return (Device.GetDeviceFeatures) singleFieldBuilderV3.getMessage();
                }
                return Device.GetDeviceFeatures.getDefaultInstance();
            }

            public Builder setGetDeviceFeatures(Device.GetDeviceFeatures getDeviceFeatures) {
                SingleFieldBuilderV3<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> singleFieldBuilderV3 = this.getDeviceFeaturesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getDeviceFeatures.getClass();
                    this.payload_ = getDeviceFeatures;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getDeviceFeatures);
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder setGetDeviceFeatures(Device.GetDeviceFeatures.Builder builder) {
                SingleFieldBuilderV3<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> singleFieldBuilderV3 = this.getDeviceFeaturesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder mergeGetDeviceFeatures(Device.GetDeviceFeatures getDeviceFeatures) {
                SingleFieldBuilderV3<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> singleFieldBuilderV3 = this.getDeviceFeaturesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 28 && this.payload_ != Device.GetDeviceFeatures.getDefaultInstance()) {
                        this.payload_ = Device.GetDeviceFeatures.newBuilder((Device.GetDeviceFeatures) this.payload_).mergeFrom(getDeviceFeatures).buildPartial();
                    } else {
                        this.payload_ = getDeviceFeatures;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 28) {
                    singleFieldBuilderV3.mergeFrom(getDeviceFeatures);
                } else {
                    singleFieldBuilderV3.setMessage(getDeviceFeatures);
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder clearGetDeviceFeatures() {
                SingleFieldBuilderV3<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> singleFieldBuilderV3 = this.getDeviceFeaturesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 28) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 28) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Device.GetDeviceFeatures.Builder getGetDeviceFeaturesBuilder() {
                return (Device.GetDeviceFeatures.Builder) getGetDeviceFeaturesFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceFeaturesOrBuilder getGetDeviceFeaturesOrBuilder() {
                SingleFieldBuilderV3<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 28 && (singleFieldBuilderV3 = this.getDeviceFeaturesBuilder_) != null) {
                    return (Device.GetDeviceFeaturesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 28) {
                    return (Device.GetDeviceFeatures) this.payload_;
                }
                return Device.GetDeviceFeatures.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> getGetDeviceFeaturesFieldBuilder() {
                if (this.getDeviceFeaturesBuilder_ == null) {
                    if (this.payloadCase_ != 28) {
                        this.payload_ = Device.GetDeviceFeatures.getDefaultInstance();
                    }
                    this.getDeviceFeaturesBuilder_ = new SingleFieldBuilderV3<>((Device.GetDeviceFeatures) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 28;
                onChanged();
                return this.getDeviceFeaturesBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetFirmwareInformation() {
                return this.payloadCase_ == 90;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetFirmwareInformation getGetFirmwareInformation() {
                SingleFieldBuilderV3<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> singleFieldBuilderV3 = this.getFirmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 90) {
                        return (Firmware.GetFirmwareInformation) this.payload_;
                    }
                    return Firmware.GetFirmwareInformation.getDefaultInstance();
                }
                if (this.payloadCase_ == 90) {
                    return (Firmware.GetFirmwareInformation) singleFieldBuilderV3.getMessage();
                }
                return Firmware.GetFirmwareInformation.getDefaultInstance();
            }

            public Builder setGetFirmwareInformation(Firmware.GetFirmwareInformation getFirmwareInformation) {
                SingleFieldBuilderV3<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> singleFieldBuilderV3 = this.getFirmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getFirmwareInformation.getClass();
                    this.payload_ = getFirmwareInformation;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getFirmwareInformation);
                }
                this.payloadCase_ = 90;
                return this;
            }

            public Builder setGetFirmwareInformation(Firmware.GetFirmwareInformation.Builder builder) {
                SingleFieldBuilderV3<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> singleFieldBuilderV3 = this.getFirmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 90;
                return this;
            }

            public Builder mergeGetFirmwareInformation(Firmware.GetFirmwareInformation getFirmwareInformation) {
                SingleFieldBuilderV3<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> singleFieldBuilderV3 = this.getFirmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 90 && this.payload_ != Firmware.GetFirmwareInformation.getDefaultInstance()) {
                        this.payload_ = Firmware.GetFirmwareInformation.newBuilder((Firmware.GetFirmwareInformation) this.payload_).mergeFrom(getFirmwareInformation).buildPartial();
                    } else {
                        this.payload_ = getFirmwareInformation;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 90) {
                    singleFieldBuilderV3.mergeFrom(getFirmwareInformation);
                } else {
                    singleFieldBuilderV3.setMessage(getFirmwareInformation);
                }
                this.payloadCase_ = 90;
                return this;
            }

            public Builder clearGetFirmwareInformation() {
                SingleFieldBuilderV3<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> singleFieldBuilderV3 = this.getFirmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 90) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 90) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Firmware.GetFirmwareInformation.Builder getGetFirmwareInformationBuilder() {
                return (Firmware.GetFirmwareInformation.Builder) getGetFirmwareInformationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetFirmwareInformationOrBuilder getGetFirmwareInformationOrBuilder() {
                SingleFieldBuilderV3<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 90 && (singleFieldBuilderV3 = this.getFirmwareInformationBuilder_) != null) {
                    return (Firmware.GetFirmwareInformationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 90) {
                    return (Firmware.GetFirmwareInformation) this.payload_;
                }
                return Firmware.GetFirmwareInformation.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> getGetFirmwareInformationFieldBuilder() {
                if (this.getFirmwareInformationBuilder_ == null) {
                    if (this.payloadCase_ != 90) {
                        this.payload_ = Firmware.GetFirmwareInformation.getDefaultInstance();
                    }
                    this.getFirmwareInformationBuilder_ = new SingleFieldBuilderV3<>((Firmware.GetFirmwareInformation) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 90;
                onChanged();
                return this.getFirmwareInformationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetCachedComponent() {
                return this.payloadCase_ == 92;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetCachedComponent getGetCachedComponent() {
                SingleFieldBuilderV3<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> singleFieldBuilderV3 = this.getCachedComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 92) {
                        return (Firmware.GetCachedComponent) this.payload_;
                    }
                    return Firmware.GetCachedComponent.getDefaultInstance();
                }
                if (this.payloadCase_ == 92) {
                    return (Firmware.GetCachedComponent) singleFieldBuilderV3.getMessage();
                }
                return Firmware.GetCachedComponent.getDefaultInstance();
            }

            public Builder setGetCachedComponent(Firmware.GetCachedComponent getCachedComponent) {
                SingleFieldBuilderV3<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> singleFieldBuilderV3 = this.getCachedComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getCachedComponent.getClass();
                    this.payload_ = getCachedComponent;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getCachedComponent);
                }
                this.payloadCase_ = 92;
                return this;
            }

            public Builder setGetCachedComponent(Firmware.GetCachedComponent.Builder builder) {
                SingleFieldBuilderV3<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> singleFieldBuilderV3 = this.getCachedComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 92;
                return this;
            }

            public Builder mergeGetCachedComponent(Firmware.GetCachedComponent getCachedComponent) {
                SingleFieldBuilderV3<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> singleFieldBuilderV3 = this.getCachedComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 92 && this.payload_ != Firmware.GetCachedComponent.getDefaultInstance()) {
                        this.payload_ = Firmware.GetCachedComponent.newBuilder((Firmware.GetCachedComponent) this.payload_).mergeFrom(getCachedComponent).buildPartial();
                    } else {
                        this.payload_ = getCachedComponent;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 92) {
                    singleFieldBuilderV3.mergeFrom(getCachedComponent);
                } else {
                    singleFieldBuilderV3.setMessage(getCachedComponent);
                }
                this.payloadCase_ = 92;
                return this;
            }

            public Builder clearGetCachedComponent() {
                SingleFieldBuilderV3<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> singleFieldBuilderV3 = this.getCachedComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 92) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 92) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Firmware.GetCachedComponent.Builder getGetCachedComponentBuilder() {
                return (Firmware.GetCachedComponent.Builder) getGetCachedComponentFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetCachedComponentOrBuilder getGetCachedComponentOrBuilder() {
                SingleFieldBuilderV3<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 92 && (singleFieldBuilderV3 = this.getCachedComponentBuilder_) != null) {
                    return (Firmware.GetCachedComponentOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 92) {
                    return (Firmware.GetCachedComponent) this.payload_;
                }
                return Firmware.GetCachedComponent.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> getGetCachedComponentFieldBuilder() {
                if (this.getCachedComponentBuilder_ == null) {
                    if (this.payloadCase_ != 92) {
                        this.payload_ = Firmware.GetCachedComponent.getDefaultInstance();
                    }
                    this.getCachedComponentBuilder_ = new SingleFieldBuilderV3<>((Firmware.GetCachedComponent) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 92;
                onChanged();
                return this.getCachedComponentBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasResetCachedComponent() {
                return this.payloadCase_ == 93;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.ResetCachedComponent getResetCachedComponent() {
                SingleFieldBuilderV3<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> singleFieldBuilderV3 = this.resetCachedComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 93) {
                        return (Firmware.ResetCachedComponent) this.payload_;
                    }
                    return Firmware.ResetCachedComponent.getDefaultInstance();
                }
                if (this.payloadCase_ == 93) {
                    return (Firmware.ResetCachedComponent) singleFieldBuilderV3.getMessage();
                }
                return Firmware.ResetCachedComponent.getDefaultInstance();
            }

            public Builder setResetCachedComponent(Firmware.ResetCachedComponent resetCachedComponent) {
                SingleFieldBuilderV3<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> singleFieldBuilderV3 = this.resetCachedComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    resetCachedComponent.getClass();
                    this.payload_ = resetCachedComponent;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(resetCachedComponent);
                }
                this.payloadCase_ = 93;
                return this;
            }

            public Builder setResetCachedComponent(Firmware.ResetCachedComponent.Builder builder) {
                SingleFieldBuilderV3<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> singleFieldBuilderV3 = this.resetCachedComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 93;
                return this;
            }

            public Builder mergeResetCachedComponent(Firmware.ResetCachedComponent resetCachedComponent) {
                SingleFieldBuilderV3<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> singleFieldBuilderV3 = this.resetCachedComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 93 && this.payload_ != Firmware.ResetCachedComponent.getDefaultInstance()) {
                        this.payload_ = Firmware.ResetCachedComponent.newBuilder((Firmware.ResetCachedComponent) this.payload_).mergeFrom(resetCachedComponent).buildPartial();
                    } else {
                        this.payload_ = resetCachedComponent;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 93) {
                    singleFieldBuilderV3.mergeFrom(resetCachedComponent);
                } else {
                    singleFieldBuilderV3.setMessage(resetCachedComponent);
                }
                this.payloadCase_ = 93;
                return this;
            }

            public Builder clearResetCachedComponent() {
                SingleFieldBuilderV3<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> singleFieldBuilderV3 = this.resetCachedComponentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 93) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 93) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Firmware.ResetCachedComponent.Builder getResetCachedComponentBuilder() {
                return (Firmware.ResetCachedComponent.Builder) getResetCachedComponentFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.ResetCachedComponentOrBuilder getResetCachedComponentOrBuilder() {
                SingleFieldBuilderV3<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 93 && (singleFieldBuilderV3 = this.resetCachedComponentBuilder_) != null) {
                    return (Firmware.ResetCachedComponentOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 93) {
                    return (Firmware.ResetCachedComponent) this.payload_;
                }
                return Firmware.ResetCachedComponent.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> getResetCachedComponentFieldBuilder() {
                if (this.resetCachedComponentBuilder_ == null) {
                    if (this.payloadCase_ != 93) {
                        this.payload_ = Firmware.ResetCachedComponent.getDefaultInstance();
                    }
                    this.resetCachedComponentBuilder_ = new SingleFieldBuilderV3<>((Firmware.ResetCachedComponent) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 93;
                onChanged();
                return this.resetCachedComponentBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasUpdateComponentSegment() {
                return this.payloadCase_ == 94;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.UpdateComponentSegment getUpdateComponentSegment() {
                SingleFieldBuilderV3<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> singleFieldBuilderV3 = this.updateComponentSegmentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 94) {
                        return (Firmware.UpdateComponentSegment) this.payload_;
                    }
                    return Firmware.UpdateComponentSegment.getDefaultInstance();
                }
                if (this.payloadCase_ == 94) {
                    return (Firmware.UpdateComponentSegment) singleFieldBuilderV3.getMessage();
                }
                return Firmware.UpdateComponentSegment.getDefaultInstance();
            }

            public Builder setUpdateComponentSegment(Firmware.UpdateComponentSegment updateComponentSegment) {
                SingleFieldBuilderV3<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> singleFieldBuilderV3 = this.updateComponentSegmentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    updateComponentSegment.getClass();
                    this.payload_ = updateComponentSegment;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(updateComponentSegment);
                }
                this.payloadCase_ = 94;
                return this;
            }

            public Builder setUpdateComponentSegment(Firmware.UpdateComponentSegment.Builder builder) {
                SingleFieldBuilderV3<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> singleFieldBuilderV3 = this.updateComponentSegmentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 94;
                return this;
            }

            public Builder mergeUpdateComponentSegment(Firmware.UpdateComponentSegment updateComponentSegment) {
                SingleFieldBuilderV3<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> singleFieldBuilderV3 = this.updateComponentSegmentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 94 && this.payload_ != Firmware.UpdateComponentSegment.getDefaultInstance()) {
                        this.payload_ = Firmware.UpdateComponentSegment.newBuilder((Firmware.UpdateComponentSegment) this.payload_).mergeFrom(updateComponentSegment).buildPartial();
                    } else {
                        this.payload_ = updateComponentSegment;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 94) {
                    singleFieldBuilderV3.mergeFrom(updateComponentSegment);
                } else {
                    singleFieldBuilderV3.setMessage(updateComponentSegment);
                }
                this.payloadCase_ = 94;
                return this;
            }

            public Builder clearUpdateComponentSegment() {
                SingleFieldBuilderV3<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> singleFieldBuilderV3 = this.updateComponentSegmentBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 94) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 94) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Firmware.UpdateComponentSegment.Builder getUpdateComponentSegmentBuilder() {
                return (Firmware.UpdateComponentSegment.Builder) getUpdateComponentSegmentFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.UpdateComponentSegmentOrBuilder getUpdateComponentSegmentOrBuilder() {
                SingleFieldBuilderV3<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 94 && (singleFieldBuilderV3 = this.updateComponentSegmentBuilder_) != null) {
                    return (Firmware.UpdateComponentSegmentOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 94) {
                    return (Firmware.UpdateComponentSegment) this.payload_;
                }
                return Firmware.UpdateComponentSegment.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> getUpdateComponentSegmentFieldBuilder() {
                if (this.updateComponentSegmentBuilder_ == null) {
                    if (this.payloadCase_ != 94) {
                        this.payload_ = Firmware.UpdateComponentSegment.getDefaultInstance();
                    }
                    this.updateComponentSegmentBuilder_ = new SingleFieldBuilderV3<>((Firmware.UpdateComponentSegment) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 94;
                onChanged();
                return this.updateComponentSegmentBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasApplyFirmware() {
                return this.payloadCase_ == 95;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.ApplyFirmware getApplyFirmware() {
                SingleFieldBuilderV3<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> singleFieldBuilderV3 = this.applyFirmwareBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 95) {
                        return (Firmware.ApplyFirmware) this.payload_;
                    }
                    return Firmware.ApplyFirmware.getDefaultInstance();
                }
                if (this.payloadCase_ == 95) {
                    return (Firmware.ApplyFirmware) singleFieldBuilderV3.getMessage();
                }
                return Firmware.ApplyFirmware.getDefaultInstance();
            }

            public Builder setApplyFirmware(Firmware.ApplyFirmware applyFirmware) {
                SingleFieldBuilderV3<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> singleFieldBuilderV3 = this.applyFirmwareBuilder_;
                if (singleFieldBuilderV3 == null) {
                    applyFirmware.getClass();
                    this.payload_ = applyFirmware;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(applyFirmware);
                }
                this.payloadCase_ = 95;
                return this;
            }

            public Builder setApplyFirmware(Firmware.ApplyFirmware.Builder builder) {
                SingleFieldBuilderV3<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> singleFieldBuilderV3 = this.applyFirmwareBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 95;
                return this;
            }

            public Builder mergeApplyFirmware(Firmware.ApplyFirmware applyFirmware) {
                SingleFieldBuilderV3<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> singleFieldBuilderV3 = this.applyFirmwareBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 95 && this.payload_ != Firmware.ApplyFirmware.getDefaultInstance()) {
                        this.payload_ = Firmware.ApplyFirmware.newBuilder((Firmware.ApplyFirmware) this.payload_).mergeFrom(applyFirmware).buildPartial();
                    } else {
                        this.payload_ = applyFirmware;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 95) {
                    singleFieldBuilderV3.mergeFrom(applyFirmware);
                } else {
                    singleFieldBuilderV3.setMessage(applyFirmware);
                }
                this.payloadCase_ = 95;
                return this;
            }

            public Builder clearApplyFirmware() {
                SingleFieldBuilderV3<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> singleFieldBuilderV3 = this.applyFirmwareBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 95) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 95) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Firmware.ApplyFirmware.Builder getApplyFirmwareBuilder() {
                return (Firmware.ApplyFirmware.Builder) getApplyFirmwareFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.ApplyFirmwareOrBuilder getApplyFirmwareOrBuilder() {
                SingleFieldBuilderV3<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 95 && (singleFieldBuilderV3 = this.applyFirmwareBuilder_) != null) {
                    return (Firmware.ApplyFirmwareOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 95) {
                    return (Firmware.ApplyFirmware) this.payload_;
                }
                return Firmware.ApplyFirmware.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> getApplyFirmwareFieldBuilder() {
                if (this.applyFirmwareBuilder_ == null) {
                    if (this.payloadCase_ != 95) {
                        this.payload_ = Firmware.ApplyFirmware.getDefaultInstance();
                    }
                    this.applyFirmwareBuilder_ = new SingleFieldBuilderV3<>((Firmware.ApplyFirmware) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 95;
                onChanged();
                return this.applyFirmwareBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetFirmwareUpdatePreferences() {
                return this.payloadCase_ == 91;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetFirmwareUpdatePreferences getGetFirmwareUpdatePreferences() {
                SingleFieldBuilderV3<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3 = this.getFirmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 91) {
                        return (Firmware.GetFirmwareUpdatePreferences) this.payload_;
                    }
                    return Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
                }
                if (this.payloadCase_ == 91) {
                    return (Firmware.GetFirmwareUpdatePreferences) singleFieldBuilderV3.getMessage();
                }
                return Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
            }

            public Builder setGetFirmwareUpdatePreferences(Firmware.GetFirmwareUpdatePreferences getFirmwareUpdatePreferences) {
                SingleFieldBuilderV3<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3 = this.getFirmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getFirmwareUpdatePreferences.getClass();
                    this.payload_ = getFirmwareUpdatePreferences;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getFirmwareUpdatePreferences);
                }
                this.payloadCase_ = 91;
                return this;
            }

            public Builder setGetFirmwareUpdatePreferences(Firmware.GetFirmwareUpdatePreferences.Builder builder) {
                SingleFieldBuilderV3<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3 = this.getFirmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 91;
                return this;
            }

            public Builder mergeGetFirmwareUpdatePreferences(Firmware.GetFirmwareUpdatePreferences getFirmwareUpdatePreferences) {
                SingleFieldBuilderV3<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3 = this.getFirmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 91 && this.payload_ != Firmware.GetFirmwareUpdatePreferences.getDefaultInstance()) {
                        this.payload_ = Firmware.GetFirmwareUpdatePreferences.newBuilder((Firmware.GetFirmwareUpdatePreferences) this.payload_).mergeFrom(getFirmwareUpdatePreferences).buildPartial();
                    } else {
                        this.payload_ = getFirmwareUpdatePreferences;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 91) {
                    singleFieldBuilderV3.mergeFrom(getFirmwareUpdatePreferences);
                } else {
                    singleFieldBuilderV3.setMessage(getFirmwareUpdatePreferences);
                }
                this.payloadCase_ = 91;
                return this;
            }

            public Builder clearGetFirmwareUpdatePreferences() {
                SingleFieldBuilderV3<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3 = this.getFirmwareUpdatePreferencesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 91) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 91) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Firmware.GetFirmwareUpdatePreferences.Builder getGetFirmwareUpdatePreferencesBuilder() {
                return (Firmware.GetFirmwareUpdatePreferences.Builder) getGetFirmwareUpdatePreferencesFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetFirmwareUpdatePreferencesOrBuilder getGetFirmwareUpdatePreferencesOrBuilder() {
                SingleFieldBuilderV3<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 91 && (singleFieldBuilderV3 = this.getFirmwareUpdatePreferencesBuilder_) != null) {
                    return (Firmware.GetFirmwareUpdatePreferencesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 91) {
                    return (Firmware.GetFirmwareUpdatePreferences) this.payload_;
                }
                return Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> getGetFirmwareUpdatePreferencesFieldBuilder() {
                if (this.getFirmwareUpdatePreferencesBuilder_ == null) {
                    if (this.payloadCase_ != 91) {
                        this.payload_ = Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
                    }
                    this.getFirmwareUpdatePreferencesBuilder_ = new SingleFieldBuilderV3<>((Firmware.GetFirmwareUpdatePreferences) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 91;
                onChanged();
                return this.getFirmwareUpdatePreferencesBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasPushMetrics() {
                return this.payloadCase_ == 120;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Metrics.PushMetrics getPushMetrics() {
                SingleFieldBuilderV3<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> singleFieldBuilderV3 = this.pushMetricsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 120) {
                        return (Metrics.PushMetrics) this.payload_;
                    }
                    return Metrics.PushMetrics.getDefaultInstance();
                }
                if (this.payloadCase_ == 120) {
                    return (Metrics.PushMetrics) singleFieldBuilderV3.getMessage();
                }
                return Metrics.PushMetrics.getDefaultInstance();
            }

            public Builder setPushMetrics(Metrics.PushMetrics pushMetrics) {
                SingleFieldBuilderV3<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> singleFieldBuilderV3 = this.pushMetricsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    pushMetrics.getClass();
                    this.payload_ = pushMetrics;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(pushMetrics);
                }
                this.payloadCase_ = 120;
                return this;
            }

            public Builder setPushMetrics(Metrics.PushMetrics.Builder builder) {
                SingleFieldBuilderV3<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> singleFieldBuilderV3 = this.pushMetricsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 120;
                return this;
            }

            public Builder mergePushMetrics(Metrics.PushMetrics pushMetrics) {
                SingleFieldBuilderV3<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> singleFieldBuilderV3 = this.pushMetricsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 120 && this.payload_ != Metrics.PushMetrics.getDefaultInstance()) {
                        this.payload_ = Metrics.PushMetrics.newBuilder((Metrics.PushMetrics) this.payload_).mergeFrom(pushMetrics).buildPartial();
                    } else {
                        this.payload_ = pushMetrics;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 120) {
                    singleFieldBuilderV3.mergeFrom(pushMetrics);
                } else {
                    singleFieldBuilderV3.setMessage(pushMetrics);
                }
                this.payloadCase_ = 120;
                return this;
            }

            public Builder clearPushMetrics() {
                SingleFieldBuilderV3<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> singleFieldBuilderV3 = this.pushMetricsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 120) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 120) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Metrics.PushMetrics.Builder getPushMetricsBuilder() {
                return (Metrics.PushMetrics.Builder) getPushMetricsFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Metrics.PushMetricsOrBuilder getPushMetricsOrBuilder() {
                SingleFieldBuilderV3<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 120 && (singleFieldBuilderV3 = this.pushMetricsBuilder_) != null) {
                    return (Metrics.PushMetricsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 120) {
                    return (Metrics.PushMetrics) this.payload_;
                }
                return Metrics.PushMetrics.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> getPushMetricsFieldBuilder() {
                if (this.pushMetricsBuilder_ == null) {
                    if (this.payloadCase_ != 120) {
                        this.payload_ = Metrics.PushMetrics.getDefaultInstance();
                    }
                    this.pushMetricsBuilder_ = new SingleFieldBuilderV3<>((Metrics.PushMetrics) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 120;
                onChanged();
                return this.pushMetricsBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasUpdateMetricsMap() {
                return this.payloadCase_ == 121;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Metrics.UpdateMetricsMap getUpdateMetricsMap() {
                SingleFieldBuilderV3<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> singleFieldBuilderV3 = this.updateMetricsMapBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 121) {
                        return (Metrics.UpdateMetricsMap) this.payload_;
                    }
                    return Metrics.UpdateMetricsMap.getDefaultInstance();
                }
                if (this.payloadCase_ == 121) {
                    return (Metrics.UpdateMetricsMap) singleFieldBuilderV3.getMessage();
                }
                return Metrics.UpdateMetricsMap.getDefaultInstance();
            }

            public Builder setUpdateMetricsMap(Metrics.UpdateMetricsMap updateMetricsMap) {
                SingleFieldBuilderV3<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> singleFieldBuilderV3 = this.updateMetricsMapBuilder_;
                if (singleFieldBuilderV3 == null) {
                    updateMetricsMap.getClass();
                    this.payload_ = updateMetricsMap;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(updateMetricsMap);
                }
                this.payloadCase_ = 121;
                return this;
            }

            public Builder setUpdateMetricsMap(Metrics.UpdateMetricsMap.Builder builder) {
                SingleFieldBuilderV3<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> singleFieldBuilderV3 = this.updateMetricsMapBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 121;
                return this;
            }

            public Builder mergeUpdateMetricsMap(Metrics.UpdateMetricsMap updateMetricsMap) {
                SingleFieldBuilderV3<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> singleFieldBuilderV3 = this.updateMetricsMapBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 121 && this.payload_ != Metrics.UpdateMetricsMap.getDefaultInstance()) {
                        this.payload_ = Metrics.UpdateMetricsMap.newBuilder((Metrics.UpdateMetricsMap) this.payload_).mergeFrom(updateMetricsMap).buildPartial();
                    } else {
                        this.payload_ = updateMetricsMap;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 121) {
                    singleFieldBuilderV3.mergeFrom(updateMetricsMap);
                } else {
                    singleFieldBuilderV3.setMessage(updateMetricsMap);
                }
                this.payloadCase_ = 121;
                return this;
            }

            public Builder clearUpdateMetricsMap() {
                SingleFieldBuilderV3<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> singleFieldBuilderV3 = this.updateMetricsMapBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 121) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 121) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Metrics.UpdateMetricsMap.Builder getUpdateMetricsMapBuilder() {
                return (Metrics.UpdateMetricsMap.Builder) getUpdateMetricsMapFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Metrics.UpdateMetricsMapOrBuilder getUpdateMetricsMapOrBuilder() {
                SingleFieldBuilderV3<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 121 && (singleFieldBuilderV3 = this.updateMetricsMapBuilder_) != null) {
                    return (Metrics.UpdateMetricsMapOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 121) {
                    return (Metrics.UpdateMetricsMap) this.payload_;
                }
                return Metrics.UpdateMetricsMap.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> getUpdateMetricsMapFieldBuilder() {
                if (this.updateMetricsMapBuilder_ == null) {
                    if (this.payloadCase_ != 121) {
                        this.payload_ = Metrics.UpdateMetricsMap.getDefaultInstance();
                    }
                    this.updateMetricsMapBuilder_ = new SingleFieldBuilderV3<>((Metrics.UpdateMetricsMap) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 121;
                onChanged();
                return this.updateMetricsMapBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetState() {
                return this.payloadCase_ == 100;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.GetState getGetState() {
                SingleFieldBuilderV3<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> singleFieldBuilderV3 = this.getStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 100) {
                        return (StateOuterClass.GetState) this.payload_;
                    }
                    return StateOuterClass.GetState.getDefaultInstance();
                }
                if (this.payloadCase_ == 100) {
                    return (StateOuterClass.GetState) singleFieldBuilderV3.getMessage();
                }
                return StateOuterClass.GetState.getDefaultInstance();
            }

            public Builder setGetState(StateOuterClass.GetState getState) {
                SingleFieldBuilderV3<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> singleFieldBuilderV3 = this.getStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getState.getClass();
                    this.payload_ = getState;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getState);
                }
                this.payloadCase_ = 100;
                return this;
            }

            public Builder setGetState(StateOuterClass.GetState.Builder builder) {
                SingleFieldBuilderV3<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> singleFieldBuilderV3 = this.getStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 100;
                return this;
            }

            public Builder mergeGetState(StateOuterClass.GetState getState) {
                SingleFieldBuilderV3<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> singleFieldBuilderV3 = this.getStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 100 && this.payload_ != StateOuterClass.GetState.getDefaultInstance()) {
                        this.payload_ = StateOuterClass.GetState.newBuilder((StateOuterClass.GetState) this.payload_).mergeFrom(getState).buildPartial();
                    } else {
                        this.payload_ = getState;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 100) {
                    singleFieldBuilderV3.mergeFrom(getState);
                } else {
                    singleFieldBuilderV3.setMessage(getState);
                }
                this.payloadCase_ = 100;
                return this;
            }

            public Builder clearGetState() {
                SingleFieldBuilderV3<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> singleFieldBuilderV3 = this.getStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 100) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 100) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public StateOuterClass.GetState.Builder getGetStateBuilder() {
                return (StateOuterClass.GetState.Builder) getGetStateFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.GetStateOrBuilder getGetStateOrBuilder() {
                SingleFieldBuilderV3<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 100 && (singleFieldBuilderV3 = this.getStateBuilder_) != null) {
                    return (StateOuterClass.GetStateOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 100) {
                    return (StateOuterClass.GetState) this.payload_;
                }
                return StateOuterClass.GetState.getDefaultInstance();
            }

            private SingleFieldBuilderV3<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> getGetStateFieldBuilder() {
                if (this.getStateBuilder_ == null) {
                    if (this.payloadCase_ != 100) {
                        this.payload_ = StateOuterClass.GetState.getDefaultInstance();
                    }
                    this.getStateBuilder_ = new SingleFieldBuilderV3<>((StateOuterClass.GetState) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 100;
                onChanged();
                return this.getStateBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSetState() {
                return this.payloadCase_ == 101;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.SetState getSetState() {
                SingleFieldBuilderV3<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> singleFieldBuilderV3 = this.setStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 101) {
                        return (StateOuterClass.SetState) this.payload_;
                    }
                    return StateOuterClass.SetState.getDefaultInstance();
                }
                if (this.payloadCase_ == 101) {
                    return (StateOuterClass.SetState) singleFieldBuilderV3.getMessage();
                }
                return StateOuterClass.SetState.getDefaultInstance();
            }

            public Builder setSetState(StateOuterClass.SetState setState) {
                SingleFieldBuilderV3<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> singleFieldBuilderV3 = this.setStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    setState.getClass();
                    this.payload_ = setState;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(setState);
                }
                this.payloadCase_ = 101;
                return this;
            }

            public Builder setSetState(StateOuterClass.SetState.Builder builder) {
                SingleFieldBuilderV3<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> singleFieldBuilderV3 = this.setStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 101;
                return this;
            }

            public Builder mergeSetState(StateOuterClass.SetState setState) {
                SingleFieldBuilderV3<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> singleFieldBuilderV3 = this.setStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 101 && this.payload_ != StateOuterClass.SetState.getDefaultInstance()) {
                        this.payload_ = StateOuterClass.SetState.newBuilder((StateOuterClass.SetState) this.payload_).mergeFrom(setState).buildPartial();
                    } else {
                        this.payload_ = setState;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 101) {
                    singleFieldBuilderV3.mergeFrom(setState);
                } else {
                    singleFieldBuilderV3.setMessage(setState);
                }
                this.payloadCase_ = 101;
                return this;
            }

            public Builder clearSetState() {
                SingleFieldBuilderV3<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> singleFieldBuilderV3 = this.setStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 101) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 101) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public StateOuterClass.SetState.Builder getSetStateBuilder() {
                return (StateOuterClass.SetState.Builder) getSetStateFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.SetStateOrBuilder getSetStateOrBuilder() {
                SingleFieldBuilderV3<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 101 && (singleFieldBuilderV3 = this.setStateBuilder_) != null) {
                    return (StateOuterClass.SetStateOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 101) {
                    return (StateOuterClass.SetState) this.payload_;
                }
                return StateOuterClass.SetState.getDefaultInstance();
            }

            private SingleFieldBuilderV3<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> getSetStateFieldBuilder() {
                if (this.setStateBuilder_ == null) {
                    if (this.payloadCase_ != 101) {
                        this.payload_ = StateOuterClass.SetState.getDefaultInstance();
                    }
                    this.setStateBuilder_ = new SingleFieldBuilderV3<>((StateOuterClass.SetState) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 101;
                onChanged();
                return this.setStateBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSynchronizeState() {
                return this.payloadCase_ == 102;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.SynchronizeState getSynchronizeState() {
                SingleFieldBuilderV3<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> singleFieldBuilderV3 = this.synchronizeStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 102) {
                        return (StateOuterClass.SynchronizeState) this.payload_;
                    }
                    return StateOuterClass.SynchronizeState.getDefaultInstance();
                }
                if (this.payloadCase_ == 102) {
                    return (StateOuterClass.SynchronizeState) singleFieldBuilderV3.getMessage();
                }
                return StateOuterClass.SynchronizeState.getDefaultInstance();
            }

            public Builder setSynchronizeState(StateOuterClass.SynchronizeState synchronizeState) {
                SingleFieldBuilderV3<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> singleFieldBuilderV3 = this.synchronizeStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    synchronizeState.getClass();
                    this.payload_ = synchronizeState;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(synchronizeState);
                }
                this.payloadCase_ = 102;
                return this;
            }

            public Builder setSynchronizeState(StateOuterClass.SynchronizeState.Builder builder) {
                SingleFieldBuilderV3<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> singleFieldBuilderV3 = this.synchronizeStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 102;
                return this;
            }

            public Builder mergeSynchronizeState(StateOuterClass.SynchronizeState synchronizeState) {
                SingleFieldBuilderV3<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> singleFieldBuilderV3 = this.synchronizeStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 102 && this.payload_ != StateOuterClass.SynchronizeState.getDefaultInstance()) {
                        this.payload_ = StateOuterClass.SynchronizeState.newBuilder((StateOuterClass.SynchronizeState) this.payload_).mergeFrom(synchronizeState).buildPartial();
                    } else {
                        this.payload_ = synchronizeState;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 102) {
                    singleFieldBuilderV3.mergeFrom(synchronizeState);
                } else {
                    singleFieldBuilderV3.setMessage(synchronizeState);
                }
                this.payloadCase_ = 102;
                return this;
            }

            public Builder clearSynchronizeState() {
                SingleFieldBuilderV3<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> singleFieldBuilderV3 = this.synchronizeStateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 102) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 102) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public StateOuterClass.SynchronizeState.Builder getSynchronizeStateBuilder() {
                return (StateOuterClass.SynchronizeState.Builder) getSynchronizeStateFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.SynchronizeStateOrBuilder getSynchronizeStateOrBuilder() {
                SingleFieldBuilderV3<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 102 && (singleFieldBuilderV3 = this.synchronizeStateBuilder_) != null) {
                    return (StateOuterClass.SynchronizeStateOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 102) {
                    return (StateOuterClass.SynchronizeState) this.payload_;
                }
                return StateOuterClass.SynchronizeState.getDefaultInstance();
            }

            private SingleFieldBuilderV3<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> getSynchronizeStateFieldBuilder() {
                if (this.synchronizeStateBuilder_ == null) {
                    if (this.payloadCase_ != 102) {
                        this.payload_ = StateOuterClass.SynchronizeState.getDefaultInstance();
                    }
                    this.synchronizeStateBuilder_ = new SingleFieldBuilderV3<>((StateOuterClass.SynchronizeState) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 102;
                onChanged();
                return this.synchronizeStateBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetBulkDataManifest() {
                return this.payloadCase_ == 180;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.GetBulkDataManifest getGetBulkDataManifest() {
                SingleFieldBuilderV3<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> singleFieldBuilderV3 = this.getBulkDataManifestBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 180) {
                        return (Bulkdata.GetBulkDataManifest) this.payload_;
                    }
                    return Bulkdata.GetBulkDataManifest.getDefaultInstance();
                }
                if (this.payloadCase_ == 180) {
                    return (Bulkdata.GetBulkDataManifest) singleFieldBuilderV3.getMessage();
                }
                return Bulkdata.GetBulkDataManifest.getDefaultInstance();
            }

            public Builder setGetBulkDataManifest(Bulkdata.GetBulkDataManifest getBulkDataManifest) {
                SingleFieldBuilderV3<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> singleFieldBuilderV3 = this.getBulkDataManifestBuilder_;
                if (singleFieldBuilderV3 == null) {
                    getBulkDataManifest.getClass();
                    this.payload_ = getBulkDataManifest;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(getBulkDataManifest);
                }
                this.payloadCase_ = 180;
                return this;
            }

            public Builder setGetBulkDataManifest(Bulkdata.GetBulkDataManifest.Builder builder) {
                SingleFieldBuilderV3<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> singleFieldBuilderV3 = this.getBulkDataManifestBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 180;
                return this;
            }

            public Builder mergeGetBulkDataManifest(Bulkdata.GetBulkDataManifest getBulkDataManifest) {
                SingleFieldBuilderV3<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> singleFieldBuilderV3 = this.getBulkDataManifestBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 180 && this.payload_ != Bulkdata.GetBulkDataManifest.getDefaultInstance()) {
                        this.payload_ = Bulkdata.GetBulkDataManifest.newBuilder((Bulkdata.GetBulkDataManifest) this.payload_).mergeFrom(getBulkDataManifest).buildPartial();
                    } else {
                        this.payload_ = getBulkDataManifest;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 180) {
                    singleFieldBuilderV3.mergeFrom(getBulkDataManifest);
                } else {
                    singleFieldBuilderV3.setMessage(getBulkDataManifest);
                }
                this.payloadCase_ = 180;
                return this;
            }

            public Builder clearGetBulkDataManifest() {
                SingleFieldBuilderV3<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> singleFieldBuilderV3 = this.getBulkDataManifestBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 180) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 180) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Bulkdata.GetBulkDataManifest.Builder getGetBulkDataManifestBuilder() {
                return (Bulkdata.GetBulkDataManifest.Builder) getGetBulkDataManifestFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.GetBulkDataManifestOrBuilder getGetBulkDataManifestOrBuilder() {
                SingleFieldBuilderV3<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 180 && (singleFieldBuilderV3 = this.getBulkDataManifestBuilder_) != null) {
                    return (Bulkdata.GetBulkDataManifestOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 180) {
                    return (Bulkdata.GetBulkDataManifest) this.payload_;
                }
                return Bulkdata.GetBulkDataManifest.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> getGetBulkDataManifestFieldBuilder() {
                if (this.getBulkDataManifestBuilder_ == null) {
                    if (this.payloadCase_ != 180) {
                        this.payload_ = Bulkdata.GetBulkDataManifest.getDefaultInstance();
                    }
                    this.getBulkDataManifestBuilder_ = new SingleFieldBuilderV3<>((Bulkdata.GetBulkDataManifest) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 180;
                onChanged();
                return this.getBulkDataManifestBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasBulkDataManifestEntry() {
                return this.payloadCase_ == 181;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataManifestEntry getBulkDataManifestEntry() {
                SingleFieldBuilderV3<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> singleFieldBuilderV3 = this.bulkDataManifestEntryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 181) {
                        return (Bulkdata.BulkDataManifestEntry) this.payload_;
                    }
                    return Bulkdata.BulkDataManifestEntry.getDefaultInstance();
                }
                if (this.payloadCase_ == 181) {
                    return (Bulkdata.BulkDataManifestEntry) singleFieldBuilderV3.getMessage();
                }
                return Bulkdata.BulkDataManifestEntry.getDefaultInstance();
            }

            public Builder setBulkDataManifestEntry(Bulkdata.BulkDataManifestEntry bulkDataManifestEntry) {
                SingleFieldBuilderV3<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> singleFieldBuilderV3 = this.bulkDataManifestEntryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bulkDataManifestEntry.getClass();
                    this.payload_ = bulkDataManifestEntry;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bulkDataManifestEntry);
                }
                this.payloadCase_ = 181;
                return this;
            }

            public Builder setBulkDataManifestEntry(Bulkdata.BulkDataManifestEntry.Builder builder) {
                SingleFieldBuilderV3<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> singleFieldBuilderV3 = this.bulkDataManifestEntryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 181;
                return this;
            }

            public Builder mergeBulkDataManifestEntry(Bulkdata.BulkDataManifestEntry bulkDataManifestEntry) {
                SingleFieldBuilderV3<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> singleFieldBuilderV3 = this.bulkDataManifestEntryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 181 && this.payload_ != Bulkdata.BulkDataManifestEntry.getDefaultInstance()) {
                        this.payload_ = Bulkdata.BulkDataManifestEntry.newBuilder((Bulkdata.BulkDataManifestEntry) this.payload_).mergeFrom(bulkDataManifestEntry).buildPartial();
                    } else {
                        this.payload_ = bulkDataManifestEntry;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 181) {
                    singleFieldBuilderV3.mergeFrom(bulkDataManifestEntry);
                } else {
                    singleFieldBuilderV3.setMessage(bulkDataManifestEntry);
                }
                this.payloadCase_ = 181;
                return this;
            }

            public Builder clearBulkDataManifestEntry() {
                SingleFieldBuilderV3<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> singleFieldBuilderV3 = this.bulkDataManifestEntryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 181) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 181) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Bulkdata.BulkDataManifestEntry.Builder getBulkDataManifestEntryBuilder() {
                return (Bulkdata.BulkDataManifestEntry.Builder) getBulkDataManifestEntryFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataManifestEntryOrBuilder getBulkDataManifestEntryOrBuilder() {
                SingleFieldBuilderV3<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 181 && (singleFieldBuilderV3 = this.bulkDataManifestEntryBuilder_) != null) {
                    return (Bulkdata.BulkDataManifestEntryOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 181) {
                    return (Bulkdata.BulkDataManifestEntry) this.payload_;
                }
                return Bulkdata.BulkDataManifestEntry.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> getBulkDataManifestEntryFieldBuilder() {
                if (this.bulkDataManifestEntryBuilder_ == null) {
                    if (this.payloadCase_ != 181) {
                        this.payload_ = Bulkdata.BulkDataManifestEntry.getDefaultInstance();
                    }
                    this.bulkDataManifestEntryBuilder_ = new SingleFieldBuilderV3<>((Bulkdata.BulkDataManifestEntry) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 181;
                onChanged();
                return this.bulkDataManifestEntryBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasRequestBulkDataTransfer() {
                return this.payloadCase_ == 182;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.RequestBulkDataTransfer getRequestBulkDataTransfer() {
                SingleFieldBuilderV3<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> singleFieldBuilderV3 = this.requestBulkDataTransferBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 182) {
                        return (Bulkdata.RequestBulkDataTransfer) this.payload_;
                    }
                    return Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
                }
                if (this.payloadCase_ == 182) {
                    return (Bulkdata.RequestBulkDataTransfer) singleFieldBuilderV3.getMessage();
                }
                return Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
            }

            public Builder setRequestBulkDataTransfer(Bulkdata.RequestBulkDataTransfer requestBulkDataTransfer) {
                SingleFieldBuilderV3<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> singleFieldBuilderV3 = this.requestBulkDataTransferBuilder_;
                if (singleFieldBuilderV3 == null) {
                    requestBulkDataTransfer.getClass();
                    this.payload_ = requestBulkDataTransfer;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(requestBulkDataTransfer);
                }
                this.payloadCase_ = 182;
                return this;
            }

            public Builder setRequestBulkDataTransfer(Bulkdata.RequestBulkDataTransfer.Builder builder) {
                SingleFieldBuilderV3<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> singleFieldBuilderV3 = this.requestBulkDataTransferBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 182;
                return this;
            }

            public Builder mergeRequestBulkDataTransfer(Bulkdata.RequestBulkDataTransfer requestBulkDataTransfer) {
                SingleFieldBuilderV3<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> singleFieldBuilderV3 = this.requestBulkDataTransferBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 182 && this.payload_ != Bulkdata.RequestBulkDataTransfer.getDefaultInstance()) {
                        this.payload_ = Bulkdata.RequestBulkDataTransfer.newBuilder((Bulkdata.RequestBulkDataTransfer) this.payload_).mergeFrom(requestBulkDataTransfer).buildPartial();
                    } else {
                        this.payload_ = requestBulkDataTransfer;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 182) {
                    singleFieldBuilderV3.mergeFrom(requestBulkDataTransfer);
                } else {
                    singleFieldBuilderV3.setMessage(requestBulkDataTransfer);
                }
                this.payloadCase_ = 182;
                return this;
            }

            public Builder clearRequestBulkDataTransfer() {
                SingleFieldBuilderV3<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> singleFieldBuilderV3 = this.requestBulkDataTransferBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 182) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 182) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Bulkdata.RequestBulkDataTransfer.Builder getRequestBulkDataTransferBuilder() {
                return (Bulkdata.RequestBulkDataTransfer.Builder) getRequestBulkDataTransferFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.RequestBulkDataTransferOrBuilder getRequestBulkDataTransferOrBuilder() {
                SingleFieldBuilderV3<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 182 && (singleFieldBuilderV3 = this.requestBulkDataTransferBuilder_) != null) {
                    return (Bulkdata.RequestBulkDataTransferOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 182) {
                    return (Bulkdata.RequestBulkDataTransfer) this.payload_;
                }
                return Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> getRequestBulkDataTransferFieldBuilder() {
                if (this.requestBulkDataTransferBuilder_ == null) {
                    if (this.payloadCase_ != 182) {
                        this.payload_ = Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
                    }
                    this.requestBulkDataTransferBuilder_ = new SingleFieldBuilderV3<>((Bulkdata.RequestBulkDataTransfer) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 182;
                onChanged();
                return this.requestBulkDataTransferBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasBulkDataTransferStart() {
                return this.payloadCase_ == 183;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataTransferStart getBulkDataTransferStart() {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> singleFieldBuilderV3 = this.bulkDataTransferStartBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 183) {
                        return (Bulkdata.BulkDataTransferStart) this.payload_;
                    }
                    return Bulkdata.BulkDataTransferStart.getDefaultInstance();
                }
                if (this.payloadCase_ == 183) {
                    return (Bulkdata.BulkDataTransferStart) singleFieldBuilderV3.getMessage();
                }
                return Bulkdata.BulkDataTransferStart.getDefaultInstance();
            }

            public Builder setBulkDataTransferStart(Bulkdata.BulkDataTransferStart bulkDataTransferStart) {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> singleFieldBuilderV3 = this.bulkDataTransferStartBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bulkDataTransferStart.getClass();
                    this.payload_ = bulkDataTransferStart;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bulkDataTransferStart);
                }
                this.payloadCase_ = 183;
                return this;
            }

            public Builder setBulkDataTransferStart(Bulkdata.BulkDataTransferStart.Builder builder) {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> singleFieldBuilderV3 = this.bulkDataTransferStartBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 183;
                return this;
            }

            public Builder mergeBulkDataTransferStart(Bulkdata.BulkDataTransferStart bulkDataTransferStart) {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> singleFieldBuilderV3 = this.bulkDataTransferStartBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 183 && this.payload_ != Bulkdata.BulkDataTransferStart.getDefaultInstance()) {
                        this.payload_ = Bulkdata.BulkDataTransferStart.newBuilder((Bulkdata.BulkDataTransferStart) this.payload_).mergeFrom(bulkDataTransferStart).buildPartial();
                    } else {
                        this.payload_ = bulkDataTransferStart;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 183) {
                    singleFieldBuilderV3.mergeFrom(bulkDataTransferStart);
                } else {
                    singleFieldBuilderV3.setMessage(bulkDataTransferStart);
                }
                this.payloadCase_ = 183;
                return this;
            }

            public Builder clearBulkDataTransferStart() {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> singleFieldBuilderV3 = this.bulkDataTransferStartBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 183) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 183) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Bulkdata.BulkDataTransferStart.Builder getBulkDataTransferStartBuilder() {
                return (Bulkdata.BulkDataTransferStart.Builder) getBulkDataTransferStartFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataTransferStartOrBuilder getBulkDataTransferStartOrBuilder() {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 183 && (singleFieldBuilderV3 = this.bulkDataTransferStartBuilder_) != null) {
                    return (Bulkdata.BulkDataTransferStartOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 183) {
                    return (Bulkdata.BulkDataTransferStart) this.payload_;
                }
                return Bulkdata.BulkDataTransferStart.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> getBulkDataTransferStartFieldBuilder() {
                if (this.bulkDataTransferStartBuilder_ == null) {
                    if (this.payloadCase_ != 183) {
                        this.payload_ = Bulkdata.BulkDataTransferStart.getDefaultInstance();
                    }
                    this.bulkDataTransferStartBuilder_ = new SingleFieldBuilderV3<>((Bulkdata.BulkDataTransferStart) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 183;
                onChanged();
                return this.bulkDataTransferStartBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasBulkDataTransferComplete() {
                return this.payloadCase_ == 184;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataTransferComplete getBulkDataTransferComplete() {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> singleFieldBuilderV3 = this.bulkDataTransferCompleteBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 184) {
                        return (Bulkdata.BulkDataTransferComplete) this.payload_;
                    }
                    return Bulkdata.BulkDataTransferComplete.getDefaultInstance();
                }
                if (this.payloadCase_ == 184) {
                    return (Bulkdata.BulkDataTransferComplete) singleFieldBuilderV3.getMessage();
                }
                return Bulkdata.BulkDataTransferComplete.getDefaultInstance();
            }

            public Builder setBulkDataTransferComplete(Bulkdata.BulkDataTransferComplete bulkDataTransferComplete) {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> singleFieldBuilderV3 = this.bulkDataTransferCompleteBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bulkDataTransferComplete.getClass();
                    this.payload_ = bulkDataTransferComplete;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bulkDataTransferComplete);
                }
                this.payloadCase_ = 184;
                return this;
            }

            public Builder setBulkDataTransferComplete(Bulkdata.BulkDataTransferComplete.Builder builder) {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> singleFieldBuilderV3 = this.bulkDataTransferCompleteBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 184;
                return this;
            }

            public Builder mergeBulkDataTransferComplete(Bulkdata.BulkDataTransferComplete bulkDataTransferComplete) {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> singleFieldBuilderV3 = this.bulkDataTransferCompleteBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 184 && this.payload_ != Bulkdata.BulkDataTransferComplete.getDefaultInstance()) {
                        this.payload_ = Bulkdata.BulkDataTransferComplete.newBuilder((Bulkdata.BulkDataTransferComplete) this.payload_).mergeFrom(bulkDataTransferComplete).buildPartial();
                    } else {
                        this.payload_ = bulkDataTransferComplete;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 184) {
                    singleFieldBuilderV3.mergeFrom(bulkDataTransferComplete);
                } else {
                    singleFieldBuilderV3.setMessage(bulkDataTransferComplete);
                }
                this.payloadCase_ = 184;
                return this;
            }

            public Builder clearBulkDataTransferComplete() {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> singleFieldBuilderV3 = this.bulkDataTransferCompleteBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 184) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 184) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Bulkdata.BulkDataTransferComplete.Builder getBulkDataTransferCompleteBuilder() {
                return (Bulkdata.BulkDataTransferComplete.Builder) getBulkDataTransferCompleteFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataTransferCompleteOrBuilder getBulkDataTransferCompleteOrBuilder() {
                SingleFieldBuilderV3<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 184 && (singleFieldBuilderV3 = this.bulkDataTransferCompleteBuilder_) != null) {
                    return (Bulkdata.BulkDataTransferCompleteOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 184) {
                    return (Bulkdata.BulkDataTransferComplete) this.payload_;
                }
                return Bulkdata.BulkDataTransferComplete.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> getBulkDataTransferCompleteFieldBuilder() {
                if (this.bulkDataTransferCompleteBuilder_ == null) {
                    if (this.payloadCase_ != 184) {
                        this.payload_ = Bulkdata.BulkDataTransferComplete.getDefaultInstance();
                    }
                    this.bulkDataTransferCompleteBuilder_ = new SingleFieldBuilderV3<>((Bulkdata.BulkDataTransferComplete) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 184;
                onChanged();
                return this.bulkDataTransferCompleteBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasStopBulkDataTransfer() {
                return this.payloadCase_ == 185;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.StopBulkDataTransfer getStopBulkDataTransfer() {
                SingleFieldBuilderV3<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> singleFieldBuilderV3 = this.stopBulkDataTransferBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 185) {
                        return (Bulkdata.StopBulkDataTransfer) this.payload_;
                    }
                    return Bulkdata.StopBulkDataTransfer.getDefaultInstance();
                }
                if (this.payloadCase_ == 185) {
                    return (Bulkdata.StopBulkDataTransfer) singleFieldBuilderV3.getMessage();
                }
                return Bulkdata.StopBulkDataTransfer.getDefaultInstance();
            }

            public Builder setStopBulkDataTransfer(Bulkdata.StopBulkDataTransfer stopBulkDataTransfer) {
                SingleFieldBuilderV3<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> singleFieldBuilderV3 = this.stopBulkDataTransferBuilder_;
                if (singleFieldBuilderV3 == null) {
                    stopBulkDataTransfer.getClass();
                    this.payload_ = stopBulkDataTransfer;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(stopBulkDataTransfer);
                }
                this.payloadCase_ = 185;
                return this;
            }

            public Builder setStopBulkDataTransfer(Bulkdata.StopBulkDataTransfer.Builder builder) {
                SingleFieldBuilderV3<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> singleFieldBuilderV3 = this.stopBulkDataTransferBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 185;
                return this;
            }

            public Builder mergeStopBulkDataTransfer(Bulkdata.StopBulkDataTransfer stopBulkDataTransfer) {
                SingleFieldBuilderV3<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> singleFieldBuilderV3 = this.stopBulkDataTransferBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 185 && this.payload_ != Bulkdata.StopBulkDataTransfer.getDefaultInstance()) {
                        this.payload_ = Bulkdata.StopBulkDataTransfer.newBuilder((Bulkdata.StopBulkDataTransfer) this.payload_).mergeFrom(stopBulkDataTransfer).buildPartial();
                    } else {
                        this.payload_ = stopBulkDataTransfer;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 185) {
                    singleFieldBuilderV3.mergeFrom(stopBulkDataTransfer);
                } else {
                    singleFieldBuilderV3.setMessage(stopBulkDataTransfer);
                }
                this.payloadCase_ = 185;
                return this;
            }

            public Builder clearStopBulkDataTransfer() {
                SingleFieldBuilderV3<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> singleFieldBuilderV3 = this.stopBulkDataTransferBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 185) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 185) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Bulkdata.StopBulkDataTransfer.Builder getStopBulkDataTransferBuilder() {
                return (Bulkdata.StopBulkDataTransfer.Builder) getStopBulkDataTransferFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.StopBulkDataTransferOrBuilder getStopBulkDataTransferOrBuilder() {
                SingleFieldBuilderV3<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 185 && (singleFieldBuilderV3 = this.stopBulkDataTransferBuilder_) != null) {
                    return (Bulkdata.StopBulkDataTransferOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 185) {
                    return (Bulkdata.StopBulkDataTransfer) this.payload_;
                }
                return Bulkdata.StopBulkDataTransfer.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> getStopBulkDataTransferFieldBuilder() {
                if (this.stopBulkDataTransferBuilder_ == null) {
                    if (this.payloadCase_ != 185) {
                        this.payload_ = Bulkdata.StopBulkDataTransfer.getDefaultInstance();
                    }
                    this.stopBulkDataTransferBuilder_ = new SingleFieldBuilderV3<>((Bulkdata.StopBulkDataTransfer) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 185;
                onChanged();
                return this.stopBulkDataTransferBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasNotifyBulkDataAvailable() {
                return this.payloadCase_ == 186;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.NotifyBulkDataAvailable getNotifyBulkDataAvailable() {
                SingleFieldBuilderV3<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> singleFieldBuilderV3 = this.notifyBulkDataAvailableBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 186) {
                        return (Bulkdata.NotifyBulkDataAvailable) this.payload_;
                    }
                    return Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
                }
                if (this.payloadCase_ == 186) {
                    return (Bulkdata.NotifyBulkDataAvailable) singleFieldBuilderV3.getMessage();
                }
                return Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
            }

            public Builder setNotifyBulkDataAvailable(Bulkdata.NotifyBulkDataAvailable notifyBulkDataAvailable) {
                SingleFieldBuilderV3<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> singleFieldBuilderV3 = this.notifyBulkDataAvailableBuilder_;
                if (singleFieldBuilderV3 == null) {
                    notifyBulkDataAvailable.getClass();
                    this.payload_ = notifyBulkDataAvailable;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(notifyBulkDataAvailable);
                }
                this.payloadCase_ = 186;
                return this;
            }

            public Builder setNotifyBulkDataAvailable(Bulkdata.NotifyBulkDataAvailable.Builder builder) {
                SingleFieldBuilderV3<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> singleFieldBuilderV3 = this.notifyBulkDataAvailableBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.payload_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.payloadCase_ = 186;
                return this;
            }

            public Builder mergeNotifyBulkDataAvailable(Bulkdata.NotifyBulkDataAvailable notifyBulkDataAvailable) {
                SingleFieldBuilderV3<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> singleFieldBuilderV3 = this.notifyBulkDataAvailableBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 186 && this.payload_ != Bulkdata.NotifyBulkDataAvailable.getDefaultInstance()) {
                        this.payload_ = Bulkdata.NotifyBulkDataAvailable.newBuilder((Bulkdata.NotifyBulkDataAvailable) this.payload_).mergeFrom(notifyBulkDataAvailable).buildPartial();
                    } else {
                        this.payload_ = notifyBulkDataAvailable;
                    }
                    onChanged();
                } else if (this.payloadCase_ == 186) {
                    singleFieldBuilderV3.mergeFrom(notifyBulkDataAvailable);
                } else {
                    singleFieldBuilderV3.setMessage(notifyBulkDataAvailable);
                }
                this.payloadCase_ = 186;
                return this;
            }

            public Builder clearNotifyBulkDataAvailable() {
                SingleFieldBuilderV3<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> singleFieldBuilderV3 = this.notifyBulkDataAvailableBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.payloadCase_ == 186) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.payloadCase_ == 186) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public Bulkdata.NotifyBulkDataAvailable.Builder getNotifyBulkDataAvailableBuilder() {
                return (Bulkdata.NotifyBulkDataAvailable.Builder) getNotifyBulkDataAvailableFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.NotifyBulkDataAvailableOrBuilder getNotifyBulkDataAvailableOrBuilder() {
                SingleFieldBuilderV3<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> singleFieldBuilderV3;
                int i = this.payloadCase_;
                if (i == 186 && (singleFieldBuilderV3 = this.notifyBulkDataAvailableBuilder_) != null) {
                    return (Bulkdata.NotifyBulkDataAvailableOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 186) {
                    return (Bulkdata.NotifyBulkDataAvailable) this.payload_;
                }
                return Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
            }

            private SingleFieldBuilderV3<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> getNotifyBulkDataAvailableFieldBuilder() {
                if (this.notifyBulkDataAvailableBuilder_ == null) {
                    if (this.payloadCase_ != 186) {
                        this.payload_ = Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
                    }
                    this.notifyBulkDataAvailableBuilder_ = new SingleFieldBuilderV3<>((Bulkdata.NotifyBulkDataAvailable) this.payload_, getParentForChildren(), isClean());
                    this.payload_ = null;
                }
                this.payloadCase_ = 186;
                onChanged();
                return this.notifyBulkDataAvailableBuilder_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
            }
        }

        public static ControlEnvelope getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ControlEnvelope> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<ControlEnvelope> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public ControlEnvelope getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase;
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase;

        static {
            int[] iArr = new int[ControlEnvelope.PayloadCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase = iArr;
            try {
                iArr[ControlEnvelope.PayloadCase.RESPONSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.RESET_CONNECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.SYNCHRONIZE_SETTINGS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.KEEP_ALIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.REMOVE_DEVICE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_USERS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_CURRENT_USER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.SWITCH_CURRENT_USER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_LOCALES.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.SET_LOCALE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.LAUNCH_APP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.UPGRADE_TRANSPORT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.SWITCH_TRANSPORT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_CENTRAL_INFORMATION.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_DEVICE_INFORMATION.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_DEVICE_CONFIGURATION.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.OVERRIDE_ASSISTANT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.START_SETUP.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.COMPLETE_SETUP.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.NOTIFY_DEVICE_CONFIGURATION.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.UPDATE_DEVICE_INFORMATION.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.NOTIFY_DEVICE_INFORMATION.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_DEVICE_FEATURES.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_FIRMWARE_INFORMATION.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_CACHED_COMPONENT.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.RESET_CACHED_COMPONENT.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.UPDATE_COMPONENT_SEGMENT.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.APPLY_FIRMWARE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_FIRMWARE_UPDATE_PREFERENCES.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.PUSH_METRICS.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.UPDATE_METRICS_MAP.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_STATE.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.SET_STATE.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.SYNCHRONIZE_STATE.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.GET_BULK_DATA_MANIFEST.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.BULK_DATA_MANIFEST_ENTRY.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.REQUEST_BULK_DATA_TRANSFER.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.BULK_DATA_TRANSFER_START.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.BULK_DATA_TRANSFER_COMPLETE.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.STOP_BULK_DATA_TRANSFER.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.NOTIFY_BULK_DATA_AVAILABLE.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[ControlEnvelope.PayloadCase.PAYLOAD_NOT_SET.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            int[] iArr2 = new int[Response.PayloadCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase = iArr2;
            try {
                iArr2[Response.PayloadCase.USER.ordinal()] = 1;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.USERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.LOCALES.ordinal()] = 3;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.CONNECTION_DETAILS.ordinal()] = 4;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.CENTRAL_INFORMATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.DEVICE_INFORMATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.DEVICE_CONFIGURATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.DEVICE_FEATURES.ordinal()] = 8;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.FIRMWARE_COMPONENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.FIRMWARE_INFORMATION.ordinal()] = 10;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.FIRMWARE_UPDATE_PREFERENCES.ordinal()] = 11;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.STATE.ordinal()] = 12;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[Response.PayloadCase.PAYLOAD_NOT_SET.ordinal()] = 13;
            } catch (NoSuchFieldError unused55) {
            }
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"ErrorCode", "User", "Users", "Locales", "ConnectionDetails", "CentralInformation", "DeviceInformation", "DeviceConfiguration", "DeviceFeatures", "FirmwareComponent", "FirmwareInformation", "FirmwareUpdatePreferences", "State", "Payload"});
        Descriptors.Descriptor descriptor3 = getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Command", "Response", "ResetConnection", "SynchronizeSettings", "KeepAlive", "RemoveDevice", "GetUsers", "GetCurrentUser", "SwitchCurrentUser", "GetLocales", "SetLocale", "LaunchApp", "UpgradeTransport", "SwitchTransport", "GetCentralInformation", "GetDeviceInformation", "GetDeviceConfiguration", "OverrideAssistant", "StartSetup", "CompleteSetup", "NotifyDeviceConfiguration", "UpdateDeviceInformation", "NotifyDeviceInformation", "GetDeviceFeatures", "GetFirmwareInformation", "GetCachedComponent", "ResetCachedComponent", "UpdateComponentSegment", "ApplyFirmware", "GetFirmwareUpdatePreferences", "PushMetrics", "UpdateMetricsMap", "GetState", "SetState", "SynchronizeState", "GetBulkDataManifest", "BulkDataManifestEntry", "RequestBulkDataTransfer", "BulkDataTransferStart", "BulkDataTransferComplete", "StopBulkDataTransfer", "NotifyBulkDataAvailable", "Payload"});
        Common.getDescriptor();
        System.getDescriptor();
        Transport.getDescriptor();
        Central.getDescriptor();
        Device.getDescriptor();
        Firmware.getDescriptor();
        Metrics.getDescriptor();
        StateOuterClass.getDescriptor();
        Bulkdata.getDescriptor();
    }
}
