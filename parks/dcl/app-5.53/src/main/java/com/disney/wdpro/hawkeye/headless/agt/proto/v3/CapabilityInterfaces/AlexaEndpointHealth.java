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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class AlexaEndpointHealth {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0019AlexaEndpointHealth.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"ã\u0002\n\fConnectivity\u0012r\n\u0005value\u0018\u0001 \u0001(\u000b2c.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Connectivity.ConnectivityValue\u001aÞ\u0001\n\u0011ConnectivityValue\u0012\u0083\u0001\n\u0005value\u0018\u0001 \u0001(\u000e2t.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Connectivity.ConnectivityValue.ConnectivityEnum\"C\n\u0010ConnectivityEnum\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u000f\n\u000bUNREACHABLE\u0010\u0001\u0012\u0006\n\u0002OK\u0010\u0002b\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_fieldAccessorTable;

    public interface ConnectivityOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo7344getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo7344getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        Connectivity.ConnectivityValue getValue();

        Connectivity.ConnectivityValueOrBuilder getValueOrBuilder();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasValue();

        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private AlexaEndpointHealth() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class Connectivity extends GeneratedMessageV3 implements ConnectivityOrBuilder {
        private static final Connectivity DEFAULT_INSTANCE = new Connectivity();
        private static final Parser<Connectivity> PARSER = new AbstractParser<Connectivity>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public Connectivity m7350parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Connectivity.newBuilder();
                try {
                    builderNewBuilder.m7377mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m7356buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m7356buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m7356buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m7356buildPartial());
                }
            }
        };
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private ConnectivityValue value_;

        public interface ConnectivityValueOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ Message mo7388getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ MessageLite mo7388getDefaultInstanceForType();

            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ UnknownFieldSet getUnknownFields();

            ConnectivityValue.ConnectivityEnum getValue();

            int getValueValue();

            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ boolean isInitialized();
        }

        private Connectivity(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private Connectivity() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Connectivity();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_fieldAccessorTable.ensureFieldAccessorsInitialized(Connectivity.class, Builder.class);
        }

        public static final class ConnectivityValue extends GeneratedMessageV3 implements ConnectivityValueOrBuilder {
            private static final ConnectivityValue DEFAULT_INSTANCE = new ConnectivityValue();
            private static final Parser<ConnectivityValue> PARSER = new AbstractParser<ConnectivityValue>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValue.1
                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
                /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
                public ConnectivityValue m7394parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = ConnectivityValue.newBuilder();
                    try {
                        builderNewBuilder.m7421mergeFrom(codedInputStream, extensionRegistryLite);
                        return builderNewBuilder.m7400buildPartial();
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m7400buildPartial());
                    } catch (UninitializedMessageException e2) {
                        throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m7400buildPartial());
                    } catch (InvalidProtocolBufferException e3) {
                        throw e3.setUnfinishedMessage(builderNewBuilder.m7400buildPartial());
                    }
                }
            };
            public static final int VALUE_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private int value_;

            private ConnectivityValue(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.value_ = 0;
                this.memoizedIsInitialized = (byte) -1;
            }

            private ConnectivityValue() {
                this.memoizedIsInitialized = (byte) -1;
                this.value_ = 0;
            }

            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new ConnectivityValue();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return ((GeneratedMessageV3) this).unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_fieldAccessorTable.ensureFieldAccessorsInitialized(ConnectivityValue.class, Builder.class);
            }

            public enum ConnectivityEnum implements Internal.EnumLite {
                INVALID_ENUM_VALUE(0),
                UNREACHABLE(1),
                OK(2),
                UNRECOGNIZED(-1);

                public static final int INVALID_ENUM_VALUE_VALUE = 0;
                public static final int OK_VALUE = 2;
                public static final int UNREACHABLE_VALUE = 1;
                private final int value;
                private static final Internal.EnumLiteMap<ConnectivityEnum> internalValueMap = new Internal.EnumLiteMap<ConnectivityEnum>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValue.ConnectivityEnum.1
                    /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
                    public ConnectivityEnum m7431findValueByNumber(int i) {
                        return ConnectivityEnum.forNumber(i);
                    }
                };
                private static final ConnectivityEnum[] VALUES = values();

                public final int getNumber() {
                    if (this == UNRECOGNIZED) {
                        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                    }
                    return this.value;
                }

                @Deprecated
                public static ConnectivityEnum valueOf(int i) {
                    return forNumber(i);
                }

                public static ConnectivityEnum forNumber(int i) {
                    if (i == 0) {
                        return INVALID_ENUM_VALUE;
                    }
                    if (i == 1) {
                        return UNREACHABLE;
                    }
                    if (i != 2) {
                        return null;
                    }
                    return OK;
                }

                public static Internal.EnumLiteMap<ConnectivityEnum> internalGetValueMap() {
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
                    return (Descriptors.EnumDescriptor) ConnectivityValue.getDescriptor().getEnumTypes().get(0);
                }

                public static ConnectivityEnum valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                    if (enumValueDescriptor.getType() != getDescriptor()) {
                        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                    }
                    if (enumValueDescriptor.getIndex() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[enumValueDescriptor.getIndex()];
                }

                ConnectivityEnum(int i) {
                    this.value = i;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
            public int getValueValue() {
                return this.value_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
            public ConnectivityEnum getValue() {
                ConnectivityEnum connectivityEnumForNumber = ConnectivityEnum.forNumber(this.value_);
                return connectivityEnumForNumber == null ? ConnectivityEnum.UNRECOGNIZED : connectivityEnumForNumber;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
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
                if (this.value_ != ConnectivityEnum.INVALID_ENUM_VALUE.getNumber()) {
                    codedOutputStream.writeEnum(1, this.value_);
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            public int getSerializedSize() {
                int i = ((AbstractMessage) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeEnumSize = (this.value_ != ConnectivityEnum.INVALID_ENUM_VALUE.getNumber() ? CodedOutputStream.computeEnumSize(1, this.value_) : 0) + getUnknownFields().getSerializedSize();
                ((AbstractMessage) this).memoizedSize = iComputeEnumSize;
                return iComputeEnumSize;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ConnectivityValue)) {
                    return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
                }
                ConnectivityValue connectivityValue = (ConnectivityValue) obj;
                return this.value_ == connectivityValue.value_ && getUnknownFields().equals(connectivityValue.getUnknownFields());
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

            public static ConnectivityValue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (ConnectivityValue) PARSER.parseFrom(byteBuffer);
            }

            public static ConnectivityValue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ConnectivityValue) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static ConnectivityValue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (ConnectivityValue) PARSER.parseFrom(byteString);
            }

            public static ConnectivityValue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ConnectivityValue) PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static ConnectivityValue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (ConnectivityValue) PARSER.parseFrom(bArr);
            }

            public static ConnectivityValue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ConnectivityValue) PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static ConnectivityValue parseFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static ConnectivityValue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static ConnectivityValue parseDelimitedFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static ConnectivityValue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static ConnectivityValue parseFrom(CodedInputStream codedInputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static ConnectivityValue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7391newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m7393toBuilder();
            }

            public static Builder newBuilder(ConnectivityValue connectivityValue) {
                return DEFAULT_INSTANCE.m7393toBuilder().mergeFrom(connectivityValue);
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7393toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
            public Builder m7390newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent);
            }

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ConnectivityValueOrBuilder {
                private int bitField0_;
                private int value_;

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_descriptor;
                }

                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_fieldAccessorTable.ensureFieldAccessorsInitialized(ConnectivityValue.class, Builder.class);
                }

                private Builder() {
                    this.value_ = 0;
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.value_ = 0;
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7404clear() {
                    super.clear();
                    this.bitField0_ = 0;
                    this.value_ = 0;
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public ConnectivityValue mo7388getDefaultInstanceForType() {
                    return ConnectivityValue.getDefaultInstance();
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public ConnectivityValue m7398build() throws UninitializedMessageException {
                    ConnectivityValue connectivityValueM7400buildPartial = m7400buildPartial();
                    if (connectivityValueM7400buildPartial.isInitialized()) {
                        return connectivityValueM7400buildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException(connectivityValueM7400buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public ConnectivityValue m7400buildPartial() {
                    ConnectivityValue connectivityValue = new ConnectivityValue(this);
                    if (this.bitField0_ != 0) {
                        buildPartial0(connectivityValue);
                    }
                    onBuilt();
                    return connectivityValue;
                }

                private void buildPartial0(ConnectivityValue connectivityValue) {
                    if ((this.bitField0_ & 1) != 0) {
                        connectivityValue.value_ = this.value_;
                    }
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7415clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7426setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7406clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7409clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.clearOneof(oneofDescriptor);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7428setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                    return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7396addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7420mergeFrom(Message message) {
                    if (message instanceof ConnectivityValue) {
                        return mergeFrom((ConnectivityValue) message);
                    }
                    super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(ConnectivityValue connectivityValue) {
                    if (connectivityValue == ConnectivityValue.getDefaultInstance()) {
                        return this;
                    }
                    if (connectivityValue.value_ != 0) {
                        setValueValue(connectivityValue.getValueValue());
                    }
                    m7424mergeUnknownFields(connectivityValue.getUnknownFields());
                    onChanged();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7421mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
                public int getValueValue() {
                    return this.value_;
                }

                public Builder setValueValue(int i) {
                    this.value_ = i;
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
                public ConnectivityEnum getValue() {
                    ConnectivityEnum connectivityEnumForNumber = ConnectivityEnum.forNumber(this.value_);
                    return connectivityEnumForNumber == null ? ConnectivityEnum.UNRECOGNIZED : connectivityEnumForNumber;
                }

                public Builder setValue(ConnectivityEnum connectivityEnum) {
                    connectivityEnum.getClass();
                    this.bitField0_ |= 1;
                    this.value_ = connectivityEnum.getNumber();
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
                public final Builder m7430setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7424mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mergeUnknownFields(unknownFieldSet);
                }
            }

            public static ConnectivityValue getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<ConnectivityValue> parser() {
                return PARSER;
            }

            public Parser<ConnectivityValue> getParserForType() {
                return PARSER;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public ConnectivityValue mo7388getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
        public boolean hasValue() {
            return this.value_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
        public ConnectivityValue getValue() {
            ConnectivityValue connectivityValue = this.value_;
            return connectivityValue == null ? ConnectivityValue.getDefaultInstance() : connectivityValue;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
        public ConnectivityValueOrBuilder getValueOrBuilder() {
            ConnectivityValue connectivityValue = this.value_;
            return connectivityValue == null ? ConnectivityValue.getDefaultInstance() : connectivityValue;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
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
            if (this.value_ != null) {
                codedOutputStream.writeMessage(1, getValue());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = (this.value_ != null ? CodedOutputStream.computeMessageSize(1, getValue()) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeMessageSize;
            return iComputeMessageSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Connectivity)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            Connectivity connectivity = (Connectivity) obj;
            if (hasValue() != connectivity.hasValue()) {
                return false;
            }
            return (!hasValue() || getValue().equals(connectivity.getValue())) && getUnknownFields().equals(connectivity.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasValue()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getValue().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static Connectivity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Connectivity) PARSER.parseFrom(byteBuffer);
        }

        public static Connectivity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Connectivity) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Connectivity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Connectivity) PARSER.parseFrom(byteString);
        }

        public static Connectivity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Connectivity) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Connectivity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Connectivity) PARSER.parseFrom(bArr);
        }

        public static Connectivity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Connectivity) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Connectivity parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Connectivity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Connectivity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Connectivity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Connectivity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Connectivity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7347newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7349toBuilder();
        }

        public static Builder newBuilder(Connectivity connectivity) {
            return DEFAULT_INSTANCE.m7349toBuilder().mergeFrom(connectivity);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7349toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m7346newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ConnectivityOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> valueBuilder_;
            private ConnectivityValue value_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_fieldAccessorTable.ensureFieldAccessorsInitialized(Connectivity.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7360clear() {
                super.clear();
                this.bitField0_ = 0;
                this.value_ = null;
                SingleFieldBuilderV3<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.valueBuilder_ = null;
                }
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Connectivity mo7344getDefaultInstanceForType() {
                return Connectivity.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Connectivity m7354build() throws UninitializedMessageException {
                Connectivity connectivityM7356buildPartial = m7356buildPartial();
                if (connectivityM7356buildPartial.isInitialized()) {
                    return connectivityM7356buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(connectivityM7356buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Connectivity m7356buildPartial() {
                Connectivity connectivity = new Connectivity(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(connectivity);
                }
                onBuilt();
                return connectivity;
            }

            private void buildPartial0(Connectivity connectivity) {
                ConnectivityValue connectivityValueBuild;
                if ((this.bitField0_ & 1) != 0) {
                    SingleFieldBuilderV3<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        connectivityValueBuild = this.value_;
                    } else {
                        connectivityValueBuild = singleFieldBuilderV3.build();
                    }
                    connectivity.value_ = connectivityValueBuild;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7371clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7382setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7362clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7365clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7384setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7352addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7376mergeFrom(Message message) {
                if (message instanceof Connectivity) {
                    return mergeFrom((Connectivity) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Connectivity connectivity) {
                if (connectivity == Connectivity.getDefaultInstance()) {
                    return this;
                }
                if (connectivity.hasValue()) {
                    mergeValue(connectivity.getValue());
                }
                m7380mergeUnknownFields(connectivity.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7377mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getValueFieldBuilder().getBuilder(), extensionRegistryLite);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            public boolean hasValue() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            public ConnectivityValue getValue() {
                SingleFieldBuilderV3<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    ConnectivityValue connectivityValue = this.value_;
                    return connectivityValue == null ? ConnectivityValue.getDefaultInstance() : connectivityValue;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setValue(ConnectivityValue connectivityValue) {
                SingleFieldBuilderV3<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    connectivityValue.getClass();
                    this.value_ = connectivityValue;
                } else {
                    singleFieldBuilderV3.setMessage(connectivityValue);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setValue(ConnectivityValue.Builder builder) {
                SingleFieldBuilderV3<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.value_ = builder.m7398build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m7398build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeValue(ConnectivityValue connectivityValue) {
                ConnectivityValue connectivityValue2;
                SingleFieldBuilderV3<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (connectivityValue2 = this.value_) != null && connectivityValue2 != ConnectivityValue.getDefaultInstance()) {
                        getValueBuilder().mergeFrom(connectivityValue);
                    } else {
                        this.value_ = connectivityValue;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(connectivityValue);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearValue() {
                this.bitField0_ &= -2;
                this.value_ = null;
                SingleFieldBuilderV3<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.valueBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public ConnectivityValue.Builder getValueBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return getValueFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            public ConnectivityValueOrBuilder getValueOrBuilder() {
                SingleFieldBuilderV3<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (ConnectivityValueOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                ConnectivityValue connectivityValue = this.value_;
                return connectivityValue == null ? ConnectivityValue.getDefaultInstance() : connectivityValue;
            }

            private SingleFieldBuilderV3<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> getValueFieldBuilder() {
                if (this.valueBuilder_ == null) {
                    this.valueBuilder_ = new SingleFieldBuilderV3<>(getValue(), getParentForChildren(), isClean());
                    this.value_ = null;
                }
                return this.valueBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7386setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7380mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static Connectivity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Connectivity> parser() {
            return PARSER;
        }

        public Parser<Connectivity> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Connectivity mo7344getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Value"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Value"});
    }
}
