package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.google.protobuf.h1;
import com.google.protobuf.k;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.l2;
import com.google.protobuf.m;
import com.google.protobuf.m0;
import com.google.protobuf.n0;
import com.google.protobuf.n1;
import com.google.protobuf.q;
import com.google.protobuf.v2;
import com.google.protobuf.x;
import com.google.protobuf.x2;
import com.google.protobuf.y1;
import com.google.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public final class Accessories {
    private static q.h descriptor = q.h.q(new String[]{"\n\u0011accessories.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\u001a\fcommon.proto\u001a\fsystem.proto\u001a\u000ftransport.proto\u001a\rcentral.proto\u001a\fdevice.proto\u001a\u000efirmware.proto\u001a\rmetrics.proto\u001a\u000bstate.proto\u001a\u000ebulkdata.proto\"\u0098\r\n\bResponse\u0012s\n\nerror_code\u0018\u0001 \u0001(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ErrorCode\u0012j\n\u0004user\u0018\f \u0001(\u000b2Z.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UserH\u0000\u0012l\n\u0005users\u0018\u000b \u0001(\u000b2[.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UsersH\u0000\u0012p\n\u0007locales\u0018\u0015 \u0001(\u000b2].com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.LocalesH\u0000\u0012\u0085\u0001\n\u0012connection_details\u0018\b \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ConnectionDetailsH\u0000\u0012\u0087\u0001\n\u0013central_information\u0018\r \u0001(\u000b2h.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.CentralInformationH\u0000\u0012\u0085\u0001\n\u0012device_information\u0018\u0003 \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceInformationH\u0000\u0012\u0089\u0001\n\u0014device_configuration\u0018\n \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceConfigurationH\u0000\u0012\u007f\n\u000fdevice_features\u0018\u001c \u0001(\u000b2d.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceFeaturesH\u0000\u0012\u0085\u0001\n\u0012firmware_component\u0018\u0002 \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareComponentH\u0000\u0012\u0089\u0001\n\u0014firmware_information\u0018\u0005 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareInformationH\u0000\u0012\u0096\u0001\n\u001bfirmware_update_preferences\u0018\u0006 \u0001(\u000b2o.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareUpdatePreferencesH\u0000\u0012l\n\u0005state\u0018\u0007 \u0001(\u000b2[.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StateH\u0000B\t\n\u0007payload\"Ó,\n\u000fControlEnvelope\u0012n\n\u0007command\u0018\u0001 \u0001(\u000e2].com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Command\u0012r\n\bresponse\u0018\t \u0001(\u000b2^.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ResponseH\u0000\u0012\u0081\u0001\n\u0010reset_connection\u00183 \u0001(\u000b2e.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ResetConnectionH\u0000\u0012\u0089\u0001\n\u0014synchronize_settings\u00182 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SynchronizeSettingsH\u0000\u0012u\n\nkeep_alive\u00187 \u0001(\u000b2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.KeepAliveH\u0000\u0012{\n\rremove_device\u00188 \u0001(\u000b2b.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.RemoveDeviceH\u0000\u0012s\n\tget_users\u00184 \u0001(\u000b2^.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetUsersH\u0000\u0012\u0080\u0001\n\u0010get_current_user\u00186 \u0001(\u000b2d.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetCurrentUserH\u0000\u0012\u0086\u0001\n\u0013switch_current_user\u00185 \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SwitchCurrentUserH\u0000\u0012w\n\u000bget_locales\u00189 \u0001(\u000b2`.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetLocalesH\u0000\u0012u\n\nset_locale\u0018: \u0001(\u000b2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SetLocaleH\u0000\u0012u\n\nlaunch_app\u0018; \u0001(\u000b2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.LaunchAppH\u0000\u0012\u0083\u0001\n\u0011upgrade_transport\u0018\u001e \u0001(\u000b2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UpgradeTransportH\u0000\u0012\u0081\u0001\n\u0010switch_transport\u0018\u001f \u0001(\u000b2e.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SwitchTransportH\u0000\u0012\u008e\u0001\n\u0017get_central_information\u0018g \u0001(\u000b2k.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetCentralInformationH\u0000\u0012\u008c\u0001\n\u0016get_device_information\u0018\u0014 \u0001(\u000b2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetDeviceInformationH\u0000\u0012\u0090\u0001\n\u0018get_device_configuration\u0018\u0015 \u0001(\u000b2l.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetDeviceConfigurationH\u0000\u0012\u0085\u0001\n\u0012override_assistant\u0018\u0016 \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.OverrideAssistantH\u0000\u0012w\n\u000bstart_setup\u0018\u0017 \u0001(\u000b2`.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StartSetupH\u0000\u0012}\n\u000ecomplete_setup\u0018\u0018 \u0001(\u000b2c.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.CompleteSetupH\u0000\u0012\u0096\u0001\n\u001bnotify_device_configuration\u0018\u0019 \u0001(\u000b2o.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.NotifyDeviceConfigurationH\u0000\u0012\u0092\u0001\n\u0019update_device_information\u0018\u001a \u0001(\u000b2m.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UpdateDeviceInformationH\u0000\u0012\u0092\u0001\n\u0019notify_device_information\u0018\u001b \u0001(\u000b2m.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.NotifyDeviceInformationH\u0000\u0012\u0086\u0001\n\u0013get_device_features\u0018\u001c \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetDeviceFeaturesH\u0000\u0012\u0090\u0001\n\u0018get_firmware_information\u0018Z \u0001(\u000b2l.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetFirmwareInformationH\u0000\u0012\u0088\u0001\n\u0014get_cached_component\u0018\\ \u0001(\u000b2h.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetCachedComponentH\u0000\u0012\u008c\u0001\n\u0016reset_cached_component\u0018] \u0001(\u000b2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ResetCachedComponentH\u0000\u0012\u0090\u0001\n\u0018update_component_segment\u0018^ \u0001(\u000b2l.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UpdateComponentSegmentH\u0000\u0012}\n\u000eapply_firmware\u0018_ \u0001(\u000b2c.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ApplyFirmwareH\u0000\u0012\u009d\u0001\n\u001fget_firmware_update_preferences\u0018[ \u0001(\u000b2r.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetFirmwareUpdatePreferencesH\u0000\u0012y\n\fpush_metrics\u0018x \u0001(\u000b2a.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.PushMetricsH\u0000\u0012\u0084\u0001\n\u0012update_metrics_map\u0018y \u0001(\u000b2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UpdateMetricsMapH\u0000\u0012s\n\tget_state\u0018d \u0001(\u000b2^.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetStateH\u0000\u0012s\n\tset_state\u0018e \u0001(\u000b2^.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SetStateH\u0000\u0012\u0083\u0001\n\u0011synchronize_state\u0018f \u0001(\u000b2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SynchronizeStateH\u0000\u0012\u008c\u0001\n\u0016get_bulk_data_manifest\u0018´\u0001 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.GetBulkDataManifestH\u0000\u0012\u0090\u0001\n\u0018bulk_data_manifest_entry\u0018µ\u0001 \u0001(\u000b2k.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.BulkDataManifestEntryH\u0000\u0012\u0094\u0001\n\u001arequest_bulk_data_transfer\u0018¶\u0001 \u0001(\u000b2m.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.RequestBulkDataTransferH\u0000\u0012\u0090\u0001\n\u0018bulk_data_transfer_start\u0018·\u0001 \u0001(\u000b2k.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.BulkDataTransferStartH\u0000\u0012\u0096\u0001\n\u001bbulk_data_transfer_complete\u0018¸\u0001 \u0001(\u000b2n.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.BulkDataTransferCompleteH\u0000\u0012\u008e\u0001\n\u0017stop_bulk_data_transfer\u0018¹\u0001 \u0001(\u000b2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.StopBulkDataTransferH\u0000\u0012\u0094\u0001\n\u001anotify_bulk_data_available\u0018º\u0001 \u0001(\u000b2m.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.NotifyBulkDataAvailableH\u0000B\t\n\u0007payload*õ\u0007\n\u0007Command\u0012\b\n\u0004NONE\u0010\u0000\u0012\u0014\n\u0010RESET_CONNECTION\u00103\u0012\u0018\n\u0014SYNCHRONIZE_SETTINGS\u00102\u0012\u000e\n\nKEEP_ALIVE\u00107\u0012\u0011\n\rREMOVE_DEVICE\u00108\u0012\r\n\tGET_USERS\u00104\u0012\u0014\n\u0010GET_CURRENT_USER\u00106\u0012\u0017\n\u0013SWITCH_CURRENT_USER\u00105\u0012\u000f\n\u000bGET_LOCALES\u00109\u0012\u000e\n\nSET_LOCALE\u0010:\u0012\u000e\n\nLAUNCH_APP\u0010;\u0012\u0015\n\u0011UPGRADE_TRANSPORT\u0010\u001e\u0012\u0014\n\u0010SWITCH_TRANSPORT\u0010\u001f\u0012\u001b\n\u0017GET_CENTRAL_INFORMATION\u0010g\u0012\u001a\n\u0016GET_DEVICE_INFORMATION\u0010\u0014\u0012\u001c\n\u0018GET_DEVICE_CONFIGURATION\u0010\u0015\u0012\u0016\n\u0012OVERRIDE_ASSISTANT\u0010\u0016\u0012\u000f\n\u000bSTART_SETUP\u0010\u0017\u0012\u0012\n\u000eCOMPLETE_SETUP\u0010\u0018\u0012\u001f\n\u001bNOTIFY_DEVICE_CONFIGURATION\u0010\u0019\u0012\u001d\n\u0019UPDATE_DEVICE_INFORMATION\u0010\u001a\u0012\u001d\n\u0019NOTIFY_DEVICE_INFORMATION\u0010\u001b\u0012\u0017\n\u0013GET_DEVICE_FEATURES\u0010\u001c\u0012\u001c\n\u0018GET_FIRMWARE_INFORMATION\u0010Z\u0012\u0018\n\u0014GET_CACHED_COMPONENT\u0010\\\u0012\u001a\n\u0016RESET_CACHED_COMPONENT\u0010]\u0012\u001c\n\u0018UPDATE_COMPONENT_SEGMENT\u0010^\u0012\u0012\n\u000eAPPLY_FIRMWARE\u0010_\u0012#\n\u001fGET_FIRMWARE_UPDATE_PREFERENCES\u0010[\u0012\u0010\n\fPUSH_METRICS\u0010x\u0012\u0016\n\u0012UPDATE_METRICS_MAP\u0010y\u0012\r\n\tGET_STATE\u0010d\u0012\r\n\tSET_STATE\u0010e\u0012\u0015\n\u0011SYNCHRONIZE_STATE\u0010f\u0012\u001b\n\u0016GET_BULK_DATA_MANIFEST\u0010´\u0001\u0012\u001d\n\u0018BULK_DATA_MANIFEST_ENTRY\u0010µ\u0001\u0012\u001f\n\u001aREQUEST_BULK_DATA_TRANSFER\u0010¶\u0001\u0012\u001d\n\u0018BULK_DATA_TRANSFER_START\u0010·\u0001\u0012 \n\u001bBULK_DATA_TRANSFER_COMPLETE\u0010¸\u0001\u0012\u001c\n\u0017STOP_BULK_DATA_TRANSFER\u0010¹\u0001\u0012\u001f\n\u001aNOTIFY_BULK_DATA_AVAILABLE\u0010º\u0001b\u0006proto3"}, new q.h[]{Common.getDescriptor(), System.getDescriptor(), Transport.getDescriptor(), Central.getDescriptor(), Device.getDescriptor(), Firmware.getDescriptor(), Metrics.getDescriptor(), StateOuterClass.getDescriptor(), Bulkdata.getDescriptor()});
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_fieldAccessorTable;

    public enum Command implements m0.c {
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
        private static final m0.d<Command> internalValueMap = new a();
        private static final Command[] VALUES = values();

        class a implements m0.d<Command> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Command findValueByNumber(int i) {
                return Command.forNumber(i);
            }
        }

        Command(int i) {
            this.value = i;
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
            if (i == 121) {
                return UPDATE_METRICS_MAP;
            }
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

        public static final q.e getDescriptor() {
            return (q.e) Accessories.getDescriptor().i().get(0);
        }

        public static m0.d<Command> internalGetValueMap() {
            return internalValueMap;
        }

        public final q.e getDescriptorForType() {
            return getDescriptor();
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final q.f getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return (q.f) getDescriptor().j().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }

        @Deprecated
        public static Command valueOf(int i) {
            return forNumber(i);
        }

        public static Command valueOf(q.f fVar) {
            if (fVar.g() == getDescriptor()) {
                if (fVar.f() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[fVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public static final class ControlEnvelope extends k0 implements ControlEnvelopeOrBuilder {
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
        private static final y1<ControlEnvelope> PARSER = new a();

        public enum PayloadCase implements m0.c {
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
                if (i == 121) {
                    return UPDATE_METRICS_MAP;
                }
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

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static PayloadCase valueOf(int i) {
                return forNumber(i);
            }
        }

        class a extends com.google.protobuf.c<ControlEnvelope> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ControlEnvelope j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ControlEnvelope.newBuilder();
                try {
                    builderNewBuilder.m3254mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3233buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3233buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3233buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3233buildPartial());
                }
            }
        }

        public static ControlEnvelope getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3227toBuilder();
        }

        public static ControlEnvelope parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static ControlEnvelope parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ControlEnvelope) PARSER.i(byteBuffer);
        }

        public static y1<ControlEnvelope> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ControlEnvelope)) {
                return super/*com.google.protobuf.a*/.equals(obj);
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.ApplyFirmware getApplyFirmware() {
            return this.payloadCase_ == 95 ? (Firmware.ApplyFirmware) this.payload_ : Firmware.ApplyFirmware.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.ApplyFirmwareOrBuilder getApplyFirmwareOrBuilder() {
            return this.payloadCase_ == 95 ? (Firmware.ApplyFirmware) this.payload_ : Firmware.ApplyFirmware.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataManifestEntry getBulkDataManifestEntry() {
            return this.payloadCase_ == 181 ? (Bulkdata.BulkDataManifestEntry) this.payload_ : Bulkdata.BulkDataManifestEntry.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataManifestEntryOrBuilder getBulkDataManifestEntryOrBuilder() {
            return this.payloadCase_ == 181 ? (Bulkdata.BulkDataManifestEntry) this.payload_ : Bulkdata.BulkDataManifestEntry.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataTransferComplete getBulkDataTransferComplete() {
            return this.payloadCase_ == 184 ? (Bulkdata.BulkDataTransferComplete) this.payload_ : Bulkdata.BulkDataTransferComplete.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataTransferCompleteOrBuilder getBulkDataTransferCompleteOrBuilder() {
            return this.payloadCase_ == 184 ? (Bulkdata.BulkDataTransferComplete) this.payload_ : Bulkdata.BulkDataTransferComplete.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataTransferStart getBulkDataTransferStart() {
            return this.payloadCase_ == 183 ? (Bulkdata.BulkDataTransferStart) this.payload_ : Bulkdata.BulkDataTransferStart.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.BulkDataTransferStartOrBuilder getBulkDataTransferStartOrBuilder() {
            return this.payloadCase_ == 183 ? (Bulkdata.BulkDataTransferStart) this.payload_ : Bulkdata.BulkDataTransferStart.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Command getCommand() {
            Command commandValueOf = Command.valueOf(this.command_);
            return commandValueOf == null ? Command.UNRECOGNIZED : commandValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public int getCommandValue() {
            return this.command_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.CompleteSetup getCompleteSetup() {
            return this.payloadCase_ == 24 ? (Device.CompleteSetup) this.payload_ : Device.CompleteSetup.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.CompleteSetupOrBuilder getCompleteSetupOrBuilder() {
            return this.payloadCase_ == 24 ? (Device.CompleteSetup) this.payload_ : Device.CompleteSetup.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.GetBulkDataManifest getGetBulkDataManifest() {
            return this.payloadCase_ == 180 ? (Bulkdata.GetBulkDataManifest) this.payload_ : Bulkdata.GetBulkDataManifest.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.GetBulkDataManifestOrBuilder getGetBulkDataManifestOrBuilder() {
            return this.payloadCase_ == 180 ? (Bulkdata.GetBulkDataManifest) this.payload_ : Bulkdata.GetBulkDataManifest.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetCachedComponent getGetCachedComponent() {
            return this.payloadCase_ == 92 ? (Firmware.GetCachedComponent) this.payload_ : Firmware.GetCachedComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetCachedComponentOrBuilder getGetCachedComponentOrBuilder() {
            return this.payloadCase_ == 92 ? (Firmware.GetCachedComponent) this.payload_ : Firmware.GetCachedComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Central.GetCentralInformation getGetCentralInformation() {
            return this.payloadCase_ == 103 ? (Central.GetCentralInformation) this.payload_ : Central.GetCentralInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Central.GetCentralInformationOrBuilder getGetCentralInformationOrBuilder() {
            return this.payloadCase_ == 103 ? (Central.GetCentralInformation) this.payload_ : Central.GetCentralInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetCurrentUser getGetCurrentUser() {
            return this.payloadCase_ == 54 ? (System.GetCurrentUser) this.payload_ : System.GetCurrentUser.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetCurrentUserOrBuilder getGetCurrentUserOrBuilder() {
            return this.payloadCase_ == 54 ? (System.GetCurrentUser) this.payload_ : System.GetCurrentUser.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceConfiguration getGetDeviceConfiguration() {
            return this.payloadCase_ == 21 ? (Device.GetDeviceConfiguration) this.payload_ : Device.GetDeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceConfigurationOrBuilder getGetDeviceConfigurationOrBuilder() {
            return this.payloadCase_ == 21 ? (Device.GetDeviceConfiguration) this.payload_ : Device.GetDeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceFeatures getGetDeviceFeatures() {
            return this.payloadCase_ == 28 ? (Device.GetDeviceFeatures) this.payload_ : Device.GetDeviceFeatures.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceFeaturesOrBuilder getGetDeviceFeaturesOrBuilder() {
            return this.payloadCase_ == 28 ? (Device.GetDeviceFeatures) this.payload_ : Device.GetDeviceFeatures.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceInformation getGetDeviceInformation() {
            return this.payloadCase_ == 20 ? (Device.GetDeviceInformation) this.payload_ : Device.GetDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.GetDeviceInformationOrBuilder getGetDeviceInformationOrBuilder() {
            return this.payloadCase_ == 20 ? (Device.GetDeviceInformation) this.payload_ : Device.GetDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetFirmwareInformation getGetFirmwareInformation() {
            return this.payloadCase_ == 90 ? (Firmware.GetFirmwareInformation) this.payload_ : Firmware.GetFirmwareInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetFirmwareInformationOrBuilder getGetFirmwareInformationOrBuilder() {
            return this.payloadCase_ == 90 ? (Firmware.GetFirmwareInformation) this.payload_ : Firmware.GetFirmwareInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetFirmwareUpdatePreferences getGetFirmwareUpdatePreferences() {
            return this.payloadCase_ == 91 ? (Firmware.GetFirmwareUpdatePreferences) this.payload_ : Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.GetFirmwareUpdatePreferencesOrBuilder getGetFirmwareUpdatePreferencesOrBuilder() {
            return this.payloadCase_ == 91 ? (Firmware.GetFirmwareUpdatePreferences) this.payload_ : Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetLocales getGetLocales() {
            return this.payloadCase_ == 57 ? (System.GetLocales) this.payload_ : System.GetLocales.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetLocalesOrBuilder getGetLocalesOrBuilder() {
            return this.payloadCase_ == 57 ? (System.GetLocales) this.payload_ : System.GetLocales.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.GetState getGetState() {
            return this.payloadCase_ == 100 ? (StateOuterClass.GetState) this.payload_ : StateOuterClass.GetState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.GetStateOrBuilder getGetStateOrBuilder() {
            return this.payloadCase_ == 100 ? (StateOuterClass.GetState) this.payload_ : StateOuterClass.GetState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetUsers getGetUsers() {
            return this.payloadCase_ == 52 ? (System.GetUsers) this.payload_ : System.GetUsers.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.GetUsersOrBuilder getGetUsersOrBuilder() {
            return this.payloadCase_ == 52 ? (System.GetUsers) this.payload_ : System.GetUsers.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.KeepAlive getKeepAlive() {
            return this.payloadCase_ == 55 ? (System.KeepAlive) this.payload_ : System.KeepAlive.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.KeepAliveOrBuilder getKeepAliveOrBuilder() {
            return this.payloadCase_ == 55 ? (System.KeepAlive) this.payload_ : System.KeepAlive.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.LaunchApp getLaunchApp() {
            return this.payloadCase_ == 59 ? (System.LaunchApp) this.payload_ : System.LaunchApp.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.LaunchAppOrBuilder getLaunchAppOrBuilder() {
            return this.payloadCase_ == 59 ? (System.LaunchApp) this.payload_ : System.LaunchApp.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.NotifyBulkDataAvailable getNotifyBulkDataAvailable() {
            return this.payloadCase_ == 186 ? (Bulkdata.NotifyBulkDataAvailable) this.payload_ : Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.NotifyBulkDataAvailableOrBuilder getNotifyBulkDataAvailableOrBuilder() {
            return this.payloadCase_ == 186 ? (Bulkdata.NotifyBulkDataAvailable) this.payload_ : Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.NotifyDeviceConfiguration getNotifyDeviceConfiguration() {
            return this.payloadCase_ == 25 ? (Device.NotifyDeviceConfiguration) this.payload_ : Device.NotifyDeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.NotifyDeviceConfigurationOrBuilder getNotifyDeviceConfigurationOrBuilder() {
            return this.payloadCase_ == 25 ? (Device.NotifyDeviceConfiguration) this.payload_ : Device.NotifyDeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.NotifyDeviceInformation getNotifyDeviceInformation() {
            return this.payloadCase_ == 27 ? (Device.NotifyDeviceInformation) this.payload_ : Device.NotifyDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.NotifyDeviceInformationOrBuilder getNotifyDeviceInformationOrBuilder() {
            return this.payloadCase_ == 27 ? (Device.NotifyDeviceInformation) this.payload_ : Device.NotifyDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.OverrideAssistant getOverrideAssistant() {
            return this.payloadCase_ == 22 ? (Device.OverrideAssistant) this.payload_ : Device.OverrideAssistant.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.OverrideAssistantOrBuilder getOverrideAssistantOrBuilder() {
            return this.payloadCase_ == 22 ? (Device.OverrideAssistant) this.payload_ : Device.OverrideAssistant.getDefaultInstance();
        }

        public y1<ControlEnvelope> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public PayloadCase getPayloadCase() {
            return PayloadCase.forNumber(this.payloadCase_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Metrics.PushMetrics getPushMetrics() {
            return this.payloadCase_ == 120 ? (Metrics.PushMetrics) this.payload_ : Metrics.PushMetrics.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Metrics.PushMetricsOrBuilder getPushMetricsOrBuilder() {
            return this.payloadCase_ == 120 ? (Metrics.PushMetrics) this.payload_ : Metrics.PushMetrics.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.RemoveDevice getRemoveDevice() {
            return this.payloadCase_ == 56 ? (System.RemoveDevice) this.payload_ : System.RemoveDevice.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.RemoveDeviceOrBuilder getRemoveDeviceOrBuilder() {
            return this.payloadCase_ == 56 ? (System.RemoveDevice) this.payload_ : System.RemoveDevice.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.RequestBulkDataTransfer getRequestBulkDataTransfer() {
            return this.payloadCase_ == 182 ? (Bulkdata.RequestBulkDataTransfer) this.payload_ : Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.RequestBulkDataTransferOrBuilder getRequestBulkDataTransferOrBuilder() {
            return this.payloadCase_ == 182 ? (Bulkdata.RequestBulkDataTransfer) this.payload_ : Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.ResetCachedComponent getResetCachedComponent() {
            return this.payloadCase_ == 93 ? (Firmware.ResetCachedComponent) this.payload_ : Firmware.ResetCachedComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.ResetCachedComponentOrBuilder getResetCachedComponentOrBuilder() {
            return this.payloadCase_ == 93 ? (Firmware.ResetCachedComponent) this.payload_ : Firmware.ResetCachedComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.ResetConnection getResetConnection() {
            return this.payloadCase_ == 51 ? (System.ResetConnection) this.payload_ : System.ResetConnection.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.ResetConnectionOrBuilder getResetConnectionOrBuilder() {
            return this.payloadCase_ == 51 ? (System.ResetConnection) this.payload_ : System.ResetConnection.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Response getResponse() {
            return this.payloadCase_ == 9 ? (Response) this.payload_ : Response.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public ResponseOrBuilder getResponseOrBuilder() {
            return this.payloadCase_ == 9 ? (Response) this.payload_ : Response.getDefaultInstance();
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = this.command_ != Command.NONE.getNumber() ? m.l(1, this.command_) : 0;
            if (this.payloadCase_ == 9) {
                iL += m.G(9, (Response) this.payload_);
            }
            if (this.payloadCase_ == 20) {
                iL += m.G(20, (Device.GetDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 21) {
                iL += m.G(21, (Device.GetDeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 22) {
                iL += m.G(22, (Device.OverrideAssistant) this.payload_);
            }
            if (this.payloadCase_ == 23) {
                iL += m.G(23, (Device.StartSetup) this.payload_);
            }
            if (this.payloadCase_ == 24) {
                iL += m.G(24, (Device.CompleteSetup) this.payload_);
            }
            if (this.payloadCase_ == 25) {
                iL += m.G(25, (Device.NotifyDeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 26) {
                iL += m.G(26, (Device.UpdateDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 27) {
                iL += m.G(27, (Device.NotifyDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 28) {
                iL += m.G(28, (Device.GetDeviceFeatures) this.payload_);
            }
            if (this.payloadCase_ == 30) {
                iL += m.G(30, (Transport.UpgradeTransport) this.payload_);
            }
            if (this.payloadCase_ == 31) {
                iL += m.G(31, (Transport.SwitchTransport) this.payload_);
            }
            if (this.payloadCase_ == 50) {
                iL += m.G(50, (System.SynchronizeSettings) this.payload_);
            }
            if (this.payloadCase_ == 51) {
                iL += m.G(51, (System.ResetConnection) this.payload_);
            }
            if (this.payloadCase_ == 52) {
                iL += m.G(52, (System.GetUsers) this.payload_);
            }
            if (this.payloadCase_ == 53) {
                iL += m.G(53, (System.SwitchCurrentUser) this.payload_);
            }
            if (this.payloadCase_ == 54) {
                iL += m.G(54, (System.GetCurrentUser) this.payload_);
            }
            if (this.payloadCase_ == 55) {
                iL += m.G(55, (System.KeepAlive) this.payload_);
            }
            if (this.payloadCase_ == 56) {
                iL += m.G(56, (System.RemoveDevice) this.payload_);
            }
            if (this.payloadCase_ == 57) {
                iL += m.G(57, (System.GetLocales) this.payload_);
            }
            if (this.payloadCase_ == 58) {
                iL += m.G(58, (System.SetLocale) this.payload_);
            }
            if (this.payloadCase_ == 59) {
                iL += m.G(59, (System.LaunchApp) this.payload_);
            }
            if (this.payloadCase_ == 90) {
                iL += m.G(90, (Firmware.GetFirmwareInformation) this.payload_);
            }
            if (this.payloadCase_ == 91) {
                iL += m.G(91, (Firmware.GetFirmwareUpdatePreferences) this.payload_);
            }
            if (this.payloadCase_ == 92) {
                iL += m.G(92, (Firmware.GetCachedComponent) this.payload_);
            }
            if (this.payloadCase_ == 93) {
                iL += m.G(93, (Firmware.ResetCachedComponent) this.payload_);
            }
            if (this.payloadCase_ == 94) {
                iL += m.G(94, (Firmware.UpdateComponentSegment) this.payload_);
            }
            if (this.payloadCase_ == 95) {
                iL += m.G(95, (Firmware.ApplyFirmware) this.payload_);
            }
            if (this.payloadCase_ == 100) {
                iL += m.G(100, (StateOuterClass.GetState) this.payload_);
            }
            if (this.payloadCase_ == 101) {
                iL += m.G(101, (StateOuterClass.SetState) this.payload_);
            }
            if (this.payloadCase_ == 102) {
                iL += m.G(102, (StateOuterClass.SynchronizeState) this.payload_);
            }
            if (this.payloadCase_ == 103) {
                iL += m.G(103, (Central.GetCentralInformation) this.payload_);
            }
            if (this.payloadCase_ == 120) {
                iL += m.G(120, (Metrics.PushMetrics) this.payload_);
            }
            if (this.payloadCase_ == 121) {
                iL += m.G(121, (Metrics.UpdateMetricsMap) this.payload_);
            }
            if (this.payloadCase_ == 180) {
                iL += m.G(180, (Bulkdata.GetBulkDataManifest) this.payload_);
            }
            if (this.payloadCase_ == 181) {
                iL += m.G(181, (Bulkdata.BulkDataManifestEntry) this.payload_);
            }
            if (this.payloadCase_ == 182) {
                iL += m.G(182, (Bulkdata.RequestBulkDataTransfer) this.payload_);
            }
            if (this.payloadCase_ == 183) {
                iL += m.G(183, (Bulkdata.BulkDataTransferStart) this.payload_);
            }
            if (this.payloadCase_ == 184) {
                iL += m.G(184, (Bulkdata.BulkDataTransferComplete) this.payload_);
            }
            if (this.payloadCase_ == 185) {
                iL += m.G(185, (Bulkdata.StopBulkDataTransfer) this.payload_);
            }
            if (this.payloadCase_ == 186) {
                iL += m.G(186, (Bulkdata.NotifyBulkDataAvailable) this.payload_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SetLocale getSetLocale() {
            return this.payloadCase_ == 58 ? (System.SetLocale) this.payload_ : System.SetLocale.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SetLocaleOrBuilder getSetLocaleOrBuilder() {
            return this.payloadCase_ == 58 ? (System.SetLocale) this.payload_ : System.SetLocale.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.SetState getSetState() {
            return this.payloadCase_ == 101 ? (StateOuterClass.SetState) this.payload_ : StateOuterClass.SetState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.SetStateOrBuilder getSetStateOrBuilder() {
            return this.payloadCase_ == 101 ? (StateOuterClass.SetState) this.payload_ : StateOuterClass.SetState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.StartSetup getStartSetup() {
            return this.payloadCase_ == 23 ? (Device.StartSetup) this.payload_ : Device.StartSetup.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.StartSetupOrBuilder getStartSetupOrBuilder() {
            return this.payloadCase_ == 23 ? (Device.StartSetup) this.payload_ : Device.StartSetup.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.StopBulkDataTransfer getStopBulkDataTransfer() {
            return this.payloadCase_ == 185 ? (Bulkdata.StopBulkDataTransfer) this.payload_ : Bulkdata.StopBulkDataTransfer.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Bulkdata.StopBulkDataTransferOrBuilder getStopBulkDataTransferOrBuilder() {
            return this.payloadCase_ == 185 ? (Bulkdata.StopBulkDataTransfer) this.payload_ : Bulkdata.StopBulkDataTransfer.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SwitchCurrentUser getSwitchCurrentUser() {
            return this.payloadCase_ == 53 ? (System.SwitchCurrentUser) this.payload_ : System.SwitchCurrentUser.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SwitchCurrentUserOrBuilder getSwitchCurrentUserOrBuilder() {
            return this.payloadCase_ == 53 ? (System.SwitchCurrentUser) this.payload_ : System.SwitchCurrentUser.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Transport.SwitchTransport getSwitchTransport() {
            return this.payloadCase_ == 31 ? (Transport.SwitchTransport) this.payload_ : Transport.SwitchTransport.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Transport.SwitchTransportOrBuilder getSwitchTransportOrBuilder() {
            return this.payloadCase_ == 31 ? (Transport.SwitchTransport) this.payload_ : Transport.SwitchTransport.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SynchronizeSettings getSynchronizeSettings() {
            return this.payloadCase_ == 50 ? (System.SynchronizeSettings) this.payload_ : System.SynchronizeSettings.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public System.SynchronizeSettingsOrBuilder getSynchronizeSettingsOrBuilder() {
            return this.payloadCase_ == 50 ? (System.SynchronizeSettings) this.payload_ : System.SynchronizeSettings.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.SynchronizeState getSynchronizeState() {
            return this.payloadCase_ == 102 ? (StateOuterClass.SynchronizeState) this.payload_ : StateOuterClass.SynchronizeState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public StateOuterClass.SynchronizeStateOrBuilder getSynchronizeStateOrBuilder() {
            return this.payloadCase_ == 102 ? (StateOuterClass.SynchronizeState) this.payload_ : StateOuterClass.SynchronizeState.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.UpdateComponentSegment getUpdateComponentSegment() {
            return this.payloadCase_ == 94 ? (Firmware.UpdateComponentSegment) this.payload_ : Firmware.UpdateComponentSegment.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Firmware.UpdateComponentSegmentOrBuilder getUpdateComponentSegmentOrBuilder() {
            return this.payloadCase_ == 94 ? (Firmware.UpdateComponentSegment) this.payload_ : Firmware.UpdateComponentSegment.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.UpdateDeviceInformation getUpdateDeviceInformation() {
            return this.payloadCase_ == 26 ? (Device.UpdateDeviceInformation) this.payload_ : Device.UpdateDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Device.UpdateDeviceInformationOrBuilder getUpdateDeviceInformationOrBuilder() {
            return this.payloadCase_ == 26 ? (Device.UpdateDeviceInformation) this.payload_ : Device.UpdateDeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Metrics.UpdateMetricsMap getUpdateMetricsMap() {
            return this.payloadCase_ == 121 ? (Metrics.UpdateMetricsMap) this.payload_ : Metrics.UpdateMetricsMap.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Metrics.UpdateMetricsMapOrBuilder getUpdateMetricsMapOrBuilder() {
            return this.payloadCase_ == 121 ? (Metrics.UpdateMetricsMap) this.payload_ : Metrics.UpdateMetricsMap.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Transport.UpgradeTransport getUpgradeTransport() {
            return this.payloadCase_ == 30 ? (Transport.UpgradeTransport) this.payload_ : Transport.UpgradeTransport.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public Transport.UpgradeTransportOrBuilder getUpgradeTransportOrBuilder() {
            return this.payloadCase_ == 30 ? (Transport.UpgradeTransport) this.payload_ : Transport.UpgradeTransport.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasApplyFirmware() {
            return this.payloadCase_ == 95;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasBulkDataManifestEntry() {
            return this.payloadCase_ == 181;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasBulkDataTransferComplete() {
            return this.payloadCase_ == 184;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasBulkDataTransferStart() {
            return this.payloadCase_ == 183;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasCompleteSetup() {
            return this.payloadCase_ == 24;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetBulkDataManifest() {
            return this.payloadCase_ == 180;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetCachedComponent() {
            return this.payloadCase_ == 92;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetCentralInformation() {
            return this.payloadCase_ == 103;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetCurrentUser() {
            return this.payloadCase_ == 54;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetDeviceConfiguration() {
            return this.payloadCase_ == 21;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetDeviceFeatures() {
            return this.payloadCase_ == 28;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetDeviceInformation() {
            return this.payloadCase_ == 20;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetFirmwareInformation() {
            return this.payloadCase_ == 90;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetFirmwareUpdatePreferences() {
            return this.payloadCase_ == 91;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetLocales() {
            return this.payloadCase_ == 57;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetState() {
            return this.payloadCase_ == 100;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasGetUsers() {
            return this.payloadCase_ == 52;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasKeepAlive() {
            return this.payloadCase_ == 55;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasLaunchApp() {
            return this.payloadCase_ == 59;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasNotifyBulkDataAvailable() {
            return this.payloadCase_ == 186;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasNotifyDeviceConfiguration() {
            return this.payloadCase_ == 25;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasNotifyDeviceInformation() {
            return this.payloadCase_ == 27;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasOverrideAssistant() {
            return this.payloadCase_ == 22;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasPushMetrics() {
            return this.payloadCase_ == 120;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasRemoveDevice() {
            return this.payloadCase_ == 56;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasRequestBulkDataTransfer() {
            return this.payloadCase_ == 182;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasResetCachedComponent() {
            return this.payloadCase_ == 93;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasResetConnection() {
            return this.payloadCase_ == 51;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasResponse() {
            return this.payloadCase_ == 9;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSetLocale() {
            return this.payloadCase_ == 58;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSetState() {
            return this.payloadCase_ == 101;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasStartSetup() {
            return this.payloadCase_ == 23;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasStopBulkDataTransfer() {
            return this.payloadCase_ == 185;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSwitchCurrentUser() {
            return this.payloadCase_ == 53;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSwitchTransport() {
            return this.payloadCase_ == 31;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSynchronizeSettings() {
            return this.payloadCase_ == 50;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasSynchronizeState() {
            return this.payloadCase_ == 102;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasUpdateComponentSegment() {
            return this.payloadCase_ == 94;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasUpdateDeviceInformation() {
            return this.payloadCase_ == 26;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasUpdateMetricsMap() {
            return this.payloadCase_ == 121;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        public boolean hasUpgradeTransport() {
            return this.payloadCase_ == 30;
        }

        public int hashCode() {
            int i;
            int iHashCode;
            int i2 = ((com.google.protobuf.b) this).memoizedHashCode;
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
                    ((com.google.protobuf.b) this).memoizedHashCode = iHashCode3;
                    return iHashCode3;
                }
                i = ((iHashCode2 * 37) + 121) * 53;
                iHashCode = getUpdateMetricsMap().hashCode();
            }
            iHashCode2 = i + iHashCode;
            int iHashCode4 = (iHashCode2 * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode4;
            return iHashCode4;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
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

        protected k0.g r() {
            return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_fieldAccessorTable.d(ControlEnvelope.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.command_ != Command.NONE.getNumber()) {
                mVar.t0(1, this.command_);
            }
            if (this.payloadCase_ == 9) {
                mVar.J0(9, (Response) this.payload_);
            }
            if (this.payloadCase_ == 20) {
                mVar.J0(20, (Device.GetDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 21) {
                mVar.J0(21, (Device.GetDeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 22) {
                mVar.J0(22, (Device.OverrideAssistant) this.payload_);
            }
            if (this.payloadCase_ == 23) {
                mVar.J0(23, (Device.StartSetup) this.payload_);
            }
            if (this.payloadCase_ == 24) {
                mVar.J0(24, (Device.CompleteSetup) this.payload_);
            }
            if (this.payloadCase_ == 25) {
                mVar.J0(25, (Device.NotifyDeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 26) {
                mVar.J0(26, (Device.UpdateDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 27) {
                mVar.J0(27, (Device.NotifyDeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 28) {
                mVar.J0(28, (Device.GetDeviceFeatures) this.payload_);
            }
            if (this.payloadCase_ == 30) {
                mVar.J0(30, (Transport.UpgradeTransport) this.payload_);
            }
            if (this.payloadCase_ == 31) {
                mVar.J0(31, (Transport.SwitchTransport) this.payload_);
            }
            if (this.payloadCase_ == 50) {
                mVar.J0(50, (System.SynchronizeSettings) this.payload_);
            }
            if (this.payloadCase_ == 51) {
                mVar.J0(51, (System.ResetConnection) this.payload_);
            }
            if (this.payloadCase_ == 52) {
                mVar.J0(52, (System.GetUsers) this.payload_);
            }
            if (this.payloadCase_ == 53) {
                mVar.J0(53, (System.SwitchCurrentUser) this.payload_);
            }
            if (this.payloadCase_ == 54) {
                mVar.J0(54, (System.GetCurrentUser) this.payload_);
            }
            if (this.payloadCase_ == 55) {
                mVar.J0(55, (System.KeepAlive) this.payload_);
            }
            if (this.payloadCase_ == 56) {
                mVar.J0(56, (System.RemoveDevice) this.payload_);
            }
            if (this.payloadCase_ == 57) {
                mVar.J0(57, (System.GetLocales) this.payload_);
            }
            if (this.payloadCase_ == 58) {
                mVar.J0(58, (System.SetLocale) this.payload_);
            }
            if (this.payloadCase_ == 59) {
                mVar.J0(59, (System.LaunchApp) this.payload_);
            }
            if (this.payloadCase_ == 90) {
                mVar.J0(90, (Firmware.GetFirmwareInformation) this.payload_);
            }
            if (this.payloadCase_ == 91) {
                mVar.J0(91, (Firmware.GetFirmwareUpdatePreferences) this.payload_);
            }
            if (this.payloadCase_ == 92) {
                mVar.J0(92, (Firmware.GetCachedComponent) this.payload_);
            }
            if (this.payloadCase_ == 93) {
                mVar.J0(93, (Firmware.ResetCachedComponent) this.payload_);
            }
            if (this.payloadCase_ == 94) {
                mVar.J0(94, (Firmware.UpdateComponentSegment) this.payload_);
            }
            if (this.payloadCase_ == 95) {
                mVar.J0(95, (Firmware.ApplyFirmware) this.payload_);
            }
            if (this.payloadCase_ == 100) {
                mVar.J0(100, (StateOuterClass.GetState) this.payload_);
            }
            if (this.payloadCase_ == 101) {
                mVar.J0(101, (StateOuterClass.SetState) this.payload_);
            }
            if (this.payloadCase_ == 102) {
                mVar.J0(102, (StateOuterClass.SynchronizeState) this.payload_);
            }
            if (this.payloadCase_ == 103) {
                mVar.J0(103, (Central.GetCentralInformation) this.payload_);
            }
            if (this.payloadCase_ == 120) {
                mVar.J0(120, (Metrics.PushMetrics) this.payload_);
            }
            if (this.payloadCase_ == 121) {
                mVar.J0(121, (Metrics.UpdateMetricsMap) this.payload_);
            }
            if (this.payloadCase_ == 180) {
                mVar.J0(180, (Bulkdata.GetBulkDataManifest) this.payload_);
            }
            if (this.payloadCase_ == 181) {
                mVar.J0(181, (Bulkdata.BulkDataManifestEntry) this.payload_);
            }
            if (this.payloadCase_ == 182) {
                mVar.J0(182, (Bulkdata.RequestBulkDataTransfer) this.payload_);
            }
            if (this.payloadCase_ == 183) {
                mVar.J0(183, (Bulkdata.BulkDataTransferStart) this.payload_);
            }
            if (this.payloadCase_ == 184) {
                mVar.J0(184, (Bulkdata.BulkDataTransferComplete) this.payload_);
            }
            if (this.payloadCase_ == 185) {
                mVar.J0(185, (Bulkdata.StopBulkDataTransfer) this.payload_);
            }
            if (this.payloadCase_ == 186) {
                mVar.J0(186, (Bulkdata.NotifyBulkDataAvailable) this.payload_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new ControlEnvelope();
        }

        public static final class Builder extends k0.b<Builder> implements ControlEnvelopeOrBuilder {
            private l2<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> applyFirmwareBuilder_;
            private l2<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> bulkDataManifestEntryBuilder_;
            private l2<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> bulkDataTransferCompleteBuilder_;
            private l2<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> bulkDataTransferStartBuilder_;
            private int command_;
            private l2<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> completeSetupBuilder_;
            private l2<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> getBulkDataManifestBuilder_;
            private l2<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> getCachedComponentBuilder_;
            private l2<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> getCentralInformationBuilder_;
            private l2<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> getCurrentUserBuilder_;
            private l2<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> getDeviceConfigurationBuilder_;
            private l2<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> getDeviceFeaturesBuilder_;
            private l2<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> getDeviceInformationBuilder_;
            private l2<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> getFirmwareInformationBuilder_;
            private l2<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> getFirmwareUpdatePreferencesBuilder_;
            private l2<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> getLocalesBuilder_;
            private l2<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> getStateBuilder_;
            private l2<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> getUsersBuilder_;
            private l2<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> keepAliveBuilder_;
            private l2<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> launchAppBuilder_;
            private l2<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> notifyBulkDataAvailableBuilder_;
            private l2<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> notifyDeviceConfigurationBuilder_;
            private l2<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> notifyDeviceInformationBuilder_;
            private l2<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> overrideAssistantBuilder_;
            private int payloadCase_;
            private Object payload_;
            private l2<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> pushMetricsBuilder_;
            private l2<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> removeDeviceBuilder_;
            private l2<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> requestBulkDataTransferBuilder_;
            private l2<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> resetCachedComponentBuilder_;
            private l2<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> resetConnectionBuilder_;
            private l2<Response, Response.Builder, ResponseOrBuilder> responseBuilder_;
            private l2<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> setLocaleBuilder_;
            private l2<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> setStateBuilder_;
            private l2<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> startSetupBuilder_;
            private l2<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> stopBulkDataTransferBuilder_;
            private l2<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> switchCurrentUserBuilder_;
            private l2<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> switchTransportBuilder_;
            private l2<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> synchronizeSettingsBuilder_;
            private l2<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> synchronizeStateBuilder_;
            private l2<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> updateComponentSegmentBuilder_;
            private l2<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> updateDeviceInformationBuilder_;
            private l2<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> updateMetricsMapBuilder_;
            private l2<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> upgradeTransportBuilder_;

            private l2<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> C() {
                if (this.applyFirmwareBuilder_ == null) {
                    if (this.payloadCase_ != 95) {
                        this.payload_ = Firmware.ApplyFirmware.getDefaultInstance();
                    }
                    this.applyFirmwareBuilder_ = new l2<>((Firmware.ApplyFirmware) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 95;
                z();
                return this.applyFirmwareBuilder_;
            }

            private l2<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> D() {
                if (this.bulkDataManifestEntryBuilder_ == null) {
                    if (this.payloadCase_ != 181) {
                        this.payload_ = Bulkdata.BulkDataManifestEntry.getDefaultInstance();
                    }
                    this.bulkDataManifestEntryBuilder_ = new l2<>((Bulkdata.BulkDataManifestEntry) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 181;
                z();
                return this.bulkDataManifestEntryBuilder_;
            }

            private l2<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> E() {
                if (this.bulkDataTransferCompleteBuilder_ == null) {
                    if (this.payloadCase_ != 184) {
                        this.payload_ = Bulkdata.BulkDataTransferComplete.getDefaultInstance();
                    }
                    this.bulkDataTransferCompleteBuilder_ = new l2<>((Bulkdata.BulkDataTransferComplete) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 184;
                z();
                return this.bulkDataTransferCompleteBuilder_;
            }

            private l2<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> F() {
                if (this.bulkDataTransferStartBuilder_ == null) {
                    if (this.payloadCase_ != 183) {
                        this.payload_ = Bulkdata.BulkDataTransferStart.getDefaultInstance();
                    }
                    this.bulkDataTransferStartBuilder_ = new l2<>((Bulkdata.BulkDataTransferStart) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 183;
                z();
                return this.bulkDataTransferStartBuilder_;
            }

            private l2<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> G() {
                if (this.completeSetupBuilder_ == null) {
                    if (this.payloadCase_ != 24) {
                        this.payload_ = Device.CompleteSetup.getDefaultInstance();
                    }
                    this.completeSetupBuilder_ = new l2<>((Device.CompleteSetup) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 24;
                z();
                return this.completeSetupBuilder_;
            }

            private l2<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> I() {
                if (this.getBulkDataManifestBuilder_ == null) {
                    if (this.payloadCase_ != 180) {
                        this.payload_ = Bulkdata.GetBulkDataManifest.getDefaultInstance();
                    }
                    this.getBulkDataManifestBuilder_ = new l2<>((Bulkdata.GetBulkDataManifest) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 180;
                z();
                return this.getBulkDataManifestBuilder_;
            }

            private l2<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> J() {
                if (this.getCachedComponentBuilder_ == null) {
                    if (this.payloadCase_ != 92) {
                        this.payload_ = Firmware.GetCachedComponent.getDefaultInstance();
                    }
                    this.getCachedComponentBuilder_ = new l2<>((Firmware.GetCachedComponent) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 92;
                z();
                return this.getCachedComponentBuilder_;
            }

            private l2<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> L() {
                if (this.getCentralInformationBuilder_ == null) {
                    if (this.payloadCase_ != 103) {
                        this.payload_ = Central.GetCentralInformation.getDefaultInstance();
                    }
                    this.getCentralInformationBuilder_ = new l2<>((Central.GetCentralInformation) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 103;
                z();
                return this.getCentralInformationBuilder_;
            }

            private l2<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> M() {
                if (this.getCurrentUserBuilder_ == null) {
                    if (this.payloadCase_ != 54) {
                        this.payload_ = System.GetCurrentUser.getDefaultInstance();
                    }
                    this.getCurrentUserBuilder_ = new l2<>((System.GetCurrentUser) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 54;
                z();
                return this.getCurrentUserBuilder_;
            }

            private l2<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> N() {
                if (this.getDeviceConfigurationBuilder_ == null) {
                    if (this.payloadCase_ != 21) {
                        this.payload_ = Device.GetDeviceConfiguration.getDefaultInstance();
                    }
                    this.getDeviceConfigurationBuilder_ = new l2<>((Device.GetDeviceConfiguration) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 21;
                z();
                return this.getDeviceConfigurationBuilder_;
            }

            private l2<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> O() {
                if (this.getDeviceFeaturesBuilder_ == null) {
                    if (this.payloadCase_ != 28) {
                        this.payload_ = Device.GetDeviceFeatures.getDefaultInstance();
                    }
                    this.getDeviceFeaturesBuilder_ = new l2<>((Device.GetDeviceFeatures) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 28;
                z();
                return this.getDeviceFeaturesBuilder_;
            }

            private l2<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> P() {
                if (this.getDeviceInformationBuilder_ == null) {
                    if (this.payloadCase_ != 20) {
                        this.payload_ = Device.GetDeviceInformation.getDefaultInstance();
                    }
                    this.getDeviceInformationBuilder_ = new l2<>((Device.GetDeviceInformation) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 20;
                z();
                return this.getDeviceInformationBuilder_;
            }

            private l2<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> Q() {
                if (this.getFirmwareInformationBuilder_ == null) {
                    if (this.payloadCase_ != 90) {
                        this.payload_ = Firmware.GetFirmwareInformation.getDefaultInstance();
                    }
                    this.getFirmwareInformationBuilder_ = new l2<>((Firmware.GetFirmwareInformation) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 90;
                z();
                return this.getFirmwareInformationBuilder_;
            }

            private l2<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> R() {
                if (this.getFirmwareUpdatePreferencesBuilder_ == null) {
                    if (this.payloadCase_ != 91) {
                        this.payload_ = Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
                    }
                    this.getFirmwareUpdatePreferencesBuilder_ = new l2<>((Firmware.GetFirmwareUpdatePreferences) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 91;
                z();
                return this.getFirmwareUpdatePreferencesBuilder_;
            }

            private l2<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> S() {
                if (this.getLocalesBuilder_ == null) {
                    if (this.payloadCase_ != 57) {
                        this.payload_ = System.GetLocales.getDefaultInstance();
                    }
                    this.getLocalesBuilder_ = new l2<>((System.GetLocales) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 57;
                z();
                return this.getLocalesBuilder_;
            }

            private l2<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> T() {
                if (this.getStateBuilder_ == null) {
                    if (this.payloadCase_ != 100) {
                        this.payload_ = StateOuterClass.GetState.getDefaultInstance();
                    }
                    this.getStateBuilder_ = new l2<>((StateOuterClass.GetState) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 100;
                z();
                return this.getStateBuilder_;
            }

            private l2<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> U() {
                if (this.getUsersBuilder_ == null) {
                    if (this.payloadCase_ != 52) {
                        this.payload_ = System.GetUsers.getDefaultInstance();
                    }
                    this.getUsersBuilder_ = new l2<>((System.GetUsers) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 52;
                z();
                return this.getUsersBuilder_;
            }

            private l2<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> V() {
                if (this.keepAliveBuilder_ == null) {
                    if (this.payloadCase_ != 55) {
                        this.payload_ = System.KeepAlive.getDefaultInstance();
                    }
                    this.keepAliveBuilder_ = new l2<>((System.KeepAlive) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 55;
                z();
                return this.keepAliveBuilder_;
            }

            private l2<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> W() {
                if (this.launchAppBuilder_ == null) {
                    if (this.payloadCase_ != 59) {
                        this.payload_ = System.LaunchApp.getDefaultInstance();
                    }
                    this.launchAppBuilder_ = new l2<>((System.LaunchApp) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 59;
                z();
                return this.launchAppBuilder_;
            }

            private l2<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> X() {
                if (this.notifyBulkDataAvailableBuilder_ == null) {
                    if (this.payloadCase_ != 186) {
                        this.payload_ = Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
                    }
                    this.notifyBulkDataAvailableBuilder_ = new l2<>((Bulkdata.NotifyBulkDataAvailable) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 186;
                z();
                return this.notifyBulkDataAvailableBuilder_;
            }

            private l2<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> Y() {
                if (this.notifyDeviceConfigurationBuilder_ == null) {
                    if (this.payloadCase_ != 25) {
                        this.payload_ = Device.NotifyDeviceConfiguration.getDefaultInstance();
                    }
                    this.notifyDeviceConfigurationBuilder_ = new l2<>((Device.NotifyDeviceConfiguration) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 25;
                z();
                return this.notifyDeviceConfigurationBuilder_;
            }

            private l2<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> Z() {
                if (this.notifyDeviceInformationBuilder_ == null) {
                    if (this.payloadCase_ != 27) {
                        this.payload_ = Device.NotifyDeviceInformation.getDefaultInstance();
                    }
                    this.notifyDeviceInformationBuilder_ = new l2<>((Device.NotifyDeviceInformation) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 27;
                z();
                return this.notifyDeviceInformationBuilder_;
            }

            private l2<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> a0() {
                if (this.overrideAssistantBuilder_ == null) {
                    if (this.payloadCase_ != 22) {
                        this.payload_ = Device.OverrideAssistant.getDefaultInstance();
                    }
                    this.overrideAssistantBuilder_ = new l2<>((Device.OverrideAssistant) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 22;
                z();
                return this.overrideAssistantBuilder_;
            }

            private l2<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> b0() {
                if (this.pushMetricsBuilder_ == null) {
                    if (this.payloadCase_ != 120) {
                        this.payload_ = Metrics.PushMetrics.getDefaultInstance();
                    }
                    this.pushMetricsBuilder_ = new l2<>((Metrics.PushMetrics) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 120;
                z();
                return this.pushMetricsBuilder_;
            }

            private l2<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> c0() {
                if (this.removeDeviceBuilder_ == null) {
                    if (this.payloadCase_ != 56) {
                        this.payload_ = System.RemoveDevice.getDefaultInstance();
                    }
                    this.removeDeviceBuilder_ = new l2<>((System.RemoveDevice) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 56;
                z();
                return this.removeDeviceBuilder_;
            }

            private l2<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> d0() {
                if (this.requestBulkDataTransferBuilder_ == null) {
                    if (this.payloadCase_ != 182) {
                        this.payload_ = Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
                    }
                    this.requestBulkDataTransferBuilder_ = new l2<>((Bulkdata.RequestBulkDataTransfer) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 182;
                z();
                return this.requestBulkDataTransferBuilder_;
            }

            private l2<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> e0() {
                if (this.resetCachedComponentBuilder_ == null) {
                    if (this.payloadCase_ != 93) {
                        this.payload_ = Firmware.ResetCachedComponent.getDefaultInstance();
                    }
                    this.resetCachedComponentBuilder_ = new l2<>((Firmware.ResetCachedComponent) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 93;
                z();
                return this.resetCachedComponentBuilder_;
            }

            private l2<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> f0() {
                if (this.resetConnectionBuilder_ == null) {
                    if (this.payloadCase_ != 51) {
                        this.payload_ = System.ResetConnection.getDefaultInstance();
                    }
                    this.resetConnectionBuilder_ = new l2<>((System.ResetConnection) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 51;
                z();
                return this.resetConnectionBuilder_;
            }

            private l2<Response, Response.Builder, ResponseOrBuilder> g0() {
                if (this.responseBuilder_ == null) {
                    if (this.payloadCase_ != 9) {
                        this.payload_ = Response.getDefaultInstance();
                    }
                    this.responseBuilder_ = new l2<>((Response) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 9;
                z();
                return this.responseBuilder_;
            }

            public static final q.b getDescriptor() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_descriptor;
            }

            private l2<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> h0() {
                if (this.setLocaleBuilder_ == null) {
                    if (this.payloadCase_ != 58) {
                        this.payload_ = System.SetLocale.getDefaultInstance();
                    }
                    this.setLocaleBuilder_ = new l2<>((System.SetLocale) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 58;
                z();
                return this.setLocaleBuilder_;
            }

            private l2<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> i0() {
                if (this.setStateBuilder_ == null) {
                    if (this.payloadCase_ != 101) {
                        this.payload_ = StateOuterClass.SetState.getDefaultInstance();
                    }
                    this.setStateBuilder_ = new l2<>((StateOuterClass.SetState) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 101;
                z();
                return this.setStateBuilder_;
            }

            private l2<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> j0() {
                if (this.startSetupBuilder_ == null) {
                    if (this.payloadCase_ != 23) {
                        this.payload_ = Device.StartSetup.getDefaultInstance();
                    }
                    this.startSetupBuilder_ = new l2<>((Device.StartSetup) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 23;
                z();
                return this.startSetupBuilder_;
            }

            private l2<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> k0() {
                if (this.stopBulkDataTransferBuilder_ == null) {
                    if (this.payloadCase_ != 185) {
                        this.payload_ = Bulkdata.StopBulkDataTransfer.getDefaultInstance();
                    }
                    this.stopBulkDataTransferBuilder_ = new l2<>((Bulkdata.StopBulkDataTransfer) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 185;
                z();
                return this.stopBulkDataTransferBuilder_;
            }

            private l2<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> l0() {
                if (this.switchCurrentUserBuilder_ == null) {
                    if (this.payloadCase_ != 53) {
                        this.payload_ = System.SwitchCurrentUser.getDefaultInstance();
                    }
                    this.switchCurrentUserBuilder_ = new l2<>((System.SwitchCurrentUser) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 53;
                z();
                return this.switchCurrentUserBuilder_;
            }

            private l2<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> m0() {
                if (this.switchTransportBuilder_ == null) {
                    if (this.payloadCase_ != 31) {
                        this.payload_ = Transport.SwitchTransport.getDefaultInstance();
                    }
                    this.switchTransportBuilder_ = new l2<>((Transport.SwitchTransport) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 31;
                z();
                return this.switchTransportBuilder_;
            }

            private l2<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> n0() {
                if (this.synchronizeSettingsBuilder_ == null) {
                    if (this.payloadCase_ != 50) {
                        this.payload_ = System.SynchronizeSettings.getDefaultInstance();
                    }
                    this.synchronizeSettingsBuilder_ = new l2<>((System.SynchronizeSettings) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 50;
                z();
                return this.synchronizeSettingsBuilder_;
            }

            private l2<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> o0() {
                if (this.synchronizeStateBuilder_ == null) {
                    if (this.payloadCase_ != 102) {
                        this.payload_ = StateOuterClass.SynchronizeState.getDefaultInstance();
                    }
                    this.synchronizeStateBuilder_ = new l2<>((StateOuterClass.SynchronizeState) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 102;
                z();
                return this.synchronizeStateBuilder_;
            }

            private l2<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> p0() {
                if (this.updateComponentSegmentBuilder_ == null) {
                    if (this.payloadCase_ != 94) {
                        this.payload_ = Firmware.UpdateComponentSegment.getDefaultInstance();
                    }
                    this.updateComponentSegmentBuilder_ = new l2<>((Firmware.UpdateComponentSegment) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 94;
                z();
                return this.updateComponentSegmentBuilder_;
            }

            private l2<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> q0() {
                if (this.updateDeviceInformationBuilder_ == null) {
                    if (this.payloadCase_ != 26) {
                        this.payload_ = Device.UpdateDeviceInformation.getDefaultInstance();
                    }
                    this.updateDeviceInformationBuilder_ = new l2<>((Device.UpdateDeviceInformation) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 26;
                z();
                return this.updateDeviceInformationBuilder_;
            }

            private l2<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> r0() {
                if (this.updateMetricsMapBuilder_ == null) {
                    if (this.payloadCase_ != 121) {
                        this.payload_ = Metrics.UpdateMetricsMap.getDefaultInstance();
                    }
                    this.updateMetricsMapBuilder_ = new l2<>((Metrics.UpdateMetricsMap) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 121;
                z();
                return this.updateMetricsMapBuilder_;
            }

            private l2<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> s0() {
                if (this.upgradeTransportBuilder_ == null) {
                    if (this.payloadCase_ != 30) {
                        this.payload_ = Transport.UpgradeTransport.getDefaultInstance();
                    }
                    this.upgradeTransportBuilder_ = new l2<>((Transport.UpgradeTransport) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 30;
                z();
                return this.upgradeTransportBuilder_;
            }

            public Builder clearApplyFirmware() {
                l2<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> l2Var = this.applyFirmwareBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 95) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 95) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearBulkDataManifestEntry() {
                l2<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> l2Var = this.bulkDataManifestEntryBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 181) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 181) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearBulkDataTransferComplete() {
                l2<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> l2Var = this.bulkDataTransferCompleteBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 184) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 184) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearBulkDataTransferStart() {
                l2<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> l2Var = this.bulkDataTransferStartBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 183) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 183) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearCommand() {
                this.command_ = 0;
                z();
                return this;
            }

            public Builder clearCompleteSetup() {
                l2<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> l2Var = this.completeSetupBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 24) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 24) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetBulkDataManifest() {
                l2<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> l2Var = this.getBulkDataManifestBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 180) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 180) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetCachedComponent() {
                l2<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> l2Var = this.getCachedComponentBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 92) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 92) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetCentralInformation() {
                l2<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> l2Var = this.getCentralInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 103) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 103) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetCurrentUser() {
                l2<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> l2Var = this.getCurrentUserBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 54) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 54) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetDeviceConfiguration() {
                l2<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> l2Var = this.getDeviceConfigurationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 21) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 21) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetDeviceFeatures() {
                l2<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> l2Var = this.getDeviceFeaturesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 28) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 28) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetDeviceInformation() {
                l2<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> l2Var = this.getDeviceInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 20) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 20) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetFirmwareInformation() {
                l2<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> l2Var = this.getFirmwareInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 90) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 90) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetFirmwareUpdatePreferences() {
                l2<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> l2Var = this.getFirmwareUpdatePreferencesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 91) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 91) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetLocales() {
                l2<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> l2Var = this.getLocalesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 57) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 57) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetState() {
                l2<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> l2Var = this.getStateBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 100) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 100) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearGetUsers() {
                l2<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> l2Var = this.getUsersBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 52) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 52) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearKeepAlive() {
                l2<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> l2Var = this.keepAliveBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 55) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 55) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearLaunchApp() {
                l2<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> l2Var = this.launchAppBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 59) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 59) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearNotifyBulkDataAvailable() {
                l2<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> l2Var = this.notifyBulkDataAvailableBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 186) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 186) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearNotifyDeviceConfiguration() {
                l2<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> l2Var = this.notifyDeviceConfigurationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 25) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 25) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearNotifyDeviceInformation() {
                l2<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> l2Var = this.notifyDeviceInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 27) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 27) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearOverrideAssistant() {
                l2<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> l2Var = this.overrideAssistantBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 22) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 22) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearPayload() {
                this.payloadCase_ = 0;
                this.payload_ = null;
                z();
                return this;
            }

            public Builder clearPushMetrics() {
                l2<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> l2Var = this.pushMetricsBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 120) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 120) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearRemoveDevice() {
                l2<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> l2Var = this.removeDeviceBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 56) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 56) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearRequestBulkDataTransfer() {
                l2<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> l2Var = this.requestBulkDataTransferBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 182) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 182) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearResetCachedComponent() {
                l2<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> l2Var = this.resetCachedComponentBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 93) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 93) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearResetConnection() {
                l2<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> l2Var = this.resetConnectionBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 51) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 51) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearResponse() {
                l2<Response, Response.Builder, ResponseOrBuilder> l2Var = this.responseBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 9) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 9) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearSetLocale() {
                l2<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> l2Var = this.setLocaleBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 58) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 58) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearSetState() {
                l2<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> l2Var = this.setStateBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 101) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 101) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearStartSetup() {
                l2<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> l2Var = this.startSetupBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 23) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 23) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearStopBulkDataTransfer() {
                l2<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> l2Var = this.stopBulkDataTransferBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 185) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 185) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearSwitchCurrentUser() {
                l2<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> l2Var = this.switchCurrentUserBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 53) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 53) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearSwitchTransport() {
                l2<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> l2Var = this.switchTransportBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 31) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 31) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearSynchronizeSettings() {
                l2<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> l2Var = this.synchronizeSettingsBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 50) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 50) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearSynchronizeState() {
                l2<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> l2Var = this.synchronizeStateBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 102) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 102) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearUpdateComponentSegment() {
                l2<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> l2Var = this.updateComponentSegmentBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 94) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 94) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearUpdateDeviceInformation() {
                l2<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> l2Var = this.updateDeviceInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 26) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 26) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearUpdateMetricsMap() {
                l2<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> l2Var = this.updateMetricsMapBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 121) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 121) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearUpgradeTransport() {
                l2<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> l2Var = this.upgradeTransportBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 30) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 30) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.ApplyFirmware getApplyFirmware() {
                l2<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> l2Var = this.applyFirmwareBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 95 ? (Firmware.ApplyFirmware) this.payload_ : Firmware.ApplyFirmware.getDefaultInstance();
                }
                return this.payloadCase_ == 95 ? l2Var.f() : Firmware.ApplyFirmware.getDefaultInstance();
            }

            public Firmware.ApplyFirmware.Builder getApplyFirmwareBuilder() {
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.ApplyFirmwareOrBuilder getApplyFirmwareOrBuilder() {
                l2<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 95 || (l2Var = this.applyFirmwareBuilder_) == null) {
                    return i == 95 ? (Firmware.ApplyFirmware) this.payload_ : Firmware.ApplyFirmware.getDefaultInstance();
                }
                return (Firmware.ApplyFirmwareOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataManifestEntry getBulkDataManifestEntry() {
                l2<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> l2Var = this.bulkDataManifestEntryBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 181 ? (Bulkdata.BulkDataManifestEntry) this.payload_ : Bulkdata.BulkDataManifestEntry.getDefaultInstance();
                }
                return this.payloadCase_ == 181 ? l2Var.f() : Bulkdata.BulkDataManifestEntry.getDefaultInstance();
            }

            public Bulkdata.BulkDataManifestEntry.Builder getBulkDataManifestEntryBuilder() {
                return D().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataManifestEntryOrBuilder getBulkDataManifestEntryOrBuilder() {
                l2<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 181 || (l2Var = this.bulkDataManifestEntryBuilder_) == null) {
                    return i == 181 ? (Bulkdata.BulkDataManifestEntry) this.payload_ : Bulkdata.BulkDataManifestEntry.getDefaultInstance();
                }
                return (Bulkdata.BulkDataManifestEntryOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataTransferComplete getBulkDataTransferComplete() {
                l2<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> l2Var = this.bulkDataTransferCompleteBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 184 ? (Bulkdata.BulkDataTransferComplete) this.payload_ : Bulkdata.BulkDataTransferComplete.getDefaultInstance();
                }
                return this.payloadCase_ == 184 ? l2Var.f() : Bulkdata.BulkDataTransferComplete.getDefaultInstance();
            }

            public Bulkdata.BulkDataTransferComplete.Builder getBulkDataTransferCompleteBuilder() {
                return E().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataTransferCompleteOrBuilder getBulkDataTransferCompleteOrBuilder() {
                l2<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 184 || (l2Var = this.bulkDataTransferCompleteBuilder_) == null) {
                    return i == 184 ? (Bulkdata.BulkDataTransferComplete) this.payload_ : Bulkdata.BulkDataTransferComplete.getDefaultInstance();
                }
                return (Bulkdata.BulkDataTransferCompleteOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataTransferStart getBulkDataTransferStart() {
                l2<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> l2Var = this.bulkDataTransferStartBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 183 ? (Bulkdata.BulkDataTransferStart) this.payload_ : Bulkdata.BulkDataTransferStart.getDefaultInstance();
                }
                return this.payloadCase_ == 183 ? l2Var.f() : Bulkdata.BulkDataTransferStart.getDefaultInstance();
            }

            public Bulkdata.BulkDataTransferStart.Builder getBulkDataTransferStartBuilder() {
                return F().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.BulkDataTransferStartOrBuilder getBulkDataTransferStartOrBuilder() {
                l2<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 183 || (l2Var = this.bulkDataTransferStartBuilder_) == null) {
                    return i == 183 ? (Bulkdata.BulkDataTransferStart) this.payload_ : Bulkdata.BulkDataTransferStart.getDefaultInstance();
                }
                return (Bulkdata.BulkDataTransferStartOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Command getCommand() {
                Command commandValueOf = Command.valueOf(this.command_);
                return commandValueOf == null ? Command.UNRECOGNIZED : commandValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public int getCommandValue() {
                return this.command_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.CompleteSetup getCompleteSetup() {
                l2<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> l2Var = this.completeSetupBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 24 ? (Device.CompleteSetup) this.payload_ : Device.CompleteSetup.getDefaultInstance();
                }
                return this.payloadCase_ == 24 ? l2Var.f() : Device.CompleteSetup.getDefaultInstance();
            }

            public Device.CompleteSetup.Builder getCompleteSetupBuilder() {
                return G().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.CompleteSetupOrBuilder getCompleteSetupOrBuilder() {
                l2<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 24 || (l2Var = this.completeSetupBuilder_) == null) {
                    return i == 24 ? (Device.CompleteSetup) this.payload_ : Device.CompleteSetup.getDefaultInstance();
                }
                return (Device.CompleteSetupOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public q.b getDescriptorForType() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.GetBulkDataManifest getGetBulkDataManifest() {
                l2<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> l2Var = this.getBulkDataManifestBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 180 ? (Bulkdata.GetBulkDataManifest) this.payload_ : Bulkdata.GetBulkDataManifest.getDefaultInstance();
                }
                return this.payloadCase_ == 180 ? l2Var.f() : Bulkdata.GetBulkDataManifest.getDefaultInstance();
            }

            public Bulkdata.GetBulkDataManifest.Builder getGetBulkDataManifestBuilder() {
                return I().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.GetBulkDataManifestOrBuilder getGetBulkDataManifestOrBuilder() {
                l2<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 180 || (l2Var = this.getBulkDataManifestBuilder_) == null) {
                    return i == 180 ? (Bulkdata.GetBulkDataManifest) this.payload_ : Bulkdata.GetBulkDataManifest.getDefaultInstance();
                }
                return (Bulkdata.GetBulkDataManifestOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetCachedComponent getGetCachedComponent() {
                l2<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> l2Var = this.getCachedComponentBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 92 ? (Firmware.GetCachedComponent) this.payload_ : Firmware.GetCachedComponent.getDefaultInstance();
                }
                return this.payloadCase_ == 92 ? l2Var.f() : Firmware.GetCachedComponent.getDefaultInstance();
            }

            public Firmware.GetCachedComponent.Builder getGetCachedComponentBuilder() {
                return J().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetCachedComponentOrBuilder getGetCachedComponentOrBuilder() {
                l2<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 92 || (l2Var = this.getCachedComponentBuilder_) == null) {
                    return i == 92 ? (Firmware.GetCachedComponent) this.payload_ : Firmware.GetCachedComponent.getDefaultInstance();
                }
                return (Firmware.GetCachedComponentOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Central.GetCentralInformation getGetCentralInformation() {
                l2<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> l2Var = this.getCentralInformationBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 103 ? (Central.GetCentralInformation) this.payload_ : Central.GetCentralInformation.getDefaultInstance();
                }
                return this.payloadCase_ == 103 ? l2Var.f() : Central.GetCentralInformation.getDefaultInstance();
            }

            public Central.GetCentralInformation.Builder getGetCentralInformationBuilder() {
                return L().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Central.GetCentralInformationOrBuilder getGetCentralInformationOrBuilder() {
                l2<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 103 || (l2Var = this.getCentralInformationBuilder_) == null) {
                    return i == 103 ? (Central.GetCentralInformation) this.payload_ : Central.GetCentralInformation.getDefaultInstance();
                }
                return (Central.GetCentralInformationOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetCurrentUser getGetCurrentUser() {
                l2<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> l2Var = this.getCurrentUserBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 54 ? (System.GetCurrentUser) this.payload_ : System.GetCurrentUser.getDefaultInstance();
                }
                return this.payloadCase_ == 54 ? l2Var.f() : System.GetCurrentUser.getDefaultInstance();
            }

            public System.GetCurrentUser.Builder getGetCurrentUserBuilder() {
                return M().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetCurrentUserOrBuilder getGetCurrentUserOrBuilder() {
                l2<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 54 || (l2Var = this.getCurrentUserBuilder_) == null) {
                    return i == 54 ? (System.GetCurrentUser) this.payload_ : System.GetCurrentUser.getDefaultInstance();
                }
                return (System.GetCurrentUserOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceConfiguration getGetDeviceConfiguration() {
                l2<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> l2Var = this.getDeviceConfigurationBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 21 ? (Device.GetDeviceConfiguration) this.payload_ : Device.GetDeviceConfiguration.getDefaultInstance();
                }
                return this.payloadCase_ == 21 ? l2Var.f() : Device.GetDeviceConfiguration.getDefaultInstance();
            }

            public Device.GetDeviceConfiguration.Builder getGetDeviceConfigurationBuilder() {
                return N().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceConfigurationOrBuilder getGetDeviceConfigurationOrBuilder() {
                l2<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 21 || (l2Var = this.getDeviceConfigurationBuilder_) == null) {
                    return i == 21 ? (Device.GetDeviceConfiguration) this.payload_ : Device.GetDeviceConfiguration.getDefaultInstance();
                }
                return (Device.GetDeviceConfigurationOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceFeatures getGetDeviceFeatures() {
                l2<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> l2Var = this.getDeviceFeaturesBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 28 ? (Device.GetDeviceFeatures) this.payload_ : Device.GetDeviceFeatures.getDefaultInstance();
                }
                return this.payloadCase_ == 28 ? l2Var.f() : Device.GetDeviceFeatures.getDefaultInstance();
            }

            public Device.GetDeviceFeatures.Builder getGetDeviceFeaturesBuilder() {
                return O().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceFeaturesOrBuilder getGetDeviceFeaturesOrBuilder() {
                l2<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 28 || (l2Var = this.getDeviceFeaturesBuilder_) == null) {
                    return i == 28 ? (Device.GetDeviceFeatures) this.payload_ : Device.GetDeviceFeatures.getDefaultInstance();
                }
                return (Device.GetDeviceFeaturesOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceInformation getGetDeviceInformation() {
                l2<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> l2Var = this.getDeviceInformationBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 20 ? (Device.GetDeviceInformation) this.payload_ : Device.GetDeviceInformation.getDefaultInstance();
                }
                return this.payloadCase_ == 20 ? l2Var.f() : Device.GetDeviceInformation.getDefaultInstance();
            }

            public Device.GetDeviceInformation.Builder getGetDeviceInformationBuilder() {
                return P().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.GetDeviceInformationOrBuilder getGetDeviceInformationOrBuilder() {
                l2<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 20 || (l2Var = this.getDeviceInformationBuilder_) == null) {
                    return i == 20 ? (Device.GetDeviceInformation) this.payload_ : Device.GetDeviceInformation.getDefaultInstance();
                }
                return (Device.GetDeviceInformationOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetFirmwareInformation getGetFirmwareInformation() {
                l2<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> l2Var = this.getFirmwareInformationBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 90 ? (Firmware.GetFirmwareInformation) this.payload_ : Firmware.GetFirmwareInformation.getDefaultInstance();
                }
                return this.payloadCase_ == 90 ? l2Var.f() : Firmware.GetFirmwareInformation.getDefaultInstance();
            }

            public Firmware.GetFirmwareInformation.Builder getGetFirmwareInformationBuilder() {
                return Q().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetFirmwareInformationOrBuilder getGetFirmwareInformationOrBuilder() {
                l2<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 90 || (l2Var = this.getFirmwareInformationBuilder_) == null) {
                    return i == 90 ? (Firmware.GetFirmwareInformation) this.payload_ : Firmware.GetFirmwareInformation.getDefaultInstance();
                }
                return (Firmware.GetFirmwareInformationOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetFirmwareUpdatePreferences getGetFirmwareUpdatePreferences() {
                l2<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> l2Var = this.getFirmwareUpdatePreferencesBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 91 ? (Firmware.GetFirmwareUpdatePreferences) this.payload_ : Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
                }
                return this.payloadCase_ == 91 ? l2Var.f() : Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
            }

            public Firmware.GetFirmwareUpdatePreferences.Builder getGetFirmwareUpdatePreferencesBuilder() {
                return R().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.GetFirmwareUpdatePreferencesOrBuilder getGetFirmwareUpdatePreferencesOrBuilder() {
                l2<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 91 || (l2Var = this.getFirmwareUpdatePreferencesBuilder_) == null) {
                    return i == 91 ? (Firmware.GetFirmwareUpdatePreferences) this.payload_ : Firmware.GetFirmwareUpdatePreferences.getDefaultInstance();
                }
                return (Firmware.GetFirmwareUpdatePreferencesOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetLocales getGetLocales() {
                l2<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> l2Var = this.getLocalesBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 57 ? (System.GetLocales) this.payload_ : System.GetLocales.getDefaultInstance();
                }
                return this.payloadCase_ == 57 ? l2Var.f() : System.GetLocales.getDefaultInstance();
            }

            public System.GetLocales.Builder getGetLocalesBuilder() {
                return S().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetLocalesOrBuilder getGetLocalesOrBuilder() {
                l2<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 57 || (l2Var = this.getLocalesBuilder_) == null) {
                    return i == 57 ? (System.GetLocales) this.payload_ : System.GetLocales.getDefaultInstance();
                }
                return (System.GetLocalesOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.GetState getGetState() {
                l2<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> l2Var = this.getStateBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 100 ? (StateOuterClass.GetState) this.payload_ : StateOuterClass.GetState.getDefaultInstance();
                }
                return this.payloadCase_ == 100 ? l2Var.f() : StateOuterClass.GetState.getDefaultInstance();
            }

            public StateOuterClass.GetState.Builder getGetStateBuilder() {
                return T().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.GetStateOrBuilder getGetStateOrBuilder() {
                l2<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 100 || (l2Var = this.getStateBuilder_) == null) {
                    return i == 100 ? (StateOuterClass.GetState) this.payload_ : StateOuterClass.GetState.getDefaultInstance();
                }
                return (StateOuterClass.GetStateOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetUsers getGetUsers() {
                l2<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> l2Var = this.getUsersBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 52 ? (System.GetUsers) this.payload_ : System.GetUsers.getDefaultInstance();
                }
                return this.payloadCase_ == 52 ? l2Var.f() : System.GetUsers.getDefaultInstance();
            }

            public System.GetUsers.Builder getGetUsersBuilder() {
                return U().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.GetUsersOrBuilder getGetUsersOrBuilder() {
                l2<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 52 || (l2Var = this.getUsersBuilder_) == null) {
                    return i == 52 ? (System.GetUsers) this.payload_ : System.GetUsers.getDefaultInstance();
                }
                return (System.GetUsersOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.KeepAlive getKeepAlive() {
                l2<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> l2Var = this.keepAliveBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 55 ? (System.KeepAlive) this.payload_ : System.KeepAlive.getDefaultInstance();
                }
                return this.payloadCase_ == 55 ? l2Var.f() : System.KeepAlive.getDefaultInstance();
            }

            public System.KeepAlive.Builder getKeepAliveBuilder() {
                return V().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.KeepAliveOrBuilder getKeepAliveOrBuilder() {
                l2<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 55 || (l2Var = this.keepAliveBuilder_) == null) {
                    return i == 55 ? (System.KeepAlive) this.payload_ : System.KeepAlive.getDefaultInstance();
                }
                return (System.KeepAliveOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.LaunchApp getLaunchApp() {
                l2<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> l2Var = this.launchAppBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 59 ? (System.LaunchApp) this.payload_ : System.LaunchApp.getDefaultInstance();
                }
                return this.payloadCase_ == 59 ? l2Var.f() : System.LaunchApp.getDefaultInstance();
            }

            public System.LaunchApp.Builder getLaunchAppBuilder() {
                return W().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.LaunchAppOrBuilder getLaunchAppOrBuilder() {
                l2<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 59 || (l2Var = this.launchAppBuilder_) == null) {
                    return i == 59 ? (System.LaunchApp) this.payload_ : System.LaunchApp.getDefaultInstance();
                }
                return (System.LaunchAppOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.NotifyBulkDataAvailable getNotifyBulkDataAvailable() {
                l2<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> l2Var = this.notifyBulkDataAvailableBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 186 ? (Bulkdata.NotifyBulkDataAvailable) this.payload_ : Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
                }
                return this.payloadCase_ == 186 ? l2Var.f() : Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
            }

            public Bulkdata.NotifyBulkDataAvailable.Builder getNotifyBulkDataAvailableBuilder() {
                return X().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.NotifyBulkDataAvailableOrBuilder getNotifyBulkDataAvailableOrBuilder() {
                l2<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 186 || (l2Var = this.notifyBulkDataAvailableBuilder_) == null) {
                    return i == 186 ? (Bulkdata.NotifyBulkDataAvailable) this.payload_ : Bulkdata.NotifyBulkDataAvailable.getDefaultInstance();
                }
                return (Bulkdata.NotifyBulkDataAvailableOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.NotifyDeviceConfiguration getNotifyDeviceConfiguration() {
                l2<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> l2Var = this.notifyDeviceConfigurationBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 25 ? (Device.NotifyDeviceConfiguration) this.payload_ : Device.NotifyDeviceConfiguration.getDefaultInstance();
                }
                return this.payloadCase_ == 25 ? l2Var.f() : Device.NotifyDeviceConfiguration.getDefaultInstance();
            }

            public Device.NotifyDeviceConfiguration.Builder getNotifyDeviceConfigurationBuilder() {
                return Y().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.NotifyDeviceConfigurationOrBuilder getNotifyDeviceConfigurationOrBuilder() {
                l2<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 25 || (l2Var = this.notifyDeviceConfigurationBuilder_) == null) {
                    return i == 25 ? (Device.NotifyDeviceConfiguration) this.payload_ : Device.NotifyDeviceConfiguration.getDefaultInstance();
                }
                return (Device.NotifyDeviceConfigurationOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.NotifyDeviceInformation getNotifyDeviceInformation() {
                l2<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> l2Var = this.notifyDeviceInformationBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 27 ? (Device.NotifyDeviceInformation) this.payload_ : Device.NotifyDeviceInformation.getDefaultInstance();
                }
                return this.payloadCase_ == 27 ? l2Var.f() : Device.NotifyDeviceInformation.getDefaultInstance();
            }

            public Device.NotifyDeviceInformation.Builder getNotifyDeviceInformationBuilder() {
                return Z().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.NotifyDeviceInformationOrBuilder getNotifyDeviceInformationOrBuilder() {
                l2<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 27 || (l2Var = this.notifyDeviceInformationBuilder_) == null) {
                    return i == 27 ? (Device.NotifyDeviceInformation) this.payload_ : Device.NotifyDeviceInformation.getDefaultInstance();
                }
                return (Device.NotifyDeviceInformationOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.OverrideAssistant getOverrideAssistant() {
                l2<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> l2Var = this.overrideAssistantBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 22 ? (Device.OverrideAssistant) this.payload_ : Device.OverrideAssistant.getDefaultInstance();
                }
                return this.payloadCase_ == 22 ? l2Var.f() : Device.OverrideAssistant.getDefaultInstance();
            }

            public Device.OverrideAssistant.Builder getOverrideAssistantBuilder() {
                return a0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.OverrideAssistantOrBuilder getOverrideAssistantOrBuilder() {
                l2<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 22 || (l2Var = this.overrideAssistantBuilder_) == null) {
                    return i == 22 ? (Device.OverrideAssistant) this.payload_ : Device.OverrideAssistant.getDefaultInstance();
                }
                return (Device.OverrideAssistantOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public PayloadCase getPayloadCase() {
                return PayloadCase.forNumber(this.payloadCase_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Metrics.PushMetrics getPushMetrics() {
                l2<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> l2Var = this.pushMetricsBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 120 ? (Metrics.PushMetrics) this.payload_ : Metrics.PushMetrics.getDefaultInstance();
                }
                return this.payloadCase_ == 120 ? l2Var.f() : Metrics.PushMetrics.getDefaultInstance();
            }

            public Metrics.PushMetrics.Builder getPushMetricsBuilder() {
                return b0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Metrics.PushMetricsOrBuilder getPushMetricsOrBuilder() {
                l2<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 120 || (l2Var = this.pushMetricsBuilder_) == null) {
                    return i == 120 ? (Metrics.PushMetrics) this.payload_ : Metrics.PushMetrics.getDefaultInstance();
                }
                return (Metrics.PushMetricsOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.RemoveDevice getRemoveDevice() {
                l2<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> l2Var = this.removeDeviceBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 56 ? (System.RemoveDevice) this.payload_ : System.RemoveDevice.getDefaultInstance();
                }
                return this.payloadCase_ == 56 ? l2Var.f() : System.RemoveDevice.getDefaultInstance();
            }

            public System.RemoveDevice.Builder getRemoveDeviceBuilder() {
                return c0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.RemoveDeviceOrBuilder getRemoveDeviceOrBuilder() {
                l2<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 56 || (l2Var = this.removeDeviceBuilder_) == null) {
                    return i == 56 ? (System.RemoveDevice) this.payload_ : System.RemoveDevice.getDefaultInstance();
                }
                return (System.RemoveDeviceOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.RequestBulkDataTransfer getRequestBulkDataTransfer() {
                l2<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> l2Var = this.requestBulkDataTransferBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 182 ? (Bulkdata.RequestBulkDataTransfer) this.payload_ : Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
                }
                return this.payloadCase_ == 182 ? l2Var.f() : Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
            }

            public Bulkdata.RequestBulkDataTransfer.Builder getRequestBulkDataTransferBuilder() {
                return d0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.RequestBulkDataTransferOrBuilder getRequestBulkDataTransferOrBuilder() {
                l2<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 182 || (l2Var = this.requestBulkDataTransferBuilder_) == null) {
                    return i == 182 ? (Bulkdata.RequestBulkDataTransfer) this.payload_ : Bulkdata.RequestBulkDataTransfer.getDefaultInstance();
                }
                return (Bulkdata.RequestBulkDataTransferOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.ResetCachedComponent getResetCachedComponent() {
                l2<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> l2Var = this.resetCachedComponentBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 93 ? (Firmware.ResetCachedComponent) this.payload_ : Firmware.ResetCachedComponent.getDefaultInstance();
                }
                return this.payloadCase_ == 93 ? l2Var.f() : Firmware.ResetCachedComponent.getDefaultInstance();
            }

            public Firmware.ResetCachedComponent.Builder getResetCachedComponentBuilder() {
                return e0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.ResetCachedComponentOrBuilder getResetCachedComponentOrBuilder() {
                l2<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 93 || (l2Var = this.resetCachedComponentBuilder_) == null) {
                    return i == 93 ? (Firmware.ResetCachedComponent) this.payload_ : Firmware.ResetCachedComponent.getDefaultInstance();
                }
                return (Firmware.ResetCachedComponentOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.ResetConnection getResetConnection() {
                l2<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> l2Var = this.resetConnectionBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 51 ? (System.ResetConnection) this.payload_ : System.ResetConnection.getDefaultInstance();
                }
                return this.payloadCase_ == 51 ? l2Var.f() : System.ResetConnection.getDefaultInstance();
            }

            public System.ResetConnection.Builder getResetConnectionBuilder() {
                return f0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.ResetConnectionOrBuilder getResetConnectionOrBuilder() {
                l2<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 51 || (l2Var = this.resetConnectionBuilder_) == null) {
                    return i == 51 ? (System.ResetConnection) this.payload_ : System.ResetConnection.getDefaultInstance();
                }
                return (System.ResetConnectionOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Response getResponse() {
                l2<Response, Response.Builder, ResponseOrBuilder> l2Var = this.responseBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 9 ? (Response) this.payload_ : Response.getDefaultInstance();
                }
                return this.payloadCase_ == 9 ? l2Var.f() : Response.getDefaultInstance();
            }

            public Response.Builder getResponseBuilder() {
                return g0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public ResponseOrBuilder getResponseOrBuilder() {
                l2<Response, Response.Builder, ResponseOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 9 || (l2Var = this.responseBuilder_) == null) {
                    return i == 9 ? (Response) this.payload_ : Response.getDefaultInstance();
                }
                return (ResponseOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SetLocale getSetLocale() {
                l2<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> l2Var = this.setLocaleBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 58 ? (System.SetLocale) this.payload_ : System.SetLocale.getDefaultInstance();
                }
                return this.payloadCase_ == 58 ? l2Var.f() : System.SetLocale.getDefaultInstance();
            }

            public System.SetLocale.Builder getSetLocaleBuilder() {
                return h0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SetLocaleOrBuilder getSetLocaleOrBuilder() {
                l2<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 58 || (l2Var = this.setLocaleBuilder_) == null) {
                    return i == 58 ? (System.SetLocale) this.payload_ : System.SetLocale.getDefaultInstance();
                }
                return (System.SetLocaleOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.SetState getSetState() {
                l2<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> l2Var = this.setStateBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 101 ? (StateOuterClass.SetState) this.payload_ : StateOuterClass.SetState.getDefaultInstance();
                }
                return this.payloadCase_ == 101 ? l2Var.f() : StateOuterClass.SetState.getDefaultInstance();
            }

            public StateOuterClass.SetState.Builder getSetStateBuilder() {
                return i0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.SetStateOrBuilder getSetStateOrBuilder() {
                l2<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 101 || (l2Var = this.setStateBuilder_) == null) {
                    return i == 101 ? (StateOuterClass.SetState) this.payload_ : StateOuterClass.SetState.getDefaultInstance();
                }
                return (StateOuterClass.SetStateOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.StartSetup getStartSetup() {
                l2<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> l2Var = this.startSetupBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 23 ? (Device.StartSetup) this.payload_ : Device.StartSetup.getDefaultInstance();
                }
                return this.payloadCase_ == 23 ? l2Var.f() : Device.StartSetup.getDefaultInstance();
            }

            public Device.StartSetup.Builder getStartSetupBuilder() {
                return j0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.StartSetupOrBuilder getStartSetupOrBuilder() {
                l2<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 23 || (l2Var = this.startSetupBuilder_) == null) {
                    return i == 23 ? (Device.StartSetup) this.payload_ : Device.StartSetup.getDefaultInstance();
                }
                return (Device.StartSetupOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.StopBulkDataTransfer getStopBulkDataTransfer() {
                l2<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> l2Var = this.stopBulkDataTransferBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 185 ? (Bulkdata.StopBulkDataTransfer) this.payload_ : Bulkdata.StopBulkDataTransfer.getDefaultInstance();
                }
                return this.payloadCase_ == 185 ? l2Var.f() : Bulkdata.StopBulkDataTransfer.getDefaultInstance();
            }

            public Bulkdata.StopBulkDataTransfer.Builder getStopBulkDataTransferBuilder() {
                return k0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Bulkdata.StopBulkDataTransferOrBuilder getStopBulkDataTransferOrBuilder() {
                l2<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 185 || (l2Var = this.stopBulkDataTransferBuilder_) == null) {
                    return i == 185 ? (Bulkdata.StopBulkDataTransfer) this.payload_ : Bulkdata.StopBulkDataTransfer.getDefaultInstance();
                }
                return (Bulkdata.StopBulkDataTransferOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SwitchCurrentUser getSwitchCurrentUser() {
                l2<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> l2Var = this.switchCurrentUserBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 53 ? (System.SwitchCurrentUser) this.payload_ : System.SwitchCurrentUser.getDefaultInstance();
                }
                return this.payloadCase_ == 53 ? l2Var.f() : System.SwitchCurrentUser.getDefaultInstance();
            }

            public System.SwitchCurrentUser.Builder getSwitchCurrentUserBuilder() {
                return l0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SwitchCurrentUserOrBuilder getSwitchCurrentUserOrBuilder() {
                l2<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 53 || (l2Var = this.switchCurrentUserBuilder_) == null) {
                    return i == 53 ? (System.SwitchCurrentUser) this.payload_ : System.SwitchCurrentUser.getDefaultInstance();
                }
                return (System.SwitchCurrentUserOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Transport.SwitchTransport getSwitchTransport() {
                l2<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> l2Var = this.switchTransportBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 31 ? (Transport.SwitchTransport) this.payload_ : Transport.SwitchTransport.getDefaultInstance();
                }
                return this.payloadCase_ == 31 ? l2Var.f() : Transport.SwitchTransport.getDefaultInstance();
            }

            public Transport.SwitchTransport.Builder getSwitchTransportBuilder() {
                return m0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Transport.SwitchTransportOrBuilder getSwitchTransportOrBuilder() {
                l2<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 31 || (l2Var = this.switchTransportBuilder_) == null) {
                    return i == 31 ? (Transport.SwitchTransport) this.payload_ : Transport.SwitchTransport.getDefaultInstance();
                }
                return (Transport.SwitchTransportOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SynchronizeSettings getSynchronizeSettings() {
                l2<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> l2Var = this.synchronizeSettingsBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 50 ? (System.SynchronizeSettings) this.payload_ : System.SynchronizeSettings.getDefaultInstance();
                }
                return this.payloadCase_ == 50 ? l2Var.f() : System.SynchronizeSettings.getDefaultInstance();
            }

            public System.SynchronizeSettings.Builder getSynchronizeSettingsBuilder() {
                return n0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public System.SynchronizeSettingsOrBuilder getSynchronizeSettingsOrBuilder() {
                l2<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 50 || (l2Var = this.synchronizeSettingsBuilder_) == null) {
                    return i == 50 ? (System.SynchronizeSettings) this.payload_ : System.SynchronizeSettings.getDefaultInstance();
                }
                return (System.SynchronizeSettingsOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.SynchronizeState getSynchronizeState() {
                l2<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> l2Var = this.synchronizeStateBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 102 ? (StateOuterClass.SynchronizeState) this.payload_ : StateOuterClass.SynchronizeState.getDefaultInstance();
                }
                return this.payloadCase_ == 102 ? l2Var.f() : StateOuterClass.SynchronizeState.getDefaultInstance();
            }

            public StateOuterClass.SynchronizeState.Builder getSynchronizeStateBuilder() {
                return o0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public StateOuterClass.SynchronizeStateOrBuilder getSynchronizeStateOrBuilder() {
                l2<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 102 || (l2Var = this.synchronizeStateBuilder_) == null) {
                    return i == 102 ? (StateOuterClass.SynchronizeState) this.payload_ : StateOuterClass.SynchronizeState.getDefaultInstance();
                }
                return (StateOuterClass.SynchronizeStateOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.UpdateComponentSegment getUpdateComponentSegment() {
                l2<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> l2Var = this.updateComponentSegmentBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 94 ? (Firmware.UpdateComponentSegment) this.payload_ : Firmware.UpdateComponentSegment.getDefaultInstance();
                }
                return this.payloadCase_ == 94 ? l2Var.f() : Firmware.UpdateComponentSegment.getDefaultInstance();
            }

            public Firmware.UpdateComponentSegment.Builder getUpdateComponentSegmentBuilder() {
                return p0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Firmware.UpdateComponentSegmentOrBuilder getUpdateComponentSegmentOrBuilder() {
                l2<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 94 || (l2Var = this.updateComponentSegmentBuilder_) == null) {
                    return i == 94 ? (Firmware.UpdateComponentSegment) this.payload_ : Firmware.UpdateComponentSegment.getDefaultInstance();
                }
                return (Firmware.UpdateComponentSegmentOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.UpdateDeviceInformation getUpdateDeviceInformation() {
                l2<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> l2Var = this.updateDeviceInformationBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 26 ? (Device.UpdateDeviceInformation) this.payload_ : Device.UpdateDeviceInformation.getDefaultInstance();
                }
                return this.payloadCase_ == 26 ? l2Var.f() : Device.UpdateDeviceInformation.getDefaultInstance();
            }

            public Device.UpdateDeviceInformation.Builder getUpdateDeviceInformationBuilder() {
                return q0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Device.UpdateDeviceInformationOrBuilder getUpdateDeviceInformationOrBuilder() {
                l2<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 26 || (l2Var = this.updateDeviceInformationBuilder_) == null) {
                    return i == 26 ? (Device.UpdateDeviceInformation) this.payload_ : Device.UpdateDeviceInformation.getDefaultInstance();
                }
                return (Device.UpdateDeviceInformationOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Metrics.UpdateMetricsMap getUpdateMetricsMap() {
                l2<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> l2Var = this.updateMetricsMapBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 121 ? (Metrics.UpdateMetricsMap) this.payload_ : Metrics.UpdateMetricsMap.getDefaultInstance();
                }
                return this.payloadCase_ == 121 ? l2Var.f() : Metrics.UpdateMetricsMap.getDefaultInstance();
            }

            public Metrics.UpdateMetricsMap.Builder getUpdateMetricsMapBuilder() {
                return r0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Metrics.UpdateMetricsMapOrBuilder getUpdateMetricsMapOrBuilder() {
                l2<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 121 || (l2Var = this.updateMetricsMapBuilder_) == null) {
                    return i == 121 ? (Metrics.UpdateMetricsMap) this.payload_ : Metrics.UpdateMetricsMap.getDefaultInstance();
                }
                return (Metrics.UpdateMetricsMapOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Transport.UpgradeTransport getUpgradeTransport() {
                l2<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> l2Var = this.upgradeTransportBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 30 ? (Transport.UpgradeTransport) this.payload_ : Transport.UpgradeTransport.getDefaultInstance();
                }
                return this.payloadCase_ == 30 ? l2Var.f() : Transport.UpgradeTransport.getDefaultInstance();
            }

            public Transport.UpgradeTransport.Builder getUpgradeTransportBuilder() {
                return s0().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public Transport.UpgradeTransportOrBuilder getUpgradeTransportOrBuilder() {
                l2<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 30 || (l2Var = this.upgradeTransportBuilder_) == null) {
                    return i == 30 ? (Transport.UpgradeTransport) this.payload_ : Transport.UpgradeTransport.getDefaultInstance();
                }
                return (Transport.UpgradeTransportOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasApplyFirmware() {
                return this.payloadCase_ == 95;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasBulkDataManifestEntry() {
                return this.payloadCase_ == 181;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasBulkDataTransferComplete() {
                return this.payloadCase_ == 184;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasBulkDataTransferStart() {
                return this.payloadCase_ == 183;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasCompleteSetup() {
                return this.payloadCase_ == 24;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetBulkDataManifest() {
                return this.payloadCase_ == 180;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetCachedComponent() {
                return this.payloadCase_ == 92;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetCentralInformation() {
                return this.payloadCase_ == 103;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetCurrentUser() {
                return this.payloadCase_ == 54;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetDeviceConfiguration() {
                return this.payloadCase_ == 21;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetDeviceFeatures() {
                return this.payloadCase_ == 28;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetDeviceInformation() {
                return this.payloadCase_ == 20;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetFirmwareInformation() {
                return this.payloadCase_ == 90;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetFirmwareUpdatePreferences() {
                return this.payloadCase_ == 91;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetLocales() {
                return this.payloadCase_ == 57;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetState() {
                return this.payloadCase_ == 100;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasGetUsers() {
                return this.payloadCase_ == 52;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasKeepAlive() {
                return this.payloadCase_ == 55;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasLaunchApp() {
                return this.payloadCase_ == 59;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasNotifyBulkDataAvailable() {
                return this.payloadCase_ == 186;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasNotifyDeviceConfiguration() {
                return this.payloadCase_ == 25;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasNotifyDeviceInformation() {
                return this.payloadCase_ == 27;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasOverrideAssistant() {
                return this.payloadCase_ == 22;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasPushMetrics() {
                return this.payloadCase_ == 120;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasRemoveDevice() {
                return this.payloadCase_ == 56;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasRequestBulkDataTransfer() {
                return this.payloadCase_ == 182;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasResetCachedComponent() {
                return this.payloadCase_ == 93;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasResetConnection() {
                return this.payloadCase_ == 51;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasResponse() {
                return this.payloadCase_ == 9;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSetLocale() {
                return this.payloadCase_ == 58;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSetState() {
                return this.payloadCase_ == 101;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasStartSetup() {
                return this.payloadCase_ == 23;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasStopBulkDataTransfer() {
                return this.payloadCase_ == 185;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSwitchCurrentUser() {
                return this.payloadCase_ == 53;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSwitchTransport() {
                return this.payloadCase_ == 31;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSynchronizeSettings() {
                return this.payloadCase_ == 50;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasSynchronizeState() {
                return this.payloadCase_ == 102;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasUpdateComponentSegment() {
                return this.payloadCase_ == 94;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasUpdateDeviceInformation() {
                return this.payloadCase_ == 26;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasUpdateMetricsMap() {
                return this.payloadCase_ == 121;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public boolean hasUpgradeTransport() {
                return this.payloadCase_ == 30;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeApplyFirmware(Firmware.ApplyFirmware applyFirmware) {
                l2<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> l2Var = this.applyFirmwareBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 95 || this.payload_ == Firmware.ApplyFirmware.getDefaultInstance()) {
                        this.payload_ = applyFirmware;
                    } else {
                        this.payload_ = Firmware.ApplyFirmware.newBuilder((Firmware.ApplyFirmware) this.payload_).mergeFrom(applyFirmware).m4342buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 95) {
                    l2Var.h(applyFirmware);
                } else {
                    l2Var.j(applyFirmware);
                }
                this.payloadCase_ = 95;
                return this;
            }

            public Builder mergeBulkDataManifestEntry(Bulkdata.BulkDataManifestEntry bulkDataManifestEntry) {
                l2<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> l2Var = this.bulkDataManifestEntryBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 181 || this.payload_ == Bulkdata.BulkDataManifestEntry.getDefaultInstance()) {
                        this.payload_ = bulkDataManifestEntry;
                    } else {
                        this.payload_ = Bulkdata.BulkDataManifestEntry.newBuilder((Bulkdata.BulkDataManifestEntry) this.payload_).mergeFrom(bulkDataManifestEntry).m3321buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 181) {
                    l2Var.h(bulkDataManifestEntry);
                } else {
                    l2Var.j(bulkDataManifestEntry);
                }
                this.payloadCase_ = 181;
                return this;
            }

            public Builder mergeBulkDataTransferComplete(Bulkdata.BulkDataTransferComplete bulkDataTransferComplete) {
                l2<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> l2Var = this.bulkDataTransferCompleteBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 184 || this.payload_ == Bulkdata.BulkDataTransferComplete.getDefaultInstance()) {
                        this.payload_ = bulkDataTransferComplete;
                    } else {
                        this.payload_ = Bulkdata.BulkDataTransferComplete.newBuilder((Bulkdata.BulkDataTransferComplete) this.payload_).mergeFrom(bulkDataTransferComplete).m3363buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 184) {
                    l2Var.h(bulkDataTransferComplete);
                } else {
                    l2Var.j(bulkDataTransferComplete);
                }
                this.payloadCase_ = 184;
                return this;
            }

            public Builder mergeBulkDataTransferStart(Bulkdata.BulkDataTransferStart bulkDataTransferStart) {
                l2<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> l2Var = this.bulkDataTransferStartBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 183 || this.payload_ == Bulkdata.BulkDataTransferStart.getDefaultInstance()) {
                        this.payload_ = bulkDataTransferStart;
                    } else {
                        this.payload_ = Bulkdata.BulkDataTransferStart.newBuilder((Bulkdata.BulkDataTransferStart) this.payload_).mergeFrom(bulkDataTransferStart).m3405buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 183) {
                    l2Var.h(bulkDataTransferStart);
                } else {
                    l2Var.j(bulkDataTransferStart);
                }
                this.payloadCase_ = 183;
                return this;
            }

            public Builder mergeCompleteSetup(Device.CompleteSetup completeSetup) {
                l2<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> l2Var = this.completeSetupBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 24 || this.payload_ == Device.CompleteSetup.getDefaultInstance()) {
                        this.payload_ = completeSetup;
                    } else {
                        this.payload_ = Device.CompleteSetup.newBuilder((Device.CompleteSetup) this.payload_).mergeFrom(completeSetup).m3703buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 24) {
                    l2Var.h(completeSetup);
                } else {
                    l2Var.j(completeSetup);
                }
                this.payloadCase_ = 24;
                return this;
            }

            public Builder mergeGetBulkDataManifest(Bulkdata.GetBulkDataManifest getBulkDataManifest) {
                l2<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> l2Var = this.getBulkDataManifestBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 180 || this.payload_ == Bulkdata.GetBulkDataManifest.getDefaultInstance()) {
                        this.payload_ = getBulkDataManifest;
                    } else {
                        this.payload_ = Bulkdata.GetBulkDataManifest.newBuilder((Bulkdata.GetBulkDataManifest) this.payload_).mergeFrom(getBulkDataManifest).m3447buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 180) {
                    l2Var.h(getBulkDataManifest);
                } else {
                    l2Var.j(getBulkDataManifest);
                }
                this.payloadCase_ = 180;
                return this;
            }

            public Builder mergeGetCachedComponent(Firmware.GetCachedComponent getCachedComponent) {
                l2<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> l2Var = this.getCachedComponentBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 92 || this.payload_ == Firmware.GetCachedComponent.getDefaultInstance()) {
                        this.payload_ = getCachedComponent;
                    } else {
                        this.payload_ = Firmware.GetCachedComponent.newBuilder((Firmware.GetCachedComponent) this.payload_).mergeFrom(getCachedComponent).m4511buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 92) {
                    l2Var.h(getCachedComponent);
                } else {
                    l2Var.j(getCachedComponent);
                }
                this.payloadCase_ = 92;
                return this;
            }

            public Builder mergeGetCentralInformation(Central.GetCentralInformation getCentralInformation) {
                l2<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> l2Var = this.getCentralInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 103 || this.payload_ == Central.GetCentralInformation.getDefaultInstance()) {
                        this.payload_ = getCentralInformation;
                    } else {
                        this.payload_ = Central.GetCentralInformation.newBuilder((Central.GetCentralInformation) this.payload_).mergeFrom(getCentralInformation).m3657buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 103) {
                    l2Var.h(getCentralInformation);
                } else {
                    l2Var.j(getCentralInformation);
                }
                this.payloadCase_ = 103;
                return this;
            }

            public Builder mergeGetCurrentUser(System.GetCurrentUser getCurrentUser) {
                l2<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> l2Var = this.getCurrentUserBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 54 || this.payload_ == System.GetCurrentUser.getDefaultInstance()) {
                        this.payload_ = getCurrentUser;
                    } else {
                        this.payload_ = System.GetCurrentUser.newBuilder((System.GetCurrentUser) this.payload_).mergeFrom(getCurrentUser).m5568buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 54) {
                    l2Var.h(getCurrentUser);
                } else {
                    l2Var.j(getCurrentUser);
                }
                this.payloadCase_ = 54;
                return this;
            }

            public Builder mergeGetDeviceConfiguration(Device.GetDeviceConfiguration getDeviceConfiguration) {
                l2<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> l2Var = this.getDeviceConfigurationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 21 || this.payload_ == Device.GetDeviceConfiguration.getDefaultInstance()) {
                        this.payload_ = getDeviceConfiguration;
                    } else {
                        this.payload_ = Device.GetDeviceConfiguration.newBuilder((Device.GetDeviceConfiguration) this.payload_).mergeFrom(getDeviceConfiguration).m3998buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 21) {
                    l2Var.h(getDeviceConfiguration);
                } else {
                    l2Var.j(getDeviceConfiguration);
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder mergeGetDeviceFeatures(Device.GetDeviceFeatures getDeviceFeatures) {
                l2<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> l2Var = this.getDeviceFeaturesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 28 || this.payload_ == Device.GetDeviceFeatures.getDefaultInstance()) {
                        this.payload_ = getDeviceFeatures;
                    } else {
                        this.payload_ = Device.GetDeviceFeatures.newBuilder((Device.GetDeviceFeatures) this.payload_).mergeFrom(getDeviceFeatures).m4040buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 28) {
                    l2Var.h(getDeviceFeatures);
                } else {
                    l2Var.j(getDeviceFeatures);
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder mergeGetDeviceInformation(Device.GetDeviceInformation getDeviceInformation) {
                l2<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> l2Var = this.getDeviceInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 20 || this.payload_ == Device.GetDeviceInformation.getDefaultInstance()) {
                        this.payload_ = getDeviceInformation;
                    } else {
                        this.payload_ = Device.GetDeviceInformation.newBuilder((Device.GetDeviceInformation) this.payload_).mergeFrom(getDeviceInformation).m4082buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 20) {
                    l2Var.h(getDeviceInformation);
                } else {
                    l2Var.j(getDeviceInformation);
                }
                this.payloadCase_ = 20;
                return this;
            }

            public Builder mergeGetFirmwareInformation(Firmware.GetFirmwareInformation getFirmwareInformation) {
                l2<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> l2Var = this.getFirmwareInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 90 || this.payload_ == Firmware.GetFirmwareInformation.getDefaultInstance()) {
                        this.payload_ = getFirmwareInformation;
                    } else {
                        this.payload_ = Firmware.GetFirmwareInformation.newBuilder((Firmware.GetFirmwareInformation) this.payload_).mergeFrom(getFirmwareInformation).m4553buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 90) {
                    l2Var.h(getFirmwareInformation);
                } else {
                    l2Var.j(getFirmwareInformation);
                }
                this.payloadCase_ = 90;
                return this;
            }

            public Builder mergeGetFirmwareUpdatePreferences(Firmware.GetFirmwareUpdatePreferences getFirmwareUpdatePreferences) {
                l2<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> l2Var = this.getFirmwareUpdatePreferencesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 91 || this.payload_ == Firmware.GetFirmwareUpdatePreferences.getDefaultInstance()) {
                        this.payload_ = getFirmwareUpdatePreferences;
                    } else {
                        this.payload_ = Firmware.GetFirmwareUpdatePreferences.newBuilder((Firmware.GetFirmwareUpdatePreferences) this.payload_).mergeFrom(getFirmwareUpdatePreferences).m4595buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 91) {
                    l2Var.h(getFirmwareUpdatePreferences);
                } else {
                    l2Var.j(getFirmwareUpdatePreferences);
                }
                this.payloadCase_ = 91;
                return this;
            }

            public Builder mergeGetLocales(System.GetLocales getLocales) {
                l2<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> l2Var = this.getLocalesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 57 || this.payload_ == System.GetLocales.getDefaultInstance()) {
                        this.payload_ = getLocales;
                    } else {
                        this.payload_ = System.GetLocales.newBuilder((System.GetLocales) this.payload_).mergeFrom(getLocales).m5610buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 57) {
                    l2Var.h(getLocales);
                } else {
                    l2Var.j(getLocales);
                }
                this.payloadCase_ = 57;
                return this;
            }

            public Builder mergeGetState(StateOuterClass.GetState getState) {
                l2<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> l2Var = this.getStateBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 100 || this.payload_ == StateOuterClass.GetState.getDefaultInstance()) {
                        this.payload_ = getState;
                    } else {
                        this.payload_ = StateOuterClass.GetState.newBuilder((StateOuterClass.GetState) this.payload_).mergeFrom(getState).m5394buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 100) {
                    l2Var.h(getState);
                } else {
                    l2Var.j(getState);
                }
                this.payloadCase_ = 100;
                return this;
            }

            public Builder mergeGetUsers(System.GetUsers getUsers) {
                l2<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> l2Var = this.getUsersBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 52 || this.payload_ == System.GetUsers.getDefaultInstance()) {
                        this.payload_ = getUsers;
                    } else {
                        this.payload_ = System.GetUsers.newBuilder((System.GetUsers) this.payload_).mergeFrom(getUsers).m5652buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 52) {
                    l2Var.h(getUsers);
                } else {
                    l2Var.j(getUsers);
                }
                this.payloadCase_ = 52;
                return this;
            }

            public Builder mergeKeepAlive(System.KeepAlive keepAlive) {
                l2<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> l2Var = this.keepAliveBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 55 || this.payload_ == System.KeepAlive.getDefaultInstance()) {
                        this.payload_ = keepAlive;
                    } else {
                        this.payload_ = System.KeepAlive.newBuilder((System.KeepAlive) this.payload_).mergeFrom(keepAlive).m5694buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 55) {
                    l2Var.h(keepAlive);
                } else {
                    l2Var.j(keepAlive);
                }
                this.payloadCase_ = 55;
                return this;
            }

            public Builder mergeLaunchApp(System.LaunchApp launchApp) {
                l2<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> l2Var = this.launchAppBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 59 || this.payload_ == System.LaunchApp.getDefaultInstance()) {
                        this.payload_ = launchApp;
                    } else {
                        this.payload_ = System.LaunchApp.newBuilder((System.LaunchApp) this.payload_).mergeFrom(launchApp).m5736buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 59) {
                    l2Var.h(launchApp);
                } else {
                    l2Var.j(launchApp);
                }
                this.payloadCase_ = 59;
                return this;
            }

            public Builder mergeNotifyBulkDataAvailable(Bulkdata.NotifyBulkDataAvailable notifyBulkDataAvailable) {
                l2<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> l2Var = this.notifyBulkDataAvailableBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 186 || this.payload_ == Bulkdata.NotifyBulkDataAvailable.getDefaultInstance()) {
                        this.payload_ = notifyBulkDataAvailable;
                    } else {
                        this.payload_ = Bulkdata.NotifyBulkDataAvailable.newBuilder((Bulkdata.NotifyBulkDataAvailable) this.payload_).mergeFrom(notifyBulkDataAvailable).m3489buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 186) {
                    l2Var.h(notifyBulkDataAvailable);
                } else {
                    l2Var.j(notifyBulkDataAvailable);
                }
                this.payloadCase_ = 186;
                return this;
            }

            public Builder mergeNotifyDeviceConfiguration(Device.NotifyDeviceConfiguration notifyDeviceConfiguration) {
                l2<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> l2Var = this.notifyDeviceConfigurationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 25 || this.payload_ == Device.NotifyDeviceConfiguration.getDefaultInstance()) {
                        this.payload_ = notifyDeviceConfiguration;
                    } else {
                        this.payload_ = Device.NotifyDeviceConfiguration.newBuilder((Device.NotifyDeviceConfiguration) this.payload_).mergeFrom(notifyDeviceConfiguration).m4124buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 25) {
                    l2Var.h(notifyDeviceConfiguration);
                } else {
                    l2Var.j(notifyDeviceConfiguration);
                }
                this.payloadCase_ = 25;
                return this;
            }

            public Builder mergeNotifyDeviceInformation(Device.NotifyDeviceInformation notifyDeviceInformation) {
                l2<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> l2Var = this.notifyDeviceInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 27 || this.payload_ == Device.NotifyDeviceInformation.getDefaultInstance()) {
                        this.payload_ = notifyDeviceInformation;
                    } else {
                        this.payload_ = Device.NotifyDeviceInformation.newBuilder((Device.NotifyDeviceInformation) this.payload_).mergeFrom(notifyDeviceInformation).m4166buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 27) {
                    l2Var.h(notifyDeviceInformation);
                } else {
                    l2Var.j(notifyDeviceInformation);
                }
                this.payloadCase_ = 27;
                return this;
            }

            public Builder mergeOverrideAssistant(Device.OverrideAssistant overrideAssistant) {
                l2<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> l2Var = this.overrideAssistantBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 22 || this.payload_ == Device.OverrideAssistant.getDefaultInstance()) {
                        this.payload_ = overrideAssistant;
                    } else {
                        this.payload_ = Device.OverrideAssistant.newBuilder((Device.OverrideAssistant) this.payload_).mergeFrom(overrideAssistant).m4208buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 22) {
                    l2Var.h(overrideAssistant);
                } else {
                    l2Var.j(overrideAssistant);
                }
                this.payloadCase_ = 22;
                return this;
            }

            public Builder mergePushMetrics(Metrics.PushMetrics pushMetrics) {
                l2<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> l2Var = this.pushMetricsBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 120 || this.payload_ == Metrics.PushMetrics.getDefaultInstance()) {
                        this.payload_ = pushMetrics;
                    } else {
                        this.payload_ = Metrics.PushMetrics.newBuilder((Metrics.PushMetrics) this.payload_).mergeFrom(pushMetrics).m4868buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 120) {
                    l2Var.h(pushMetrics);
                } else {
                    l2Var.j(pushMetrics);
                }
                this.payloadCase_ = 120;
                return this;
            }

            public Builder mergeRemoveDevice(System.RemoveDevice removeDevice) {
                l2<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> l2Var = this.removeDeviceBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 56 || this.payload_ == System.RemoveDevice.getDefaultInstance()) {
                        this.payload_ = removeDevice;
                    } else {
                        this.payload_ = System.RemoveDevice.newBuilder((System.RemoveDevice) this.payload_).mergeFrom(removeDevice).m5862buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 56) {
                    l2Var.h(removeDevice);
                } else {
                    l2Var.j(removeDevice);
                }
                this.payloadCase_ = 56;
                return this;
            }

            public Builder mergeRequestBulkDataTransfer(Bulkdata.RequestBulkDataTransfer requestBulkDataTransfer) {
                l2<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> l2Var = this.requestBulkDataTransferBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 182 || this.payload_ == Bulkdata.RequestBulkDataTransfer.getDefaultInstance()) {
                        this.payload_ = requestBulkDataTransfer;
                    } else {
                        this.payload_ = Bulkdata.RequestBulkDataTransfer.newBuilder((Bulkdata.RequestBulkDataTransfer) this.payload_).mergeFrom(requestBulkDataTransfer).m3531buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 182) {
                    l2Var.h(requestBulkDataTransfer);
                } else {
                    l2Var.j(requestBulkDataTransfer);
                }
                this.payloadCase_ = 182;
                return this;
            }

            public Builder mergeResetCachedComponent(Firmware.ResetCachedComponent resetCachedComponent) {
                l2<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> l2Var = this.resetCachedComponentBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 93 || this.payload_ == Firmware.ResetCachedComponent.getDefaultInstance()) {
                        this.payload_ = resetCachedComponent;
                    } else {
                        this.payload_ = Firmware.ResetCachedComponent.newBuilder((Firmware.ResetCachedComponent) this.payload_).mergeFrom(resetCachedComponent).m4637buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 93) {
                    l2Var.h(resetCachedComponent);
                } else {
                    l2Var.j(resetCachedComponent);
                }
                this.payloadCase_ = 93;
                return this;
            }

            public Builder mergeResetConnection(System.ResetConnection resetConnection) {
                l2<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> l2Var = this.resetConnectionBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 51 || this.payload_ == System.ResetConnection.getDefaultInstance()) {
                        this.payload_ = resetConnection;
                    } else {
                        this.payload_ = System.ResetConnection.newBuilder((System.ResetConnection) this.payload_).mergeFrom(resetConnection).m5904buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 51) {
                    l2Var.h(resetConnection);
                } else {
                    l2Var.j(resetConnection);
                }
                this.payloadCase_ = 51;
                return this;
            }

            public Builder mergeResponse(Response response) {
                l2<Response, Response.Builder, ResponseOrBuilder> l2Var = this.responseBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 9 || this.payload_ == Response.getDefaultInstance()) {
                        this.payload_ = response;
                    } else {
                        this.payload_ = Response.newBuilder((Response) this.payload_).mergeFrom(response).m3275buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 9) {
                    l2Var.h(response);
                } else {
                    l2Var.j(response);
                }
                this.payloadCase_ = 9;
                return this;
            }

            public Builder mergeSetLocale(System.SetLocale setLocale) {
                l2<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> l2Var = this.setLocaleBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 58 || this.payload_ == System.SetLocale.getDefaultInstance()) {
                        this.payload_ = setLocale;
                    } else {
                        this.payload_ = System.SetLocale.newBuilder((System.SetLocale) this.payload_).mergeFrom(setLocale).m5946buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 58) {
                    l2Var.h(setLocale);
                } else {
                    l2Var.j(setLocale);
                }
                this.payloadCase_ = 58;
                return this;
            }

            public Builder mergeSetState(StateOuterClass.SetState setState) {
                l2<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> l2Var = this.setStateBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 101 || this.payload_ == StateOuterClass.SetState.getDefaultInstance()) {
                        this.payload_ = setState;
                    } else {
                        this.payload_ = StateOuterClass.SetState.newBuilder((StateOuterClass.SetState) this.payload_).mergeFrom(setState).m5436buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 101) {
                    l2Var.h(setState);
                } else {
                    l2Var.j(setState);
                }
                this.payloadCase_ = 101;
                return this;
            }

            public Builder mergeStartSetup(Device.StartSetup startSetup) {
                l2<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> l2Var = this.startSetupBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 23 || this.payload_ == Device.StartSetup.getDefaultInstance()) {
                        this.payload_ = startSetup;
                    } else {
                        this.payload_ = Device.StartSetup.newBuilder((Device.StartSetup) this.payload_).mergeFrom(startSetup).m4250buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 23) {
                    l2Var.h(startSetup);
                } else {
                    l2Var.j(startSetup);
                }
                this.payloadCase_ = 23;
                return this;
            }

            public Builder mergeStopBulkDataTransfer(Bulkdata.StopBulkDataTransfer stopBulkDataTransfer) {
                l2<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> l2Var = this.stopBulkDataTransferBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 185 || this.payload_ == Bulkdata.StopBulkDataTransfer.getDefaultInstance()) {
                        this.payload_ = stopBulkDataTransfer;
                    } else {
                        this.payload_ = Bulkdata.StopBulkDataTransfer.newBuilder((Bulkdata.StopBulkDataTransfer) this.payload_).mergeFrom(stopBulkDataTransfer).m3573buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 185) {
                    l2Var.h(stopBulkDataTransfer);
                } else {
                    l2Var.j(stopBulkDataTransfer);
                }
                this.payloadCase_ = 185;
                return this;
            }

            public Builder mergeSwitchCurrentUser(System.SwitchCurrentUser switchCurrentUser) {
                l2<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> l2Var = this.switchCurrentUserBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 53 || this.payload_ == System.SwitchCurrentUser.getDefaultInstance()) {
                        this.payload_ = switchCurrentUser;
                    } else {
                        this.payload_ = System.SwitchCurrentUser.newBuilder((System.SwitchCurrentUser) this.payload_).mergeFrom(switchCurrentUser).m5988buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 53) {
                    l2Var.h(switchCurrentUser);
                } else {
                    l2Var.j(switchCurrentUser);
                }
                this.payloadCase_ = 53;
                return this;
            }

            public Builder mergeSwitchTransport(Transport.SwitchTransport switchTransport) {
                l2<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> l2Var = this.switchTransportBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 31 || this.payload_ == Transport.SwitchTransport.getDefaultInstance()) {
                        this.payload_ = switchTransport;
                    } else {
                        this.payload_ = Transport.SwitchTransport.newBuilder((Transport.SwitchTransport) this.payload_).mergeFrom(switchTransport).m6198buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 31) {
                    l2Var.h(switchTransport);
                } else {
                    l2Var.j(switchTransport);
                }
                this.payloadCase_ = 31;
                return this;
            }

            public Builder mergeSynchronizeSettings(System.SynchronizeSettings synchronizeSettings) {
                l2<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> l2Var = this.synchronizeSettingsBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 50 || this.payload_ == System.SynchronizeSettings.getDefaultInstance()) {
                        this.payload_ = synchronizeSettings;
                    } else {
                        this.payload_ = System.SynchronizeSettings.newBuilder((System.SynchronizeSettings) this.payload_).mergeFrom(synchronizeSettings).m6030buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 50) {
                    l2Var.h(synchronizeSettings);
                } else {
                    l2Var.j(synchronizeSettings);
                }
                this.payloadCase_ = 50;
                return this;
            }

            public Builder mergeSynchronizeState(StateOuterClass.SynchronizeState synchronizeState) {
                l2<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> l2Var = this.synchronizeStateBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 102 || this.payload_ == StateOuterClass.SynchronizeState.getDefaultInstance()) {
                        this.payload_ = synchronizeState;
                    } else {
                        this.payload_ = StateOuterClass.SynchronizeState.newBuilder((StateOuterClass.SynchronizeState) this.payload_).mergeFrom(synchronizeState).m5520buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 102) {
                    l2Var.h(synchronizeState);
                } else {
                    l2Var.j(synchronizeState);
                }
                this.payloadCase_ = 102;
                return this;
            }

            public Builder mergeUpdateComponentSegment(Firmware.UpdateComponentSegment updateComponentSegment) {
                l2<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> l2Var = this.updateComponentSegmentBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 94 || this.payload_ == Firmware.UpdateComponentSegment.getDefaultInstance()) {
                        this.payload_ = updateComponentSegment;
                    } else {
                        this.payload_ = Firmware.UpdateComponentSegment.newBuilder((Firmware.UpdateComponentSegment) this.payload_).mergeFrom(updateComponentSegment).m4679buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 94) {
                    l2Var.h(updateComponentSegment);
                } else {
                    l2Var.j(updateComponentSegment);
                }
                this.payloadCase_ = 94;
                return this;
            }

            public Builder mergeUpdateDeviceInformation(Device.UpdateDeviceInformation updateDeviceInformation) {
                l2<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> l2Var = this.updateDeviceInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 26 || this.payload_ == Device.UpdateDeviceInformation.getDefaultInstance()) {
                        this.payload_ = updateDeviceInformation;
                    } else {
                        this.payload_ = Device.UpdateDeviceInformation.newBuilder((Device.UpdateDeviceInformation) this.payload_).mergeFrom(updateDeviceInformation).m4292buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 26) {
                    l2Var.h(updateDeviceInformation);
                } else {
                    l2Var.j(updateDeviceInformation);
                }
                this.payloadCase_ = 26;
                return this;
            }

            public Builder mergeUpdateMetricsMap(Metrics.UpdateMetricsMap updateMetricsMap) {
                l2<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> l2Var = this.updateMetricsMapBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 121 || this.payload_ == Metrics.UpdateMetricsMap.getDefaultInstance()) {
                        this.payload_ = updateMetricsMap;
                    } else {
                        this.payload_ = Metrics.UpdateMetricsMap.newBuilder((Metrics.UpdateMetricsMap) this.payload_).mergeFrom(updateMetricsMap).m4910buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 121) {
                    l2Var.h(updateMetricsMap);
                } else {
                    l2Var.j(updateMetricsMap);
                }
                this.payloadCase_ = 121;
                return this;
            }

            public Builder mergeUpgradeTransport(Transport.UpgradeTransport upgradeTransport) {
                l2<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> l2Var = this.upgradeTransportBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 30 || this.payload_ == Transport.UpgradeTransport.getDefaultInstance()) {
                        this.payload_ = upgradeTransport;
                    } else {
                        this.payload_ = Transport.UpgradeTransport.newBuilder((Transport.UpgradeTransport) this.payload_).mergeFrom(upgradeTransport).m6240buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 30) {
                    l2Var.h(upgradeTransport);
                } else {
                    l2Var.j(upgradeTransport);
                }
                this.payloadCase_ = 30;
                return this;
            }

            protected k0.g r() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_fieldAccessorTable.d(ControlEnvelope.class, Builder.class);
            }

            public Builder setApplyFirmware(Firmware.ApplyFirmware applyFirmware) {
                l2<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> l2Var = this.applyFirmwareBuilder_;
                if (l2Var == null) {
                    applyFirmware.getClass();
                    this.payload_ = applyFirmware;
                    z();
                } else {
                    l2Var.j(applyFirmware);
                }
                this.payloadCase_ = 95;
                return this;
            }

            public Builder setBulkDataManifestEntry(Bulkdata.BulkDataManifestEntry bulkDataManifestEntry) {
                l2<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> l2Var = this.bulkDataManifestEntryBuilder_;
                if (l2Var == null) {
                    bulkDataManifestEntry.getClass();
                    this.payload_ = bulkDataManifestEntry;
                    z();
                } else {
                    l2Var.j(bulkDataManifestEntry);
                }
                this.payloadCase_ = 181;
                return this;
            }

            public Builder setBulkDataTransferComplete(Bulkdata.BulkDataTransferComplete bulkDataTransferComplete) {
                l2<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> l2Var = this.bulkDataTransferCompleteBuilder_;
                if (l2Var == null) {
                    bulkDataTransferComplete.getClass();
                    this.payload_ = bulkDataTransferComplete;
                    z();
                } else {
                    l2Var.j(bulkDataTransferComplete);
                }
                this.payloadCase_ = 184;
                return this;
            }

            public Builder setBulkDataTransferStart(Bulkdata.BulkDataTransferStart bulkDataTransferStart) {
                l2<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> l2Var = this.bulkDataTransferStartBuilder_;
                if (l2Var == null) {
                    bulkDataTransferStart.getClass();
                    this.payload_ = bulkDataTransferStart;
                    z();
                } else {
                    l2Var.j(bulkDataTransferStart);
                }
                this.payloadCase_ = 183;
                return this;
            }

            public Builder setCommand(Command command) {
                command.getClass();
                this.command_ = command.getNumber();
                z();
                return this;
            }

            public Builder setCommandValue(int i) {
                this.command_ = i;
                z();
                return this;
            }

            public Builder setCompleteSetup(Device.CompleteSetup completeSetup) {
                l2<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> l2Var = this.completeSetupBuilder_;
                if (l2Var == null) {
                    completeSetup.getClass();
                    this.payload_ = completeSetup;
                    z();
                } else {
                    l2Var.j(completeSetup);
                }
                this.payloadCase_ = 24;
                return this;
            }

            public Builder setGetBulkDataManifest(Bulkdata.GetBulkDataManifest getBulkDataManifest) {
                l2<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> l2Var = this.getBulkDataManifestBuilder_;
                if (l2Var == null) {
                    getBulkDataManifest.getClass();
                    this.payload_ = getBulkDataManifest;
                    z();
                } else {
                    l2Var.j(getBulkDataManifest);
                }
                this.payloadCase_ = 180;
                return this;
            }

            public Builder setGetCachedComponent(Firmware.GetCachedComponent getCachedComponent) {
                l2<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> l2Var = this.getCachedComponentBuilder_;
                if (l2Var == null) {
                    getCachedComponent.getClass();
                    this.payload_ = getCachedComponent;
                    z();
                } else {
                    l2Var.j(getCachedComponent);
                }
                this.payloadCase_ = 92;
                return this;
            }

            public Builder setGetCentralInformation(Central.GetCentralInformation getCentralInformation) {
                l2<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> l2Var = this.getCentralInformationBuilder_;
                if (l2Var == null) {
                    getCentralInformation.getClass();
                    this.payload_ = getCentralInformation;
                    z();
                } else {
                    l2Var.j(getCentralInformation);
                }
                this.payloadCase_ = 103;
                return this;
            }

            public Builder setGetCurrentUser(System.GetCurrentUser getCurrentUser) {
                l2<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> l2Var = this.getCurrentUserBuilder_;
                if (l2Var == null) {
                    getCurrentUser.getClass();
                    this.payload_ = getCurrentUser;
                    z();
                } else {
                    l2Var.j(getCurrentUser);
                }
                this.payloadCase_ = 54;
                return this;
            }

            public Builder setGetDeviceConfiguration(Device.GetDeviceConfiguration getDeviceConfiguration) {
                l2<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> l2Var = this.getDeviceConfigurationBuilder_;
                if (l2Var == null) {
                    getDeviceConfiguration.getClass();
                    this.payload_ = getDeviceConfiguration;
                    z();
                } else {
                    l2Var.j(getDeviceConfiguration);
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder setGetDeviceFeatures(Device.GetDeviceFeatures getDeviceFeatures) {
                l2<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> l2Var = this.getDeviceFeaturesBuilder_;
                if (l2Var == null) {
                    getDeviceFeatures.getClass();
                    this.payload_ = getDeviceFeatures;
                    z();
                } else {
                    l2Var.j(getDeviceFeatures);
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder setGetDeviceInformation(Device.GetDeviceInformation getDeviceInformation) {
                l2<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> l2Var = this.getDeviceInformationBuilder_;
                if (l2Var == null) {
                    getDeviceInformation.getClass();
                    this.payload_ = getDeviceInformation;
                    z();
                } else {
                    l2Var.j(getDeviceInformation);
                }
                this.payloadCase_ = 20;
                return this;
            }

            public Builder setGetFirmwareInformation(Firmware.GetFirmwareInformation getFirmwareInformation) {
                l2<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> l2Var = this.getFirmwareInformationBuilder_;
                if (l2Var == null) {
                    getFirmwareInformation.getClass();
                    this.payload_ = getFirmwareInformation;
                    z();
                } else {
                    l2Var.j(getFirmwareInformation);
                }
                this.payloadCase_ = 90;
                return this;
            }

            public Builder setGetFirmwareUpdatePreferences(Firmware.GetFirmwareUpdatePreferences getFirmwareUpdatePreferences) {
                l2<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> l2Var = this.getFirmwareUpdatePreferencesBuilder_;
                if (l2Var == null) {
                    getFirmwareUpdatePreferences.getClass();
                    this.payload_ = getFirmwareUpdatePreferences;
                    z();
                } else {
                    l2Var.j(getFirmwareUpdatePreferences);
                }
                this.payloadCase_ = 91;
                return this;
            }

            public Builder setGetLocales(System.GetLocales getLocales) {
                l2<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> l2Var = this.getLocalesBuilder_;
                if (l2Var == null) {
                    getLocales.getClass();
                    this.payload_ = getLocales;
                    z();
                } else {
                    l2Var.j(getLocales);
                }
                this.payloadCase_ = 57;
                return this;
            }

            public Builder setGetState(StateOuterClass.GetState getState) {
                l2<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> l2Var = this.getStateBuilder_;
                if (l2Var == null) {
                    getState.getClass();
                    this.payload_ = getState;
                    z();
                } else {
                    l2Var.j(getState);
                }
                this.payloadCase_ = 100;
                return this;
            }

            public Builder setGetUsers(System.GetUsers getUsers) {
                l2<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> l2Var = this.getUsersBuilder_;
                if (l2Var == null) {
                    getUsers.getClass();
                    this.payload_ = getUsers;
                    z();
                } else {
                    l2Var.j(getUsers);
                }
                this.payloadCase_ = 52;
                return this;
            }

            public Builder setKeepAlive(System.KeepAlive keepAlive) {
                l2<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> l2Var = this.keepAliveBuilder_;
                if (l2Var == null) {
                    keepAlive.getClass();
                    this.payload_ = keepAlive;
                    z();
                } else {
                    l2Var.j(keepAlive);
                }
                this.payloadCase_ = 55;
                return this;
            }

            public Builder setLaunchApp(System.LaunchApp launchApp) {
                l2<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> l2Var = this.launchAppBuilder_;
                if (l2Var == null) {
                    launchApp.getClass();
                    this.payload_ = launchApp;
                    z();
                } else {
                    l2Var.j(launchApp);
                }
                this.payloadCase_ = 59;
                return this;
            }

            public Builder setNotifyBulkDataAvailable(Bulkdata.NotifyBulkDataAvailable notifyBulkDataAvailable) {
                l2<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> l2Var = this.notifyBulkDataAvailableBuilder_;
                if (l2Var == null) {
                    notifyBulkDataAvailable.getClass();
                    this.payload_ = notifyBulkDataAvailable;
                    z();
                } else {
                    l2Var.j(notifyBulkDataAvailable);
                }
                this.payloadCase_ = 186;
                return this;
            }

            public Builder setNotifyDeviceConfiguration(Device.NotifyDeviceConfiguration notifyDeviceConfiguration) {
                l2<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> l2Var = this.notifyDeviceConfigurationBuilder_;
                if (l2Var == null) {
                    notifyDeviceConfiguration.getClass();
                    this.payload_ = notifyDeviceConfiguration;
                    z();
                } else {
                    l2Var.j(notifyDeviceConfiguration);
                }
                this.payloadCase_ = 25;
                return this;
            }

            public Builder setNotifyDeviceInformation(Device.NotifyDeviceInformation notifyDeviceInformation) {
                l2<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> l2Var = this.notifyDeviceInformationBuilder_;
                if (l2Var == null) {
                    notifyDeviceInformation.getClass();
                    this.payload_ = notifyDeviceInformation;
                    z();
                } else {
                    l2Var.j(notifyDeviceInformation);
                }
                this.payloadCase_ = 27;
                return this;
            }

            public Builder setOverrideAssistant(Device.OverrideAssistant overrideAssistant) {
                l2<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> l2Var = this.overrideAssistantBuilder_;
                if (l2Var == null) {
                    overrideAssistant.getClass();
                    this.payload_ = overrideAssistant;
                    z();
                } else {
                    l2Var.j(overrideAssistant);
                }
                this.payloadCase_ = 22;
                return this;
            }

            public Builder setPushMetrics(Metrics.PushMetrics pushMetrics) {
                l2<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> l2Var = this.pushMetricsBuilder_;
                if (l2Var == null) {
                    pushMetrics.getClass();
                    this.payload_ = pushMetrics;
                    z();
                } else {
                    l2Var.j(pushMetrics);
                }
                this.payloadCase_ = 120;
                return this;
            }

            public Builder setRemoveDevice(System.RemoveDevice removeDevice) {
                l2<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> l2Var = this.removeDeviceBuilder_;
                if (l2Var == null) {
                    removeDevice.getClass();
                    this.payload_ = removeDevice;
                    z();
                } else {
                    l2Var.j(removeDevice);
                }
                this.payloadCase_ = 56;
                return this;
            }

            public Builder setRequestBulkDataTransfer(Bulkdata.RequestBulkDataTransfer requestBulkDataTransfer) {
                l2<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> l2Var = this.requestBulkDataTransferBuilder_;
                if (l2Var == null) {
                    requestBulkDataTransfer.getClass();
                    this.payload_ = requestBulkDataTransfer;
                    z();
                } else {
                    l2Var.j(requestBulkDataTransfer);
                }
                this.payloadCase_ = 182;
                return this;
            }

            public Builder setResetCachedComponent(Firmware.ResetCachedComponent resetCachedComponent) {
                l2<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> l2Var = this.resetCachedComponentBuilder_;
                if (l2Var == null) {
                    resetCachedComponent.getClass();
                    this.payload_ = resetCachedComponent;
                    z();
                } else {
                    l2Var.j(resetCachedComponent);
                }
                this.payloadCase_ = 93;
                return this;
            }

            public Builder setResetConnection(System.ResetConnection resetConnection) {
                l2<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> l2Var = this.resetConnectionBuilder_;
                if (l2Var == null) {
                    resetConnection.getClass();
                    this.payload_ = resetConnection;
                    z();
                } else {
                    l2Var.j(resetConnection);
                }
                this.payloadCase_ = 51;
                return this;
            }

            public Builder setResponse(Response response) {
                l2<Response, Response.Builder, ResponseOrBuilder> l2Var = this.responseBuilder_;
                if (l2Var == null) {
                    response.getClass();
                    this.payload_ = response;
                    z();
                } else {
                    l2Var.j(response);
                }
                this.payloadCase_ = 9;
                return this;
            }

            public Builder setSetLocale(System.SetLocale setLocale) {
                l2<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> l2Var = this.setLocaleBuilder_;
                if (l2Var == null) {
                    setLocale.getClass();
                    this.payload_ = setLocale;
                    z();
                } else {
                    l2Var.j(setLocale);
                }
                this.payloadCase_ = 58;
                return this;
            }

            public Builder setSetState(StateOuterClass.SetState setState) {
                l2<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> l2Var = this.setStateBuilder_;
                if (l2Var == null) {
                    setState.getClass();
                    this.payload_ = setState;
                    z();
                } else {
                    l2Var.j(setState);
                }
                this.payloadCase_ = 101;
                return this;
            }

            public Builder setStartSetup(Device.StartSetup startSetup) {
                l2<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> l2Var = this.startSetupBuilder_;
                if (l2Var == null) {
                    startSetup.getClass();
                    this.payload_ = startSetup;
                    z();
                } else {
                    l2Var.j(startSetup);
                }
                this.payloadCase_ = 23;
                return this;
            }

            public Builder setStopBulkDataTransfer(Bulkdata.StopBulkDataTransfer stopBulkDataTransfer) {
                l2<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> l2Var = this.stopBulkDataTransferBuilder_;
                if (l2Var == null) {
                    stopBulkDataTransfer.getClass();
                    this.payload_ = stopBulkDataTransfer;
                    z();
                } else {
                    l2Var.j(stopBulkDataTransfer);
                }
                this.payloadCase_ = 185;
                return this;
            }

            public Builder setSwitchCurrentUser(System.SwitchCurrentUser switchCurrentUser) {
                l2<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> l2Var = this.switchCurrentUserBuilder_;
                if (l2Var == null) {
                    switchCurrentUser.getClass();
                    this.payload_ = switchCurrentUser;
                    z();
                } else {
                    l2Var.j(switchCurrentUser);
                }
                this.payloadCase_ = 53;
                return this;
            }

            public Builder setSwitchTransport(Transport.SwitchTransport switchTransport) {
                l2<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> l2Var = this.switchTransportBuilder_;
                if (l2Var == null) {
                    switchTransport.getClass();
                    this.payload_ = switchTransport;
                    z();
                } else {
                    l2Var.j(switchTransport);
                }
                this.payloadCase_ = 31;
                return this;
            }

            public Builder setSynchronizeSettings(System.SynchronizeSettings synchronizeSettings) {
                l2<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> l2Var = this.synchronizeSettingsBuilder_;
                if (l2Var == null) {
                    synchronizeSettings.getClass();
                    this.payload_ = synchronizeSettings;
                    z();
                } else {
                    l2Var.j(synchronizeSettings);
                }
                this.payloadCase_ = 50;
                return this;
            }

            public Builder setSynchronizeState(StateOuterClass.SynchronizeState synchronizeState) {
                l2<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> l2Var = this.synchronizeStateBuilder_;
                if (l2Var == null) {
                    synchronizeState.getClass();
                    this.payload_ = synchronizeState;
                    z();
                } else {
                    l2Var.j(synchronizeState);
                }
                this.payloadCase_ = 102;
                return this;
            }

            public Builder setUpdateComponentSegment(Firmware.UpdateComponentSegment updateComponentSegment) {
                l2<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> l2Var = this.updateComponentSegmentBuilder_;
                if (l2Var == null) {
                    updateComponentSegment.getClass();
                    this.payload_ = updateComponentSegment;
                    z();
                } else {
                    l2Var.j(updateComponentSegment);
                }
                this.payloadCase_ = 94;
                return this;
            }

            public Builder setUpdateDeviceInformation(Device.UpdateDeviceInformation updateDeviceInformation) {
                l2<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> l2Var = this.updateDeviceInformationBuilder_;
                if (l2Var == null) {
                    updateDeviceInformation.getClass();
                    this.payload_ = updateDeviceInformation;
                    z();
                } else {
                    l2Var.j(updateDeviceInformation);
                }
                this.payloadCase_ = 26;
                return this;
            }

            public Builder setUpdateMetricsMap(Metrics.UpdateMetricsMap updateMetricsMap) {
                l2<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> l2Var = this.updateMetricsMapBuilder_;
                if (l2Var == null) {
                    updateMetricsMap.getClass();
                    this.payload_ = updateMetricsMap;
                    z();
                } else {
                    l2Var.j(updateMetricsMap);
                }
                this.payloadCase_ = 121;
                return this;
            }

            public Builder setUpgradeTransport(Transport.UpgradeTransport upgradeTransport) {
                l2<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> l2Var = this.upgradeTransportBuilder_;
                if (l2Var == null) {
                    upgradeTransport.getClass();
                    this.payload_ = upgradeTransport;
                    z();
                } else {
                    l2Var.j(upgradeTransport);
                }
                this.payloadCase_ = 30;
                return this;
            }

            private Builder() {
                this.payloadCase_ = 0;
                this.command_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3229addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ControlEnvelope m3231build() throws v2 {
                ControlEnvelope controlEnvelopeM3233buildPartial = m3233buildPartial();
                if (controlEnvelopeM3233buildPartial.isInitialized()) {
                    return controlEnvelopeM3233buildPartial;
                }
                throw com.google.protobuf.a.a.k(controlEnvelopeM3233buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ControlEnvelope m3233buildPartial() {
                ControlEnvelope controlEnvelope = new ControlEnvelope(this);
                controlEnvelope.command_ = this.command_;
                if (this.payloadCase_ == 9) {
                    l2<Response, Response.Builder, ResponseOrBuilder> l2Var = this.responseBuilder_;
                    if (l2Var == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var.b();
                    }
                }
                if (this.payloadCase_ == 51) {
                    l2<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> l2Var2 = this.resetConnectionBuilder_;
                    if (l2Var2 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var2.b();
                    }
                }
                if (this.payloadCase_ == 50) {
                    l2<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> l2Var3 = this.synchronizeSettingsBuilder_;
                    if (l2Var3 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var3.b();
                    }
                }
                if (this.payloadCase_ == 55) {
                    l2<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> l2Var4 = this.keepAliveBuilder_;
                    if (l2Var4 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var4.b();
                    }
                }
                if (this.payloadCase_ == 56) {
                    l2<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> l2Var5 = this.removeDeviceBuilder_;
                    if (l2Var5 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var5.b();
                    }
                }
                if (this.payloadCase_ == 52) {
                    l2<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> l2Var6 = this.getUsersBuilder_;
                    if (l2Var6 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var6.b();
                    }
                }
                if (this.payloadCase_ == 54) {
                    l2<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> l2Var7 = this.getCurrentUserBuilder_;
                    if (l2Var7 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var7.b();
                    }
                }
                if (this.payloadCase_ == 53) {
                    l2<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> l2Var8 = this.switchCurrentUserBuilder_;
                    if (l2Var8 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var8.b();
                    }
                }
                if (this.payloadCase_ == 57) {
                    l2<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> l2Var9 = this.getLocalesBuilder_;
                    if (l2Var9 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var9.b();
                    }
                }
                if (this.payloadCase_ == 58) {
                    l2<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> l2Var10 = this.setLocaleBuilder_;
                    if (l2Var10 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var10.b();
                    }
                }
                if (this.payloadCase_ == 59) {
                    l2<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> l2Var11 = this.launchAppBuilder_;
                    if (l2Var11 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var11.b();
                    }
                }
                if (this.payloadCase_ == 30) {
                    l2<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> l2Var12 = this.upgradeTransportBuilder_;
                    if (l2Var12 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var12.b();
                    }
                }
                if (this.payloadCase_ == 31) {
                    l2<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> l2Var13 = this.switchTransportBuilder_;
                    if (l2Var13 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var13.b();
                    }
                }
                if (this.payloadCase_ == 103) {
                    l2<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> l2Var14 = this.getCentralInformationBuilder_;
                    if (l2Var14 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var14.b();
                    }
                }
                if (this.payloadCase_ == 20) {
                    l2<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> l2Var15 = this.getDeviceInformationBuilder_;
                    if (l2Var15 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var15.b();
                    }
                }
                if (this.payloadCase_ == 21) {
                    l2<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> l2Var16 = this.getDeviceConfigurationBuilder_;
                    if (l2Var16 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var16.b();
                    }
                }
                if (this.payloadCase_ == 22) {
                    l2<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> l2Var17 = this.overrideAssistantBuilder_;
                    if (l2Var17 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var17.b();
                    }
                }
                if (this.payloadCase_ == 23) {
                    l2<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> l2Var18 = this.startSetupBuilder_;
                    if (l2Var18 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var18.b();
                    }
                }
                if (this.payloadCase_ == 24) {
                    l2<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> l2Var19 = this.completeSetupBuilder_;
                    if (l2Var19 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var19.b();
                    }
                }
                if (this.payloadCase_ == 25) {
                    l2<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> l2Var20 = this.notifyDeviceConfigurationBuilder_;
                    if (l2Var20 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var20.b();
                    }
                }
                if (this.payloadCase_ == 26) {
                    l2<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> l2Var21 = this.updateDeviceInformationBuilder_;
                    if (l2Var21 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var21.b();
                    }
                }
                if (this.payloadCase_ == 27) {
                    l2<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> l2Var22 = this.notifyDeviceInformationBuilder_;
                    if (l2Var22 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var22.b();
                    }
                }
                if (this.payloadCase_ == 28) {
                    l2<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> l2Var23 = this.getDeviceFeaturesBuilder_;
                    if (l2Var23 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var23.b();
                    }
                }
                if (this.payloadCase_ == 90) {
                    l2<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> l2Var24 = this.getFirmwareInformationBuilder_;
                    if (l2Var24 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var24.b();
                    }
                }
                if (this.payloadCase_ == 92) {
                    l2<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> l2Var25 = this.getCachedComponentBuilder_;
                    if (l2Var25 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var25.b();
                    }
                }
                if (this.payloadCase_ == 93) {
                    l2<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> l2Var26 = this.resetCachedComponentBuilder_;
                    if (l2Var26 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var26.b();
                    }
                }
                if (this.payloadCase_ == 94) {
                    l2<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> l2Var27 = this.updateComponentSegmentBuilder_;
                    if (l2Var27 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var27.b();
                    }
                }
                if (this.payloadCase_ == 95) {
                    l2<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> l2Var28 = this.applyFirmwareBuilder_;
                    if (l2Var28 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var28.b();
                    }
                }
                if (this.payloadCase_ == 91) {
                    l2<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> l2Var29 = this.getFirmwareUpdatePreferencesBuilder_;
                    if (l2Var29 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var29.b();
                    }
                }
                if (this.payloadCase_ == 120) {
                    l2<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> l2Var30 = this.pushMetricsBuilder_;
                    if (l2Var30 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var30.b();
                    }
                }
                if (this.payloadCase_ == 121) {
                    l2<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> l2Var31 = this.updateMetricsMapBuilder_;
                    if (l2Var31 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var31.b();
                    }
                }
                if (this.payloadCase_ == 100) {
                    l2<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> l2Var32 = this.getStateBuilder_;
                    if (l2Var32 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var32.b();
                    }
                }
                if (this.payloadCase_ == 101) {
                    l2<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> l2Var33 = this.setStateBuilder_;
                    if (l2Var33 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var33.b();
                    }
                }
                if (this.payloadCase_ == 102) {
                    l2<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> l2Var34 = this.synchronizeStateBuilder_;
                    if (l2Var34 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var34.b();
                    }
                }
                if (this.payloadCase_ == 180) {
                    l2<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> l2Var35 = this.getBulkDataManifestBuilder_;
                    if (l2Var35 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var35.b();
                    }
                }
                if (this.payloadCase_ == 181) {
                    l2<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> l2Var36 = this.bulkDataManifestEntryBuilder_;
                    if (l2Var36 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var36.b();
                    }
                }
                if (this.payloadCase_ == 182) {
                    l2<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> l2Var37 = this.requestBulkDataTransferBuilder_;
                    if (l2Var37 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var37.b();
                    }
                }
                if (this.payloadCase_ == 183) {
                    l2<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> l2Var38 = this.bulkDataTransferStartBuilder_;
                    if (l2Var38 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var38.b();
                    }
                }
                if (this.payloadCase_ == 184) {
                    l2<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> l2Var39 = this.bulkDataTransferCompleteBuilder_;
                    if (l2Var39 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var39.b();
                    }
                }
                if (this.payloadCase_ == 185) {
                    l2<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> l2Var40 = this.stopBulkDataTransferBuilder_;
                    if (l2Var40 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var40.b();
                    }
                }
                if (this.payloadCase_ == 186) {
                    l2<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> l2Var41 = this.notifyBulkDataAvailableBuilder_;
                    if (l2Var41 == null) {
                        controlEnvelope.payload_ = this.payload_;
                    } else {
                        controlEnvelope.payload_ = l2Var41.b();
                    }
                }
                controlEnvelope.payloadCase_ = this.payloadCase_;
                y();
                return controlEnvelope;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3239clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ControlEnvelope mo3223getDefaultInstanceForType() {
                return ControlEnvelope.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3259setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3261setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3263setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3242clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3257mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3237clear() {
                super.clear();
                this.command_ = 0;
                l2<Response, Response.Builder, ResponseOrBuilder> l2Var = this.responseBuilder_;
                if (l2Var != null) {
                    l2Var.c();
                }
                l2<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> l2Var2 = this.resetConnectionBuilder_;
                if (l2Var2 != null) {
                    l2Var2.c();
                }
                l2<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> l2Var3 = this.synchronizeSettingsBuilder_;
                if (l2Var3 != null) {
                    l2Var3.c();
                }
                l2<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> l2Var4 = this.keepAliveBuilder_;
                if (l2Var4 != null) {
                    l2Var4.c();
                }
                l2<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> l2Var5 = this.removeDeviceBuilder_;
                if (l2Var5 != null) {
                    l2Var5.c();
                }
                l2<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> l2Var6 = this.getUsersBuilder_;
                if (l2Var6 != null) {
                    l2Var6.c();
                }
                l2<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> l2Var7 = this.getCurrentUserBuilder_;
                if (l2Var7 != null) {
                    l2Var7.c();
                }
                l2<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> l2Var8 = this.switchCurrentUserBuilder_;
                if (l2Var8 != null) {
                    l2Var8.c();
                }
                l2<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> l2Var9 = this.getLocalesBuilder_;
                if (l2Var9 != null) {
                    l2Var9.c();
                }
                l2<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> l2Var10 = this.setLocaleBuilder_;
                if (l2Var10 != null) {
                    l2Var10.c();
                }
                l2<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> l2Var11 = this.launchAppBuilder_;
                if (l2Var11 != null) {
                    l2Var11.c();
                }
                l2<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> l2Var12 = this.upgradeTransportBuilder_;
                if (l2Var12 != null) {
                    l2Var12.c();
                }
                l2<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> l2Var13 = this.switchTransportBuilder_;
                if (l2Var13 != null) {
                    l2Var13.c();
                }
                l2<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> l2Var14 = this.getCentralInformationBuilder_;
                if (l2Var14 != null) {
                    l2Var14.c();
                }
                l2<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> l2Var15 = this.getDeviceInformationBuilder_;
                if (l2Var15 != null) {
                    l2Var15.c();
                }
                l2<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> l2Var16 = this.getDeviceConfigurationBuilder_;
                if (l2Var16 != null) {
                    l2Var16.c();
                }
                l2<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> l2Var17 = this.overrideAssistantBuilder_;
                if (l2Var17 != null) {
                    l2Var17.c();
                }
                l2<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> l2Var18 = this.startSetupBuilder_;
                if (l2Var18 != null) {
                    l2Var18.c();
                }
                l2<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> l2Var19 = this.completeSetupBuilder_;
                if (l2Var19 != null) {
                    l2Var19.c();
                }
                l2<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> l2Var20 = this.notifyDeviceConfigurationBuilder_;
                if (l2Var20 != null) {
                    l2Var20.c();
                }
                l2<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> l2Var21 = this.updateDeviceInformationBuilder_;
                if (l2Var21 != null) {
                    l2Var21.c();
                }
                l2<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> l2Var22 = this.notifyDeviceInformationBuilder_;
                if (l2Var22 != null) {
                    l2Var22.c();
                }
                l2<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> l2Var23 = this.getDeviceFeaturesBuilder_;
                if (l2Var23 != null) {
                    l2Var23.c();
                }
                l2<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> l2Var24 = this.getFirmwareInformationBuilder_;
                if (l2Var24 != null) {
                    l2Var24.c();
                }
                l2<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> l2Var25 = this.getCachedComponentBuilder_;
                if (l2Var25 != null) {
                    l2Var25.c();
                }
                l2<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> l2Var26 = this.resetCachedComponentBuilder_;
                if (l2Var26 != null) {
                    l2Var26.c();
                }
                l2<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> l2Var27 = this.updateComponentSegmentBuilder_;
                if (l2Var27 != null) {
                    l2Var27.c();
                }
                l2<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> l2Var28 = this.applyFirmwareBuilder_;
                if (l2Var28 != null) {
                    l2Var28.c();
                }
                l2<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> l2Var29 = this.getFirmwareUpdatePreferencesBuilder_;
                if (l2Var29 != null) {
                    l2Var29.c();
                }
                l2<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> l2Var30 = this.pushMetricsBuilder_;
                if (l2Var30 != null) {
                    l2Var30.c();
                }
                l2<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> l2Var31 = this.updateMetricsMapBuilder_;
                if (l2Var31 != null) {
                    l2Var31.c();
                }
                l2<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> l2Var32 = this.getStateBuilder_;
                if (l2Var32 != null) {
                    l2Var32.c();
                }
                l2<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> l2Var33 = this.setStateBuilder_;
                if (l2Var33 != null) {
                    l2Var33.c();
                }
                l2<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> l2Var34 = this.synchronizeStateBuilder_;
                if (l2Var34 != null) {
                    l2Var34.c();
                }
                l2<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> l2Var35 = this.getBulkDataManifestBuilder_;
                if (l2Var35 != null) {
                    l2Var35.c();
                }
                l2<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> l2Var36 = this.bulkDataManifestEntryBuilder_;
                if (l2Var36 != null) {
                    l2Var36.c();
                }
                l2<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> l2Var37 = this.requestBulkDataTransferBuilder_;
                if (l2Var37 != null) {
                    l2Var37.c();
                }
                l2<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> l2Var38 = this.bulkDataTransferStartBuilder_;
                if (l2Var38 != null) {
                    l2Var38.c();
                }
                l2<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> l2Var39 = this.bulkDataTransferCompleteBuilder_;
                if (l2Var39 != null) {
                    l2Var39.c();
                }
                l2<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> l2Var40 = this.stopBulkDataTransferBuilder_;
                if (l2Var40 != null) {
                    l2Var40.c();
                }
                l2<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> l2Var41 = this.notifyBulkDataAvailableBuilder_;
                if (l2Var41 != null) {
                    l2Var41.c();
                }
                this.payloadCase_ = 0;
                this.payload_ = null;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.payloadCase_ = 0;
                this.command_ = 0;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3248clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3252mergeFrom(h1 h1Var) {
                if (h1Var instanceof ControlEnvelope) {
                    return mergeFrom((ControlEnvelope) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setApplyFirmware(Firmware.ApplyFirmware.Builder builder) {
                l2<Firmware.ApplyFirmware, Firmware.ApplyFirmware.Builder, Firmware.ApplyFirmwareOrBuilder> l2Var = this.applyFirmwareBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4340build();
                    z();
                } else {
                    l2Var.j(builder.m4340build());
                }
                this.payloadCase_ = 95;
                return this;
            }

            public Builder setBulkDataManifestEntry(Bulkdata.BulkDataManifestEntry.Builder builder) {
                l2<Bulkdata.BulkDataManifestEntry, Bulkdata.BulkDataManifestEntry.Builder, Bulkdata.BulkDataManifestEntryOrBuilder> l2Var = this.bulkDataManifestEntryBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3319build();
                    z();
                } else {
                    l2Var.j(builder.m3319build());
                }
                this.payloadCase_ = 181;
                return this;
            }

            public Builder setBulkDataTransferComplete(Bulkdata.BulkDataTransferComplete.Builder builder) {
                l2<Bulkdata.BulkDataTransferComplete, Bulkdata.BulkDataTransferComplete.Builder, Bulkdata.BulkDataTransferCompleteOrBuilder> l2Var = this.bulkDataTransferCompleteBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3361build();
                    z();
                } else {
                    l2Var.j(builder.m3361build());
                }
                this.payloadCase_ = 184;
                return this;
            }

            public Builder setBulkDataTransferStart(Bulkdata.BulkDataTransferStart.Builder builder) {
                l2<Bulkdata.BulkDataTransferStart, Bulkdata.BulkDataTransferStart.Builder, Bulkdata.BulkDataTransferStartOrBuilder> l2Var = this.bulkDataTransferStartBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3403build();
                    z();
                } else {
                    l2Var.j(builder.m3403build());
                }
                this.payloadCase_ = 183;
                return this;
            }

            public Builder setCompleteSetup(Device.CompleteSetup.Builder builder) {
                l2<Device.CompleteSetup, Device.CompleteSetup.Builder, Device.CompleteSetupOrBuilder> l2Var = this.completeSetupBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3701build();
                    z();
                } else {
                    l2Var.j(builder.m3701build());
                }
                this.payloadCase_ = 24;
                return this;
            }

            public Builder setGetBulkDataManifest(Bulkdata.GetBulkDataManifest.Builder builder) {
                l2<Bulkdata.GetBulkDataManifest, Bulkdata.GetBulkDataManifest.Builder, Bulkdata.GetBulkDataManifestOrBuilder> l2Var = this.getBulkDataManifestBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3445build();
                    z();
                } else {
                    l2Var.j(builder.m3445build());
                }
                this.payloadCase_ = 180;
                return this;
            }

            public Builder setGetCachedComponent(Firmware.GetCachedComponent.Builder builder) {
                l2<Firmware.GetCachedComponent, Firmware.GetCachedComponent.Builder, Firmware.GetCachedComponentOrBuilder> l2Var = this.getCachedComponentBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4509build();
                    z();
                } else {
                    l2Var.j(builder.m4509build());
                }
                this.payloadCase_ = 92;
                return this;
            }

            public Builder setGetCentralInformation(Central.GetCentralInformation.Builder builder) {
                l2<Central.GetCentralInformation, Central.GetCentralInformation.Builder, Central.GetCentralInformationOrBuilder> l2Var = this.getCentralInformationBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3655build();
                    z();
                } else {
                    l2Var.j(builder.m3655build());
                }
                this.payloadCase_ = 103;
                return this;
            }

            public Builder setGetCurrentUser(System.GetCurrentUser.Builder builder) {
                l2<System.GetCurrentUser, System.GetCurrentUser.Builder, System.GetCurrentUserOrBuilder> l2Var = this.getCurrentUserBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5566build();
                    z();
                } else {
                    l2Var.j(builder.m5566build());
                }
                this.payloadCase_ = 54;
                return this;
            }

            public Builder setGetDeviceConfiguration(Device.GetDeviceConfiguration.Builder builder) {
                l2<Device.GetDeviceConfiguration, Device.GetDeviceConfiguration.Builder, Device.GetDeviceConfigurationOrBuilder> l2Var = this.getDeviceConfigurationBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3996build();
                    z();
                } else {
                    l2Var.j(builder.m3996build());
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder setGetDeviceFeatures(Device.GetDeviceFeatures.Builder builder) {
                l2<Device.GetDeviceFeatures, Device.GetDeviceFeatures.Builder, Device.GetDeviceFeaturesOrBuilder> l2Var = this.getDeviceFeaturesBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4038build();
                    z();
                } else {
                    l2Var.j(builder.m4038build());
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder setGetDeviceInformation(Device.GetDeviceInformation.Builder builder) {
                l2<Device.GetDeviceInformation, Device.GetDeviceInformation.Builder, Device.GetDeviceInformationOrBuilder> l2Var = this.getDeviceInformationBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4080build();
                    z();
                } else {
                    l2Var.j(builder.m4080build());
                }
                this.payloadCase_ = 20;
                return this;
            }

            public Builder setGetFirmwareInformation(Firmware.GetFirmwareInformation.Builder builder) {
                l2<Firmware.GetFirmwareInformation, Firmware.GetFirmwareInformation.Builder, Firmware.GetFirmwareInformationOrBuilder> l2Var = this.getFirmwareInformationBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4551build();
                    z();
                } else {
                    l2Var.j(builder.m4551build());
                }
                this.payloadCase_ = 90;
                return this;
            }

            public Builder setGetFirmwareUpdatePreferences(Firmware.GetFirmwareUpdatePreferences.Builder builder) {
                l2<Firmware.GetFirmwareUpdatePreferences, Firmware.GetFirmwareUpdatePreferences.Builder, Firmware.GetFirmwareUpdatePreferencesOrBuilder> l2Var = this.getFirmwareUpdatePreferencesBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4593build();
                    z();
                } else {
                    l2Var.j(builder.m4593build());
                }
                this.payloadCase_ = 91;
                return this;
            }

            public Builder setGetLocales(System.GetLocales.Builder builder) {
                l2<System.GetLocales, System.GetLocales.Builder, System.GetLocalesOrBuilder> l2Var = this.getLocalesBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5608build();
                    z();
                } else {
                    l2Var.j(builder.m5608build());
                }
                this.payloadCase_ = 57;
                return this;
            }

            public Builder setGetState(StateOuterClass.GetState.Builder builder) {
                l2<StateOuterClass.GetState, StateOuterClass.GetState.Builder, StateOuterClass.GetStateOrBuilder> l2Var = this.getStateBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5392build();
                    z();
                } else {
                    l2Var.j(builder.m5392build());
                }
                this.payloadCase_ = 100;
                return this;
            }

            public Builder setGetUsers(System.GetUsers.Builder builder) {
                l2<System.GetUsers, System.GetUsers.Builder, System.GetUsersOrBuilder> l2Var = this.getUsersBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5650build();
                    z();
                } else {
                    l2Var.j(builder.m5650build());
                }
                this.payloadCase_ = 52;
                return this;
            }

            public Builder setKeepAlive(System.KeepAlive.Builder builder) {
                l2<System.KeepAlive, System.KeepAlive.Builder, System.KeepAliveOrBuilder> l2Var = this.keepAliveBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5692build();
                    z();
                } else {
                    l2Var.j(builder.m5692build());
                }
                this.payloadCase_ = 55;
                return this;
            }

            public Builder setLaunchApp(System.LaunchApp.Builder builder) {
                l2<System.LaunchApp, System.LaunchApp.Builder, System.LaunchAppOrBuilder> l2Var = this.launchAppBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5734build();
                    z();
                } else {
                    l2Var.j(builder.m5734build());
                }
                this.payloadCase_ = 59;
                return this;
            }

            public Builder setNotifyBulkDataAvailable(Bulkdata.NotifyBulkDataAvailable.Builder builder) {
                l2<Bulkdata.NotifyBulkDataAvailable, Bulkdata.NotifyBulkDataAvailable.Builder, Bulkdata.NotifyBulkDataAvailableOrBuilder> l2Var = this.notifyBulkDataAvailableBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3487build();
                    z();
                } else {
                    l2Var.j(builder.m3487build());
                }
                this.payloadCase_ = 186;
                return this;
            }

            public Builder setNotifyDeviceConfiguration(Device.NotifyDeviceConfiguration.Builder builder) {
                l2<Device.NotifyDeviceConfiguration, Device.NotifyDeviceConfiguration.Builder, Device.NotifyDeviceConfigurationOrBuilder> l2Var = this.notifyDeviceConfigurationBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4122build();
                    z();
                } else {
                    l2Var.j(builder.m4122build());
                }
                this.payloadCase_ = 25;
                return this;
            }

            public Builder setNotifyDeviceInformation(Device.NotifyDeviceInformation.Builder builder) {
                l2<Device.NotifyDeviceInformation, Device.NotifyDeviceInformation.Builder, Device.NotifyDeviceInformationOrBuilder> l2Var = this.notifyDeviceInformationBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4164build();
                    z();
                } else {
                    l2Var.j(builder.m4164build());
                }
                this.payloadCase_ = 27;
                return this;
            }

            public Builder setOverrideAssistant(Device.OverrideAssistant.Builder builder) {
                l2<Device.OverrideAssistant, Device.OverrideAssistant.Builder, Device.OverrideAssistantOrBuilder> l2Var = this.overrideAssistantBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4206build();
                    z();
                } else {
                    l2Var.j(builder.m4206build());
                }
                this.payloadCase_ = 22;
                return this;
            }

            public Builder setPushMetrics(Metrics.PushMetrics.Builder builder) {
                l2<Metrics.PushMetrics, Metrics.PushMetrics.Builder, Metrics.PushMetricsOrBuilder> l2Var = this.pushMetricsBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4866build();
                    z();
                } else {
                    l2Var.j(builder.m4866build());
                }
                this.payloadCase_ = 120;
                return this;
            }

            public Builder setRemoveDevice(System.RemoveDevice.Builder builder) {
                l2<System.RemoveDevice, System.RemoveDevice.Builder, System.RemoveDeviceOrBuilder> l2Var = this.removeDeviceBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5860build();
                    z();
                } else {
                    l2Var.j(builder.m5860build());
                }
                this.payloadCase_ = 56;
                return this;
            }

            public Builder setRequestBulkDataTransfer(Bulkdata.RequestBulkDataTransfer.Builder builder) {
                l2<Bulkdata.RequestBulkDataTransfer, Bulkdata.RequestBulkDataTransfer.Builder, Bulkdata.RequestBulkDataTransferOrBuilder> l2Var = this.requestBulkDataTransferBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3529build();
                    z();
                } else {
                    l2Var.j(builder.m3529build());
                }
                this.payloadCase_ = 182;
                return this;
            }

            public Builder setResetCachedComponent(Firmware.ResetCachedComponent.Builder builder) {
                l2<Firmware.ResetCachedComponent, Firmware.ResetCachedComponent.Builder, Firmware.ResetCachedComponentOrBuilder> l2Var = this.resetCachedComponentBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4635build();
                    z();
                } else {
                    l2Var.j(builder.m4635build());
                }
                this.payloadCase_ = 93;
                return this;
            }

            public Builder setResetConnection(System.ResetConnection.Builder builder) {
                l2<System.ResetConnection, System.ResetConnection.Builder, System.ResetConnectionOrBuilder> l2Var = this.resetConnectionBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5902build();
                    z();
                } else {
                    l2Var.j(builder.m5902build());
                }
                this.payloadCase_ = 51;
                return this;
            }

            public Builder setResponse(Response.Builder builder) {
                l2<Response, Response.Builder, ResponseOrBuilder> l2Var = this.responseBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3273build();
                    z();
                } else {
                    l2Var.j(builder.m3273build());
                }
                this.payloadCase_ = 9;
                return this;
            }

            public Builder setSetLocale(System.SetLocale.Builder builder) {
                l2<System.SetLocale, System.SetLocale.Builder, System.SetLocaleOrBuilder> l2Var = this.setLocaleBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5944build();
                    z();
                } else {
                    l2Var.j(builder.m5944build());
                }
                this.payloadCase_ = 58;
                return this;
            }

            public Builder setSetState(StateOuterClass.SetState.Builder builder) {
                l2<StateOuterClass.SetState, StateOuterClass.SetState.Builder, StateOuterClass.SetStateOrBuilder> l2Var = this.setStateBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5434build();
                    z();
                } else {
                    l2Var.j(builder.m5434build());
                }
                this.payloadCase_ = 101;
                return this;
            }

            public Builder setStartSetup(Device.StartSetup.Builder builder) {
                l2<Device.StartSetup, Device.StartSetup.Builder, Device.StartSetupOrBuilder> l2Var = this.startSetupBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4248build();
                    z();
                } else {
                    l2Var.j(builder.m4248build());
                }
                this.payloadCase_ = 23;
                return this;
            }

            public Builder setStopBulkDataTransfer(Bulkdata.StopBulkDataTransfer.Builder builder) {
                l2<Bulkdata.StopBulkDataTransfer, Bulkdata.StopBulkDataTransfer.Builder, Bulkdata.StopBulkDataTransferOrBuilder> l2Var = this.stopBulkDataTransferBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3571build();
                    z();
                } else {
                    l2Var.j(builder.m3571build());
                }
                this.payloadCase_ = 185;
                return this;
            }

            public Builder setSwitchCurrentUser(System.SwitchCurrentUser.Builder builder) {
                l2<System.SwitchCurrentUser, System.SwitchCurrentUser.Builder, System.SwitchCurrentUserOrBuilder> l2Var = this.switchCurrentUserBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5986build();
                    z();
                } else {
                    l2Var.j(builder.m5986build());
                }
                this.payloadCase_ = 53;
                return this;
            }

            public Builder setSwitchTransport(Transport.SwitchTransport.Builder builder) {
                l2<Transport.SwitchTransport, Transport.SwitchTransport.Builder, Transport.SwitchTransportOrBuilder> l2Var = this.switchTransportBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m6196build();
                    z();
                } else {
                    l2Var.j(builder.m6196build());
                }
                this.payloadCase_ = 31;
                return this;
            }

            public Builder setSynchronizeSettings(System.SynchronizeSettings.Builder builder) {
                l2<System.SynchronizeSettings, System.SynchronizeSettings.Builder, System.SynchronizeSettingsOrBuilder> l2Var = this.synchronizeSettingsBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m6028build();
                    z();
                } else {
                    l2Var.j(builder.m6028build());
                }
                this.payloadCase_ = 50;
                return this;
            }

            public Builder setSynchronizeState(StateOuterClass.SynchronizeState.Builder builder) {
                l2<StateOuterClass.SynchronizeState, StateOuterClass.SynchronizeState.Builder, StateOuterClass.SynchronizeStateOrBuilder> l2Var = this.synchronizeStateBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5518build();
                    z();
                } else {
                    l2Var.j(builder.m5518build());
                }
                this.payloadCase_ = 102;
                return this;
            }

            public Builder setUpdateComponentSegment(Firmware.UpdateComponentSegment.Builder builder) {
                l2<Firmware.UpdateComponentSegment, Firmware.UpdateComponentSegment.Builder, Firmware.UpdateComponentSegmentOrBuilder> l2Var = this.updateComponentSegmentBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4677build();
                    z();
                } else {
                    l2Var.j(builder.m4677build());
                }
                this.payloadCase_ = 94;
                return this;
            }

            public Builder setUpdateDeviceInformation(Device.UpdateDeviceInformation.Builder builder) {
                l2<Device.UpdateDeviceInformation, Device.UpdateDeviceInformation.Builder, Device.UpdateDeviceInformationOrBuilder> l2Var = this.updateDeviceInformationBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4290build();
                    z();
                } else {
                    l2Var.j(builder.m4290build());
                }
                this.payloadCase_ = 26;
                return this;
            }

            public Builder setUpdateMetricsMap(Metrics.UpdateMetricsMap.Builder builder) {
                l2<Metrics.UpdateMetricsMap, Metrics.UpdateMetricsMap.Builder, Metrics.UpdateMetricsMapOrBuilder> l2Var = this.updateMetricsMapBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4908build();
                    z();
                } else {
                    l2Var.j(builder.m4908build());
                }
                this.payloadCase_ = 121;
                return this;
            }

            public Builder setUpgradeTransport(Transport.UpgradeTransport.Builder builder) {
                l2<Transport.UpgradeTransport, Transport.UpgradeTransport.Builder, Transport.UpgradeTransportOrBuilder> l2Var = this.upgradeTransportBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m6238build();
                    z();
                } else {
                    l2Var.j(builder.m6238build());
                }
                this.payloadCase_ = 30;
                return this;
            }

            public Builder mergeFrom(ControlEnvelope controlEnvelope) {
                if (controlEnvelope == ControlEnvelope.getDefaultInstance()) {
                    return this;
                }
                if (controlEnvelope.command_ != 0) {
                    setCommandValue(controlEnvelope.getCommandValue());
                }
                switch (a.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$ControlEnvelope$PayloadCase[controlEnvelope.getPayloadCase().ordinal()]) {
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
                    case TEMPERATURE_VALUE_OUT_OF_RANGE_VALUE:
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
                m3257mergeUnknownFields(controlEnvelope.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3254mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            switch (iL) {
                                case 0:
                                    break;
                                case 8:
                                    this.command_ = kVar.u();
                                    continue;
                                case 74:
                                    kVar.C(g0().e(), zVar);
                                    this.payloadCase_ = 9;
                                    continue;
                                case 162:
                                    kVar.C(P().e(), zVar);
                                    this.payloadCase_ = 20;
                                    continue;
                                case 170:
                                    kVar.C(N().e(), zVar);
                                    this.payloadCase_ = 21;
                                    continue;
                                case 178:
                                    kVar.C(a0().e(), zVar);
                                    this.payloadCase_ = 22;
                                    continue;
                                case 186:
                                    kVar.C(j0().e(), zVar);
                                    this.payloadCase_ = 23;
                                    continue;
                                case 194:
                                    kVar.C(G().e(), zVar);
                                    this.payloadCase_ = 24;
                                    continue;
                                case 202:
                                    kVar.C(Y().e(), zVar);
                                    this.payloadCase_ = 25;
                                    continue;
                                case 210:
                                    kVar.C(q0().e(), zVar);
                                    this.payloadCase_ = 26;
                                    continue;
                                case 218:
                                    kVar.C(Z().e(), zVar);
                                    this.payloadCase_ = 27;
                                    continue;
                                case 226:
                                    kVar.C(O().e(), zVar);
                                    this.payloadCase_ = 28;
                                    continue;
                                case 242:
                                    kVar.C(s0().e(), zVar);
                                    this.payloadCase_ = 30;
                                    continue;
                                case 250:
                                    kVar.C(m0().e(), zVar);
                                    this.payloadCase_ = 31;
                                    continue;
                                case 402:
                                    kVar.C(n0().e(), zVar);
                                    this.payloadCase_ = 50;
                                    continue;
                                case 410:
                                    kVar.C(f0().e(), zVar);
                                    this.payloadCase_ = 51;
                                    continue;
                                case 418:
                                    kVar.C(U().e(), zVar);
                                    this.payloadCase_ = 52;
                                    continue;
                                case 426:
                                    kVar.C(l0().e(), zVar);
                                    this.payloadCase_ = 53;
                                    continue;
                                case 434:
                                    kVar.C(M().e(), zVar);
                                    this.payloadCase_ = 54;
                                    continue;
                                case 442:
                                    kVar.C(V().e(), zVar);
                                    this.payloadCase_ = 55;
                                    continue;
                                case RecyclerViewConstants.AFFILIATION_ITEM /* 450 */:
                                    kVar.C(c0().e(), zVar);
                                    this.payloadCase_ = 56;
                                    continue;
                                case 458:
                                    kVar.C(S().e(), zVar);
                                    this.payloadCase_ = 57;
                                    continue;
                                case 466:
                                    kVar.C(h0().e(), zVar);
                                    this.payloadCase_ = 58;
                                    continue;
                                case 474:
                                    kVar.C(W().e(), zVar);
                                    this.payloadCase_ = 59;
                                    continue;
                                case 722:
                                    kVar.C(Q().e(), zVar);
                                    this.payloadCase_ = 90;
                                    continue;
                                case 730:
                                    kVar.C(R().e(), zVar);
                                    this.payloadCase_ = 91;
                                    continue;
                                case 738:
                                    kVar.C(J().e(), zVar);
                                    this.payloadCase_ = 92;
                                    continue;
                                case 746:
                                    kVar.C(e0().e(), zVar);
                                    this.payloadCase_ = 93;
                                    continue;
                                case 754:
                                    kVar.C(p0().e(), zVar);
                                    this.payloadCase_ = 94;
                                    continue;
                                case 762:
                                    kVar.C(C().e(), zVar);
                                    this.payloadCase_ = 95;
                                    continue;
                                case 802:
                                    kVar.C(T().e(), zVar);
                                    this.payloadCase_ = 100;
                                    continue;
                                case 810:
                                    kVar.C(i0().e(), zVar);
                                    this.payloadCase_ = 101;
                                    continue;
                                case 818:
                                    kVar.C(o0().e(), zVar);
                                    this.payloadCase_ = 102;
                                    continue;
                                case 826:
                                    kVar.C(L().e(), zVar);
                                    this.payloadCase_ = 103;
                                    continue;
                                case 962:
                                    kVar.C(b0().e(), zVar);
                                    this.payloadCase_ = 120;
                                    continue;
                                case 970:
                                    kVar.C(r0().e(), zVar);
                                    this.payloadCase_ = 121;
                                    continue;
                                case 1442:
                                    kVar.C(I().e(), zVar);
                                    this.payloadCase_ = 180;
                                    continue;
                                case 1450:
                                    kVar.C(D().e(), zVar);
                                    this.payloadCase_ = 181;
                                    continue;
                                case 1458:
                                    kVar.C(d0().e(), zVar);
                                    this.payloadCase_ = 182;
                                    continue;
                                case 1466:
                                    kVar.C(F().e(), zVar);
                                    this.payloadCase_ = 183;
                                    continue;
                                case 1474:
                                    kVar.C(E().e(), zVar);
                                    this.payloadCase_ = 184;
                                    continue;
                                case 1482:
                                    kVar.C(k0().e(), zVar);
                                    this.payloadCase_ = 185;
                                    continue;
                                case 1490:
                                    kVar.C(X().e(), zVar);
                                    this.payloadCase_ = 186;
                                    continue;
                                default:
                                    if (!super.A(kVar, zVar, iL)) {
                                        break;
                                    }
                                    break;
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private ControlEnvelope(k0.b<?> bVar) {
            super(bVar);
            this.payloadCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ControlEnvelope controlEnvelope) {
            return DEFAULT_INSTANCE.m3227toBuilder().mergeFrom(controlEnvelope);
        }

        public static ControlEnvelope parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ControlEnvelope) PARSER.l(byteBuffer, zVar);
        }

        public static ControlEnvelope parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static ControlEnvelope parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ControlEnvelope) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ControlEnvelopeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ControlEnvelope mo3223getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3225newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3227toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static ControlEnvelope parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ControlEnvelope) PARSER.b(jVar, zVar);
        }

        private ControlEnvelope() {
            this.payloadCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.command_ = 0;
        }

        public static ControlEnvelope parseFrom(byte[] bArr) throws n0 {
            return (ControlEnvelope) PARSER.a(bArr);
        }

        public static ControlEnvelope parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ControlEnvelope) PARSER.m(bArr, zVar);
        }

        public static ControlEnvelope parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static ControlEnvelope parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static ControlEnvelope parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static ControlEnvelope parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface ControlEnvelopeOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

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

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3223getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3223getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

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

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        Device.OverrideAssistant getOverrideAssistant();

        Device.OverrideAssistantOrBuilder getOverrideAssistantOrBuilder();

        ControlEnvelope.PayloadCase getPayloadCase();

        Metrics.PushMetrics getPushMetrics();

        Metrics.PushMetricsOrBuilder getPushMetricsOrBuilder();

        System.RemoveDevice getRemoveDevice();

        System.RemoveDeviceOrBuilder getRemoveDeviceOrBuilder();

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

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

        /* synthetic */ x2 getUnknownFields();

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

        /* synthetic */ boolean hasField(q.g gVar);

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

        /* synthetic */ boolean hasOneof(q.l lVar);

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

        /* synthetic */ boolean isInitialized();
    }

    public static final class Response extends k0 implements ResponseOrBuilder {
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
        private static final y1<Response> PARSER = new a();

        public enum PayloadCase implements m0.c {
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

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static PayloadCase valueOf(int i) {
                return forNumber(i);
            }
        }

        class a extends com.google.protobuf.c<Response> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Response j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Response.newBuilder();
                try {
                    builderNewBuilder.m3296mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3275buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3275buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3275buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3275buildPartial());
                }
            }
        }

        public static Response getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3269toBuilder();
        }

        public static Response parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static Response parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Response) PARSER.i(byteBuffer);
        }

        public static y1<Response> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Response)) {
                return super/*com.google.protobuf.a*/.equals(obj);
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Central.CentralInformation getCentralInformation() {
            return this.payloadCase_ == 13 ? (Central.CentralInformation) this.payload_ : Central.CentralInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Central.CentralInformationOrBuilder getCentralInformationOrBuilder() {
            return this.payloadCase_ == 13 ? (Central.CentralInformation) this.payload_ : Central.CentralInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Transport.ConnectionDetails getConnectionDetails() {
            return this.payloadCase_ == 8 ? (Transport.ConnectionDetails) this.payload_ : Transport.ConnectionDetails.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Transport.ConnectionDetailsOrBuilder getConnectionDetailsOrBuilder() {
            return this.payloadCase_ == 8 ? (Transport.ConnectionDetails) this.payload_ : Transport.ConnectionDetails.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceConfiguration getDeviceConfiguration() {
            return this.payloadCase_ == 10 ? (Device.DeviceConfiguration) this.payload_ : Device.DeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder() {
            return this.payloadCase_ == 10 ? (Device.DeviceConfiguration) this.payload_ : Device.DeviceConfiguration.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceFeatures getDeviceFeatures() {
            return this.payloadCase_ == 28 ? (Device.DeviceFeatures) this.payload_ : Device.DeviceFeatures.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceFeaturesOrBuilder getDeviceFeaturesOrBuilder() {
            return this.payloadCase_ == 28 ? (Device.DeviceFeatures) this.payload_ : Device.DeviceFeatures.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceInformation getDeviceInformation() {
            return this.payloadCase_ == 3 ? (Device.DeviceInformation) this.payload_ : Device.DeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Device.DeviceInformationOrBuilder getDeviceInformationOrBuilder() {
            return this.payloadCase_ == 3 ? (Device.DeviceInformation) this.payload_ : Device.DeviceInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Common.ErrorCode getErrorCode() {
            Common.ErrorCode errorCodeValueOf = Common.ErrorCode.valueOf(this.errorCode_);
            return errorCodeValueOf == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public int getErrorCodeValue() {
            return this.errorCode_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareComponent getFirmwareComponent() {
            return this.payloadCase_ == 2 ? (Firmware.FirmwareComponent) this.payload_ : Firmware.FirmwareComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareComponentOrBuilder getFirmwareComponentOrBuilder() {
            return this.payloadCase_ == 2 ? (Firmware.FirmwareComponent) this.payload_ : Firmware.FirmwareComponent.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareInformation getFirmwareInformation() {
            return this.payloadCase_ == 5 ? (Firmware.FirmwareInformation) this.payload_ : Firmware.FirmwareInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
            return this.payloadCase_ == 5 ? (Firmware.FirmwareInformation) this.payload_ : Firmware.FirmwareInformation.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareUpdatePreferences getFirmwareUpdatePreferences() {
            return this.payloadCase_ == 6 ? (Firmware.FirmwareUpdatePreferences) this.payload_ : Firmware.FirmwareUpdatePreferences.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public Firmware.FirmwareUpdatePreferencesOrBuilder getFirmwareUpdatePreferencesOrBuilder() {
            return this.payloadCase_ == 6 ? (Firmware.FirmwareUpdatePreferences) this.payload_ : Firmware.FirmwareUpdatePreferences.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.Locales getLocales() {
            return this.payloadCase_ == 21 ? (System.Locales) this.payload_ : System.Locales.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.LocalesOrBuilder getLocalesOrBuilder() {
            return this.payloadCase_ == 21 ? (System.Locales) this.payload_ : System.Locales.getDefaultInstance();
        }

        public y1<Response> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public PayloadCase getPayloadCase() {
            return PayloadCase.forNumber(this.payloadCase_);
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber() ? m.l(1, this.errorCode_) : 0;
            if (this.payloadCase_ == 2) {
                iL += m.G(2, (Firmware.FirmwareComponent) this.payload_);
            }
            if (this.payloadCase_ == 3) {
                iL += m.G(3, (Device.DeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 5) {
                iL += m.G(5, (Firmware.FirmwareInformation) this.payload_);
            }
            if (this.payloadCase_ == 6) {
                iL += m.G(6, (Firmware.FirmwareUpdatePreferences) this.payload_);
            }
            if (this.payloadCase_ == 7) {
                iL += m.G(7, (StateOuterClass.State) this.payload_);
            }
            if (this.payloadCase_ == 8) {
                iL += m.G(8, (Transport.ConnectionDetails) this.payload_);
            }
            if (this.payloadCase_ == 10) {
                iL += m.G(10, (Device.DeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 11) {
                iL += m.G(11, (System.Users) this.payload_);
            }
            if (this.payloadCase_ == 12) {
                iL += m.G(12, (System.User) this.payload_);
            }
            if (this.payloadCase_ == 13) {
                iL += m.G(13, (Central.CentralInformation) this.payload_);
            }
            if (this.payloadCase_ == 21) {
                iL += m.G(21, (System.Locales) this.payload_);
            }
            if (this.payloadCase_ == 28) {
                iL += m.G(28, (Device.DeviceFeatures) this.payload_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public StateOuterClass.State getState() {
            return this.payloadCase_ == 7 ? (StateOuterClass.State) this.payload_ : StateOuterClass.State.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public StateOuterClass.StateOrBuilder getStateOrBuilder() {
            return this.payloadCase_ == 7 ? (StateOuterClass.State) this.payload_ : StateOuterClass.State.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.User getUser() {
            return this.payloadCase_ == 12 ? (System.User) this.payload_ : System.User.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.UserOrBuilder getUserOrBuilder() {
            return this.payloadCase_ == 12 ? (System.User) this.payload_ : System.User.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.Users getUsers() {
            return this.payloadCase_ == 11 ? (System.Users) this.payload_ : System.Users.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public System.UsersOrBuilder getUsersOrBuilder() {
            return this.payloadCase_ == 11 ? (System.Users) this.payload_ : System.Users.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasCentralInformation() {
            return this.payloadCase_ == 13;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasConnectionDetails() {
            return this.payloadCase_ == 8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasDeviceConfiguration() {
            return this.payloadCase_ == 10;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasDeviceFeatures() {
            return this.payloadCase_ == 28;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasDeviceInformation() {
            return this.payloadCase_ == 3;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasFirmwareComponent() {
            return this.payloadCase_ == 2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasFirmwareInformation() {
            return this.payloadCase_ == 5;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasFirmwareUpdatePreferences() {
            return this.payloadCase_ == 6;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasLocales() {
            return this.payloadCase_ == 21;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasState() {
            return this.payloadCase_ == 7;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasUser() {
            return this.payloadCase_ == 12;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        public boolean hasUsers() {
            return this.payloadCase_ == 11;
        }

        public int hashCode() {
            int i;
            int iHashCode;
            int i2 = ((com.google.protobuf.b) this).memoizedHashCode;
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
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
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

        protected k0.g r() {
            return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_fieldAccessorTable.d(Response.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber()) {
                mVar.t0(1, this.errorCode_);
            }
            if (this.payloadCase_ == 2) {
                mVar.J0(2, (Firmware.FirmwareComponent) this.payload_);
            }
            if (this.payloadCase_ == 3) {
                mVar.J0(3, (Device.DeviceInformation) this.payload_);
            }
            if (this.payloadCase_ == 5) {
                mVar.J0(5, (Firmware.FirmwareInformation) this.payload_);
            }
            if (this.payloadCase_ == 6) {
                mVar.J0(6, (Firmware.FirmwareUpdatePreferences) this.payload_);
            }
            if (this.payloadCase_ == 7) {
                mVar.J0(7, (StateOuterClass.State) this.payload_);
            }
            if (this.payloadCase_ == 8) {
                mVar.J0(8, (Transport.ConnectionDetails) this.payload_);
            }
            if (this.payloadCase_ == 10) {
                mVar.J0(10, (Device.DeviceConfiguration) this.payload_);
            }
            if (this.payloadCase_ == 11) {
                mVar.J0(11, (System.Users) this.payload_);
            }
            if (this.payloadCase_ == 12) {
                mVar.J0(12, (System.User) this.payload_);
            }
            if (this.payloadCase_ == 13) {
                mVar.J0(13, (Central.CentralInformation) this.payload_);
            }
            if (this.payloadCase_ == 21) {
                mVar.J0(21, (System.Locales) this.payload_);
            }
            if (this.payloadCase_ == 28) {
                mVar.J0(28, (Device.DeviceFeatures) this.payload_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new Response();
        }

        public static final class Builder extends k0.b<Builder> implements ResponseOrBuilder {
            private l2<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> centralInformationBuilder_;
            private l2<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> connectionDetailsBuilder_;
            private l2<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> deviceConfigurationBuilder_;
            private l2<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> deviceFeaturesBuilder_;
            private l2<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> deviceInformationBuilder_;
            private int errorCode_;
            private l2<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> firmwareComponentBuilder_;
            private l2<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> firmwareInformationBuilder_;
            private l2<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> firmwareUpdatePreferencesBuilder_;
            private l2<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> localesBuilder_;
            private int payloadCase_;
            private Object payload_;
            private l2<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> stateBuilder_;
            private l2<System.User, System.User.Builder, System.UserOrBuilder> userBuilder_;
            private l2<System.Users, System.Users.Builder, System.UsersOrBuilder> usersBuilder_;

            private l2<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> C() {
                if (this.centralInformationBuilder_ == null) {
                    if (this.payloadCase_ != 13) {
                        this.payload_ = Central.CentralInformation.getDefaultInstance();
                    }
                    this.centralInformationBuilder_ = new l2<>((Central.CentralInformation) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 13;
                z();
                return this.centralInformationBuilder_;
            }

            private l2<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> D() {
                if (this.connectionDetailsBuilder_ == null) {
                    if (this.payloadCase_ != 8) {
                        this.payload_ = Transport.ConnectionDetails.getDefaultInstance();
                    }
                    this.connectionDetailsBuilder_ = new l2<>((Transport.ConnectionDetails) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 8;
                z();
                return this.connectionDetailsBuilder_;
            }

            private l2<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> E() {
                if (this.deviceConfigurationBuilder_ == null) {
                    if (this.payloadCase_ != 10) {
                        this.payload_ = Device.DeviceConfiguration.getDefaultInstance();
                    }
                    this.deviceConfigurationBuilder_ = new l2<>((Device.DeviceConfiguration) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 10;
                z();
                return this.deviceConfigurationBuilder_;
            }

            private l2<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> F() {
                if (this.deviceFeaturesBuilder_ == null) {
                    if (this.payloadCase_ != 28) {
                        this.payload_ = Device.DeviceFeatures.getDefaultInstance();
                    }
                    this.deviceFeaturesBuilder_ = new l2<>((Device.DeviceFeatures) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 28;
                z();
                return this.deviceFeaturesBuilder_;
            }

            private l2<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> G() {
                if (this.deviceInformationBuilder_ == null) {
                    if (this.payloadCase_ != 3) {
                        this.payload_ = Device.DeviceInformation.getDefaultInstance();
                    }
                    this.deviceInformationBuilder_ = new l2<>((Device.DeviceInformation) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 3;
                z();
                return this.deviceInformationBuilder_;
            }

            private l2<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> I() {
                if (this.firmwareComponentBuilder_ == null) {
                    if (this.payloadCase_ != 2) {
                        this.payload_ = Firmware.FirmwareComponent.getDefaultInstance();
                    }
                    this.firmwareComponentBuilder_ = new l2<>((Firmware.FirmwareComponent) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 2;
                z();
                return this.firmwareComponentBuilder_;
            }

            private l2<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> J() {
                if (this.firmwareInformationBuilder_ == null) {
                    if (this.payloadCase_ != 5) {
                        this.payload_ = Firmware.FirmwareInformation.getDefaultInstance();
                    }
                    this.firmwareInformationBuilder_ = new l2<>((Firmware.FirmwareInformation) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 5;
                z();
                return this.firmwareInformationBuilder_;
            }

            private l2<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> L() {
                if (this.firmwareUpdatePreferencesBuilder_ == null) {
                    if (this.payloadCase_ != 6) {
                        this.payload_ = Firmware.FirmwareUpdatePreferences.getDefaultInstance();
                    }
                    this.firmwareUpdatePreferencesBuilder_ = new l2<>((Firmware.FirmwareUpdatePreferences) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 6;
                z();
                return this.firmwareUpdatePreferencesBuilder_;
            }

            private l2<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> M() {
                if (this.localesBuilder_ == null) {
                    if (this.payloadCase_ != 21) {
                        this.payload_ = System.Locales.getDefaultInstance();
                    }
                    this.localesBuilder_ = new l2<>((System.Locales) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 21;
                z();
                return this.localesBuilder_;
            }

            private l2<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> N() {
                if (this.stateBuilder_ == null) {
                    if (this.payloadCase_ != 7) {
                        this.payload_ = StateOuterClass.State.getDefaultInstance();
                    }
                    this.stateBuilder_ = new l2<>((StateOuterClass.State) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 7;
                z();
                return this.stateBuilder_;
            }

            private l2<System.User, System.User.Builder, System.UserOrBuilder> O() {
                if (this.userBuilder_ == null) {
                    if (this.payloadCase_ != 12) {
                        this.payload_ = System.User.getDefaultInstance();
                    }
                    this.userBuilder_ = new l2<>((System.User) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 12;
                z();
                return this.userBuilder_;
            }

            private l2<System.Users, System.Users.Builder, System.UsersOrBuilder> P() {
                if (this.usersBuilder_ == null) {
                    if (this.payloadCase_ != 11) {
                        this.payload_ = System.Users.getDefaultInstance();
                    }
                    this.usersBuilder_ = new l2<>((System.Users) this.payload_, p(), w());
                    this.payload_ = null;
                }
                this.payloadCase_ = 11;
                z();
                return this.usersBuilder_;
            }

            public static final q.b getDescriptor() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_descriptor;
            }

            public Builder clearCentralInformation() {
                l2<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> l2Var = this.centralInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 13) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 13) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearConnectionDetails() {
                l2<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> l2Var = this.connectionDetailsBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 8) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 8) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearDeviceConfiguration() {
                l2<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> l2Var = this.deviceConfigurationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 10) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 10) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearDeviceFeatures() {
                l2<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> l2Var = this.deviceFeaturesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 28) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 28) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearDeviceInformation() {
                l2<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> l2Var = this.deviceInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 3) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 3) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearErrorCode() {
                this.errorCode_ = 0;
                z();
                return this;
            }

            public Builder clearFirmwareComponent() {
                l2<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> l2Var = this.firmwareComponentBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 2) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 2) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearFirmwareInformation() {
                l2<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 5) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 5) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearFirmwareUpdatePreferences() {
                l2<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> l2Var = this.firmwareUpdatePreferencesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 6) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 6) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearLocales() {
                l2<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> l2Var = this.localesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 21) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 21) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearPayload() {
                this.payloadCase_ = 0;
                this.payload_ = null;
                z();
                return this;
            }

            public Builder clearState() {
                l2<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 7) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 7) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearUser() {
                l2<System.User, System.User.Builder, System.UserOrBuilder> l2Var = this.userBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 12) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 12) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearUsers() {
                l2<System.Users, System.Users.Builder, System.UsersOrBuilder> l2Var = this.usersBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ == 11) {
                        this.payloadCase_ = 0;
                        this.payload_ = null;
                        z();
                    }
                    return this;
                }
                if (this.payloadCase_ == 11) {
                    this.payloadCase_ = 0;
                    this.payload_ = null;
                }
                l2Var.c();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Central.CentralInformation getCentralInformation() {
                l2<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> l2Var = this.centralInformationBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 13 ? (Central.CentralInformation) this.payload_ : Central.CentralInformation.getDefaultInstance();
                }
                return this.payloadCase_ == 13 ? l2Var.f() : Central.CentralInformation.getDefaultInstance();
            }

            public Central.CentralInformation.Builder getCentralInformationBuilder() {
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Central.CentralInformationOrBuilder getCentralInformationOrBuilder() {
                l2<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 13 || (l2Var = this.centralInformationBuilder_) == null) {
                    return i == 13 ? (Central.CentralInformation) this.payload_ : Central.CentralInformation.getDefaultInstance();
                }
                return (Central.CentralInformationOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Transport.ConnectionDetails getConnectionDetails() {
                l2<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> l2Var = this.connectionDetailsBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 8 ? (Transport.ConnectionDetails) this.payload_ : Transport.ConnectionDetails.getDefaultInstance();
                }
                return this.payloadCase_ == 8 ? l2Var.f() : Transport.ConnectionDetails.getDefaultInstance();
            }

            public Transport.ConnectionDetails.Builder getConnectionDetailsBuilder() {
                return D().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Transport.ConnectionDetailsOrBuilder getConnectionDetailsOrBuilder() {
                l2<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 8 || (l2Var = this.connectionDetailsBuilder_) == null) {
                    return i == 8 ? (Transport.ConnectionDetails) this.payload_ : Transport.ConnectionDetails.getDefaultInstance();
                }
                return (Transport.ConnectionDetailsOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public q.b getDescriptorForType() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceConfiguration getDeviceConfiguration() {
                l2<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> l2Var = this.deviceConfigurationBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 10 ? (Device.DeviceConfiguration) this.payload_ : Device.DeviceConfiguration.getDefaultInstance();
                }
                return this.payloadCase_ == 10 ? l2Var.f() : Device.DeviceConfiguration.getDefaultInstance();
            }

            public Device.DeviceConfiguration.Builder getDeviceConfigurationBuilder() {
                return E().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder() {
                l2<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 10 || (l2Var = this.deviceConfigurationBuilder_) == null) {
                    return i == 10 ? (Device.DeviceConfiguration) this.payload_ : Device.DeviceConfiguration.getDefaultInstance();
                }
                return (Device.DeviceConfigurationOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceFeatures getDeviceFeatures() {
                l2<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> l2Var = this.deviceFeaturesBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 28 ? (Device.DeviceFeatures) this.payload_ : Device.DeviceFeatures.getDefaultInstance();
                }
                return this.payloadCase_ == 28 ? l2Var.f() : Device.DeviceFeatures.getDefaultInstance();
            }

            public Device.DeviceFeatures.Builder getDeviceFeaturesBuilder() {
                return F().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceFeaturesOrBuilder getDeviceFeaturesOrBuilder() {
                l2<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 28 || (l2Var = this.deviceFeaturesBuilder_) == null) {
                    return i == 28 ? (Device.DeviceFeatures) this.payload_ : Device.DeviceFeatures.getDefaultInstance();
                }
                return (Device.DeviceFeaturesOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceInformation getDeviceInformation() {
                l2<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> l2Var = this.deviceInformationBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 3 ? (Device.DeviceInformation) this.payload_ : Device.DeviceInformation.getDefaultInstance();
                }
                return this.payloadCase_ == 3 ? l2Var.f() : Device.DeviceInformation.getDefaultInstance();
            }

            public Device.DeviceInformation.Builder getDeviceInformationBuilder() {
                return G().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Device.DeviceInformationOrBuilder getDeviceInformationOrBuilder() {
                l2<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 3 || (l2Var = this.deviceInformationBuilder_) == null) {
                    return i == 3 ? (Device.DeviceInformation) this.payload_ : Device.DeviceInformation.getDefaultInstance();
                }
                return (Device.DeviceInformationOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Common.ErrorCode getErrorCode() {
                Common.ErrorCode errorCodeValueOf = Common.ErrorCode.valueOf(this.errorCode_);
                return errorCodeValueOf == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public int getErrorCodeValue() {
                return this.errorCode_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareComponent getFirmwareComponent() {
                l2<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> l2Var = this.firmwareComponentBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 2 ? (Firmware.FirmwareComponent) this.payload_ : Firmware.FirmwareComponent.getDefaultInstance();
                }
                return this.payloadCase_ == 2 ? l2Var.f() : Firmware.FirmwareComponent.getDefaultInstance();
            }

            public Firmware.FirmwareComponent.Builder getFirmwareComponentBuilder() {
                return I().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareComponentOrBuilder getFirmwareComponentOrBuilder() {
                l2<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 2 || (l2Var = this.firmwareComponentBuilder_) == null) {
                    return i == 2 ? (Firmware.FirmwareComponent) this.payload_ : Firmware.FirmwareComponent.getDefaultInstance();
                }
                return (Firmware.FirmwareComponentOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareInformation getFirmwareInformation() {
                l2<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 5 ? (Firmware.FirmwareInformation) this.payload_ : Firmware.FirmwareInformation.getDefaultInstance();
                }
                return this.payloadCase_ == 5 ? l2Var.f() : Firmware.FirmwareInformation.getDefaultInstance();
            }

            public Firmware.FirmwareInformation.Builder getFirmwareInformationBuilder() {
                return J().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
                l2<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 5 || (l2Var = this.firmwareInformationBuilder_) == null) {
                    return i == 5 ? (Firmware.FirmwareInformation) this.payload_ : Firmware.FirmwareInformation.getDefaultInstance();
                }
                return (Firmware.FirmwareInformationOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareUpdatePreferences getFirmwareUpdatePreferences() {
                l2<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> l2Var = this.firmwareUpdatePreferencesBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 6 ? (Firmware.FirmwareUpdatePreferences) this.payload_ : Firmware.FirmwareUpdatePreferences.getDefaultInstance();
                }
                return this.payloadCase_ == 6 ? l2Var.f() : Firmware.FirmwareUpdatePreferences.getDefaultInstance();
            }

            public Firmware.FirmwareUpdatePreferences.Builder getFirmwareUpdatePreferencesBuilder() {
                return L().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public Firmware.FirmwareUpdatePreferencesOrBuilder getFirmwareUpdatePreferencesOrBuilder() {
                l2<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 6 || (l2Var = this.firmwareUpdatePreferencesBuilder_) == null) {
                    return i == 6 ? (Firmware.FirmwareUpdatePreferences) this.payload_ : Firmware.FirmwareUpdatePreferences.getDefaultInstance();
                }
                return (Firmware.FirmwareUpdatePreferencesOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.Locales getLocales() {
                l2<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> l2Var = this.localesBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 21 ? (System.Locales) this.payload_ : System.Locales.getDefaultInstance();
                }
                return this.payloadCase_ == 21 ? l2Var.f() : System.Locales.getDefaultInstance();
            }

            public System.Locales.Builder getLocalesBuilder() {
                return M().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.LocalesOrBuilder getLocalesOrBuilder() {
                l2<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 21 || (l2Var = this.localesBuilder_) == null) {
                    return i == 21 ? (System.Locales) this.payload_ : System.Locales.getDefaultInstance();
                }
                return (System.LocalesOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public PayloadCase getPayloadCase() {
                return PayloadCase.forNumber(this.payloadCase_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public StateOuterClass.State getState() {
                l2<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 7 ? (StateOuterClass.State) this.payload_ : StateOuterClass.State.getDefaultInstance();
                }
                return this.payloadCase_ == 7 ? l2Var.f() : StateOuterClass.State.getDefaultInstance();
            }

            public StateOuterClass.State.Builder getStateBuilder() {
                return N().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public StateOuterClass.StateOrBuilder getStateOrBuilder() {
                l2<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 7 || (l2Var = this.stateBuilder_) == null) {
                    return i == 7 ? (StateOuterClass.State) this.payload_ : StateOuterClass.State.getDefaultInstance();
                }
                return (StateOuterClass.StateOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.User getUser() {
                l2<System.User, System.User.Builder, System.UserOrBuilder> l2Var = this.userBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 12 ? (System.User) this.payload_ : System.User.getDefaultInstance();
                }
                return this.payloadCase_ == 12 ? l2Var.f() : System.User.getDefaultInstance();
            }

            public System.User.Builder getUserBuilder() {
                return O().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.UserOrBuilder getUserOrBuilder() {
                l2<System.User, System.User.Builder, System.UserOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 12 || (l2Var = this.userBuilder_) == null) {
                    return i == 12 ? (System.User) this.payload_ : System.User.getDefaultInstance();
                }
                return (System.UserOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.Users getUsers() {
                l2<System.Users, System.Users.Builder, System.UsersOrBuilder> l2Var = this.usersBuilder_;
                if (l2Var == null) {
                    return this.payloadCase_ == 11 ? (System.Users) this.payload_ : System.Users.getDefaultInstance();
                }
                return this.payloadCase_ == 11 ? l2Var.f() : System.Users.getDefaultInstance();
            }

            public System.Users.Builder getUsersBuilder() {
                return P().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public System.UsersOrBuilder getUsersOrBuilder() {
                l2<System.Users, System.Users.Builder, System.UsersOrBuilder> l2Var;
                int i = this.payloadCase_;
                if (i != 11 || (l2Var = this.usersBuilder_) == null) {
                    return i == 11 ? (System.Users) this.payload_ : System.Users.getDefaultInstance();
                }
                return (System.UsersOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasCentralInformation() {
                return this.payloadCase_ == 13;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasConnectionDetails() {
                return this.payloadCase_ == 8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasDeviceConfiguration() {
                return this.payloadCase_ == 10;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasDeviceFeatures() {
                return this.payloadCase_ == 28;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasDeviceInformation() {
                return this.payloadCase_ == 3;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasFirmwareComponent() {
                return this.payloadCase_ == 2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasFirmwareInformation() {
                return this.payloadCase_ == 5;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasFirmwareUpdatePreferences() {
                return this.payloadCase_ == 6;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasLocales() {
                return this.payloadCase_ == 21;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasState() {
                return this.payloadCase_ == 7;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasUser() {
                return this.payloadCase_ == 12;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public boolean hasUsers() {
                return this.payloadCase_ == 11;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeCentralInformation(Central.CentralInformation centralInformation) {
                l2<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> l2Var = this.centralInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 13 || this.payload_ == Central.CentralInformation.getDefaultInstance()) {
                        this.payload_ = centralInformation;
                    } else {
                        this.payload_ = Central.CentralInformation.newBuilder((Central.CentralInformation) this.payload_).mergeFrom(centralInformation).m3615buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 13) {
                    l2Var.h(centralInformation);
                } else {
                    l2Var.j(centralInformation);
                }
                this.payloadCase_ = 13;
                return this;
            }

            public Builder mergeConnectionDetails(Transport.ConnectionDetails connectionDetails) {
                l2<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> l2Var = this.connectionDetailsBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 8 || this.payload_ == Transport.ConnectionDetails.getDefaultInstance()) {
                        this.payload_ = connectionDetails;
                    } else {
                        this.payload_ = Transport.ConnectionDetails.newBuilder((Transport.ConnectionDetails) this.payload_).mergeFrom(connectionDetails).m6156buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 8) {
                    l2Var.h(connectionDetails);
                } else {
                    l2Var.j(connectionDetails);
                }
                this.payloadCase_ = 8;
                return this;
            }

            public Builder mergeDeviceConfiguration(Device.DeviceConfiguration deviceConfiguration) {
                l2<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> l2Var = this.deviceConfigurationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 10 || this.payload_ == Device.DeviceConfiguration.getDefaultInstance()) {
                        this.payload_ = deviceConfiguration;
                    } else {
                        this.payload_ = Device.DeviceConfiguration.newBuilder((Device.DeviceConfiguration) this.payload_).mergeFrom(deviceConfiguration).m3787buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 10) {
                    l2Var.h(deviceConfiguration);
                } else {
                    l2Var.j(deviceConfiguration);
                }
                this.payloadCase_ = 10;
                return this;
            }

            public Builder mergeDeviceFeatures(Device.DeviceFeatures deviceFeatures) {
                l2<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> l2Var = this.deviceFeaturesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 28 || this.payload_ == Device.DeviceFeatures.getDefaultInstance()) {
                        this.payload_ = deviceFeatures;
                    } else {
                        this.payload_ = Device.DeviceFeatures.newBuilder((Device.DeviceFeatures) this.payload_).mergeFrom(deviceFeatures).m3829buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 28) {
                    l2Var.h(deviceFeatures);
                } else {
                    l2Var.j(deviceFeatures);
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder mergeDeviceInformation(Device.DeviceInformation deviceInformation) {
                l2<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> l2Var = this.deviceInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 3 || this.payload_ == Device.DeviceInformation.getDefaultInstance()) {
                        this.payload_ = deviceInformation;
                    } else {
                        this.payload_ = Device.DeviceInformation.newBuilder((Device.DeviceInformation) this.payload_).mergeFrom(deviceInformation).m3872buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 3) {
                    l2Var.h(deviceInformation);
                } else {
                    l2Var.j(deviceInformation);
                }
                this.payloadCase_ = 3;
                return this;
            }

            public Builder mergeFirmwareComponent(Firmware.FirmwareComponent firmwareComponent) {
                l2<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> l2Var = this.firmwareComponentBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 2 || this.payload_ == Firmware.FirmwareComponent.getDefaultInstance()) {
                        this.payload_ = firmwareComponent;
                    } else {
                        this.payload_ = Firmware.FirmwareComponent.newBuilder((Firmware.FirmwareComponent) this.payload_).mergeFrom(firmwareComponent).m4384buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 2) {
                    l2Var.h(firmwareComponent);
                } else {
                    l2Var.j(firmwareComponent);
                }
                this.payloadCase_ = 2;
                return this;
            }

            public Builder mergeFirmwareInformation(Firmware.FirmwareInformation firmwareInformation) {
                l2<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 5 || this.payload_ == Firmware.FirmwareInformation.getDefaultInstance()) {
                        this.payload_ = firmwareInformation;
                    } else {
                        this.payload_ = Firmware.FirmwareInformation.newBuilder((Firmware.FirmwareInformation) this.payload_).mergeFrom(firmwareInformation).m4426buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 5) {
                    l2Var.h(firmwareInformation);
                } else {
                    l2Var.j(firmwareInformation);
                }
                this.payloadCase_ = 5;
                return this;
            }

            public Builder mergeFirmwareUpdatePreferences(Firmware.FirmwareUpdatePreferences firmwareUpdatePreferences) {
                l2<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> l2Var = this.firmwareUpdatePreferencesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 6 || this.payload_ == Firmware.FirmwareUpdatePreferences.getDefaultInstance()) {
                        this.payload_ = firmwareUpdatePreferences;
                    } else {
                        this.payload_ = Firmware.FirmwareUpdatePreferences.newBuilder((Firmware.FirmwareUpdatePreferences) this.payload_).mergeFrom(firmwareUpdatePreferences).m4469buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 6) {
                    l2Var.h(firmwareUpdatePreferences);
                } else {
                    l2Var.j(firmwareUpdatePreferences);
                }
                this.payloadCase_ = 6;
                return this;
            }

            public Builder mergeLocales(System.Locales locales) {
                l2<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> l2Var = this.localesBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 21 || this.payload_ == System.Locales.getDefaultInstance()) {
                        this.payload_ = locales;
                    } else {
                        this.payload_ = System.Locales.newBuilder((System.Locales) this.payload_).mergeFrom(locales).m5820buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 21) {
                    l2Var.h(locales);
                } else {
                    l2Var.j(locales);
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder mergeState(StateOuterClass.State state) {
                l2<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 7 || this.payload_ == StateOuterClass.State.getDefaultInstance()) {
                        this.payload_ = state;
                    } else {
                        this.payload_ = StateOuterClass.State.newBuilder((StateOuterClass.State) this.payload_).mergeFrom(state).m5478buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 7) {
                    l2Var.h(state);
                } else {
                    l2Var.j(state);
                }
                this.payloadCase_ = 7;
                return this;
            }

            public Builder mergeUser(System.User user) {
                l2<System.User, System.User.Builder, System.UserOrBuilder> l2Var = this.userBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 12 || this.payload_ == System.User.getDefaultInstance()) {
                        this.payload_ = user;
                    } else {
                        this.payload_ = System.User.newBuilder((System.User) this.payload_).mergeFrom(user).m6072buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 12) {
                    l2Var.h(user);
                } else {
                    l2Var.j(user);
                }
                this.payloadCase_ = 12;
                return this;
            }

            public Builder mergeUsers(System.Users users) {
                l2<System.Users, System.Users.Builder, System.UsersOrBuilder> l2Var = this.usersBuilder_;
                if (l2Var == null) {
                    if (this.payloadCase_ != 11 || this.payload_ == System.Users.getDefaultInstance()) {
                        this.payload_ = users;
                    } else {
                        this.payload_ = System.Users.newBuilder((System.Users) this.payload_).mergeFrom(users).m6114buildPartial();
                    }
                    z();
                } else if (this.payloadCase_ == 11) {
                    l2Var.h(users);
                } else {
                    l2Var.j(users);
                }
                this.payloadCase_ = 11;
                return this;
            }

            protected k0.g r() {
                return Accessories.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_fieldAccessorTable.d(Response.class, Builder.class);
            }

            public Builder setCentralInformation(Central.CentralInformation centralInformation) {
                l2<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> l2Var = this.centralInformationBuilder_;
                if (l2Var == null) {
                    centralInformation.getClass();
                    this.payload_ = centralInformation;
                    z();
                } else {
                    l2Var.j(centralInformation);
                }
                this.payloadCase_ = 13;
                return this;
            }

            public Builder setConnectionDetails(Transport.ConnectionDetails connectionDetails) {
                l2<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> l2Var = this.connectionDetailsBuilder_;
                if (l2Var == null) {
                    connectionDetails.getClass();
                    this.payload_ = connectionDetails;
                    z();
                } else {
                    l2Var.j(connectionDetails);
                }
                this.payloadCase_ = 8;
                return this;
            }

            public Builder setDeviceConfiguration(Device.DeviceConfiguration deviceConfiguration) {
                l2<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> l2Var = this.deviceConfigurationBuilder_;
                if (l2Var == null) {
                    deviceConfiguration.getClass();
                    this.payload_ = deviceConfiguration;
                    z();
                } else {
                    l2Var.j(deviceConfiguration);
                }
                this.payloadCase_ = 10;
                return this;
            }

            public Builder setDeviceFeatures(Device.DeviceFeatures deviceFeatures) {
                l2<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> l2Var = this.deviceFeaturesBuilder_;
                if (l2Var == null) {
                    deviceFeatures.getClass();
                    this.payload_ = deviceFeatures;
                    z();
                } else {
                    l2Var.j(deviceFeatures);
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder setDeviceInformation(Device.DeviceInformation deviceInformation) {
                l2<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> l2Var = this.deviceInformationBuilder_;
                if (l2Var == null) {
                    deviceInformation.getClass();
                    this.payload_ = deviceInformation;
                    z();
                } else {
                    l2Var.j(deviceInformation);
                }
                this.payloadCase_ = 3;
                return this;
            }

            public Builder setErrorCode(Common.ErrorCode errorCode) {
                errorCode.getClass();
                this.errorCode_ = errorCode.getNumber();
                z();
                return this;
            }

            public Builder setErrorCodeValue(int i) {
                this.errorCode_ = i;
                z();
                return this;
            }

            public Builder setFirmwareComponent(Firmware.FirmwareComponent firmwareComponent) {
                l2<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> l2Var = this.firmwareComponentBuilder_;
                if (l2Var == null) {
                    firmwareComponent.getClass();
                    this.payload_ = firmwareComponent;
                    z();
                } else {
                    l2Var.j(firmwareComponent);
                }
                this.payloadCase_ = 2;
                return this;
            }

            public Builder setFirmwareInformation(Firmware.FirmwareInformation firmwareInformation) {
                l2<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var == null) {
                    firmwareInformation.getClass();
                    this.payload_ = firmwareInformation;
                    z();
                } else {
                    l2Var.j(firmwareInformation);
                }
                this.payloadCase_ = 5;
                return this;
            }

            public Builder setFirmwareUpdatePreferences(Firmware.FirmwareUpdatePreferences firmwareUpdatePreferences) {
                l2<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> l2Var = this.firmwareUpdatePreferencesBuilder_;
                if (l2Var == null) {
                    firmwareUpdatePreferences.getClass();
                    this.payload_ = firmwareUpdatePreferences;
                    z();
                } else {
                    l2Var.j(firmwareUpdatePreferences);
                }
                this.payloadCase_ = 6;
                return this;
            }

            public Builder setLocales(System.Locales locales) {
                l2<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> l2Var = this.localesBuilder_;
                if (l2Var == null) {
                    locales.getClass();
                    this.payload_ = locales;
                    z();
                } else {
                    l2Var.j(locales);
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder setState(StateOuterClass.State state) {
                l2<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var == null) {
                    state.getClass();
                    this.payload_ = state;
                    z();
                } else {
                    l2Var.j(state);
                }
                this.payloadCase_ = 7;
                return this;
            }

            public Builder setUser(System.User user) {
                l2<System.User, System.User.Builder, System.UserOrBuilder> l2Var = this.userBuilder_;
                if (l2Var == null) {
                    user.getClass();
                    this.payload_ = user;
                    z();
                } else {
                    l2Var.j(user);
                }
                this.payloadCase_ = 12;
                return this;
            }

            public Builder setUsers(System.Users users) {
                l2<System.Users, System.Users.Builder, System.UsersOrBuilder> l2Var = this.usersBuilder_;
                if (l2Var == null) {
                    users.getClass();
                    this.payload_ = users;
                    z();
                } else {
                    l2Var.j(users);
                }
                this.payloadCase_ = 11;
                return this;
            }

            private Builder() {
                this.payloadCase_ = 0;
                this.errorCode_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3271addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Response m3273build() throws v2 {
                Response responseM3275buildPartial = m3275buildPartial();
                if (responseM3275buildPartial.isInitialized()) {
                    return responseM3275buildPartial;
                }
                throw com.google.protobuf.a.a.k(responseM3275buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Response m3275buildPartial() {
                Response response = new Response(this);
                response.errorCode_ = this.errorCode_;
                if (this.payloadCase_ == 12) {
                    l2<System.User, System.User.Builder, System.UserOrBuilder> l2Var = this.userBuilder_;
                    if (l2Var == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var.b();
                    }
                }
                if (this.payloadCase_ == 11) {
                    l2<System.Users, System.Users.Builder, System.UsersOrBuilder> l2Var2 = this.usersBuilder_;
                    if (l2Var2 == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var2.b();
                    }
                }
                if (this.payloadCase_ == 21) {
                    l2<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> l2Var3 = this.localesBuilder_;
                    if (l2Var3 == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var3.b();
                    }
                }
                if (this.payloadCase_ == 8) {
                    l2<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> l2Var4 = this.connectionDetailsBuilder_;
                    if (l2Var4 == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var4.b();
                    }
                }
                if (this.payloadCase_ == 13) {
                    l2<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> l2Var5 = this.centralInformationBuilder_;
                    if (l2Var5 == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var5.b();
                    }
                }
                if (this.payloadCase_ == 3) {
                    l2<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> l2Var6 = this.deviceInformationBuilder_;
                    if (l2Var6 == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var6.b();
                    }
                }
                if (this.payloadCase_ == 10) {
                    l2<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> l2Var7 = this.deviceConfigurationBuilder_;
                    if (l2Var7 == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var7.b();
                    }
                }
                if (this.payloadCase_ == 28) {
                    l2<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> l2Var8 = this.deviceFeaturesBuilder_;
                    if (l2Var8 == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var8.b();
                    }
                }
                if (this.payloadCase_ == 2) {
                    l2<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> l2Var9 = this.firmwareComponentBuilder_;
                    if (l2Var9 == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var9.b();
                    }
                }
                if (this.payloadCase_ == 5) {
                    l2<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> l2Var10 = this.firmwareInformationBuilder_;
                    if (l2Var10 == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var10.b();
                    }
                }
                if (this.payloadCase_ == 6) {
                    l2<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> l2Var11 = this.firmwareUpdatePreferencesBuilder_;
                    if (l2Var11 == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var11.b();
                    }
                }
                if (this.payloadCase_ == 7) {
                    l2<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> l2Var12 = this.stateBuilder_;
                    if (l2Var12 == null) {
                        response.payload_ = this.payload_;
                    } else {
                        response.payload_ = l2Var12.b();
                    }
                }
                response.payloadCase_ = this.payloadCase_;
                y();
                return response;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3281clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Response mo3265getDefaultInstanceForType() {
                return Response.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3301setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3303setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3305setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3284clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3299mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3279clear() {
                super.clear();
                this.errorCode_ = 0;
                l2<System.User, System.User.Builder, System.UserOrBuilder> l2Var = this.userBuilder_;
                if (l2Var != null) {
                    l2Var.c();
                }
                l2<System.Users, System.Users.Builder, System.UsersOrBuilder> l2Var2 = this.usersBuilder_;
                if (l2Var2 != null) {
                    l2Var2.c();
                }
                l2<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> l2Var3 = this.localesBuilder_;
                if (l2Var3 != null) {
                    l2Var3.c();
                }
                l2<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> l2Var4 = this.connectionDetailsBuilder_;
                if (l2Var4 != null) {
                    l2Var4.c();
                }
                l2<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> l2Var5 = this.centralInformationBuilder_;
                if (l2Var5 != null) {
                    l2Var5.c();
                }
                l2<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> l2Var6 = this.deviceInformationBuilder_;
                if (l2Var6 != null) {
                    l2Var6.c();
                }
                l2<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> l2Var7 = this.deviceConfigurationBuilder_;
                if (l2Var7 != null) {
                    l2Var7.c();
                }
                l2<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> l2Var8 = this.deviceFeaturesBuilder_;
                if (l2Var8 != null) {
                    l2Var8.c();
                }
                l2<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> l2Var9 = this.firmwareComponentBuilder_;
                if (l2Var9 != null) {
                    l2Var9.c();
                }
                l2<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> l2Var10 = this.firmwareInformationBuilder_;
                if (l2Var10 != null) {
                    l2Var10.c();
                }
                l2<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> l2Var11 = this.firmwareUpdatePreferencesBuilder_;
                if (l2Var11 != null) {
                    l2Var11.c();
                }
                l2<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> l2Var12 = this.stateBuilder_;
                if (l2Var12 != null) {
                    l2Var12.c();
                }
                this.payloadCase_ = 0;
                this.payload_ = null;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.payloadCase_ = 0;
                this.errorCode_ = 0;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3290clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3294mergeFrom(h1 h1Var) {
                if (h1Var instanceof Response) {
                    return mergeFrom((Response) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setCentralInformation(Central.CentralInformation.Builder builder) {
                l2<Central.CentralInformation, Central.CentralInformation.Builder, Central.CentralInformationOrBuilder> l2Var = this.centralInformationBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3613build();
                    z();
                } else {
                    l2Var.j(builder.m3613build());
                }
                this.payloadCase_ = 13;
                return this;
            }

            public Builder setConnectionDetails(Transport.ConnectionDetails.Builder builder) {
                l2<Transport.ConnectionDetails, Transport.ConnectionDetails.Builder, Transport.ConnectionDetailsOrBuilder> l2Var = this.connectionDetailsBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m6154build();
                    z();
                } else {
                    l2Var.j(builder.m6154build());
                }
                this.payloadCase_ = 8;
                return this;
            }

            public Builder setDeviceConfiguration(Device.DeviceConfiguration.Builder builder) {
                l2<Device.DeviceConfiguration, Device.DeviceConfiguration.Builder, Device.DeviceConfigurationOrBuilder> l2Var = this.deviceConfigurationBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3785build();
                    z();
                } else {
                    l2Var.j(builder.m3785build());
                }
                this.payloadCase_ = 10;
                return this;
            }

            public Builder setDeviceFeatures(Device.DeviceFeatures.Builder builder) {
                l2<Device.DeviceFeatures, Device.DeviceFeatures.Builder, Device.DeviceFeaturesOrBuilder> l2Var = this.deviceFeaturesBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3827build();
                    z();
                } else {
                    l2Var.j(builder.m3827build());
                }
                this.payloadCase_ = 28;
                return this;
            }

            public Builder setDeviceInformation(Device.DeviceInformation.Builder builder) {
                l2<Device.DeviceInformation, Device.DeviceInformation.Builder, Device.DeviceInformationOrBuilder> l2Var = this.deviceInformationBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m3870build();
                    z();
                } else {
                    l2Var.j(builder.m3870build());
                }
                this.payloadCase_ = 3;
                return this;
            }

            public Builder setFirmwareComponent(Firmware.FirmwareComponent.Builder builder) {
                l2<Firmware.FirmwareComponent, Firmware.FirmwareComponent.Builder, Firmware.FirmwareComponentOrBuilder> l2Var = this.firmwareComponentBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4382build();
                    z();
                } else {
                    l2Var.j(builder.m4382build());
                }
                this.payloadCase_ = 2;
                return this;
            }

            public Builder setFirmwareInformation(Firmware.FirmwareInformation.Builder builder) {
                l2<Firmware.FirmwareInformation, Firmware.FirmwareInformation.Builder, Firmware.FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4424build();
                    z();
                } else {
                    l2Var.j(builder.m4424build());
                }
                this.payloadCase_ = 5;
                return this;
            }

            public Builder setFirmwareUpdatePreferences(Firmware.FirmwareUpdatePreferences.Builder builder) {
                l2<Firmware.FirmwareUpdatePreferences, Firmware.FirmwareUpdatePreferences.Builder, Firmware.FirmwareUpdatePreferencesOrBuilder> l2Var = this.firmwareUpdatePreferencesBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m4467build();
                    z();
                } else {
                    l2Var.j(builder.m4467build());
                }
                this.payloadCase_ = 6;
                return this;
            }

            public Builder setLocales(System.Locales.Builder builder) {
                l2<System.Locales, System.Locales.Builder, System.LocalesOrBuilder> l2Var = this.localesBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5818build();
                    z();
                } else {
                    l2Var.j(builder.m5818build());
                }
                this.payloadCase_ = 21;
                return this;
            }

            public Builder setState(StateOuterClass.State.Builder builder) {
                l2<StateOuterClass.State, StateOuterClass.State.Builder, StateOuterClass.StateOrBuilder> l2Var = this.stateBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m5476build();
                    z();
                } else {
                    l2Var.j(builder.m5476build());
                }
                this.payloadCase_ = 7;
                return this;
            }

            public Builder setUser(System.User.Builder builder) {
                l2<System.User, System.User.Builder, System.UserOrBuilder> l2Var = this.userBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m6070build();
                    z();
                } else {
                    l2Var.j(builder.m6070build());
                }
                this.payloadCase_ = 12;
                return this;
            }

            public Builder setUsers(System.Users.Builder builder) {
                l2<System.Users, System.Users.Builder, System.UsersOrBuilder> l2Var = this.usersBuilder_;
                if (l2Var == null) {
                    this.payload_ = builder.m6112build();
                    z();
                } else {
                    l2Var.j(builder.m6112build());
                }
                this.payloadCase_ = 11;
                return this;
            }

            public Builder mergeFrom(Response response) {
                if (response == Response.getDefaultInstance()) {
                    return this;
                }
                if (response.errorCode_ != 0) {
                    setErrorCodeValue(response.getErrorCodeValue());
                }
                switch (a.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Accessories$Response$PayloadCase[response.getPayloadCase().ordinal()]) {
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
                m3299mergeUnknownFields(response.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3296mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            switch (iL) {
                                case 0:
                                    break;
                                case 8:
                                    this.errorCode_ = kVar.u();
                                    continue;
                                case 18:
                                    kVar.C(I().e(), zVar);
                                    this.payloadCase_ = 2;
                                    continue;
                                case 26:
                                    kVar.C(G().e(), zVar);
                                    this.payloadCase_ = 3;
                                    continue;
                                case hu.a.MULC_PAGE_COUNT_ALT /* 42 */:
                                    kVar.C(J().e(), zVar);
                                    this.payloadCase_ = 5;
                                    continue;
                                case 50:
                                    kVar.C(L().e(), zVar);
                                    this.payloadCase_ = 6;
                                    continue;
                                case 58:
                                    kVar.C(N().e(), zVar);
                                    this.payloadCase_ = 7;
                                    continue;
                                case 66:
                                    kVar.C(D().e(), zVar);
                                    this.payloadCase_ = 8;
                                    continue;
                                case 82:
                                    kVar.C(E().e(), zVar);
                                    this.payloadCase_ = 10;
                                    continue;
                                case 90:
                                    kVar.C(P().e(), zVar);
                                    this.payloadCase_ = 11;
                                    continue;
                                case 98:
                                    kVar.C(O().e(), zVar);
                                    this.payloadCase_ = 12;
                                    continue;
                                case 106:
                                    kVar.C(C().e(), zVar);
                                    this.payloadCase_ = 13;
                                    continue;
                                case 170:
                                    kVar.C(M().e(), zVar);
                                    this.payloadCase_ = 21;
                                    continue;
                                case 226:
                                    kVar.C(F().e(), zVar);
                                    this.payloadCase_ = 28;
                                    continue;
                                default:
                                    if (!super.A(kVar, zVar, iL)) {
                                        break;
                                    }
                                    break;
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private Response(k0.b<?> bVar) {
            super(bVar);
            this.payloadCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Response response) {
            return DEFAULT_INSTANCE.m3269toBuilder().mergeFrom(response);
        }

        public static Response parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Response) PARSER.l(byteBuffer, zVar);
        }

        public static Response parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static Response parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Response) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories.ResponseOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Response mo3265getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3267newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3269toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static Response parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Response) PARSER.b(jVar, zVar);
        }

        private Response() {
            this.payloadCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.errorCode_ = 0;
        }

        public static Response parseFrom(byte[] bArr) throws n0 {
            return (Response) PARSER.a(bArr);
        }

        public static Response parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Response) PARSER.m(bArr, zVar);
        }

        public static Response parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static Response parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static Response parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static Response parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface ResponseOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        Central.CentralInformation getCentralInformation();

        Central.CentralInformationOrBuilder getCentralInformationOrBuilder();

        Transport.ConnectionDetails getConnectionDetails();

        Transport.ConnectionDetailsOrBuilder getConnectionDetailsOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3265getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3265getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        Device.DeviceConfiguration getDeviceConfiguration();

        Device.DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder();

        Device.DeviceFeatures getDeviceFeatures();

        Device.DeviceFeaturesOrBuilder getDeviceFeaturesOrBuilder();

        Device.DeviceInformation getDeviceInformation();

        Device.DeviceInformationOrBuilder getDeviceInformationOrBuilder();

        Common.ErrorCode getErrorCode();

        int getErrorCodeValue();

        /* synthetic */ Object getField(q.g gVar);

        Firmware.FirmwareComponent getFirmwareComponent();

        Firmware.FirmwareComponentOrBuilder getFirmwareComponentOrBuilder();

        Firmware.FirmwareInformation getFirmwareInformation();

        Firmware.FirmwareInformationOrBuilder getFirmwareInformationOrBuilder();

        Firmware.FirmwareUpdatePreferences getFirmwareUpdatePreferences();

        Firmware.FirmwareUpdatePreferencesOrBuilder getFirmwareUpdatePreferencesOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        System.Locales getLocales();

        System.LocalesOrBuilder getLocalesOrBuilder();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        Response.PayloadCase getPayloadCase();

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        StateOuterClass.State getState();

        StateOuterClass.StateOrBuilder getStateOrBuilder();

        /* synthetic */ x2 getUnknownFields();

        System.User getUser();

        System.UserOrBuilder getUserOrBuilder();

        System.Users getUsers();

        System.UsersOrBuilder getUsersOrBuilder();

        boolean hasCentralInformation();

        boolean hasConnectionDetails();

        boolean hasDeviceConfiguration();

        boolean hasDeviceFeatures();

        boolean hasDeviceInformation();

        /* synthetic */ boolean hasField(q.g gVar);

        boolean hasFirmwareComponent();

        boolean hasFirmwareInformation();

        boolean hasFirmwareUpdatePreferences();

        boolean hasLocales();

        /* synthetic */ boolean hasOneof(q.l lVar);

        boolean hasState();

        boolean hasUser();

        boolean hasUsers();

        /* synthetic */ boolean isInitialized();
    }

    static /* synthetic */ class a {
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

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Response_fieldAccessorTable = new k0.g(bVar, new String[]{"ErrorCode", "User", "Users", "Locales", "ConnectionDetails", "CentralInformation", "DeviceInformation", "DeviceConfiguration", "DeviceFeatures", "FirmwareComponent", "FirmwareInformation", "FirmwareUpdatePreferences", com.disney.wdpro.async_messaging.salesforce.b.KEY_STATE, "Payload"});
        q.b bVar2 = (q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ControlEnvelope_fieldAccessorTable = new k0.g(bVar2, new String[]{"Command", "Response", "ResetConnection", "SynchronizeSettings", "KeepAlive", "RemoveDevice", "GetUsers", "GetCurrentUser", "SwitchCurrentUser", "GetLocales", "SetLocale", "LaunchApp", "UpgradeTransport", "SwitchTransport", "GetCentralInformation", "GetDeviceInformation", "GetDeviceConfiguration", "OverrideAssistant", "StartSetup", "CompleteSetup", "NotifyDeviceConfiguration", "UpdateDeviceInformation", "NotifyDeviceInformation", "GetDeviceFeatures", "GetFirmwareInformation", "GetCachedComponent", "ResetCachedComponent", "UpdateComponentSegment", "ApplyFirmware", "GetFirmwareUpdatePreferences", "PushMetrics", "UpdateMetricsMap", "GetState", "SetState", "SynchronizeState", "GetBulkDataManifest", "BulkDataManifestEntry", "RequestBulkDataTransfer", "BulkDataTransferStart", "BulkDataTransferComplete", "StopBulkDataTransfer", "NotifyBulkDataAvailable", "Payload"});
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

    private Accessories() {
    }

    public static q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(z zVar) {
    }

    public static void registerAllExtensions(x xVar) {
        registerAllExtensions((z) xVar);
    }
}
