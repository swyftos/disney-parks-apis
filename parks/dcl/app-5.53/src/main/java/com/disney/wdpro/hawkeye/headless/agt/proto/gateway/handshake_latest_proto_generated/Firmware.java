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
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class Firmware {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u000efirmware.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\"S\n\u0011FirmwareComponent\u0012\u000f\n\u0007version\u0018\u0001 \u0001(\r\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012\f\n\u0004size\u0018\u0003 \u0001(\r\u0012\u0011\n\tsignature\u0018\u0004 \u0001(\t\"ê\u0001\n\u0013FirmwareInformation\u0012\u000f\n\u0007version\u0018\u0001 \u0001(\r\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012{\n\ncomponents\u0018\u0003 \u0003(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareComponent\u0012\u000e\n\u0006locale\u0018\u0004 \u0001(\t\u0012\u0014\n\fversion_name\u0018\u0005 \u0001(\t\u0012\u0011\n\tdevice_id\u0018\u0006 \u0001(\r\"7\n\u0019FirmwareUpdatePreferences\u0012\u001a\n\u0012desired_components\u0018\u0001 \u0003(\t\"+\n\u0016GetFirmwareInformation\u0012\u0011\n\tdevice_id\u0018\u0001 \u0001(\r\"\"\n\u0012GetCachedComponent\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\"$\n\u0014ResetCachedComponent\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\"{\n\u0016UpdateComponentSegment\u0012\u0016\n\u000ecomponent_name\u0018\u0001 \u0001(\t\u0012\u0018\n\u0010component_offset\u0018\u0002 \u0001(\r\u0012\u0014\n\fsegment_size\u0018\u0003 \u0001(\r\u0012\u0019\n\u0011segment_signature\u0018\u0004 \u0001(\t\"³\u0001\n\rApplyFirmware\u0012\u0087\u0001\n\u0014firmware_information\u0018\u0001 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareInformation\u0012\u0018\n\u0010restart_required\u0018\u0002 \u0001(\b\"º\u0001\n\u001cGetFirmwareUpdatePreferences\u0012\u0087\u0001\n\u0014firmware_information\u0018\u0001 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareInformation\u0012\u0010\n\bmetadata\u0018\u0002 \u0001(\fb\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_fieldAccessorTable;

    public interface ApplyFirmwareOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3883getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3883getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        FirmwareInformation getFirmwareInformation();

        FirmwareInformationOrBuilder getFirmwareInformationOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        boolean getRestartRequired();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        boolean hasFirmwareInformation();

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface FirmwareComponentOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3927getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3927getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        String getName();

        ByteString getNameBytes();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        String getSignature();

        ByteString getSignatureBytes();

        int getSize();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        int getVersion();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface FirmwareInformationOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        FirmwareComponent getComponents(int i);

        int getComponentsCount();

        List<FirmwareComponent> getComponentsList();

        FirmwareComponentOrBuilder getComponentsOrBuilder(int i);

        List<? extends FirmwareComponentOrBuilder> getComponentsOrBuilderList();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3971getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3971getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        int getDeviceId();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        String getLocale();

        ByteString getLocaleBytes();

        String getName();

        ByteString getNameBytes();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        int getVersion();

        String getVersionName();

        ByteString getVersionNameBytes();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface FirmwareUpdatePreferencesOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo4015getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo4015getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        String getDesiredComponents(int i);

        ByteString getDesiredComponentsBytes(int i);

        int getDesiredComponentsCount();

        /* JADX INFO: renamed from: getDesiredComponentsList */
        List<String> mo4016getDesiredComponentsList();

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

    public interface GetCachedComponentOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo4060getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo4060getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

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

    public interface GetFirmwareInformationOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo4104getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo4104getDefaultInstanceForType();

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

    public interface GetFirmwareUpdatePreferencesOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo4148getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo4148getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        FirmwareInformation getFirmwareInformation();

        FirmwareInformationOrBuilder getFirmwareInformationOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        ByteString getMetadata();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        boolean hasFirmwareInformation();

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface ResetCachedComponentOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo4192getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo4192getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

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

    public interface UpdateComponentSegmentOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        String getComponentName();

        ByteString getComponentNameBytes();

        int getComponentOffset();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo4236getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo4236getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        String getSegmentSignature();

        ByteString getSegmentSignatureBytes();

        int getSegmentSize();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private Firmware() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class FirmwareComponent extends GeneratedMessageV3 implements FirmwareComponentOrBuilder {
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int SIGNATURE_FIELD_NUMBER = 4;
        public static final int SIZE_FIELD_NUMBER = 3;
        public static final int VERSION_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private volatile Object signature_;
        private int size_;
        private int version_;
        private static final FirmwareComponent DEFAULT_INSTANCE = new FirmwareComponent();
        private static final Parser<FirmwareComponent> PARSER = new AbstractParser<FirmwareComponent>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponent.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public FirmwareComponent m3933parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = FirmwareComponent.newBuilder();
                try {
                    builderNewBuilder.m3960mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3939buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3939buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3939buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3939buildPartial());
                }
            }
        };

        private FirmwareComponent(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.version_ = 0;
            this.name_ = "";
            this.size_ = 0;
            this.signature_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private FirmwareComponent() {
            this.version_ = 0;
            this.name_ = "";
            this.size_ = 0;
            this.signature_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.signature_ = "";
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new FirmwareComponent();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_fieldAccessorTable.ensureFieldAccessorsInitialized(FirmwareComponent.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public int getVersion() {
            return this.version_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public int getSize() {
            return this.size_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public String getSignature() {
            Object obj = this.signature_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.signature_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public ByteString getSignatureBytes() {
            Object obj = this.signature_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.signature_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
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
            int i = this.version_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.name_);
            }
            int i2 = this.size_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(3, i2);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.signature_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.signature_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.version_;
            int iComputeUInt32Size = i2 != 0 ? CodedOutputStream.computeUInt32Size(1, i2) : 0;
            if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                iComputeUInt32Size += GeneratedMessageV3.computeStringSize(2, this.name_);
            }
            int i3 = this.size_;
            if (i3 != 0) {
                iComputeUInt32Size += CodedOutputStream.computeUInt32Size(3, i3);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.signature_)) {
                iComputeUInt32Size += GeneratedMessageV3.computeStringSize(4, this.signature_);
            }
            int serializedSize = iComputeUInt32Size + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FirmwareComponent)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            FirmwareComponent firmwareComponent = (FirmwareComponent) obj;
            return getVersion() == firmwareComponent.getVersion() && getName().equals(firmwareComponent.getName()) && getSize() == firmwareComponent.getSize() && getSignature().equals(firmwareComponent.getSignature()) && getUnknownFields().equals(firmwareComponent.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getVersion()) * 37) + 2) * 53) + getName().hashCode()) * 37) + 3) * 53) + getSize()) * 37) + 4) * 53) + getSignature().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static FirmwareComponent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FirmwareComponent) PARSER.parseFrom(byteBuffer);
        }

        public static FirmwareComponent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirmwareComponent) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static FirmwareComponent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FirmwareComponent) PARSER.parseFrom(byteString);
        }

        public static FirmwareComponent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirmwareComponent) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static FirmwareComponent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FirmwareComponent) PARSER.parseFrom(bArr);
        }

        public static FirmwareComponent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirmwareComponent) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static FirmwareComponent parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static FirmwareComponent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FirmwareComponent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static FirmwareComponent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FirmwareComponent parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static FirmwareComponent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3930newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3932toBuilder();
        }

        public static Builder newBuilder(FirmwareComponent firmwareComponent) {
            return DEFAULT_INSTANCE.m3932toBuilder().mergeFrom(firmwareComponent);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3932toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3929newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements FirmwareComponentOrBuilder {
            private int bitField0_;
            private Object name_;
            private Object signature_;
            private int size_;
            private int version_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_fieldAccessorTable.ensureFieldAccessorsInitialized(FirmwareComponent.class, Builder.class);
            }

            private Builder() {
                this.name_ = "";
                this.signature_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.name_ = "";
                this.signature_ = "";
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3943clear() {
                super.clear();
                this.bitField0_ = 0;
                this.version_ = 0;
                this.name_ = "";
                this.size_ = 0;
                this.signature_ = "";
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareComponent mo3927getDefaultInstanceForType() {
                return FirmwareComponent.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareComponent m3937build() throws UninitializedMessageException {
                FirmwareComponent firmwareComponentM3939buildPartial = m3939buildPartial();
                if (firmwareComponentM3939buildPartial.isInitialized()) {
                    return firmwareComponentM3939buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(firmwareComponentM3939buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareComponent m3939buildPartial() {
                FirmwareComponent firmwareComponent = new FirmwareComponent(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(firmwareComponent);
                }
                onBuilt();
                return firmwareComponent;
            }

            private void buildPartial0(FirmwareComponent firmwareComponent) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    firmwareComponent.version_ = this.version_;
                }
                if ((i & 2) != 0) {
                    firmwareComponent.name_ = this.name_;
                }
                if ((i & 4) != 0) {
                    firmwareComponent.size_ = this.size_;
                }
                if ((i & 8) != 0) {
                    firmwareComponent.signature_ = this.signature_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3954clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3965setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3945clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3948clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3967setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3935addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3959mergeFrom(Message message) {
                if (message instanceof FirmwareComponent) {
                    return mergeFrom((FirmwareComponent) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(FirmwareComponent firmwareComponent) {
                if (firmwareComponent == FirmwareComponent.getDefaultInstance()) {
                    return this;
                }
                if (firmwareComponent.getVersion() != 0) {
                    setVersion(firmwareComponent.getVersion());
                }
                if (!firmwareComponent.getName().isEmpty()) {
                    this.name_ = firmwareComponent.name_;
                    this.bitField0_ |= 2;
                    onChanged();
                }
                if (firmwareComponent.getSize() != 0) {
                    setSize(firmwareComponent.getSize());
                }
                if (!firmwareComponent.getSignature().isEmpty()) {
                    this.signature_ = firmwareComponent.signature_;
                    this.bitField0_ |= 8;
                    onChanged();
                }
                m3963mergeUnknownFields(firmwareComponent.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3960mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.version_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    this.name_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 2;
                                } else if (tag == 24) {
                                    this.size_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 4;
                                } else if (tag == 34) {
                                    this.signature_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 8;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public int getVersion() {
                return this.version_;
            }

            public Builder setVersion(int i) {
                this.version_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearVersion() {
                this.bitField0_ &= -2;
                this.version_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.name_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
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
                this.name_ = FirmwareComponent.getDefaultInstance().getName();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public int getSize() {
                return this.size_;
            }

            public Builder setSize(int i) {
                this.size_ = i;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearSize() {
                this.bitField0_ &= -5;
                this.size_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public String getSignature() {
                Object obj = this.signature_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.signature_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public ByteString getSignatureBytes() {
                Object obj = this.signature_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.signature_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setSignature(String str) {
                str.getClass();
                this.signature_ = str;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearSignature() {
                this.signature_ = FirmwareComponent.getDefaultInstance().getSignature();
                this.bitField0_ &= -9;
                onChanged();
                return this;
            }

            public Builder setSignatureBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.signature_ = byteString;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3969setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3963mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static FirmwareComponent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<FirmwareComponent> parser() {
            return PARSER;
        }

        public Parser<FirmwareComponent> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public FirmwareComponent mo3927getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class FirmwareInformation extends GeneratedMessageV3 implements FirmwareInformationOrBuilder {
        public static final int COMPONENTS_FIELD_NUMBER = 3;
        public static final int DEVICE_ID_FIELD_NUMBER = 6;
        public static final int LOCALE_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int VERSION_FIELD_NUMBER = 1;
        public static final int VERSION_NAME_FIELD_NUMBER = 5;
        private static final long serialVersionUID = 0;
        private List<FirmwareComponent> components_;
        private int deviceId_;
        private volatile Object locale_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private volatile Object versionName_;
        private int version_;
        private static final FirmwareInformation DEFAULT_INSTANCE = new FirmwareInformation();
        private static final Parser<FirmwareInformation> PARSER = new AbstractParser<FirmwareInformation>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformation.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public FirmwareInformation m3977parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = FirmwareInformation.newBuilder();
                try {
                    builderNewBuilder.m4004mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3983buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3983buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3983buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3983buildPartial());
                }
            }
        };

        private FirmwareInformation(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.version_ = 0;
            this.name_ = "";
            this.locale_ = "";
            this.versionName_ = "";
            this.deviceId_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private FirmwareInformation() {
            this.version_ = 0;
            this.name_ = "";
            this.locale_ = "";
            this.versionName_ = "";
            this.deviceId_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.components_ = Collections.EMPTY_LIST;
            this.locale_ = "";
            this.versionName_ = "";
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new FirmwareInformation();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(FirmwareInformation.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public int getVersion() {
            return this.version_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public List<FirmwareComponent> getComponentsList() {
            return this.components_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public List<? extends FirmwareComponentOrBuilder> getComponentsOrBuilderList() {
            return this.components_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public int getComponentsCount() {
            return this.components_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public FirmwareComponent getComponents(int i) {
            return this.components_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public FirmwareComponentOrBuilder getComponentsOrBuilder(int i) {
            return this.components_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public String getLocale() {
            Object obj = this.locale_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.locale_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public ByteString getLocaleBytes() {
            Object obj = this.locale_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.locale_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public String getVersionName() {
            Object obj = this.versionName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.versionName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public ByteString getVersionNameBytes() {
            Object obj = this.versionName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.versionName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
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
            int i = this.version_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.name_);
            }
            for (int i2 = 0; i2 < this.components_.size(); i2++) {
                codedOutputStream.writeMessage(3, this.components_.get(i2));
            }
            if (!GeneratedMessageV3.isStringEmpty(this.locale_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.locale_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.versionName_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.versionName_);
            }
            int i3 = this.deviceId_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(6, i3);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.version_;
            int iComputeUInt32Size = i2 != 0 ? CodedOutputStream.computeUInt32Size(1, i2) : 0;
            if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                iComputeUInt32Size += GeneratedMessageV3.computeStringSize(2, this.name_);
            }
            for (int i3 = 0; i3 < this.components_.size(); i3++) {
                iComputeUInt32Size += CodedOutputStream.computeMessageSize(3, this.components_.get(i3));
            }
            if (!GeneratedMessageV3.isStringEmpty(this.locale_)) {
                iComputeUInt32Size += GeneratedMessageV3.computeStringSize(4, this.locale_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.versionName_)) {
                iComputeUInt32Size += GeneratedMessageV3.computeStringSize(5, this.versionName_);
            }
            int i4 = this.deviceId_;
            if (i4 != 0) {
                iComputeUInt32Size += CodedOutputStream.computeUInt32Size(6, i4);
            }
            int serializedSize = iComputeUInt32Size + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FirmwareInformation)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            FirmwareInformation firmwareInformation = (FirmwareInformation) obj;
            return getVersion() == firmwareInformation.getVersion() && getName().equals(firmwareInformation.getName()) && getComponentsList().equals(firmwareInformation.getComponentsList()) && getLocale().equals(firmwareInformation.getLocale()) && getVersionName().equals(firmwareInformation.getVersionName()) && getDeviceId() == firmwareInformation.getDeviceId() && getUnknownFields().equals(firmwareInformation.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getVersion()) * 37) + 2) * 53) + getName().hashCode();
            if (getComponentsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getComponentsList().hashCode();
            }
            int iHashCode2 = (((((((((((((iHashCode * 37) + 4) * 53) + getLocale().hashCode()) * 37) + 5) * 53) + getVersionName().hashCode()) * 37) + 6) * 53) + getDeviceId()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static FirmwareInformation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FirmwareInformation) PARSER.parseFrom(byteBuffer);
        }

        public static FirmwareInformation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirmwareInformation) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static FirmwareInformation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FirmwareInformation) PARSER.parseFrom(byteString);
        }

        public static FirmwareInformation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirmwareInformation) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static FirmwareInformation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FirmwareInformation) PARSER.parseFrom(bArr);
        }

        public static FirmwareInformation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirmwareInformation) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static FirmwareInformation parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static FirmwareInformation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FirmwareInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static FirmwareInformation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FirmwareInformation parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static FirmwareInformation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3974newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3976toBuilder();
        }

        public static Builder newBuilder(FirmwareInformation firmwareInformation) {
            return DEFAULT_INSTANCE.m3976toBuilder().mergeFrom(firmwareInformation);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3976toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3973newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements FirmwareInformationOrBuilder {
            private int bitField0_;
            private RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> componentsBuilder_;
            private List<FirmwareComponent> components_;
            private int deviceId_;
            private Object locale_;
            private Object name_;
            private Object versionName_;
            private int version_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(FirmwareInformation.class, Builder.class);
            }

            private Builder() {
                this.name_ = "";
                this.components_ = Collections.EMPTY_LIST;
                this.locale_ = "";
                this.versionName_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.name_ = "";
                this.components_ = Collections.EMPTY_LIST;
                this.locale_ = "";
                this.versionName_ = "";
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3987clear() {
                super.clear();
                this.bitField0_ = 0;
                this.version_ = 0;
                this.name_ = "";
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.components_ = Collections.EMPTY_LIST;
                } else {
                    this.components_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -5;
                this.locale_ = "";
                this.versionName_ = "";
                this.deviceId_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareInformation mo3971getDefaultInstanceForType() {
                return FirmwareInformation.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareInformation m3981build() throws UninitializedMessageException {
                FirmwareInformation firmwareInformationM3983buildPartial = m3983buildPartial();
                if (firmwareInformationM3983buildPartial.isInitialized()) {
                    return firmwareInformationM3983buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(firmwareInformationM3983buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareInformation m3983buildPartial() {
                FirmwareInformation firmwareInformation = new FirmwareInformation(this);
                buildPartialRepeatedFields(firmwareInformation);
                if (this.bitField0_ != 0) {
                    buildPartial0(firmwareInformation);
                }
                onBuilt();
                return firmwareInformation;
            }

            private void buildPartialRepeatedFields(FirmwareInformation firmwareInformation) {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    firmwareInformation.components_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 4) != 0) {
                    this.components_ = Collections.unmodifiableList(this.components_);
                    this.bitField0_ &= -5;
                }
                firmwareInformation.components_ = this.components_;
            }

            private void buildPartial0(FirmwareInformation firmwareInformation) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    firmwareInformation.version_ = this.version_;
                }
                if ((i & 2) != 0) {
                    firmwareInformation.name_ = this.name_;
                }
                if ((i & 8) != 0) {
                    firmwareInformation.locale_ = this.locale_;
                }
                if ((i & 16) != 0) {
                    firmwareInformation.versionName_ = this.versionName_;
                }
                if ((i & 32) != 0) {
                    firmwareInformation.deviceId_ = this.deviceId_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3998clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4009setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3989clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3992clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4011setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3979addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4003mergeFrom(Message message) {
                if (message instanceof FirmwareInformation) {
                    return mergeFrom((FirmwareInformation) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(FirmwareInformation firmwareInformation) {
                if (firmwareInformation == FirmwareInformation.getDefaultInstance()) {
                    return this;
                }
                if (firmwareInformation.getVersion() != 0) {
                    setVersion(firmwareInformation.getVersion());
                }
                if (!firmwareInformation.getName().isEmpty()) {
                    this.name_ = firmwareInformation.name_;
                    this.bitField0_ |= 2;
                    onChanged();
                }
                if (this.componentsBuilder_ == null) {
                    if (!firmwareInformation.components_.isEmpty()) {
                        if (this.components_.isEmpty()) {
                            this.components_ = firmwareInformation.components_;
                            this.bitField0_ &= -5;
                        } else {
                            ensureComponentsIsMutable();
                            this.components_.addAll(firmwareInformation.components_);
                        }
                        onChanged();
                    }
                } else if (!firmwareInformation.components_.isEmpty()) {
                    if (!this.componentsBuilder_.isEmpty()) {
                        this.componentsBuilder_.addAllMessages(firmwareInformation.components_);
                    } else {
                        this.componentsBuilder_.dispose();
                        this.componentsBuilder_ = null;
                        this.components_ = firmwareInformation.components_;
                        this.bitField0_ &= -5;
                        this.componentsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getComponentsFieldBuilder() : null;
                    }
                }
                if (!firmwareInformation.getLocale().isEmpty()) {
                    this.locale_ = firmwareInformation.locale_;
                    this.bitField0_ |= 8;
                    onChanged();
                }
                if (!firmwareInformation.getVersionName().isEmpty()) {
                    this.versionName_ = firmwareInformation.versionName_;
                    this.bitField0_ |= 16;
                    onChanged();
                }
                if (firmwareInformation.getDeviceId() != 0) {
                    setDeviceId(firmwareInformation.getDeviceId());
                }
                m4007mergeUnknownFields(firmwareInformation.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4004mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.version_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    this.name_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    FirmwareComponent message = codedInputStream.readMessage(FirmwareComponent.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureComponentsIsMutable();
                                        this.components_.add(message);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(message);
                                    }
                                } else if (tag == 34) {
                                    this.locale_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 8;
                                } else if (tag == 42) {
                                    this.versionName_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 16;
                                } else if (tag == 48) {
                                    this.deviceId_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 32;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public int getVersion() {
                return this.version_;
            }

            public Builder setVersion(int i) {
                this.version_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearVersion() {
                this.bitField0_ &= -2;
                this.version_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.name_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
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
                this.name_ = FirmwareInformation.getDefaultInstance().getName();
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

            private void ensureComponentsIsMutable() {
                if ((this.bitField0_ & 4) == 0) {
                    this.components_ = new ArrayList(this.components_);
                    this.bitField0_ |= 4;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public List<FirmwareComponent> getComponentsList() {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.components_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public int getComponentsCount() {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.components_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public FirmwareComponent getComponents(int i) {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.components_.get(i);
                }
                return repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setComponents(int i, FirmwareComponent firmwareComponent) {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    firmwareComponent.getClass();
                    ensureComponentsIsMutable();
                    this.components_.set(i, firmwareComponent);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, firmwareComponent);
                return this;
            }

            public Builder setComponents(int i, FirmwareComponent.Builder builder) {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureComponentsIsMutable();
                    this.components_.set(i, builder.m3937build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.m3937build());
                return this;
            }

            public Builder addComponents(FirmwareComponent firmwareComponent) {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    firmwareComponent.getClass();
                    ensureComponentsIsMutable();
                    this.components_.add(firmwareComponent);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(firmwareComponent);
                return this;
            }

            public Builder addComponents(int i, FirmwareComponent firmwareComponent) {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    firmwareComponent.getClass();
                    ensureComponentsIsMutable();
                    this.components_.add(i, firmwareComponent);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, firmwareComponent);
                return this;
            }

            public Builder addComponents(FirmwareComponent.Builder builder) {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureComponentsIsMutable();
                    this.components_.add(builder.m3937build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.m3937build());
                return this;
            }

            public Builder addComponents(int i, FirmwareComponent.Builder builder) {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureComponentsIsMutable();
                    this.components_.add(i, builder.m3937build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.m3937build());
                return this;
            }

            public Builder addAllComponents(Iterable<? extends FirmwareComponent> iterable) {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureComponentsIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.components_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearComponents() {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.components_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -5;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeComponents(int i) {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureComponentsIsMutable();
                    this.components_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public FirmwareComponent.Builder getComponentsBuilder(int i) {
                return getComponentsFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public FirmwareComponentOrBuilder getComponentsOrBuilder(int i) {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.components_.get(i);
                }
                return (FirmwareComponentOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public List<? extends FirmwareComponentOrBuilder> getComponentsOrBuilderList() {
                RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> repeatedFieldBuilderV3 = this.componentsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.components_);
            }

            public FirmwareComponent.Builder addComponentsBuilder() {
                return getComponentsFieldBuilder().addBuilder(FirmwareComponent.getDefaultInstance());
            }

            public FirmwareComponent.Builder addComponentsBuilder(int i) {
                return getComponentsFieldBuilder().addBuilder(i, FirmwareComponent.getDefaultInstance());
            }

            public List<FirmwareComponent.Builder> getComponentsBuilderList() {
                return getComponentsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> getComponentsFieldBuilder() {
                if (this.componentsBuilder_ == null) {
                    this.componentsBuilder_ = new RepeatedFieldBuilderV3<>(this.components_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                    this.components_ = null;
                }
                return this.componentsBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public String getLocale() {
                Object obj = this.locale_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.locale_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public ByteString getLocaleBytes() {
                Object obj = this.locale_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.locale_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setLocale(String str) {
                str.getClass();
                this.locale_ = str;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearLocale() {
                this.locale_ = FirmwareInformation.getDefaultInstance().getLocale();
                this.bitField0_ &= -9;
                onChanged();
                return this;
            }

            public Builder setLocaleBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.locale_ = byteString;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public String getVersionName() {
                Object obj = this.versionName_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.versionName_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public ByteString getVersionNameBytes() {
                Object obj = this.versionName_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.versionName_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setVersionName(String str) {
                str.getClass();
                this.versionName_ = str;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder clearVersionName() {
                this.versionName_ = FirmwareInformation.getDefaultInstance().getVersionName();
                this.bitField0_ &= -17;
                onChanged();
                return this;
            }

            public Builder setVersionNameBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.versionName_ = byteString;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public int getDeviceId() {
                return this.deviceId_;
            }

            public Builder setDeviceId(int i) {
                this.deviceId_ = i;
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder clearDeviceId() {
                this.bitField0_ &= -33;
                this.deviceId_ = 0;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4013setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4007mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static FirmwareInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<FirmwareInformation> parser() {
            return PARSER;
        }

        public Parser<FirmwareInformation> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public FirmwareInformation mo3971getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class FirmwareUpdatePreferences extends GeneratedMessageV3 implements FirmwareUpdatePreferencesOrBuilder {
        public static final int DESIRED_COMPONENTS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private LazyStringList desiredComponents_;
        private byte memoizedIsInitialized;
        private static final FirmwareUpdatePreferences DEFAULT_INSTANCE = new FirmwareUpdatePreferences();
        private static final Parser<FirmwareUpdatePreferences> PARSER = new AbstractParser<FirmwareUpdatePreferences>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferences.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public FirmwareUpdatePreferences m4022parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = FirmwareUpdatePreferences.newBuilder();
                try {
                    builderNewBuilder.m4049mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m4028buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m4028buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m4028buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m4028buildPartial());
                }
            }
        };

        private FirmwareUpdatePreferences(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private FirmwareUpdatePreferences() {
            this.memoizedIsInitialized = (byte) -1;
            this.desiredComponents_ = LazyStringArrayList.EMPTY;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new FirmwareUpdatePreferences();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_fieldAccessorTable.ensureFieldAccessorsInitialized(FirmwareUpdatePreferences.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        /* JADX INFO: renamed from: getDesiredComponentsList, reason: merged with bridge method [inline-methods] */
        public ProtocolStringList mo4016getDesiredComponentsList() {
            return this.desiredComponents_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        public int getDesiredComponentsCount() {
            return this.desiredComponents_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        public String getDesiredComponents(int i) {
            return (String) this.desiredComponents_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        public ByteString getDesiredComponentsBytes(int i) {
            return this.desiredComponents_.getByteString(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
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
            for (int i = 0; i < this.desiredComponents_.size(); i++) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.desiredComponents_.getRaw(i));
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSizeNoTag = 0;
            for (int i2 = 0; i2 < this.desiredComponents_.size(); i2++) {
                iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.desiredComponents_.getRaw(i2));
            }
            int size = iComputeStringSizeNoTag + mo4016getDesiredComponentsList().size() + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FirmwareUpdatePreferences)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            FirmwareUpdatePreferences firmwareUpdatePreferences = (FirmwareUpdatePreferences) obj;
            return mo4016getDesiredComponentsList().equals(firmwareUpdatePreferences.mo4016getDesiredComponentsList()) && getUnknownFields().equals(firmwareUpdatePreferences.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getDesiredComponentsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + mo4016getDesiredComponentsList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static FirmwareUpdatePreferences parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FirmwareUpdatePreferences) PARSER.parseFrom(byteBuffer);
        }

        public static FirmwareUpdatePreferences parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirmwareUpdatePreferences) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static FirmwareUpdatePreferences parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FirmwareUpdatePreferences) PARSER.parseFrom(byteString);
        }

        public static FirmwareUpdatePreferences parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirmwareUpdatePreferences) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static FirmwareUpdatePreferences parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FirmwareUpdatePreferences) PARSER.parseFrom(bArr);
        }

        public static FirmwareUpdatePreferences parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirmwareUpdatePreferences) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static FirmwareUpdatePreferences parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static FirmwareUpdatePreferences parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FirmwareUpdatePreferences parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static FirmwareUpdatePreferences parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static FirmwareUpdatePreferences parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static FirmwareUpdatePreferences parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4019newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4021toBuilder();
        }

        public static Builder newBuilder(FirmwareUpdatePreferences firmwareUpdatePreferences) {
            return DEFAULT_INSTANCE.m4021toBuilder().mergeFrom(firmwareUpdatePreferences);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4021toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4018newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements FirmwareUpdatePreferencesOrBuilder {
            private int bitField0_;
            private LazyStringList desiredComponents_;

            private void buildPartial0(FirmwareUpdatePreferences firmwareUpdatePreferences) {
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_fieldAccessorTable.ensureFieldAccessorsInitialized(FirmwareUpdatePreferences.class, Builder.class);
            }

            private Builder() {
                this.desiredComponents_ = LazyStringArrayList.EMPTY;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.desiredComponents_ = LazyStringArrayList.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4032clear() {
                super.clear();
                this.bitField0_ = 0;
                this.desiredComponents_ = LazyStringArrayList.EMPTY;
                this.bitField0_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareUpdatePreferences mo4015getDefaultInstanceForType() {
                return FirmwareUpdatePreferences.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareUpdatePreferences m4026build() throws UninitializedMessageException {
                FirmwareUpdatePreferences firmwareUpdatePreferencesM4028buildPartial = m4028buildPartial();
                if (firmwareUpdatePreferencesM4028buildPartial.isInitialized()) {
                    return firmwareUpdatePreferencesM4028buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(firmwareUpdatePreferencesM4028buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareUpdatePreferences m4028buildPartial() {
                FirmwareUpdatePreferences firmwareUpdatePreferences = new FirmwareUpdatePreferences(this);
                buildPartialRepeatedFields(firmwareUpdatePreferences);
                if (this.bitField0_ != 0) {
                    buildPartial0(firmwareUpdatePreferences);
                }
                onBuilt();
                return firmwareUpdatePreferences;
            }

            private void buildPartialRepeatedFields(FirmwareUpdatePreferences firmwareUpdatePreferences) {
                if ((this.bitField0_ & 1) != 0) {
                    this.desiredComponents_ = this.desiredComponents_.getUnmodifiableView();
                    this.bitField0_ &= -2;
                }
                firmwareUpdatePreferences.desiredComponents_ = this.desiredComponents_;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4043clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4054setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4034clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4037clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4056setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4024addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4048mergeFrom(Message message) {
                if (message instanceof FirmwareUpdatePreferences) {
                    return mergeFrom((FirmwareUpdatePreferences) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(FirmwareUpdatePreferences firmwareUpdatePreferences) {
                if (firmwareUpdatePreferences == FirmwareUpdatePreferences.getDefaultInstance()) {
                    return this;
                }
                if (!firmwareUpdatePreferences.desiredComponents_.isEmpty()) {
                    if (this.desiredComponents_.isEmpty()) {
                        this.desiredComponents_ = firmwareUpdatePreferences.desiredComponents_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureDesiredComponentsIsMutable();
                        this.desiredComponents_.addAll(firmwareUpdatePreferences.desiredComponents_);
                    }
                    onChanged();
                }
                m4052mergeUnknownFields(firmwareUpdatePreferences.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4049mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                    ensureDesiredComponentsIsMutable();
                                    this.desiredComponents_.add(stringRequireUtf8);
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

            private void ensureDesiredComponentsIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.desiredComponents_ = new LazyStringArrayList(this.desiredComponents_);
                    this.bitField0_ |= 1;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            /* JADX INFO: renamed from: getDesiredComponentsList, reason: merged with bridge method [inline-methods] */
            public ProtocolStringList mo4016getDesiredComponentsList() {
                return this.desiredComponents_.getUnmodifiableView();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            public int getDesiredComponentsCount() {
                return this.desiredComponents_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            public String getDesiredComponents(int i) {
                return (String) this.desiredComponents_.get(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            public ByteString getDesiredComponentsBytes(int i) {
                return this.desiredComponents_.getByteString(i);
            }

            public Builder setDesiredComponents(int i, String str) {
                str.getClass();
                ensureDesiredComponentsIsMutable();
                this.desiredComponents_.set(i, str);
                onChanged();
                return this;
            }

            public Builder addDesiredComponents(String str) {
                str.getClass();
                ensureDesiredComponentsIsMutable();
                this.desiredComponents_.add(str);
                onChanged();
                return this;
            }

            public Builder addAllDesiredComponents(Iterable<String> iterable) {
                ensureDesiredComponentsIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.desiredComponents_);
                onChanged();
                return this;
            }

            public Builder clearDesiredComponents() {
                this.desiredComponents_ = LazyStringArrayList.EMPTY;
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder addDesiredComponentsBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                ensureDesiredComponentsIsMutable();
                this.desiredComponents_.add(byteString);
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4058setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4052mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static FirmwareUpdatePreferences getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<FirmwareUpdatePreferences> parser() {
            return PARSER;
        }

        public Parser<FirmwareUpdatePreferences> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public FirmwareUpdatePreferences mo4015getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class GetFirmwareInformation extends GeneratedMessageV3 implements GetFirmwareInformationOrBuilder {
        public static final int DEVICE_ID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int deviceId_;
        private byte memoizedIsInitialized;
        private static final GetFirmwareInformation DEFAULT_INSTANCE = new GetFirmwareInformation();
        private static final Parser<GetFirmwareInformation> PARSER = new AbstractParser<GetFirmwareInformation>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformation.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public GetFirmwareInformation m4110parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = GetFirmwareInformation.newBuilder();
                try {
                    builderNewBuilder.m4137mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m4116buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m4116buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m4116buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m4116buildPartial());
                }
            }
        };

        private GetFirmwareInformation(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.deviceId_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private GetFirmwareInformation() {
            this.deviceId_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new GetFirmwareInformation();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(GetFirmwareInformation.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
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
            if (!(obj instanceof GetFirmwareInformation)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            GetFirmwareInformation getFirmwareInformation = (GetFirmwareInformation) obj;
            return getDeviceId() == getFirmwareInformation.getDeviceId() && getUnknownFields().equals(getFirmwareInformation.getUnknownFields());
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

        public static GetFirmwareInformation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetFirmwareInformation) PARSER.parseFrom(byteBuffer);
        }

        public static GetFirmwareInformation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetFirmwareInformation) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static GetFirmwareInformation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetFirmwareInformation) PARSER.parseFrom(byteString);
        }

        public static GetFirmwareInformation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetFirmwareInformation) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static GetFirmwareInformation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetFirmwareInformation) PARSER.parseFrom(bArr);
        }

        public static GetFirmwareInformation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetFirmwareInformation) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static GetFirmwareInformation parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static GetFirmwareInformation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetFirmwareInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GetFirmwareInformation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetFirmwareInformation parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static GetFirmwareInformation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4107newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4109toBuilder();
        }

        public static Builder newBuilder(GetFirmwareInformation getFirmwareInformation) {
            return DEFAULT_INSTANCE.m4109toBuilder().mergeFrom(getFirmwareInformation);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4109toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4106newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GetFirmwareInformationOrBuilder {
            private int bitField0_;
            private int deviceId_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_fieldAccessorTable.ensureFieldAccessorsInitialized(GetFirmwareInformation.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4120clear() {
                super.clear();
                this.bitField0_ = 0;
                this.deviceId_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareInformation mo4104getDefaultInstanceForType() {
                return GetFirmwareInformation.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareInformation m4114build() throws UninitializedMessageException {
                GetFirmwareInformation getFirmwareInformationM4116buildPartial = m4116buildPartial();
                if (getFirmwareInformationM4116buildPartial.isInitialized()) {
                    return getFirmwareInformationM4116buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(getFirmwareInformationM4116buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareInformation m4116buildPartial() {
                GetFirmwareInformation getFirmwareInformation = new GetFirmwareInformation(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(getFirmwareInformation);
                }
                onBuilt();
                return getFirmwareInformation;
            }

            private void buildPartial0(GetFirmwareInformation getFirmwareInformation) {
                if ((this.bitField0_ & 1) != 0) {
                    getFirmwareInformation.deviceId_ = this.deviceId_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4131clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4142setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4122clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4125clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4144setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4112addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4136mergeFrom(Message message) {
                if (message instanceof GetFirmwareInformation) {
                    return mergeFrom((GetFirmwareInformation) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(GetFirmwareInformation getFirmwareInformation) {
                if (getFirmwareInformation == GetFirmwareInformation.getDefaultInstance()) {
                    return this;
                }
                if (getFirmwareInformation.getDeviceId() != 0) {
                    setDeviceId(getFirmwareInformation.getDeviceId());
                }
                m4140mergeUnknownFields(getFirmwareInformation.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4137mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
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
            public final Builder m4146setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4140mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static GetFirmwareInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<GetFirmwareInformation> parser() {
            return PARSER;
        }

        public Parser<GetFirmwareInformation> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetFirmwareInformation mo4104getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class GetCachedComponent extends GeneratedMessageV3 implements GetCachedComponentOrBuilder {
        public static final int NAME_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private static final GetCachedComponent DEFAULT_INSTANCE = new GetCachedComponent();
        private static final Parser<GetCachedComponent> PARSER = new AbstractParser<GetCachedComponent>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponent.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public GetCachedComponent m4066parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = GetCachedComponent.newBuilder();
                try {
                    builderNewBuilder.m4093mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m4072buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m4072buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m4072buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m4072buildPartial());
                }
            }
        };

        private GetCachedComponent(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.name_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private GetCachedComponent() {
            this.name_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new GetCachedComponent();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_fieldAccessorTable.ensureFieldAccessorsInitialized(GetCachedComponent.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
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
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = (!GeneratedMessageV3.isStringEmpty(this.name_) ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GetCachedComponent)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            GetCachedComponent getCachedComponent = (GetCachedComponent) obj;
            return getName().equals(getCachedComponent.getName()) && getUnknownFields().equals(getCachedComponent.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static GetCachedComponent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetCachedComponent) PARSER.parseFrom(byteBuffer);
        }

        public static GetCachedComponent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetCachedComponent) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static GetCachedComponent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetCachedComponent) PARSER.parseFrom(byteString);
        }

        public static GetCachedComponent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetCachedComponent) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static GetCachedComponent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetCachedComponent) PARSER.parseFrom(bArr);
        }

        public static GetCachedComponent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetCachedComponent) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static GetCachedComponent parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static GetCachedComponent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetCachedComponent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GetCachedComponent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetCachedComponent parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static GetCachedComponent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4063newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4065toBuilder();
        }

        public static Builder newBuilder(GetCachedComponent getCachedComponent) {
            return DEFAULT_INSTANCE.m4065toBuilder().mergeFrom(getCachedComponent);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4065toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4062newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GetCachedComponentOrBuilder {
            private int bitField0_;
            private Object name_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_fieldAccessorTable.ensureFieldAccessorsInitialized(GetCachedComponent.class, Builder.class);
            }

            private Builder() {
                this.name_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.name_ = "";
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4076clear() {
                super.clear();
                this.bitField0_ = 0;
                this.name_ = "";
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCachedComponent mo4060getDefaultInstanceForType() {
                return GetCachedComponent.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCachedComponent m4070build() throws UninitializedMessageException {
                GetCachedComponent getCachedComponentM4072buildPartial = m4072buildPartial();
                if (getCachedComponentM4072buildPartial.isInitialized()) {
                    return getCachedComponentM4072buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(getCachedComponentM4072buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCachedComponent m4072buildPartial() {
                GetCachedComponent getCachedComponent = new GetCachedComponent(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(getCachedComponent);
                }
                onBuilt();
                return getCachedComponent;
            }

            private void buildPartial0(GetCachedComponent getCachedComponent) {
                if ((this.bitField0_ & 1) != 0) {
                    getCachedComponent.name_ = this.name_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4087clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4098setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4078clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4081clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4100setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4068addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4092mergeFrom(Message message) {
                if (message instanceof GetCachedComponent) {
                    return mergeFrom((GetCachedComponent) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(GetCachedComponent getCachedComponent) {
                if (getCachedComponent == GetCachedComponent.getDefaultInstance()) {
                    return this;
                }
                if (!getCachedComponent.getName().isEmpty()) {
                    this.name_ = getCachedComponent.name_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                m4096mergeUnknownFields(getCachedComponent.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4093mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.name_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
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
                this.name_ = GetCachedComponent.getDefaultInstance().getName();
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

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4102setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4096mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static GetCachedComponent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<GetCachedComponent> parser() {
            return PARSER;
        }

        public Parser<GetCachedComponent> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetCachedComponent mo4060getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class ResetCachedComponent extends GeneratedMessageV3 implements ResetCachedComponentOrBuilder {
        public static final int NAME_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private static final ResetCachedComponent DEFAULT_INSTANCE = new ResetCachedComponent();
        private static final Parser<ResetCachedComponent> PARSER = new AbstractParser<ResetCachedComponent>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponent.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ResetCachedComponent m4198parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = ResetCachedComponent.newBuilder();
                try {
                    builderNewBuilder.m4225mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m4204buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m4204buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m4204buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m4204buildPartial());
                }
            }
        };

        private ResetCachedComponent(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.name_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private ResetCachedComponent() {
            this.name_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ResetCachedComponent();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetCachedComponent.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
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
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = (!GeneratedMessageV3.isStringEmpty(this.name_) ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ResetCachedComponent)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ResetCachedComponent resetCachedComponent = (ResetCachedComponent) obj;
            return getName().equals(resetCachedComponent.getName()) && getUnknownFields().equals(resetCachedComponent.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static ResetCachedComponent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ResetCachedComponent) PARSER.parseFrom(byteBuffer);
        }

        public static ResetCachedComponent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResetCachedComponent) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ResetCachedComponent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ResetCachedComponent) PARSER.parseFrom(byteString);
        }

        public static ResetCachedComponent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResetCachedComponent) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ResetCachedComponent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ResetCachedComponent) PARSER.parseFrom(bArr);
        }

        public static ResetCachedComponent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResetCachedComponent) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ResetCachedComponent parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ResetCachedComponent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ResetCachedComponent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ResetCachedComponent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ResetCachedComponent parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ResetCachedComponent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4195newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4197toBuilder();
        }

        public static Builder newBuilder(ResetCachedComponent resetCachedComponent) {
            return DEFAULT_INSTANCE.m4197toBuilder().mergeFrom(resetCachedComponent);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4197toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4194newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ResetCachedComponentOrBuilder {
            private int bitField0_;
            private Object name_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_fieldAccessorTable.ensureFieldAccessorsInitialized(ResetCachedComponent.class, Builder.class);
            }

            private Builder() {
                this.name_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.name_ = "";
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4208clear() {
                super.clear();
                this.bitField0_ = 0;
                this.name_ = "";
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ResetCachedComponent mo4192getDefaultInstanceForType() {
                return ResetCachedComponent.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ResetCachedComponent m4202build() throws UninitializedMessageException {
                ResetCachedComponent resetCachedComponentM4204buildPartial = m4204buildPartial();
                if (resetCachedComponentM4204buildPartial.isInitialized()) {
                    return resetCachedComponentM4204buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(resetCachedComponentM4204buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ResetCachedComponent m4204buildPartial() {
                ResetCachedComponent resetCachedComponent = new ResetCachedComponent(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(resetCachedComponent);
                }
                onBuilt();
                return resetCachedComponent;
            }

            private void buildPartial0(ResetCachedComponent resetCachedComponent) {
                if ((this.bitField0_ & 1) != 0) {
                    resetCachedComponent.name_ = this.name_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4219clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4230setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4210clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4213clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4232setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4200addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4224mergeFrom(Message message) {
                if (message instanceof ResetCachedComponent) {
                    return mergeFrom((ResetCachedComponent) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ResetCachedComponent resetCachedComponent) {
                if (resetCachedComponent == ResetCachedComponent.getDefaultInstance()) {
                    return this;
                }
                if (!resetCachedComponent.getName().isEmpty()) {
                    this.name_ = resetCachedComponent.name_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                m4228mergeUnknownFields(resetCachedComponent.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4225mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.name_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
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
                this.name_ = ResetCachedComponent.getDefaultInstance().getName();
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

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4234setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4228mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static ResetCachedComponent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ResetCachedComponent> parser() {
            return PARSER;
        }

        public Parser<ResetCachedComponent> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ResetCachedComponent mo4192getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class UpdateComponentSegment extends GeneratedMessageV3 implements UpdateComponentSegmentOrBuilder {
        public static final int COMPONENT_NAME_FIELD_NUMBER = 1;
        public static final int COMPONENT_OFFSET_FIELD_NUMBER = 2;
        private static final UpdateComponentSegment DEFAULT_INSTANCE = new UpdateComponentSegment();
        private static final Parser<UpdateComponentSegment> PARSER = new AbstractParser<UpdateComponentSegment>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegment.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpdateComponentSegment m4242parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = UpdateComponentSegment.newBuilder();
                try {
                    builderNewBuilder.m4269mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m4248buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m4248buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m4248buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m4248buildPartial());
                }
            }
        };
        public static final int SEGMENT_SIGNATURE_FIELD_NUMBER = 4;
        public static final int SEGMENT_SIZE_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private volatile Object componentName_;
        private int componentOffset_;
        private byte memoizedIsInitialized;
        private volatile Object segmentSignature_;
        private int segmentSize_;

        private UpdateComponentSegment(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.componentName_ = "";
            this.componentOffset_ = 0;
            this.segmentSize_ = 0;
            this.segmentSignature_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpdateComponentSegment() {
            this.componentName_ = "";
            this.componentOffset_ = 0;
            this.segmentSize_ = 0;
            this.segmentSignature_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.componentName_ = "";
            this.segmentSignature_ = "";
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpdateComponentSegment();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateComponentSegment.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public String getComponentName() {
            Object obj = this.componentName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.componentName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public ByteString getComponentNameBytes() {
            Object obj = this.componentName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.componentName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public int getComponentOffset() {
            return this.componentOffset_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public int getSegmentSize() {
            return this.segmentSize_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public String getSegmentSignature() {
            Object obj = this.segmentSignature_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.segmentSignature_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public ByteString getSegmentSignatureBytes() {
            Object obj = this.segmentSignature_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.segmentSignature_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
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
            if (!GeneratedMessageV3.isStringEmpty(this.componentName_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.componentName_);
            }
            int i = this.componentOffset_;
            if (i != 0) {
                codedOutputStream.writeUInt32(2, i);
            }
            int i2 = this.segmentSize_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(3, i2);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.segmentSignature_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.segmentSignature_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.componentName_) ? GeneratedMessageV3.computeStringSize(1, this.componentName_) : 0;
            int i2 = this.componentOffset_;
            if (i2 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt32Size(2, i2);
            }
            int i3 = this.segmentSize_;
            if (i3 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt32Size(3, i3);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.segmentSignature_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.segmentSignature_);
            }
            int serializedSize = iComputeStringSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpdateComponentSegment)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpdateComponentSegment updateComponentSegment = (UpdateComponentSegment) obj;
            return getComponentName().equals(updateComponentSegment.getComponentName()) && getComponentOffset() == updateComponentSegment.getComponentOffset() && getSegmentSize() == updateComponentSegment.getSegmentSize() && getSegmentSignature().equals(updateComponentSegment.getSegmentSignature()) && getUnknownFields().equals(updateComponentSegment.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getComponentName().hashCode()) * 37) + 2) * 53) + getComponentOffset()) * 37) + 3) * 53) + getSegmentSize()) * 37) + 4) * 53) + getSegmentSignature().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static UpdateComponentSegment parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (UpdateComponentSegment) PARSER.parseFrom(byteBuffer);
        }

        public static UpdateComponentSegment parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UpdateComponentSegment) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpdateComponentSegment parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (UpdateComponentSegment) PARSER.parseFrom(byteString);
        }

        public static UpdateComponentSegment parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UpdateComponentSegment) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpdateComponentSegment parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (UpdateComponentSegment) PARSER.parseFrom(bArr);
        }

        public static UpdateComponentSegment parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UpdateComponentSegment) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpdateComponentSegment parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpdateComponentSegment parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpdateComponentSegment parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpdateComponentSegment parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpdateComponentSegment parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpdateComponentSegment parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4239newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4241toBuilder();
        }

        public static Builder newBuilder(UpdateComponentSegment updateComponentSegment) {
            return DEFAULT_INSTANCE.m4241toBuilder().mergeFrom(updateComponentSegment);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4241toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4238newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpdateComponentSegmentOrBuilder {
            private int bitField0_;
            private Object componentName_;
            private int componentOffset_;
            private Object segmentSignature_;
            private int segmentSize_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateComponentSegment.class, Builder.class);
            }

            private Builder() {
                this.componentName_ = "";
                this.segmentSignature_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.componentName_ = "";
                this.segmentSignature_ = "";
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4252clear() {
                super.clear();
                this.bitField0_ = 0;
                this.componentName_ = "";
                this.componentOffset_ = 0;
                this.segmentSize_ = 0;
                this.segmentSignature_ = "";
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateComponentSegment mo4236getDefaultInstanceForType() {
                return UpdateComponentSegment.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateComponentSegment m4246build() throws UninitializedMessageException {
                UpdateComponentSegment updateComponentSegmentM4248buildPartial = m4248buildPartial();
                if (updateComponentSegmentM4248buildPartial.isInitialized()) {
                    return updateComponentSegmentM4248buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(updateComponentSegmentM4248buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateComponentSegment m4248buildPartial() {
                UpdateComponentSegment updateComponentSegment = new UpdateComponentSegment(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(updateComponentSegment);
                }
                onBuilt();
                return updateComponentSegment;
            }

            private void buildPartial0(UpdateComponentSegment updateComponentSegment) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    updateComponentSegment.componentName_ = this.componentName_;
                }
                if ((i & 2) != 0) {
                    updateComponentSegment.componentOffset_ = this.componentOffset_;
                }
                if ((i & 4) != 0) {
                    updateComponentSegment.segmentSize_ = this.segmentSize_;
                }
                if ((i & 8) != 0) {
                    updateComponentSegment.segmentSignature_ = this.segmentSignature_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4263clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4274setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4254clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4257clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4276setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4244addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4268mergeFrom(Message message) {
                if (message instanceof UpdateComponentSegment) {
                    return mergeFrom((UpdateComponentSegment) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpdateComponentSegment updateComponentSegment) {
                if (updateComponentSegment == UpdateComponentSegment.getDefaultInstance()) {
                    return this;
                }
                if (!updateComponentSegment.getComponentName().isEmpty()) {
                    this.componentName_ = updateComponentSegment.componentName_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (updateComponentSegment.getComponentOffset() != 0) {
                    setComponentOffset(updateComponentSegment.getComponentOffset());
                }
                if (updateComponentSegment.getSegmentSize() != 0) {
                    setSegmentSize(updateComponentSegment.getSegmentSize());
                }
                if (!updateComponentSegment.getSegmentSignature().isEmpty()) {
                    this.segmentSignature_ = updateComponentSegment.segmentSignature_;
                    this.bitField0_ |= 8;
                    onChanged();
                }
                m4272mergeUnknownFields(updateComponentSegment.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4269mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.componentName_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.componentOffset_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 2;
                                } else if (tag == 24) {
                                    this.segmentSize_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 4;
                                } else if (tag == 34) {
                                    this.segmentSignature_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 8;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public String getComponentName() {
                Object obj = this.componentName_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.componentName_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public ByteString getComponentNameBytes() {
                Object obj = this.componentName_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.componentName_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setComponentName(String str) {
                str.getClass();
                this.componentName_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearComponentName() {
                this.componentName_ = UpdateComponentSegment.getDefaultInstance().getComponentName();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder setComponentNameBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.componentName_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public int getComponentOffset() {
                return this.componentOffset_;
            }

            public Builder setComponentOffset(int i) {
                this.componentOffset_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearComponentOffset() {
                this.bitField0_ &= -3;
                this.componentOffset_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public int getSegmentSize() {
                return this.segmentSize_;
            }

            public Builder setSegmentSize(int i) {
                this.segmentSize_ = i;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearSegmentSize() {
                this.bitField0_ &= -5;
                this.segmentSize_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public String getSegmentSignature() {
                Object obj = this.segmentSignature_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.segmentSignature_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public ByteString getSegmentSignatureBytes() {
                Object obj = this.segmentSignature_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.segmentSignature_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setSegmentSignature(String str) {
                str.getClass();
                this.segmentSignature_ = str;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearSegmentSignature() {
                this.segmentSignature_ = UpdateComponentSegment.getDefaultInstance().getSegmentSignature();
                this.bitField0_ &= -9;
                onChanged();
                return this;
            }

            public Builder setSegmentSignatureBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.segmentSignature_ = byteString;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4278setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4272mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static UpdateComponentSegment getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpdateComponentSegment> parser() {
            return PARSER;
        }

        public Parser<UpdateComponentSegment> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public UpdateComponentSegment mo4236getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class ApplyFirmware extends GeneratedMessageV3 implements ApplyFirmwareOrBuilder {
        public static final int FIRMWARE_INFORMATION_FIELD_NUMBER = 1;
        public static final int RESTART_REQUIRED_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private FirmwareInformation firmwareInformation_;
        private byte memoizedIsInitialized;
        private boolean restartRequired_;
        private static final ApplyFirmware DEFAULT_INSTANCE = new ApplyFirmware();
        private static final Parser<ApplyFirmware> PARSER = new AbstractParser<ApplyFirmware>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmware.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ApplyFirmware m3889parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = ApplyFirmware.newBuilder();
                try {
                    builderNewBuilder.m3916mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3895buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3895buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3895buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3895buildPartial());
                }
            }
        };

        private ApplyFirmware(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.restartRequired_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        private ApplyFirmware() {
            this.restartRequired_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ApplyFirmware();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_fieldAccessorTable.ensureFieldAccessorsInitialized(ApplyFirmware.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        public boolean hasFirmwareInformation() {
            return this.firmwareInformation_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        public FirmwareInformation getFirmwareInformation() {
            FirmwareInformation firmwareInformation = this.firmwareInformation_;
            return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        public FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
            FirmwareInformation firmwareInformation = this.firmwareInformation_;
            return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        public boolean getRestartRequired() {
            return this.restartRequired_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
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
            if (this.firmwareInformation_ != null) {
                codedOutputStream.writeMessage(1, getFirmwareInformation());
            }
            boolean z = this.restartRequired_;
            if (z) {
                codedOutputStream.writeBool(2, z);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = this.firmwareInformation_ != null ? CodedOutputStream.computeMessageSize(1, getFirmwareInformation()) : 0;
            boolean z = this.restartRequired_;
            if (z) {
                iComputeMessageSize += CodedOutputStream.computeBoolSize(2, z);
            }
            int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ApplyFirmware)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ApplyFirmware applyFirmware = (ApplyFirmware) obj;
            if (hasFirmwareInformation() != applyFirmware.hasFirmwareInformation()) {
                return false;
            }
            return (!hasFirmwareInformation() || getFirmwareInformation().equals(applyFirmware.getFirmwareInformation())) && getRestartRequired() == applyFirmware.getRestartRequired() && getUnknownFields().equals(applyFirmware.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasFirmwareInformation()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getFirmwareInformation().hashCode();
            }
            int iHashBoolean = (((((iHashCode * 37) + 2) * 53) + Internal.hashBoolean(getRestartRequired())) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashBoolean;
            return iHashBoolean;
        }

        public static ApplyFirmware parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ApplyFirmware) PARSER.parseFrom(byteBuffer);
        }

        public static ApplyFirmware parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ApplyFirmware) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ApplyFirmware parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ApplyFirmware) PARSER.parseFrom(byteString);
        }

        public static ApplyFirmware parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ApplyFirmware) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ApplyFirmware parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ApplyFirmware) PARSER.parseFrom(bArr);
        }

        public static ApplyFirmware parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ApplyFirmware) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ApplyFirmware parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ApplyFirmware parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ApplyFirmware parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ApplyFirmware parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ApplyFirmware parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ApplyFirmware parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3886newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3888toBuilder();
        }

        public static Builder newBuilder(ApplyFirmware applyFirmware) {
            return DEFAULT_INSTANCE.m3888toBuilder().mergeFrom(applyFirmware);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3888toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3885newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ApplyFirmwareOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> firmwareInformationBuilder_;
            private FirmwareInformation firmwareInformation_;
            private boolean restartRequired_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_fieldAccessorTable.ensureFieldAccessorsInitialized(ApplyFirmware.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3899clear() {
                super.clear();
                this.bitField0_ = 0;
                this.firmwareInformation_ = null;
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.firmwareInformationBuilder_ = null;
                }
                this.restartRequired_ = false;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ApplyFirmware mo3883getDefaultInstanceForType() {
                return ApplyFirmware.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ApplyFirmware m3893build() throws UninitializedMessageException {
                ApplyFirmware applyFirmwareM3895buildPartial = m3895buildPartial();
                if (applyFirmwareM3895buildPartial.isInitialized()) {
                    return applyFirmwareM3895buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(applyFirmwareM3895buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ApplyFirmware m3895buildPartial() {
                ApplyFirmware applyFirmware = new ApplyFirmware(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(applyFirmware);
                }
                onBuilt();
                return applyFirmware;
            }

            private void buildPartial0(ApplyFirmware applyFirmware) {
                FirmwareInformation firmwareInformationBuild;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        firmwareInformationBuild = this.firmwareInformation_;
                    } else {
                        firmwareInformationBuild = singleFieldBuilderV3.build();
                    }
                    applyFirmware.firmwareInformation_ = firmwareInformationBuild;
                }
                if ((i & 2) != 0) {
                    applyFirmware.restartRequired_ = this.restartRequired_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3910clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3921setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3901clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3904clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3923setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3891addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3915mergeFrom(Message message) {
                if (message instanceof ApplyFirmware) {
                    return mergeFrom((ApplyFirmware) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ApplyFirmware applyFirmware) {
                if (applyFirmware == ApplyFirmware.getDefaultInstance()) {
                    return this;
                }
                if (applyFirmware.hasFirmwareInformation()) {
                    mergeFirmwareInformation(applyFirmware.getFirmwareInformation());
                }
                if (applyFirmware.getRestartRequired()) {
                    setRestartRequired(applyFirmware.getRestartRequired());
                }
                m3919mergeUnknownFields(applyFirmware.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3916mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getFirmwareInformationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.restartRequired_ = codedInputStream.readBool();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public boolean hasFirmwareInformation() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public FirmwareInformation getFirmwareInformation() {
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    FirmwareInformation firmwareInformation = this.firmwareInformation_;
                    return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setFirmwareInformation(FirmwareInformation firmwareInformation) {
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    firmwareInformation.getClass();
                    this.firmwareInformation_ = firmwareInformation;
                } else {
                    singleFieldBuilderV3.setMessage(firmwareInformation);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setFirmwareInformation(FirmwareInformation.Builder builder) {
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.firmwareInformation_ = builder.m3981build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m3981build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeFirmwareInformation(FirmwareInformation firmwareInformation) {
                FirmwareInformation firmwareInformation2;
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (firmwareInformation2 = this.firmwareInformation_) != null && firmwareInformation2 != FirmwareInformation.getDefaultInstance()) {
                        getFirmwareInformationBuilder().mergeFrom(firmwareInformation);
                    } else {
                        this.firmwareInformation_ = firmwareInformation;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(firmwareInformation);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearFirmwareInformation() {
                this.bitField0_ &= -2;
                this.firmwareInformation_ = null;
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.firmwareInformationBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public FirmwareInformation.Builder getFirmwareInformationBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return getFirmwareInformationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (FirmwareInformationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                FirmwareInformation firmwareInformation = this.firmwareInformation_;
                return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
            }

            private SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> getFirmwareInformationFieldBuilder() {
                if (this.firmwareInformationBuilder_ == null) {
                    this.firmwareInformationBuilder_ = new SingleFieldBuilderV3<>(getFirmwareInformation(), getParentForChildren(), isClean());
                    this.firmwareInformation_ = null;
                }
                return this.firmwareInformationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public boolean getRestartRequired() {
                return this.restartRequired_;
            }

            public Builder setRestartRequired(boolean z) {
                this.restartRequired_ = z;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearRestartRequired() {
                this.bitField0_ &= -3;
                this.restartRequired_ = false;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3925setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3919mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static ApplyFirmware getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ApplyFirmware> parser() {
            return PARSER;
        }

        public Parser<ApplyFirmware> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ApplyFirmware mo3883getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class GetFirmwareUpdatePreferences extends GeneratedMessageV3 implements GetFirmwareUpdatePreferencesOrBuilder {
        public static final int FIRMWARE_INFORMATION_FIELD_NUMBER = 1;
        public static final int METADATA_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private FirmwareInformation firmwareInformation_;
        private byte memoizedIsInitialized;
        private ByteString metadata_;
        private static final GetFirmwareUpdatePreferences DEFAULT_INSTANCE = new GetFirmwareUpdatePreferences();
        private static final Parser<GetFirmwareUpdatePreferences> PARSER = new AbstractParser<GetFirmwareUpdatePreferences>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferences.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public GetFirmwareUpdatePreferences m4154parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = GetFirmwareUpdatePreferences.newBuilder();
                try {
                    builderNewBuilder.m4181mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m4160buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m4160buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m4160buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m4160buildPartial());
                }
            }
        };

        private GetFirmwareUpdatePreferences(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.metadata_ = ByteString.EMPTY;
            this.memoizedIsInitialized = (byte) -1;
        }

        private GetFirmwareUpdatePreferences() {
            ByteString byteString = ByteString.EMPTY;
            this.memoizedIsInitialized = (byte) -1;
            this.metadata_ = byteString;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new GetFirmwareUpdatePreferences();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_fieldAccessorTable.ensureFieldAccessorsInitialized(GetFirmwareUpdatePreferences.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        public boolean hasFirmwareInformation() {
            return this.firmwareInformation_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        public FirmwareInformation getFirmwareInformation() {
            FirmwareInformation firmwareInformation = this.firmwareInformation_;
            return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        public FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
            FirmwareInformation firmwareInformation = this.firmwareInformation_;
            return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        public ByteString getMetadata() {
            return this.metadata_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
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
            if (this.firmwareInformation_ != null) {
                codedOutputStream.writeMessage(1, getFirmwareInformation());
            }
            if (!this.metadata_.isEmpty()) {
                codedOutputStream.writeBytes(2, this.metadata_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = this.firmwareInformation_ != null ? CodedOutputStream.computeMessageSize(1, getFirmwareInformation()) : 0;
            if (!this.metadata_.isEmpty()) {
                iComputeMessageSize += CodedOutputStream.computeBytesSize(2, this.metadata_);
            }
            int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GetFirmwareUpdatePreferences)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            GetFirmwareUpdatePreferences getFirmwareUpdatePreferences = (GetFirmwareUpdatePreferences) obj;
            if (hasFirmwareInformation() != getFirmwareUpdatePreferences.hasFirmwareInformation()) {
                return false;
            }
            return (!hasFirmwareInformation() || getFirmwareInformation().equals(getFirmwareUpdatePreferences.getFirmwareInformation())) && getMetadata().equals(getFirmwareUpdatePreferences.getMetadata()) && getUnknownFields().equals(getFirmwareUpdatePreferences.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasFirmwareInformation()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getFirmwareInformation().hashCode();
            }
            int iHashCode2 = (((((iHashCode * 37) + 2) * 53) + getMetadata().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static GetFirmwareUpdatePreferences parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetFirmwareUpdatePreferences) PARSER.parseFrom(byteBuffer);
        }

        public static GetFirmwareUpdatePreferences parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetFirmwareUpdatePreferences) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static GetFirmwareUpdatePreferences parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetFirmwareUpdatePreferences) PARSER.parseFrom(byteString);
        }

        public static GetFirmwareUpdatePreferences parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetFirmwareUpdatePreferences) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static GetFirmwareUpdatePreferences parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetFirmwareUpdatePreferences) PARSER.parseFrom(bArr);
        }

        public static GetFirmwareUpdatePreferences parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetFirmwareUpdatePreferences) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static GetFirmwareUpdatePreferences parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static GetFirmwareUpdatePreferences parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetFirmwareUpdatePreferences parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GetFirmwareUpdatePreferences parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetFirmwareUpdatePreferences parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static GetFirmwareUpdatePreferences parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4151newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4153toBuilder();
        }

        public static Builder newBuilder(GetFirmwareUpdatePreferences getFirmwareUpdatePreferences) {
            return DEFAULT_INSTANCE.m4153toBuilder().mergeFrom(getFirmwareUpdatePreferences);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4153toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4150newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GetFirmwareUpdatePreferencesOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> firmwareInformationBuilder_;
            private FirmwareInformation firmwareInformation_;
            private ByteString metadata_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_fieldAccessorTable.ensureFieldAccessorsInitialized(GetFirmwareUpdatePreferences.class, Builder.class);
            }

            private Builder() {
                this.metadata_ = ByteString.EMPTY;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.metadata_ = ByteString.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4164clear() {
                super.clear();
                this.bitField0_ = 0;
                this.firmwareInformation_ = null;
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.firmwareInformationBuilder_ = null;
                }
                this.metadata_ = ByteString.EMPTY;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareUpdatePreferences mo4148getDefaultInstanceForType() {
                return GetFirmwareUpdatePreferences.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareUpdatePreferences m4158build() throws UninitializedMessageException {
                GetFirmwareUpdatePreferences getFirmwareUpdatePreferencesM4160buildPartial = m4160buildPartial();
                if (getFirmwareUpdatePreferencesM4160buildPartial.isInitialized()) {
                    return getFirmwareUpdatePreferencesM4160buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(getFirmwareUpdatePreferencesM4160buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareUpdatePreferences m4160buildPartial() {
                GetFirmwareUpdatePreferences getFirmwareUpdatePreferences = new GetFirmwareUpdatePreferences(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(getFirmwareUpdatePreferences);
                }
                onBuilt();
                return getFirmwareUpdatePreferences;
            }

            private void buildPartial0(GetFirmwareUpdatePreferences getFirmwareUpdatePreferences) {
                FirmwareInformation firmwareInformationBuild;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        firmwareInformationBuild = this.firmwareInformation_;
                    } else {
                        firmwareInformationBuild = singleFieldBuilderV3.build();
                    }
                    getFirmwareUpdatePreferences.firmwareInformation_ = firmwareInformationBuild;
                }
                if ((i & 2) != 0) {
                    getFirmwareUpdatePreferences.metadata_ = this.metadata_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4175clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4186setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4166clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4169clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4188setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4156addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4180mergeFrom(Message message) {
                if (message instanceof GetFirmwareUpdatePreferences) {
                    return mergeFrom((GetFirmwareUpdatePreferences) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(GetFirmwareUpdatePreferences getFirmwareUpdatePreferences) {
                if (getFirmwareUpdatePreferences == GetFirmwareUpdatePreferences.getDefaultInstance()) {
                    return this;
                }
                if (getFirmwareUpdatePreferences.hasFirmwareInformation()) {
                    mergeFirmwareInformation(getFirmwareUpdatePreferences.getFirmwareInformation());
                }
                if (getFirmwareUpdatePreferences.getMetadata() != ByteString.EMPTY) {
                    setMetadata(getFirmwareUpdatePreferences.getMetadata());
                }
                m4184mergeUnknownFields(getFirmwareUpdatePreferences.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4181mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getFirmwareInformationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    this.metadata_ = codedInputStream.readBytes();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public boolean hasFirmwareInformation() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public FirmwareInformation getFirmwareInformation() {
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    FirmwareInformation firmwareInformation = this.firmwareInformation_;
                    return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setFirmwareInformation(FirmwareInformation firmwareInformation) {
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    firmwareInformation.getClass();
                    this.firmwareInformation_ = firmwareInformation;
                } else {
                    singleFieldBuilderV3.setMessage(firmwareInformation);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setFirmwareInformation(FirmwareInformation.Builder builder) {
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.firmwareInformation_ = builder.m3981build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m3981build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeFirmwareInformation(FirmwareInformation firmwareInformation) {
                FirmwareInformation firmwareInformation2;
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (firmwareInformation2 = this.firmwareInformation_) != null && firmwareInformation2 != FirmwareInformation.getDefaultInstance()) {
                        getFirmwareInformationBuilder().mergeFrom(firmwareInformation);
                    } else {
                        this.firmwareInformation_ = firmwareInformation;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(firmwareInformation);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearFirmwareInformation() {
                this.bitField0_ &= -2;
                this.firmwareInformation_ = null;
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.firmwareInformationBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public FirmwareInformation.Builder getFirmwareInformationBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return getFirmwareInformationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
                SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> singleFieldBuilderV3 = this.firmwareInformationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (FirmwareInformationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                FirmwareInformation firmwareInformation = this.firmwareInformation_;
                return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
            }

            private SingleFieldBuilderV3<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> getFirmwareInformationFieldBuilder() {
                if (this.firmwareInformationBuilder_ == null) {
                    this.firmwareInformationBuilder_ = new SingleFieldBuilderV3<>(getFirmwareInformation(), getParentForChildren(), isClean());
                    this.firmwareInformation_ = null;
                }
                return this.firmwareInformationBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public ByteString getMetadata() {
                return this.metadata_;
            }

            public Builder setMetadata(ByteString byteString) {
                byteString.getClass();
                this.metadata_ = byteString;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearMetadata() {
                this.bitField0_ &= -3;
                this.metadata_ = GetFirmwareUpdatePreferences.getDefaultInstance().getMetadata();
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4190setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4184mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static GetFirmwareUpdatePreferences getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<GetFirmwareUpdatePreferences> parser() {
            return PARSER;
        }

        public Parser<GetFirmwareUpdatePreferences> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetFirmwareUpdatePreferences mo4148getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Version", "Name", "Size", "Signature"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Version", "Name", "Components", "Locale", "VersionName", "DeviceId"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"DesiredComponents"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_descriptor = descriptor5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"DeviceId"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_descriptor = descriptor6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Name"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_descriptor = descriptor7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"Name"});
        Descriptors.Descriptor descriptor8 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_descriptor = descriptor8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"ComponentName", "ComponentOffset", "SegmentSize", "SegmentSignature"});
        Descriptors.Descriptor descriptor9 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(7);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_descriptor = descriptor9;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"FirmwareInformation", "RestartRequired"});
        Descriptors.Descriptor descriptor10 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(8);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_descriptor = descriptor10;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"FirmwareInformation", "Metadata"});
    }
}
