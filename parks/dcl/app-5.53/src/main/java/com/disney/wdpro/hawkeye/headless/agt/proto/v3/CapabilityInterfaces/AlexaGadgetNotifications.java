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
public final class AlexaGadgetNotifications {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001eAlexaGadgetNotifications.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"\u0083\u0002\n!SetIndicatorDirectivePayloadProto\u0012\u001e\n\u0016persistVisualIndicator\u0018\u0001 \u0001(\b\u0012\u001a\n\u0012playAudioIndicator\u0018\u0002 \u0001(\b\u0012{\n\u0005asset\u0018\u0003 \u0001(\u000b2l.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.SetIndicatorDirectivePayloadProto.Asset\u001a%\n\u0005Asset\u0012\u000f\n\u0007assetId\u0018\u0001 \u0001(\t\u0012\u000b\n\u0003url\u0018\u0002 \u0001(\t\"%\n#ClearIndicatorDirectivePayloadProtob\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_fieldAccessorTable;

    public interface ClearIndicatorDirectivePayloadProtoOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo7654getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo7654getDefaultInstanceForType();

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

    public interface SetIndicatorDirectivePayloadProtoOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        SetIndicatorDirectivePayloadProto.Asset getAsset();

        SetIndicatorDirectivePayloadProto.AssetOrBuilder getAssetOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo7698getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo7698getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        boolean getPersistVisualIndicator();

