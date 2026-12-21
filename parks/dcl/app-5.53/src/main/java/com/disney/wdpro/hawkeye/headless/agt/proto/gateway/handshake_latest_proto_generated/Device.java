package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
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
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.LazyStringList;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class Device {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\fdevice.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\u001a\fcommon.proto\"é\u0001\n\rDeviceBattery\u0012\r\n\u0005level\u0018\u0001 \u0001(\r\u0012\r\n\u0005scale\u0018\u0002 \u0001(\r\u0012z\n\u0006status\u0018\u0003 \u0001(\u000e2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceBattery.Status\">\n\u0006Status\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\f\n\bCHARGING\u0010\u0001\u0012\u000f\n\u000bDISCHARGING\u0010\u0002\u0012\b\n\u0004FULL\u0010\u0003\"A\n\u0011FeatureProperties\u0012\u0012\n\nfeature_id\u0018\u0001 \u0001(\r\u0012\u0018\n\u0010envelope_version\u0018\u0002 \u0001(\r\"ò\u0002\n\fDeviceStatus\u0012t\n\u0004link\u0018\u0001 \u0001(\u000e2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ConnectionStatus\u0012t\n\u0004nfmi\u0018\u0002 \u0001(\u000e2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ConnectionStatus\u0012v\n\bpresence\u0018\u0003 \u0001(\u000e2d.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DevicePresence\"¬\u0005\n\u0011DeviceInformation\u0012\u0015\n\rserial_number\u0018\u0001 \u0001(\t\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012}\n\u0014supported_transports\u0018\u0003 \u0003(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport\u0012\u0013\n\u000bdevice_type\u0018\u0004 \u0001(\t\u0012\u0011\n\tdevice_id\u0018\u0005 \u0001(\r\u0012t\n\u0007battery\u0018\u0006 \u0001(\u000b2c.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceBattery\u0012r\n\u0006status\u0018\u0007 \u0001(\u000b2b.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceStatus\u0012\u0015\n\rproduct_color\u0018\b \u0001(\r\u0012\u001a\n\u0012associated_devices\u0018\t \u0003(\r\u0012\u0090\u0001\n\u001csupported_speech_initiations\u0018\n \u0003(\u000e2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechInitiationType\u0012\u001b\n\u0013supported_wakewords\u0018\u000b \u0003(\t\"L\n\u0013DeviceConfiguration\u0012 \n\u0018needs_assistant_override\u0018\u0001 \u0001(\b\u0012\u0013\n\u000bneeds_setup\u0018\u0002 \u0001(\b\")\n\u0014GetDeviceInformation\u0012\u0011\n\tdevice_id\u0018\u0001 \u0001(\r\"\u0018\n\u0016GetDeviceConfiguration\"\u0088\u0001\n\u0011OverrideAssistant\u0012s\n\nerror_code\u0018\u0001 \u0001(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ErrorCode\"\f\n\nStartSetup\"\u0084\u0001\n\rCompleteSetup\u0012s\n\nerror_code\u0018\u0001 \u0001(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ErrorCode\"¥\u0001\n\u0019NotifyDeviceConfiguration\u0012\u0087\u0001\n\u0014device_configuration\u0018\u0001 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceConfiguration\":\n\u0017UpdateDeviceInformation\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u0011\n\tdevice_id\u0018\u0002 \u0001(\r\"\u009f\u0001\n\u0017NotifyDeviceInformation\u0012\u0083\u0001\n\u0012device_information\u0018\u0001 \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceInformation\"Ã\u0001\n\u000eDeviceFeatures\u0012\u0010\n\bfeatures\u0018\u0001 \u0001(\r\u0012\u0019\n\u0011device_attributes\u0018\u0002 \u0001(\r\u0012\u0083\u0001\n\u0012feature_properties\u0018\u0003 \u0003(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FeatureProperties\"\u0013\n\u0011GetDeviceFeatures*v\n\u0010ConnectionStatus\u0012\u001d\n\u0019CONNECTION_STATUS_UNKNOWN\u0010\u0000\u0012\u001f\n\u001bCONNECTION_STATUS_CONNECTED\u0010\u0001\u0012\"\n\u001eCONNECTION_STATUS_DISCONNECTED\u0010\u0002*\u0087\u0001\n\u000eDevicePresence\u0012\u001b\n\u0017DEVICE_PRESENCE_UNKNOWN\u0010\u0000\u0012\u001a\n\u0016DEVICE_PRESENCE_ACTIVE\u0010\u0001\u0012\u001c\n\u0018DEVICE_PRESENCE_INACTIVE\u0010\u0002\u0012\u001e\n\u001aDEVICE_PRESENCE_ACCESSIBLE\u0010\u0003b\u0006proto3"}, new Descriptors.FileDescriptor[]{Common.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_fieldAccessorTable;

    public interface CompleteSetupOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3211getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3211getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Common.ErrorCode getErrorCode();

        int getErrorCodeValue();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface DeviceBatteryOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3256getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3256getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        int getLevel();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        int getScale();

        DeviceBattery.Status getStatus();

        int getStatusValue();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface DeviceConfigurationOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3301getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3301getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        boolean getNeedsAssistantOverride();

        boolean getNeedsSetup();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface DeviceFeaturesOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3345getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3345getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        int getDeviceAttributes();

        FeatureProperties getFeatureProperties(int i);

        int getFeaturePropertiesCount();

        List<FeatureProperties> getFeaturePropertiesList();

        FeaturePropertiesOrBuilder getFeaturePropertiesOrBuilder(int i);

        List<? extends FeaturePropertiesOrBuilder> getFeaturePropertiesOrBuilderList();

        int getFeatures();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface DeviceInformationOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getAssociatedDevices(int i);

        int getAssociatedDevicesCount();

        List<Integer> getAssociatedDevicesList();

        DeviceBattery getBattery();

        DeviceBatteryOrBuilder getBatteryOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3389getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3389getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        int getDeviceId();

        String getDeviceType();

        ByteString getDeviceTypeBytes();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        String getName();

        ByteString getNameBytes();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        int getProductColor();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        String getSerialNumber();

        ByteString getSerialNumberBytes();

        DeviceStatus getStatus();

        DeviceStatusOrBuilder getStatusOrBuilder();

        Common.SpeechInitiationType getSupportedSpeechInitiations(int i);

        int getSupportedSpeechInitiationsCount();

        List<Common.SpeechInitiationType> getSupportedSpeechInitiationsList();

        int getSupportedSpeechInitiationsValue(int i);

        List<Integer> getSupportedSpeechInitiationsValueList();

        Common.Transport getSupportedTransports(int i);

        int getSupportedTransportsCount();

        List<Common.Transport> getSupportedTransportsList();

        int getSupportedTransportsValue(int i);

        List<Integer> getSupportedTransportsValueList();

        String getSupportedWakewords(int i);

        ByteString getSupportedWakewordsBytes(int i);

        int getSupportedWakewordsCount();

        /* JADX INFO: renamed from: getSupportedWakewordsList */
        List<String> mo3390getSupportedWakewordsList();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasBattery();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasStatus();

        /* synthetic */ boolean isInitialized();
    }

    public interface DeviceStatusOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3435getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3435getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        ConnectionStatus getLink();

        int getLinkValue();

        ConnectionStatus getNfmi();

        int getNfmiValue();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        DevicePresence getPresence();

        int getPresenceValue();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface FeaturePropertiesOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3479getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3479getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        int getEnvelopeVersion();

        int getFeatureId();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface GetDeviceConfigurationOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3523getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3523getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface GetDeviceFeaturesOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3567getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3567getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface GetDeviceInformationOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3611getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3611getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        int getDeviceId();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface NotifyDeviceConfigurationOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3655getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3655getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        DeviceConfiguration getDeviceConfiguration();

        DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasDeviceConfiguration();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface NotifyDeviceInformationOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3699getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3699getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        DeviceInformation getDeviceInformation();

        DeviceInformationOrBuilder getDeviceInformationOrBuilder();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasDeviceInformation();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface OverrideAssistantOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3743getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3743getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Common.ErrorCode getErrorCode();

        int getErrorCodeValue();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface StartSetupOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3787getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3787getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface UpdateDeviceInformationOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3831getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3831getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        int getDeviceId();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        String getName();

        ByteString getNameBytes();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private Device() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public enum ConnectionStatus implements Internal.EnumLite {
        CONNECTION_STATUS_UNKNOWN(0),
        CONNECTION_STATUS_CONNECTED(1),
        CONNECTION_STATUS_DISCONNECTED(2),
        UNRECOGNIZED(-1);

        public static final int CONNECTION_STATUS_CONNECTED_VALUE = 1;
        public static final int CONNECTION_STATUS_DISCONNECTED_VALUE = 2;
        public static final int CONNECTION_STATUS_UNKNOWN_VALUE = 0;
        private final int value;
        private static final Internal.EnumLiteMap<ConnectionStatus> internalValueMap = new Internal.EnumLiteMap<ConnectionStatus>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.ConnectionStatus.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public ConnectionStatus m3254findValueByNumber(int i) {
                return ConnectionStatus.forNumber(i);
            }
        };
        private static final ConnectionStatus[] VALUES = values();

        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static ConnectionStatus valueOf(int i) {
            return forNumber(i);
        }

        public static ConnectionStatus forNumber(int i) {
            if (i == 0) {
                return CONNECTION_STATUS_UNKNOWN;
            }
            if (i == 1) {
                return CONNECTION_STATUS_CONNECTED;
            }
            if (i != 2) {
                return null;
            }
            return CONNECTION_STATUS_DISCONNECTED;
        }

        public static Internal.EnumLiteMap<ConnectionStatus> internalGetValueMap() {
            return internalValueMap;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return (Descriptors.EnumValueDescriptor) getDescriptor().getValues().get(ordinal());
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) Device.getDescriptor().getEnumTypes().get(0);
        }

        public static ConnectionStatus valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        ConnectionStatus(int i) {
            this.value = i;
        }
    }

    public enum DevicePresence implements Internal.EnumLite {
        DEVICE_PRESENCE_UNKNOWN(0),
        DEVICE_PRESENCE_ACTIVE(1),
        DEVICE_PRESENCE_INACTIVE(2),
        DEVICE_PRESENCE_ACCESSIBLE(3),
        UNRECOGNIZED(-1);

        public static final int DEVICE_PRESENCE_ACCESSIBLE_VALUE = 3;
        public static final int DEVICE_PRESENCE_ACTIVE_VALUE = 1;
        public static final int DEVICE_PRESENCE_INACTIVE_VALUE = 2;
        public static final int DEVICE_PRESENCE_UNKNOWN_VALUE = 0;
        private final int value;
        private static final Internal.EnumLiteMap<DevicePresence> internalValueMap = new Internal.EnumLiteMap<DevicePresence>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DevicePresence.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DevicePresence m3433findValueByNumber(int i) {
                return DevicePresence.forNumber(i);
            }
        };
        private static final DevicePresence[] VALUES = values();

        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static DevicePresence valueOf(int i) {
            return forNumber(i);
        }

        public static DevicePresence forNumber(int i) {
            if (i == 0) {
                return DEVICE_PRESENCE_UNKNOWN;
            }
            if (i == 1) {
                return DEVICE_PRESENCE_ACTIVE;
            }
            if (i == 2) {
                return DEVICE_PRESENCE_INACTIVE;
            }
            if (i != 3) {
                return null;
            }
            return DEVICE_PRESENCE_ACCESSIBLE;
        }

        public static Internal.EnumLiteMap<DevicePresence> internalGetValueMap() {
            return internalValueMap;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return (Descriptors.EnumValueDescriptor) getDescriptor().getValues().get(ordinal());
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) Device.getDescriptor().getEnumTypes().get(1);
        }

        public static DevicePresence valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        DevicePresence(int i) {
            this.value = i;
        }
    }

    public static final class DeviceBattery extends GeneratedMessageV3 implements DeviceBatteryOrBuilder {
        public static final int LEVEL_FIELD_NUMBER = 1;
        public static final int SCALE_FIELD_NUMBER = 2;
        public static final int STATUS_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int level_;
        private byte memoizedIsInitialized;
        private int scale_;
        private int status_;
        private static final DeviceBattery DEFAULT_INSTANCE = new DeviceBattery();
        private static final Parser<DeviceBattery> PARSER = new AbstractParser<DeviceBattery>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBattery.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceBattery m3262parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = DeviceBattery.newBuilder();
                try {
                    builderNewBuilder.m3289mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3268buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3268buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3268buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3268buildPartial());
                }
            }
        };

        private DeviceBattery(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.level_ = 0;
            this.scale_ = 0;
            this.status_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceBattery() {
            this.level_ = 0;
            this.scale_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.status_ = 0;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceBattery();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceBattery.class, Builder.class);
        }

        public enum Status implements Internal.EnumLite {
            UNKNOWN(0),
            CHARGING(1),
            DISCHARGING(2),
            FULL(3),
            UNRECOGNIZED(-1);

            public static final int CHARGING_VALUE = 1;
            public static final int DISCHARGING_VALUE = 2;
            public static final int FULL_VALUE = 3;
            public static final int UNKNOWN_VALUE = 0;
            private final int value;
            private static final Internal.EnumLiteMap<Status> internalValueMap = new Internal.EnumLiteMap<Status>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBattery.Status.1
                /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
                public Status m3299findValueByNumber(int i) {
                    return Status.forNumber(i);
                }
            };
            private static final Status[] VALUES = values();

            public final int getNumber() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                return this.value;
            }

            @Deprecated
            public static Status valueOf(int i) {
                return forNumber(i);
            }

            public static Status forNumber(int i) {
                if (i == 0) {
                    return UNKNOWN;
                }
                if (i == 1) {
                    return CHARGING;
                }
                if (i == 2) {
                    return DISCHARGING;
                }
                if (i != 3) {
                    return null;
                }
                return FULL;
            }

            public static Internal.EnumLiteMap<Status> internalGetValueMap() {
                return internalValueMap;
            }

            public final Descriptors.EnumValueDescriptor getValueDescriptor() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                }
                return (Descriptors.EnumValueDescriptor) getDescriptor().getValues().get(ordinal());
            }

            public final Descriptors.EnumDescriptor getDescriptorForType() {
                return getDescriptor();
            }

            public static final Descriptors.EnumDescriptor getDescriptor() {
                return (Descriptors.EnumDescriptor) DeviceBattery.getDescriptor().getEnumTypes().get(0);
            }

            public static Status valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                if (enumValueDescriptor.getType() != getDescriptor()) {
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }

            Status(int i) {
                this.value = i;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        public int getLevel() {
            return this.level_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        public int getScale() {
            return this.scale_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        public int getStatusValue() {
            return this.status_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        public Status getStatus() {
            Status statusForNumber = Status.forNumber(this.status_);
            return statusForNumber == null ? Status.UNRECOGNIZED : statusForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.level_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.scale_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            if (this.status_ != Status.UNKNOWN.getNumber()) {
                codedOutputStream.writeEnum(3, this.status_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.level_;
            int iComputeUInt32Size = i2 != 0 ? CodedOutputStream.computeUInt32Size(1, i2) : 0;
            int i3 = this.scale_;
            if (i3 != 0) {
                iComputeUInt32Size += CodedOutputStream.computeUInt32Size(2, i3);
            }
            if (this.status_ != Status.UNKNOWN.getNumber()) {
                iComputeUInt32Size += CodedOutputStream.computeEnumSize(3, this.status_);
            }
            int serializedSize = iComputeUInt32Size + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceBattery)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceBattery deviceBattery = (DeviceBattery) obj;
            return getLevel() == deviceBattery.getLevel() && getScale() == deviceBattery.getScale() && this.status_ == deviceBattery.status_ && getUnknownFields().equals(deviceBattery.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getLevel()) * 37) + 2) * 53) + getScale()) * 37) + 3) * 53) + this.status_) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static DeviceBattery parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeviceBattery) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceBattery parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceBattery) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceBattery parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeviceBattery) PARSER.parseFrom(byteString);
        }

        public static DeviceBattery parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceBattery) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceBattery parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeviceBattery) PARSER.parseFrom(bArr);
        }

        public static DeviceBattery parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceBattery) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceBattery parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceBattery parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceBattery parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceBattery parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceBattery parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceBattery parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3259newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3261toBuilder();
        }

        public static Builder newBuilder(DeviceBattery deviceBattery) {
            return DEFAULT_INSTANCE.m3261toBuilder().mergeFrom(deviceBattery);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3261toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3258newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceBatteryOrBuilder {
            private int bitField0_;
            private int level_;
            private int scale_;
            private int status_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceBattery.class, Builder.class);
            }

            private Builder() {
                this.status_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.status_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3272clear() {
                super.clear();
                this.bitField0_ = 0;
                this.level_ = 0;
                this.scale_ = 0;
                this.status_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceBattery mo3256getDefaultInstanceForType() {
                return DeviceBattery.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceBattery m3266build() throws UninitializedMessageException {
                DeviceBattery deviceBatteryM3268buildPartial = m3268buildPartial();
                if (deviceBatteryM3268buildPartial.isInitialized()) {
                    return deviceBatteryM3268buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(deviceBatteryM3268buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceBattery m3268buildPartial() {
                DeviceBattery deviceBattery = new DeviceBattery(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(deviceBattery);
                }
                onBuilt();
                return deviceBattery;
            }

            private void buildPartial0(DeviceBattery deviceBattery) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    deviceBattery.level_ = this.level_;
                }
                if ((i & 2) != 0) {
                    deviceBattery.scale_ = this.scale_;
                }
                if ((i & 4) != 0) {
                    deviceBattery.status_ = this.status_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3283clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3294setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3274clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3277clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3296setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3264addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3288mergeFrom(Message message) {
                if (message instanceof DeviceBattery) {
                    return mergeFrom((DeviceBattery) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceBattery deviceBattery) {
                if (deviceBattery == DeviceBattery.getDefaultInstance()) {
                    return this;
                }
                if (deviceBattery.getLevel() != 0) {
                    setLevel(deviceBattery.getLevel());
                }
                if (deviceBattery.getScale() != 0) {
                    setScale(deviceBattery.getScale());
                }
                if (deviceBattery.status_ != 0) {
                    setStatusValue(deviceBattery.getStatusValue());
                }
                m3292mergeUnknownFields(deviceBattery.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3289mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.level_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.scale_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 2;
                                } else if (tag == 24) {
                                    this.status_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 4;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public int getLevel() {
                return this.level_;
            }

            public Builder setLevel(int i) {
                this.level_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearLevel() {
                this.bitField0_ &= -2;
                this.level_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public int getScale() {
                return this.scale_;
            }

            public Builder setScale(int i) {
                this.scale_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearScale() {
                this.bitField0_ &= -3;
                this.scale_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public int getStatusValue() {
                return this.status_;
            }

            public Builder setStatusValue(int i) {
                this.status_ = i;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public Status getStatus() {
                Status statusForNumber = Status.forNumber(this.status_);
                return statusForNumber == null ? Status.UNRECOGNIZED : statusForNumber;
            }

            public Builder setStatus(Status status) {
                status.getClass();
                this.bitField0_ |= 4;
                this.status_ = status.getNumber();
                onChanged();
                return this;
            }

            public Builder clearStatus() {
                this.bitField0_ &= -5;
                this.status_ = 0;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3298setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3292mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static DeviceBattery getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceBattery> parser() {
            return PARSER;
        }

        public Parser<DeviceBattery> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeviceBattery mo3256getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class FeatureProperties extends GeneratedMessageV3 implements FeaturePropertiesOrBuilder {
        public static final int ENVELOPE_VERSION_FIELD_NUMBER = 2;
        public static final int FEATURE_ID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int envelopeVersion_;
        private int featureId_;
        private byte memoizedIsInitialized;
        private static final FeatureProperties DEFAULT_INSTANCE = new FeatureProperties();
        private static final Parser<FeatureProperties> PARSER = new AbstractParser<FeatureProperties>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeatureProperties.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public FeatureProperties m3485parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = FeatureProperties.newBuilder();
                try {
                    builderNewBuilder.m3512mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3491buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3491buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3491buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3491buildPartial());
                }
            }
        };

        private FeatureProperties(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.featureId_ = 0;
            this.envelopeVersion_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private FeatureProperties() {
            this.featureId_ = 0;
            this.envelopeVersion_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new FeatureProperties();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_fieldAccessorTable.ensureFieldAccessorsInitialized(FeatureProperties.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
        public int getFeatureId() {
            return this.featureId_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
        public int getEnvelopeVersion() {
            return this.envelopeVersion_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.featureId_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.envelopeVersion_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.featureId_;
            int iComputeUInt32Size = i2 != 0 ? CodedOutputStream.computeUInt32Size(1, i2) : 0;
            int i3 = this.envelopeVersion_;
            if (i3 != 0) {
                iComputeUInt32Size += CodedOutputStream.computeUInt32Size(2, i3);
            }
            int serializedSize = iComputeUInt32Size + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FeatureProperties)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            FeatureProperties featureProperties = (FeatureProperties) obj;
            return getFeatureId() == featureProperties.getFeatureId() && getEnvelopeVersion() == featureProperties.getEnvelopeVersion() && getUnknownFields().equals(featureProperties.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getFeatureId()) * 37) + 2) * 53) + getEnvelopeVersion()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static FeatureProperties parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FeatureProperties) PARSER.parseFrom(byteBuffer);
        }

        public static FeatureProperties parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FeatureProperties) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static FeatureProperties parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FeatureProperties) PARSER.parseFrom(byteString);
        }

        public static FeatureProperties parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FeatureProperties) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static FeatureProperties parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FeatureProperties) PARSER.parseFrom(bArr);
        }

        public static FeatureProperties parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FeatureProperties) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static FeatureProperties parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static FeatureProperties parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FeatureProperties parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static FeatureProperties parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FeatureProperties parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static FeatureProperties parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3482newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3484toBuilder();
        }

        public static Builder newBuilder(FeatureProperties featureProperties) {
            return DEFAULT_INSTANCE.m3484toBuilder().mergeFrom(featureProperties);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3484toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3481newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements FeaturePropertiesOrBuilder {
            private int bitField0_;
            private int envelopeVersion_;
            private int featureId_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_fieldAccessorTable.ensureFieldAccessorsInitialized(FeatureProperties.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3495clear() {
                super.clear();
                this.bitField0_ = 0;
                this.featureId_ = 0;
                this.envelopeVersion_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FeatureProperties mo3479getDefaultInstanceForType() {
                return FeatureProperties.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FeatureProperties m3489build() throws UninitializedMessageException {
                FeatureProperties featurePropertiesM3491buildPartial = m3491buildPartial();
                if (featurePropertiesM3491buildPartial.isInitialized()) {
                    return featurePropertiesM3491buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(featurePropertiesM3491buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FeatureProperties m3491buildPartial() {
                FeatureProperties featureProperties = new FeatureProperties(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(featureProperties);
                }
                onBuilt();
                return featureProperties;
            }

            private void buildPartial0(FeatureProperties featureProperties) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    featureProperties.featureId_ = this.featureId_;
                }
                if ((i & 2) != 0) {
                    featureProperties.envelopeVersion_ = this.envelopeVersion_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3506clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3517setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3497clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3500clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3519setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3487addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3511mergeFrom(Message message) {
                if (message instanceof FeatureProperties) {
                    return mergeFrom((FeatureProperties) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(FeatureProperties featureProperties) {
                if (featureProperties == FeatureProperties.getDefaultInstance()) {
                    return this;
                }
                if (featureProperties.getFeatureId() != 0) {
                    setFeatureId(featureProperties.getFeatureId());
                }
                if (featureProperties.getEnvelopeVersion() != 0) {
                    setEnvelopeVersion(featureProperties.getEnvelopeVersion());
                }
                m3515mergeUnknownFields(featureProperties.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3512mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.featureId_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.envelopeVersion_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 2;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
            public int getFeatureId() {
                return this.featureId_;
            }

            public Builder setFeatureId(int i) {
                this.featureId_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearFeatureId() {
                this.bitField0_ &= -2;
                this.featureId_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
            public int getEnvelopeVersion() {
                return this.envelopeVersion_;
            }

            public Builder setEnvelopeVersion(int i) {
                this.envelopeVersion_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearEnvelopeVersion() {
                this.bitField0_ &= -3;
                this.envelopeVersion_ = 0;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3521setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3515mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static FeatureProperties getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<FeatureProperties> parser() {
            return PARSER;
        }

        public Parser<FeatureProperties> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public FeatureProperties mo3479getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class DeviceStatus extends GeneratedMessageV3 implements DeviceStatusOrBuilder {
        public static final int LINK_FIELD_NUMBER = 1;
        public static final int NFMI_FIELD_NUMBER = 2;
        public static final int PRESENCE_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int link_;
        private byte memoizedIsInitialized;
        private int nfmi_;
        private int presence_;
        private static final DeviceStatus DEFAULT_INSTANCE = new DeviceStatus();
        private static final Parser<DeviceStatus> PARSER = new AbstractParser<DeviceStatus>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatus.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceStatus m3441parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = DeviceStatus.newBuilder();
                try {
                    builderNewBuilder.m3468mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3447buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3447buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3447buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3447buildPartial());
                }
            }
        };

        private DeviceStatus(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.link_ = 0;
            this.nfmi_ = 0;
            this.presence_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceStatus() {
            this.memoizedIsInitialized = (byte) -1;
            this.link_ = 0;
            this.nfmi_ = 0;
            this.presence_ = 0;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceStatus();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceStatus.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public int getLinkValue() {
            return this.link_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public ConnectionStatus getLink() {
            ConnectionStatus connectionStatusForNumber = ConnectionStatus.forNumber(this.link_);
            return connectionStatusForNumber == null ? ConnectionStatus.UNRECOGNIZED : connectionStatusForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public int getNfmiValue() {
            return this.nfmi_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public ConnectionStatus getNfmi() {
            ConnectionStatus connectionStatusForNumber = ConnectionStatus.forNumber(this.nfmi_);
            return connectionStatusForNumber == null ? ConnectionStatus.UNRECOGNIZED : connectionStatusForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public int getPresenceValue() {
            return this.presence_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public DevicePresence getPresence() {
            DevicePresence devicePresenceForNumber = DevicePresence.forNumber(this.presence_);
            return devicePresenceForNumber == null ? DevicePresence.UNRECOGNIZED : devicePresenceForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.link_;
            ConnectionStatus connectionStatus = ConnectionStatus.CONNECTION_STATUS_UNKNOWN;
            if (i != connectionStatus.getNumber()) {
                codedOutputStream.writeEnum(1, this.link_);
            }
            if (this.nfmi_ != connectionStatus.getNumber()) {
                codedOutputStream.writeEnum(2, this.nfmi_);
            }
            if (this.presence_ != DevicePresence.DEVICE_PRESENCE_UNKNOWN.getNumber()) {
                codedOutputStream.writeEnum(3, this.presence_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.link_;
            ConnectionStatus connectionStatus = ConnectionStatus.CONNECTION_STATUS_UNKNOWN;
            int iComputeEnumSize = i2 != connectionStatus.getNumber() ? CodedOutputStream.computeEnumSize(1, this.link_) : 0;
            if (this.nfmi_ != connectionStatus.getNumber()) {
                iComputeEnumSize += CodedOutputStream.computeEnumSize(2, this.nfmi_);
            }
            if (this.presence_ != DevicePresence.DEVICE_PRESENCE_UNKNOWN.getNumber()) {
                iComputeEnumSize += CodedOutputStream.computeEnumSize(3, this.presence_);
            }
            int serializedSize = iComputeEnumSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceStatus)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceStatus deviceStatus = (DeviceStatus) obj;
            return this.link_ == deviceStatus.link_ && this.nfmi_ == deviceStatus.nfmi_ && this.presence_ == deviceStatus.presence_ && getUnknownFields().equals(deviceStatus.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.link_) * 37) + 2) * 53) + this.nfmi_) * 37) + 3) * 53) + this.presence_) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static DeviceStatus parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeviceStatus) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceStatus) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceStatus parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeviceStatus) PARSER.parseFrom(byteString);
        }

        public static DeviceStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceStatus) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceStatus parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeviceStatus) PARSER.parseFrom(bArr);
        }

        public static DeviceStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceStatus) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceStatus parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceStatus parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceStatus parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3438newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3440toBuilder();
        }

        public static Builder newBuilder(DeviceStatus deviceStatus) {
            return DEFAULT_INSTANCE.m3440toBuilder().mergeFrom(deviceStatus);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3440toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3437newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceStatusOrBuilder {
            private int bitField0_;
            private int link_;
            private int nfmi_;
            private int presence_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceStatus.class, Builder.class);
            }

            private Builder() {
                this.link_ = 0;
                this.nfmi_ = 0;
                this.presence_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.link_ = 0;
                this.nfmi_ = 0;
                this.presence_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3451clear() {
                super.clear();
                this.bitField0_ = 0;
                this.link_ = 0;
                this.nfmi_ = 0;
                this.presence_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceStatus mo3435getDefaultInstanceForType() {
                return DeviceStatus.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceStatus m3445build() throws UninitializedMessageException {
                DeviceStatus deviceStatusM3447buildPartial = m3447buildPartial();
                if (deviceStatusM3447buildPartial.isInitialized()) {
                    return deviceStatusM3447buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(deviceStatusM3447buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceStatus m3447buildPartial() {
                DeviceStatus deviceStatus = new DeviceStatus(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(deviceStatus);
                }
                onBuilt();
                return deviceStatus;
            }

            private void buildPartial0(DeviceStatus deviceStatus) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    deviceStatus.link_ = this.link_;
                }
                if ((i & 2) != 0) {
                    deviceStatus.nfmi_ = this.nfmi_;
                }
                if ((i & 4) != 0) {
                    deviceStatus.presence_ = this.presence_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3462clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3473setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3453clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3456clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3475setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3443addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3467mergeFrom(Message message) {
                if (message instanceof DeviceStatus) {
                    return mergeFrom((DeviceStatus) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceStatus deviceStatus) {
                if (deviceStatus == DeviceStatus.getDefaultInstance()) {
                    return this;
                }
                if (deviceStatus.link_ != 0) {
                    setLinkValue(deviceStatus.getLinkValue());
                }
                if (deviceStatus.nfmi_ != 0) {
                    setNfmiValue(deviceStatus.getNfmiValue());
                }
                if (deviceStatus.presence_ != 0) {
                    setPresenceValue(deviceStatus.getPresenceValue());
                }
                m3471mergeUnknownFields(deviceStatus.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3468mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.link_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.nfmi_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 2;
                                } else if (tag == 24) {
                                    this.presence_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 4;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public int getLinkValue() {
                return this.link_;
            }

            public Builder setLinkValue(int i) {
                this.link_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public ConnectionStatus getLink() {
                ConnectionStatus connectionStatusForNumber = ConnectionStatus.forNumber(this.link_);
                return connectionStatusForNumber == null ? ConnectionStatus.UNRECOGNIZED : connectionStatusForNumber;
            }

            public Builder setLink(ConnectionStatus connectionStatus) {
                connectionStatus.getClass();
                this.bitField0_ |= 1;
                this.link_ = connectionStatus.getNumber();
                onChanged();
                return this;
            }

            public Builder clearLink() {
                this.bitField0_ &= -2;
                this.link_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public int getNfmiValue() {
                return this.nfmi_;
            }

            public Builder setNfmiValue(int i) {
                this.nfmi_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public ConnectionStatus getNfmi() {
                ConnectionStatus connectionStatusForNumber = ConnectionStatus.forNumber(this.nfmi_);
                return connectionStatusForNumber == null ? ConnectionStatus.UNRECOGNIZED : connectionStatusForNumber;
            }

            public Builder setNfmi(ConnectionStatus connectionStatus) {
                connectionStatus.getClass();
                this.bitField0_ |= 2;
                this.nfmi_ = connectionStatus.getNumber();
                onChanged();
                return this;
            }

            public Builder clearNfmi() {
                this.bitField0_ &= -3;
                this.nfmi_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public int getPresenceValue() {
                return this.presence_;
            }

            public Builder setPresenceValue(int i) {
                this.presence_ = i;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public DevicePresence getPresence() {
                DevicePresence devicePresenceForNumber = DevicePresence.forNumber(this.presence_);
                return devicePresenceForNumber == null ? DevicePresence.UNRECOGNIZED : devicePresenceForNumber;
            }

            public Builder setPresence(DevicePresence devicePresence) {
                devicePresence.getClass();
                this.bitField0_ |= 4;
                this.presence_ = devicePresence.getNumber();
                onChanged();
                return this;
            }

            public Builder clearPresence() {
                this.bitField0_ &= -5;
                this.presence_ = 0;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3477setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3471mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static DeviceStatus getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceStatus> parser() {
            return PARSER;
        }

        public Parser<DeviceStatus> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeviceStatus mo3435getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class DeviceInformation extends GeneratedMessageV3 implements DeviceInformationOrBuilder {
        public static final int ASSOCIATED_DEVICES_FIELD_NUMBER = 9;
        public static final int BATTERY_FIELD_NUMBER = 6;
        public static final int DEVICE_ID_FIELD_NUMBER = 5;
        public static final int DEVICE_TYPE_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int PRODUCT_COLOR_FIELD_NUMBER = 8;
        public static final int SERIAL_NUMBER_FIELD_NUMBER = 1;
        public static final int STATUS_FIELD_NUMBER = 7;
        public static final int SUPPORTED_SPEECH_INITIATIONS_FIELD_NUMBER = 10;
        public static final int SUPPORTED_TRANSPORTS_FIELD_NUMBER = 3;
        public static final int SUPPORTED_WAKEWORDS_FIELD_NUMBER = 11;
        private static final long serialVersionUID = 0;
        private int associatedDevicesMemoizedSerializedSize;
        private Internal.IntList associatedDevices_;
        private DeviceBattery battery_;
        private int deviceId_;
        private volatile Object deviceType_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private int productColor_;
        private volatile Object serialNumber_;
        private DeviceStatus status_;
        private int supportedSpeechInitiationsMemoizedSerializedSize;
        private List<Integer> supportedSpeechInitiations_;
        private int supportedTransportsMemoizedSerializedSize;
        private List<Integer> supportedTransports_;
        private LazyStringList supportedWakewords_;
        private static final Internal.ListAdapter.Converter<Integer, Common.Transport> supportedTransports_converter_ = new Internal.ListAdapter.Converter<Integer, Common.Transport>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformation.1
            public Common.Transport convert(Integer num) {
                Common.Transport transportForNumber = Common.Transport.forNumber(num.intValue());
                return transportForNumber == null ? Common.Transport.UNRECOGNIZED : transportForNumber;
            }
        };
        private static final Internal.ListAdapter.Converter<Integer, Common.SpeechInitiationType> supportedSpeechInitiations_converter_ = new Internal.ListAdapter.Converter<Integer, Common.SpeechInitiationType>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformation.2
            public Common.SpeechInitiationType convert(Integer num) {
                Common.SpeechInitiationType speechInitiationTypeForNumber = Common.SpeechInitiationType.forNumber(num.intValue());
                return speechInitiationTypeForNumber == null ? Common.SpeechInitiationType.UNRECOGNIZED : speechInitiationTypeForNumber;
            }
        };
        private static final DeviceInformation DEFAULT_INSTANCE = new DeviceInformation();
        private static final Parser<DeviceInformation> PARSER = new AbstractParser<DeviceInformation>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformation.3
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceInformation m3396parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = DeviceInformation.newBuilder();
                try {
                    builderNewBuilder.m3423mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3402buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3402buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3402buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3402buildPartial());
                }
            }
        };

        private DeviceInformation(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.serialNumber_ = "";
            this.name_ = "";
            this.deviceType_ = "";
            this.deviceId_ = 0;
            this.productColor_ = 0;
            this.associatedDevicesMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceInformation() {
            this.serialNumber_ = "";
            this.name_ = "";
            this.deviceType_ = "";
            this.deviceId_ = 0;
            this.productColor_ = 0;
            this.associatedDevicesMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.serialNumber_ = "";
            this.name_ = "";
            List<Integer> list = Collections.EMPTY_LIST;
            this.supportedTransports_ = list;
            this.deviceType_ = "";
            this.associatedDevices_ = GeneratedMessageV3.emptyIntList();
            this.supportedSpeechInitiations_ = list;
            this.supportedWakewords_ = LazyStringArrayList.EMPTY;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceInformation();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceInformation.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public String getSerialNumber() {
            Object obj = this.serialNumber_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.serialNumber_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public ByteString getSerialNumberBytes() {
            Object obj = this.serialNumber_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.serialNumber_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public List<Common.Transport> getSupportedTransportsList() {
            return new Internal.ListAdapter(this.supportedTransports_, supportedTransports_converter_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getSupportedTransportsCount() {
            return this.supportedTransports_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public Common.Transport getSupportedTransports(int i) {
            return (Common.Transport) supportedTransports_converter_.convert(this.supportedTransports_.get(i));
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public List<Integer> getSupportedTransportsValueList() {
            return this.supportedTransports_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getSupportedTransportsValue(int i) {
            return this.supportedTransports_.get(i).intValue();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public String getDeviceType() {
            Object obj = this.deviceType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceType_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public ByteString getDeviceTypeBytes() {
            Object obj = this.deviceType_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.deviceType_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public boolean hasBattery() {
            return this.battery_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public DeviceBattery getBattery() {
            DeviceBattery deviceBattery = this.battery_;
            return deviceBattery == null ? DeviceBattery.getDefaultInstance() : deviceBattery;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public DeviceBatteryOrBuilder getBatteryOrBuilder() {
            DeviceBattery deviceBattery = this.battery_;
            return deviceBattery == null ? DeviceBattery.getDefaultInstance() : deviceBattery;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public boolean hasStatus() {
            return this.status_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public DeviceStatus getStatus() {
            DeviceStatus deviceStatus = this.status_;
            return deviceStatus == null ? DeviceStatus.getDefaultInstance() : deviceStatus;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public DeviceStatusOrBuilder getStatusOrBuilder() {
            DeviceStatus deviceStatus = this.status_;
            return deviceStatus == null ? DeviceStatus.getDefaultInstance() : deviceStatus;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getProductColor() {
            return this.productColor_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public List<Integer> getAssociatedDevicesList() {
            return this.associatedDevices_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getAssociatedDevicesCount() {
            return this.associatedDevices_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getAssociatedDevices(int i) {
            return this.associatedDevices_.getInt(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public List<Common.SpeechInitiationType> getSupportedSpeechInitiationsList() {
            return new Internal.ListAdapter(this.supportedSpeechInitiations_, supportedSpeechInitiations_converter_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getSupportedSpeechInitiationsCount() {
            return this.supportedSpeechInitiations_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public Common.SpeechInitiationType getSupportedSpeechInitiations(int i) {
            return (Common.SpeechInitiationType) supportedSpeechInitiations_converter_.convert(this.supportedSpeechInitiations_.get(i));
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public List<Integer> getSupportedSpeechInitiationsValueList() {
            return this.supportedSpeechInitiations_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getSupportedSpeechInitiationsValue(int i) {
            return this.supportedSpeechInitiations_.get(i).intValue();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        /* JADX INFO: renamed from: getSupportedWakewordsList, reason: merged with bridge method [inline-methods] */
        public ProtocolStringList mo3390getSupportedWakewordsList() {
            return this.supportedWakewords_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getSupportedWakewordsCount() {
            return this.supportedWakewords_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public String getSupportedWakewords(int i) {
            return (String) this.supportedWakewords_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public ByteString getSupportedWakewordsBytes(int i) {
            return this.supportedWakewords_.getByteString(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if (!GeneratedMessageV3.isStringEmpty(this.serialNumber_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.serialNumber_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.name_);
            }
            if (getSupportedTransportsList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(26);
                codedOutputStream.writeUInt32NoTag(this.supportedTransportsMemoizedSerializedSize);
            }
            for (int i = 0; i < this.supportedTransports_.size(); i++) {
                codedOutputStream.writeEnumNoTag(this.supportedTransports_.get(i).intValue());
            }
            if (!GeneratedMessageV3.isStringEmpty(this.deviceType_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.deviceType_);
            }
            int i2 = this.deviceId_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(5, i2);
            }
            if (this.battery_ != null) {
                codedOutputStream.writeMessage(6, getBattery());
            }
            if (this.status_ != null) {
                codedOutputStream.writeMessage(7, getStatus());
            }
            int i3 = this.productColor_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(8, i3);
            }
            if (getAssociatedDevicesList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(74);
                codedOutputStream.writeUInt32NoTag(this.associatedDevicesMemoizedSerializedSize);
            }
            for (int i4 = 0; i4 < this.associatedDevices_.size(); i4++) {
                codedOutputStream.writeUInt32NoTag(this.associatedDevices_.getInt(i4));
            }
            if (getSupportedSpeechInitiationsList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(82);
                codedOutputStream.writeUInt32NoTag(this.supportedSpeechInitiationsMemoizedSerializedSize);
            }
            for (int i5 = 0; i5 < this.supportedSpeechInitiations_.size(); i5++) {
                codedOutputStream.writeEnumNoTag(this.supportedSpeechInitiations_.get(i5).intValue());
            }
            for (int i6 = 0; i6 < this.supportedWakewords_.size(); i6++) {
                GeneratedMessageV3.writeString(codedOutputStream, 11, this.supportedWakewords_.getRaw(i6));
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.serialNumber_) ? GeneratedMessageV3.computeStringSize(1, this.serialNumber_) : 0;
            if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.name_);
            }
            int iComputeEnumSizeNoTag = 0;
            for (int i2 = 0; i2 < this.supportedTransports_.size(); i2++) {
                iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(this.supportedTransports_.get(i2).intValue());
            }
            int iComputeUInt32Size = iComputeStringSize + iComputeEnumSizeNoTag;
            if (!getSupportedTransportsList().isEmpty()) {
                iComputeUInt32Size = iComputeUInt32Size + 1 + CodedOutputStream.computeUInt32SizeNoTag(iComputeEnumSizeNoTag);
            }
            this.supportedTransportsMemoizedSerializedSize = iComputeEnumSizeNoTag;
            if (!GeneratedMessageV3.isStringEmpty(this.deviceType_)) {
                iComputeUInt32Size += GeneratedMessageV3.computeStringSize(4, this.deviceType_);
            }
            int i3 = this.deviceId_;
            if (i3 != 0) {
                iComputeUInt32Size += CodedOutputStream.computeUInt32Size(5, i3);
            }
            if (this.battery_ != null) {
                iComputeUInt32Size += CodedOutputStream.computeMessageSize(6, getBattery());
            }
            if (this.status_ != null) {
                iComputeUInt32Size += CodedOutputStream.computeMessageSize(7, getStatus());
            }
            int i4 = this.productColor_;
            if (i4 != 0) {
                iComputeUInt32Size += CodedOutputStream.computeUInt32Size(8, i4);
            }
            int iComputeUInt32SizeNoTag = 0;
            for (int i5 = 0; i5 < this.associatedDevices_.size(); i5++) {
                iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(this.associatedDevices_.getInt(i5));
            }
            int iComputeInt32SizeNoTag = iComputeUInt32Size + iComputeUInt32SizeNoTag;
            if (!getAssociatedDevicesList().isEmpty()) {
                iComputeInt32SizeNoTag = iComputeInt32SizeNoTag + 1 + CodedOutputStream.computeInt32SizeNoTag(iComputeUInt32SizeNoTag);
            }
            this.associatedDevicesMemoizedSerializedSize = iComputeUInt32SizeNoTag;
            int iComputeEnumSizeNoTag2 = 0;
            for (int i6 = 0; i6 < this.supportedSpeechInitiations_.size(); i6++) {
                iComputeEnumSizeNoTag2 += CodedOutputStream.computeEnumSizeNoTag(this.supportedSpeechInitiations_.get(i6).intValue());
            }
            int iComputeUInt32SizeNoTag2 = iComputeInt32SizeNoTag + iComputeEnumSizeNoTag2;
            if (!getSupportedSpeechInitiationsList().isEmpty()) {
                iComputeUInt32SizeNoTag2 = iComputeUInt32SizeNoTag2 + 1 + CodedOutputStream.computeUInt32SizeNoTag(iComputeEnumSizeNoTag2);
            }
            this.supportedSpeechInitiationsMemoizedSerializedSize = iComputeEnumSizeNoTag2;
            int iComputeStringSizeNoTag = 0;
            for (int i7 = 0; i7 < this.supportedWakewords_.size(); i7++) {
                iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.supportedWakewords_.getRaw(i7));
            }
            int size = iComputeUInt32SizeNoTag2 + iComputeStringSizeNoTag + mo3390getSupportedWakewordsList().size() + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceInformation)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceInformation deviceInformation = (DeviceInformation) obj;
            if (!getSerialNumber().equals(deviceInformation.getSerialNumber()) || !getName().equals(deviceInformation.getName()) || !this.supportedTransports_.equals(deviceInformation.supportedTransports_) || !getDeviceType().equals(deviceInformation.getDeviceType()) || getDeviceId() != deviceInformation.getDeviceId() || hasBattery() != deviceInformation.hasBattery()) {
                return false;
            }
            if ((!hasBattery() || getBattery().equals(deviceInformation.getBattery())) && hasStatus() == deviceInformation.hasStatus()) {
                return (!hasStatus() || getStatus().equals(deviceInformation.getStatus())) && getProductColor() == deviceInformation.getProductColor() && getAssociatedDevicesList().equals(deviceInformation.getAssociatedDevicesList()) && this.supportedSpeechInitiations_.equals(deviceInformation.supportedSpeechInitiations_) && mo3390getSupportedWakewordsList().equals(deviceInformation.mo3390getSupportedWakewordsList()) && getUnknownFields().equals(deviceInformation.getUnknownFields());
            }
            return false;
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getSerialNumber().hashCode()) * 37) + 2) * 53) + getName().hashCode();
            if (getSupportedTransportsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + this.supportedTransports_.hashCode();
            }
            int iHashCode2 = (((((((iHashCode * 37) + 4) * 53) + getDeviceType().hashCode()) * 37) + 5) * 53) + getDeviceId();
            if (hasBattery()) {
                iHashCode2 = (((iHashCode2 * 37) + 6) * 53) + getBattery().hashCode();
            }
            if (hasStatus()) {
                iHashCode2 = (((iHashCode2 * 37) + 7) * 53) + getStatus().hashCode();
            }
            int productColor = (((iHashCode2 * 37) + 8) * 53) + getProductColor();
            if (getAssociatedDevicesCount() > 0) {
                productColor = (((productColor * 37) + 9) * 53) + getAssociatedDevicesList().hashCode();
            }
            if (getSupportedSpeechInitiationsCount() > 0) {
                productColor = (((productColor * 37) + 10) * 53) + this.supportedSpeechInitiations_.hashCode();
            }
            if (getSupportedWakewordsCount() > 0) {
                productColor = (((productColor * 37) + 11) * 53) + mo3390getSupportedWakewordsList().hashCode();
            }
            int iHashCode3 = (productColor * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        public static DeviceInformation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeviceInformation) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceInformation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceInformation) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceInformation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeviceInformation) PARSER.parseFrom(byteString);
        }

        public static DeviceInformation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceInformation) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceInformation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeviceInformation) PARSER.parseFrom(bArr);
        }

        public static DeviceInformation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceInformation) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceInformation parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceInformation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceInformation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceInformation parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceInformation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3393newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3395toBuilder();
        }

        public static Builder newBuilder(DeviceInformation deviceInformation) {
            return DEFAULT_INSTANCE.m3395toBuilder().mergeFrom(deviceInformation);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3395toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3392newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceInformationOrBuilder {
            private Internal.IntList associatedDevices_;
            private SingleFieldBuilderV3<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> batteryBuilder_;
            private DeviceBattery battery_;
            private int bitField0_;
            private int deviceId_;
            private Object deviceType_;
            private Object name_;
            private int productColor_;
            private Object serialNumber_;
            private SingleFieldBuilderV3<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> statusBuilder_;
            private DeviceStatus status_;
            private List<Integer> supportedSpeechInitiations_;
            private List<Integer> supportedTransports_;
            private LazyStringList supportedWakewords_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceInformation.class, Builder.class);
            }

            private Builder() {
                this.serialNumber_ = "";
                this.name_ = "";
                List<Integer> list = Collections.EMPTY_LIST;
                this.supportedTransports_ = list;
                this.deviceType_ = "";
                this.associatedDevices_ = GeneratedMessageV3.emptyIntList();
                this.supportedSpeechInitiations_ = list;
                this.supportedWakewords_ = LazyStringArrayList.EMPTY;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.serialNumber_ = "";
                this.name_ = "";
                List<Integer> list = Collections.EMPTY_LIST;
                this.supportedTransports_ = list;
                this.deviceType_ = "";
                this.associatedDevices_ = GeneratedMessageV3.emptyIntList();
                this.supportedSpeechInitiations_ = list;
                this.supportedWakewords_ = LazyStringArrayList.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3406clear() {
                super.clear();
                this.bitField0_ = 0;
                this.serialNumber_ = "";
                this.name_ = "";
                List<Integer> list = Collections.EMPTY_LIST;
                this.supportedTransports_ = list;
                this.bitField0_ = 0;
                this.deviceType_ = "";
                this.deviceId_ = 0;
                this.battery_ = null;
                SingleFieldBuilderV3<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> singleFieldBuilderV3 = this.batteryBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.batteryBuilder_ = null;
                }
                this.status_ = null;
                SingleFieldBuilderV3<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> singleFieldBuilderV4 = this.statusBuilder_;
                if (singleFieldBuilderV4 != null) {
                    singleFieldBuilderV4.dispose();
                    this.statusBuilder_ = null;
                }
                this.productColor_ = 0;
                this.associatedDevices_ = GeneratedMessageV3.emptyIntList();
                this.supportedSpeechInitiations_ = list;
                int i = this.bitField0_;
                this.bitField0_ = i & (-513);
                this.supportedWakewords_ = LazyStringArrayList.EMPTY;
                this.bitField0_ = i & (-1537);
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInformation mo3389getDefaultInstanceForType() {
                return DeviceInformation.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInformation m3400build() throws UninitializedMessageException {
                DeviceInformation deviceInformationM3402buildPartial = m3402buildPartial();
                if (deviceInformationM3402buildPartial.isInitialized()) {
                    return deviceInformationM3402buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(deviceInformationM3402buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInformation m3402buildPartial() {
                DeviceInformation deviceInformation = new DeviceInformation(this);
                buildPartialRepeatedFields(deviceInformation);
                if (this.bitField0_ != 0) {
                    buildPartial0(deviceInformation);
                }
                onBuilt();
                return deviceInformation;
            }

            private void buildPartialRepeatedFields(DeviceInformation deviceInformation) {
                if ((this.bitField0_ & 4) != 0) {
                    this.supportedTransports_ = Collections.unmodifiableList(this.supportedTransports_);
                    this.bitField0_ &= -5;
                }
                deviceInformation.supportedTransports_ = this.supportedTransports_;
                if ((this.bitField0_ & 256) != 0) {
                    this.associatedDevices_.makeImmutable();
                    this.bitField0_ &= -257;
                }
                deviceInformation.associatedDevices_ = this.associatedDevices_;
                if ((this.bitField0_ & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    this.supportedSpeechInitiations_ = Collections.unmodifiableList(this.supportedSpeechInitiations_);
                    this.bitField0_ &= -513;
                }
                deviceInformation.supportedSpeechInitiations_ = this.supportedSpeechInitiations_;
                if ((this.bitField0_ & 1024) != 0) {
                    this.supportedWakewords_ = this.supportedWakewords_.getUnmodifiableView();
                    this.bitField0_ &= -1025;
                }
                deviceInformation.supportedWakewords_ = this.supportedWakewords_;
            }

            private void buildPartial0(DeviceInformation deviceInformation) {
                DeviceStatus deviceStatusBuild;
                DeviceBattery deviceBatteryBuild;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    deviceInformation.serialNumber_ = this.serialNumber_;
                }
                if ((i & 2) != 0) {
                    deviceInformation.name_ = this.name_;
                }
                if ((i & 8) != 0) {
                    deviceInformation.deviceType_ = this.deviceType_;
                }
                if ((i & 16) != 0) {
                    deviceInformation.deviceId_ = this.deviceId_;
                }
                if ((i & 32) != 0) {
                    SingleFieldBuilderV3<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> singleFieldBuilderV3 = this.batteryBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        deviceBatteryBuild = this.battery_;
                    } else {
                        deviceBatteryBuild = singleFieldBuilderV3.build();
                    }
                    deviceInformation.battery_ = deviceBatteryBuild;
                }
                if ((i & 64) != 0) {
                    SingleFieldBuilderV3<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> singleFieldBuilderV4 = this.statusBuilder_;
                    if (singleFieldBuilderV4 == null) {
                        deviceStatusBuild = this.status_;
                    } else {
                        deviceStatusBuild = singleFieldBuilderV4.build();
                    }
                    deviceInformation.status_ = deviceStatusBuild;
                }
                if ((i & 128) != 0) {
                    deviceInformation.productColor_ = this.productColor_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3417clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3428setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3408clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3411clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3430setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3398addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3422mergeFrom(Message message) {
                if (message instanceof DeviceInformation) {
                    return mergeFrom((DeviceInformation) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceInformation deviceInformation) {
                if (deviceInformation == DeviceInformation.getDefaultInstance()) {
                    return this;
                }
                if (!deviceInformation.getSerialNumber().isEmpty()) {
                    this.serialNumber_ = deviceInformation.serialNumber_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (!deviceInformation.getName().isEmpty()) {
                    this.name_ = deviceInformation.name_;
                    this.bitField0_ |= 2;
                    onChanged();
                }
                if (!deviceInformation.supportedTransports_.isEmpty()) {
                    if (this.supportedTransports_.isEmpty()) {
                        this.supportedTransports_ = deviceInformation.supportedTransports_;
                        this.bitField0_ &= -5;
                    } else {
                        ensureSupportedTransportsIsMutable();
                        this.supportedTransports_.addAll(deviceInformation.supportedTransports_);
                    }
                    onChanged();
                }
                if (!deviceInformation.getDeviceType().isEmpty()) {
                    this.deviceType_ = deviceInformation.deviceType_;
                    this.bitField0_ |= 8;
                    onChanged();
                }
                if (deviceInformation.getDeviceId() != 0) {
                    setDeviceId(deviceInformation.getDeviceId());
                }
                if (deviceInformation.hasBattery()) {
                    mergeBattery(deviceInformation.getBattery());
                }
                if (deviceInformation.hasStatus()) {
                    mergeStatus(deviceInformation.getStatus());
                }
                if (deviceInformation.getProductColor() != 0) {
                    setProductColor(deviceInformation.getProductColor());
                }
                if (!deviceInformation.associatedDevices_.isEmpty()) {
                    if (this.associatedDevices_.isEmpty()) {
                        this.associatedDevices_ = deviceInformation.associatedDevices_;
                        this.bitField0_ &= -257;
                    } else {
                        ensureAssociatedDevicesIsMutable();
                        this.associatedDevices_.addAll(deviceInformation.associatedDevices_);
                    }
                    onChanged();
                }
                if (!deviceInformation.supportedSpeechInitiations_.isEmpty()) {
                    if (this.supportedSpeechInitiations_.isEmpty()) {
                        this.supportedSpeechInitiations_ = deviceInformation.supportedSpeechInitiations_;
                        this.bitField0_ &= -513;
                    } else {
                        ensureSupportedSpeechInitiationsIsMutable();
                        this.supportedSpeechInitiations_.addAll(deviceInformation.supportedSpeechInitiations_);
                    }
                    onChanged();
                }
                if (!deviceInformation.supportedWakewords_.isEmpty()) {
                    if (this.supportedWakewords_.isEmpty()) {
                        this.supportedWakewords_ = deviceInformation.supportedWakewords_;
                        this.bitField0_ &= -1025;
                    } else {
                        ensureSupportedWakewordsIsMutable();
                        this.supportedWakewords_.addAll(deviceInformation.supportedWakewords_);
                    }
                    onChanged();
                }
                m3426mergeUnknownFields(deviceInformation.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3423mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            switch (tag) {
                                case 0:
                                    break;
                                case 10:
                                    this.serialNumber_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 1;
                                    continue;
                                case 18:
                                    this.name_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 2;
                                    continue;
                                case 24:
                                    int i = codedInputStream.readEnum();
                                    ensureSupportedTransportsIsMutable();
                                    this.supportedTransports_.add(Integer.valueOf(i));
                                    continue;
                                case 26:
                                    int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        int i2 = codedInputStream.readEnum();
                                        ensureSupportedTransportsIsMutable();
                                        this.supportedTransports_.add(Integer.valueOf(i2));
                                    }
                                    codedInputStream.popLimit(iPushLimit);
                                    continue;
                                case 34:
                                    this.deviceType_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 8;
                                    continue;
                                case 40:
                                    this.deviceId_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 16;
                                    continue;
                                case 50:
                                    codedInputStream.readMessage(getBatteryFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 32;
                                    continue;
                                case 58:
                                    codedInputStream.readMessage(getStatusFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 64;
                                    continue;
                                case 64:
                                    this.productColor_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 128;
                                    continue;
                                case 72:
                                    int uInt32 = codedInputStream.readUInt32();
                                    ensureAssociatedDevicesIsMutable();
                                    this.associatedDevices_.addInt(uInt32);
                                    continue;
                                case 74:
                                    int iPushLimit2 = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    ensureAssociatedDevicesIsMutable();
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        this.associatedDevices_.addInt(codedInputStream.readUInt32());
                                    }
                                    codedInputStream.popLimit(iPushLimit2);
                                    continue;
                                case 80:
                                    int i3 = codedInputStream.readEnum();
                                    ensureSupportedSpeechInitiationsIsMutable();
                                    this.supportedSpeechInitiations_.add(Integer.valueOf(i3));
                                    continue;
                                case 82:
                                    int iPushLimit3 = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        int i4 = codedInputStream.readEnum();
                                        ensureSupportedSpeechInitiationsIsMutable();
                                        this.supportedSpeechInitiations_.add(Integer.valueOf(i4));
                                    }
                                    codedInputStream.popLimit(iPushLimit3);
                                    continue;
                                case 90:
                                    String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                    ensureSupportedWakewordsIsMutable();
                                    this.supportedWakewords_.add(stringRequireUtf8);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public String getSerialNumber() {
                Object obj = this.serialNumber_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.serialNumber_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public ByteString getSerialNumberBytes() {
                Object obj = this.serialNumber_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.serialNumber_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setSerialNumber(String str) {
                str.getClass();
                this.serialNumber_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearSerialNumber() {
                this.serialNumber_ = DeviceInformation.getDefaultInstance().getSerialNumber();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder setSerialNumberBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.serialNumber_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.name_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public ByteString getNameBytes() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.name_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setName(String str) {
                str.getClass();
                this.name_ = str;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearName() {
                this.name_ = DeviceInformation.getDefaultInstance().getName();
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            public Builder setNameBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.name_ = byteString;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            private void ensureSupportedTransportsIsMutable() {
                if ((this.bitField0_ & 4) == 0) {
                    this.supportedTransports_ = new ArrayList(this.supportedTransports_);
                    this.bitField0_ |= 4;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public List<Common.Transport> getSupportedTransportsList() {
                return new Internal.ListAdapter(this.supportedTransports_, DeviceInformation.supportedTransports_converter_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getSupportedTransportsCount() {
                return this.supportedTransports_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public Common.Transport getSupportedTransports(int i) {
                return (Common.Transport) DeviceInformation.supportedTransports_converter_.convert(this.supportedTransports_.get(i));
            }

            public Builder setSupportedTransports(int i, Common.Transport transport) {
                transport.getClass();
                ensureSupportedTransportsIsMutable();
                this.supportedTransports_.set(i, Integer.valueOf(transport.getNumber()));
                onChanged();
                return this;
            }

            public Builder addSupportedTransports(Common.Transport transport) {
                transport.getClass();
                ensureSupportedTransportsIsMutable();
                this.supportedTransports_.add(Integer.valueOf(transport.getNumber()));
                onChanged();
                return this;
            }

            public Builder addAllSupportedTransports(Iterable<? extends Common.Transport> iterable) {
                ensureSupportedTransportsIsMutable();
                Iterator<? extends Common.Transport> it = iterable.iterator();
                while (it.hasNext()) {
                    this.supportedTransports_.add(Integer.valueOf(it.next().getNumber()));
                }
                onChanged();
                return this;
            }

            public Builder clearSupportedTransports() {
                this.supportedTransports_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -5;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public List<Integer> getSupportedTransportsValueList() {
                return Collections.unmodifiableList(this.supportedTransports_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getSupportedTransportsValue(int i) {
                return this.supportedTransports_.get(i).intValue();
            }

            public Builder setSupportedTransportsValue(int i, int i2) {
                ensureSupportedTransportsIsMutable();
                this.supportedTransports_.set(i, Integer.valueOf(i2));
                onChanged();
                return this;
            }

            public Builder addSupportedTransportsValue(int i) {
                ensureSupportedTransportsIsMutable();
                this.supportedTransports_.add(Integer.valueOf(i));
                onChanged();
                return this;
            }

            public Builder addAllSupportedTransportsValue(Iterable<Integer> iterable) {
                ensureSupportedTransportsIsMutable();
                for (Integer num : iterable) {
                    num.intValue();
                    this.supportedTransports_.add(num);
                }
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public String getDeviceType() {
                Object obj = this.deviceType_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.deviceType_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public ByteString getDeviceTypeBytes() {
                Object obj = this.deviceType_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.deviceType_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setDeviceType(String str) {
                str.getClass();
                this.deviceType_ = str;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearDeviceType() {
                this.deviceType_ = DeviceInformation.getDefaultInstance().getDeviceType();
                this.bitField0_ &= -9;
                onChanged();
                return this;
            }

            public Builder setDeviceTypeBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.deviceType_ = byteString;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getDeviceId() {
                return this.deviceId_;
            }

            public Builder setDeviceId(int i) {
                this.deviceId_ = i;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder clearDeviceId() {
                this.bitField0_ &= -17;
                this.deviceId_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public boolean hasBattery() {
                return (this.bitField0_ & 32) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public DeviceBattery getBattery() {
                SingleFieldBuilderV3<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> singleFieldBuilderV3 = this.batteryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    DeviceBattery deviceBattery = this.battery_;
                    return deviceBattery == null ? DeviceBattery.getDefaultInstance() : deviceBattery;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setBattery(DeviceBattery deviceBattery) {
                SingleFieldBuilderV3<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> singleFieldBuilderV3 = this.batteryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deviceBattery.getClass();
                    this.battery_ = deviceBattery;
                } else {
                    singleFieldBuilderV3.setMessage(deviceBattery);
                }
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder setBattery(DeviceBattery.Builder builder) {
                SingleFieldBuilderV3<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> singleFieldBuilderV3 = this.batteryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.battery_ = builder.m3266build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m3266build());
                }
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder mergeBattery(DeviceBattery deviceBattery) {
                DeviceBattery deviceBattery2;
                SingleFieldBuilderV3<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> singleFieldBuilderV3 = this.batteryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 32) != 0 && (deviceBattery2 = this.battery_) != null && deviceBattery2 != DeviceBattery.getDefaultInstance()) {
                        getBatteryBuilder().mergeFrom(deviceBattery);
                    } else {
                        this.battery_ = deviceBattery;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(deviceBattery);
                }
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder clearBattery() {
                this.bitField0_ &= -33;
                this.battery_ = null;
                SingleFieldBuilderV3<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> singleFieldBuilderV3 = this.batteryBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.batteryBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public DeviceBattery.Builder getBatteryBuilder() {
                this.bitField0_ |= 32;
                onChanged();
                return getBatteryFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public DeviceBatteryOrBuilder getBatteryOrBuilder() {
                SingleFieldBuilderV3<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> singleFieldBuilderV3 = this.batteryBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DeviceBatteryOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                DeviceBattery deviceBattery = this.battery_;
                return deviceBattery == null ? DeviceBattery.getDefaultInstance() : deviceBattery;
            }

            private SingleFieldBuilderV3<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> getBatteryFieldBuilder() {
                if (this.batteryBuilder_ == null) {
                    this.batteryBuilder_ = new SingleFieldBuilderV3<>(getBattery(), getParentForChildren(), isClean());
                    this.battery_ = null;
                }
                return this.batteryBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public boolean hasStatus() {
                return (this.bitField0_ & 64) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public DeviceStatus getStatus() {
                SingleFieldBuilderV3<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
                if (singleFieldBuilderV3 == null) {
                    DeviceStatus deviceStatus = this.status_;
                    return deviceStatus == null ? DeviceStatus.getDefaultInstance() : deviceStatus;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setStatus(DeviceStatus deviceStatus) {
                SingleFieldBuilderV3<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deviceStatus.getClass();
                    this.status_ = deviceStatus;
                } else {
                    singleFieldBuilderV3.setMessage(deviceStatus);
                }
                this.bitField0_ |= 64;
                onChanged();
                return this;
            }

            public Builder setStatus(DeviceStatus.Builder builder) {
                SingleFieldBuilderV3<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.status_ = builder.m3445build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m3445build());
                }
                this.bitField0_ |= 64;
                onChanged();
                return this;
            }

            public Builder mergeStatus(DeviceStatus deviceStatus) {
                DeviceStatus deviceStatus2;
                SingleFieldBuilderV3<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 64) != 0 && (deviceStatus2 = this.status_) != null && deviceStatus2 != DeviceStatus.getDefaultInstance()) {
                        getStatusBuilder().mergeFrom(deviceStatus);
                    } else {
                        this.status_ = deviceStatus;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(deviceStatus);
                }
                this.bitField0_ |= 64;
                onChanged();
                return this;
            }

            public Builder clearStatus() {
                this.bitField0_ &= -65;
                this.status_ = null;
                SingleFieldBuilderV3<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.statusBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public DeviceStatus.Builder getStatusBuilder() {
                this.bitField0_ |= 64;
                onChanged();
                return getStatusFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public DeviceStatusOrBuilder getStatusOrBuilder() {
                SingleFieldBuilderV3<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DeviceStatusOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                DeviceStatus deviceStatus = this.status_;
                return deviceStatus == null ? DeviceStatus.getDefaultInstance() : deviceStatus;
            }

            private SingleFieldBuilderV3<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> getStatusFieldBuilder() {
                if (this.statusBuilder_ == null) {
                    this.statusBuilder_ = new SingleFieldBuilderV3<>(getStatus(), getParentForChildren(), isClean());
                    this.status_ = null;
                }
                return this.statusBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getProductColor() {
                return this.productColor_;
            }

            public Builder setProductColor(int i) {
                this.productColor_ = i;
                this.bitField0_ |= 128;
                onChanged();
                return this;
            }

            public Builder clearProductColor() {
                this.bitField0_ &= -129;
                this.productColor_ = 0;
                onChanged();
                return this;
            }

            private void ensureAssociatedDevicesIsMutable() {
                if ((this.bitField0_ & 256) == 0) {
                    this.associatedDevices_ = GeneratedMessageV3.mutableCopy(this.associatedDevices_);
                    this.bitField0_ |= 256;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public List<Integer> getAssociatedDevicesList() {
                return (this.bitField0_ & 256) != 0 ? Collections.unmodifiableList(this.associatedDevices_) : this.associatedDevices_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getAssociatedDevicesCount() {
                return this.associatedDevices_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getAssociatedDevices(int i) {
                return this.associatedDevices_.getInt(i);
            }

            public Builder setAssociatedDevices(int i, int i2) {
                ensureAssociatedDevicesIsMutable();
                this.associatedDevices_.setInt(i, i2);
                onChanged();
                return this;
            }

            public Builder addAssociatedDevices(int i) {
                ensureAssociatedDevicesIsMutable();
                this.associatedDevices_.addInt(i);
                onChanged();
                return this;
            }

            public Builder addAllAssociatedDevices(Iterable<? extends Integer> iterable) {
                ensureAssociatedDevicesIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.associatedDevices_);
                onChanged();
                return this;
            }

            public Builder clearAssociatedDevices() {
                this.associatedDevices_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -257;
                onChanged();
                return this;
            }

            private void ensureSupportedSpeechInitiationsIsMutable() {
                if ((this.bitField0_ & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0) {
                    this.supportedSpeechInitiations_ = new ArrayList(this.supportedSpeechInitiations_);
                    this.bitField0_ |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public List<Common.SpeechInitiationType> getSupportedSpeechInitiationsList() {
                return new Internal.ListAdapter(this.supportedSpeechInitiations_, DeviceInformation.supportedSpeechInitiations_converter_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getSupportedSpeechInitiationsCount() {
                return this.supportedSpeechInitiations_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public Common.SpeechInitiationType getSupportedSpeechInitiations(int i) {
                return (Common.SpeechInitiationType) DeviceInformation.supportedSpeechInitiations_converter_.convert(this.supportedSpeechInitiations_.get(i));
            }

            public Builder setSupportedSpeechInitiations(int i, Common.SpeechInitiationType speechInitiationType) {
                speechInitiationType.getClass();
                ensureSupportedSpeechInitiationsIsMutable();
                this.supportedSpeechInitiations_.set(i, Integer.valueOf(speechInitiationType.getNumber()));
                onChanged();
                return this;
            }

            public Builder addSupportedSpeechInitiations(Common.SpeechInitiationType speechInitiationType) {
                speechInitiationType.getClass();
                ensureSupportedSpeechInitiationsIsMutable();
                this.supportedSpeechInitiations_.add(Integer.valueOf(speechInitiationType.getNumber()));
                onChanged();
                return this;
            }

            public Builder addAllSupportedSpeechInitiations(Iterable<? extends Common.SpeechInitiationType> iterable) {
                ensureSupportedSpeechInitiationsIsMutable();
                Iterator<? extends Common.SpeechInitiationType> it = iterable.iterator();
                while (it.hasNext()) {
                    this.supportedSpeechInitiations_.add(Integer.valueOf(it.next().getNumber()));
                }
                onChanged();
                return this;
            }

            public Builder clearSupportedSpeechInitiations() {
                this.supportedSpeechInitiations_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -513;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public List<Integer> getSupportedSpeechInitiationsValueList() {
                return Collections.unmodifiableList(this.supportedSpeechInitiations_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getSupportedSpeechInitiationsValue(int i) {
                return this.supportedSpeechInitiations_.get(i).intValue();
            }

            public Builder setSupportedSpeechInitiationsValue(int i, int i2) {
                ensureSupportedSpeechInitiationsIsMutable();
                this.supportedSpeechInitiations_.set(i, Integer.valueOf(i2));
                onChanged();
                return this;
            }

            public Builder addSupportedSpeechInitiationsValue(int i) {
                ensureSupportedSpeechInitiationsIsMutable();
                this.supportedSpeechInitiations_.add(Integer.valueOf(i));
                onChanged();
                return this;
            }

            public Builder addAllSupportedSpeechInitiationsValue(Iterable<Integer> iterable) {
                ensureSupportedSpeechInitiationsIsMutable();
                for (Integer num : iterable) {
                    num.intValue();
                    this.supportedSpeechInitiations_.add(num);
                }
                onChanged();
                return this;
            }

            private void ensureSupportedWakewordsIsMutable() {
                if ((this.bitField0_ & 1024) == 0) {
                    this.supportedWakewords_ = new LazyStringArrayList(this.supportedWakewords_);
                    this.bitField0_ |= 1024;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            /* JADX INFO: renamed from: getSupportedWakewordsList, reason: merged with bridge method [inline-methods] */
            public ProtocolStringList mo3390getSupportedWakewordsList() {
                return this.supportedWakewords_.getUnmodifiableView();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getSupportedWakewordsCount() {
                return this.supportedWakewords_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public String getSupportedWakewords(int i) {
                return (String) this.supportedWakewords_.get(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public ByteString getSupportedWakewordsBytes(int i) {
                return this.supportedWakewords_.getByteString(i);
            }

            public Builder setSupportedWakewords(int i, String str) {
                str.getClass();
                ensureSupportedWakewordsIsMutable();
                this.supportedWakewords_.set(i, str);
                onChanged();
                return this;
            }

            public Builder addSupportedWakewords(String str) {
                str.getClass();
                ensureSupportedWakewordsIsMutable();
                this.supportedWakewords_.add(str);
                onChanged();
                return this;
            }

            public Builder addAllSupportedWakewords(Iterable<String> iterable) {
                ensureSupportedWakewordsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.supportedWakewords_);
                onChanged();
                return this;
            }

            public Builder clearSupportedWakewords() {
                this.supportedWakewords_ = LazyStringArrayList.EMPTY;
                this.bitField0_ &= -1025;
                onChanged();
                return this;
            }

            public Builder addSupportedWakewordsBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                ensureSupportedWakewordsIsMutable();
                this.supportedWakewords_.add(byteString);
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3432setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3426mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static DeviceInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceInformation> parser() {
            return PARSER;
        }

        public Parser<DeviceInformation> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeviceInformation mo3389getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class DeviceConfiguration extends GeneratedMessageV3 implements DeviceConfigurationOrBuilder {
        public static final int NEEDS_ASSISTANT_OVERRIDE_FIELD_NUMBER = 1;
        public static final int NEEDS_SETUP_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private boolean needsAssistantOverride_;
        private boolean needsSetup_;
        private static final DeviceConfiguration DEFAULT_INSTANCE = new DeviceConfiguration();
        private static final Parser<DeviceConfiguration> PARSER = new AbstractParser<DeviceConfiguration>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfiguration.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceConfiguration m3307parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = DeviceConfiguration.newBuilder();
                try {
                    builderNewBuilder.m3334mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3313buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3313buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3313buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3313buildPartial());
                }
            }
        };

        private DeviceConfiguration(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.needsAssistantOverride_ = false;
            this.needsSetup_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceConfiguration() {
            this.needsAssistantOverride_ = false;
            this.needsSetup_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceConfiguration();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceConfiguration.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
        public boolean getNeedsAssistantOverride() {
            return this.needsAssistantOverride_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
        public boolean getNeedsSetup() {
            return this.needsSetup_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            boolean z = this.needsAssistantOverride_;
            if (z) {
                codedOutputStream.writeBool(1, z);
            }
            boolean z2 = this.needsSetup_;
            if (z2) {
                codedOutputStream.writeBool(2, z2);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            boolean z = this.needsAssistantOverride_;
            int iComputeBoolSize = z ? CodedOutputStream.computeBoolSize(1, z) : 0;
            boolean z2 = this.needsSetup_;
            if (z2) {
                iComputeBoolSize += CodedOutputStream.computeBoolSize(2, z2);
            }
            int serializedSize = iComputeBoolSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceConfiguration)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceConfiguration deviceConfiguration = (DeviceConfiguration) obj;
            return getNeedsAssistantOverride() == deviceConfiguration.getNeedsAssistantOverride() && getNeedsSetup() == deviceConfiguration.getNeedsSetup() && getUnknownFields().equals(deviceConfiguration.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashBoolean(getNeedsAssistantOverride())) * 37) + 2) * 53) + Internal.hashBoolean(getNeedsSetup())) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static DeviceConfiguration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeviceConfiguration) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceConfiguration) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceConfiguration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeviceConfiguration) PARSER.parseFrom(byteString);
        }

        public static DeviceConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceConfiguration) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceConfiguration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeviceConfiguration) PARSER.parseFrom(bArr);
        }

        public static DeviceConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceConfiguration) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceConfiguration parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceConfiguration parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3304newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3306toBuilder();
        }

        public static Builder newBuilder(DeviceConfiguration deviceConfiguration) {
            return DEFAULT_INSTANCE.m3306toBuilder().mergeFrom(deviceConfiguration);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3306toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3303newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceConfigurationOrBuilder {
            private int bitField0_;
            private boolean needsAssistantOverride_;
            private boolean needsSetup_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceConfiguration.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3317clear() {
                super.clear();
                this.bitField0_ = 0;
                this.needsAssistantOverride_ = false;
                this.needsSetup_ = false;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceConfiguration mo3301getDefaultInstanceForType() {
                return DeviceConfiguration.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceConfiguration m3311build() throws UninitializedMessageException {
                DeviceConfiguration deviceConfigurationM3313buildPartial = m3313buildPartial();
                if (deviceConfigurationM3313buildPartial.isInitialized()) {
                    return deviceConfigurationM3313buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(deviceConfigurationM3313buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceConfiguration m3313buildPartial() {
                DeviceConfiguration deviceConfiguration = new DeviceConfiguration(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(deviceConfiguration);
                }
                onBuilt();
                return deviceConfiguration;
            }

            private void buildPartial0(DeviceConfiguration deviceConfiguration) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    deviceConfiguration.needsAssistantOverride_ = this.needsAssistantOverride_;
                }
                if ((i & 2) != 0) {
                    deviceConfiguration.needsSetup_ = this.needsSetup_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3328clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3339setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3319clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3322clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3341setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3309addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3333mergeFrom(Message message) {
                if (message instanceof DeviceConfiguration) {
                    return mergeFrom((DeviceConfiguration) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceConfiguration deviceConfiguration) {
                if (deviceConfiguration == DeviceConfiguration.getDefaultInstance()) {
                    return this;
                }
                if (deviceConfiguration.getNeedsAssistantOverride()) {
                    setNeedsAssistantOverride(deviceConfiguration.getNeedsAssistantOverride());
                }
                if (deviceConfiguration.getNeedsSetup()) {
                    setNeedsSetup(deviceConfiguration.getNeedsSetup());
                }
                m3337mergeUnknownFields(deviceConfiguration.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3334mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.needsAssistantOverride_ = codedInputStream.readBool();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.needsSetup_ = codedInputStream.readBool();
                                    this.bitField0_ |= 2;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
            public boolean getNeedsAssistantOverride() {
                return this.needsAssistantOverride_;
            }

            public Builder setNeedsAssistantOverride(boolean z) {
                this.needsAssistantOverride_ = z;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearNeedsAssistantOverride() {
                this.bitField0_ &= -2;
                this.needsAssistantOverride_ = false;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
            public boolean getNeedsSetup() {
                return this.needsSetup_;
            }

            public Builder setNeedsSetup(boolean z) {
                this.needsSetup_ = z;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearNeedsSetup() {
                this.bitField0_ &= -3;
                this.needsSetup_ = false;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3343setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3337mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static DeviceConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceConfiguration> parser() {
            return PARSER;
        }

        public Parser<DeviceConfiguration> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeviceConfiguration mo3301getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class GetDeviceInformation extends GeneratedMessageV3 implements GetDeviceInformationOrBuilder {
        public static final int DEVICE_ID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int deviceId_;
        private byte memoizedIsInitialized;
        private static final GetDeviceInformation DEFAULT_INSTANCE = new GetDeviceInformation();
        private static final Parser<GetDeviceInformation> PARSER = new AbstractParser<GetDeviceInformation>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformation.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public GetDeviceInformation m3617parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = GetDeviceInformation.newBuilder();
                try {
                    builderNewBuilder.m3644mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3623buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3623buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3623buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3623buildPartial());
                }
            }
        };

        private GetDeviceInformation(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.deviceId_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private GetDeviceInformation() {
            this.deviceId_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new GetDeviceInformation();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(GetDeviceInformation.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.deviceId_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.deviceId_;
            int iComputeUInt32Size = (i2 != 0 ? CodedOutputStream.computeUInt32Size(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeUInt32Size;
            return iComputeUInt32Size;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GetDeviceInformation)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            GetDeviceInformation getDeviceInformation = (GetDeviceInformation) obj;
            return getDeviceId() == getDeviceInformation.getDeviceId() && getUnknownFields().equals(getDeviceInformation.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getDeviceId()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static GetDeviceInformation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetDeviceInformation) PARSER.parseFrom(byteBuffer);
        }

        public static GetDeviceInformation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetDeviceInformation) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static GetDeviceInformation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetDeviceInformation) PARSER.parseFrom(byteString);
        }

        public static GetDeviceInformation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetDeviceInformation) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static GetDeviceInformation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetDeviceInformation) PARSER.parseFrom(bArr);
        }

        public static GetDeviceInformation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetDeviceInformation) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static GetDeviceInformation parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static GetDeviceInformation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetDeviceInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GetDeviceInformation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetDeviceInformation parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static GetDeviceInformation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3614newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3616toBuilder();
        }

        public static Builder newBuilder(GetDeviceInformation getDeviceInformation) {
            return DEFAULT_INSTANCE.m3616toBuilder().mergeFrom(getDeviceInformation);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3616toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3613newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GetDeviceInformationOrBuilder {
            private int bitField0_;
            private int deviceId_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(GetDeviceInformation.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3627clear() {
                super.clear();
                this.bitField0_ = 0;
                this.deviceId_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceInformation mo3611getDefaultInstanceForType() {
                return GetDeviceInformation.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceInformation m3621build() throws UninitializedMessageException {
                GetDeviceInformation getDeviceInformationM3623buildPartial = m3623buildPartial();
                if (getDeviceInformationM3623buildPartial.isInitialized()) {
                    return getDeviceInformationM3623buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(getDeviceInformationM3623buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceInformation m3623buildPartial() {
                GetDeviceInformation getDeviceInformation = new GetDeviceInformation(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(getDeviceInformation);
                }
                onBuilt();
                return getDeviceInformation;
            }

            private void buildPartial0(GetDeviceInformation getDeviceInformation) {
                if ((this.bitField0_ & 1) != 0) {
                    getDeviceInformation.deviceId_ = this.deviceId_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3638clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3649setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3629clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3632clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3651setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3619addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3643mergeFrom(Message message) {
                if (message instanceof GetDeviceInformation) {
                    return mergeFrom((GetDeviceInformation) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(GetDeviceInformation getDeviceInformation) {
                if (getDeviceInformation == GetDeviceInformation.getDefaultInstance()) {
                    return this;
                }
                if (getDeviceInformation.getDeviceId() != 0) {
                    setDeviceId(getDeviceInformation.getDeviceId());
                }
                m3647mergeUnknownFields(getDeviceInformation.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3644mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.deviceId_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 1;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
            public int getDeviceId() {
                return this.deviceId_;
            }

            public Builder setDeviceId(int i) {
                this.deviceId_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearDeviceId() {
                this.bitField0_ &= -2;
                this.deviceId_ = 0;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3653setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3647mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static GetDeviceInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<GetDeviceInformation> parser() {
            return PARSER;
        }

        public Parser<GetDeviceInformation> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetDeviceInformation mo3611getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class GetDeviceConfiguration extends GeneratedMessageV3 implements GetDeviceConfigurationOrBuilder {
        private static final GetDeviceConfiguration DEFAULT_INSTANCE = new GetDeviceConfiguration();
        private static final Parser<GetDeviceConfiguration> PARSER = new AbstractParser<GetDeviceConfiguration>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfiguration.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public GetDeviceConfiguration m3529parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = GetDeviceConfiguration.newBuilder();
                try {
                    builderNewBuilder.m3556mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3535buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3535buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3535buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3535buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        private GetDeviceConfiguration(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private GetDeviceConfiguration() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new GetDeviceConfiguration();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(GetDeviceConfiguration.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int serializedSize = getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof GetDeviceConfiguration) {
                return getUnknownFields().equals(((GetDeviceConfiguration) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((779 + getDescriptor().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static GetDeviceConfiguration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetDeviceConfiguration) PARSER.parseFrom(byteBuffer);
        }

        public static GetDeviceConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetDeviceConfiguration) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static GetDeviceConfiguration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetDeviceConfiguration) PARSER.parseFrom(byteString);
        }

        public static GetDeviceConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetDeviceConfiguration) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static GetDeviceConfiguration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetDeviceConfiguration) PARSER.parseFrom(bArr);
        }

        public static GetDeviceConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetDeviceConfiguration) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static GetDeviceConfiguration parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static GetDeviceConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetDeviceConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GetDeviceConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetDeviceConfiguration parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static GetDeviceConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3526newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3528toBuilder();
        }

        public static Builder newBuilder(GetDeviceConfiguration getDeviceConfiguration) {
            return DEFAULT_INSTANCE.m3528toBuilder().mergeFrom(getDeviceConfiguration);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3528toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3525newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GetDeviceConfigurationOrBuilder {
            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(GetDeviceConfiguration.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3539clear() {
                super.clear();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceConfiguration mo3523getDefaultInstanceForType() {
                return GetDeviceConfiguration.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceConfiguration m3533build() throws UninitializedMessageException {
                GetDeviceConfiguration getDeviceConfigurationM3535buildPartial = m3535buildPartial();
                if (getDeviceConfigurationM3535buildPartial.isInitialized()) {
                    return getDeviceConfigurationM3535buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(getDeviceConfigurationM3535buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceConfiguration m3535buildPartial() {
                GetDeviceConfiguration getDeviceConfiguration = new GetDeviceConfiguration(this);
                onBuilt();
                return getDeviceConfiguration;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3550clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3561setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3541clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3544clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3563setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3531addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3555mergeFrom(Message message) {
                if (message instanceof GetDeviceConfiguration) {
                    return mergeFrom((GetDeviceConfiguration) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(GetDeviceConfiguration getDeviceConfiguration) {
                if (getDeviceConfiguration == GetDeviceConfiguration.getDefaultInstance()) {
                    return this;
                }
                m3559mergeUnknownFields(getDeviceConfiguration.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3556mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0 || !super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                z = true;
                            }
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

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3565setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3559mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static GetDeviceConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<GetDeviceConfiguration> parser() {
            return PARSER;
        }

        public Parser<GetDeviceConfiguration> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetDeviceConfiguration mo3523getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class OverrideAssistant extends GeneratedMessageV3 implements OverrideAssistantOrBuilder {
        public static final int ERROR_CODE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int errorCode_;
        private byte memoizedIsInitialized;
        private static final OverrideAssistant DEFAULT_INSTANCE = new OverrideAssistant();
        private static final Parser<OverrideAssistant> PARSER = new AbstractParser<OverrideAssistant>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistant.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public OverrideAssistant m3749parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = OverrideAssistant.newBuilder();
                try {
                    builderNewBuilder.m3776mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3755buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3755buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3755buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3755buildPartial());
                }
            }
        };

        private OverrideAssistant(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.errorCode_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private OverrideAssistant() {
            this.memoizedIsInitialized = (byte) -1;
            this.errorCode_ = 0;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new OverrideAssistant();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideAssistant.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
        public int getErrorCodeValue() {
            return this.errorCode_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
        public Common.ErrorCode getErrorCode() {
            Common.ErrorCode errorCodeForNumber = Common.ErrorCode.forNumber(this.errorCode_);
            return errorCodeForNumber == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber()) {
                codedOutputStream.writeEnum(1, this.errorCode_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber() ? CodedOutputStream.computeEnumSize(1, this.errorCode_) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeEnumSize;
            return iComputeEnumSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OverrideAssistant)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            OverrideAssistant overrideAssistant = (OverrideAssistant) obj;
            return this.errorCode_ == overrideAssistant.errorCode_ && getUnknownFields().equals(overrideAssistant.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.errorCode_) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static OverrideAssistant parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OverrideAssistant) PARSER.parseFrom(byteBuffer);
        }

        public static OverrideAssistant parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OverrideAssistant) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static OverrideAssistant parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OverrideAssistant) PARSER.parseFrom(byteString);
        }

        public static OverrideAssistant parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OverrideAssistant) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static OverrideAssistant parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OverrideAssistant) PARSER.parseFrom(bArr);
        }

        public static OverrideAssistant parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OverrideAssistant) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static OverrideAssistant parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static OverrideAssistant parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static OverrideAssistant parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static OverrideAssistant parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static OverrideAssistant parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static OverrideAssistant parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3746newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3748toBuilder();
        }

        public static Builder newBuilder(OverrideAssistant overrideAssistant) {
            return DEFAULT_INSTANCE.m3748toBuilder().mergeFrom(overrideAssistant);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3748toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3745newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements OverrideAssistantOrBuilder {
            private int bitField0_;
            private int errorCode_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_fieldAccessorTable.ensureFieldAccessorsInitialized(OverrideAssistant.class, Builder.class);
            }

            private Builder() {
                this.errorCode_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.errorCode_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3759clear() {
                super.clear();
                this.bitField0_ = 0;
                this.errorCode_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public OverrideAssistant mo3743getDefaultInstanceForType() {
                return OverrideAssistant.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public OverrideAssistant m3753build() throws UninitializedMessageException {
                OverrideAssistant overrideAssistantM3755buildPartial = m3755buildPartial();
                if (overrideAssistantM3755buildPartial.isInitialized()) {
                    return overrideAssistantM3755buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(overrideAssistantM3755buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public OverrideAssistant m3755buildPartial() {
                OverrideAssistant overrideAssistant = new OverrideAssistant(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(overrideAssistant);
                }
                onBuilt();
                return overrideAssistant;
            }

            private void buildPartial0(OverrideAssistant overrideAssistant) {
                if ((this.bitField0_ & 1) != 0) {
                    overrideAssistant.errorCode_ = this.errorCode_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3770clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3781setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3761clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3764clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3783setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3751addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3775mergeFrom(Message message) {
                if (message instanceof OverrideAssistant) {
                    return mergeFrom((OverrideAssistant) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(OverrideAssistant overrideAssistant) {
                if (overrideAssistant == OverrideAssistant.getDefaultInstance()) {
                    return this;
                }
                if (overrideAssistant.errorCode_ != 0) {
                    setErrorCodeValue(overrideAssistant.getErrorCodeValue());
                }
                m3779mergeUnknownFields(overrideAssistant.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3776mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.errorCode_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 1;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
            public int getErrorCodeValue() {
                return this.errorCode_;
            }

            public Builder setErrorCodeValue(int i) {
                this.errorCode_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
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

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3785setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3779mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static OverrideAssistant getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<OverrideAssistant> parser() {
            return PARSER;
        }

        public Parser<OverrideAssistant> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public OverrideAssistant mo3743getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class StartSetup extends GeneratedMessageV3 implements StartSetupOrBuilder {
        private static final StartSetup DEFAULT_INSTANCE = new StartSetup();
        private static final Parser<StartSetup> PARSER = new AbstractParser<StartSetup>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetup.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public StartSetup m3793parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = StartSetup.newBuilder();
                try {
                    builderNewBuilder.m3820mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3799buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3799buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3799buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3799buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        private StartSetup(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private StartSetup() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new StartSetup();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_fieldAccessorTable.ensureFieldAccessorsInitialized(StartSetup.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int serializedSize = getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof StartSetup) {
                return getUnknownFields().equals(((StartSetup) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((779 + getDescriptor().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static StartSetup parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (StartSetup) PARSER.parseFrom(byteBuffer);
        }

        public static StartSetup parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StartSetup) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static StartSetup parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (StartSetup) PARSER.parseFrom(byteString);
        }

        public static StartSetup parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StartSetup) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static StartSetup parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (StartSetup) PARSER.parseFrom(bArr);
        }

        public static StartSetup parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StartSetup) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static StartSetup parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static StartSetup parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StartSetup parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static StartSetup parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StartSetup parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static StartSetup parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3790newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3792toBuilder();
        }

        public static Builder newBuilder(StartSetup startSetup) {
            return DEFAULT_INSTANCE.m3792toBuilder().mergeFrom(startSetup);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3792toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3789newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements StartSetupOrBuilder {
            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_fieldAccessorTable.ensureFieldAccessorsInitialized(StartSetup.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3803clear() {
                super.clear();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StartSetup mo3787getDefaultInstanceForType() {
                return StartSetup.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StartSetup m3797build() throws UninitializedMessageException {
                StartSetup startSetupM3799buildPartial = m3799buildPartial();
                if (startSetupM3799buildPartial.isInitialized()) {
                    return startSetupM3799buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(startSetupM3799buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StartSetup m3799buildPartial() {
                StartSetup startSetup = new StartSetup(this);
                onBuilt();
                return startSetup;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3814clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3825setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3805clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3808clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3827setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3795addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3819mergeFrom(Message message) {
                if (message instanceof StartSetup) {
                    return mergeFrom((StartSetup) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(StartSetup startSetup) {
                if (startSetup == StartSetup.getDefaultInstance()) {
                    return this;
                }
                m3823mergeUnknownFields(startSetup.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3820mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0 || !super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                z = true;
                            }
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

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3829setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3823mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static StartSetup getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<StartSetup> parser() {
            return PARSER;
        }

        public Parser<StartSetup> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public StartSetup mo3787getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class CompleteSetup extends GeneratedMessageV3 implements CompleteSetupOrBuilder {
        public static final int ERROR_CODE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int errorCode_;
        private byte memoizedIsInitialized;
        private static final CompleteSetup DEFAULT_INSTANCE = new CompleteSetup();
        private static final Parser<CompleteSetup> PARSER = new AbstractParser<CompleteSetup>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetup.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public CompleteSetup m3217parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = CompleteSetup.newBuilder();
                try {
                    builderNewBuilder.m3244mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3223buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3223buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3223buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3223buildPartial());
                }
            }
        };

        private CompleteSetup(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.errorCode_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private CompleteSetup() {
            this.memoizedIsInitialized = (byte) -1;
            this.errorCode_ = 0;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new CompleteSetup();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_fieldAccessorTable.ensureFieldAccessorsInitialized(CompleteSetup.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
        public int getErrorCodeValue() {
            return this.errorCode_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
        public Common.ErrorCode getErrorCode() {
            Common.ErrorCode errorCodeForNumber = Common.ErrorCode.forNumber(this.errorCode_);
            return errorCodeForNumber == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber()) {
                codedOutputStream.writeEnum(1, this.errorCode_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber() ? CodedOutputStream.computeEnumSize(1, this.errorCode_) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeEnumSize;
            return iComputeEnumSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CompleteSetup)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            CompleteSetup completeSetup = (CompleteSetup) obj;
            return this.errorCode_ == completeSetup.errorCode_ && getUnknownFields().equals(completeSetup.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.errorCode_) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static CompleteSetup parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CompleteSetup) PARSER.parseFrom(byteBuffer);
        }

        public static CompleteSetup parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CompleteSetup) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static CompleteSetup parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CompleteSetup) PARSER.parseFrom(byteString);
        }

        public static CompleteSetup parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CompleteSetup) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static CompleteSetup parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CompleteSetup) PARSER.parseFrom(bArr);
        }

        public static CompleteSetup parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CompleteSetup) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static CompleteSetup parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CompleteSetup parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CompleteSetup parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CompleteSetup parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CompleteSetup parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CompleteSetup parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3214newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3216toBuilder();
        }

        public static Builder newBuilder(CompleteSetup completeSetup) {
            return DEFAULT_INSTANCE.m3216toBuilder().mergeFrom(completeSetup);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3216toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3213newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CompleteSetupOrBuilder {
            private int bitField0_;
            private int errorCode_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_fieldAccessorTable.ensureFieldAccessorsInitialized(CompleteSetup.class, Builder.class);
            }

            private Builder() {
                this.errorCode_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.errorCode_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3227clear() {
                super.clear();
                this.bitField0_ = 0;
                this.errorCode_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CompleteSetup mo3211getDefaultInstanceForType() {
                return CompleteSetup.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CompleteSetup m3221build() throws UninitializedMessageException {
                CompleteSetup completeSetupM3223buildPartial = m3223buildPartial();
                if (completeSetupM3223buildPartial.isInitialized()) {
                    return completeSetupM3223buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(completeSetupM3223buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CompleteSetup m3223buildPartial() {
                CompleteSetup completeSetup = new CompleteSetup(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(completeSetup);
                }
                onBuilt();
                return completeSetup;
            }

            private void buildPartial0(CompleteSetup completeSetup) {
                if ((this.bitField0_ & 1) != 0) {
                    completeSetup.errorCode_ = this.errorCode_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3238clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3249setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3229clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3232clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3251setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3219addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3243mergeFrom(Message message) {
                if (message instanceof CompleteSetup) {
                    return mergeFrom((CompleteSetup) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(CompleteSetup completeSetup) {
                if (completeSetup == CompleteSetup.getDefaultInstance()) {
                    return this;
                }
                if (completeSetup.errorCode_ != 0) {
                    setErrorCodeValue(completeSetup.getErrorCodeValue());
                }
                m3247mergeUnknownFields(completeSetup.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3244mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.errorCode_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 1;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
            public int getErrorCodeValue() {
                return this.errorCode_;
            }

            public Builder setErrorCodeValue(int i) {
                this.errorCode_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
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

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3253setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3247mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static CompleteSetup getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CompleteSetup> parser() {
            return PARSER;
        }

        public Parser<CompleteSetup> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public CompleteSetup mo3211getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class NotifyDeviceConfiguration extends GeneratedMessageV3 implements NotifyDeviceConfigurationOrBuilder {
        public static final int DEVICE_CONFIGURATION_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private DeviceConfiguration deviceConfiguration_;
        private byte memoizedIsInitialized;
        private static final NotifyDeviceConfiguration DEFAULT_INSTANCE = new NotifyDeviceConfiguration();
        private static final Parser<NotifyDeviceConfiguration> PARSER = new AbstractParser<NotifyDeviceConfiguration>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfiguration.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public NotifyDeviceConfiguration m3661parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = NotifyDeviceConfiguration.newBuilder();
                try {
                    builderNewBuilder.m3688mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3667buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3667buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3667buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3667buildPartial());
                }
            }
        };

        private NotifyDeviceConfiguration(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private NotifyDeviceConfiguration() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new NotifyDeviceConfiguration();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(NotifyDeviceConfiguration.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
        public boolean hasDeviceConfiguration() {
            return this.deviceConfiguration_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
        public DeviceConfiguration getDeviceConfiguration() {
            DeviceConfiguration deviceConfiguration = this.deviceConfiguration_;
            return deviceConfiguration == null ? DeviceConfiguration.getDefaultInstance() : deviceConfiguration;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
        public DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder() {
            DeviceConfiguration deviceConfiguration = this.deviceConfiguration_;
            return deviceConfiguration == null ? DeviceConfiguration.getDefaultInstance() : deviceConfiguration;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.deviceConfiguration_ != null) {
                codedOutputStream.writeMessage(1, getDeviceConfiguration());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = (this.deviceConfiguration_ != null ? CodedOutputStream.computeMessageSize(1, getDeviceConfiguration()) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeMessageSize;
            return iComputeMessageSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NotifyDeviceConfiguration)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            NotifyDeviceConfiguration notifyDeviceConfiguration = (NotifyDeviceConfiguration) obj;
            if (hasDeviceConfiguration() != notifyDeviceConfiguration.hasDeviceConfiguration()) {
                return false;
            }
            return (!hasDeviceConfiguration() || getDeviceConfiguration().equals(notifyDeviceConfiguration.getDeviceConfiguration())) && getUnknownFields().equals(notifyDeviceConfiguration.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDeviceConfiguration()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getDeviceConfiguration().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static NotifyDeviceConfiguration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (NotifyDeviceConfiguration) PARSER.parseFrom(byteBuffer);
        }

        public static NotifyDeviceConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyDeviceConfiguration) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static NotifyDeviceConfiguration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (NotifyDeviceConfiguration) PARSER.parseFrom(byteString);
        }

        public static NotifyDeviceConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyDeviceConfiguration) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static NotifyDeviceConfiguration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (NotifyDeviceConfiguration) PARSER.parseFrom(bArr);
        }

        public static NotifyDeviceConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyDeviceConfiguration) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static NotifyDeviceConfiguration parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static NotifyDeviceConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NotifyDeviceConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static NotifyDeviceConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NotifyDeviceConfiguration parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static NotifyDeviceConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3658newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3660toBuilder();
        }

        public static Builder newBuilder(NotifyDeviceConfiguration notifyDeviceConfiguration) {
            return DEFAULT_INSTANCE.m3660toBuilder().mergeFrom(notifyDeviceConfiguration);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3660toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3657newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements NotifyDeviceConfigurationOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> deviceConfigurationBuilder_;
            private DeviceConfiguration deviceConfiguration_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(NotifyDeviceConfiguration.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3671clear() {
                super.clear();
                this.bitField0_ = 0;
                this.deviceConfiguration_ = null;
                SingleFieldBuilderV3<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.deviceConfigurationBuilder_ = null;
                }
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceConfiguration mo3655getDefaultInstanceForType() {
                return NotifyDeviceConfiguration.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceConfiguration m3665build() throws UninitializedMessageException {
                NotifyDeviceConfiguration notifyDeviceConfigurationM3667buildPartial = m3667buildPartial();
                if (notifyDeviceConfigurationM3667buildPartial.isInitialized()) {
                    return notifyDeviceConfigurationM3667buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(notifyDeviceConfigurationM3667buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceConfiguration m3667buildPartial() {
                NotifyDeviceConfiguration notifyDeviceConfiguration = new NotifyDeviceConfiguration(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(notifyDeviceConfiguration);
                }
                onBuilt();
                return notifyDeviceConfiguration;
            }

            private void buildPartial0(NotifyDeviceConfiguration notifyDeviceConfiguration) {
                DeviceConfiguration deviceConfigurationBuild;
                if ((this.bitField0_ & 1) != 0) {
                    SingleFieldBuilderV3<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        deviceConfigurationBuild = this.deviceConfiguration_;
                    } else {
                        deviceConfigurationBuild = singleFieldBuilderV3.build();
                    }
                    notifyDeviceConfiguration.deviceConfiguration_ = deviceConfigurationBuild;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3682clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3693setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3673clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3676clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3695setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3663addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3687mergeFrom(Message message) {
                if (message instanceof NotifyDeviceConfiguration) {
                    return mergeFrom((NotifyDeviceConfiguration) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(NotifyDeviceConfiguration notifyDeviceConfiguration) {
                if (notifyDeviceConfiguration == NotifyDeviceConfiguration.getDefaultInstance()) {
                    return this;
                }
                if (notifyDeviceConfiguration.hasDeviceConfiguration()) {
                    mergeDeviceConfiguration(notifyDeviceConfiguration.getDeviceConfiguration());
                }
                m3691mergeUnknownFields(notifyDeviceConfiguration.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3688mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getDeviceConfigurationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 1;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            public boolean hasDeviceConfiguration() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            public DeviceConfiguration getDeviceConfiguration() {
                SingleFieldBuilderV3<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    DeviceConfiguration deviceConfiguration = this.deviceConfiguration_;
                    return deviceConfiguration == null ? DeviceConfiguration.getDefaultInstance() : deviceConfiguration;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setDeviceConfiguration(DeviceConfiguration deviceConfiguration) {
                SingleFieldBuilderV3<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deviceConfiguration.getClass();
                    this.deviceConfiguration_ = deviceConfiguration;
                } else {
                    singleFieldBuilderV3.setMessage(deviceConfiguration);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setDeviceConfiguration(DeviceConfiguration.Builder builder) {
                SingleFieldBuilderV3<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.deviceConfiguration_ = builder.m3311build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m3311build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeDeviceConfiguration(DeviceConfiguration deviceConfiguration) {
                DeviceConfiguration deviceConfiguration2;
                SingleFieldBuilderV3<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (deviceConfiguration2 = this.deviceConfiguration_) != null && deviceConfiguration2 != DeviceConfiguration.getDefaultInstance()) {
                        getDeviceConfigurationBuilder().mergeFrom(deviceConfiguration);
                    } else {
                        this.deviceConfiguration_ = deviceConfiguration;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(deviceConfiguration);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearDeviceConfiguration() {
                this.bitField0_ &= -2;
                this.deviceConfiguration_ = null;
                SingleFieldBuilderV3<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.deviceConfigurationBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public DeviceConfiguration.Builder getDeviceConfigurationBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return getDeviceConfigurationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            public DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder() {
                SingleFieldBuilderV3<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> singleFieldBuilderV3 = this.deviceConfigurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DeviceConfigurationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                DeviceConfiguration deviceConfiguration = this.deviceConfiguration_;
                return deviceConfiguration == null ? DeviceConfiguration.getDefaultInstance() : deviceConfiguration;
            }

            private SingleFieldBuilderV3<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> getDeviceConfigurationFieldBuilder() {
                if (this.deviceConfigurationBuilder_ == null) {
                    this.deviceConfigurationBuilder_ = new SingleFieldBuilderV3<>(getDeviceConfiguration(), getParentForChildren(), isClean());
                    this.deviceConfiguration_ = null;
                }
                return this.deviceConfigurationBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3697setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3691mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static NotifyDeviceConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<NotifyDeviceConfiguration> parser() {
            return PARSER;
        }

        public Parser<NotifyDeviceConfiguration> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public NotifyDeviceConfiguration mo3655getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class UpdateDeviceInformation extends GeneratedMessageV3 implements UpdateDeviceInformationOrBuilder {
        public static final int DEVICE_ID_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int deviceId_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private static final UpdateDeviceInformation DEFAULT_INSTANCE = new UpdateDeviceInformation();
        private static final Parser<UpdateDeviceInformation> PARSER = new AbstractParser<UpdateDeviceInformation>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformation.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpdateDeviceInformation m3837parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = UpdateDeviceInformation.newBuilder();
                try {
                    builderNewBuilder.m3864mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3843buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3843buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3843buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3843buildPartial());
                }
            }
        };

        private UpdateDeviceInformation(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.name_ = "";
            this.deviceId_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpdateDeviceInformation() {
            this.name_ = "";
            this.deviceId_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpdateDeviceInformation();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateDeviceInformation.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            int i = this.deviceId_;
            if (i != 0) {
                codedOutputStream.writeUInt32(2, i);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.name_) ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
            int i2 = this.deviceId_;
            if (i2 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt32Size(2, i2);
            }
            int serializedSize = iComputeStringSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpdateDeviceInformation)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpdateDeviceInformation updateDeviceInformation = (UpdateDeviceInformation) obj;
            return getName().equals(updateDeviceInformation.getName()) && getDeviceId() == updateDeviceInformation.getDeviceId() && getUnknownFields().equals(updateDeviceInformation.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + getDeviceId()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static UpdateDeviceInformation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (UpdateDeviceInformation) PARSER.parseFrom(byteBuffer);
        }

        public static UpdateDeviceInformation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UpdateDeviceInformation) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpdateDeviceInformation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (UpdateDeviceInformation) PARSER.parseFrom(byteString);
        }

        public static UpdateDeviceInformation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UpdateDeviceInformation) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpdateDeviceInformation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (UpdateDeviceInformation) PARSER.parseFrom(bArr);
        }

        public static UpdateDeviceInformation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UpdateDeviceInformation) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpdateDeviceInformation parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpdateDeviceInformation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpdateDeviceInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpdateDeviceInformation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpdateDeviceInformation parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpdateDeviceInformation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3834newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3836toBuilder();
        }

        public static Builder newBuilder(UpdateDeviceInformation updateDeviceInformation) {
            return DEFAULT_INSTANCE.m3836toBuilder().mergeFrom(updateDeviceInformation);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3836toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3833newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpdateDeviceInformationOrBuilder {
            private int bitField0_;
            private int deviceId_;
            private Object name_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateDeviceInformation.class, Builder.class);
            }

            private Builder() {
                this.name_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.name_ = "";
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3847clear() {
                super.clear();
                this.bitField0_ = 0;
                this.name_ = "";
                this.deviceId_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateDeviceInformation mo3831getDefaultInstanceForType() {
                return UpdateDeviceInformation.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateDeviceInformation m3841build() throws UninitializedMessageException {
                UpdateDeviceInformation updateDeviceInformationM3843buildPartial = m3843buildPartial();
                if (updateDeviceInformationM3843buildPartial.isInitialized()) {
                    return updateDeviceInformationM3843buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(updateDeviceInformationM3843buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateDeviceInformation m3843buildPartial() {
                UpdateDeviceInformation updateDeviceInformation = new UpdateDeviceInformation(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(updateDeviceInformation);
                }
                onBuilt();
                return updateDeviceInformation;
            }

            private void buildPartial0(UpdateDeviceInformation updateDeviceInformation) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    updateDeviceInformation.name_ = this.name_;
                }
                if ((i & 2) != 0) {
                    updateDeviceInformation.deviceId_ = this.deviceId_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3858clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3869setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3849clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3852clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3871setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3839addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3863mergeFrom(Message message) {
                if (message instanceof UpdateDeviceInformation) {
                    return mergeFrom((UpdateDeviceInformation) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpdateDeviceInformation updateDeviceInformation) {
                if (updateDeviceInformation == UpdateDeviceInformation.getDefaultInstance()) {
                    return this;
                }
                if (!updateDeviceInformation.getName().isEmpty()) {
                    this.name_ = updateDeviceInformation.name_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (updateDeviceInformation.getDeviceId() != 0) {
                    setDeviceId(updateDeviceInformation.getDeviceId());
                }
                m3867mergeUnknownFields(updateDeviceInformation.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3864mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.name_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.deviceId_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 2;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.name_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            public ByteString getNameBytes() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.name_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setName(String str) {
                str.getClass();
                this.name_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearName() {
                this.name_ = UpdateDeviceInformation.getDefaultInstance().getName();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder setNameBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.name_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            public int getDeviceId() {
                return this.deviceId_;
            }

            public Builder setDeviceId(int i) {
                this.deviceId_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearDeviceId() {
                this.bitField0_ &= -3;
                this.deviceId_ = 0;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3873setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3867mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static UpdateDeviceInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpdateDeviceInformation> parser() {
            return PARSER;
        }

        public Parser<UpdateDeviceInformation> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public UpdateDeviceInformation mo3831getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class NotifyDeviceInformation extends GeneratedMessageV3 implements NotifyDeviceInformationOrBuilder {
        public static final int DEVICE_INFORMATION_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private DeviceInformation deviceInformation_;
        private byte memoizedIsInitialized;
        private static final NotifyDeviceInformation DEFAULT_INSTANCE = new NotifyDeviceInformation();
        private static final Parser<NotifyDeviceInformation> PARSER = new AbstractParser<NotifyDeviceInformation>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformation.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public NotifyDeviceInformation m3705parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = NotifyDeviceInformation.newBuilder();
                try {
                    builderNewBuilder.m3732mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3711buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3711buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3711buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3711buildPartial());
                }
            }
        };

        private NotifyDeviceInformation(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private NotifyDeviceInformation() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new NotifyDeviceInformation();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(NotifyDeviceInformation.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
        public boolean hasDeviceInformation() {
            return this.deviceInformation_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
        public DeviceInformation getDeviceInformation() {
            DeviceInformation deviceInformation = this.deviceInformation_;
            return deviceInformation == null ? DeviceInformation.getDefaultInstance() : deviceInformation;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
        public DeviceInformationOrBuilder getDeviceInformationOrBuilder() {
            DeviceInformation deviceInformation = this.deviceInformation_;
            return deviceInformation == null ? DeviceInformation.getDefaultInstance() : deviceInformation;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.deviceInformation_ != null) {
                codedOutputStream.writeMessage(1, getDeviceInformation());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = (this.deviceInformation_ != null ? CodedOutputStream.computeMessageSize(1, getDeviceInformation()) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeMessageSize;
            return iComputeMessageSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NotifyDeviceInformation)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            NotifyDeviceInformation notifyDeviceInformation = (NotifyDeviceInformation) obj;
            if (hasDeviceInformation() != notifyDeviceInformation.hasDeviceInformation()) {
                return false;
            }
            return (!hasDeviceInformation() || getDeviceInformation().equals(notifyDeviceInformation.getDeviceInformation())) && getUnknownFields().equals(notifyDeviceInformation.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDeviceInformation()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getDeviceInformation().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static NotifyDeviceInformation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (NotifyDeviceInformation) PARSER.parseFrom(byteBuffer);
        }

        public static NotifyDeviceInformation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyDeviceInformation) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static NotifyDeviceInformation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (NotifyDeviceInformation) PARSER.parseFrom(byteString);
        }

        public static NotifyDeviceInformation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyDeviceInformation) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static NotifyDeviceInformation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (NotifyDeviceInformation) PARSER.parseFrom(bArr);
        }

        public static NotifyDeviceInformation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyDeviceInformation) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static NotifyDeviceInformation parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static NotifyDeviceInformation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NotifyDeviceInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static NotifyDeviceInformation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NotifyDeviceInformation parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static NotifyDeviceInformation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3702newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3704toBuilder();
        }

        public static Builder newBuilder(NotifyDeviceInformation notifyDeviceInformation) {
            return DEFAULT_INSTANCE.m3704toBuilder().mergeFrom(notifyDeviceInformation);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3704toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3701newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements NotifyDeviceInformationOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> deviceInformationBuilder_;
            private DeviceInformation deviceInformation_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(NotifyDeviceInformation.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3715clear() {
                super.clear();
                this.bitField0_ = 0;
                this.deviceInformation_ = null;
                SingleFieldBuilderV3<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.deviceInformationBuilder_ = null;
                }
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceInformation mo3699getDefaultInstanceForType() {
                return NotifyDeviceInformation.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceInformation m3709build() throws UninitializedMessageException {
                NotifyDeviceInformation notifyDeviceInformationM3711buildPartial = m3711buildPartial();
                if (notifyDeviceInformationM3711buildPartial.isInitialized()) {
                    return notifyDeviceInformationM3711buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(notifyDeviceInformationM3711buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceInformation m3711buildPartial() {
                NotifyDeviceInformation notifyDeviceInformation = new NotifyDeviceInformation(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(notifyDeviceInformation);
                }
                onBuilt();
                return notifyDeviceInformation;
            }

            private void buildPartial0(NotifyDeviceInformation notifyDeviceInformation) {
                DeviceInformation deviceInformationBuild;
                if ((this.bitField0_ & 1) != 0) {
                    SingleFieldBuilderV3<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        deviceInformationBuild = this.deviceInformation_;
                    } else {
                        deviceInformationBuild = singleFieldBuilderV3.build();
                    }
                    notifyDeviceInformation.deviceInformation_ = deviceInformationBuild;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3726clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3737setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3717clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3720clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3739setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3707addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3731mergeFrom(Message message) {
                if (message instanceof NotifyDeviceInformation) {
                    return mergeFrom((NotifyDeviceInformation) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(NotifyDeviceInformation notifyDeviceInformation) {
                if (notifyDeviceInformation == NotifyDeviceInformation.getDefaultInstance()) {
                    return this;
                }
                if (notifyDeviceInformation.hasDeviceInformation()) {
                    mergeDeviceInformation(notifyDeviceInformation.getDeviceInformation());
                }
                m3735mergeUnknownFields(notifyDeviceInformation.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3732mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getDeviceInformationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 1;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            public boolean hasDeviceInformation() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            public DeviceInformation getDeviceInformation() {
                SingleFieldBuilderV3<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    DeviceInformation deviceInformation = this.deviceInformation_;
                    return deviceInformation == null ? DeviceInformation.getDefaultInstance() : deviceInformation;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setDeviceInformation(DeviceInformation deviceInformation) {
                SingleFieldBuilderV3<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deviceInformation.getClass();
                    this.deviceInformation_ = deviceInformation;
                } else {
                    singleFieldBuilderV3.setMessage(deviceInformation);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setDeviceInformation(DeviceInformation.Builder builder) {
                SingleFieldBuilderV3<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.deviceInformation_ = builder.m3400build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m3400build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeDeviceInformation(DeviceInformation deviceInformation) {
                DeviceInformation deviceInformation2;
                SingleFieldBuilderV3<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (deviceInformation2 = this.deviceInformation_) != null && deviceInformation2 != DeviceInformation.getDefaultInstance()) {
                        getDeviceInformationBuilder().mergeFrom(deviceInformation);
                    } else {
                        this.deviceInformation_ = deviceInformation;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(deviceInformation);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearDeviceInformation() {
                this.bitField0_ &= -2;
                this.deviceInformation_ = null;
                SingleFieldBuilderV3<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.deviceInformationBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public DeviceInformation.Builder getDeviceInformationBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return getDeviceInformationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            public DeviceInformationOrBuilder getDeviceInformationOrBuilder() {
                SingleFieldBuilderV3<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> singleFieldBuilderV3 = this.deviceInformationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DeviceInformationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                DeviceInformation deviceInformation = this.deviceInformation_;
                return deviceInformation == null ? DeviceInformation.getDefaultInstance() : deviceInformation;
            }

            private SingleFieldBuilderV3<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> getDeviceInformationFieldBuilder() {
                if (this.deviceInformationBuilder_ == null) {
                    this.deviceInformationBuilder_ = new SingleFieldBuilderV3<>(getDeviceInformation(), getParentForChildren(), isClean());
                    this.deviceInformation_ = null;
                }
                return this.deviceInformationBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3741setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3735mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static NotifyDeviceInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<NotifyDeviceInformation> parser() {
            return PARSER;
        }

        public Parser<NotifyDeviceInformation> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public NotifyDeviceInformation mo3699getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class DeviceFeatures extends GeneratedMessageV3 implements DeviceFeaturesOrBuilder {
        public static final int DEVICE_ATTRIBUTES_FIELD_NUMBER = 2;
        public static final int FEATURES_FIELD_NUMBER = 1;
        public static final int FEATURE_PROPERTIES_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int deviceAttributes_;
        private List<FeatureProperties> featureProperties_;
        private int features_;
        private byte memoizedIsInitialized;
        private static final DeviceFeatures DEFAULT_INSTANCE = new DeviceFeatures();
        private static final Parser<DeviceFeatures> PARSER = new AbstractParser<DeviceFeatures>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeatures.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceFeatures m3351parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = DeviceFeatures.newBuilder();
                try {
                    builderNewBuilder.m3378mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3357buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3357buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3357buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3357buildPartial());
                }
            }
        };

        private DeviceFeatures(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.features_ = 0;
            this.deviceAttributes_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceFeatures() {
            this.features_ = 0;
            this.deviceAttributes_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.featureProperties_ = Collections.EMPTY_LIST;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceFeatures();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceFeatures.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public int getFeatures() {
            return this.features_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public int getDeviceAttributes() {
            return this.deviceAttributes_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public List<FeatureProperties> getFeaturePropertiesList() {
            return this.featureProperties_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public List<? extends FeaturePropertiesOrBuilder> getFeaturePropertiesOrBuilderList() {
            return this.featureProperties_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public int getFeaturePropertiesCount() {
            return this.featureProperties_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public FeatureProperties getFeatureProperties(int i) {
            return this.featureProperties_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public FeaturePropertiesOrBuilder getFeaturePropertiesOrBuilder(int i) {
            return this.featureProperties_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.features_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.deviceAttributes_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            for (int i3 = 0; i3 < this.featureProperties_.size(); i3++) {
                codedOutputStream.writeMessage(3, this.featureProperties_.get(i3));
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.features_;
            int iComputeUInt32Size = i2 != 0 ? CodedOutputStream.computeUInt32Size(1, i2) : 0;
            int i3 = this.deviceAttributes_;
            if (i3 != 0) {
                iComputeUInt32Size += CodedOutputStream.computeUInt32Size(2, i3);
            }
            for (int i4 = 0; i4 < this.featureProperties_.size(); i4++) {
                iComputeUInt32Size += CodedOutputStream.computeMessageSize(3, this.featureProperties_.get(i4));
            }
            int serializedSize = iComputeUInt32Size + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceFeatures)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceFeatures deviceFeatures = (DeviceFeatures) obj;
            return getFeatures() == deviceFeatures.getFeatures() && getDeviceAttributes() == deviceFeatures.getDeviceAttributes() && getFeaturePropertiesList().equals(deviceFeatures.getFeaturePropertiesList()) && getUnknownFields().equals(deviceFeatures.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getFeatures()) * 37) + 2) * 53) + getDeviceAttributes();
            if (getFeaturePropertiesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getFeaturePropertiesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static DeviceFeatures parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeviceFeatures) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceFeatures parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceFeatures) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceFeatures parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeviceFeatures) PARSER.parseFrom(byteString);
        }

        public static DeviceFeatures parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceFeatures) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceFeatures parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeviceFeatures) PARSER.parseFrom(bArr);
        }

        public static DeviceFeatures parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeviceFeatures) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceFeatures parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceFeatures parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceFeatures parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceFeatures parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceFeatures parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceFeatures parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3348newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3350toBuilder();
        }

        public static Builder newBuilder(DeviceFeatures deviceFeatures) {
            return DEFAULT_INSTANCE.m3350toBuilder().mergeFrom(deviceFeatures);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3350toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3347newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceFeaturesOrBuilder {
            private int bitField0_;
            private int deviceAttributes_;
            private RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> featurePropertiesBuilder_;
            private List<FeatureProperties> featureProperties_;
            private int features_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceFeatures.class, Builder.class);
            }

            private Builder() {
                this.featureProperties_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.featureProperties_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3361clear() {
                super.clear();
                this.bitField0_ = 0;
                this.features_ = 0;
                this.deviceAttributes_ = 0;
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.featureProperties_ = Collections.EMPTY_LIST;
                } else {
                    this.featureProperties_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -5;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceFeatures mo3345getDefaultInstanceForType() {
                return DeviceFeatures.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceFeatures m3355build() throws UninitializedMessageException {
                DeviceFeatures deviceFeaturesM3357buildPartial = m3357buildPartial();
                if (deviceFeaturesM3357buildPartial.isInitialized()) {
                    return deviceFeaturesM3357buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(deviceFeaturesM3357buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceFeatures m3357buildPartial() {
                DeviceFeatures deviceFeatures = new DeviceFeatures(this);
                buildPartialRepeatedFields(deviceFeatures);
                if (this.bitField0_ != 0) {
                    buildPartial0(deviceFeatures);
                }
                onBuilt();
                return deviceFeatures;
            }

            private void buildPartialRepeatedFields(DeviceFeatures deviceFeatures) {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    deviceFeatures.featureProperties_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 4) != 0) {
                    this.featureProperties_ = Collections.unmodifiableList(this.featureProperties_);
                    this.bitField0_ &= -5;
                }
                deviceFeatures.featureProperties_ = this.featureProperties_;
            }

            private void buildPartial0(DeviceFeatures deviceFeatures) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    deviceFeatures.features_ = this.features_;
                }
                if ((i & 2) != 0) {
                    deviceFeatures.deviceAttributes_ = this.deviceAttributes_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3372clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3383setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3363clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3366clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3385setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3353addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3377mergeFrom(Message message) {
                if (message instanceof DeviceFeatures) {
                    return mergeFrom((DeviceFeatures) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceFeatures deviceFeatures) {
                if (deviceFeatures == DeviceFeatures.getDefaultInstance()) {
                    return this;
                }
                if (deviceFeatures.getFeatures() != 0) {
                    setFeatures(deviceFeatures.getFeatures());
                }
                if (deviceFeatures.getDeviceAttributes() != 0) {
                    setDeviceAttributes(deviceFeatures.getDeviceAttributes());
                }
                if (this.featurePropertiesBuilder_ == null) {
                    if (!deviceFeatures.featureProperties_.isEmpty()) {
                        if (this.featureProperties_.isEmpty()) {
                            this.featureProperties_ = deviceFeatures.featureProperties_;
                            this.bitField0_ &= -5;
                        } else {
                            ensureFeaturePropertiesIsMutable();
                            this.featureProperties_.addAll(deviceFeatures.featureProperties_);
                        }
                        onChanged();
                    }
                } else if (!deviceFeatures.featureProperties_.isEmpty()) {
                    if (!this.featurePropertiesBuilder_.isEmpty()) {
                        this.featurePropertiesBuilder_.addAllMessages(deviceFeatures.featureProperties_);
                    } else {
                        this.featurePropertiesBuilder_.dispose();
                        this.featurePropertiesBuilder_ = null;
                        this.featureProperties_ = deviceFeatures.featureProperties_;
                        this.bitField0_ &= -5;
                        this.featurePropertiesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getFeaturePropertiesFieldBuilder() : null;
                    }
                }
                m3381mergeUnknownFields(deviceFeatures.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3378mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.features_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.deviceAttributes_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    FeatureProperties message = codedInputStream.readMessage(FeatureProperties.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureFeaturePropertiesIsMutable();
                                        this.featureProperties_.add(message);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(message);
                                    }
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public int getFeatures() {
                return this.features_;
            }

            public Builder setFeatures(int i) {
                this.features_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearFeatures() {
                this.bitField0_ &= -2;
                this.features_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public int getDeviceAttributes() {
                return this.deviceAttributes_;
            }

            public Builder setDeviceAttributes(int i) {
                this.deviceAttributes_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearDeviceAttributes() {
                this.bitField0_ &= -3;
                this.deviceAttributes_ = 0;
                onChanged();
                return this;
            }

            private void ensureFeaturePropertiesIsMutable() {
                if ((this.bitField0_ & 4) == 0) {
                    this.featureProperties_ = new ArrayList(this.featureProperties_);
                    this.bitField0_ |= 4;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public List<FeatureProperties> getFeaturePropertiesList() {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.featureProperties_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public int getFeaturePropertiesCount() {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.featureProperties_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public FeatureProperties getFeatureProperties(int i) {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.featureProperties_.get(i);
                }
                return repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setFeatureProperties(int i, FeatureProperties featureProperties) {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    featureProperties.getClass();
                    ensureFeaturePropertiesIsMutable();
                    this.featureProperties_.set(i, featureProperties);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, featureProperties);
                return this;
            }

            public Builder setFeatureProperties(int i, FeatureProperties.Builder builder) {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFeaturePropertiesIsMutable();
                    this.featureProperties_.set(i, builder.m3489build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.m3489build());
                return this;
            }

            public Builder addFeatureProperties(FeatureProperties featureProperties) {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    featureProperties.getClass();
                    ensureFeaturePropertiesIsMutable();
                    this.featureProperties_.add(featureProperties);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(featureProperties);
                return this;
            }

            public Builder addFeatureProperties(int i, FeatureProperties featureProperties) {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    featureProperties.getClass();
                    ensureFeaturePropertiesIsMutable();
                    this.featureProperties_.add(i, featureProperties);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, featureProperties);
                return this;
            }

            public Builder addFeatureProperties(FeatureProperties.Builder builder) {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFeaturePropertiesIsMutable();
                    this.featureProperties_.add(builder.m3489build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.m3489build());
                return this;
            }

            public Builder addFeatureProperties(int i, FeatureProperties.Builder builder) {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFeaturePropertiesIsMutable();
                    this.featureProperties_.add(i, builder.m3489build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.m3489build());
                return this;
            }

            public Builder addAllFeatureProperties(Iterable<? extends FeatureProperties> iterable) {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFeaturePropertiesIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.featureProperties_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearFeatureProperties() {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.featureProperties_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -5;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeFeatureProperties(int i) {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFeaturePropertiesIsMutable();
                    this.featureProperties_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public FeatureProperties.Builder getFeaturePropertiesBuilder(int i) {
                return getFeaturePropertiesFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public FeaturePropertiesOrBuilder getFeaturePropertiesOrBuilder(int i) {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.featureProperties_.get(i);
                }
                return (FeaturePropertiesOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public List<? extends FeaturePropertiesOrBuilder> getFeaturePropertiesOrBuilderList() {
                RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> repeatedFieldBuilderV3 = this.featurePropertiesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.featureProperties_);
            }

            public FeatureProperties.Builder addFeaturePropertiesBuilder() {
                return getFeaturePropertiesFieldBuilder().addBuilder(FeatureProperties.getDefaultInstance());
            }

            public FeatureProperties.Builder addFeaturePropertiesBuilder(int i) {
                return getFeaturePropertiesFieldBuilder().addBuilder(i, FeatureProperties.getDefaultInstance());
            }

            public List<FeatureProperties.Builder> getFeaturePropertiesBuilderList() {
                return getFeaturePropertiesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> getFeaturePropertiesFieldBuilder() {
                if (this.featurePropertiesBuilder_ == null) {
                    this.featurePropertiesBuilder_ = new RepeatedFieldBuilderV3<>(this.featureProperties_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                    this.featureProperties_ = null;
                }
                return this.featurePropertiesBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3387setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3381mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static DeviceFeatures getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceFeatures> parser() {
            return PARSER;
        }

        public Parser<DeviceFeatures> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeviceFeatures mo3345getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class GetDeviceFeatures extends GeneratedMessageV3 implements GetDeviceFeaturesOrBuilder {
        private static final GetDeviceFeatures DEFAULT_INSTANCE = new GetDeviceFeatures();
        private static final Parser<GetDeviceFeatures> PARSER = new AbstractParser<GetDeviceFeatures>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeatures.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public GetDeviceFeatures m3573parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = GetDeviceFeatures.newBuilder();
                try {
                    builderNewBuilder.m3600mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3579buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3579buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3579buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3579buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        private GetDeviceFeatures(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private GetDeviceFeatures() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new GetDeviceFeatures();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_fieldAccessorTable.ensureFieldAccessorsInitialized(GetDeviceFeatures.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int serializedSize = getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof GetDeviceFeatures) {
                return getUnknownFields().equals(((GetDeviceFeatures) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((779 + getDescriptor().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static GetDeviceFeatures parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetDeviceFeatures) PARSER.parseFrom(byteBuffer);
        }

        public static GetDeviceFeatures parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetDeviceFeatures) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static GetDeviceFeatures parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetDeviceFeatures) PARSER.parseFrom(byteString);
        }

        public static GetDeviceFeatures parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetDeviceFeatures) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static GetDeviceFeatures parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetDeviceFeatures) PARSER.parseFrom(bArr);
        }

        public static GetDeviceFeatures parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetDeviceFeatures) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static GetDeviceFeatures parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static GetDeviceFeatures parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetDeviceFeatures parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GetDeviceFeatures parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetDeviceFeatures parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static GetDeviceFeatures parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3570newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3572toBuilder();
        }

        public static Builder newBuilder(GetDeviceFeatures getDeviceFeatures) {
            return DEFAULT_INSTANCE.m3572toBuilder().mergeFrom(getDeviceFeatures);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3572toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3569newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GetDeviceFeaturesOrBuilder {
            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_fieldAccessorTable.ensureFieldAccessorsInitialized(GetDeviceFeatures.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3583clear() {
                super.clear();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceFeatures mo3567getDefaultInstanceForType() {
                return GetDeviceFeatures.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceFeatures m3577build() throws UninitializedMessageException {
                GetDeviceFeatures getDeviceFeaturesM3579buildPartial = m3579buildPartial();
                if (getDeviceFeaturesM3579buildPartial.isInitialized()) {
                    return getDeviceFeaturesM3579buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(getDeviceFeaturesM3579buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceFeatures m3579buildPartial() {
                GetDeviceFeatures getDeviceFeatures = new GetDeviceFeatures(this);
                onBuilt();
                return getDeviceFeatures;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3594clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3605setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3585clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3588clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3607setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3575addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3599mergeFrom(Message message) {
                if (message instanceof GetDeviceFeatures) {
                    return mergeFrom((GetDeviceFeatures) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(GetDeviceFeatures getDeviceFeatures) {
                if (getDeviceFeatures == GetDeviceFeatures.getDefaultInstance()) {
                    return this;
                }
                m3603mergeUnknownFields(getDeviceFeatures.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3600mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0 || !super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                z = true;
                            }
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

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3609setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3603mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static GetDeviceFeatures getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<GetDeviceFeatures> parser() {
            return PARSER;
        }

        public Parser<GetDeviceFeatures> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetDeviceFeatures mo3567getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Level", "Scale", "Status"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"FeatureId", "EnvelopeVersion"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Link", "Nfmi", "Presence"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_descriptor = descriptor5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"SerialNumber", "Name", "SupportedTransports", "DeviceType", "DeviceId", "Battery", "Status", "ProductColor", "AssociatedDevices", "SupportedSpeechInitiations", "SupportedWakewords"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_descriptor = descriptor6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"NeedsAssistantOverride", "NeedsSetup"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_descriptor = descriptor7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"DeviceId"});
        Descriptors.Descriptor descriptor8 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_descriptor = descriptor8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[0]);
        Descriptors.Descriptor descriptor9 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(7);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_descriptor = descriptor9;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"ErrorCode"});
        Descriptors.Descriptor descriptor10 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(8);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_descriptor = descriptor10;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[0]);
        Descriptors.Descriptor descriptor11 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(9);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_descriptor = descriptor11;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor11, new String[]{"ErrorCode"});
        Descriptors.Descriptor descriptor12 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(10);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_descriptor = descriptor12;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor12, new String[]{"DeviceConfiguration"});
        Descriptors.Descriptor descriptor13 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(11);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_descriptor = descriptor13;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor13, new String[]{"Name", "DeviceId"});
        Descriptors.Descriptor descriptor14 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(12);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_descriptor = descriptor14;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor14, new String[]{"DeviceInformation"});
        Descriptors.Descriptor descriptor15 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(13);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_descriptor = descriptor15;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor15, new String[]{"Features", "DeviceAttributes", "FeatureProperties"});
        Descriptors.Descriptor descriptor16 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(14);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_descriptor = descriptor16;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor16, new String[0]);
        Common.getDescriptor();
    }
}
