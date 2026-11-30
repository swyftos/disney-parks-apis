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
public final class AlexaGadgetSpeechData {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001bAlexaGadgetSpeechData.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"ª\u0002\n SpeechmarksDirectivePayloadProto\u0012\"\n\u001aplayerOffsetInMilliseconds\u0018\u0001 \u0001(\u0005\u0012\u008e\u0001\n\u000fspeechmarksData\u0018\u0002 \u0003(\u000b2u.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.SpeechmarksDirectivePayloadProto.SpeechmarksData\u001aQ\n\u000fSpeechmarksData\u0012!\n\u0019startOffsetInMilliSeconds\u0018\u0003 \u0001(\u0005\u0012\f\n\u0004type\u0018\u0002 \u0001(\t\u0012\r\n\u0005value\u0018\u0001 \u0001(\tb\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_fieldAccessorTable;

    public interface SpeechmarksDirectivePayloadProtoOrBuilder extends MessageOrBuilder {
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

        SpeechmarksDirectivePayloadProto.SpeechmarksData getSpeechmarksData(int i);

        int getSpeechmarksDataCount();

        List<SpeechmarksDirectivePayloadProto.SpeechmarksData> getSpeechmarksDataList();

        SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder getSpeechmarksDataOrBuilder(int i);

        List<? extends SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder> getSpeechmarksDataOrBuilderList();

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

