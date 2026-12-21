package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class AlexaMotionSensor {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0017AlexaMotionSensor.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"Õ\u0001\n\u000eDetectionState\u0012u\n\u0005value\u0018\u0001 \u0001(\u000e2f.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.DetectionState.DetectionStateEnum\"L\n\u0012DetectionStateEnum\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u0010\n\fNOT_DETECTED\u0010\u0001\u0012\f\n\bDETECTED\u0010\u0002b\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_fieldAccessorTable;

    public interface DetectionStateOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo8226getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo8226getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        DetectionState.DetectionStateEnum getValue();

        int getValueValue();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private AlexaMotionSensor() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class DetectionState extends GeneratedMessageV3 implements DetectionStateOrBuilder {
        private static final DetectionState DEFAULT_INSTANCE = new DetectionState();
        private static final Parser<DetectionState> PARSER = new AbstractParser<DetectionState>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionState.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DetectionState m8232parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = DetectionState.newBuilder();
                try {
                    builderNewBuilder.m8259mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m8238buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m8238buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m8238buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m8238buildPartial());
                }
            }
        };
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int value_;

        private DetectionState(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.value_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private DetectionState() {
            this.memoizedIsInitialized = (byte) -1;
            this.value_ = 0;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DetectionState();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaMotionSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaMotionSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_fieldAccessorTable.ensureFieldAccessorsInitialized(DetectionState.class, Builder.class);
        }

        public enum DetectionStateEnum implements Internal.EnumLite {
            INVALID_ENUM_VALUE(0),
            NOT_DETECTED(1),
            DETECTED(2),
            UNRECOGNIZED(-1);

            public static final int DETECTED_VALUE = 2;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int NOT_DETECTED_VALUE = 1;
            private final int value;
            private static final Internal.EnumLiteMap<DetectionStateEnum> internalValueMap = new Internal.EnumLiteMap<DetectionStateEnum>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionState.DetectionStateEnum.1
                /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
                public DetectionStateEnum m8269findValueByNumber(int i) {
                    return DetectionStateEnum.forNumber(i);
                }
            };
            private static final DetectionStateEnum[] VALUES = values();

            public final int getNumber() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                return this.value;
            }

            @Deprecated
            public static DetectionStateEnum valueOf(int i) {
                return forNumber(i);
            }

            public static DetectionStateEnum forNumber(int i) {
                if (i == 0) {
                    return INVALID_ENUM_VALUE;
                }
                if (i == 1) {
                    return NOT_DETECTED;
                }
                if (i != 2) {
                    return null;
                }
                return DETECTED;
            }

            public static Internal.EnumLiteMap<DetectionStateEnum> internalGetValueMap() {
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
                return (Descriptors.EnumDescriptor) DetectionState.getDescriptor().getEnumTypes().get(0);
            }

            public static DetectionStateEnum valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                if (enumValueDescriptor.getType() != getDescriptor()) {
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }

            DetectionStateEnum(int i) {
                this.value = i;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
        public int getValueValue() {
            return this.value_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
        public DetectionStateEnum getValue() {
            DetectionStateEnum detectionStateEnumForNumber = DetectionStateEnum.forNumber(this.value_);
            return detectionStateEnumForNumber == null ? DetectionStateEnum.UNRECOGNIZED : detectionStateEnumForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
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
            if (this.value_ != DetectionStateEnum.INVALID_ENUM_VALUE.getNumber()) {
                codedOutputStream.writeEnum(1, this.value_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = (this.value_ != DetectionStateEnum.INVALID_ENUM_VALUE.getNumber() ? CodedOutputStream.computeEnumSize(1, this.value_) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeEnumSize;
            return iComputeEnumSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DetectionState)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DetectionState detectionState = (DetectionState) obj;
            return this.value_ == detectionState.value_ && getUnknownFields().equals(detectionState.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.value_) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static DetectionState parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DetectionState) PARSER.parseFrom(byteBuffer);
        }

        public static DetectionState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DetectionState) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DetectionState parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DetectionState) PARSER.parseFrom(byteString);
        }

        public static DetectionState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DetectionState) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DetectionState parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DetectionState) PARSER.parseFrom(bArr);
        }

        public static DetectionState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DetectionState) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DetectionState parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DetectionState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DetectionState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DetectionState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DetectionState parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DetectionState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8229newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8231toBuilder();
        }

        public static Builder newBuilder(DetectionState detectionState) {
            return DEFAULT_INSTANCE.m8231toBuilder().mergeFrom(detectionState);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8231toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m8228newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DetectionStateOrBuilder {
            private int bitField0_;
            private int value_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaMotionSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaMotionSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_fieldAccessorTable.ensureFieldAccessorsInitialized(DetectionState.class, Builder.class);
            }

            private Builder() {
                this.value_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.value_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8242clear() {
                super.clear();
                this.bitField0_ = 0;
                this.value_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaMotionSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectionState mo8226getDefaultInstanceForType() {
                return DetectionState.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectionState m8236build() throws UninitializedMessageException {
                DetectionState detectionStateM8238buildPartial = m8238buildPartial();
                if (detectionStateM8238buildPartial.isInitialized()) {
                    return detectionStateM8238buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(detectionStateM8238buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectionState m8238buildPartial() {
                DetectionState detectionState = new DetectionState(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(detectionState);
                }
                onBuilt();
                return detectionState;
            }

            private void buildPartial0(DetectionState detectionState) {
                if ((this.bitField0_ & 1) != 0) {
                    detectionState.value_ = this.value_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8253clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8264setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8244clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8247clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8266setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8234addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8258mergeFrom(Message message) {
                if (message instanceof DetectionState) {
                    return mergeFrom((DetectionState) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DetectionState detectionState) {
                if (detectionState == DetectionState.getDefaultInstance()) {
                    return this;
                }
                if (detectionState.value_ != 0) {
                    setValueValue(detectionState.getValueValue());
                }
                m8262mergeUnknownFields(detectionState.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8259mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.value_ = codedInputStream.readEnum();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
            public int getValueValue() {
                return this.value_;
            }

            public Builder setValueValue(int i) {
                this.value_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
            public DetectionStateEnum getValue() {
                DetectionStateEnum detectionStateEnumForNumber = DetectionStateEnum.forNumber(this.value_);
                return detectionStateEnumForNumber == null ? DetectionStateEnum.UNRECOGNIZED : detectionStateEnumForNumber;
            }

            public Builder setValue(DetectionStateEnum detectionStateEnum) {
                detectionStateEnum.getClass();
                this.bitField0_ |= 1;
                this.value_ = detectionStateEnum.getNumber();
                onChanged();
                return this;
            }

            public Builder clearValue() {
                this.bitField0_ &= -2;
                this.value_ = 0;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8268setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8262mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static DetectionState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DetectionState> parser() {
            return PARSER;
        }

        public Parser<DetectionState> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DetectionState mo8226getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Value"});
    }
}
