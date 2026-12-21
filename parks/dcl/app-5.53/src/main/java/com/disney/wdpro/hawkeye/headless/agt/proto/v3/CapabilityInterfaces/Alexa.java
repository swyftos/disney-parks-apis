package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass;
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
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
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
public final class Alexa {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u000bAlexa.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\u001a\u000eProperty.proto\u001a\u001cAlexaTemperatureSensor.proto\u001a\fNumber.proto\"\r\n\u000bReportState\"\r\n\u000bStateReport\"É\u0004\n\fChangeReport\u0012h\n\u0006change\u0018\u0001 \u0001(\u000b2X.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ChangeReport.Change\u001aÎ\u0003\n\u0006Change\u0012m\n\u0005cause\u0018\u0001 \u0001(\u000b2^.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ChangeReport.Change.Cause\u0012L\n\nproperties\u0018\u0002 \u0003(\u000b28.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Property\u001a\u0086\u0002\n\u0005Cause\u0012q\n\u0004type\u0018\u0001 \u0001(\u000e2c.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ChangeReport.Change.Cause.Type\"\u0089\u0001\n\u0004Type\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u0013\n\u000fAPP_INTERACTION\u0010\u0001\u0012\u0018\n\u0014PHYSICAL_INTERACTION\u0010\u0002\u0012\u0011\n\rPERIODIC_POLL\u0010\u0003\u0012\u0010\n\fRULE_TRIGGER\u0010\u0004\u0012\u0015\n\u0011VOICE_INTERACTION\u0010\u0005\"\n\n\bResponse\"6\n\u0010DeferredResponse\u0012\"\n\u001aestimatedDeferralInSeconds\u0018\u0001 \u0001(\r\"Î\u0005\n\rErrorResponse\u0012e\n\u0004type\u0018\u0001 \u0001(\u000e2W.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ErrorResponse.Type\u0012\u000f\n\u0007message\u0018\u0002 \u0001(\t\u0012\u0018\n\u0010additionalFields\u0018\u0003 \u0001(\f\"ª\u0004\n\u0004Type\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u0018\n\u0014ALREADY_IN_OPERATION\u0010\u0001\u0012\u0016\n\u0012BRIDGE_UNREACHABLE\u0010\u0002\u0012\u0011\n\rENDPOINT_BUSY\u0010\u0003\u0012\u0016\n\u0012ENDPOINT_LOW_POWER\u0010\u0004\u0012\u0018\n\u0014ENDPOINT_UNREACHABLE\u0010\u0005\u0012$\n EXPIRED_AUTHORIZATION_CREDENTIAL\u0010\u0006\u0012\u0018\n\u0014FIRMWARE_OUT_OF_DATE\u0010\u0007\u0012\u0018\n\u0014HARDWARE_MALFUNCTION\u0010\b\u0012\u0012\n\u000eINTERNAL_ERROR\u0010\t\u0012$\n INVALID_AUTHORIZATION_CREDENTIAL\u0010\n\u0012\u0015\n\u0011INVALID_DIRECTIVE\u0010\u000b\u0012\u0011\n\rINVALID_VALUE\u0010\f\u0012\u0014\n\u0010NO_SUCH_ENDPOINT\u0010\r\u0012\u0012\n\u000eNOT_CALIBRATED\u0010\u000e\u0012!\n\u001dNOT_SUPPORTED_IN_CURRENT_MODE\u0010\u000f\u0012\u0014\n\u0010NOT_IN_OPERATION\u0010\u0010\u0012\u001d\n\u0019POWER_LEVEL_NOT_SUPPORTED\u0010\u0011\u0012\u0017\n\u0013RATE_LIMIT_EXCEEDED\u0010\u0012\u0012\"\n\u001eTEMPERATURE_VALUE_OUT_OF_RANGE\u0010\u0013\u0012\u0016\n\u0012VALUE_OUT_OF_RANGE\u0010\u0014\"\u0085\u0002\n\u0011CurrentDeviceMode\u0012\u0087\u0001\n\u0011currentDeviceMode\u0018\u0001 \u0001(\u000e2l.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.CurrentDeviceMode.CurrentDeviceModeEnum\"f\n\u0015CurrentDeviceModeEnum\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\t\n\u0005COLOR\u0010\u0001\u0012\n\n\u0006ASLEEP\u0010\u0002\u0012\u0013\n\u000fNOT_PROVISIONED\u0010\u0003\u0012\t\n\u0005OTHER\u0010\u0004\"¨\u0001\n\nValidRange\u0012L\n\fminimumValue\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012L\n\fmaximumValue\u0018\u0002 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\"ç\u0001\n\u0015ValidTemperatureRange\u0012f\n\fminimumValue\u0018\u0001 \u0001(\u000b2P.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Temperature\u0012f\n\fmaximumValue\u0018\u0002 \u0001(\u000b2P.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Temperatureb\u0006proto3"}, new Descriptors.FileDescriptor[]{PropertyOuterClass.getDescriptor(), AlexaTemperatureSensor.getDescriptor(), NumberOuterClass.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_fieldAccessorTable;

    public interface ChangeReportOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        ChangeReport.Change getChange();

        ChangeReport.ChangeOrBuilder getChangeOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo5930getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo5930getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasChange();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface CurrentDeviceModeOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        CurrentDeviceMode.CurrentDeviceModeEnum getCurrentDeviceMode();

        int getCurrentDeviceModeValue();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo6063getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo6063getDefaultInstanceForType();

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

    public interface DeferredResponseOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo6108getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo6108getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        int getEstimatedDeferralInSeconds();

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

    public interface ErrorResponseOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        ByteString getAdditionalFields();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo6152getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo6152getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        String getMessage();

        ByteString getMessageBytes();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        ErrorResponse.Type getType();

        int getTypeValue();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface ReportStateOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo6197getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo6197getDefaultInstanceForType();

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

    public interface ResponseOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo6241getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo6241getDefaultInstanceForType();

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

    public interface StateReportOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo6285getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo6285getDefaultInstanceForType();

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

    public interface ValidRangeOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo6329getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo6329getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        NumberOuterClass.Number getMaximumValue();

        NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder();

        NumberOuterClass.Number getMinimumValue();

        NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        boolean hasMaximumValue();

        boolean hasMinimumValue();

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface ValidTemperatureRangeOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo6373getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo6373getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        AlexaTemperatureSensor.Temperature getMaximumValue();

        AlexaTemperatureSensor.TemperatureOrBuilder getMaximumValueOrBuilder();

        AlexaTemperatureSensor.Temperature getMinimumValue();

        AlexaTemperatureSensor.TemperatureOrBuilder getMinimumValueOrBuilder();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        boolean hasMaximumValue();

        boolean hasMinimumValue();

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private Alexa() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class ReportState extends GeneratedMessageV3 implements ReportStateOrBuilder {
        private static final ReportState DEFAULT_INSTANCE = new ReportState();
        private static final Parser<ReportState> PARSER = new AbstractParser<ReportState>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportState.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ReportState m6203parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = ReportState.newBuilder();
                try {
                    builderNewBuilder.m6230mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m6209buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m6209buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m6209buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m6209buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        private ReportState(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ReportState() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ReportState();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_fieldAccessorTable.ensureFieldAccessorsInitialized(ReportState.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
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
            if (obj instanceof ReportState) {
                return getUnknownFields().equals(((ReportState) obj).getUnknownFields());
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

        public static ReportState parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ReportState) PARSER.parseFrom(byteBuffer);
        }

        public static ReportState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ReportState) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ReportState parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ReportState) PARSER.parseFrom(byteString);
        }

