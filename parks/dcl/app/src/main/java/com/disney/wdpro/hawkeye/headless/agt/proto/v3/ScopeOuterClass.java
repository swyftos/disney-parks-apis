package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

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

/* JADX INFO: loaded from: classes4.dex */
public final class ScopeOuterClass {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u000bScope.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\"É\u0002\n\u0005Scope\u0012X\n\u000bbearerToken\u0018\u0001 \u0001(\u000b2A.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scope.BearerTokenH\u0000\u0012r\n\u0018bearerTokenWithPartition\u0018\u0002 \u0001(\u000b2N.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scope.BearerTokenWithPartitionH\u0000\u001a\u001c\n\u000bBearerToken\u0012\r\n\u0005token\u0018\u0001 \u0001(\t\u001aL\n\u0018BearerTokenWithPartition\u0012\r\n\u0005token\u0018\u0001 \u0001(\t\u0012\u0011\n\tpartition\u0018\u0002 \u0001(\t\u0012\u000e\n\u0006userId\u0018\u0003 \u0001(\tB\u0006\n\u0004typeb\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_fieldAccessorTable;

    public interface ScopeOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        Scope.BearerToken getBearerToken();

        Scope.BearerTokenOrBuilder getBearerTokenOrBuilder();

        Scope.BearerTokenWithPartition getBearerTokenWithPartition();

        Scope.BearerTokenWithPartitionOrBuilder getBearerTokenWithPartitionOrBuilder();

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

        Scope.TypeCase getTypeCase();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasBearerToken();

        boolean hasBearerTokenWithPartition();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private ScopeOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class Scope extends GeneratedMessageV3 implements ScopeOrBuilder {
        public static final int BEARERTOKENWITHPARTITION_FIELD_NUMBER = 2;
        public static final int BEARERTOKEN_FIELD_NUMBER = 1;
        private static final Scope DEFAULT_INSTANCE = new Scope();
        private static final Parser<Scope> PARSER = new AbstractParser<Scope>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.1
            @Override // com.google.protobuf.Parser
            public Scope parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Scope.newBuilder();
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
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int typeCase_;
        private Object type_;

        public interface BearerTokenOrBuilder extends MessageOrBuilder {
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

            String getToken();

            ByteString getTokenBytes();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public interface BearerTokenWithPartitionOrBuilder extends MessageOrBuilder {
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

            String getPartition();

            ByteString getPartitionBytes();

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            String getToken();

            ByteString getTokenBytes();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            String getUserId();

            ByteString getUserIdBytes();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        /* synthetic */ Scope(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
            this(builder);
        }

        private Scope(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.typeCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private Scope() {
            this.typeCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Scope();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_fieldAccessorTable.ensureFieldAccessorsInitialized(Scope.class, Builder.class);
        }

        public static final class BearerToken extends GeneratedMessageV3 implements BearerTokenOrBuilder {
            private static final BearerToken DEFAULT_INSTANCE = new BearerToken();
            private static final Parser<BearerToken> PARSER = new AbstractParser<BearerToken>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerToken.1
                @Override // com.google.protobuf.Parser
                public BearerToken parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = BearerToken.newBuilder();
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
            public static final int TOKEN_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private volatile Object token_;

            /* synthetic */ BearerToken(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
                this(builder);
            }

            private BearerToken(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.token_ = "";
                this.memoizedIsInitialized = (byte) -1;
            }

            private BearerToken() {
                this.token_ = "";
                this.memoizedIsInitialized = (byte) -1;
                this.token_ = "";
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BearerToken();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_fieldAccessorTable.ensureFieldAccessorsInitialized(BearerToken.class, Builder.class);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
            public String getToken() {
                Object obj = this.token_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.token_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
            public ByteString getTokenBytes() {
                Object obj = this.token_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.token_ = byteStringCopyFromUtf8;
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
                if (!GeneratedMessageV3.isStringEmpty(this.token_)) {
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.token_);
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeStringSize = (!GeneratedMessageV3.isStringEmpty(this.token_) ? GeneratedMessageV3.computeStringSize(1, this.token_) : 0) + getUnknownFields().getSerializedSize();
                this.memoizedSize = iComputeStringSize;
                return iComputeStringSize;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BearerToken)) {
                    return super.equals(obj);
                }
                BearerToken bearerToken = (BearerToken) obj;
                return getToken().equals(bearerToken.getToken()) && getUnknownFields().equals(bearerToken.getUnknownFields());
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getToken().hashCode()) * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            public static BearerToken parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BearerToken parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BearerToken parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BearerToken parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BearerToken parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BearerToken parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static BearerToken parseFrom(InputStream inputStream) throws IOException {
                return (BearerToken) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BearerToken parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BearerToken) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BearerToken parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BearerToken) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BearerToken parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BearerToken) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BearerToken parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BearerToken) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BearerToken parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BearerToken) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BearerToken bearerToken) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(bearerToken);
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

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BearerTokenOrBuilder {
                private int bitField0_;
                private Object token_;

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
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_fieldAccessorTable.ensureFieldAccessorsInitialized(BearerToken.class, Builder.class);
                }

