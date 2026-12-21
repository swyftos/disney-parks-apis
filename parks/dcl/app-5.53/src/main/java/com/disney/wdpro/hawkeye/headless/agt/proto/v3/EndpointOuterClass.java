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
import com.google.protobuf.MapEntry;
import com.google.protobuf.MapField;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class EndpointOuterClass {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u000eEndpoint.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\u001a\u000bScope.proto\"á\u0001\n\bEndpoint\u0012\n\n\u0002id\u0018\u0001 \u0001(\t\u0012D\n\u0005scope\u0018\u0002 \u0001(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scope\u0012T\n\u0006cookie\u0018\u0003 \u0003(\u000b2D.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Endpoint.CookieEntry\u001a-\n\u000bCookieEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\t:\u00028\u0001b\u0006proto3"}, new Descriptors.FileDescriptor[]{ScopeOuterClass.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_CookieEntry_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_CookieEntry_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_fieldAccessorTable;

    public interface EndpointOrBuilder extends MessageOrBuilder {
        boolean containsCookie(String str);

        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        @Deprecated
        Map<String, String> getCookie();

        int getCookieCount();

        Map<String, String> getCookieMap();

        String getCookieOrDefault(String str, String str2);

        String getCookieOrThrow(String str);

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo8998getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo8998getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        String getId();

        ByteString getIdBytes();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        ScopeOuterClass.Scope getScope();

        ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasScope();

        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private EndpointOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class Endpoint extends GeneratedMessageV3 implements EndpointOrBuilder {
        public static final int COOKIE_FIELD_NUMBER = 3;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int SCOPE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private MapField<String, String> cookie_;
        private volatile Object id_;
        private byte memoizedIsInitialized;
        private ScopeOuterClass.Scope scope_;
        private static final Endpoint DEFAULT_INSTANCE = new Endpoint();
        private static final Parser<Endpoint> PARSER = new AbstractParser<Endpoint>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.Endpoint.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public Endpoint m9004parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Endpoint.newBuilder();
                try {
                    builderNewBuilder.m9031mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m9010buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m9010buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m9010buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m9010buildPartial());
                }
            }
        };

        private Endpoint(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.id_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private Endpoint() {
            this.id_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.id_ = "";
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Endpoint();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_descriptor;
        }

        protected MapField internalGetMapField(int i) {
            if (i == 3) {
                return internalGetCookie();
            }
            throw new RuntimeException("Invalid map field number: " + i);
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_fieldAccessorTable.ensureFieldAccessorsInitialized(Endpoint.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public String getId() {
            Object obj = this.id_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.id_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public ByteString getIdBytes() {
            Object obj = this.id_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.id_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public boolean hasScope() {
            return this.scope_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public ScopeOuterClass.Scope getScope() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
        }

        private static final class CookieDefaultEntryHolder {
            static final MapEntry<String, String> defaultEntry;

            private CookieDefaultEntryHolder() {
            }

            static {
                Descriptors.Descriptor descriptor = EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_CookieEntry_descriptor;
                WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
                defaultEntry = MapEntry.newDefaultInstance(descriptor, fieldType, "", fieldType, "");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public MapField<String, String> internalGetCookie() {
            MapField<String, String> mapField = this.cookie_;
            return mapField == null ? MapField.emptyMapField(CookieDefaultEntryHolder.defaultEntry) : mapField;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public int getCookieCount() {
            return internalGetCookie().getMap().size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public boolean containsCookie(String str) {
            if (str == null) {
                throw new NullPointerException("map key");
            }
            return internalGetCookie().getMap().containsKey(str);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        @Deprecated
        public Map<String, String> getCookie() {
            return getCookieMap();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public Map<String, String> getCookieMap() {
            return internalGetCookie().getMap();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public String getCookieOrDefault(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("map key");
            }
            Map map = internalGetCookie().getMap();
            return map.containsKey(str) ? (String) map.get(str) : str2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public String getCookieOrThrow(String str) {
            if (str == null) {
                throw new NullPointerException("map key");
            }
            Map map = internalGetCookie().getMap();
            if (!map.containsKey(str)) {
                throw new IllegalArgumentException();
            }
            return (String) map.get(str);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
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
            if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.id_);
            }
            if (this.scope_ != null) {
                codedOutputStream.writeMessage(2, getScope());
            }
            GeneratedMessageV3.serializeStringMapTo(codedOutputStream, internalGetCookie(), CookieDefaultEntryHolder.defaultEntry, 3);
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.id_) ? GeneratedMessageV3.computeStringSize(1, this.id_) : 0;
            if (this.scope_ != null) {
                iComputeStringSize += CodedOutputStream.computeMessageSize(2, getScope());
            }
            for (Map.Entry entry : internalGetCookie().getMap().entrySet()) {
                iComputeStringSize += CodedOutputStream.computeMessageSize(3, CookieDefaultEntryHolder.defaultEntry.newBuilderForType().setKey((String) entry.getKey()).setValue((String) entry.getValue()).build());
            }
            int serializedSize = iComputeStringSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Endpoint)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            Endpoint endpoint = (Endpoint) obj;
            if (getId().equals(endpoint.getId()) && hasScope() == endpoint.hasScope()) {
                return (!hasScope() || getScope().equals(endpoint.getScope())) && internalGetCookie().equals(endpoint.internalGetCookie()) && getUnknownFields().equals(endpoint.getUnknownFields());
            }
            return false;
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getId().hashCode();
            if (hasScope()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getScope().hashCode();
            }
            if (!internalGetCookie().getMap().isEmpty()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + internalGetCookie().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static Endpoint parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Endpoint) PARSER.parseFrom(byteBuffer);
        }

        public static Endpoint parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Endpoint) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Endpoint parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Endpoint) PARSER.parseFrom(byteString);
        }

        public static Endpoint parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Endpoint) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Endpoint parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Endpoint) PARSER.parseFrom(bArr);
        }

        public static Endpoint parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Endpoint) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Endpoint parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Endpoint parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Endpoint parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Endpoint parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Endpoint parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Endpoint parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9001newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9003toBuilder();
        }

        public static Builder newBuilder(Endpoint endpoint) {
            return DEFAULT_INSTANCE.m9003toBuilder().mergeFrom(endpoint);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9003toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m9000newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements EndpointOrBuilder {
            private int bitField0_;
            private MapField<String, String> cookie_;
            private Object id_;
            private SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> scopeBuilder_;
            private ScopeOuterClass.Scope scope_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_descriptor;
            }

            protected MapField internalGetMapField(int i) {
                if (i == 3) {
                    return internalGetCookie();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            protected MapField internalGetMutableMapField(int i) {
                if (i == 3) {
                    return internalGetMutableCookie();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_fieldAccessorTable.ensureFieldAccessorsInitialized(Endpoint.class, Builder.class);
            }

            private Builder() {
                this.id_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.id_ = "";
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9014clear() {
                super.clear();
                this.bitField0_ = 0;
                this.id_ = "";
                this.scope_ = null;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.scopeBuilder_ = null;
                }
                internalGetMutableCookie().clear();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Endpoint mo8998getDefaultInstanceForType() {
                return Endpoint.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Endpoint m9008build() throws UninitializedMessageException {
                Endpoint endpointM9010buildPartial = m9010buildPartial();
                if (endpointM9010buildPartial.isInitialized()) {
                    return endpointM9010buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(endpointM9010buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Endpoint m9010buildPartial() {
                Endpoint endpoint = new Endpoint(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(endpoint);
                }
                onBuilt();
                return endpoint;
            }

            private void buildPartial0(Endpoint endpoint) {
                ScopeOuterClass.Scope scopeBuild;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    endpoint.id_ = this.id_;
                }
                if ((i & 2) != 0) {
                    SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        scopeBuild = this.scope_;
                    } else {
                        scopeBuild = singleFieldBuilderV3.build();
                    }
                    endpoint.scope_ = scopeBuild;
                }
                if ((i & 4) != 0) {
                    endpoint.cookie_ = internalGetCookie();
                    endpoint.cookie_.makeImmutable();
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9025clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9036setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9016clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9019clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9038setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9006addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9030mergeFrom(Message message) {
                if (message instanceof Endpoint) {
                    return mergeFrom((Endpoint) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Endpoint endpoint) {
                if (endpoint == Endpoint.getDefaultInstance()) {
                    return this;
                }
                if (!endpoint.getId().isEmpty()) {
                    this.id_ = endpoint.id_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (endpoint.hasScope()) {
                    mergeScope(endpoint.getScope());
                }
                internalGetMutableCookie().mergeFrom(endpoint.internalGetCookie());
                this.bitField0_ |= 4;
                m9034mergeUnknownFields(endpoint.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9031mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.id_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    codedInputStream.readMessage(getScopeFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    MapEntry message = codedInputStream.readMessage(CookieDefaultEntryHolder.defaultEntry.getParserForType(), extensionRegistryLite);
                                    internalGetMutableCookie().getMutableMap().put((String) message.getKey(), (String) message.getValue());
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public String getId() {
                Object obj = this.id_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.id_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public ByteString getIdBytes() {
                Object obj = this.id_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.id_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setId(String str) {
                str.getClass();
                this.id_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearId() {
                this.id_ = Endpoint.getDefaultInstance().getId();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder setIdBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.id_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public boolean hasScope() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public ScopeOuterClass.Scope getScope() {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    ScopeOuterClass.Scope scope = this.scope_;
                    return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setScope(ScopeOuterClass.Scope scope) {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    scope.getClass();
                    this.scope_ = scope;
                } else {
                    singleFieldBuilderV3.setMessage(scope);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setScope(ScopeOuterClass.Scope.Builder builder) {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.scope_ = builder.m9458build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m9458build());
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder mergeScope(ScopeOuterClass.Scope scope) {
                ScopeOuterClass.Scope scope2;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 2) != 0 && (scope2 = this.scope_) != null && scope2 != ScopeOuterClass.Scope.getDefaultInstance()) {
                        getScopeBuilder().mergeFrom(scope);
                    } else {
                        this.scope_ = scope;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(scope);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearScope() {
                this.bitField0_ &= -3;
                this.scope_ = null;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.scopeBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public ScopeOuterClass.Scope.Builder getScopeBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return getScopeFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (ScopeOuterClass.ScopeOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            private SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> getScopeFieldBuilder() {
                if (this.scopeBuilder_ == null) {
                    this.scopeBuilder_ = new SingleFieldBuilderV3<>(getScope(), getParentForChildren(), isClean());
                    this.scope_ = null;
                }
                return this.scopeBuilder_;
            }

            private MapField<String, String> internalGetCookie() {
                MapField<String, String> mapField = this.cookie_;
                return mapField == null ? MapField.emptyMapField(CookieDefaultEntryHolder.defaultEntry) : mapField;
            }

            private MapField<String, String> internalGetMutableCookie() {
                if (this.cookie_ == null) {
                    this.cookie_ = MapField.newMapField(CookieDefaultEntryHolder.defaultEntry);
                }
                if (!this.cookie_.isMutable()) {
                    this.cookie_ = this.cookie_.copy();
                }
                this.bitField0_ |= 4;
                onChanged();
                return this.cookie_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public int getCookieCount() {
                return internalGetCookie().getMap().size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public boolean containsCookie(String str) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                return internalGetCookie().getMap().containsKey(str);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            @Deprecated
            public Map<String, String> getCookie() {
                return getCookieMap();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public Map<String, String> getCookieMap() {
                return internalGetCookie().getMap();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public String getCookieOrDefault(String str, String str2) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                Map map = internalGetCookie().getMap();
                return map.containsKey(str) ? (String) map.get(str) : str2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public String getCookieOrThrow(String str) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                Map map = internalGetCookie().getMap();
                if (!map.containsKey(str)) {
                    throw new IllegalArgumentException();
                }
                return (String) map.get(str);
            }

            public Builder clearCookie() {
                this.bitField0_ &= -5;
                internalGetMutableCookie().getMutableMap().clear();
                return this;
            }

            public Builder removeCookie(String str) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                internalGetMutableCookie().getMutableMap().remove(str);
                return this;
            }

            @Deprecated
            public Map<String, String> getMutableCookie() {
                this.bitField0_ |= 4;
                return internalGetMutableCookie().getMutableMap();
            }

            public Builder putCookie(String str, String str2) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                if (str2 == null) {
                    throw new NullPointerException("map value");
                }
                internalGetMutableCookie().getMutableMap().put(str, str2);
                this.bitField0_ |= 4;
                return this;
            }

            public Builder putAllCookie(Map<String, String> map) {
                internalGetMutableCookie().getMutableMap().putAll(map);
                this.bitField0_ |= 4;
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9040setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9034mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static Endpoint getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Endpoint> parser() {
            return PARSER;
        }

        public Parser<Endpoint> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Endpoint mo8998getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Id", "Scope", "Cookie"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_CookieEntry_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_CookieEntry_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Key", "Value"});
        ScopeOuterClass.getDescriptor();
    }
}