        boolean getPlayAudioIndicator();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasAsset();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private AlexaGadgetNotifications() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class SetIndicatorDirectivePayloadProto extends GeneratedMessageV3 implements SetIndicatorDirectivePayloadProtoOrBuilder {
        public static final int ASSET_FIELD_NUMBER = 3;
        private static final SetIndicatorDirectivePayloadProto DEFAULT_INSTANCE = new SetIndicatorDirectivePayloadProto();
        private static final Parser<SetIndicatorDirectivePayloadProto> PARSER = new AbstractParser<SetIndicatorDirectivePayloadProto>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SetIndicatorDirectivePayloadProto m7704parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = SetIndicatorDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7775mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m7754buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m7754buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m7754buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m7754buildPartial());
                }
            }
        };
        public static final int PERSISTVISUALINDICATOR_FIELD_NUMBER = 1;
        public static final int PLAYAUDIOINDICATOR_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private Asset asset_;
        private byte memoizedIsInitialized;
        private boolean persistVisualIndicator_;
        private boolean playAudioIndicator_;

        public interface AssetOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            String getAssetId();

            ByteString getAssetIdBytes();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ Message mo7706getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ MessageLite mo7706getDefaultInstanceForType();

            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ UnknownFieldSet getUnknownFields();

            String getUrl();

            ByteString getUrlBytes();

            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ boolean isInitialized();
        }

        private SetIndicatorDirectivePayloadProto(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.persistVisualIndicator_ = false;
            this.playAudioIndicator_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        private SetIndicatorDirectivePayloadProto() {
            this.persistVisualIndicator_ = false;
            this.playAudioIndicator_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SetIndicatorDirectivePayloadProto();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(SetIndicatorDirectivePayloadProto.class, Builder.class);
        }

        public static final class Asset extends GeneratedMessageV3 implements AssetOrBuilder {
            public static final int ASSETID_FIELD_NUMBER = 1;
            private static final Asset DEFAULT_INSTANCE = new Asset();
            private static final Parser<Asset> PARSER = new AbstractParser<Asset>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.Asset.1
                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
                /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
                public Asset m7712parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = Asset.newBuilder();
                    try {
                        builderNewBuilder.m7739mergeFrom(codedInputStream, extensionRegistryLite);
                        return builderNewBuilder.m7718buildPartial();
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m7718buildPartial());
                    } catch (UninitializedMessageException e2) {
                        throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m7718buildPartial());
                    } catch (InvalidProtocolBufferException e3) {
                        throw e3.setUnfinishedMessage(builderNewBuilder.m7718buildPartial());
                    }
                }
            };
            public static final int URL_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private volatile Object assetId_;
            private byte memoizedIsInitialized;
            private volatile Object url_;

            private Asset(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.assetId_ = "";
                this.url_ = "";
                this.memoizedIsInitialized = (byte) -1;
            }

            private Asset() {
                this.assetId_ = "";
                this.url_ = "";
                this.memoizedIsInitialized = (byte) -1;
                this.assetId_ = "";
                this.url_ = "";
            }

            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new Asset();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return ((GeneratedMessageV3) this).unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_fieldAccessorTable.ensureFieldAccessorsInitialized(Asset.class, Builder.class);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            public String getAssetId() {
                Object obj = this.assetId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.assetId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            public ByteString getAssetIdBytes() {
                Object obj = this.assetId_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.assetId_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            public String getUrl() {
                Object obj = this.url_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.url_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            public ByteString getUrlBytes() {
                Object obj = this.url_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.url_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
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
                if (!GeneratedMessageV3.isStringEmpty(this.assetId_)) {
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.assetId_);
                }
                if (!GeneratedMessageV3.isStringEmpty(this.url_)) {
                    GeneratedMessageV3.writeString(codedOutputStream, 2, this.url_);
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            public int getSerializedSize() {
                int i = ((AbstractMessage) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.assetId_) ? GeneratedMessageV3.computeStringSize(1, this.assetId_) : 0;
                if (!GeneratedMessageV3.isStringEmpty(this.url_)) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.url_);
                }
                int serializedSize = iComputeStringSize + getUnknownFields().getSerializedSize();
                ((AbstractMessage) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Asset)) {
                    return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
                }
                Asset asset = (Asset) obj;
                return getAssetId().equals(asset.getAssetId()) && getUrl().equals(asset.getUrl()) && getUnknownFields().equals(asset.getUnknownFields());
            }

            public int hashCode() {
                int i = ((AbstractMessageLite) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getAssetId().hashCode()) * 37) + 2) * 53) + getUrl().hashCode()) * 29) + getUnknownFields().hashCode();
                ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
                return iHashCode;
            }

            public static Asset parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Asset) PARSER.parseFrom(byteBuffer);
            }

            public static Asset parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Asset) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static Asset parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Asset) PARSER.parseFrom(byteString);
            }

            public static Asset parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Asset) PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static Asset parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Asset) PARSER.parseFrom(bArr);
            }

            public static Asset parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Asset) PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Asset parseFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static Asset parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static Asset parseDelimitedFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static Asset parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static Asset parseFrom(CodedInputStream codedInputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static Asset parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7709newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m7711toBuilder();
            }

            public static Builder newBuilder(Asset asset) {
                return DEFAULT_INSTANCE.m7711toBuilder().mergeFrom(asset);
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7711toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
            public Builder m7708newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent);
            }

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AssetOrBuilder {
                private Object assetId_;
                private int bitField0_;
                private Object url_;

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_descriptor;
                }

                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_fieldAccessorTable.ensureFieldAccessorsInitialized(Asset.class, Builder.class);
                }

                private Builder() {
                    this.assetId_ = "";
                    this.url_ = "";
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.assetId_ = "";
                    this.url_ = "";
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7722clear() {
                    super.clear();
                    this.bitField0_ = 0;
                    this.assetId_ = "";
                    this.url_ = "";
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Asset mo7706getDefaultInstanceForType() {
                    return Asset.getDefaultInstance();
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Asset m7716build() throws UninitializedMessageException {
                    Asset assetM7718buildPartial = m7718buildPartial();
                    if (assetM7718buildPartial.isInitialized()) {
                        return assetM7718buildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException(assetM7718buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Asset m7718buildPartial() {
                    Asset asset = new Asset(this);
                    if (this.bitField0_ != 0) {
                        buildPartial0(asset);
                    }
                    onBuilt();
                    return asset;
                }

                private void buildPartial0(Asset asset) {
                    int i = this.bitField0_;
                    if ((i & 1) != 0) {
                        asset.assetId_ = this.assetId_;
                    }
                    if ((i & 2) != 0) {
                        asset.url_ = this.url_;
                    }
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7733clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7744setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7724clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7727clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.clearOneof(oneofDescriptor);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7746setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                    return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7714addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7738mergeFrom(Message message) {
                    if (message instanceof Asset) {
                        return mergeFrom((Asset) message);
                    }
                    super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(Asset asset) {
                    if (asset == Asset.getDefaultInstance()) {
                        return this;
                    }
                    if (!asset.getAssetId().isEmpty()) {
                        this.assetId_ = asset.assetId_;
                        this.bitField0_ |= 1;
                        onChanged();
                    }
                    if (!asset.getUrl().isEmpty()) {
                        this.url_ = asset.url_;
                        this.bitField0_ |= 2;
                        onChanged();
                    }
                    m7742mergeUnknownFields(asset.getUnknownFields());
                    onChanged();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7739mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    extensionRegistryLite.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        this.assetId_ = codedInputStream.readStringRequireUtf8();
                                        this.bitField0_ |= 1;
                                    } else if (tag == 18) {
                                        this.url_ = codedInputStream.readStringRequireUtf8();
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public String getAssetId() {
                    Object obj = this.assetId_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.assetId_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public ByteString getAssetIdBytes() {
                    Object obj = this.assetId_;
                    if (obj instanceof String) {
                        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                        this.assetId_ = byteStringCopyFromUtf8;
                        return byteStringCopyFromUtf8;
                    }
                    return (ByteString) obj;
                }

                public Builder setAssetId(String str) {
                    str.getClass();
                    this.assetId_ = str;
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder clearAssetId() {
                    this.assetId_ = Asset.getDefaultInstance().getAssetId();
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }

                public Builder setAssetIdBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.assetId_ = byteString;
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public String getUrl() {
                    Object obj = this.url_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.url_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public ByteString getUrlBytes() {
                    Object obj = this.url_;
                    if (obj instanceof String) {
                        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                        this.url_ = byteStringCopyFromUtf8;
                        return byteStringCopyFromUtf8;
                    }
                    return (ByteString) obj;
                }

                public Builder setUrl(String str) {
                    str.getClass();
                    this.url_ = str;
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder clearUrl() {
                    this.url_ = Asset.getDefaultInstance().getUrl();
                    this.bitField0_ &= -3;
                    onChanged();
                    return this;
                }

                public Builder setUrlBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.url_ = byteString;
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7748setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7742mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mergeUnknownFields(unknownFieldSet);
                }
            }

            public static Asset getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<Asset> parser() {
                return PARSER;
            }

            public Parser<Asset> getParserForType() {
                return PARSER;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public Asset mo7706getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public boolean getPersistVisualIndicator() {
            return this.persistVisualIndicator_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public boolean getPlayAudioIndicator() {
            return this.playAudioIndicator_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public boolean hasAsset() {
            return this.asset_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public Asset getAsset() {
            Asset asset = this.asset_;
            return asset == null ? Asset.getDefaultInstance() : asset;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public AssetOrBuilder getAssetOrBuilder() {
            Asset asset = this.asset_;
            return asset == null ? Asset.getDefaultInstance() : asset;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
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
            boolean z = this.persistVisualIndicator_;
            if (z) {
                codedOutputStream.writeBool(1, z);
            }
            boolean z2 = this.playAudioIndicator_;
            if (z2) {
                codedOutputStream.writeBool(2, z2);
            }
            if (this.asset_ != null) {
                codedOutputStream.writeMessage(3, getAsset());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            boolean z = this.persistVisualIndicator_;
            int iComputeBoolSize = z ? CodedOutputStream.computeBoolSize(1, z) : 0;
            boolean z2 = this.playAudioIndicator_;
            if (z2) {
                iComputeBoolSize += CodedOutputStream.computeBoolSize(2, z2);
            }
            if (this.asset_ != null) {
                iComputeBoolSize += CodedOutputStream.computeMessageSize(3, getAsset());
            }
            int serializedSize = iComputeBoolSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SetIndicatorDirectivePayloadProto)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProto = (SetIndicatorDirectivePayloadProto) obj;
            if (getPersistVisualIndicator() == setIndicatorDirectivePayloadProto.getPersistVisualIndicator() && getPlayAudioIndicator() == setIndicatorDirectivePayloadProto.getPlayAudioIndicator() && hasAsset() == setIndicatorDirectivePayloadProto.hasAsset()) {
                return (!hasAsset() || getAsset().equals(setIndicatorDirectivePayloadProto.getAsset())) && getUnknownFields().equals(setIndicatorDirectivePayloadProto.getUnknownFields());
            }
            return false;
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashBoolean(getPersistVisualIndicator())) * 37) + 2) * 53) + Internal.hashBoolean(getPlayAudioIndicator());
            if (hasAsset()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getAsset().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SetIndicatorDirectivePayloadProto) PARSER.parseFrom(byteBuffer);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetIndicatorDirectivePayloadProto) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SetIndicatorDirectivePayloadProto) PARSER.parseFrom(byteString);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetIndicatorDirectivePayloadProto) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SetIndicatorDirectivePayloadProto) PARSER.parseFrom(bArr);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetIndicatorDirectivePayloadProto) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SetIndicatorDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SetIndicatorDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7701newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7703toBuilder();
        }

        public static Builder newBuilder(SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7703toBuilder().mergeFrom(setIndicatorDirectivePayloadProto);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7703toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m7700newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SetIndicatorDirectivePayloadProtoOrBuilder {
            private SingleFieldBuilderV3<Asset, Asset.Builder, AssetOrBuilder> assetBuilder_;
            private Asset asset_;
            private int bitField0_;
            private boolean persistVisualIndicator_;
            private boolean playAudioIndicator_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(SetIndicatorDirectivePayloadProto.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7758clear() {
                super.clear();
                this.bitField0_ = 0;
                this.persistVisualIndicator_ = false;
                this.playAudioIndicator_ = false;
                this.asset_ = null;
                SingleFieldBuilderV3<Asset, Asset.Builder, AssetOrBuilder> singleFieldBuilderV3 = this.assetBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.assetBuilder_ = null;
                }
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetIndicatorDirectivePayloadProto mo7698getDefaultInstanceForType() {
                return SetIndicatorDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetIndicatorDirectivePayloadProto m7752build() throws UninitializedMessageException {
                SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProtoM7754buildPartial = m7754buildPartial();
                if (setIndicatorDirectivePayloadProtoM7754buildPartial.isInitialized()) {
                    return setIndicatorDirectivePayloadProtoM7754buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(setIndicatorDirectivePayloadProtoM7754buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetIndicatorDirectivePayloadProto m7754buildPartial() {
                SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProto = new SetIndicatorDirectivePayloadProto(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(setIndicatorDirectivePayloadProto);
                }
                onBuilt();
                return setIndicatorDirectivePayloadProto;
            }

            private void buildPartial0(SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProto) {
                Asset assetBuild;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    setIndicatorDirectivePayloadProto.persistVisualIndicator_ = this.persistVisualIndicator_;
                }
                if ((i & 2) != 0) {
                    setIndicatorDirectivePayloadProto.playAudioIndicator_ = this.playAudioIndicator_;
                }
                if ((i & 4) != 0) {
                    SingleFieldBuilderV3<Asset, Asset.Builder, AssetOrBuilder> singleFieldBuilderV3 = this.assetBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        assetBuild = this.asset_;
                    } else {
                        assetBuild = singleFieldBuilderV3.build();
                    }
                    setIndicatorDirectivePayloadProto.asset_ = assetBuild;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7769clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7780setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7760clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7763clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7782setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7750addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7774mergeFrom(Message message) {
                if (message instanceof SetIndicatorDirectivePayloadProto) {
                    return mergeFrom((SetIndicatorDirectivePayloadProto) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProto) {
                if (setIndicatorDirectivePayloadProto == SetIndicatorDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                if (setIndicatorDirectivePayloadProto.getPersistVisualIndicator()) {
                    setPersistVisualIndicator(setIndicatorDirectivePayloadProto.getPersistVisualIndicator());
                }
                if (setIndicatorDirectivePayloadProto.getPlayAudioIndicator()) {
                    setPlayAudioIndicator(setIndicatorDirectivePayloadProto.getPlayAudioIndicator());
                }
                if (setIndicatorDirectivePayloadProto.hasAsset()) {
                    mergeAsset(setIndicatorDirectivePayloadProto.getAsset());
                }
                m7778mergeUnknownFields(setIndicatorDirectivePayloadProto.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7775mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.persistVisualIndicator_ = codedInputStream.readBool();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.playAudioIndicator_ = codedInputStream.readBool();
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    codedInputStream.readMessage(getAssetFieldBuilder().getBuilder(), extensionRegistryLite);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public boolean getPersistVisualIndicator() {
                return this.persistVisualIndicator_;
            }

            public Builder setPersistVisualIndicator(boolean z) {
                this.persistVisualIndicator_ = z;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearPersistVisualIndicator() {
                this.bitField0_ &= -2;
                this.persistVisualIndicator_ = false;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public boolean getPlayAudioIndicator() {
                return this.playAudioIndicator_;
            }

            public Builder setPlayAudioIndicator(boolean z) {
                this.playAudioIndicator_ = z;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearPlayAudioIndicator() {
                this.bitField0_ &= -3;
                this.playAudioIndicator_ = false;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public boolean hasAsset() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public Asset getAsset() {
                SingleFieldBuilderV3<Asset, Asset.Builder, AssetOrBuilder> singleFieldBuilderV3 = this.assetBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Asset asset = this.asset_;
                    return asset == null ? Asset.getDefaultInstance() : asset;
                }
                return singleFieldBuilderV3.getMessage();
            }

            public Builder setAsset(Asset asset) {
                SingleFieldBuilderV3<Asset, Asset.Builder, AssetOrBuilder> singleFieldBuilderV3 = this.assetBuilder_;
                if (singleFieldBuilderV3 == null) {
                    asset.getClass();
                    this.asset_ = asset;
                } else {
                    singleFieldBuilderV3.setMessage(asset);
                }
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder setAsset(Asset.Builder builder) {
                SingleFieldBuilderV3<Asset, Asset.Builder, AssetOrBuilder> singleFieldBuilderV3 = this.assetBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.asset_ = builder.m7716build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m7716build());
                }
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder mergeAsset(Asset asset) {
                Asset asset2;
                SingleFieldBuilderV3<Asset, Asset.Builder, AssetOrBuilder> singleFieldBuilderV3 = this.assetBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 4) != 0 && (asset2 = this.asset_) != null && asset2 != Asset.getDefaultInstance()) {
                        getAssetBuilder().mergeFrom(asset);
                    } else {
                        this.asset_ = asset;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(asset);
                }
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearAsset() {
                this.bitField0_ &= -5;
                this.asset_ = null;
                SingleFieldBuilderV3<Asset, Asset.Builder, AssetOrBuilder> singleFieldBuilderV3 = this.assetBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.assetBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public Asset.Builder getAssetBuilder() {
                this.bitField0_ |= 4;
                onChanged();
                return getAssetFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public AssetOrBuilder getAssetOrBuilder() {
                SingleFieldBuilderV3<Asset, Asset.Builder, AssetOrBuilder> singleFieldBuilderV3 = this.assetBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (AssetOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Asset asset = this.asset_;
                return asset == null ? Asset.getDefaultInstance() : asset;
            }

            private SingleFieldBuilderV3<Asset, Asset.Builder, AssetOrBuilder> getAssetFieldBuilder() {
                if (this.assetBuilder_ == null) {
                    this.assetBuilder_ = new SingleFieldBuilderV3<>(getAsset(), getParentForChildren(), isClean());
                    this.asset_ = null;
                }
                return this.assetBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7784setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7778mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static SetIndicatorDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SetIndicatorDirectivePayloadProto> parser() {
            return PARSER;
        }

        public Parser<SetIndicatorDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetIndicatorDirectivePayloadProto mo7698getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class ClearIndicatorDirectivePayloadProto extends GeneratedMessageV3 implements ClearIndicatorDirectivePayloadProtoOrBuilder {
        private static final ClearIndicatorDirectivePayloadProto DEFAULT_INSTANCE = new ClearIndicatorDirectivePayloadProto();
        private static final Parser<ClearIndicatorDirectivePayloadProto> PARSER = new AbstractParser<ClearIndicatorDirectivePayloadProto>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProto.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ClearIndicatorDirectivePayloadProto m7660parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = ClearIndicatorDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7687mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m7666buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m7666buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m7666buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m7666buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        private ClearIndicatorDirectivePayloadProto(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ClearIndicatorDirectivePayloadProto() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ClearIndicatorDirectivePayloadProto();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(ClearIndicatorDirectivePayloadProto.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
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
            if (obj instanceof ClearIndicatorDirectivePayloadProto) {
                return getUnknownFields().equals(((ClearIndicatorDirectivePayloadProto) obj).getUnknownFields());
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

        public static ClearIndicatorDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ClearIndicatorDirectivePayloadProto) PARSER.parseFrom(byteBuffer);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ClearIndicatorDirectivePayloadProto) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ClearIndicatorDirectivePayloadProto) PARSER.parseFrom(byteString);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ClearIndicatorDirectivePayloadProto) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ClearIndicatorDirectivePayloadProto) PARSER.parseFrom(bArr);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ClearIndicatorDirectivePayloadProto) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ClearIndicatorDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ClearIndicatorDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7657newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7659toBuilder();
        }

        public static Builder newBuilder(ClearIndicatorDirectivePayloadProto clearIndicatorDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7659toBuilder().mergeFrom(clearIndicatorDirectivePayloadProto);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7659toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m7656newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ClearIndicatorDirectivePayloadProtoOrBuilder {
            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(ClearIndicatorDirectivePayloadProto.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7670clear() {
                super.clear();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ClearIndicatorDirectivePayloadProto mo7654getDefaultInstanceForType() {
                return ClearIndicatorDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ClearIndicatorDirectivePayloadProto m7664build() throws UninitializedMessageException {
                ClearIndicatorDirectivePayloadProto clearIndicatorDirectivePayloadProtoM7666buildPartial = m7666buildPartial();
                if (clearIndicatorDirectivePayloadProtoM7666buildPartial.isInitialized()) {
                    return clearIndicatorDirectivePayloadProtoM7666buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(clearIndicatorDirectivePayloadProtoM7666buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ClearIndicatorDirectivePayloadProto m7666buildPartial() {
                ClearIndicatorDirectivePayloadProto clearIndicatorDirectivePayloadProto = new ClearIndicatorDirectivePayloadProto(this);
                onBuilt();
                return clearIndicatorDirectivePayloadProto;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7681clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7692setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7672clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7675clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7694setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7662addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7686mergeFrom(Message message) {
                if (message instanceof ClearIndicatorDirectivePayloadProto) {
                    return mergeFrom((ClearIndicatorDirectivePayloadProto) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ClearIndicatorDirectivePayloadProto clearIndicatorDirectivePayloadProto) {
                if (clearIndicatorDirectivePayloadProto == ClearIndicatorDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                m7690mergeUnknownFields(clearIndicatorDirectivePayloadProto.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7687mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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
            public final Builder m7696setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7690mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static ClearIndicatorDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ClearIndicatorDirectivePayloadProto> parser() {
            return PARSER;
        }

        public Parser<ClearIndicatorDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ClearIndicatorDirectivePayloadProto mo7654getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"PersistVisualIndicator", "PlayAudioIndicator", "Asset"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"AssetId", "Url"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[0]);
    }
}