    private AlexaGadgetSpeechData() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class SpeechmarksDirectivePayloadProto extends GeneratedMessageV3 implements SpeechmarksDirectivePayloadProtoOrBuilder {
        private static final SpeechmarksDirectivePayloadProto DEFAULT_INSTANCE = new SpeechmarksDirectivePayloadProto();
        private static final Parser<SpeechmarksDirectivePayloadProto> PARSER = new AbstractParser<SpeechmarksDirectivePayloadProto>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.1
            @Override // com.google.protobuf.Parser
            public SpeechmarksDirectivePayloadProto parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = SpeechmarksDirectivePayloadProto.newBuilder();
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
        public static final int SPEECHMARKSDATA_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int playerOffsetInMilliseconds_;
        private List<SpeechmarksData> speechmarksData_;

        public interface SpeechmarksDataOrBuilder extends MessageOrBuilder {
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

            int getStartOffsetInMilliSeconds();

            String getType();

            ByteString getTypeBytes();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            String getValue();

            ByteString getValueBytes();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        private SpeechmarksDirectivePayloadProto(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.playerOffsetInMilliseconds_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private SpeechmarksDirectivePayloadProto() {
            this.playerOffsetInMilliseconds_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.speechmarksData_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SpeechmarksDirectivePayloadProto();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(SpeechmarksDirectivePayloadProto.class, Builder.class);
        }

        public static final class SpeechmarksData extends GeneratedMessageV3 implements SpeechmarksDataOrBuilder {
            private static final SpeechmarksData DEFAULT_INSTANCE = new SpeechmarksData();
            private static final Parser<SpeechmarksData> PARSER = new AbstractParser<SpeechmarksData>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksData.1
                @Override // com.google.protobuf.Parser
                public SpeechmarksData parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = SpeechmarksData.newBuilder();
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
            public static final int STARTOFFSETINMILLISECONDS_FIELD_NUMBER = 3;
            public static final int TYPE_FIELD_NUMBER = 2;
            public static final int VALUE_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private int startOffsetInMilliSeconds_;
            private volatile Object type_;
            private volatile Object value_;

            private SpeechmarksData(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.startOffsetInMilliSeconds_ = 0;
                this.type_ = "";
                this.value_ = "";
                this.memoizedIsInitialized = (byte) -1;
            }

            private SpeechmarksData() {
                this.startOffsetInMilliSeconds_ = 0;
                this.type_ = "";
                this.value_ = "";
                this.memoizedIsInitialized = (byte) -1;
                this.type_ = "";
                this.value_ = "";
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new SpeechmarksData();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_fieldAccessorTable.ensureFieldAccessorsInitialized(SpeechmarksData.class, Builder.class);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
            public int getStartOffsetInMilliSeconds() {
                return this.startOffsetInMilliSeconds_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
            public String getType() {
                Object obj = this.type_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.type_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
            public ByteString getTypeBytes() {
                Object obj = this.type_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.type_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
            public String getValue() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.value_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
            public ByteString getValueBytes() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.value_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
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
                if (!GeneratedMessageV3.isStringEmpty(this.value_)) {
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.value_);
                }
                if (!GeneratedMessageV3.isStringEmpty(this.type_)) {
                    GeneratedMessageV3.writeString(codedOutputStream, 2, this.type_);
                }
                int i = this.startOffsetInMilliSeconds_;
                if (i != 0) {
                    codedOutputStream.writeInt32(3, i);
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.value_) ? GeneratedMessageV3.computeStringSize(1, this.value_) : 0;
                if (!GeneratedMessageV3.isStringEmpty(this.type_)) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.type_);
                }
                int i2 = this.startOffsetInMilliSeconds_;
                if (i2 != 0) {
                    iComputeStringSize += CodedOutputStream.computeInt32Size(3, i2);
                }
                int serializedSize = iComputeStringSize + getUnknownFields().getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof SpeechmarksData)) {
                    return super.equals(obj);
                }
                SpeechmarksData speechmarksData = (SpeechmarksData) obj;
                return getStartOffsetInMilliSeconds() == speechmarksData.getStartOffsetInMilliSeconds() && getType().equals(speechmarksData.getType()) && getValue().equals(speechmarksData.getValue()) && getUnknownFields().equals(speechmarksData.getUnknownFields());
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 3) * 53) + getStartOffsetInMilliSeconds()) * 37) + 2) * 53) + getType().hashCode()) * 37) + 1) * 53) + getValue().hashCode()) * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            public static SpeechmarksData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static SpeechmarksData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static SpeechmarksData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static SpeechmarksData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static SpeechmarksData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static SpeechmarksData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static SpeechmarksData parseFrom(InputStream inputStream) throws IOException {
                return (SpeechmarksData) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static SpeechmarksData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (SpeechmarksData) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static SpeechmarksData parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (SpeechmarksData) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static SpeechmarksData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (SpeechmarksData) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static SpeechmarksData parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (SpeechmarksData) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static SpeechmarksData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (SpeechmarksData) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(SpeechmarksData speechmarksData) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(speechmarksData);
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

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SpeechmarksDataOrBuilder {
                private int bitField0_;
                private int startOffsetInMilliSeconds_;
                private Object type_;
                private Object value_;

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_fieldAccessorTable.ensureFieldAccessorsInitialized(SpeechmarksData.class, Builder.class);
                }

                private Builder() {
                    this.type_ = "";
                    this.value_ = "";
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.type_ = "";
                    this.value_ = "";
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo3457clear() {
                    super.mo3457clear();
                    this.bitField0_ = 0;
                    this.startOffsetInMilliSeconds_ = 0;
                    this.type_ = "";
                    this.value_ = "";
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_descriptor;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public SpeechmarksData getDefaultInstanceForType() {
                    return SpeechmarksData.getDefaultInstance();
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public SpeechmarksData build() {
                    SpeechmarksData speechmarksDataBuildPartial = buildPartial();
                    if (speechmarksDataBuildPartial.isInitialized()) {
                        return speechmarksDataBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) speechmarksDataBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public SpeechmarksData buildPartial() {
                    SpeechmarksData speechmarksData = new SpeechmarksData(this);
                    if (this.bitField0_ != 0) {
                        buildPartial0(speechmarksData);
                    }
                    onBuilt();
                    return speechmarksData;
                }

                private void buildPartial0(SpeechmarksData speechmarksData) {
                    int i = this.bitField0_;
                    if ((i & 1) != 0) {
                        speechmarksData.startOffsetInMilliSeconds_ = this.startOffsetInMilliSeconds_;
                    }
                    if ((i & 2) != 0) {
                        speechmarksData.type_ = this.type_;
                    }
                    if ((i & 4) != 0) {
                        speechmarksData.value_ = this.value_;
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
                    if (message instanceof SpeechmarksData) {
                        return mergeFrom((SpeechmarksData) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(SpeechmarksData speechmarksData) {
                    if (speechmarksData == SpeechmarksData.getDefaultInstance()) {
                        return this;
                    }
                    if (speechmarksData.getStartOffsetInMilliSeconds() != 0) {
                        setStartOffsetInMilliSeconds(speechmarksData.getStartOffsetInMilliSeconds());
                    }
                    if (!speechmarksData.getType().isEmpty()) {
                        this.type_ = speechmarksData.type_;
                        this.bitField0_ |= 2;
                        onChanged();
                    }
                    if (!speechmarksData.getValue().isEmpty()) {
                        this.value_ = speechmarksData.value_;
                        this.bitField0_ |= 4;
                        onChanged();
                    }
                    mo3460mergeUnknownFields(speechmarksData.getUnknownFields());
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
                                    if (tag == 10) {
                                        this.value_ = codedInputStream.readStringRequireUtf8();
                                        this.bitField0_ |= 4;
                                    } else if (tag == 18) {
                                        this.type_ = codedInputStream.readStringRequireUtf8();
                                        this.bitField0_ |= 2;
                                    } else if (tag == 24) {
                                        this.startOffsetInMilliSeconds_ = codedInputStream.readInt32();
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public int getStartOffsetInMilliSeconds() {
                    return this.startOffsetInMilliSeconds_;
                }

                public Builder setStartOffsetInMilliSeconds(int i) {
                    this.startOffsetInMilliSeconds_ = i;
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder clearStartOffsetInMilliSeconds() {
                    this.bitField0_ &= -2;
                    this.startOffsetInMilliSeconds_ = 0;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public String getType() {
                    Object obj = this.type_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.type_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public ByteString getTypeBytes() {
                    Object obj = this.type_;
                    if (obj instanceof String) {
                        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                        this.type_ = byteStringCopyFromUtf8;
                        return byteStringCopyFromUtf8;
                    }
                    return (ByteString) obj;
                }

                public Builder setType(String str) {
                    str.getClass();
                    this.type_ = str;
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder clearType() {
                    this.type_ = SpeechmarksData.getDefaultInstance().getType();
                    this.bitField0_ &= -3;
                    onChanged();
                    return this;
                }

                public Builder setTypeBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.type_ = byteString;
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public String getValue() {
                    Object obj = this.value_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.value_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public ByteString getValueBytes() {
                    Object obj = this.value_;
                    if (obj instanceof String) {
                        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                        this.value_ = byteStringCopyFromUtf8;
                        return byteStringCopyFromUtf8;
                    }
                    return (ByteString) obj;
                }

                public Builder setValue(String str) {
                    str.getClass();
                    this.value_ = str;
                    this.bitField0_ |= 4;
                    onChanged();
                    return this;
                }

                public Builder clearValue() {
                    this.value_ = SpeechmarksData.getDefaultInstance().getValue();
                    this.bitField0_ &= -5;
                    onChanged();
                    return this;
                }

                public Builder setValueBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.value_ = byteString;
                    this.bitField0_ |= 4;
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

            public static SpeechmarksData getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<SpeechmarksData> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<SpeechmarksData> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public SpeechmarksData getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public int getPlayerOffsetInMilliseconds() {
            return this.playerOffsetInMilliseconds_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public List<SpeechmarksData> getSpeechmarksDataList() {
            return this.speechmarksData_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public List<? extends SpeechmarksDataOrBuilder> getSpeechmarksDataOrBuilderList() {
            return this.speechmarksData_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public int getSpeechmarksDataCount() {
            return this.speechmarksData_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public SpeechmarksData getSpeechmarksData(int i) {
            return this.speechmarksData_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public SpeechmarksDataOrBuilder getSpeechmarksDataOrBuilder(int i) {
            return this.speechmarksData_.get(i);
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
            for (int i2 = 0; i2 < this.speechmarksData_.size(); i2++) {
                codedOutputStream.writeMessage(2, this.speechmarksData_.get(i2));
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
            for (int i3 = 0; i3 < this.speechmarksData_.size(); i3++) {
                iComputeInt32Size += CodedOutputStream.computeMessageSize(2, this.speechmarksData_.get(i3));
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
            if (!(obj instanceof SpeechmarksDirectivePayloadProto)) {
                return super.equals(obj);
            }
            SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto = (SpeechmarksDirectivePayloadProto) obj;
            return getPlayerOffsetInMilliseconds() == speechmarksDirectivePayloadProto.getPlayerOffsetInMilliseconds() && getSpeechmarksDataList().equals(speechmarksDirectivePayloadProto.getSpeechmarksDataList()) && getUnknownFields().equals(speechmarksDirectivePayloadProto.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getPlayerOffsetInMilliseconds();
            if (getSpeechmarksDataCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getSpeechmarksDataList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return (SpeechmarksDirectivePayloadProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechmarksDirectivePayloadProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SpeechmarksDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SpeechmarksDirectivePayloadProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SpeechmarksDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechmarksDirectivePayloadProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SpeechmarksDirectivePayloadProto) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechmarksDirectivePayloadProto) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(speechmarksDirectivePayloadProto);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SpeechmarksDirectivePayloadProtoOrBuilder {
            private int bitField0_;
            private int playerOffsetInMilliseconds_;
            private RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> speechmarksDataBuilder_;
            private List<SpeechmarksData> speechmarksData_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(SpeechmarksDirectivePayloadProto.class, Builder.class);
            }

            private Builder() {
                this.speechmarksData_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.speechmarksData_ = Collections.EMPTY_LIST;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.playerOffsetInMilliseconds_ = 0;
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.speechmarksData_ = Collections.EMPTY_LIST;
                } else {
                    this.speechmarksData_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -3;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public SpeechmarksDirectivePayloadProto getDefaultInstanceForType() {
                return SpeechmarksDirectivePayloadProto.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SpeechmarksDirectivePayloadProto build() {
                SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProtoBuildPartial = buildPartial();
                if (speechmarksDirectivePayloadProtoBuildPartial.isInitialized()) {
                    return speechmarksDirectivePayloadProtoBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) speechmarksDirectivePayloadProtoBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SpeechmarksDirectivePayloadProto buildPartial() {
                SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto = new SpeechmarksDirectivePayloadProto(this);
                buildPartialRepeatedFields(speechmarksDirectivePayloadProto);
                if (this.bitField0_ != 0) {
                    buildPartial0(speechmarksDirectivePayloadProto);
                }
                onBuilt();
                return speechmarksDirectivePayloadProto;
            }

            private void buildPartialRepeatedFields(SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto) {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    speechmarksDirectivePayloadProto.speechmarksData_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 2) != 0) {
                    this.speechmarksData_ = Collections.unmodifiableList(this.speechmarksData_);
                    this.bitField0_ &= -3;
                }
                speechmarksDirectivePayloadProto.speechmarksData_ = this.speechmarksData_;
            }

            private void buildPartial0(SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto) {
                if ((this.bitField0_ & 1) != 0) {
                    speechmarksDirectivePayloadProto.playerOffsetInMilliseconds_ = this.playerOffsetInMilliseconds_;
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
                if (message instanceof SpeechmarksDirectivePayloadProto) {
                    return mergeFrom((SpeechmarksDirectivePayloadProto) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto) {
                if (speechmarksDirectivePayloadProto == SpeechmarksDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                if (speechmarksDirectivePayloadProto.getPlayerOffsetInMilliseconds() != 0) {
                    setPlayerOffsetInMilliseconds(speechmarksDirectivePayloadProto.getPlayerOffsetInMilliseconds());
                }
                if (this.speechmarksDataBuilder_ == null) {
                    if (!speechmarksDirectivePayloadProto.speechmarksData_.isEmpty()) {
                        if (this.speechmarksData_.isEmpty()) {
                            this.speechmarksData_ = speechmarksDirectivePayloadProto.speechmarksData_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureSpeechmarksDataIsMutable();
                            this.speechmarksData_.addAll(speechmarksDirectivePayloadProto.speechmarksData_);
                        }
                        onChanged();
                    }
                } else if (!speechmarksDirectivePayloadProto.speechmarksData_.isEmpty()) {
                    if (!this.speechmarksDataBuilder_.isEmpty()) {
                        this.speechmarksDataBuilder_.addAllMessages(speechmarksDirectivePayloadProto.speechmarksData_);
                    } else {
                        this.speechmarksDataBuilder_.dispose();
                        this.speechmarksDataBuilder_ = null;
                        this.speechmarksData_ = speechmarksDirectivePayloadProto.speechmarksData_;
                        this.bitField0_ &= -3;
                        this.speechmarksDataBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getSpeechmarksDataFieldBuilder() : null;
                    }
                }
                mo3460mergeUnknownFields(speechmarksDirectivePayloadProto.getUnknownFields());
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
                                    SpeechmarksData speechmarksData = (SpeechmarksData) codedInputStream.readMessage(SpeechmarksData.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureSpeechmarksDataIsMutable();
                                        this.speechmarksData_.add(speechmarksData);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(speechmarksData);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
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

            private void ensureSpeechmarksDataIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.speechmarksData_ = new ArrayList(this.speechmarksData_);
                    this.bitField0_ |= 2;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public List<SpeechmarksData> getSpeechmarksDataList() {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.speechmarksData_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public int getSpeechmarksDataCount() {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.speechmarksData_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public SpeechmarksData getSpeechmarksData(int i) {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.speechmarksData_.get(i);
                }
                return (SpeechmarksData) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setSpeechmarksData(int i, SpeechmarksData speechmarksData) {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    speechmarksData.getClass();
                    ensureSpeechmarksDataIsMutable();
                    this.speechmarksData_.set(i, speechmarksData);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, speechmarksData);
                return this;
            }

            public Builder setSpeechmarksData(int i, SpeechmarksData.Builder builder) {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSpeechmarksDataIsMutable();
                    this.speechmarksData_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addSpeechmarksData(SpeechmarksData speechmarksData) {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    speechmarksData.getClass();
                    ensureSpeechmarksDataIsMutable();
                    this.speechmarksData_.add(speechmarksData);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(speechmarksData);
                return this;
            }

            public Builder addSpeechmarksData(int i, SpeechmarksData speechmarksData) {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    speechmarksData.getClass();
                    ensureSpeechmarksDataIsMutable();
                    this.speechmarksData_.add(i, speechmarksData);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, speechmarksData);
                return this;
            }

            public Builder addSpeechmarksData(SpeechmarksData.Builder builder) {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSpeechmarksDataIsMutable();
                    this.speechmarksData_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addSpeechmarksData(int i, SpeechmarksData.Builder builder) {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSpeechmarksDataIsMutable();
                    this.speechmarksData_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllSpeechmarksData(Iterable<? extends SpeechmarksData> iterable) {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSpeechmarksDataIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.speechmarksData_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearSpeechmarksData() {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.speechmarksData_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -3;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeSpeechmarksData(int i) {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSpeechmarksDataIsMutable();
                    this.speechmarksData_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public SpeechmarksData.Builder getSpeechmarksDataBuilder(int i) {
                return (SpeechmarksData.Builder) getSpeechmarksDataFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public SpeechmarksDataOrBuilder getSpeechmarksDataOrBuilder(int i) {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.speechmarksData_.get(i);
                }
                return (SpeechmarksDataOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public List<? extends SpeechmarksDataOrBuilder> getSpeechmarksDataOrBuilderList() {
                RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> repeatedFieldBuilderV3 = this.speechmarksDataBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.speechmarksData_);
            }

            public SpeechmarksData.Builder addSpeechmarksDataBuilder() {
                return (SpeechmarksData.Builder) getSpeechmarksDataFieldBuilder().addBuilder(SpeechmarksData.getDefaultInstance());
            }

            public SpeechmarksData.Builder addSpeechmarksDataBuilder(int i) {
                return (SpeechmarksData.Builder) getSpeechmarksDataFieldBuilder().addBuilder(i, SpeechmarksData.getDefaultInstance());
            }

            public List<SpeechmarksData.Builder> getSpeechmarksDataBuilderList() {
                return getSpeechmarksDataFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> getSpeechmarksDataFieldBuilder() {
                if (this.speechmarksDataBuilder_ == null) {
                    this.speechmarksDataBuilder_ = new RepeatedFieldBuilderV3<>(this.speechmarksData_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    this.speechmarksData_ = null;
                }
                return this.speechmarksDataBuilder_;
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

        public static SpeechmarksDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SpeechmarksDirectivePayloadProto> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<SpeechmarksDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public SpeechmarksDirectivePayloadProto getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"PlayerOffsetInMilliseconds", "SpeechmarksData"});
        Descriptors.Descriptor descriptor3 = descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"StartOffsetInMilliSeconds", "Type", "Value"});
    }
}