                private Builder() {
                    this.token_ = "";
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.token_ = "";
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo3457clear() {
                    super.mo3457clear();
                    this.bitField0_ = 0;
                    this.token_ = "";
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_descriptor;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public BearerToken getDefaultInstanceForType() {
                    return BearerToken.getDefaultInstance();
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BearerToken build() {
                    BearerToken bearerTokenBuildPartial = buildPartial();
                    if (bearerTokenBuildPartial.isInitialized()) {
                        return bearerTokenBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) bearerTokenBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BearerToken buildPartial() {
                    BearerToken bearerToken = new BearerToken(this, null);
                    if (this.bitField0_ != 0) {
                        buildPartial0(bearerToken);
                    }
                    onBuilt();
                    return bearerToken;
                }

                private void buildPartial0(BearerToken bearerToken) {
                    if ((this.bitField0_ & 1) != 0) {
                        bearerToken.token_ = this.token_;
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
                    if (message instanceof BearerToken) {
                        return mergeFrom((BearerToken) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(BearerToken bearerToken) {
                    if (bearerToken == BearerToken.getDefaultInstance()) {
                        return this;
                    }
                    if (!bearerToken.getToken().isEmpty()) {
                        this.token_ = bearerToken.token_;
                        this.bitField0_ |= 1;
                        onChanged();
                    }
                    mo3460mergeUnknownFields(bearerToken.getUnknownFields());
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
                                        this.token_ = codedInputStream.readStringRequireUtf8();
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
                public String getToken() {
                    Object obj = this.token_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.token_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
                public ByteString getTokenBytes() {
                    Object obj = this.token_;
                    if (obj instanceof String) {
                        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                        this.token_ = byteStringCopyFromUtf8;
                        return byteStringCopyFromUtf8;
                    }
                    return (ByteString) obj;
                }

                public Builder setToken(String str) {
                    str.getClass();
                    this.token_ = str;
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder clearToken() {
                    this.token_ = BearerToken.getDefaultInstance().getToken();
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }

                public Builder setTokenBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.token_ = byteString;
                    this.bitField0_ |= 1;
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

            public static BearerToken getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<BearerToken> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BearerToken> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public BearerToken getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        public static final class BearerTokenWithPartition extends GeneratedMessageV3 implements BearerTokenWithPartitionOrBuilder {
            private static final BearerTokenWithPartition DEFAULT_INSTANCE = new BearerTokenWithPartition();
            private static final Parser<BearerTokenWithPartition> PARSER = new AbstractParser<BearerTokenWithPartition>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartition.1
                @Override // com.google.protobuf.Parser
                public BearerTokenWithPartition parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = BearerTokenWithPartition.newBuilder();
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
            public static final int PARTITION_FIELD_NUMBER = 2;
            public static final int TOKEN_FIELD_NUMBER = 1;
            public static final int USERID_FIELD_NUMBER = 3;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private volatile Object partition_;
            private volatile Object token_;
            private volatile Object userId_;

            /* synthetic */ BearerTokenWithPartition(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
                this(builder);
            }

            private BearerTokenWithPartition(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.token_ = "";
                this.partition_ = "";
                this.userId_ = "";
                this.memoizedIsInitialized = (byte) -1;
            }

            private BearerTokenWithPartition() {
                this.token_ = "";
                this.partition_ = "";
                this.userId_ = "";
                this.memoizedIsInitialized = (byte) -1;
                this.token_ = "";
                this.partition_ = "";
                this.userId_ = "";
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BearerTokenWithPartition();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_fieldAccessorTable.ensureFieldAccessorsInitialized(BearerTokenWithPartition.class, Builder.class);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public String getToken() {
                Object obj = this.token_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.token_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public ByteString getTokenBytes() {
                Object obj = this.token_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.token_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public String getPartition() {
                Object obj = this.partition_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.partition_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public ByteString getPartitionBytes() {
                Object obj = this.partition_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.partition_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public String getUserId() {
                Object obj = this.userId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.userId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public ByteString getUserIdBytes() {
                Object obj = this.userId_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.userId_ = byteStringCopyFromUtf8;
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
                if (!GeneratedMessageV3.isStringEmpty(this.token_)) {
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.token_);
                }
                if (!GeneratedMessageV3.isStringEmpty(this.partition_)) {
                    GeneratedMessageV3.writeString(codedOutputStream, 2, this.partition_);
                }
                if (!GeneratedMessageV3.isStringEmpty(this.userId_)) {
                    GeneratedMessageV3.writeString(codedOutputStream, 3, this.userId_);
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.token_) ? GeneratedMessageV3.computeStringSize(1, this.token_) : 0;
                if (!GeneratedMessageV3.isStringEmpty(this.partition_)) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.partition_);
                }
                if (!GeneratedMessageV3.isStringEmpty(this.userId_)) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.userId_);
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
                if (!(obj instanceof BearerTokenWithPartition)) {
                    return super.equals(obj);
                }
                BearerTokenWithPartition bearerTokenWithPartition = (BearerTokenWithPartition) obj;
                return getToken().equals(bearerTokenWithPartition.getToken()) && getPartition().equals(bearerTokenWithPartition.getPartition()) && getUserId().equals(bearerTokenWithPartition.getUserId()) && getUnknownFields().equals(bearerTokenWithPartition.getUnknownFields());
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getToken().hashCode()) * 37) + 2) * 53) + getPartition().hashCode()) * 37) + 3) * 53) + getUserId().hashCode()) * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            public static BearerTokenWithPartition parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BearerTokenWithPartition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BearerTokenWithPartition parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BearerTokenWithPartition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BearerTokenWithPartition parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BearerTokenWithPartition parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static BearerTokenWithPartition parseFrom(InputStream inputStream) throws IOException {
                return (BearerTokenWithPartition) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BearerTokenWithPartition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BearerTokenWithPartition) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BearerTokenWithPartition parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BearerTokenWithPartition) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BearerTokenWithPartition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BearerTokenWithPartition) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BearerTokenWithPartition parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BearerTokenWithPartition) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BearerTokenWithPartition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BearerTokenWithPartition) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BearerTokenWithPartition bearerTokenWithPartition) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(bearerTokenWithPartition);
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

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BearerTokenWithPartitionOrBuilder {
                private int bitField0_;
                private Object partition_;
                private Object token_;
                private Object userId_;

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
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_fieldAccessorTable.ensureFieldAccessorsInitialized(BearerTokenWithPartition.class, Builder.class);
                }

                private Builder() {
                    this.token_ = "";
                    this.partition_ = "";
                    this.userId_ = "";
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.token_ = "";
                    this.partition_ = "";
                    this.userId_ = "";
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo3457clear() {
                    super.mo3457clear();
                    this.bitField0_ = 0;
                    this.token_ = "";
                    this.partition_ = "";
                    this.userId_ = "";
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_descriptor;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public BearerTokenWithPartition getDefaultInstanceForType() {
                    return BearerTokenWithPartition.getDefaultInstance();
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BearerTokenWithPartition build() {
                    BearerTokenWithPartition bearerTokenWithPartitionBuildPartial = buildPartial();
                    if (bearerTokenWithPartitionBuildPartial.isInitialized()) {
                        return bearerTokenWithPartitionBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) bearerTokenWithPartitionBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BearerTokenWithPartition buildPartial() {
                    BearerTokenWithPartition bearerTokenWithPartition = new BearerTokenWithPartition(this, null);
                    if (this.bitField0_ != 0) {
                        buildPartial0(bearerTokenWithPartition);
                    }
                    onBuilt();
                    return bearerTokenWithPartition;
                }

                private void buildPartial0(BearerTokenWithPartition bearerTokenWithPartition) {
                    int i = this.bitField0_;
                    if ((i & 1) != 0) {
                        bearerTokenWithPartition.token_ = this.token_;
                    }
                    if ((i & 2) != 0) {
                        bearerTokenWithPartition.partition_ = this.partition_;
                    }
                    if ((i & 4) != 0) {
                        bearerTokenWithPartition.userId_ = this.userId_;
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
                    if (message instanceof BearerTokenWithPartition) {
                        return mergeFrom((BearerTokenWithPartition) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(BearerTokenWithPartition bearerTokenWithPartition) {
                    if (bearerTokenWithPartition == BearerTokenWithPartition.getDefaultInstance()) {
                        return this;
                    }
                    if (!bearerTokenWithPartition.getToken().isEmpty()) {
                        this.token_ = bearerTokenWithPartition.token_;
                        this.bitField0_ |= 1;
                        onChanged();
                    }
                    if (!bearerTokenWithPartition.getPartition().isEmpty()) {
                        this.partition_ = bearerTokenWithPartition.partition_;
                        this.bitField0_ |= 2;
                        onChanged();
                    }
                    if (!bearerTokenWithPartition.getUserId().isEmpty()) {
                        this.userId_ = bearerTokenWithPartition.userId_;
                        this.bitField0_ |= 4;
                        onChanged();
                    }
                    mo3460mergeUnknownFields(bearerTokenWithPartition.getUnknownFields());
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
                                        this.token_ = codedInputStream.readStringRequireUtf8();
                                        this.bitField0_ |= 1;
                                    } else if (tag == 18) {
                                        this.partition_ = codedInputStream.readStringRequireUtf8();
                                        this.bitField0_ |= 2;
                                    } else if (tag == 26) {
                                        this.userId_ = codedInputStream.readStringRequireUtf8();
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public String getToken() {
                    Object obj = this.token_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.token_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public ByteString getTokenBytes() {
                    Object obj = this.token_;
                    if (obj instanceof String) {
                        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                        this.token_ = byteStringCopyFromUtf8;
                        return byteStringCopyFromUtf8;
                    }
                    return (ByteString) obj;
                }

                public Builder setToken(String str) {
                    str.getClass();
                    this.token_ = str;
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder clearToken() {
                    this.token_ = BearerTokenWithPartition.getDefaultInstance().getToken();
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }

                public Builder setTokenBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.token_ = byteString;
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public String getPartition() {
                    Object obj = this.partition_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.partition_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public ByteString getPartitionBytes() {
                    Object obj = this.partition_;
                    if (obj instanceof String) {
                        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                        this.partition_ = byteStringCopyFromUtf8;
                        return byteStringCopyFromUtf8;
                    }
                    return (ByteString) obj;
                }

                public Builder setPartition(String str) {
                    str.getClass();
                    this.partition_ = str;
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder clearPartition() {
                    this.partition_ = BearerTokenWithPartition.getDefaultInstance().getPartition();
                    this.bitField0_ &= -3;
                    onChanged();
                    return this;
                }

                public Builder setPartitionBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.partition_ = byteString;
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public String getUserId() {
                    Object obj = this.userId_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.userId_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public ByteString getUserIdBytes() {
                    Object obj = this.userId_;
                    if (obj instanceof String) {
                        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                        this.userId_ = byteStringCopyFromUtf8;
                        return byteStringCopyFromUtf8;
                    }
                    return (ByteString) obj;
                }

                public Builder setUserId(String str) {
                    str.getClass();
                    this.userId_ = str;
                    this.bitField0_ |= 4;
                    onChanged();
                    return this;
                }

                public Builder clearUserId() {
                    this.userId_ = BearerTokenWithPartition.getDefaultInstance().getUserId();
                    this.bitField0_ &= -5;
                    onChanged();
                    return this;
                }

                public Builder setUserIdBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.userId_ = byteString;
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

            public static BearerTokenWithPartition getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<BearerTokenWithPartition> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BearerTokenWithPartition> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public BearerTokenWithPartition getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        public enum TypeCase implements Internal.EnumLite {
            BEARERTOKEN(1),
            BEARERTOKENWITHPARTITION(2),
            TYPE_NOT_SET(0);

            private final int value;

            TypeCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TypeCase valueOf(int i) {
                return forNumber(i);
            }

            public static TypeCase forNumber(int i) {
                if (i == 0) {
                    return TYPE_NOT_SET;
                }
                if (i == 1) {
                    return BEARERTOKEN;
                }
                if (i != 2) {
                    return null;
                }
                return BEARERTOKENWITHPARTITION;
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public int getNumber() {
                return this.value;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public boolean hasBearerToken() {
            return this.typeCase_ == 1;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public BearerToken getBearerToken() {
            if (this.typeCase_ == 1) {
                return (BearerToken) this.type_;
            }
            return BearerToken.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public BearerTokenOrBuilder getBearerTokenOrBuilder() {
            if (this.typeCase_ == 1) {
                return (BearerToken) this.type_;
            }
            return BearerToken.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public boolean hasBearerTokenWithPartition() {
            return this.typeCase_ == 2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public BearerTokenWithPartition getBearerTokenWithPartition() {
            if (this.typeCase_ == 2) {
                return (BearerTokenWithPartition) this.type_;
            }
            return BearerTokenWithPartition.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public BearerTokenWithPartitionOrBuilder getBearerTokenWithPartitionOrBuilder() {
            if (this.typeCase_ == 2) {
                return (BearerTokenWithPartition) this.type_;
            }
            return BearerTokenWithPartition.getDefaultInstance();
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
            if (this.typeCase_ == 1) {
                codedOutputStream.writeMessage(1, (BearerToken) this.type_);
            }
            if (this.typeCase_ == 2) {
                codedOutputStream.writeMessage(2, (BearerTokenWithPartition) this.type_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = this.typeCase_ == 1 ? CodedOutputStream.computeMessageSize(1, (BearerToken) this.type_) : 0;
            if (this.typeCase_ == 2) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, (BearerTokenWithPartition) this.type_);
            }
            int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Scope)) {
                return super.equals(obj);
            }
            Scope scope = (Scope) obj;
            if (!getTypeCase().equals(scope.getTypeCase())) {
                return false;
            }
            int i = this.typeCase_;
            if (i == 1) {
                if (!getBearerToken().equals(scope.getBearerToken())) {
                    return false;
                }
            } else if (i == 2 && !getBearerTokenWithPartition().equals(scope.getBearerTokenWithPartition())) {
                return false;
            }
            return getUnknownFields().equals(scope.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i;
            int iHashCode;
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode2 = 779 + getDescriptor().hashCode();
            int i3 = this.typeCase_;
            if (i3 == 1) {
                i = ((iHashCode2 * 37) + 1) * 53;
                iHashCode = getBearerToken().hashCode();
            } else {
                if (i3 == 2) {
                    i = ((iHashCode2 * 37) + 2) * 53;
                    iHashCode = getBearerTokenWithPartition().hashCode();
                }
                int iHashCode3 = (iHashCode2 * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode3;
                return iHashCode3;
            }
            iHashCode2 = i + iHashCode;
            int iHashCode4 = (iHashCode2 * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode4;
            return iHashCode4;
        }

        public static Scope parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Scope parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Scope parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Scope parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Scope parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Scope parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Scope parseFrom(InputStream inputStream) throws IOException {
            return (Scope) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Scope parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Scope) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Scope parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Scope) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Scope parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Scope) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Scope parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Scope) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Scope parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Scope) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Scope scope) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(scope);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ScopeOrBuilder {
            private SingleFieldBuilderV3<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> bearerTokenBuilder_;
            private SingleFieldBuilderV3<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> bearerTokenWithPartitionBuilder_;
            private int bitField0_;
            private int typeCase_;
            private Object type_;

            private void buildPartial0(Scope scope) {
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
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_fieldAccessorTable.ensureFieldAccessorsInitialized(Scope.class, Builder.class);
            }

            private Builder() {
                this.typeCase_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.typeCase_ = 0;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                SingleFieldBuilderV3<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> singleFieldBuilderV3 = this.bearerTokenBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.clear();
                }
                SingleFieldBuilderV3<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> singleFieldBuilderV4 = this.bearerTokenWithPartitionBuilder_;
                if (singleFieldBuilderV4 != null) {
                    singleFieldBuilderV4.clear();
                }
                this.typeCase_ = 0;
                this.type_ = null;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Scope getDefaultInstanceForType() {
                return Scope.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Scope build() {
                Scope scopeBuildPartial = buildPartial();
                if (scopeBuildPartial.isInitialized()) {
                    return scopeBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) scopeBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Scope buildPartial() {
                Scope scope = new Scope(this, null);
                if (this.bitField0_ != 0) {
                    buildPartial0(scope);
                }
                buildPartialOneofs(scope);
                onBuilt();
                return scope;
            }

            private void buildPartialOneofs(Scope scope) {
                SingleFieldBuilderV3<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> singleFieldBuilderV3;
                SingleFieldBuilderV3<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> singleFieldBuilderV4;
                scope.typeCase_ = this.typeCase_;
                scope.type_ = this.type_;
                if (this.typeCase_ == 1 && (singleFieldBuilderV4 = this.bearerTokenBuilder_) != null) {
                    scope.type_ = singleFieldBuilderV4.build();
                }
                if (this.typeCase_ != 2 || (singleFieldBuilderV3 = this.bearerTokenWithPartitionBuilder_) == null) {
                    return;
                }
                scope.type_ = singleFieldBuilderV3.build();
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
                if (message instanceof Scope) {
                    return mergeFrom((Scope) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Scope scope) {
                if (scope == Scope.getDefaultInstance()) {
                    return this;
                }
                int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$ScopeOuterClass$Scope$TypeCase[scope.getTypeCase().ordinal()];
                if (i == 1) {
                    mergeBearerToken(scope.getBearerToken());
                } else if (i == 2) {
                    mergeBearerTokenWithPartition(scope.getBearerTokenWithPartition());
                }
                mo3460mergeUnknownFields(scope.getUnknownFields());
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
                                    codedInputStream.readMessage(getBearerTokenFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.typeCase_ = 1;
                                } else if (tag == 18) {
                                    codedInputStream.readMessage(getBearerTokenWithPartitionFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.typeCase_ = 2;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public TypeCase getTypeCase() {
                return TypeCase.forNumber(this.typeCase_);
            }

            public Builder clearType() {
                this.typeCase_ = 0;
                this.type_ = null;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public boolean hasBearerToken() {
                return this.typeCase_ == 1;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public BearerToken getBearerToken() {
                SingleFieldBuilderV3<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> singleFieldBuilderV3 = this.bearerTokenBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.typeCase_ == 1) {
                        return (BearerToken) this.type_;
                    }
                    return BearerToken.getDefaultInstance();
                }
                if (this.typeCase_ == 1) {
                    return (BearerToken) singleFieldBuilderV3.getMessage();
                }
                return BearerToken.getDefaultInstance();
            }

            public Builder setBearerToken(BearerToken bearerToken) {
                SingleFieldBuilderV3<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> singleFieldBuilderV3 = this.bearerTokenBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bearerToken.getClass();
                    this.type_ = bearerToken;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bearerToken);
                }
                this.typeCase_ = 1;
                return this;
            }

            public Builder setBearerToken(BearerToken.Builder builder) {
                SingleFieldBuilderV3<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> singleFieldBuilderV3 = this.bearerTokenBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.type_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.typeCase_ = 1;
                return this;
            }

            public Builder mergeBearerToken(BearerToken bearerToken) {
                SingleFieldBuilderV3<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> singleFieldBuilderV3 = this.bearerTokenBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.typeCase_ == 1 && this.type_ != BearerToken.getDefaultInstance()) {
                        this.type_ = BearerToken.newBuilder((BearerToken) this.type_).mergeFrom(bearerToken).buildPartial();
                    } else {
                        this.type_ = bearerToken;
                    }
                    onChanged();
                } else if (this.typeCase_ == 1) {
                    singleFieldBuilderV3.mergeFrom(bearerToken);
                } else {
                    singleFieldBuilderV3.setMessage(bearerToken);
                }
                this.typeCase_ = 1;
                return this;
            }

            public Builder clearBearerToken() {
                SingleFieldBuilderV3<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> singleFieldBuilderV3 = this.bearerTokenBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.typeCase_ == 1) {
                        this.typeCase_ = 0;
                        this.type_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.typeCase_ == 1) {
                    this.typeCase_ = 0;
                    this.type_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public BearerToken.Builder getBearerTokenBuilder() {
                return (BearerToken.Builder) getBearerTokenFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public BearerTokenOrBuilder getBearerTokenOrBuilder() {
                SingleFieldBuilderV3<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> singleFieldBuilderV3;
                int i = this.typeCase_;
                if (i == 1 && (singleFieldBuilderV3 = this.bearerTokenBuilder_) != null) {
                    return (BearerTokenOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 1) {
                    return (BearerToken) this.type_;
                }
                return BearerToken.getDefaultInstance();
            }

            private SingleFieldBuilderV3<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> getBearerTokenFieldBuilder() {
                if (this.bearerTokenBuilder_ == null) {
                    if (this.typeCase_ != 1) {
                        this.type_ = BearerToken.getDefaultInstance();
                    }
                    this.bearerTokenBuilder_ = new SingleFieldBuilderV3<>((BearerToken) this.type_, getParentForChildren(), isClean());
                    this.type_ = null;
                }
                this.typeCase_ = 1;
                onChanged();
                return this.bearerTokenBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public boolean hasBearerTokenWithPartition() {
                return this.typeCase_ == 2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public BearerTokenWithPartition getBearerTokenWithPartition() {
                SingleFieldBuilderV3<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> singleFieldBuilderV3 = this.bearerTokenWithPartitionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.typeCase_ == 2) {
                        return (BearerTokenWithPartition) this.type_;
                    }
                    return BearerTokenWithPartition.getDefaultInstance();
                }
                if (this.typeCase_ == 2) {
                    return (BearerTokenWithPartition) singleFieldBuilderV3.getMessage();
                }
                return BearerTokenWithPartition.getDefaultInstance();
            }

            public Builder setBearerTokenWithPartition(BearerTokenWithPartition bearerTokenWithPartition) {
                SingleFieldBuilderV3<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> singleFieldBuilderV3 = this.bearerTokenWithPartitionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bearerTokenWithPartition.getClass();
                    this.type_ = bearerTokenWithPartition;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bearerTokenWithPartition);
                }
                this.typeCase_ = 2;
                return this;
            }

            public Builder setBearerTokenWithPartition(BearerTokenWithPartition.Builder builder) {
                SingleFieldBuilderV3<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> singleFieldBuilderV3 = this.bearerTokenWithPartitionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.type_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.typeCase_ = 2;
                return this;
            }

            public Builder mergeBearerTokenWithPartition(BearerTokenWithPartition bearerTokenWithPartition) {
                SingleFieldBuilderV3<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> singleFieldBuilderV3 = this.bearerTokenWithPartitionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.typeCase_ == 2 && this.type_ != BearerTokenWithPartition.getDefaultInstance()) {
                        this.type_ = BearerTokenWithPartition.newBuilder((BearerTokenWithPartition) this.type_).mergeFrom(bearerTokenWithPartition).buildPartial();
                    } else {
                        this.type_ = bearerTokenWithPartition;
                    }
                    onChanged();
                } else if (this.typeCase_ == 2) {
                    singleFieldBuilderV3.mergeFrom(bearerTokenWithPartition);
                } else {
                    singleFieldBuilderV3.setMessage(bearerTokenWithPartition);
                }
                this.typeCase_ = 2;
                return this;
            }

            public Builder clearBearerTokenWithPartition() {
                SingleFieldBuilderV3<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> singleFieldBuilderV3 = this.bearerTokenWithPartitionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.typeCase_ == 2) {
                        this.typeCase_ = 0;
                        this.type_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.typeCase_ == 2) {
                    this.typeCase_ = 0;
                    this.type_ = null;
                }
                singleFieldBuilderV3.clear();
                return this;
            }

            public BearerTokenWithPartition.Builder getBearerTokenWithPartitionBuilder() {
                return (BearerTokenWithPartition.Builder) getBearerTokenWithPartitionFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public BearerTokenWithPartitionOrBuilder getBearerTokenWithPartitionOrBuilder() {
                SingleFieldBuilderV3<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> singleFieldBuilderV3;
                int i = this.typeCase_;
                if (i == 2 && (singleFieldBuilderV3 = this.bearerTokenWithPartitionBuilder_) != null) {
                    return (BearerTokenWithPartitionOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                if (i == 2) {
                    return (BearerTokenWithPartition) this.type_;
                }
                return BearerTokenWithPartition.getDefaultInstance();
            }

            private SingleFieldBuilderV3<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> getBearerTokenWithPartitionFieldBuilder() {
                if (this.bearerTokenWithPartitionBuilder_ == null) {
                    if (this.typeCase_ != 2) {
                        this.type_ = BearerTokenWithPartition.getDefaultInstance();
                    }
                    this.bearerTokenWithPartitionBuilder_ = new SingleFieldBuilderV3<>((BearerTokenWithPartition) this.type_, getParentForChildren(), isClean());
                    this.type_ = null;
                }
                this.typeCase_ = 2;
                onChanged();
                return this.bearerTokenWithPartitionBuilder_;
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

        public static Scope getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Scope> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Scope> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public Scope getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$ScopeOuterClass$Scope$TypeCase;

        static {
            int[] iArr = new int[Scope.TypeCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$ScopeOuterClass$Scope$TypeCase = iArr;
            try {
                iArr[Scope.TypeCase.BEARERTOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$ScopeOuterClass$Scope$TypeCase[Scope.TypeCase.BEARERTOKENWITHPARTITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$ScopeOuterClass$Scope$TypeCase[Scope.TypeCase.TYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"BearerToken", "BearerTokenWithPartition", "Type"});
        Descriptors.Descriptor descriptor3 = descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Token"});
        Descriptors.Descriptor descriptor4 = descriptor2.getNestedTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Token", "Partition", "UserId"});
    }
}
