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
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.LazyStringList;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class AlexaGadgetAlert {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0016AlexaGadgetAlert.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"à\u0002\n\u001dSetAlertDirectivePayloadProto\u0012\u0016\n\u000eassetPlayOrder\u0018\u0005 \u0003(\t\u0012\u001f\n\u0017loopPauseInMilliSeconds\u0018\b \u0001(\u0005\u0012\u0015\n\rscheduledTime\u0018\u0003 \u0001(\t\u0012y\n\u0006assets\u0018\u0004 \u0003(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.SetAlertDirectivePayloadProto.Assets\u0012\u0011\n\tloopCount\u0018\u0007 \u0001(\u0005\u0012\u001c\n\u0014backgroundAlertAsset\u0018\u0006 \u0001(\t\u0012\f\n\u0004type\u0018\u0002 \u0001(\t\u0012\r\n\u0005token\u0018\u0001 \u0001(\t\u001a&\n\u0006Assets\u0012\u000f\n\u0007assetId\u0018\u0001 \u0001(\t\u0012\u000b\n\u0003url\u0018\u0002 \u0001(\t\"1\n DeleteAlertDirectivePayloadProto\u0012\r\n\u0005token\u0018\u0001 \u0001(\tb\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_fieldAccessorTable;

    public interface DeleteAlertDirectivePayloadProtoOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo7433getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo7433getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        String getToken();

        ByteString getTokenBytes();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface SetAlertDirectivePayloadProtoOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        String getAssetPlayOrder(int i);

        ByteString getAssetPlayOrderBytes(int i);

        int getAssetPlayOrderCount();

        /* JADX INFO: renamed from: getAssetPlayOrderList */
        List<String> mo7476getAssetPlayOrderList();

        SetAlertDirectivePayloadProto.Assets getAssets(int i);

        int getAssetsCount();

        List<SetAlertDirectivePayloadProto.Assets> getAssetsList();

        SetAlertDirectivePayloadProto.AssetsOrBuilder getAssetsOrBuilder(int i);

        List<? extends SetAlertDirectivePayloadProto.AssetsOrBuilder> getAssetsOrBuilderList();

        String getBackgroundAlertAsset();

        ByteString getBackgroundAlertAssetBytes();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo7478getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo7478getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        int getLoopCount();

        int getLoopPauseInMilliSeconds();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        String getScheduledTime();

        ByteString getScheduledTimeBytes();

        String getToken();

        ByteString getTokenBytes();

        String getType();

        ByteString getTypeBytes();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private AlexaGadgetAlert() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class SetAlertDirectivePayloadProto extends GeneratedMessageV3 implements SetAlertDirectivePayloadProtoOrBuilder {
        public static final int ASSETPLAYORDER_FIELD_NUMBER = 5;
        public static final int ASSETS_FIELD_NUMBER = 4;
        public static final int BACKGROUNDALERTASSET_FIELD_NUMBER = 6;
        public static final int LOOPCOUNT_FIELD_NUMBER = 7;
        public static final int LOOPPAUSEINMILLISECONDS_FIELD_NUMBER = 8;
        public static final int SCHEDULEDTIME_FIELD_NUMBER = 3;
        public static final int TOKEN_FIELD_NUMBER = 1;
        public static final int TYPE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private LazyStringList assetPlayOrder_;
        private List<Assets> assets_;
        private volatile Object backgroundAlertAsset_;
        private int loopCount_;
        private int loopPauseInMilliSeconds_;
        private byte memoizedIsInitialized;
        private volatile Object scheduledTime_;
        private volatile Object token_;
        private volatile Object type_;
        private static final SetAlertDirectivePayloadProto DEFAULT_INSTANCE = new SetAlertDirectivePayloadProto();
        private static final Parser<SetAlertDirectivePayloadProto> PARSER = new AbstractParser<SetAlertDirectivePayloadProto>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SetAlertDirectivePayloadProto m7484parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = SetAlertDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7555mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m7534buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m7534buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m7534buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m7534buildPartial());
                }
            }
        };

        public interface AssetsOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            String getAssetId();

            ByteString getAssetIdBytes();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ Message mo7486getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ MessageLite mo7486getDefaultInstanceForType();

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

        private SetAlertDirectivePayloadProto(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.loopPauseInMilliSeconds_ = 0;
            this.scheduledTime_ = "";
            this.loopCount_ = 0;
            this.backgroundAlertAsset_ = "";
            this.type_ = "";
            this.token_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private SetAlertDirectivePayloadProto() {
            this.loopPauseInMilliSeconds_ = 0;
            this.scheduledTime_ = "";
            this.loopCount_ = 0;
            this.backgroundAlertAsset_ = "";
            this.type_ = "";
            this.token_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.assetPlayOrder_ = LazyStringArrayList.EMPTY;
            this.scheduledTime_ = "";
            this.assets_ = Collections.EMPTY_LIST;
            this.backgroundAlertAsset_ = "";
            this.type_ = "";
            this.token_ = "";
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SetAlertDirectivePayloadProto();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(SetAlertDirectivePayloadProto.class, Builder.class);
        }

        public static final class Assets extends GeneratedMessageV3 implements AssetsOrBuilder {
            public static final int ASSETID_FIELD_NUMBER = 1;
            private static final Assets DEFAULT_INSTANCE = new Assets();
            private static final Parser<Assets> PARSER = new AbstractParser<Assets>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.Assets.1
                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
                /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
                public Assets m7492parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = Assets.newBuilder();
                    try {
                        builderNewBuilder.m7519mergeFrom(codedInputStream, extensionRegistryLite);
                        return builderNewBuilder.m7498buildPartial();
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m7498buildPartial());
                    } catch (UninitializedMessageException e2) {
                        throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m7498buildPartial());
                    } catch (InvalidProtocolBufferException e3) {
                        throw e3.setUnfinishedMessage(builderNewBuilder.m7498buildPartial());
                    }
                }
            };
            public static final int URL_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private volatile Object assetId_;
            private byte memoizedIsInitialized;
            private volatile Object url_;

            private Assets(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.assetId_ = "";
                this.url_ = "";
                this.memoizedIsInitialized = (byte) -1;
            }

            private Assets() {
                this.assetId_ = "";
                this.url_ = "";
                this.memoizedIsInitialized = (byte) -1;
                this.assetId_ = "";
                this.url_ = "";
            }

            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new Assets();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return ((GeneratedMessageV3) this).unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_fieldAccessorTable.ensureFieldAccessorsInitialized(Assets.class, Builder.class);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
            public String getAssetId() {
                Object obj = this.assetId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.assetId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
            public ByteString getAssetIdBytes() {
                Object obj = this.assetId_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.assetId_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
            public String getUrl() {
                Object obj = this.url_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.url_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
            public ByteString getUrlBytes() {
                Object obj = this.url_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.url_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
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
                if (!(obj instanceof Assets)) {
                    return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
                }
                Assets assets = (Assets) obj;
                return getAssetId().equals(assets.getAssetId()) && getUrl().equals(assets.getUrl()) && getUnknownFields().equals(assets.getUnknownFields());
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

            public static Assets parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Assets) PARSER.parseFrom(byteBuffer);
            }

            public static Assets parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Assets) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static Assets parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Assets) PARSER.parseFrom(byteString);
            }

            public static Assets parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Assets) PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static Assets parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Assets) PARSER.parseFrom(bArr);
            }

            public static Assets parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Assets) PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Assets parseFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static Assets parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static Assets parseDelimitedFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static Assets parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static Assets parseFrom(CodedInputStream codedInputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static Assets parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7489newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m7491toBuilder();
            }

            public static Builder newBuilder(Assets assets) {
                return DEFAULT_INSTANCE.m7491toBuilder().mergeFrom(assets);
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7491toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
            public Builder m7488newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent);
            }

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AssetsOrBuilder {
                private Object assetId_;
                private int bitField0_;
                private Object url_;

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_descriptor;
                }

                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_fieldAccessorTable.ensureFieldAccessorsInitialized(Assets.class, Builder.class);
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
                public Builder m7502clear() {
                    super.clear();
                    this.bitField0_ = 0;
                    this.assetId_ = "";
                    this.url_ = "";
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Assets mo7486getDefaultInstanceForType() {
                    return Assets.getDefaultInstance();
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Assets m7496build() throws UninitializedMessageException {
                    Assets assetsM7498buildPartial = m7498buildPartial();
                    if (assetsM7498buildPartial.isInitialized()) {
                        return assetsM7498buildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException(assetsM7498buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Assets m7498buildPartial() {
                    Assets assets = new Assets(this);
                    if (this.bitField0_ != 0) {
                        buildPartial0(assets);
                    }
                    onBuilt();
                    return assets;
                }

                private void buildPartial0(Assets assets) {
                    int i = this.bitField0_;
                    if ((i & 1) != 0) {
                        assets.assetId_ = this.assetId_;
                    }
                    if ((i & 2) != 0) {
                        assets.url_ = this.url_;
                    }
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7513clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7524setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7504clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7507clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.clearOneof(oneofDescriptor);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7526setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                    return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7494addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7518mergeFrom(Message message) {
                    if (message instanceof Assets) {
                        return mergeFrom((Assets) message);
                    }
                    super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(Assets assets) {
                    if (assets == Assets.getDefaultInstance()) {
                        return this;
                    }
                    if (!assets.getAssetId().isEmpty()) {
                        this.assetId_ = assets.assetId_;
                        this.bitField0_ |= 1;
                        onChanged();
                    }
                    if (!assets.getUrl().isEmpty()) {
                        this.url_ = assets.url_;
                        this.bitField0_ |= 2;
                        onChanged();
                    }
                    m7522mergeUnknownFields(assets.getUnknownFields());
                    onChanged();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7519mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                public String getAssetId() {
                    Object obj = this.assetId_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.assetId_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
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
                    this.assetId_ = Assets.getDefaultInstance().getAssetId();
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                public String getUrl() {
                    Object obj = this.url_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.url_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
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
                    this.url_ = Assets.getDefaultInstance().getUrl();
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
                public final Builder m7528setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7522mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mergeUnknownFields(unknownFieldSet);
                }
            }

            public static Assets getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<Assets> parser() {
                return PARSER;
            }

            public Parser<Assets> getParserForType() {
                return PARSER;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public Assets mo7486getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getAssetPlayOrderList, reason: merged with bridge method [inline-methods] */
        public ProtocolStringList mo7476getAssetPlayOrderList() {
            return this.assetPlayOrder_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public int getAssetPlayOrderCount() {
            return this.assetPlayOrder_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public String getAssetPlayOrder(int i) {
            return (String) this.assetPlayOrder_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public ByteString getAssetPlayOrderBytes(int i) {
            return this.assetPlayOrder_.getByteString(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public int getLoopPauseInMilliSeconds() {
            return this.loopPauseInMilliSeconds_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public String getScheduledTime() {
            Object obj = this.scheduledTime_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.scheduledTime_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public ByteString getScheduledTimeBytes() {
            Object obj = this.scheduledTime_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.scheduledTime_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public List<Assets> getAssetsList() {
            return this.assets_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public List<? extends AssetsOrBuilder> getAssetsOrBuilderList() {
            return this.assets_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public int getAssetsCount() {
            return this.assets_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public Assets getAssets(int i) {
            return this.assets_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public AssetsOrBuilder getAssetsOrBuilder(int i) {
            return this.assets_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public int getLoopCount() {
            return this.loopCount_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public String getBackgroundAlertAsset() {
            Object obj = this.backgroundAlertAsset_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.backgroundAlertAsset_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public ByteString getBackgroundAlertAssetBytes() {
            Object obj = this.backgroundAlertAsset_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.backgroundAlertAsset_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public String getType() {
            Object obj = this.type_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.type_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public ByteString getTypeBytes() {
            Object obj = this.type_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.type_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public String getToken() {
            Object obj = this.token_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.token_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public ByteString getTokenBytes() {
            Object obj = this.token_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.token_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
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
            if (!GeneratedMessageV3.isStringEmpty(this.token_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.token_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.type_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.type_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.scheduledTime_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.scheduledTime_);
            }
            for (int i = 0; i < this.assets_.size(); i++) {
                codedOutputStream.writeMessage(4, this.assets_.get(i));
            }
            for (int i2 = 0; i2 < this.assetPlayOrder_.size(); i2++) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.assetPlayOrder_.getRaw(i2));
            }
            if (!GeneratedMessageV3.isStringEmpty(this.backgroundAlertAsset_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 6, this.backgroundAlertAsset_);
            }
            int i3 = this.loopCount_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(7, i3);
            }
            int i4 = this.loopPauseInMilliSeconds_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(8, i4);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.token_) ? GeneratedMessageV3.computeStringSize(1, this.token_) : 0;
            if (!GeneratedMessageV3.isStringEmpty(this.type_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.type_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.scheduledTime_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.scheduledTime_);
            }
            for (int i2 = 0; i2 < this.assets_.size(); i2++) {
                iComputeStringSize += CodedOutputStream.computeMessageSize(4, this.assets_.get(i2));
            }
            int iComputeStringSizeNoTag = 0;
            for (int i3 = 0; i3 < this.assetPlayOrder_.size(); i3++) {
                iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.assetPlayOrder_.getRaw(i3));
            }
            int size = iComputeStringSize + iComputeStringSizeNoTag + mo7476getAssetPlayOrderList().size();
            if (!GeneratedMessageV3.isStringEmpty(this.backgroundAlertAsset_)) {
                size += GeneratedMessageV3.computeStringSize(6, this.backgroundAlertAsset_);
            }
            int i4 = this.loopCount_;
            if (i4 != 0) {
                size += CodedOutputStream.computeInt32Size(7, i4);
            }
            int i5 = this.loopPauseInMilliSeconds_;
            if (i5 != 0) {
                size += CodedOutputStream.computeInt32Size(8, i5);
            }
            int serializedSize = size + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SetAlertDirectivePayloadProto)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SetAlertDirectivePayloadProto setAlertDirectivePayloadProto = (SetAlertDirectivePayloadProto) obj;
            return mo7476getAssetPlayOrderList().equals(setAlertDirectivePayloadProto.mo7476getAssetPlayOrderList()) && getLoopPauseInMilliSeconds() == setAlertDirectivePayloadProto.getLoopPauseInMilliSeconds() && getScheduledTime().equals(setAlertDirectivePayloadProto.getScheduledTime()) && getAssetsList().equals(setAlertDirectivePayloadProto.getAssetsList()) && getLoopCount() == setAlertDirectivePayloadProto.getLoopCount() && getBackgroundAlertAsset().equals(setAlertDirectivePayloadProto.getBackgroundAlertAsset()) && getType().equals(setAlertDirectivePayloadProto.getType()) && getToken().equals(setAlertDirectivePayloadProto.getToken()) && getUnknownFields().equals(setAlertDirectivePayloadProto.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getAssetPlayOrderCount() > 0) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + mo7476getAssetPlayOrderList().hashCode();
            }
            int loopPauseInMilliSeconds = (((((((iHashCode * 37) + 8) * 53) + getLoopPauseInMilliSeconds()) * 37) + 3) * 53) + getScheduledTime().hashCode();
            if (getAssetsCount() > 0) {
                loopPauseInMilliSeconds = (((loopPauseInMilliSeconds * 37) + 4) * 53) + getAssetsList().hashCode();
            }
            int loopCount = (((((((((((((((((loopPauseInMilliSeconds * 37) + 7) * 53) + getLoopCount()) * 37) + 6) * 53) + getBackgroundAlertAsset().hashCode()) * 37) + 2) * 53) + getType().hashCode()) * 37) + 1) * 53) + getToken().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = loopCount;
            return loopCount;
        }

        public static SetAlertDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SetAlertDirectivePayloadProto) PARSER.parseFrom(byteBuffer);
        }

        public static SetAlertDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetAlertDirectivePayloadProto) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SetAlertDirectivePayloadProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SetAlertDirectivePayloadProto) PARSER.parseFrom(byteString);
        }

        public static SetAlertDirectivePayloadProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetAlertDirectivePayloadProto) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SetAlertDirectivePayloadProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SetAlertDirectivePayloadProto) PARSER.parseFrom(bArr);
        }

        public static SetAlertDirectivePayloadProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetAlertDirectivePayloadProto) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SetAlertDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SetAlertDirectivePayloadProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SetAlertDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SetAlertDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SetAlertDirectivePayloadProto parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SetAlertDirectivePayloadProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7481newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7483toBuilder();
        }

        public static Builder newBuilder(SetAlertDirectivePayloadProto setAlertDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7483toBuilder().mergeFrom(setAlertDirectivePayloadProto);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7483toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m7480newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SetAlertDirectivePayloadProtoOrBuilder {
            private LazyStringList assetPlayOrder_;
            private RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> assetsBuilder_;
            private List<Assets> assets_;
            private Object backgroundAlertAsset_;
            private int bitField0_;
            private int loopCount_;
            private int loopPauseInMilliSeconds_;
            private Object scheduledTime_;
            private Object token_;
            private Object type_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(SetAlertDirectivePayloadProto.class, Builder.class);
            }

            private Builder() {
                this.assetPlayOrder_ = LazyStringArrayList.EMPTY;
                this.scheduledTime_ = "";
                this.assets_ = Collections.EMPTY_LIST;
                this.backgroundAlertAsset_ = "";
                this.type_ = "";
                this.token_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.assetPlayOrder_ = LazyStringArrayList.EMPTY;
                this.scheduledTime_ = "";
                this.assets_ = Collections.EMPTY_LIST;
                this.backgroundAlertAsset_ = "";
                this.type_ = "";
                this.token_ = "";
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7538clear() {
                super.clear();
                this.bitField0_ = 0;
                this.assetPlayOrder_ = LazyStringArrayList.EMPTY;
                this.bitField0_ = 0;
                this.loopPauseInMilliSeconds_ = 0;
                this.scheduledTime_ = "";
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.assets_ = Collections.EMPTY_LIST;
                } else {
                    this.assets_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -9;
                this.loopCount_ = 0;
                this.backgroundAlertAsset_ = "";
                this.type_ = "";
                this.token_ = "";
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetAlertDirectivePayloadProto mo7478getDefaultInstanceForType() {
                return SetAlertDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetAlertDirectivePayloadProto m7532build() throws UninitializedMessageException {
                SetAlertDirectivePayloadProto setAlertDirectivePayloadProtoM7534buildPartial = m7534buildPartial();
                if (setAlertDirectivePayloadProtoM7534buildPartial.isInitialized()) {
                    return setAlertDirectivePayloadProtoM7534buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(setAlertDirectivePayloadProtoM7534buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetAlertDirectivePayloadProto m7534buildPartial() {
                SetAlertDirectivePayloadProto setAlertDirectivePayloadProto = new SetAlertDirectivePayloadProto(this);
                buildPartialRepeatedFields(setAlertDirectivePayloadProto);
                if (this.bitField0_ != 0) {
                    buildPartial0(setAlertDirectivePayloadProto);
                }
                onBuilt();
                return setAlertDirectivePayloadProto;
            }

            private void buildPartialRepeatedFields(SetAlertDirectivePayloadProto setAlertDirectivePayloadProto) {
                if ((this.bitField0_ & 1) != 0) {
                    this.assetPlayOrder_ = this.assetPlayOrder_.getUnmodifiableView();
                    this.bitField0_ &= -2;
                }
                setAlertDirectivePayloadProto.assetPlayOrder_ = this.assetPlayOrder_;
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    setAlertDirectivePayloadProto.assets_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 8) != 0) {
                    this.assets_ = Collections.unmodifiableList(this.assets_);
                    this.bitField0_ &= -9;
                }
                setAlertDirectivePayloadProto.assets_ = this.assets_;
            }

            private void buildPartial0(SetAlertDirectivePayloadProto setAlertDirectivePayloadProto) {
                int i = this.bitField0_;
                if ((i & 2) != 0) {
                    setAlertDirectivePayloadProto.loopPauseInMilliSeconds_ = this.loopPauseInMilliSeconds_;
                }
                if ((i & 4) != 0) {
                    setAlertDirectivePayloadProto.scheduledTime_ = this.scheduledTime_;
                }
                if ((i & 16) != 0) {
                    setAlertDirectivePayloadProto.loopCount_ = this.loopCount_;
                }
                if ((i & 32) != 0) {
                    setAlertDirectivePayloadProto.backgroundAlertAsset_ = this.backgroundAlertAsset_;
                }
                if ((i & 64) != 0) {
                    setAlertDirectivePayloadProto.type_ = this.type_;
                }
                if ((i & 128) != 0) {
                    setAlertDirectivePayloadProto.token_ = this.token_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7549clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7560setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7540clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7543clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7562setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7530addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7554mergeFrom(Message message) {
                if (message instanceof SetAlertDirectivePayloadProto) {
                    return mergeFrom((SetAlertDirectivePayloadProto) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SetAlertDirectivePayloadProto setAlertDirectivePayloadProto) {
                if (setAlertDirectivePayloadProto == SetAlertDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                if (!setAlertDirectivePayloadProto.assetPlayOrder_.isEmpty()) {
                    if (this.assetPlayOrder_.isEmpty()) {
                        this.assetPlayOrder_ = setAlertDirectivePayloadProto.assetPlayOrder_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureAssetPlayOrderIsMutable();
                        this.assetPlayOrder_.addAll(setAlertDirectivePayloadProto.assetPlayOrder_);
                    }
                    onChanged();
                }
                if (setAlertDirectivePayloadProto.getLoopPauseInMilliSeconds() != 0) {
                    setLoopPauseInMilliSeconds(setAlertDirectivePayloadProto.getLoopPauseInMilliSeconds());
                }
                if (!setAlertDirectivePayloadProto.getScheduledTime().isEmpty()) {
                    this.scheduledTime_ = setAlertDirectivePayloadProto.scheduledTime_;
                    this.bitField0_ |= 4;
                    onChanged();
                }
                if (this.assetsBuilder_ == null) {
                    if (!setAlertDirectivePayloadProto.assets_.isEmpty()) {
                        if (this.assets_.isEmpty()) {
                            this.assets_ = setAlertDirectivePayloadProto.assets_;
                            this.bitField0_ &= -9;
                        } else {
                            ensureAssetsIsMutable();
                            this.assets_.addAll(setAlertDirectivePayloadProto.assets_);
                        }
                        onChanged();
                    }
                } else if (!setAlertDirectivePayloadProto.assets_.isEmpty()) {
                    if (!this.assetsBuilder_.isEmpty()) {
                        this.assetsBuilder_.addAllMessages(setAlertDirectivePayloadProto.assets_);
                    } else {
                        this.assetsBuilder_.dispose();
                        this.assetsBuilder_ = null;
                        this.assets_ = setAlertDirectivePayloadProto.assets_;
                        this.bitField0_ &= -9;
                        this.assetsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getAssetsFieldBuilder() : null;
                    }
                }
                if (setAlertDirectivePayloadProto.getLoopCount() != 0) {
                    setLoopCount(setAlertDirectivePayloadProto.getLoopCount());
                }
                if (!setAlertDirectivePayloadProto.getBackgroundAlertAsset().isEmpty()) {
                    this.backgroundAlertAsset_ = setAlertDirectivePayloadProto.backgroundAlertAsset_;
                    this.bitField0_ |= 32;
                    onChanged();
                }
                if (!setAlertDirectivePayloadProto.getType().isEmpty()) {
                    this.type_ = setAlertDirectivePayloadProto.type_;
                    this.bitField0_ |= 64;
                    onChanged();
                }
                if (!setAlertDirectivePayloadProto.getToken().isEmpty()) {
                    this.token_ = setAlertDirectivePayloadProto.token_;
                    this.bitField0_ |= 128;
                    onChanged();
                }
                m7558mergeUnknownFields(setAlertDirectivePayloadProto.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7555mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.token_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 128;
                                } else if (tag == 18) {
                                    this.type_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 64;
                                } else if (tag == 26) {
                                    this.scheduledTime_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 4;
                                } else if (tag == 34) {
                                    Assets message = codedInputStream.readMessage(Assets.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureAssetsIsMutable();
                                        this.assets_.add(message);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(message);
                                    }
                                } else if (tag == 42) {
                                    String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                    ensureAssetPlayOrderIsMutable();
                                    this.assetPlayOrder_.add(stringRequireUtf8);
                                } else if (tag == 50) {
                                    this.backgroundAlertAsset_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 32;
                                } else if (tag == 56) {
                                    this.loopCount_ = codedInputStream.readInt32();
                                    this.bitField0_ |= 16;
                                } else if (tag == 64) {
                                    this.loopPauseInMilliSeconds_ = codedInputStream.readInt32();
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

            private void ensureAssetPlayOrderIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.assetPlayOrder_ = new LazyStringArrayList(this.assetPlayOrder_);
                    this.bitField0_ |= 1;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getAssetPlayOrderList, reason: merged with bridge method [inline-methods] */
            public ProtocolStringList mo7476getAssetPlayOrderList() {
                return this.assetPlayOrder_.getUnmodifiableView();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public int getAssetPlayOrderCount() {
                return this.assetPlayOrder_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public String getAssetPlayOrder(int i) {
                return (String) this.assetPlayOrder_.get(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public ByteString getAssetPlayOrderBytes(int i) {
                return this.assetPlayOrder_.getByteString(i);
            }

            public Builder setAssetPlayOrder(int i, String str) {
                str.getClass();
                ensureAssetPlayOrderIsMutable();
                this.assetPlayOrder_.set(i, str);
                onChanged();
                return this;
            }

            public Builder addAssetPlayOrder(String str) {
                str.getClass();
                ensureAssetPlayOrderIsMutable();
                this.assetPlayOrder_.add(str);
                onChanged();
                return this;
            }

            public Builder addAllAssetPlayOrder(Iterable<String> iterable) {
                ensureAssetPlayOrderIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.assetPlayOrder_);
                onChanged();
                return this;
            }

            public Builder clearAssetPlayOrder() {
                this.assetPlayOrder_ = LazyStringArrayList.EMPTY;
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder addAssetPlayOrderBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                ensureAssetPlayOrderIsMutable();
                this.assetPlayOrder_.add(byteString);
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public int getLoopPauseInMilliSeconds() {
                return this.loopPauseInMilliSeconds_;
            }

            public Builder setLoopPauseInMilliSeconds(int i) {
                this.loopPauseInMilliSeconds_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearLoopPauseInMilliSeconds() {
                this.bitField0_ &= -3;
                this.loopPauseInMilliSeconds_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public String getScheduledTime() {
                Object obj = this.scheduledTime_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.scheduledTime_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public ByteString getScheduledTimeBytes() {
                Object obj = this.scheduledTime_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.scheduledTime_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setScheduledTime(String str) {
                str.getClass();
                this.scheduledTime_ = str;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearScheduledTime() {
                this.scheduledTime_ = SetAlertDirectivePayloadProto.getDefaultInstance().getScheduledTime();
                this.bitField0_ &= -5;
                onChanged();
                return this;
            }

            public Builder setScheduledTimeBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.scheduledTime_ = byteString;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            private void ensureAssetsIsMutable() {
                if ((this.bitField0_ & 8) == 0) {
                    this.assets_ = new ArrayList(this.assets_);
                    this.bitField0_ |= 8;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public List<Assets> getAssetsList() {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.assets_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public int getAssetsCount() {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.assets_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public Assets getAssets(int i) {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.assets_.get(i);
                }
                return repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setAssets(int i, Assets assets) {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    assets.getClass();
                    ensureAssetsIsMutable();
                    this.assets_.set(i, assets);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, assets);
                return this;
            }

            public Builder setAssets(int i, Assets.Builder builder) {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureAssetsIsMutable();
                    this.assets_.set(i, builder.m7496build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.m7496build());
                return this;
            }

            public Builder addAssets(Assets assets) {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    assets.getClass();
                    ensureAssetsIsMutable();
                    this.assets_.add(assets);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(assets);
                return this;
            }

            public Builder addAssets(int i, Assets assets) {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    assets.getClass();
                    ensureAssetsIsMutable();
                    this.assets_.add(i, assets);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, assets);
                return this;
            }

            public Builder addAssets(Assets.Builder builder) {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureAssetsIsMutable();
                    this.assets_.add(builder.m7496build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.m7496build());
                return this;
            }

            public Builder addAssets(int i, Assets.Builder builder) {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureAssetsIsMutable();
                    this.assets_.add(i, builder.m7496build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.m7496build());
                return this;
            }

            public Builder addAllAssets(Iterable<? extends Assets> iterable) {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureAssetsIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.assets_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearAssets() {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.assets_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -9;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeAssets(int i) {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureAssetsIsMutable();
                    this.assets_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public Assets.Builder getAssetsBuilder(int i) {
                return getAssetsFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public AssetsOrBuilder getAssetsOrBuilder(int i) {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.assets_.get(i);
                }
                return (AssetsOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public List<? extends AssetsOrBuilder> getAssetsOrBuilderList() {
                RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> repeatedFieldBuilderV3 = this.assetsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.assets_);
            }

            public Assets.Builder addAssetsBuilder() {
                return getAssetsFieldBuilder().addBuilder(Assets.getDefaultInstance());
            }

            public Assets.Builder addAssetsBuilder(int i) {
                return getAssetsFieldBuilder().addBuilder(i, Assets.getDefaultInstance());
            }

            public List<Assets.Builder> getAssetsBuilderList() {
                return getAssetsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<Assets, Assets.Builder, AssetsOrBuilder> getAssetsFieldBuilder() {
                if (this.assetsBuilder_ == null) {
                    this.assetsBuilder_ = new RepeatedFieldBuilderV3<>(this.assets_, (this.bitField0_ & 8) != 0, getParentForChildren(), isClean());
                    this.assets_ = null;
                }
                return this.assetsBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public int getLoopCount() {
                return this.loopCount_;
            }

            public Builder setLoopCount(int i) {
                this.loopCount_ = i;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder clearLoopCount() {
                this.bitField0_ &= -17;
                this.loopCount_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public String getBackgroundAlertAsset() {
                Object obj = this.backgroundAlertAsset_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.backgroundAlertAsset_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public ByteString getBackgroundAlertAssetBytes() {
                Object obj = this.backgroundAlertAsset_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.backgroundAlertAsset_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setBackgroundAlertAsset(String str) {
                str.getClass();
                this.backgroundAlertAsset_ = str;
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder clearBackgroundAlertAsset() {
                this.backgroundAlertAsset_ = SetAlertDirectivePayloadProto.getDefaultInstance().getBackgroundAlertAsset();
                this.bitField0_ &= -33;
                onChanged();
                return this;
            }

            public Builder setBackgroundAlertAssetBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.backgroundAlertAsset_ = byteString;
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public String getType() {
                Object obj = this.type_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.type_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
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
                this.bitField0_ |= 64;
                onChanged();
                return this;
            }

            public Builder clearType() {
                this.type_ = SetAlertDirectivePayloadProto.getDefaultInstance().getType();
                this.bitField0_ &= -65;
                onChanged();
                return this;
            }

            public Builder setTypeBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.type_ = byteString;
                this.bitField0_ |= 64;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public String getToken() {
                Object obj = this.token_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.token_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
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
                this.bitField0_ |= 128;
                onChanged();
                return this;
            }

            public Builder clearToken() {
                this.token_ = SetAlertDirectivePayloadProto.getDefaultInstance().getToken();
                this.bitField0_ &= -129;
                onChanged();
                return this;
            }

            public Builder setTokenBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.token_ = byteString;
                this.bitField0_ |= 128;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7564setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7558mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static SetAlertDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SetAlertDirectivePayloadProto> parser() {
            return PARSER;
        }

        public Parser<SetAlertDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetAlertDirectivePayloadProto mo7478getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class DeleteAlertDirectivePayloadProto extends GeneratedMessageV3 implements DeleteAlertDirectivePayloadProtoOrBuilder {
        private static final DeleteAlertDirectivePayloadProto DEFAULT_INSTANCE = new DeleteAlertDirectivePayloadProto();
        private static final Parser<DeleteAlertDirectivePayloadProto> PARSER = new AbstractParser<DeleteAlertDirectivePayloadProto>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProto.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeleteAlertDirectivePayloadProto m7439parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = DeleteAlertDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7466mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m7445buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m7445buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m7445buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m7445buildPartial());
                }
            }
        };
        public static final int TOKEN_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object token_;

        private DeleteAlertDirectivePayloadProto(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.token_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeleteAlertDirectivePayloadProto() {
            this.token_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.token_ = "";
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeleteAlertDirectivePayloadProto();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(DeleteAlertDirectivePayloadProto.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
        public String getToken() {
            Object obj = this.token_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.token_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
        public ByteString getTokenBytes() {
            Object obj = this.token_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.token_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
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
            if (!GeneratedMessageV3.isStringEmpty(this.token_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.token_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = (!GeneratedMessageV3.isStringEmpty(this.token_) ? GeneratedMessageV3.computeStringSize(1, this.token_) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeleteAlertDirectivePayloadProto)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeleteAlertDirectivePayloadProto deleteAlertDirectivePayloadProto = (DeleteAlertDirectivePayloadProto) obj;
            return getToken().equals(deleteAlertDirectivePayloadProto.getToken()) && getUnknownFields().equals(deleteAlertDirectivePayloadProto.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getToken().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeleteAlertDirectivePayloadProto) PARSER.parseFrom(byteBuffer);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeleteAlertDirectivePayloadProto) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeleteAlertDirectivePayloadProto) PARSER.parseFrom(byteString);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeleteAlertDirectivePayloadProto) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeleteAlertDirectivePayloadProto) PARSER.parseFrom(bArr);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DeleteAlertDirectivePayloadProto) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeleteAlertDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeleteAlertDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7436newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7438toBuilder();
        }

        public static Builder newBuilder(DeleteAlertDirectivePayloadProto deleteAlertDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7438toBuilder().mergeFrom(deleteAlertDirectivePayloadProto);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7438toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m7435newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeleteAlertDirectivePayloadProtoOrBuilder {
            private int bitField0_;
            private Object token_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(DeleteAlertDirectivePayloadProto.class, Builder.class);
            }

            private Builder() {
                this.token_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.token_ = "";
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7449clear() {
                super.clear();
                this.bitField0_ = 0;
                this.token_ = "";
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeleteAlertDirectivePayloadProto mo7433getDefaultInstanceForType() {
                return DeleteAlertDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeleteAlertDirectivePayloadProto m7443build() throws UninitializedMessageException {
                DeleteAlertDirectivePayloadProto deleteAlertDirectivePayloadProtoM7445buildPartial = m7445buildPartial();
                if (deleteAlertDirectivePayloadProtoM7445buildPartial.isInitialized()) {
                    return deleteAlertDirectivePayloadProtoM7445buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(deleteAlertDirectivePayloadProtoM7445buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeleteAlertDirectivePayloadProto m7445buildPartial() {
                DeleteAlertDirectivePayloadProto deleteAlertDirectivePayloadProto = new DeleteAlertDirectivePayloadProto(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(deleteAlertDirectivePayloadProto);
                }
                onBuilt();
                return deleteAlertDirectivePayloadProto;
            }

            private void buildPartial0(DeleteAlertDirectivePayloadProto deleteAlertDirectivePayloadProto) {
                if ((this.bitField0_ & 1) != 0) {
                    deleteAlertDirectivePayloadProto.token_ = this.token_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7460clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7471setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7451clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7454clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7473setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7441addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7465mergeFrom(Message message) {
                if (message instanceof DeleteAlertDirectivePayloadProto) {
                    return mergeFrom((DeleteAlertDirectivePayloadProto) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeleteAlertDirectivePayloadProto deleteAlertDirectivePayloadProto) {
                if (deleteAlertDirectivePayloadProto == DeleteAlertDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                if (!deleteAlertDirectivePayloadProto.getToken().isEmpty()) {
                    this.token_ = deleteAlertDirectivePayloadProto.token_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                m7469mergeUnknownFields(deleteAlertDirectivePayloadProto.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7466mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
            public String getToken() {
                Object obj = this.token_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.token_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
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
                this.token_ = DeleteAlertDirectivePayloadProto.getDefaultInstance().getToken();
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

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7475setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7469mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static DeleteAlertDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeleteAlertDirectivePayloadProto> parser() {
            return PARSER;
        }

        public Parser<DeleteAlertDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeleteAlertDirectivePayloadProto mo7433getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"AssetPlayOrder", "LoopPauseInMilliSeconds", "ScheduledTime", "Assets", "LoopCount", "BackgroundAlertAsset", "Type", "Token"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"AssetId", "Url"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Token"});
    }
}
