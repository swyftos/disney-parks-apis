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
public final class EnvelopeOuterClass {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u000eEnvelope.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\u001a\fHeader.proto\u001a\u000eEndpoint.proto\u001a\rContext.proto\"ù\u0001\n\bEnvelope\u0012F\n\u0006header\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Header\u0012J\n\bendpoint\u0018\u0002 \u0001(\u000b28.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Endpoint\u0012\u000f\n\u0007payload\u0018\u0003 \u0001(\f\u0012H\n\u0007context\u0018\u0004 \u0001(\u000b27.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Contextb\u0006proto3"}, new Descriptors.FileDescriptor[]{HeaderOuterClass.getDescriptor(), EndpointOuterClass.getDescriptor(), ContextOuterClass.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_fieldAccessorTable;

    public interface EnvelopeOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        ContextOuterClass.Context getContext();

        ContextOuterClass.ContextOrBuilder getContextOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo9043getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo9043getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        EndpointOuterClass.Endpoint getEndpoint();

        EndpointOuterClass.EndpointOrBuilder getEndpointOrBuilder();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        HeaderOuterClass.Header getHeader();

        HeaderOuterClass.HeaderOrBuilder getHeaderOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        ByteString getPayload();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasContext();

        boolean hasEndpoint();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        boolean hasHeader();

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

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
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public Envelope m9049parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Envelope.newBuilder();
                try {
                    builderNewBuilder.m9076mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m9055buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m9055buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m9055buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m9055buildPartial());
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

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Envelope();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
        }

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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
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

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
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
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Envelope)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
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

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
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
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        public static Envelope parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Envelope) PARSER.parseFrom(byteBuffer);
        }

        public static Envelope parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Envelope) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Envelope parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Envelope) PARSER.parseFrom(byteString);
        }

        public static Envelope parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Envelope) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Envelope parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Envelope) PARSER.parseFrom(bArr);
        }

        public static Envelope parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Envelope) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Envelope parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Envelope parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Envelope parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Envelope parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Envelope parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Envelope parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9046newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9048toBuilder();
        }

        public static Builder newBuilder(Envelope envelope) {
            return DEFAULT_INSTANCE.m9048toBuilder().mergeFrom(envelope);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9048toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m9045newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
            }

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

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9059clear() {
                super.clear();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Envelope mo9043getDefaultInstanceForType() {
                return Envelope.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Envelope m9053build() throws UninitializedMessageException {
                Envelope envelopeM9055buildPartial = m9055buildPartial();
                if (envelopeM9055buildPartial.isInitialized()) {
                    return envelopeM9055buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(envelopeM9055buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Envelope m9055buildPartial() {
                Envelope envelope = new Envelope(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(envelope);
                }
                onBuilt();
                return envelope;
            }

            private void buildPartial0(Envelope envelope) {
                ContextOuterClass.Context contextBuild;
                EndpointOuterClass.Endpoint endpointBuild;
                HeaderOuterClass.Header headerBuild;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    SingleFieldBuilderV3<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> singleFieldBuilderV3 = this.headerBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        headerBuild = this.header_;
                    } else {
                        headerBuild = singleFieldBuilderV3.build();
                    }
                    envelope.header_ = headerBuild;
                }
                if ((i & 2) != 0) {
                    SingleFieldBuilderV3<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> singleFieldBuilderV4 = this.endpointBuilder_;
                    if (singleFieldBuilderV4 == null) {
                        endpointBuild = this.endpoint_;
                    } else {
                        endpointBuild = singleFieldBuilderV4.build();
                    }
                    envelope.endpoint_ = endpointBuild;
                }
                if ((i & 4) != 0) {
                    envelope.payload_ = this.payload_;
                }
                if ((i & 8) != 0) {
                    SingleFieldBuilderV3<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> singleFieldBuilderV5 = this.contextBuilder_;
                    if (singleFieldBuilderV5 == null) {
                        contextBuild = this.context_;
                    } else {
                        contextBuild = singleFieldBuilderV5.build();
                    }
                    envelope.context_ = contextBuild;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9070clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9081setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9061clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9064clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9083setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9051addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9075mergeFrom(Message message) {
                if (message instanceof Envelope) {
                    return mergeFrom((Envelope) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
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
                m9079mergeUnknownFields(envelope.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9076mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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
                return singleFieldBuilderV3.getMessage();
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
                    this.header_ = builder.m9098build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m9098build());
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
                return getHeaderFieldBuilder().getBuilder();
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
                return singleFieldBuilderV3.getMessage();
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
                    this.endpoint_ = builder.m9008build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m9008build());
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
                return getEndpointFieldBuilder().getBuilder();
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
                return singleFieldBuilderV3.getMessage();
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
                    this.context_ = builder.m8963build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m8963build());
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
                return getContextFieldBuilder().getBuilder();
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

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9085setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9079mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static Envelope getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Envelope> parser() {
            return PARSER;
        }

        public Parser<Envelope> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Envelope mo9043getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Header", "Endpoint", "Payload", "Context"});
        HeaderOuterClass.getDescriptor();
        EndpointOuterClass.getDescriptor();
        ContextOuterClass.getDescriptor();
    }
}
