package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.AbstractMessage;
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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class EnvelopeOuterClass {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u000eEnvelope.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\u001a\fHeader.proto\u001a\u000eEndpoint.proto\u001a\rContext.proto\"ù\u0001\n\bEnvelope\u0012F\n\u0006header\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Header\u0012J\n\bendpoint\u0018\u0002 \u0001(\u000b28.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Endpoint\u0012\u000f\n\u0007payload\u0018\u0003 \u0001(\f\u0012H\n\u0007context\u0018\u0004 \u0001(\u000b27.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Contextb\u0006proto3"}, new Descriptors.FileDescriptor[]{HeaderOuterClass.getDescriptor(), EndpointOuterClass.getDescriptor(), ContextOuterClass.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_fieldAccessorTable;

    public interface EnvelopeOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        ContextOuterClass.Context getContext();

        ContextOuterClass.ContextOrBuilder getContextOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        EndpointOuterClass.Endpoint getEndpoint();

        EndpointOuterClass.EndpointOrBuilder getEndpointOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        HeaderOuterClass.Header getHeader();

        HeaderOuterClass.HeaderOrBuilder getHeaderOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        ByteString getPayload();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasContext();

        boolean hasEndpoint();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        boolean hasHeader();

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private EnvelopeOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class Envelope extends GeneratedMessageV3 implements EnvelopeOrBuilder {
        public static final int CONTEXT_FIELD_NUMBER = 4;
        public static final int ENDPOINT_FIELD_NUMBER = 2;
        public static final int HEADER_FIELD_NUMBER = 1;
        public static final int PAYLOAD_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private ContextOuterClass.Context context_;
        private EndpointOuterClass.Endpoint endpoint_;
        private HeaderOuterClass.Header header_;
        private byte memoizedIsInitialized;
        private ByteString payload_;
        private static final Envelope DEFAULT_INSTANCE = new Envelope();
        private static final Parser<Envelope> PARSER = new AbstractParser<Envelope>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.Envelope.1
            @Override // com.google.protobuf.Parser
            public Envelope parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Envelope.newBuilder();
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

        private Envelope(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.payload_ = ByteString.EMPTY;
            this.memoizedIsInitialized = (byte) -1;
        }

        private Envelope() {
            ByteString byteString = ByteString.EMPTY;
            this.memoizedIsInitialized = (byte) -1;
            this.payload_ = byteString;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Envelope();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_fieldAccessorTable.ensureFieldAccessorsInitialized(Envelope.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public boolean hasHeader() {
            return this.header_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public HeaderOuterClass.Header getHeader() {
            HeaderOuterClass.Header header = this.header_;
            return header == null ? HeaderOuterClass.Header.getDefaultInstance() : header;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public HeaderOuterClass.HeaderOrBuilder getHeaderOrBuilder() {
            HeaderOuterClass.Header header = this.header_;
            return header == null ? HeaderOuterClass.Header.getDefaultInstance() : header;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public boolean hasEndpoint() {
            return this.endpoint_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public EndpointOuterClass.Endpoint getEndpoint() {
            EndpointOuterClass.Endpoint endpoint = this.endpoint_;
            return endpoint == null ? EndpointOuterClass.Endpoint.getDefaultInstance() : endpoint;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public EndpointOuterClass.EndpointOrBuilder getEndpointOrBuilder() {
            EndpointOuterClass.Endpoint endpoint = this.endpoint_;
            return endpoint == null ? EndpointOuterClass.Endpoint.getDefaultInstance() : endpoint;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public ByteString getPayload() {
            return this.payload_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public boolean hasContext() {
            return this.context_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public ContextOuterClass.Context getContext() {
            ContextOuterClass.Context context = this.context_;
            return context == null ? ContextOuterClass.Context.getDefaultInstance() : context;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public ContextOuterClass.ContextOrBuilder getContextOrBuilder() {
            ContextOuterClass.Context context = this.context_;
            return context == null ? ContextOuterClass.Context.getDefaultInstance() : context;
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
            if (this.header_ != null) {
                codedOutputStream.writeMessage(1, getHeader());
            }
            if (this.endpoint_ != null) {
                codedOutputStream.writeMessage(2, getEndpoint());
            }
            if (!this.payload_.isEmpty()) {
                codedOutputStream.writeBytes(3, this.payload_);
            }
            if (this.context_ != null) {
                codedOutputStream.writeMessage(4, getContext());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = this.header_ != null ? CodedOutputStream.computeMessageSize(1, getHeader()) : 0;
            if (this.endpoint_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getEndpoint());
            }
            if (!this.payload_.isEmpty()) {
                iComputeMessageSize += CodedOutputStream.computeBytesSize(3, this.payload_);
            }
            if (this.context_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(4, getContext());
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
            if (!(obj instanceof Envelope)) {
                return super.equals(obj);
            }
            Envelope envelope = (Envelope) obj;
            if (hasHeader() != envelope.hasHeader()) {
                return false;
            }
            if ((hasHeader() && !getHeader().equals(envelope.getHeader())) || hasEndpoint() != envelope.hasEndpoint()) {
                return false;
            }
            if ((!hasEndpoint() || getEndpoint().equals(envelope.getEndpoint())) && getPayload().equals(envelope.getPayload()) && hasContext() == envelope.hasContext()) {
                return (!hasContext() || getContext().equals(envelope.getContext())) && getUnknownFields().equals(envelope.getUnknownFields());
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasHeader()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getHeader().hashCode();
            }
            if (hasEndpoint()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getEndpoint().hashCode();
            }
            int iHashCode2 = (((iHashCode * 37) + 3) * 53) + getPayload().hashCode();
            if (hasContext()) {
                iHashCode2 = (((iHashCode2 * 37) + 4) * 53) + getContext().hashCode();
            }
            int iHashCode3 = (iHashCode2 * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        public static Envelope parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Envelope parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Envelope parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Envelope parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Envelope parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Envelope parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Envelope parseFrom(InputStream inputStream) throws IOException {
            return (Envelope) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Envelope parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Envelope) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Envelope parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Envelope) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Envelope parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Envelope) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Envelope parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Envelope) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Envelope parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Envelope) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Envelope envelope) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(envelope);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements EnvelopeOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> contextBuilder_;
            private ContextOuterClass.Context context_;
            private SingleFieldBuilderV3<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> endpointBuilder_;
            private EndpointOuterClass.Endpoint endpoint_;
            private SingleFieldBuilderV3<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> headerBuilder_;
            private HeaderOuterClass.Header header_;
            private ByteString payload_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_fieldAccessorTable.ensureFieldAccessorsInitialized(Envelope.class, Builder.class);
            }

            private Builder() {
                this.payload_ = ByteString.EMPTY;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.payload_ = ByteString.EMPTY;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.header_ = null;
                SingleFieldBuilderV3<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> singleFieldBuilderV3 = this.headerBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.headerBuilder_ = null;
                }
                this.endpoint_ = null;
                SingleFieldBuilderV3<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> singleFieldBuilderV4 = this.endpointBuilder_;
                if (singleFieldBuilderV4 != null) {
                    singleFieldBuilderV4.dispose();
                    this.endpointBuilder_ = null;
                }
                this.payload_ = ByteString.EMPTY;
                this.context_ = null;
                SingleFieldBuilderV3<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> singleFieldBuilderV5 = this.contextBuilder_;
                if (singleFieldBuilderV5 != null) {
                    singleFieldBuilderV5.dispose();
                    this.contextBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Envelope getDefaultInstanceForType() {
                return Envelope.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Envelope build() {
                Envelope envelopeBuildPartial = buildPartial();
                if (envelopeBuildPartial.isInitialized()) {
                    return envelopeBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) envelopeBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Envelope buildPartial() {
                Envelope envelope = new Envelope(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(envelope);
                }
                onBuilt();
                return envelope;
            }

            private void buildPartial0(Envelope envelope) {
                ContextOuterClass.Context context;
                EndpointOuterClass.Endpoint endpoint;
                HeaderOuterClass.Header header;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    SingleFieldBuilderV3<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> singleFieldBuilderV3 = this.headerBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        header = this.header_;
                    } else {
                        header = (HeaderOuterClass.Header) singleFieldBuilderV3.build();
                    }
                    envelope.header_ = header;
                }
                if ((i & 2) != 0) {
                    SingleFieldBuilderV3<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> singleFieldBuilderV4 = this.endpointBuilder_;
                    if (singleFieldBuilderV4 == null) {
                        endpoint = this.endpoint_;
                    } else {
                        endpoint = (EndpointOuterClass.Endpoint) singleFieldBuilderV4.build();
                    }
                    envelope.endpoint_ = endpoint;
                }
                if ((i & 4) != 0) {
                    envelope.payload_ = this.payload_;
                }
                if ((i & 8) != 0) {
                    SingleFieldBuilderV3<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> singleFieldBuilderV5 = this.contextBuilder_;
                    if (singleFieldBuilderV5 == null) {
                        context = this.context_;
                    } else {
                        context = (ContextOuterClass.Context) singleFieldBuilderV5.build();
                    }
                    envelope.context_ = context;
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
                if (message instanceof Envelope) {
                    return mergeFrom((Envelope) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Envelope envelope) {
                if (envelope == Envelope.getDefaultInstance()) {
                    return this;
                }
                if (envelope.hasHeader()) {
                    mergeHeader(envelope.getHeader());
                }
                if (envelope.hasEndpoint()) {
                    mergeEndpoint(envelope.getEndpoint());
                }
                if (envelope.getPayload() != ByteString.EMPTY) {
                    setPayload(envelope.getPayload());
                }
                if (envelope.hasContext()) {
                    mergeContext(envelope.getContext());
                }
                mo3460mergeUnknownFields(envelope.getUnknownFields());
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
                                    codedInputStream.readMessage(getHeaderFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    codedInputStream.readMessage(getEndpointFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    this.payload_ = codedInputStream.readBytes();
                                    this.bitField0_ |= 4;
                                } else if (tag == 34) {
                                    codedInputStream.readMessage(getContextFieldBuilder().getBuilder(), extensionRegistryLite);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public boolean hasHeader() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public HeaderOuterClass.Header getHeader() {
                SingleFieldBuilderV3<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> singleFieldBuilderV3 = this.headerBuilder_;
                if (singleFieldBuilderV3 == null) {
                    HeaderOuterClass.Header header = this.header_;
                    return header == null ? HeaderOuterClass.Header.getDefaultInstance() : header;
                }
                return (HeaderOuterClass.Header) singleFieldBuilderV3.getMessage();
            }

            public Builder setHeader(HeaderOuterClass.Header header) {
                SingleFieldBuilderV3<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> singleFieldBuilderV3 = this.headerBuilder_;
                if (singleFieldBuilderV3 == null) {
                    header.getClass();
                    this.header_ = header;
                } else {
                    singleFieldBuilderV3.setMessage(header);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setHeader(HeaderOuterClass.Header.Builder builder) {
                SingleFieldBuilderV3<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> singleFieldBuilderV3 = this.headerBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.header_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeHeader(HeaderOuterClass.Header header) {
                HeaderOuterClass.Header header2;
                SingleFieldBuilderV3<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> singleFieldBuilderV3 = this.headerBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (header2 = this.header_) != null && header2 != HeaderOuterClass.Header.getDefaultInstance()) {
                        getHeaderBuilder().mergeFrom(header);
                    } else {
                        this.header_ = header;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(header);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearHeader() {
                this.bitField0_ &= -2;
                this.header_ = null;
                SingleFieldBuilderV3<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> singleFieldBuilderV3 = this.headerBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.headerBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public HeaderOuterClass.Header.Builder getHeaderBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (HeaderOuterClass.Header.Builder) getHeaderFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public HeaderOuterClass.HeaderOrBuilder getHeaderOrBuilder() {
                SingleFieldBuilderV3<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> singleFieldBuilderV3 = this.headerBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (HeaderOuterClass.HeaderOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                HeaderOuterClass.Header header = this.header_;
                return header == null ? HeaderOuterClass.Header.getDefaultInstance() : header;
            }

            private SingleFieldBuilderV3<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> getHeaderFieldBuilder() {
                if (this.headerBuilder_ == null) {
                    this.headerBuilder_ = new SingleFieldBuilderV3<>(getHeader(), getParentForChildren(), isClean());
                    this.header_ = null;
                }
                return this.headerBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public boolean hasEndpoint() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public EndpointOuterClass.Endpoint getEndpoint() {
                SingleFieldBuilderV3<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> singleFieldBuilderV3 = this.endpointBuilder_;
                if (singleFieldBuilderV3 == null) {
                    EndpointOuterClass.Endpoint endpoint = this.endpoint_;
                    return endpoint == null ? EndpointOuterClass.Endpoint.getDefaultInstance() : endpoint;
                }
                return (EndpointOuterClass.Endpoint) singleFieldBuilderV3.getMessage();
            }

            public Builder setEndpoint(EndpointOuterClass.Endpoint endpoint) {
                SingleFieldBuilderV3<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> singleFieldBuilderV3 = this.endpointBuilder_;
                if (singleFieldBuilderV3 == null) {
                    endpoint.getClass();
                    this.endpoint_ = endpoint;
                } else {
                    singleFieldBuilderV3.setMessage(endpoint);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setEndpoint(EndpointOuterClass.Endpoint.Builder builder) {
                SingleFieldBuilderV3<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> singleFieldBuilderV3 = this.endpointBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.endpoint_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder mergeEndpoint(EndpointOuterClass.Endpoint endpoint) {
                EndpointOuterClass.Endpoint endpoint2;
                SingleFieldBuilderV3<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> singleFieldBuilderV3 = this.endpointBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 2) != 0 && (endpoint2 = this.endpoint_) != null && endpoint2 != EndpointOuterClass.Endpoint.getDefaultInstance()) {
                        getEndpointBuilder().mergeFrom(endpoint);
                    } else {
                        this.endpoint_ = endpoint;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(endpoint);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearEndpoint() {
                this.bitField0_ &= -3;
                this.endpoint_ = null;
                SingleFieldBuilderV3<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> singleFieldBuilderV3 = this.endpointBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.endpointBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public EndpointOuterClass.Endpoint.Builder getEndpointBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return (EndpointOuterClass.Endpoint.Builder) getEndpointFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public EndpointOuterClass.EndpointOrBuilder getEndpointOrBuilder() {
                SingleFieldBuilderV3<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> singleFieldBuilderV3 = this.endpointBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (EndpointOuterClass.EndpointOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                EndpointOuterClass.Endpoint endpoint = this.endpoint_;
                return endpoint == null ? EndpointOuterClass.Endpoint.getDefaultInstance() : endpoint;
            }

            private SingleFieldBuilderV3<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> getEndpointFieldBuilder() {
                if (this.endpointBuilder_ == null) {
                    this.endpointBuilder_ = new SingleFieldBuilderV3<>(getEndpoint(), getParentForChildren(), isClean());
                    this.endpoint_ = null;
                }
                return this.endpointBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public ByteString getPayload() {
                return this.payload_;
            }

            public Builder setPayload(ByteString byteString) {
                byteString.getClass();
                this.payload_ = byteString;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearPayload() {
                this.bitField0_ &= -5;
                this.payload_ = Envelope.getDefaultInstance().getPayload();
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public boolean hasContext() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public ContextOuterClass.Context getContext() {
                SingleFieldBuilderV3<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> singleFieldBuilderV3 = this.contextBuilder_;
                if (singleFieldBuilderV3 == null) {
                    ContextOuterClass.Context context = this.context_;
                    return context == null ? ContextOuterClass.Context.getDefaultInstance() : context;
                }
                return (ContextOuterClass.Context) singleFieldBuilderV3.getMessage();
            }

            public Builder setContext(ContextOuterClass.Context context) {
                SingleFieldBuilderV3<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> singleFieldBuilderV3 = this.contextBuilder_;
                if (singleFieldBuilderV3 == null) {
                    context.getClass();
                    this.context_ = context;
                } else {
                    singleFieldBuilderV3.setMessage(context);
                }
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder setContext(ContextOuterClass.Context.Builder builder) {
                SingleFieldBuilderV3<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> singleFieldBuilderV3 = this.contextBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.context_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder mergeContext(ContextOuterClass.Context context) {
                ContextOuterClass.Context context2;
                SingleFieldBuilderV3<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> singleFieldBuilderV3 = this.contextBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 8) != 0 && (context2 = this.context_) != null && context2 != ContextOuterClass.Context.getDefaultInstance()) {
                        getContextBuilder().mergeFrom(context);
                    } else {
                        this.context_ = context;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(context);
                }
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearContext() {
                this.bitField0_ &= -9;
                this.context_ = null;
                SingleFieldBuilderV3<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> singleFieldBuilderV3 = this.contextBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.contextBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public ContextOuterClass.Context.Builder getContextBuilder() {
                this.bitField0_ |= 8;
                onChanged();
                return (ContextOuterClass.Context.Builder) getContextFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public ContextOuterClass.ContextOrBuilder getContextOrBuilder() {
                SingleFieldBuilderV3<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> singleFieldBuilderV3 = this.contextBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (ContextOuterClass.ContextOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                ContextOuterClass.Context context = this.context_;
                return context == null ? ContextOuterClass.Context.getDefaultInstance() : context;
            }

            private SingleFieldBuilderV3<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> getContextFieldBuilder() {
                if (this.contextBuilder_ == null) {
                    this.contextBuilder_ = new SingleFieldBuilderV3<>(getContext(), getParentForChildren(), isClean());
                    this.context_ = null;
                }
                return this.contextBuilder_;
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

        public static Envelope getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Envelope> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Envelope> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public Envelope getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Header", "Endpoint", "Payload", "Context"});
        HeaderOuterClass.getDescriptor();
        EndpointOuterClass.getDescriptor();
        ContextOuterClass.getDescriptor();
    }
}
