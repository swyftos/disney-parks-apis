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
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class AlexaGadgetMusicData {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001aAlexaGadgetMusicData.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"ý\u0001\n\u001aTempoDirectivePayloadProto\u0012\"\n\u001aplayerOffsetInMilliseconds\u0018\u0001 \u0001(\u0005\u0012|\n\ttempoData\u0018\u0002 \u0003(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.TempoDirectivePayloadProto.TempoData\u001a=\n\tTempoData\u0012!\n\u0019startOffsetInMilliseconds\u0018\u0002 \u0001(\u0005\u0012\r\n\u0005value\u0018\u0001 \u0001(\u0005b\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_fieldAccessorTable;

    public interface TempoDirectivePayloadProtoOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        int getPlayerOffsetInMilliseconds();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        TempoDirectivePayloadProto.TempoData getTempoData(int i);

        int getTempoDataCount();

        List<TempoDirectivePayloadProto.TempoData> getTempoDataList();

        TempoDirectivePayloadProto.TempoDataOrBuilder getTempoDataOrBuilder(int i);

        List<? extends TempoDirectivePayloadProto.TempoDataOrBuilder> getTempoDataOrBuilderList();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private AlexaGadgetMusicData() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class TempoDirectivePayloadProto extends GeneratedMessageV3 implements TempoDirectivePayloadProtoOrBuilder {
        private static final TempoDirectivePayloadProto DEFAULT_INSTANCE = new TempoDirectivePayloadProto();
        private static final Parser<TempoDirectivePayloadProto> PARSER = new AbstractParser<TempoDirectivePayloadProto>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.1
            @Override // com.google.protobuf.Parser
            public TempoDirectivePayloadProto parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = TempoDirectivePayloadProto.newBuilder();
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
        public static final int PLAYEROFFSETINMILLISECONDS_FIELD_NUMBER = 1;
        public static final int TEMPODATA_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int playerOffsetInMilliseconds_;
        private List<TempoData> tempoData_;

        public interface TempoDataOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            int getStartOffsetInMilliseconds();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            int getValue();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        private TempoDirectivePayloadProto(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.playerOffsetInMilliseconds_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private TempoDirectivePayloadProto() {
            this.playerOffsetInMilliseconds_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.tempoData_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new TempoDirectivePayloadProto();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(TempoDirectivePayloadProto.class, Builder.class);
        }

        public static final class TempoData extends GeneratedMessageV3 implements TempoDataOrBuilder {
            private static final TempoData DEFAULT_INSTANCE = new TempoData();
            private static final Parser<TempoData> PARSER = new AbstractParser<TempoData>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.1
                @Override // com.google.protobuf.Parser
                public TempoData parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = TempoData.newBuilder();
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
            public static final int STARTOFFSETINMILLISECONDS_FIELD_NUMBER = 2;
            public static final int VALUE_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private int startOffsetInMilliseconds_;
            private int value_;

            private TempoData(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.startOffsetInMilliseconds_ = 0;
                this.value_ = 0;
                this.memoizedIsInitialized = (byte) -1;
            }

            private TempoData() {
                this.startOffsetInMilliseconds_ = 0;
                this.value_ = 0;
                this.memoizedIsInitialized = (byte) -1;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new TempoData();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_fieldAccessorTable.ensureFieldAccessorsInitialized(TempoData.class, Builder.class);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
            public int getStartOffsetInMilliseconds() {
                return this.startOffsetInMilliseconds_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
            public int getValue() {
                return this.value_;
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
                int i = this.value_;
                if (i != 0) {
                    codedOutputStream.writeInt32(1, i);
                }
                int i2 = this.startOffsetInMilliseconds_;
                if (i2 != 0) {
                    codedOutputStream.writeInt32(2, i2);
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int i2 = this.value_;
                int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
                int i3 = this.startOffsetInMilliseconds_;
                if (i3 != 0) {
                    iComputeInt32Size += CodedOutputStream.computeInt32Size(2, i3);
                }
                int serializedSize = iComputeInt32Size + getUnknownFields().getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof TempoData)) {
                    return super.equals(obj);
                }
                TempoData tempoData = (TempoData) obj;
                return getStartOffsetInMilliseconds() == tempoData.getStartOffsetInMilliseconds() && getValue() == tempoData.getValue() && getUnknownFields().equals(tempoData.getUnknownFields());
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 2) * 53) + getStartOffsetInMilliseconds()) * 37) + 1) * 53) + getValue()) * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            public static TempoData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static TempoData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static TempoData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static TempoData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static TempoData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static TempoData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static TempoData parseFrom(InputStream inputStream) throws IOException {
                return (TempoData) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static TempoData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (TempoData) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static TempoData parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (TempoData) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static TempoData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (TempoData) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static TempoData parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (TempoData) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static TempoData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (TempoData) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(TempoData tempoData) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(tempoData);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent);
            }

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements TempoDataOrBuilder {
                private int bitField0_;
                private int startOffsetInMilliseconds_;
                private int value_;

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_fieldAccessorTable.ensureFieldAccessorsInitialized(TempoData.class, Builder.class);
                }

                private Builder() {
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo3457clear() {
                    super.mo3457clear();
                    this.bitField0_ = 0;
                    this.startOffsetInMilliseconds_ = 0;
                    this.value_ = 0;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_descriptor;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public TempoData getDefaultInstanceForType() {
                    return TempoData.getDefaultInstance();
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public TempoData build() {
                    TempoData tempoDataBuildPartial = buildPartial();
                    if (tempoDataBuildPartial.isInitialized()) {
                        return tempoDataBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) tempoDataBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public TempoData buildPartial() {
                    TempoData tempoData = new TempoData(this);
                    if (this.bitField0_ != 0) {
                        buildPartial0(tempoData);
                    }
                    onBuilt();
                    return tempoData;
                }

                private void buildPartial0(TempoData tempoData) {
                    int i = this.bitField0_;
                    if ((i & 1) != 0) {
                        tempoData.startOffsetInMilliseconds_ = this.startOffsetInMilliseconds_;
                    }
                    if ((i & 2) != 0) {
                        tempoData.value_ = this.value_;
                    }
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
                    if (message instanceof TempoData) {
                        return mergeFrom((TempoData) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(TempoData tempoData) {
                    if (tempoData == TempoData.getDefaultInstance()) {
                        return this;
                    }
                    if (tempoData.getStartOffsetInMilliseconds() != 0) {
                        setStartOffsetInMilliseconds(tempoData.getStartOffsetInMilliseconds());
                    }
                    if (tempoData.getValue() != 0) {
                        setValue(tempoData.getValue());
                    }
                    mo3460mergeUnknownFields(tempoData.getUnknownFields());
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
                                if (tag != 0) {
                                    if (tag == 8) {
                                        this.value_ = codedInputStream.readInt32();
                                        this.bitField0_ |= 2;
                                    } else if (tag == 16) {
                                        this.startOffsetInMilliseconds_ = codedInputStream.readInt32();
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
                public int getStartOffsetInMilliseconds() {
                    return this.startOffsetInMilliseconds_;
                }

                public Builder setStartOffsetInMilliseconds(int i) {
                    this.startOffsetInMilliseconds_ = i;
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder clearStartOffsetInMilliseconds() {
                    this.bitField0_ &= -2;
                    this.startOffsetInMilliseconds_ = 0;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
                public int getValue() {
                    return this.value_;
                }

                public Builder setValue(int i) {
                    this.value_ = i;
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder clearValue() {
                    this.bitField0_ &= -3;
                    this.value_ = 0;
                    onChanged();
                    return this;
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

            public static TempoData getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<TempoData> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<TempoData> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public TempoData getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public int getPlayerOffsetInMilliseconds() {
            return this.playerOffsetInMilliseconds_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public List<TempoData> getTempoDataList() {
            return this.tempoData_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public List<? extends TempoDataOrBuilder> getTempoDataOrBuilderList() {
            return this.tempoData_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public int getTempoDataCount() {
            return this.tempoData_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public TempoData getTempoData(int i) {
            return this.tempoData_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public TempoDataOrBuilder getTempoDataOrBuilder(int i) {
            return this.tempoData_.get(i);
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
            int i = this.playerOffsetInMilliseconds_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            for (int i2 = 0; i2 < this.tempoData_.size(); i2++) {
                codedOutputStream.writeMessage(2, this.tempoData_.get(i2));
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.playerOffsetInMilliseconds_;
            int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
            for (int i3 = 0; i3 < this.tempoData_.size(); i3++) {
                iComputeInt32Size += CodedOutputStream.computeMessageSize(2, this.tempoData_.get(i3));
            }
            int serializedSize = iComputeInt32Size + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TempoDirectivePayloadProto)) {
                return super.equals(obj);
            }
            TempoDirectivePayloadProto tempoDirectivePayloadProto = (TempoDirectivePayloadProto) obj;
            return getPlayerOffsetInMilliseconds() == tempoDirectivePayloadProto.getPlayerOffsetInMilliseconds() && getTempoDataList().equals(tempoDirectivePayloadProto.getTempoDataList()) && getUnknownFields().equals(tempoDirectivePayloadProto.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getPlayerOffsetInMilliseconds();
            if (getTempoDataCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getTempoDataList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static TempoDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static TempoDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static TempoDirectivePayloadProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static TempoDirectivePayloadProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static TempoDirectivePayloadProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static TempoDirectivePayloadProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static TempoDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return (TempoDirectivePayloadProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static TempoDirectivePayloadProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TempoDirectivePayloadProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TempoDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TempoDirectivePayloadProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static TempoDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TempoDirectivePayloadProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TempoDirectivePayloadProto parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (TempoDirectivePayloadProto) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static TempoDirectivePayloadProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TempoDirectivePayloadProto) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(TempoDirectivePayloadProto tempoDirectivePayloadProto) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(tempoDirectivePayloadProto);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements TempoDirectivePayloadProtoOrBuilder {
            private int bitField0_;
            private int playerOffsetInMilliseconds_;
            private RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> tempoDataBuilder_;
            private List<TempoData> tempoData_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(TempoDirectivePayloadProto.class, Builder.class);
            }

            private Builder() {
                this.tempoData_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.tempoData_ = Collections.EMPTY_LIST;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.playerOffsetInMilliseconds_ = 0;
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.tempoData_ = Collections.EMPTY_LIST;
                } else {
                    this.tempoData_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -3;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public TempoDirectivePayloadProto getDefaultInstanceForType() {
                return TempoDirectivePayloadProto.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public TempoDirectivePayloadProto build() {
                TempoDirectivePayloadProto tempoDirectivePayloadProtoBuildPartial = buildPartial();
                if (tempoDirectivePayloadProtoBuildPartial.isInitialized()) {
                    return tempoDirectivePayloadProtoBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) tempoDirectivePayloadProtoBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public TempoDirectivePayloadProto buildPartial() {
                TempoDirectivePayloadProto tempoDirectivePayloadProto = new TempoDirectivePayloadProto(this);
                buildPartialRepeatedFields(tempoDirectivePayloadProto);
                if (this.bitField0_ != 0) {
                    buildPartial0(tempoDirectivePayloadProto);
                }
                onBuilt();
                return tempoDirectivePayloadProto;
            }

            private void buildPartialRepeatedFields(TempoDirectivePayloadProto tempoDirectivePayloadProto) {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    tempoDirectivePayloadProto.tempoData_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 2) != 0) {
                    this.tempoData_ = Collections.unmodifiableList(this.tempoData_);
                    this.bitField0_ &= -3;
                }
                tempoDirectivePayloadProto.tempoData_ = this.tempoData_;
            }

            private void buildPartial0(TempoDirectivePayloadProto tempoDirectivePayloadProto) {
                if ((this.bitField0_ & 1) != 0) {
                    tempoDirectivePayloadProto.playerOffsetInMilliseconds_ = this.playerOffsetInMilliseconds_;
                }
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
                if (message instanceof TempoDirectivePayloadProto) {
                    return mergeFrom((TempoDirectivePayloadProto) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(TempoDirectivePayloadProto tempoDirectivePayloadProto) {
                if (tempoDirectivePayloadProto == TempoDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                if (tempoDirectivePayloadProto.getPlayerOffsetInMilliseconds() != 0) {
                    setPlayerOffsetInMilliseconds(tempoDirectivePayloadProto.getPlayerOffsetInMilliseconds());
                }
                if (this.tempoDataBuilder_ == null) {
                    if (!tempoDirectivePayloadProto.tempoData_.isEmpty()) {
                        if (this.tempoData_.isEmpty()) {
                            this.tempoData_ = tempoDirectivePayloadProto.tempoData_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureTempoDataIsMutable();
                            this.tempoData_.addAll(tempoDirectivePayloadProto.tempoData_);
                        }
                        onChanged();
                    }
                } else if (!tempoDirectivePayloadProto.tempoData_.isEmpty()) {
                    if (!this.tempoDataBuilder_.isEmpty()) {
                        this.tempoDataBuilder_.addAllMessages(tempoDirectivePayloadProto.tempoData_);
                    } else {
                        this.tempoDataBuilder_.dispose();
                        this.tempoDataBuilder_ = null;
                        this.tempoData_ = tempoDirectivePayloadProto.tempoData_;
                        this.bitField0_ &= -3;
                        this.tempoDataBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getTempoDataFieldBuilder() : null;
                    }
                }
                mo3460mergeUnknownFields(tempoDirectivePayloadProto.getUnknownFields());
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
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.playerOffsetInMilliseconds_ = codedInputStream.readInt32();
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    TempoData tempoData = (TempoData) codedInputStream.readMessage(TempoData.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureTempoDataIsMutable();
                                        this.tempoData_.add(tempoData);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(tempoData);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public int getPlayerOffsetInMilliseconds() {
                return this.playerOffsetInMilliseconds_;
            }

            public Builder setPlayerOffsetInMilliseconds(int i) {
                this.playerOffsetInMilliseconds_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearPlayerOffsetInMilliseconds() {
                this.bitField0_ &= -2;
                this.playerOffsetInMilliseconds_ = 0;
                onChanged();
                return this;
            }

            private void ensureTempoDataIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.tempoData_ = new ArrayList(this.tempoData_);
                    this.bitField0_ |= 2;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public List<TempoData> getTempoDataList() {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.tempoData_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public int getTempoDataCount() {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.tempoData_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public TempoData getTempoData(int i) {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.tempoData_.get(i);
                }
                return (TempoData) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setTempoData(int i, TempoData tempoData) {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    tempoData.getClass();
                    ensureTempoDataIsMutable();
                    this.tempoData_.set(i, tempoData);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, tempoData);
                return this;
            }

            public Builder setTempoData(int i, TempoData.Builder builder) {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureTempoDataIsMutable();
                    this.tempoData_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addTempoData(TempoData tempoData) {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    tempoData.getClass();
                    ensureTempoDataIsMutable();
                    this.tempoData_.add(tempoData);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(tempoData);
                return this;
            }

            public Builder addTempoData(int i, TempoData tempoData) {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    tempoData.getClass();
                    ensureTempoDataIsMutable();
                    this.tempoData_.add(i, tempoData);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, tempoData);
                return this;
            }

            public Builder addTempoData(TempoData.Builder builder) {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureTempoDataIsMutable();
                    this.tempoData_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addTempoData(int i, TempoData.Builder builder) {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureTempoDataIsMutable();
                    this.tempoData_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllTempoData(Iterable<? extends TempoData> iterable) {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureTempoDataIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.tempoData_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearTempoData() {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.tempoData_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -3;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeTempoData(int i) {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureTempoDataIsMutable();
                    this.tempoData_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public TempoData.Builder getTempoDataBuilder(int i) {
                return (TempoData.Builder) getTempoDataFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public TempoDataOrBuilder getTempoDataOrBuilder(int i) {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.tempoData_.get(i);
                }
                return (TempoDataOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public List<? extends TempoDataOrBuilder> getTempoDataOrBuilderList() {
                RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> repeatedFieldBuilderV3 = this.tempoDataBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.tempoData_);
            }

            public TempoData.Builder addTempoDataBuilder() {
                return (TempoData.Builder) getTempoDataFieldBuilder().addBuilder(TempoData.getDefaultInstance());
            }

            public TempoData.Builder addTempoDataBuilder(int i) {
                return (TempoData.Builder) getTempoDataFieldBuilder().addBuilder(i, TempoData.getDefaultInstance());
            }

            public List<TempoData.Builder> getTempoDataBuilderList() {
                return getTempoDataFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<TempoData, TempoData.Builder, TempoDataOrBuilder> getTempoDataFieldBuilder() {
                if (this.tempoDataBuilder_ == null) {
                    this.tempoDataBuilder_ = new RepeatedFieldBuilderV3<>(this.tempoData_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    this.tempoData_ = null;
                }
                return this.tempoDataBuilder_;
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

        public static TempoDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<TempoDirectivePayloadProto> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<TempoDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public TempoDirectivePayloadProto getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"PlayerOffsetInMilliseconds", "TempoData"});
        Descriptors.Descriptor descriptor3 = descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"StartOffsetInMilliseconds", "Value"});
    }
}