        public static ReportState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ReportState) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ReportState parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ReportState) PARSER.parseFrom(bArr);
        }

        public static ReportState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ReportState) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ReportState parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ReportState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ReportState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ReportState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ReportState parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ReportState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6200newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6202toBuilder();
        }

        public static Builder newBuilder(ReportState reportState) {
            return DEFAULT_INSTANCE.m6202toBuilder().mergeFrom(reportState);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6202toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6199newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ReportStateOrBuilder {
            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_fieldAccessorTable.ensureFieldAccessorsInitialized(ReportState.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6213clear() {
                super.clear();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ReportState mo6197getDefaultInstanceForType() {
                return ReportState.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ReportState m6207build() throws UninitializedMessageException {
                ReportState reportStateM6209buildPartial = m6209buildPartial();
                if (reportStateM6209buildPartial.isInitialized()) {
                    return reportStateM6209buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(reportStateM6209buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ReportState m6209buildPartial() {
                ReportState reportState = new ReportState(this);
                onBuilt();
                return reportState;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6224clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6235setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6215clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6218clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6237setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6205addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6229mergeFrom(Message message) {
                if (message instanceof ReportState) {
                    return mergeFrom((ReportState) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ReportState reportState) {
                if (reportState == ReportState.getDefaultInstance()) {
                    return this;
                }
                m6233mergeUnknownFields(reportState.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6230mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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
            public final Builder m6239setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6233mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static ReportState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ReportState> parser() {
            return PARSER;
        }

        public Parser<ReportState> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ReportState mo6197getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class StateReport extends GeneratedMessageV3 implements StateReportOrBuilder {
        private static final StateReport DEFAULT_INSTANCE = new StateReport();
        private static final Parser<StateReport> PARSER = new AbstractParser<StateReport>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReport.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public StateReport m6291parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = StateReport.newBuilder();
                try {
                    builderNewBuilder.m6318mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m6297buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m6297buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m6297buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m6297buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        private StateReport(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private StateReport() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new StateReport();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_fieldAccessorTable.ensureFieldAccessorsInitialized(StateReport.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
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
            if (obj instanceof StateReport) {
                return getUnknownFields().equals(((StateReport) obj).getUnknownFields());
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

        public static StateReport parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (StateReport) PARSER.parseFrom(byteBuffer);
        }

        public static StateReport parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StateReport) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static StateReport parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (StateReport) PARSER.parseFrom(byteString);
        }

        public static StateReport parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StateReport) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static StateReport parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (StateReport) PARSER.parseFrom(bArr);
        }

        public static StateReport parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StateReport) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static StateReport parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static StateReport parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StateReport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static StateReport parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StateReport parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static StateReport parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6288newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6290toBuilder();
        }

        public static Builder newBuilder(StateReport stateReport) {
            return DEFAULT_INSTANCE.m6290toBuilder().mergeFrom(stateReport);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6290toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6287newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements StateReportOrBuilder {
            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_fieldAccessorTable.ensureFieldAccessorsInitialized(StateReport.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6301clear() {
                super.clear();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateReport mo6285getDefaultInstanceForType() {
                return StateReport.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateReport m6295build() throws UninitializedMessageException {
                StateReport stateReportM6297buildPartial = m6297buildPartial();
                if (stateReportM6297buildPartial.isInitialized()) {
                    return stateReportM6297buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(stateReportM6297buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateReport m6297buildPartial() {
                StateReport stateReport = new StateReport(this);
                onBuilt();
                return stateReport;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6312clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6323setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6303clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6306clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6325setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6293addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6317mergeFrom(Message message) {
                if (message instanceof StateReport) {
                    return mergeFrom((StateReport) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(StateReport stateReport) {
                if (stateReport == StateReport.getDefaultInstance()) {
                    return this;
                }
                m6321mergeUnknownFields(stateReport.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6318mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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
            public final Builder m6327setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6321mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static StateReport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<StateReport> parser() {
            return PARSER;
        }

        public Parser<StateReport> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public StateReport mo6285getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class ChangeReport extends GeneratedMessageV3 implements ChangeReportOrBuilder {
        public static final int CHANGE_FIELD_NUMBER = 1;
        private static final ChangeReport DEFAULT_INSTANCE = new ChangeReport();
        private static final Parser<ChangeReport> PARSER = new AbstractParser<ChangeReport>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ChangeReport m5936parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = ChangeReport.newBuilder();
                try {
                    builderNewBuilder.m5963mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m5942buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m5942buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m5942buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m5942buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private Change change_;
        private byte memoizedIsInitialized;

        public interface ChangeOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            Change.Cause getCause();

            Change.CauseOrBuilder getCauseOrBuilder();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ Message mo5974getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ MessageLite mo5974getDefaultInstanceForType();

            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            PropertyOuterClass.Property getProperties(int i);

            int getPropertiesCount();

            List<PropertyOuterClass.Property> getPropertiesList();

            PropertyOuterClass.PropertyOrBuilder getPropertiesOrBuilder(int i);

            List<? extends PropertyOuterClass.PropertyOrBuilder> getPropertiesOrBuilderList();

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ UnknownFieldSet getUnknownFields();

            boolean hasCause();

            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ boolean isInitialized();
        }

        private ChangeReport(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ChangeReport() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ChangeReport();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_fieldAccessorTable.ensureFieldAccessorsInitialized(ChangeReport.class, Builder.class);
        }

        public static final class Change extends GeneratedMessageV3 implements ChangeOrBuilder {
            public static final int CAUSE_FIELD_NUMBER = 1;
            private static final Change DEFAULT_INSTANCE = new Change();
            private static final Parser<Change> PARSER = new AbstractParser<Change>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.1
                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
                /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
                public Change m5980parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = Change.newBuilder();
                    try {
                        builderNewBuilder.m6007mergeFrom(codedInputStream, extensionRegistryLite);
                        return builderNewBuilder.m5986buildPartial();
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m5986buildPartial());
                    } catch (UninitializedMessageException e2) {
                        throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m5986buildPartial());
                    } catch (InvalidProtocolBufferException e3) {
                        throw e3.setUnfinishedMessage(builderNewBuilder.m5986buildPartial());
                    }
                }
            };
            public static final int PROPERTIES_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private Cause cause_;
            private byte memoizedIsInitialized;
            private List<PropertyOuterClass.Property> properties_;

            public interface CauseOrBuilder extends MessageOrBuilder {
                /* synthetic */ List findInitializationErrors();

                /* synthetic */ Map getAllFields();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* synthetic */ Message mo6018getDefaultInstanceForType();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* synthetic */ MessageLite mo6018getDefaultInstanceForType();

                /* synthetic */ Descriptors.Descriptor getDescriptorForType();

                /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

                /* synthetic */ String getInitializationErrorString();

                /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

                /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

                /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

                Cause.Type getType();

                int getTypeValue();

                /* synthetic */ UnknownFieldSet getUnknownFields();

                /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

                /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

                /* synthetic */ boolean isInitialized();
            }

            private Change(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            private Change() {
                this.memoizedIsInitialized = (byte) -1;
                this.properties_ = Collections.EMPTY_LIST;
            }

            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new Change();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return ((GeneratedMessageV3) this).unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_fieldAccessorTable.ensureFieldAccessorsInitialized(Change.class, Builder.class);
            }

            public static final class Cause extends GeneratedMessageV3 implements CauseOrBuilder {
                private static final Cause DEFAULT_INSTANCE = new Cause();
                private static final Parser<Cause> PARSER = new AbstractParser<Cause>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.Cause.1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
                    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
                    public Cause m6024parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        Builder builderNewBuilder = Cause.newBuilder();
                        try {
                            builderNewBuilder.m6051mergeFrom(codedInputStream, extensionRegistryLite);
                            return builderNewBuilder.m6030buildPartial();
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m6030buildPartial());
                        } catch (UninitializedMessageException e2) {
                            throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m6030buildPartial());
                        } catch (InvalidProtocolBufferException e3) {
                            throw e3.setUnfinishedMessage(builderNewBuilder.m6030buildPartial());
                        }
                    }
                };
                public static final int TYPE_FIELD_NUMBER = 1;
                private static final long serialVersionUID = 0;
                private byte memoizedIsInitialized;
                private int type_;

                private Cause(GeneratedMessageV3.Builder<?> builder) {
                    super(builder);
                    this.type_ = 0;
                    this.memoizedIsInitialized = (byte) -1;
                }

                private Cause() {
                    this.memoizedIsInitialized = (byte) -1;
                    this.type_ = 0;
                }

                protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                    return new Cause();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                public final UnknownFieldSet getUnknownFields() {
                    return ((GeneratedMessageV3) this).unknownFields;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_descriptor;
                }

                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_fieldAccessorTable.ensureFieldAccessorsInitialized(Cause.class, Builder.class);
                }

                public enum Type implements Internal.EnumLite {
                    INVALID_ENUM_VALUE(0),
                    APP_INTERACTION(1),
                    PHYSICAL_INTERACTION(2),
                    PERIODIC_POLL(3),
                    RULE_TRIGGER(4),
                    VOICE_INTERACTION(5),
                    UNRECOGNIZED(-1);

                    public static final int APP_INTERACTION_VALUE = 1;
                    public static final int INVALID_ENUM_VALUE_VALUE = 0;
                    public static final int PERIODIC_POLL_VALUE = 3;
                    public static final int PHYSICAL_INTERACTION_VALUE = 2;
                    public static final int RULE_TRIGGER_VALUE = 4;
                    public static final int VOICE_INTERACTION_VALUE = 5;
                    private final int value;
                    private static final Internal.EnumLiteMap<Type> internalValueMap = new Internal.EnumLiteMap<Type>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.Cause.Type.1
                        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
                        public Type m6061findValueByNumber(int i) {
                            return Type.forNumber(i);
                        }
                    };
                    private static final Type[] VALUES = values();

                    public final int getNumber() {
                        if (this == UNRECOGNIZED) {
                            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                        }
                        return this.value;
                    }

                    @Deprecated
                    public static Type valueOf(int i) {
                        return forNumber(i);
                    }

                    public static Type forNumber(int i) {
                        if (i == 0) {
                            return INVALID_ENUM_VALUE;
                        }
                        if (i == 1) {
                            return APP_INTERACTION;
                        }
                        if (i == 2) {
                            return PHYSICAL_INTERACTION;
                        }
                        if (i == 3) {
                            return PERIODIC_POLL;
                        }
                        if (i == 4) {
                            return RULE_TRIGGER;
                        }
                        if (i != 5) {
                            return null;
                        }
                        return VOICE_INTERACTION;
                    }

                    public static Internal.EnumLiteMap<Type> internalGetValueMap() {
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
                        return (Descriptors.EnumDescriptor) Cause.getDescriptor().getEnumTypes().get(0);
                    }

                    public static Type valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                        if (enumValueDescriptor.getType() != getDescriptor()) {
                            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                        }
                        if (enumValueDescriptor.getIndex() == -1) {
                            return UNRECOGNIZED;
                        }
                        return VALUES[enumValueDescriptor.getIndex()];
                    }

                    Type(int i) {
                        this.value = i;
                    }
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                public int getTypeValue() {
                    return this.type_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                public Type getType() {
                    Type typeForNumber = Type.forNumber(this.type_);
                    return typeForNumber == null ? Type.UNRECOGNIZED : typeForNumber;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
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
                    if (this.type_ != Type.INVALID_ENUM_VALUE.getNumber()) {
                        codedOutputStream.writeEnum(1, this.type_);
                    }
                    getUnknownFields().writeTo(codedOutputStream);
                }

                public int getSerializedSize() {
                    int i = ((AbstractMessage) this).memoizedSize;
                    if (i != -1) {
                        return i;
                    }
                    int iComputeEnumSize = (this.type_ != Type.INVALID_ENUM_VALUE.getNumber() ? CodedOutputStream.computeEnumSize(1, this.type_) : 0) + getUnknownFields().getSerializedSize();
                    ((AbstractMessage) this).memoizedSize = iComputeEnumSize;
                    return iComputeEnumSize;
                }

                public boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof Cause)) {
                        return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
                    }
                    Cause cause = (Cause) obj;
                    return this.type_ == cause.type_ && getUnknownFields().equals(cause.getUnknownFields());
                }

                public int hashCode() {
                    int i = ((AbstractMessageLite) this).memoizedHashCode;
                    if (i != 0) {
                        return i;
                    }
                    int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.type_) * 29) + getUnknownFields().hashCode();
                    ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
                    return iHashCode;
                }

                public static Cause parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return (Cause) PARSER.parseFrom(byteBuffer);
                }

                public static Cause parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Cause) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
                }

                public static Cause parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return (Cause) PARSER.parseFrom(byteString);
                }

                public static Cause parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Cause) PARSER.parseFrom(byteString, extensionRegistryLite);
                }

                public static Cause parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return (Cause) PARSER.parseFrom(bArr);
                }

                public static Cause parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Cause) PARSER.parseFrom(bArr, extensionRegistryLite);
                }

                public static Cause parseFrom(InputStream inputStream) throws IOException {
                    return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
                }

                public static Cause parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
                }

                public static Cause parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
                }

                public static Cause parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
                }

                public static Cause parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
                }

                public static Cause parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
                }

                /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m6021newBuilderForType() {
                    return newBuilder();
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.m6023toBuilder();
                }

                public static Builder newBuilder(Cause cause) {
                    return DEFAULT_INSTANCE.m6023toBuilder().mergeFrom(cause);
                }

                /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m6023toBuilder() {
                    return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
                public Builder m6020newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                    return new Builder(builderParent);
                }

                public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CauseOrBuilder {
                    private int bitField0_;
                    private int type_;

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                    public final boolean isInitialized() {
                        return true;
                    }

                    public static final Descriptors.Descriptor getDescriptor() {
                        return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_descriptor;
                    }

                    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                        return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_fieldAccessorTable.ensureFieldAccessorsInitialized(Cause.class, Builder.class);
                    }

                    private Builder() {
                        this.type_ = 0;
                    }

                    private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                        super(builderParent);
                        this.type_ = 0;
                    }

                    /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m6034clear() {
                        super.clear();
                        this.bitField0_ = 0;
                        this.type_ = 0;
                        return this;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                    public Descriptors.Descriptor getDescriptorForType() {
                        return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_descriptor;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                    /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Cause mo6018getDefaultInstanceForType() {
                        return Cause.getDefaultInstance();
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                    /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Cause m6028build() throws UninitializedMessageException {
                        Cause causeM6030buildPartial = m6030buildPartial();
                        if (causeM6030buildPartial.isInitialized()) {
                            return causeM6030buildPartial;
                        }
                        throw AbstractMessage.Builder.newUninitializedMessageException(causeM6030buildPartial);
                    }

                    /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Cause m6030buildPartial() {
                        Cause cause = new Cause(this);
                        if (this.bitField0_ != 0) {
                            buildPartial0(cause);
                        }
                        onBuilt();
                        return cause;
                    }

                    private void buildPartial0(Cause cause) {
                        if ((this.bitField0_ & 1) != 0) {
                            cause.type_ = this.type_;
                        }
                    }

                    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m6045clone() {
                        return (Builder) super.clone();
                    }

                    /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m6056setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                        return (Builder) super.setField(fieldDescriptor, obj);
                    }

                    /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m6036clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                        return (Builder) super.clearField(fieldDescriptor);
                    }

                    /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m6039clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                        return (Builder) super.clearOneof(oneofDescriptor);
                    }

                    /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m6058setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                        return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
                    }

                    /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m6026addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                        return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m6050mergeFrom(Message message) {
                        if (message instanceof Cause) {
                            return mergeFrom((Cause) message);
                        }
                        super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                        return this;
                    }

                    public Builder mergeFrom(Cause cause) {
                        if (cause == Cause.getDefaultInstance()) {
                            return this;
                        }
                        if (cause.type_ != 0) {
                            setTypeValue(cause.getTypeValue());
                        }
                        m6054mergeUnknownFields(cause.getUnknownFields());
                        onChanged();
                        return this;
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m6051mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        extensionRegistryLite.getClass();
                        boolean z = false;
                        while (!z) {
                            try {
                                try {
                                    int tag = codedInputStream.readTag();
                                    if (tag != 0) {
                                        if (tag == 8) {
                                            this.type_ = codedInputStream.readEnum();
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

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                    public int getTypeValue() {
                        return this.type_;
                    }

                    public Builder setTypeValue(int i) {
                        this.type_ = i;
                        this.bitField0_ |= 1;
                        onChanged();
                        return this;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                    public Type getType() {
                        Type typeForNumber = Type.forNumber(this.type_);
                        return typeForNumber == null ? Type.UNRECOGNIZED : typeForNumber;
                    }

                    public Builder setType(Type type) {
                        type.getClass();
                        this.bitField0_ |= 1;
                        this.type_ = type.getNumber();
                        onChanged();
                        return this;
                    }

                    public Builder clearType() {
                        this.bitField0_ &= -2;
                        this.type_ = 0;
                        onChanged();
                        return this;
                    }

                    /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m6060setUnknownFields(UnknownFieldSet unknownFieldSet) {
                        return (Builder) super.setUnknownFields(unknownFieldSet);
                    }

                    /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m6054mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                        return (Builder) super.mergeUnknownFields(unknownFieldSet);
                    }
                }

                public static Cause getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static Parser<Cause> parser() {
                    return PARSER;
                }

                public Parser<Cause> getParserForType() {
                    return PARSER;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
                public Cause mo6018getDefaultInstanceForType() {
                    return DEFAULT_INSTANCE;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public boolean hasCause() {
                return this.cause_ != null;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public Cause getCause() {
                Cause cause = this.cause_;
                return cause == null ? Cause.getDefaultInstance() : cause;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public CauseOrBuilder getCauseOrBuilder() {
                Cause cause = this.cause_;
                return cause == null ? Cause.getDefaultInstance() : cause;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public List<PropertyOuterClass.Property> getPropertiesList() {
                return this.properties_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public List<? extends PropertyOuterClass.PropertyOrBuilder> getPropertiesOrBuilderList() {
                return this.properties_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public int getPropertiesCount() {
                return this.properties_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public PropertyOuterClass.Property getProperties(int i) {
                return this.properties_.get(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public PropertyOuterClass.PropertyOrBuilder getPropertiesOrBuilder(int i) {
                return this.properties_.get(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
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
                if (this.cause_ != null) {
                    codedOutputStream.writeMessage(1, getCause());
                }
                for (int i = 0; i < this.properties_.size(); i++) {
                    codedOutputStream.writeMessage(2, this.properties_.get(i));
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            public int getSerializedSize() {
                int i = ((AbstractMessage) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeMessageSize = this.cause_ != null ? CodedOutputStream.computeMessageSize(1, getCause()) : 0;
                for (int i2 = 0; i2 < this.properties_.size(); i2++) {
                    iComputeMessageSize += CodedOutputStream.computeMessageSize(2, this.properties_.get(i2));
                }
                int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
                ((AbstractMessage) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Change)) {
                    return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
                }
                Change change = (Change) obj;
                if (hasCause() != change.hasCause()) {
                    return false;
                }
                return (!hasCause() || getCause().equals(change.getCause())) && getPropertiesList().equals(change.getPropertiesList()) && getUnknownFields().equals(change.getUnknownFields());
            }

            public int hashCode() {
                int i = ((AbstractMessageLite) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (hasCause()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getCause().hashCode();
                }
                if (getPropertiesCount() > 0) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getPropertiesList().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            public static Change parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Change) PARSER.parseFrom(byteBuffer);
            }

            public static Change parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Change) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static Change parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Change) PARSER.parseFrom(byteString);
            }

            public static Change parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Change) PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static Change parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Change) PARSER.parseFrom(bArr);
            }

            public static Change parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Change) PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Change parseFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static Change parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static Change parseDelimitedFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static Change parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static Change parseFrom(CodedInputStream codedInputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static Change parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5977newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m5979toBuilder();
            }

            public static Builder newBuilder(Change change) {
                return DEFAULT_INSTANCE.m5979toBuilder().mergeFrom(change);
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5979toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
            public Builder m5976newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent);
            }

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ChangeOrBuilder {
                private int bitField0_;
                private SingleFieldBuilderV3<Cause, Cause.Builder, CauseOrBuilder> causeBuilder_;
                private Cause cause_;
                private RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> propertiesBuilder_;
                private List<PropertyOuterClass.Property> properties_;

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_descriptor;
                }

                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_fieldAccessorTable.ensureFieldAccessorsInitialized(Change.class, Builder.class);
                }

                private Builder() {
                    this.properties_ = Collections.EMPTY_LIST;
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.properties_ = Collections.EMPTY_LIST;
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5990clear() {
                    super.clear();
                    this.bitField0_ = 0;
                    this.cause_ = null;
                    SingleFieldBuilderV3<Cause, Cause.Builder, CauseOrBuilder> singleFieldBuilderV3 = this.causeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.dispose();
                        this.causeBuilder_ = null;
                    }
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        this.properties_ = Collections.EMPTY_LIST;
                    } else {
                        this.properties_ = null;
                        repeatedFieldBuilderV3.clear();
                    }
                    this.bitField0_ &= -3;
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Change mo5974getDefaultInstanceForType() {
                    return Change.getDefaultInstance();
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Change m5984build() throws UninitializedMessageException {
                    Change changeM5986buildPartial = m5986buildPartial();
                    if (changeM5986buildPartial.isInitialized()) {
                        return changeM5986buildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException(changeM5986buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Change m5986buildPartial() {
                    Change change = new Change(this);
                    buildPartialRepeatedFields(change);
                    if (this.bitField0_ != 0) {
                        buildPartial0(change);
                    }
                    onBuilt();
                    return change;
                }

                private void buildPartialRepeatedFields(Change change) {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 != null) {
                        change.properties_ = repeatedFieldBuilderV3.build();
                        return;
                    }
                    if ((this.bitField0_ & 2) != 0) {
                        this.properties_ = Collections.unmodifiableList(this.properties_);
                        this.bitField0_ &= -3;
                    }
                    change.properties_ = this.properties_;
                }

                private void buildPartial0(Change change) {
                    Cause causeBuild;
                    if ((this.bitField0_ & 1) != 0) {
                        SingleFieldBuilderV3<Cause, Cause.Builder, CauseOrBuilder> singleFieldBuilderV3 = this.causeBuilder_;
                        if (singleFieldBuilderV3 == null) {
                            causeBuild = this.cause_;
                        } else {
                            causeBuild = singleFieldBuilderV3.build();
                        }
                        change.cause_ = causeBuild;
                    }
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m6001clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m6012setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5992clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5995clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.clearOneof(oneofDescriptor);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m6014setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                    return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5982addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m6006mergeFrom(Message message) {
                    if (message instanceof Change) {
                        return mergeFrom((Change) message);
                    }
                    super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(Change change) {
                    if (change == Change.getDefaultInstance()) {
                        return this;
                    }
                    if (change.hasCause()) {
                        mergeCause(change.getCause());
                    }
                    if (this.propertiesBuilder_ == null) {
                        if (!change.properties_.isEmpty()) {
                            if (this.properties_.isEmpty()) {
                                this.properties_ = change.properties_;
                                this.bitField0_ &= -3;
                            } else {
                                ensurePropertiesIsMutable();
                                this.properties_.addAll(change.properties_);
                            }
                            onChanged();
                        }
                    } else if (!change.properties_.isEmpty()) {
                        if (!this.propertiesBuilder_.isEmpty()) {
                            this.propertiesBuilder_.addAllMessages(change.properties_);
                        } else {
                            this.propertiesBuilder_.dispose();
                            this.propertiesBuilder_ = null;
                            this.properties_ = change.properties_;
                            this.bitField0_ &= -3;
                            this.propertiesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getPropertiesFieldBuilder() : null;
                        }
                    }
                    m6010mergeUnknownFields(change.getUnknownFields());
                    onChanged();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m6007mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    extensionRegistryLite.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        codedInputStream.readMessage(getCauseFieldBuilder().getBuilder(), extensionRegistryLite);
                                        this.bitField0_ |= 1;
                                    } else if (tag == 18) {
                                        PropertyOuterClass.Property message = codedInputStream.readMessage(PropertyOuterClass.Property.parser(), extensionRegistryLite);
                                        RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                                        if (repeatedFieldBuilderV3 == null) {
                                            ensurePropertiesIsMutable();
                                            this.properties_.add(message);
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public boolean hasCause() {
                    return (this.bitField0_ & 1) != 0;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public Cause getCause() {
                    SingleFieldBuilderV3<Cause, Cause.Builder, CauseOrBuilder> singleFieldBuilderV3 = this.causeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        Cause cause = this.cause_;
                        return cause == null ? Cause.getDefaultInstance() : cause;
                    }
                    return singleFieldBuilderV3.getMessage();
                }

                public Builder setCause(Cause cause) {
                    SingleFieldBuilderV3<Cause, Cause.Builder, CauseOrBuilder> singleFieldBuilderV3 = this.causeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        cause.getClass();
                        this.cause_ = cause;
                    } else {
                        singleFieldBuilderV3.setMessage(cause);
                    }
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder setCause(Cause.Builder builder) {
                    SingleFieldBuilderV3<Cause, Cause.Builder, CauseOrBuilder> singleFieldBuilderV3 = this.causeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.cause_ = builder.m6028build();
                    } else {
                        singleFieldBuilderV3.setMessage(builder.m6028build());
                    }
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder mergeCause(Cause cause) {
                    Cause cause2;
                    SingleFieldBuilderV3<Cause, Cause.Builder, CauseOrBuilder> singleFieldBuilderV3 = this.causeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if ((this.bitField0_ & 1) != 0 && (cause2 = this.cause_) != null && cause2 != Cause.getDefaultInstance()) {
                            getCauseBuilder().mergeFrom(cause);
                        } else {
                            this.cause_ = cause;
                        }
                    } else {
                        singleFieldBuilderV3.mergeFrom(cause);
                    }
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder clearCause() {
                    this.bitField0_ &= -2;
                    this.cause_ = null;
                    SingleFieldBuilderV3<Cause, Cause.Builder, CauseOrBuilder> singleFieldBuilderV3 = this.causeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.dispose();
                        this.causeBuilder_ = null;
                    }
                    onChanged();
                    return this;
                }

                public Cause.Builder getCauseBuilder() {
                    this.bitField0_ |= 1;
                    onChanged();
                    return getCauseFieldBuilder().getBuilder();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public CauseOrBuilder getCauseOrBuilder() {
                    SingleFieldBuilderV3<Cause, Cause.Builder, CauseOrBuilder> singleFieldBuilderV3 = this.causeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (CauseOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    Cause cause = this.cause_;
                    return cause == null ? Cause.getDefaultInstance() : cause;
                }

                private SingleFieldBuilderV3<Cause, Cause.Builder, CauseOrBuilder> getCauseFieldBuilder() {
                    if (this.causeBuilder_ == null) {
                        this.causeBuilder_ = new SingleFieldBuilderV3<>(getCause(), getParentForChildren(), isClean());
                        this.cause_ = null;
                    }
                    return this.causeBuilder_;
                }

                private void ensurePropertiesIsMutable() {
                    if ((this.bitField0_ & 2) == 0) {
                        this.properties_ = new ArrayList(this.properties_);
                        this.bitField0_ |= 2;
                    }
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public List<PropertyOuterClass.Property> getPropertiesList() {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        return Collections.unmodifiableList(this.properties_);
                    }
                    return repeatedFieldBuilderV3.getMessageList();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public int getPropertiesCount() {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        return this.properties_.size();
                    }
                    return repeatedFieldBuilderV3.getCount();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public PropertyOuterClass.Property getProperties(int i) {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        return this.properties_.get(i);
                    }
                    return repeatedFieldBuilderV3.getMessage(i);
                }

                public Builder setProperties(int i, PropertyOuterClass.Property property) {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        property.getClass();
                        ensurePropertiesIsMutable();
                        this.properties_.set(i, property);
                        onChanged();
                        return this;
                    }
                    repeatedFieldBuilderV3.setMessage(i, property);
                    return this;
                }

                public Builder setProperties(int i, PropertyOuterClass.Property.Builder builder) {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        ensurePropertiesIsMutable();
                        this.properties_.set(i, builder.m9191build());
                        onChanged();
                        return this;
                    }
                    repeatedFieldBuilderV3.setMessage(i, builder.m9191build());
                    return this;
                }

                public Builder addProperties(PropertyOuterClass.Property property) {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        property.getClass();
                        ensurePropertiesIsMutable();
                        this.properties_.add(property);
                        onChanged();
                        return this;
                    }
                    repeatedFieldBuilderV3.addMessage(property);
                    return this;
                }

                public Builder addProperties(int i, PropertyOuterClass.Property property) {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        property.getClass();
                        ensurePropertiesIsMutable();
                        this.properties_.add(i, property);
                        onChanged();
                        return this;
                    }
                    repeatedFieldBuilderV3.addMessage(i, property);
                    return this;
                }

                public Builder addProperties(PropertyOuterClass.Property.Builder builder) {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        ensurePropertiesIsMutable();
                        this.properties_.add(builder.m9191build());
                        onChanged();
                        return this;
                    }
                    repeatedFieldBuilderV3.addMessage(builder.m9191build());
                    return this;
                }

                public Builder addProperties(int i, PropertyOuterClass.Property.Builder builder) {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        ensurePropertiesIsMutable();
                        this.properties_.add(i, builder.m9191build());
                        onChanged();
                        return this;
                    }
                    repeatedFieldBuilderV3.addMessage(i, builder.m9191build());
                    return this;
                }

                public Builder addAllProperties(Iterable<? extends PropertyOuterClass.Property> iterable) {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        ensurePropertiesIsMutable();
                        AbstractMessageLite.Builder.addAll(iterable, this.properties_);
                        onChanged();
                        return this;
                    }
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                    return this;
                }

                public Builder clearProperties() {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        this.properties_ = Collections.EMPTY_LIST;
                        this.bitField0_ &= -3;
                        onChanged();
                        return this;
                    }
                    repeatedFieldBuilderV3.clear();
                    return this;
                }

                public Builder removeProperties(int i) {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        ensurePropertiesIsMutable();
                        this.properties_.remove(i);
                        onChanged();
                        return this;
                    }
                    repeatedFieldBuilderV3.remove(i);
                    return this;
                }

                public PropertyOuterClass.Property.Builder getPropertiesBuilder(int i) {
                    return getPropertiesFieldBuilder().getBuilder(i);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public PropertyOuterClass.PropertyOrBuilder getPropertiesOrBuilder(int i) {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 == null) {
                        return this.properties_.get(i);
                    }
                    return (PropertyOuterClass.PropertyOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public List<? extends PropertyOuterClass.PropertyOrBuilder> getPropertiesOrBuilderList() {
                    RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> repeatedFieldBuilderV3 = this.propertiesBuilder_;
                    if (repeatedFieldBuilderV3 != null) {
                        return repeatedFieldBuilderV3.getMessageOrBuilderList();
                    }
                    return Collections.unmodifiableList(this.properties_);
                }

                public PropertyOuterClass.Property.Builder addPropertiesBuilder() {
                    return getPropertiesFieldBuilder().addBuilder(PropertyOuterClass.Property.getDefaultInstance());
                }

                public PropertyOuterClass.Property.Builder addPropertiesBuilder(int i) {
                    return getPropertiesFieldBuilder().addBuilder(i, PropertyOuterClass.Property.getDefaultInstance());
                }

                public List<PropertyOuterClass.Property.Builder> getPropertiesBuilderList() {
                    return getPropertiesFieldBuilder().getBuilderList();
                }

                private RepeatedFieldBuilderV3<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> getPropertiesFieldBuilder() {
                    if (this.propertiesBuilder_ == null) {
                        this.propertiesBuilder_ = new RepeatedFieldBuilderV3<>(this.properties_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                        this.properties_ = null;
                    }
                    return this.propertiesBuilder_;
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m6016setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m6010mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mergeUnknownFields(unknownFieldSet);
                }
            }

            public static Change getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<Change> parser() {
                return PARSER;
            }

            public Parser<Change> getParserForType() {
                return PARSER;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public Change mo5974getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
        public boolean hasChange() {
            return this.change_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
        public Change getChange() {
            Change change = this.change_;
            return change == null ? Change.getDefaultInstance() : change;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
        public ChangeOrBuilder getChangeOrBuilder() {
            Change change = this.change_;
            return change == null ? Change.getDefaultInstance() : change;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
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
            if (this.change_ != null) {
                codedOutputStream.writeMessage(1, getChange());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = (this.change_ != null ? CodedOutputStream.computeMessageSize(1, getChange()) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeMessageSize;
            return iComputeMessageSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ChangeReport)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ChangeReport changeReport = (ChangeReport) obj;
            if (hasChange() != changeReport.hasChange()) {
                return false;
            }
            return (!hasChange() || getChange().equals(changeReport.getChange())) && getUnknownFields().equals(changeReport.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasChange()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getChange().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static ChangeReport parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ChangeReport) PARSER.parseFrom(byteBuffer);
        }

        public static ChangeReport parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ChangeReport) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ChangeReport parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ChangeReport) PARSER.parseFrom(byteString);
        }

        public static ChangeReport parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ChangeReport) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ChangeReport parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ChangeReport) PARSER.parseFrom(bArr);
        }

        public static ChangeReport parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ChangeReport) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ChangeReport parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ChangeReport parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ChangeReport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ChangeReport parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ChangeReport parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ChangeReport parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5933newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5935toBuilder();
        }

        public static Builder newBuilder(ChangeReport changeReport) {
            return DEFAULT_INSTANCE.m5935toBuilder().mergeFrom(changeReport);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5935toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m5932newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ChangeReportOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<Change, Change.Builder, ChangeOrBuilder> changeBuilder_;
            private Change change_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_fieldAccessorTable.ensureFieldAccessorsInitialized(ChangeReport.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5946clear() {
                super.clear();
                this.bitField0_ = 0;
                this.change_ = null;
                SingleFieldBuilderV3<Change, Change.Builder, ChangeOrBuilder> singleFieldBuilderV3 = this.changeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.changeBuilder_ = null;
                }
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ChangeReport mo5930getDefaultInstanceForType() {
                return ChangeReport.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ChangeReport m5940build() throws UninitializedMessageException {
                ChangeReport changeReportM5942buildPartial = m5942buildPartial();
                if (changeReportM5942buildPartial.isInitialized()) {
                    return changeReportM5942buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(changeReportM5942buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ChangeReport m5942buildPartial() {
                ChangeReport changeReport = new ChangeReport(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(changeReport);
                }
                onBuilt();
                return changeReport;
            }

            private void buildPartial0(ChangeReport changeReport) {
                Change changeBuild;
                if ((this.bitField0_ & 1) != 0) {
                    SingleFieldBuilderV3<Change, Change.Builder, ChangeOrBuilder> singleFieldBuilderV3 = this.changeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        changeBuild = this.change_;
                    } else {
                        changeBuild = singleFieldBuilderV3.build();
                    }
                    changeReport.change_ = changeBuild;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5957clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5968setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5948clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5951clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5970setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5938addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5962mergeFrom(Message message) {
                if (message instanceof ChangeReport) {
                    return mergeFrom((ChangeReport) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ChangeReport changeReport) {
                if (changeReport == ChangeReport.getDefaultInstance()) {
                    return this;
                }
                if (changeReport.hasChange()) {
                    mergeChange(changeReport.getChange());
                }
                m5966mergeUnknownFields(changeReport.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5963mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getChangeFieldBuilder().getBuilder(), extensionRegistryLite);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            public boolean hasChange() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            public Change getChange() {
                SingleFieldBuilderV3<Change, Change.Builder, ChangeOrBuilder> singleFieldBuilderV3 = this.changeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Change change = this.change_;
                    return change == null ? Change.getDefaultInstance() : change;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setChange(Change change) {
                SingleFieldBuilderV3<Change, Change.Builder, ChangeOrBuilder> singleFieldBuilderV3 = this.changeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    change.getClass();
                    this.change_ = change;
                } else {
                    singleFieldBuilderV3.setMessage(change);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setChange(Change.Builder builder) {
                SingleFieldBuilderV3<Change, Change.Builder, ChangeOrBuilder> singleFieldBuilderV3 = this.changeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.change_ = builder.m5984build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m5984build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeChange(Change change) {
                Change change2;
                SingleFieldBuilderV3<Change, Change.Builder, ChangeOrBuilder> singleFieldBuilderV3 = this.changeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (change2 = this.change_) != null && change2 != Change.getDefaultInstance()) {
                        getChangeBuilder().mergeFrom(change);
                    } else {
                        this.change_ = change;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(change);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearChange() {
                this.bitField0_ &= -2;
                this.change_ = null;
                SingleFieldBuilderV3<Change, Change.Builder, ChangeOrBuilder> singleFieldBuilderV3 = this.changeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.changeBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public Change.Builder getChangeBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return getChangeFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            public ChangeOrBuilder getChangeOrBuilder() {
                SingleFieldBuilderV3<Change, Change.Builder, ChangeOrBuilder> singleFieldBuilderV3 = this.changeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (ChangeOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Change change = this.change_;
                return change == null ? Change.getDefaultInstance() : change;
            }

            private SingleFieldBuilderV3<Change, Change.Builder, ChangeOrBuilder> getChangeFieldBuilder() {
                if (this.changeBuilder_ == null) {
                    this.changeBuilder_ = new SingleFieldBuilderV3<>(getChange(), getParentForChildren(), isClean());
                    this.change_ = null;
                }
                return this.changeBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5972setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5966mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static ChangeReport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ChangeReport> parser() {
            return PARSER;
        }

        public Parser<ChangeReport> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ChangeReport mo5930getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class Response extends GeneratedMessageV3 implements ResponseOrBuilder {
        private static final Response DEFAULT_INSTANCE = new Response();
        private static final Parser<Response> PARSER = new AbstractParser<Response>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.Response.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public Response m6247parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Response.newBuilder();
                try {
                    builderNewBuilder.m6274mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m6253buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m6253buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m6253buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m6253buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        private Response(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private Response() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Response();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_fieldAccessorTable.ensureFieldAccessorsInitialized(Response.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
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
            if (obj instanceof Response) {
                return getUnknownFields().equals(((Response) obj).getUnknownFields());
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

        public static Response parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Response) PARSER.parseFrom(byteBuffer);
        }

        public static Response parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Response) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Response parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Response) PARSER.parseFrom(byteString);
        }

        public static Response parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Response) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Response parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Response) PARSER.parseFrom(bArr);
        }

        public static Response parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Response) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Response parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Response parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Response parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Response parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Response parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Response parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6244newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6246toBuilder();
        }

        public static Builder newBuilder(Response response) {
            return DEFAULT_INSTANCE.m6246toBuilder().mergeFrom(response);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6246toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6243newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ResponseOrBuilder {
            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_fieldAccessorTable.ensureFieldAccessorsInitialized(Response.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6257clear() {
                super.clear();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Response mo6241getDefaultInstanceForType() {
                return Response.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Response m6251build() throws UninitializedMessageException {
                Response responseM6253buildPartial = m6253buildPartial();
                if (responseM6253buildPartial.isInitialized()) {
                    return responseM6253buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(responseM6253buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Response m6253buildPartial() {
                Response response = new Response(this);
                onBuilt();
                return response;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6268clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6279setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6259clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6262clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6281setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6249addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6273mergeFrom(Message message) {
                if (message instanceof Response) {
                    return mergeFrom((Response) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Response response) {
                if (response == Response.getDefaultInstance()) {
                    return this;
                }
                m6277mergeUnknownFields(response.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6274mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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
            public final Builder m6283setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6277mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static Response getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Response> parser() {
            return PARSER;
        }

        public Parser<Response> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Response mo6241getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class DeferredResponse extends GeneratedMessageV3 implements DeferredResponseOrBuilder {
        public static final int ESTIMATEDDEFERRALINSECONDS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int estimatedDeferralInSeconds_;
        private byte memoizedIsInitialized;
        private static final DeferredResponse DEFAULT_INSTANCE = new DeferredResponse();
        private static final Parser<DeferredResponse> PARSER = new AbstractParser<DeferredResponse>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponse.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeferredResponse m6114parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = DeferredResponse.newBuilder();
                try {
                    builderNewBuilder.m6141mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m6120buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m6120buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m6120buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m6120buildPartial());
                }
            }
        };

        private DeferredResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.estimatedDeferralInSeconds_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeferredResponse() {
            this.estimatedDeferralInSeconds_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeferredResponse();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DeferredResponse.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
        public int getEstimatedDeferralInSeconds() {
            return this.estimatedDeferralInSeconds_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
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
            int i = this.estimatedDeferralInSeconds_;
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
            int i2 = this.estimatedDeferralInSeconds_;
            int iComputeUInt32Size = (i2 != 0 ? CodedOutputStream.computeUInt32Size(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeUInt32Size;
            return iComputeUInt32Size;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeferredResponse)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeferredResponse deferredResponse = (DeferredResponse) obj;
            return getEstimatedDeferralInSeconds() == deferredResponse.getEstimatedDeferralInSeconds() && getUnknownFields().equals(deferredResponse.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getEstimatedDeferralInSeconds()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static DeferredResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeferredResponse) PARSER.parseFrom(byteBuffer);
        }

        public static DeferredResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeferredResponse) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeferredResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeferredResponse) PARSER.parseFrom(byteString);
        }

        public static DeferredResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeferredResponse) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeferredResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeferredResponse) PARSER.parseFrom(bArr);
        }

        public static DeferredResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeferredResponse) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeferredResponse parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeferredResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeferredResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeferredResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeferredResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeferredResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6111newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6113toBuilder();
        }

        public static Builder newBuilder(DeferredResponse deferredResponse) {
            return DEFAULT_INSTANCE.m6113toBuilder().mergeFrom(deferredResponse);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6113toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6110newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeferredResponseOrBuilder {
            private int bitField0_;
            private int estimatedDeferralInSeconds_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DeferredResponse.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6124clear() {
                super.clear();
                this.bitField0_ = 0;
                this.estimatedDeferralInSeconds_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeferredResponse mo6108getDefaultInstanceForType() {
                return DeferredResponse.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeferredResponse m6118build() throws UninitializedMessageException {
                DeferredResponse deferredResponseM6120buildPartial = m6120buildPartial();
                if (deferredResponseM6120buildPartial.isInitialized()) {
                    return deferredResponseM6120buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(deferredResponseM6120buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeferredResponse m6120buildPartial() {
                DeferredResponse deferredResponse = new DeferredResponse(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(deferredResponse);
                }
                onBuilt();
                return deferredResponse;
            }

            private void buildPartial0(DeferredResponse deferredResponse) {
                if ((this.bitField0_ & 1) != 0) {
                    deferredResponse.estimatedDeferralInSeconds_ = this.estimatedDeferralInSeconds_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6135clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6146setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6126clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6129clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6148setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6116addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6140mergeFrom(Message message) {
                if (message instanceof DeferredResponse) {
                    return mergeFrom((DeferredResponse) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeferredResponse deferredResponse) {
                if (deferredResponse == DeferredResponse.getDefaultInstance()) {
                    return this;
                }
                if (deferredResponse.getEstimatedDeferralInSeconds() != 0) {
                    setEstimatedDeferralInSeconds(deferredResponse.getEstimatedDeferralInSeconds());
                }
                m6144mergeUnknownFields(deferredResponse.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6141mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.estimatedDeferralInSeconds_ = codedInputStream.readUInt32();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
            public int getEstimatedDeferralInSeconds() {
                return this.estimatedDeferralInSeconds_;
            }

            public Builder setEstimatedDeferralInSeconds(int i) {
                this.estimatedDeferralInSeconds_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearEstimatedDeferralInSeconds() {
                this.bitField0_ &= -2;
                this.estimatedDeferralInSeconds_ = 0;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6150setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6144mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static DeferredResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeferredResponse> parser() {
            return PARSER;
        }

        public Parser<DeferredResponse> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeferredResponse mo6108getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class ErrorResponse extends GeneratedMessageV3 implements ErrorResponseOrBuilder {
        public static final int ADDITIONALFIELDS_FIELD_NUMBER = 3;
        public static final int MESSAGE_FIELD_NUMBER = 2;
        public static final int TYPE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private ByteString additionalFields_;
        private byte memoizedIsInitialized;
        private volatile Object message_;
        private int type_;
        private static final ErrorResponse DEFAULT_INSTANCE = new ErrorResponse();
        private static final Parser<ErrorResponse> PARSER = new AbstractParser<ErrorResponse>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponse.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ErrorResponse m6158parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = ErrorResponse.newBuilder();
                try {
                    builderNewBuilder.m6185mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m6164buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m6164buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m6164buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m6164buildPartial());
                }
            }
        };

        private ErrorResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.type_ = 0;
            this.message_ = "";
            this.additionalFields_ = ByteString.EMPTY;
            this.memoizedIsInitialized = (byte) -1;
        }

        private ErrorResponse() {
            this.type_ = 0;
            this.message_ = "";
            ByteString byteString = ByteString.EMPTY;
            this.additionalFields_ = byteString;
            this.memoizedIsInitialized = (byte) -1;
            this.type_ = 0;
            this.message_ = "";
            this.additionalFields_ = byteString;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ErrorResponse();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(ErrorResponse.class, Builder.class);
        }

        public enum Type implements Internal.EnumLite {
            INVALID_ENUM_VALUE(0),
            ALREADY_IN_OPERATION(1),
            BRIDGE_UNREACHABLE(2),
            ENDPOINT_BUSY(3),
            ENDPOINT_LOW_POWER(4),
            ENDPOINT_UNREACHABLE(5),
            EXPIRED_AUTHORIZATION_CREDENTIAL(6),
            FIRMWARE_OUT_OF_DATE(7),
            HARDWARE_MALFUNCTION(8),
            INTERNAL_ERROR(9),
            INVALID_AUTHORIZATION_CREDENTIAL(10),
            INVALID_DIRECTIVE(11),
            INVALID_VALUE(12),
            NO_SUCH_ENDPOINT(13),
            NOT_CALIBRATED(14),
            NOT_SUPPORTED_IN_CURRENT_MODE(15),
            NOT_IN_OPERATION(16),
            POWER_LEVEL_NOT_SUPPORTED(17),
            RATE_LIMIT_EXCEEDED(18),
            TEMPERATURE_VALUE_OUT_OF_RANGE(19),
            VALUE_OUT_OF_RANGE(20),
            UNRECOGNIZED(-1);

            public static final int ALREADY_IN_OPERATION_VALUE = 1;
            public static final int BRIDGE_UNREACHABLE_VALUE = 2;
            public static final int ENDPOINT_BUSY_VALUE = 3;
            public static final int ENDPOINT_LOW_POWER_VALUE = 4;
            public static final int ENDPOINT_UNREACHABLE_VALUE = 5;
            public static final int EXPIRED_AUTHORIZATION_CREDENTIAL_VALUE = 6;
            public static final int FIRMWARE_OUT_OF_DATE_VALUE = 7;
            public static final int HARDWARE_MALFUNCTION_VALUE = 8;
            public static final int INTERNAL_ERROR_VALUE = 9;
            public static final int INVALID_AUTHORIZATION_CREDENTIAL_VALUE = 10;
            public static final int INVALID_DIRECTIVE_VALUE = 11;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int INVALID_VALUE_VALUE = 12;
            public static final int NOT_CALIBRATED_VALUE = 14;
            public static final int NOT_IN_OPERATION_VALUE = 16;
            public static final int NOT_SUPPORTED_IN_CURRENT_MODE_VALUE = 15;
            public static final int NO_SUCH_ENDPOINT_VALUE = 13;
            public static final int POWER_LEVEL_NOT_SUPPORTED_VALUE = 17;
            public static final int RATE_LIMIT_EXCEEDED_VALUE = 18;
            public static final int TEMPERATURE_VALUE_OUT_OF_RANGE_VALUE = 19;
            public static final int VALUE_OUT_OF_RANGE_VALUE = 20;
            private final int value;
            private static final Internal.EnumLiteMap<Type> internalValueMap = new Internal.EnumLiteMap<Type>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponse.Type.1
                /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
                public Type m6195findValueByNumber(int i) {
                    return Type.forNumber(i);
                }
            };
            private static final Type[] VALUES = values();

            public final int getNumber() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                return this.value;
            }

            @Deprecated
            public static Type valueOf(int i) {
                return forNumber(i);
            }

            public static Type forNumber(int i) {
                switch (i) {
                    case 0:
                        return INVALID_ENUM_VALUE;
                    case 1:
                        return ALREADY_IN_OPERATION;
                    case 2:
                        return BRIDGE_UNREACHABLE;
                    case 3:
                        return ENDPOINT_BUSY;
                    case 4:
                        return ENDPOINT_LOW_POWER;
                    case 5:
                        return ENDPOINT_UNREACHABLE;
                    case 6:
                        return EXPIRED_AUTHORIZATION_CREDENTIAL;
                    case 7:
                        return FIRMWARE_OUT_OF_DATE;
                    case 8:
                        return HARDWARE_MALFUNCTION;
                    case 9:
                        return INTERNAL_ERROR;
                    case 10:
                        return INVALID_AUTHORIZATION_CREDENTIAL;
                    case 11:
                        return INVALID_DIRECTIVE;
                    case 12:
                        return INVALID_VALUE;
                    case 13:
                        return NO_SUCH_ENDPOINT;
                    case 14:
                        return NOT_CALIBRATED;
                    case 15:
                        return NOT_SUPPORTED_IN_CURRENT_MODE;
                    case 16:
                        return NOT_IN_OPERATION;
                    case 17:
                        return POWER_LEVEL_NOT_SUPPORTED;
                    case 18:
                        return RATE_LIMIT_EXCEEDED;
                    case TEMPERATURE_VALUE_OUT_OF_RANGE_VALUE:
                        return TEMPERATURE_VALUE_OUT_OF_RANGE;
                    case 20:
                        return VALUE_OUT_OF_RANGE;
                    default:
                        return null;
                }
            }

            public static Internal.EnumLiteMap<Type> internalGetValueMap() {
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
                return (Descriptors.EnumDescriptor) ErrorResponse.getDescriptor().getEnumTypes().get(0);
            }

            public static Type valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                if (enumValueDescriptor.getType() != getDescriptor()) {
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }

            Type(int i) {
                this.value = i;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public Type getType() {
            Type typeForNumber = Type.forNumber(this.type_);
            return typeForNumber == null ? Type.UNRECOGNIZED : typeForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public String getMessage() {
            Object obj = this.message_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.message_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public ByteString getMessageBytes() {
            Object obj = this.message_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.message_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public ByteString getAdditionalFields() {
            return this.additionalFields_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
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
            if (this.type_ != Type.INVALID_ENUM_VALUE.getNumber()) {
                codedOutputStream.writeEnum(1, this.type_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.message_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.message_);
            }
            if (!this.additionalFields_.isEmpty()) {
                codedOutputStream.writeBytes(3, this.additionalFields_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = this.type_ != Type.INVALID_ENUM_VALUE.getNumber() ? CodedOutputStream.computeEnumSize(1, this.type_) : 0;
            if (!GeneratedMessageV3.isStringEmpty(this.message_)) {
                iComputeEnumSize += GeneratedMessageV3.computeStringSize(2, this.message_);
            }
            if (!this.additionalFields_.isEmpty()) {
                iComputeEnumSize += CodedOutputStream.computeBytesSize(3, this.additionalFields_);
            }
            int serializedSize = iComputeEnumSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ErrorResponse)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ErrorResponse errorResponse = (ErrorResponse) obj;
            return this.type_ == errorResponse.type_ && getMessage().equals(errorResponse.getMessage()) && getAdditionalFields().equals(errorResponse.getAdditionalFields()) && getUnknownFields().equals(errorResponse.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.type_) * 37) + 2) * 53) + getMessage().hashCode()) * 37) + 3) * 53) + getAdditionalFields().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static ErrorResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ErrorResponse) PARSER.parseFrom(byteBuffer);
        }

        public static ErrorResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ErrorResponse) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ErrorResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ErrorResponse) PARSER.parseFrom(byteString);
        }

        public static ErrorResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ErrorResponse) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ErrorResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ErrorResponse) PARSER.parseFrom(bArr);
        }

        public static ErrorResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ErrorResponse) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ErrorResponse parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ErrorResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ErrorResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ErrorResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ErrorResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ErrorResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6155newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6157toBuilder();
        }

        public static Builder newBuilder(ErrorResponse errorResponse) {
            return DEFAULT_INSTANCE.m6157toBuilder().mergeFrom(errorResponse);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6157toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6154newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ErrorResponseOrBuilder {
            private ByteString additionalFields_;
            private int bitField0_;
            private Object message_;
            private int type_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(ErrorResponse.class, Builder.class);
            }

            private Builder() {
                this.type_ = 0;
                this.message_ = "";
                this.additionalFields_ = ByteString.EMPTY;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.type_ = 0;
                this.message_ = "";
                this.additionalFields_ = ByteString.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6168clear() {
                super.clear();
                this.bitField0_ = 0;
                this.type_ = 0;
                this.message_ = "";
                this.additionalFields_ = ByteString.EMPTY;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ErrorResponse mo6152getDefaultInstanceForType() {
                return ErrorResponse.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ErrorResponse m6162build() throws UninitializedMessageException {
                ErrorResponse errorResponseM6164buildPartial = m6164buildPartial();
                if (errorResponseM6164buildPartial.isInitialized()) {
                    return errorResponseM6164buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(errorResponseM6164buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ErrorResponse m6164buildPartial() {
                ErrorResponse errorResponse = new ErrorResponse(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(errorResponse);
                }
                onBuilt();
                return errorResponse;
            }

            private void buildPartial0(ErrorResponse errorResponse) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    errorResponse.type_ = this.type_;
                }
                if ((i & 2) != 0) {
                    errorResponse.message_ = this.message_;
                }
                if ((i & 4) != 0) {
                    errorResponse.additionalFields_ = this.additionalFields_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6179clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6190setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6170clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6173clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6192setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6160addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6184mergeFrom(Message message) {
                if (message instanceof ErrorResponse) {
                    return mergeFrom((ErrorResponse) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ErrorResponse errorResponse) {
                if (errorResponse == ErrorResponse.getDefaultInstance()) {
                    return this;
                }
                if (errorResponse.type_ != 0) {
                    setTypeValue(errorResponse.getTypeValue());
                }
                if (!errorResponse.getMessage().isEmpty()) {
                    this.message_ = errorResponse.message_;
                    this.bitField0_ |= 2;
                    onChanged();
                }
                if (errorResponse.getAdditionalFields() != ByteString.EMPTY) {
                    setAdditionalFields(errorResponse.getAdditionalFields());
                }
                m6188mergeUnknownFields(errorResponse.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6185mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.type_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    this.message_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    this.additionalFields_ = codedInputStream.readBytes();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public int getTypeValue() {
                return this.type_;
            }

            public Builder setTypeValue(int i) {
                this.type_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public Type getType() {
                Type typeForNumber = Type.forNumber(this.type_);
                return typeForNumber == null ? Type.UNRECOGNIZED : typeForNumber;
            }

            public Builder setType(Type type) {
                type.getClass();
                this.bitField0_ |= 1;
                this.type_ = type.getNumber();
                onChanged();
                return this;
            }

            public Builder clearType() {
                this.bitField0_ &= -2;
                this.type_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public String getMessage() {
                Object obj = this.message_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.message_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public ByteString getMessageBytes() {
                Object obj = this.message_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.message_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setMessage(String str) {
                str.getClass();
                this.message_ = str;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearMessage() {
                this.message_ = ErrorResponse.getDefaultInstance().getMessage();
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            public Builder setMessageBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.message_ = byteString;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public ByteString getAdditionalFields() {
                return this.additionalFields_;
            }

            public Builder setAdditionalFields(ByteString byteString) {
                byteString.getClass();
                this.additionalFields_ = byteString;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearAdditionalFields() {
                this.bitField0_ &= -5;
                this.additionalFields_ = ErrorResponse.getDefaultInstance().getAdditionalFields();
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6194setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6188mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static ErrorResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ErrorResponse> parser() {
            return PARSER;
        }

        public Parser<ErrorResponse> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ErrorResponse mo6152getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class CurrentDeviceMode extends GeneratedMessageV3 implements CurrentDeviceModeOrBuilder {
        public static final int CURRENTDEVICEMODE_FIELD_NUMBER = 1;
        private static final CurrentDeviceMode DEFAULT_INSTANCE = new CurrentDeviceMode();
        private static final Parser<CurrentDeviceMode> PARSER = new AbstractParser<CurrentDeviceMode>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceMode.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public CurrentDeviceMode m6069parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = CurrentDeviceMode.newBuilder();
                try {
                    builderNewBuilder.m6096mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m6075buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m6075buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m6075buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m6075buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private int currentDeviceMode_;
        private byte memoizedIsInitialized;

        private CurrentDeviceMode(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.currentDeviceMode_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private CurrentDeviceMode() {
            this.memoizedIsInitialized = (byte) -1;
            this.currentDeviceMode_ = 0;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new CurrentDeviceMode();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_fieldAccessorTable.ensureFieldAccessorsInitialized(CurrentDeviceMode.class, Builder.class);
        }

        public enum CurrentDeviceModeEnum implements Internal.EnumLite {
            INVALID_ENUM_VALUE(0),
            COLOR(1),
            ASLEEP(2),
            NOT_PROVISIONED(3),
            OTHER(4),
            UNRECOGNIZED(-1);

            public static final int ASLEEP_VALUE = 2;
            public static final int COLOR_VALUE = 1;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int NOT_PROVISIONED_VALUE = 3;
            public static final int OTHER_VALUE = 4;
            private final int value;
            private static final Internal.EnumLiteMap<CurrentDeviceModeEnum> internalValueMap = new Internal.EnumLiteMap<CurrentDeviceModeEnum>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceMode.CurrentDeviceModeEnum.1
                /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
                public CurrentDeviceModeEnum m6106findValueByNumber(int i) {
                    return CurrentDeviceModeEnum.forNumber(i);
                }
            };
            private static final CurrentDeviceModeEnum[] VALUES = values();

            public final int getNumber() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                return this.value;
            }

            @Deprecated
            public static CurrentDeviceModeEnum valueOf(int i) {
                return forNumber(i);
            }

            public static CurrentDeviceModeEnum forNumber(int i) {
                if (i == 0) {
                    return INVALID_ENUM_VALUE;
                }
                if (i == 1) {
                    return COLOR;
                }
                if (i == 2) {
                    return ASLEEP;
                }
                if (i == 3) {
                    return NOT_PROVISIONED;
                }
                if (i != 4) {
                    return null;
                }
                return OTHER;
            }

            public static Internal.EnumLiteMap<CurrentDeviceModeEnum> internalGetValueMap() {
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
                return (Descriptors.EnumDescriptor) CurrentDeviceMode.getDescriptor().getEnumTypes().get(0);
            }

            public static CurrentDeviceModeEnum valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                if (enumValueDescriptor.getType() != getDescriptor()) {
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }

            CurrentDeviceModeEnum(int i) {
                this.value = i;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
        public int getCurrentDeviceModeValue() {
            return this.currentDeviceMode_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
        public CurrentDeviceModeEnum getCurrentDeviceMode() {
            CurrentDeviceModeEnum currentDeviceModeEnumForNumber = CurrentDeviceModeEnum.forNumber(this.currentDeviceMode_);
            return currentDeviceModeEnumForNumber == null ? CurrentDeviceModeEnum.UNRECOGNIZED : currentDeviceModeEnumForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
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
            if (this.currentDeviceMode_ != CurrentDeviceModeEnum.INVALID_ENUM_VALUE.getNumber()) {
                codedOutputStream.writeEnum(1, this.currentDeviceMode_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = (this.currentDeviceMode_ != CurrentDeviceModeEnum.INVALID_ENUM_VALUE.getNumber() ? CodedOutputStream.computeEnumSize(1, this.currentDeviceMode_) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeEnumSize;
            return iComputeEnumSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CurrentDeviceMode)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            CurrentDeviceMode currentDeviceMode = (CurrentDeviceMode) obj;
            return this.currentDeviceMode_ == currentDeviceMode.currentDeviceMode_ && getUnknownFields().equals(currentDeviceMode.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.currentDeviceMode_) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static CurrentDeviceMode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CurrentDeviceMode) PARSER.parseFrom(byteBuffer);
        }

        public static CurrentDeviceMode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CurrentDeviceMode) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static CurrentDeviceMode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CurrentDeviceMode) PARSER.parseFrom(byteString);
        }

        public static CurrentDeviceMode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CurrentDeviceMode) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static CurrentDeviceMode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CurrentDeviceMode) PARSER.parseFrom(bArr);
        }

        public static CurrentDeviceMode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CurrentDeviceMode) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static CurrentDeviceMode parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CurrentDeviceMode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CurrentDeviceMode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CurrentDeviceMode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CurrentDeviceMode parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CurrentDeviceMode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6066newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6068toBuilder();
        }

        public static Builder newBuilder(CurrentDeviceMode currentDeviceMode) {
            return DEFAULT_INSTANCE.m6068toBuilder().mergeFrom(currentDeviceMode);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6068toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6065newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CurrentDeviceModeOrBuilder {
            private int bitField0_;
            private int currentDeviceMode_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_fieldAccessorTable.ensureFieldAccessorsInitialized(CurrentDeviceMode.class, Builder.class);
            }

            private Builder() {
                this.currentDeviceMode_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.currentDeviceMode_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6079clear() {
                super.clear();
                this.bitField0_ = 0;
                this.currentDeviceMode_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CurrentDeviceMode mo6063getDefaultInstanceForType() {
                return CurrentDeviceMode.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CurrentDeviceMode m6073build() throws UninitializedMessageException {
                CurrentDeviceMode currentDeviceModeM6075buildPartial = m6075buildPartial();
                if (currentDeviceModeM6075buildPartial.isInitialized()) {
                    return currentDeviceModeM6075buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(currentDeviceModeM6075buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CurrentDeviceMode m6075buildPartial() {
                CurrentDeviceMode currentDeviceMode = new CurrentDeviceMode(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(currentDeviceMode);
                }
                onBuilt();
                return currentDeviceMode;
            }

            private void buildPartial0(CurrentDeviceMode currentDeviceMode) {
                if ((this.bitField0_ & 1) != 0) {
                    currentDeviceMode.currentDeviceMode_ = this.currentDeviceMode_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6090clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6101setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6081clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6084clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6103setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6071addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6095mergeFrom(Message message) {
                if (message instanceof CurrentDeviceMode) {
                    return mergeFrom((CurrentDeviceMode) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(CurrentDeviceMode currentDeviceMode) {
                if (currentDeviceMode == CurrentDeviceMode.getDefaultInstance()) {
                    return this;
                }
                if (currentDeviceMode.currentDeviceMode_ != 0) {
                    setCurrentDeviceModeValue(currentDeviceMode.getCurrentDeviceModeValue());
                }
                m6099mergeUnknownFields(currentDeviceMode.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6096mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.currentDeviceMode_ = codedInputStream.readEnum();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
            public int getCurrentDeviceModeValue() {
                return this.currentDeviceMode_;
            }

            public Builder setCurrentDeviceModeValue(int i) {
                this.currentDeviceMode_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
            public CurrentDeviceModeEnum getCurrentDeviceMode() {
                CurrentDeviceModeEnum currentDeviceModeEnumForNumber = CurrentDeviceModeEnum.forNumber(this.currentDeviceMode_);
                return currentDeviceModeEnumForNumber == null ? CurrentDeviceModeEnum.UNRECOGNIZED : currentDeviceModeEnumForNumber;
            }

            public Builder setCurrentDeviceMode(CurrentDeviceModeEnum currentDeviceModeEnum) {
                currentDeviceModeEnum.getClass();
                this.bitField0_ |= 1;
                this.currentDeviceMode_ = currentDeviceModeEnum.getNumber();
                onChanged();
                return this;
            }

            public Builder clearCurrentDeviceMode() {
                this.bitField0_ &= -2;
                this.currentDeviceMode_ = 0;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6105setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6099mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static CurrentDeviceMode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CurrentDeviceMode> parser() {
            return PARSER;
        }

        public Parser<CurrentDeviceMode> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public CurrentDeviceMode mo6063getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class ValidRange extends GeneratedMessageV3 implements ValidRangeOrBuilder {
        public static final int MAXIMUMVALUE_FIELD_NUMBER = 2;
        public static final int MINIMUMVALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private NumberOuterClass.Number maximumValue_;
        private byte memoizedIsInitialized;
        private NumberOuterClass.Number minimumValue_;
        private static final ValidRange DEFAULT_INSTANCE = new ValidRange();
        private static final Parser<ValidRange> PARSER = new AbstractParser<ValidRange>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRange.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ValidRange m6335parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = ValidRange.newBuilder();
                try {
                    builderNewBuilder.m6362mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m6341buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m6341buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m6341buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m6341buildPartial());
                }
            }
        };

        private ValidRange(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ValidRange() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ValidRange();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_fieldAccessorTable.ensureFieldAccessorsInitialized(ValidRange.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public boolean hasMinimumValue() {
            return this.minimumValue_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public NumberOuterClass.Number getMinimumValue() {
            NumberOuterClass.Number number = this.minimumValue_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder() {
            NumberOuterClass.Number number = this.minimumValue_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public boolean hasMaximumValue() {
            return this.maximumValue_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public NumberOuterClass.Number getMaximumValue() {
            NumberOuterClass.Number number = this.maximumValue_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder() {
            NumberOuterClass.Number number = this.maximumValue_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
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
            if (this.minimumValue_ != null) {
                codedOutputStream.writeMessage(1, getMinimumValue());
            }
            if (this.maximumValue_ != null) {
                codedOutputStream.writeMessage(2, getMaximumValue());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = this.minimumValue_ != null ? CodedOutputStream.computeMessageSize(1, getMinimumValue()) : 0;
            if (this.maximumValue_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getMaximumValue());
            }
            int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ValidRange)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ValidRange validRange = (ValidRange) obj;
            if (hasMinimumValue() != validRange.hasMinimumValue()) {
                return false;
            }
            if ((!hasMinimumValue() || getMinimumValue().equals(validRange.getMinimumValue())) && hasMaximumValue() == validRange.hasMaximumValue()) {
                return (!hasMaximumValue() || getMaximumValue().equals(validRange.getMaximumValue())) && getUnknownFields().equals(validRange.getUnknownFields());
            }
            return false;
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasMinimumValue()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getMinimumValue().hashCode();
            }
            if (hasMaximumValue()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getMaximumValue().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static ValidRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ValidRange) PARSER.parseFrom(byteBuffer);
        }

        public static ValidRange parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ValidRange) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ValidRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ValidRange) PARSER.parseFrom(byteString);
        }

        public static ValidRange parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ValidRange) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ValidRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ValidRange) PARSER.parseFrom(bArr);
        }

        public static ValidRange parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ValidRange) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ValidRange parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ValidRange parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ValidRange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ValidRange parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ValidRange parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ValidRange parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6332newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6334toBuilder();
        }

        public static Builder newBuilder(ValidRange validRange) {
            return DEFAULT_INSTANCE.m6334toBuilder().mergeFrom(validRange);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6334toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6331newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ValidRangeOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> maximumValueBuilder_;
            private NumberOuterClass.Number maximumValue_;
            private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> minimumValueBuilder_;
            private NumberOuterClass.Number minimumValue_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_fieldAccessorTable.ensureFieldAccessorsInitialized(ValidRange.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6345clear() {
                super.clear();
                this.bitField0_ = 0;
                this.minimumValue_ = null;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.minimumValueBuilder_ = null;
                }
                this.maximumValue_ = null;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV4 = this.maximumValueBuilder_;
                if (singleFieldBuilderV4 != null) {
                    singleFieldBuilderV4.dispose();
                    this.maximumValueBuilder_ = null;
                }
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidRange mo6329getDefaultInstanceForType() {
                return ValidRange.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidRange m6339build() throws UninitializedMessageException {
                ValidRange validRangeM6341buildPartial = m6341buildPartial();
                if (validRangeM6341buildPartial.isInitialized()) {
                    return validRangeM6341buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(validRangeM6341buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidRange m6341buildPartial() {
                ValidRange validRange = new ValidRange(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(validRange);
                }
                onBuilt();
                return validRange;
            }

            private void buildPartial0(ValidRange validRange) {
                NumberOuterClass.Number numberBuild;
                NumberOuterClass.Number numberBuild2;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        numberBuild2 = this.minimumValue_;
                    } else {
                        numberBuild2 = singleFieldBuilderV3.build();
                    }
                    validRange.minimumValue_ = numberBuild2;
                }
                if ((i & 2) != 0) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV4 = this.maximumValueBuilder_;
                    if (singleFieldBuilderV4 == null) {
                        numberBuild = this.maximumValue_;
                    } else {
                        numberBuild = singleFieldBuilderV4.build();
                    }
                    validRange.maximumValue_ = numberBuild;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6356clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6367setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6347clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6350clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6369setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6337addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6361mergeFrom(Message message) {
                if (message instanceof ValidRange) {
                    return mergeFrom((ValidRange) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ValidRange validRange) {
                if (validRange == ValidRange.getDefaultInstance()) {
                    return this;
                }
                if (validRange.hasMinimumValue()) {
                    mergeMinimumValue(validRange.getMinimumValue());
                }
                if (validRange.hasMaximumValue()) {
                    mergeMaximumValue(validRange.getMaximumValue());
                }
                m6365mergeUnknownFields(validRange.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6362mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getMinimumValueFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    codedInputStream.readMessage(getMaximumValueFieldBuilder().getBuilder(), extensionRegistryLite);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public boolean hasMinimumValue() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public NumberOuterClass.Number getMinimumValue() {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    NumberOuterClass.Number number = this.minimumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setMinimumValue(NumberOuterClass.Number number) {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    number.getClass();
                    this.minimumValue_ = number;
                } else {
                    singleFieldBuilderV3.setMessage(number);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setMinimumValue(NumberOuterClass.Number.Builder builder) {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.minimumValue_ = builder.m9146build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m9146build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeMinimumValue(NumberOuterClass.Number number) {
                NumberOuterClass.Number number2;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (number2 = this.minimumValue_) != null && number2 != NumberOuterClass.Number.getDefaultInstance()) {
                        getMinimumValueBuilder().mergeFrom(number);
                    } else {
                        this.minimumValue_ = number;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(number);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearMinimumValue() {
                this.bitField0_ &= -2;
                this.minimumValue_ = null;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.minimumValueBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public NumberOuterClass.Number.Builder getMinimumValueBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return getMinimumValueFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder() {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (NumberOuterClass.NumberOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                NumberOuterClass.Number number = this.minimumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> getMinimumValueFieldBuilder() {
                if (this.minimumValueBuilder_ == null) {
                    this.minimumValueBuilder_ = new SingleFieldBuilderV3<>(getMinimumValue(), getParentForChildren(), isClean());
                    this.minimumValue_ = null;
                }
                return this.minimumValueBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public boolean hasMaximumValue() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public NumberOuterClass.Number getMaximumValue() {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    NumberOuterClass.Number number = this.maximumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setMaximumValue(NumberOuterClass.Number number) {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    number.getClass();
                    this.maximumValue_ = number;
                } else {
                    singleFieldBuilderV3.setMessage(number);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setMaximumValue(NumberOuterClass.Number.Builder builder) {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.maximumValue_ = builder.m9146build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m9146build());
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder mergeMaximumValue(NumberOuterClass.Number number) {
                NumberOuterClass.Number number2;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 2) != 0 && (number2 = this.maximumValue_) != null && number2 != NumberOuterClass.Number.getDefaultInstance()) {
                        getMaximumValueBuilder().mergeFrom(number);
                    } else {
                        this.maximumValue_ = number;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(number);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearMaximumValue() {
                this.bitField0_ &= -3;
                this.maximumValue_ = null;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.maximumValueBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public NumberOuterClass.Number.Builder getMaximumValueBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return getMaximumValueFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder() {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (NumberOuterClass.NumberOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                NumberOuterClass.Number number = this.maximumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> getMaximumValueFieldBuilder() {
                if (this.maximumValueBuilder_ == null) {
                    this.maximumValueBuilder_ = new SingleFieldBuilderV3<>(getMaximumValue(), getParentForChildren(), isClean());
                    this.maximumValue_ = null;
                }
                return this.maximumValueBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6371setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6365mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static ValidRange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ValidRange> parser() {
            return PARSER;
        }

        public Parser<ValidRange> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ValidRange mo6329getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class ValidTemperatureRange extends GeneratedMessageV3 implements ValidTemperatureRangeOrBuilder {
        public static final int MAXIMUMVALUE_FIELD_NUMBER = 2;
        public static final int MINIMUMVALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private AlexaTemperatureSensor.Temperature maximumValue_;
        private byte memoizedIsInitialized;
        private AlexaTemperatureSensor.Temperature minimumValue_;
        private static final ValidTemperatureRange DEFAULT_INSTANCE = new ValidTemperatureRange();
        private static final Parser<ValidTemperatureRange> PARSER = new AbstractParser<ValidTemperatureRange>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRange.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ValidTemperatureRange m6379parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = ValidTemperatureRange.newBuilder();
                try {
                    builderNewBuilder.m6406mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m6385buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m6385buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m6385buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m6385buildPartial());
                }
            }
        };

        private ValidTemperatureRange(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ValidTemperatureRange() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ValidTemperatureRange();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_fieldAccessorTable.ensureFieldAccessorsInitialized(ValidTemperatureRange.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public boolean hasMinimumValue() {
            return this.minimumValue_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public AlexaTemperatureSensor.Temperature getMinimumValue() {
            AlexaTemperatureSensor.Temperature temperature = this.minimumValue_;
            return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public AlexaTemperatureSensor.TemperatureOrBuilder getMinimumValueOrBuilder() {
            AlexaTemperatureSensor.Temperature temperature = this.minimumValue_;
            return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public boolean hasMaximumValue() {
            return this.maximumValue_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public AlexaTemperatureSensor.Temperature getMaximumValue() {
            AlexaTemperatureSensor.Temperature temperature = this.maximumValue_;
            return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public AlexaTemperatureSensor.TemperatureOrBuilder getMaximumValueOrBuilder() {
            AlexaTemperatureSensor.Temperature temperature = this.maximumValue_;
            return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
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
            if (this.minimumValue_ != null) {
                codedOutputStream.writeMessage(1, getMinimumValue());
            }
            if (this.maximumValue_ != null) {
                codedOutputStream.writeMessage(2, getMaximumValue());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = this.minimumValue_ != null ? CodedOutputStream.computeMessageSize(1, getMinimumValue()) : 0;
            if (this.maximumValue_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getMaximumValue());
            }
            int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ValidTemperatureRange)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ValidTemperatureRange validTemperatureRange = (ValidTemperatureRange) obj;
            if (hasMinimumValue() != validTemperatureRange.hasMinimumValue()) {
                return false;
            }
            if ((!hasMinimumValue() || getMinimumValue().equals(validTemperatureRange.getMinimumValue())) && hasMaximumValue() == validTemperatureRange.hasMaximumValue()) {
                return (!hasMaximumValue() || getMaximumValue().equals(validTemperatureRange.getMaximumValue())) && getUnknownFields().equals(validTemperatureRange.getUnknownFields());
            }
            return false;
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasMinimumValue()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getMinimumValue().hashCode();
            }
            if (hasMaximumValue()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getMaximumValue().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static ValidTemperatureRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ValidTemperatureRange) PARSER.parseFrom(byteBuffer);
        }

        public static ValidTemperatureRange parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ValidTemperatureRange) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ValidTemperatureRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ValidTemperatureRange) PARSER.parseFrom(byteString);
        }

        public static ValidTemperatureRange parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ValidTemperatureRange) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ValidTemperatureRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ValidTemperatureRange) PARSER.parseFrom(bArr);
        }

        public static ValidTemperatureRange parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ValidTemperatureRange) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ValidTemperatureRange parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ValidTemperatureRange parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ValidTemperatureRange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ValidTemperatureRange parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ValidTemperatureRange parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ValidTemperatureRange parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6376newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6378toBuilder();
        }

        public static Builder newBuilder(ValidTemperatureRange validTemperatureRange) {
            return DEFAULT_INSTANCE.m6378toBuilder().mergeFrom(validTemperatureRange);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6378toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6375newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ValidTemperatureRangeOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> maximumValueBuilder_;
            private AlexaTemperatureSensor.Temperature maximumValue_;
            private SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> minimumValueBuilder_;
            private AlexaTemperatureSensor.Temperature minimumValue_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_fieldAccessorTable.ensureFieldAccessorsInitialized(ValidTemperatureRange.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6389clear() {
                super.clear();
                this.bitField0_ = 0;
                this.minimumValue_ = null;
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.minimumValueBuilder_ = null;
                }
                this.maximumValue_ = null;
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV4 = this.maximumValueBuilder_;
                if (singleFieldBuilderV4 != null) {
                    singleFieldBuilderV4.dispose();
                    this.maximumValueBuilder_ = null;
                }
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidTemperatureRange mo6373getDefaultInstanceForType() {
                return ValidTemperatureRange.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidTemperatureRange m6383build() throws UninitializedMessageException {
                ValidTemperatureRange validTemperatureRangeM6385buildPartial = m6385buildPartial();
                if (validTemperatureRangeM6385buildPartial.isInitialized()) {
                    return validTemperatureRangeM6385buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(validTemperatureRangeM6385buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidTemperatureRange m6385buildPartial() {
                ValidTemperatureRange validTemperatureRange = new ValidTemperatureRange(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(validTemperatureRange);
                }
                onBuilt();
                return validTemperatureRange;
            }

            private void buildPartial0(ValidTemperatureRange validTemperatureRange) {
                AlexaTemperatureSensor.Temperature temperatureBuild;
                AlexaTemperatureSensor.Temperature temperatureBuild2;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        temperatureBuild2 = this.minimumValue_;
                    } else {
                        temperatureBuild2 = singleFieldBuilderV3.build();
                    }
                    validTemperatureRange.minimumValue_ = temperatureBuild2;
                }
                if ((i & 2) != 0) {
                    SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV4 = this.maximumValueBuilder_;
                    if (singleFieldBuilderV4 == null) {
                        temperatureBuild = this.maximumValue_;
                    } else {
                        temperatureBuild = singleFieldBuilderV4.build();
                    }
                    validTemperatureRange.maximumValue_ = temperatureBuild;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6400clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6411setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6391clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6394clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6413setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6381addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6405mergeFrom(Message message) {
                if (message instanceof ValidTemperatureRange) {
                    return mergeFrom((ValidTemperatureRange) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ValidTemperatureRange validTemperatureRange) {
                if (validTemperatureRange == ValidTemperatureRange.getDefaultInstance()) {
                    return this;
                }
                if (validTemperatureRange.hasMinimumValue()) {
                    mergeMinimumValue(validTemperatureRange.getMinimumValue());
                }
                if (validTemperatureRange.hasMaximumValue()) {
                    mergeMaximumValue(validTemperatureRange.getMaximumValue());
                }
                m6409mergeUnknownFields(validTemperatureRange.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6406mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getMinimumValueFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    codedInputStream.readMessage(getMaximumValueFieldBuilder().getBuilder(), extensionRegistryLite);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public boolean hasMinimumValue() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public AlexaTemperatureSensor.Temperature getMinimumValue() {
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    AlexaTemperatureSensor.Temperature temperature = this.minimumValue_;
                    return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setMinimumValue(AlexaTemperatureSensor.Temperature temperature) {
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    temperature.getClass();
                    this.minimumValue_ = temperature;
                } else {
                    singleFieldBuilderV3.setMessage(temperature);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setMinimumValue(AlexaTemperatureSensor.Temperature.Builder builder) {
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.minimumValue_ = builder.m8722build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m8722build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeMinimumValue(AlexaTemperatureSensor.Temperature temperature) {
                AlexaTemperatureSensor.Temperature temperature2;
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (temperature2 = this.minimumValue_) != null && temperature2 != AlexaTemperatureSensor.Temperature.getDefaultInstance()) {
                        getMinimumValueBuilder().mergeFrom(temperature);
                    } else {
                        this.minimumValue_ = temperature;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(temperature);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearMinimumValue() {
                this.bitField0_ &= -2;
                this.minimumValue_ = null;
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.minimumValueBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public AlexaTemperatureSensor.Temperature.Builder getMinimumValueBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return getMinimumValueFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public AlexaTemperatureSensor.TemperatureOrBuilder getMinimumValueOrBuilder() {
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (AlexaTemperatureSensor.TemperatureOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                AlexaTemperatureSensor.Temperature temperature = this.minimumValue_;
                return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
            }

            private SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> getMinimumValueFieldBuilder() {
                if (this.minimumValueBuilder_ == null) {
                    this.minimumValueBuilder_ = new SingleFieldBuilderV3<>(getMinimumValue(), getParentForChildren(), isClean());
                    this.minimumValue_ = null;
                }
                return this.minimumValueBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public boolean hasMaximumValue() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public AlexaTemperatureSensor.Temperature getMaximumValue() {
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    AlexaTemperatureSensor.Temperature temperature = this.maximumValue_;
                    return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setMaximumValue(AlexaTemperatureSensor.Temperature temperature) {
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    temperature.getClass();
                    this.maximumValue_ = temperature;
                } else {
                    singleFieldBuilderV3.setMessage(temperature);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setMaximumValue(AlexaTemperatureSensor.Temperature.Builder builder) {
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.maximumValue_ = builder.m8722build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m8722build());
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder mergeMaximumValue(AlexaTemperatureSensor.Temperature temperature) {
                AlexaTemperatureSensor.Temperature temperature2;
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 2) != 0 && (temperature2 = this.maximumValue_) != null && temperature2 != AlexaTemperatureSensor.Temperature.getDefaultInstance()) {
                        getMaximumValueBuilder().mergeFrom(temperature);
                    } else {
                        this.maximumValue_ = temperature;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(temperature);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearMaximumValue() {
                this.bitField0_ &= -3;
                this.maximumValue_ = null;
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.maximumValueBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public AlexaTemperatureSensor.Temperature.Builder getMaximumValueBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return getMaximumValueFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public AlexaTemperatureSensor.TemperatureOrBuilder getMaximumValueOrBuilder() {
                SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (AlexaTemperatureSensor.TemperatureOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                AlexaTemperatureSensor.Temperature temperature = this.maximumValue_;
                return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
            }

            private SingleFieldBuilderV3<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> getMaximumValueFieldBuilder() {
                if (this.maximumValueBuilder_ == null) {
                    this.maximumValueBuilder_ = new SingleFieldBuilderV3<>(getMaximumValue(), getParentForChildren(), isClean());
                    this.maximumValue_ = null;
                }
                return this.maximumValueBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6415setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6409mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static ValidTemperatureRange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ValidTemperatureRange> parser() {
            return PARSER;
        }

        public Parser<ValidTemperatureRange> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ValidTemperatureRange mo6373getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[0]);
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[0]);
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Change"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) descriptor4.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_descriptor = descriptor5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Cause", "Properties"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) descriptor5.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_descriptor = descriptor6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Type"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_descriptor = descriptor7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[0]);
        Descriptors.Descriptor descriptor8 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_descriptor = descriptor8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"EstimatedDeferralInSeconds"});
        Descriptors.Descriptor descriptor9 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_descriptor = descriptor9;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"Type", "Message", "AdditionalFields"});
        Descriptors.Descriptor descriptor10 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_descriptor = descriptor10;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"CurrentDeviceMode"});
        Descriptors.Descriptor descriptor11 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(7);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_descriptor = descriptor11;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor11, new String[]{"MinimumValue", "MaximumValue"});
        Descriptors.Descriptor descriptor12 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(8);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_descriptor = descriptor12;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor12, new String[]{"MinimumValue", "MaximumValue"});
        PropertyOuterClass.getDescriptor();
        AlexaTemperatureSensor.getDescriptor();
        NumberOuterClass.getDescriptor();
    }
}
