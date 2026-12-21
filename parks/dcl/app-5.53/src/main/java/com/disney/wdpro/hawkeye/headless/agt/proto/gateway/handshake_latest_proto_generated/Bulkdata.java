package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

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
public final class Bulkdata {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u000ebulkdata.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\"A\n\u0013GetBulkDataManifest\u0012\u0010\n\bcategory\u0018\u0001 \u0001(\r\u0012\u0018\n\u0010manifest_options\u0018\u0002 \u0001(\f\"\u008d\u0001\n\u0015BulkDataManifestEntry\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\f\u0012\u0010\n\bcategory\u0018\u0002 \u0001(\r\u0012\u0016\n\u000emanifest_index\u0018\u0003 \u0001(\r\u0012\u0016\n\u000emanifest_count\u0018\u0004 \u0001(\r\u0012\u001e\n\u0016category_specific_data\u0018\u0005 \u0001(\f\"v\n\u0017RequestBulkDataTransfer\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\f\u0012\u0010\n\bcategory\u0018\u0002 \u0001(\r\u0012\u0019\n\u0011block_start_index\u0018\u0003 \u0001(\r\u0012\u001a\n\u0012validate_integrity\u0018\u0004 \u0001(\b\"\u0087\u0001\n\u0015BulkDataTransferStart\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\f\u0012\u0010\n\bcategory\u0018\u0002 \u0001(\r\u0012\f\n\u0004size\u0018\u0003 \u0001(\r\u0012\u0013\n\u000bblock_index\u0018\u0004 \u0001(\r\u0012\u0013\n\u000bblock_count\u0018\u0005 \u0001(\r\u0012\u0010\n\bmetadata\u0018\u0006 \u0001(\f\"R\n\u0018BulkDataTransferComplete\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\f\u0012\u0010\n\bcategory\u0018\u0002 \u0001(\r\u0012\u0010\n\bchecksum\u0018\u0003 \u0001(\f\"\u0016\n\u0014StopBulkDataTransfer\"?\n\u0017NotifyBulkDataAvailable\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\f\u0012\u0010\n\bcategory\u0018\u0002 \u0001(\rb\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_fieldAccessorTable;

    public interface BulkDataManifestEntryOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getCategory();

        ByteString getCategorySpecificData();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo2807getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo2807getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        ByteString getIdentifier();

        /* synthetic */ String getInitializationErrorString();

        int getManifestCount();

        int getManifestIndex();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface BulkDataTransferCompleteOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getCategory();

        ByteString getChecksum();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo2851getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo2851getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        ByteString getIdentifier();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface BulkDataTransferStartOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getBlockCount();

        int getBlockIndex();

        int getCategory();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo2895getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo2895getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        ByteString getIdentifier();

        /* synthetic */ String getInitializationErrorString();

        ByteString getMetadata();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        int getSize();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface GetBulkDataManifestOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getCategory();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo2939getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo2939getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        ByteString getManifestOptions();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface NotifyBulkDataAvailableOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getCategory();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo2983getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo2983getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        ByteString getIdentifier();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface RequestBulkDataTransferOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getBlockStartIndex();

        int getCategory();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3027getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3027getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        ByteString getIdentifier();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean getValidateIntegrity();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface StopBulkDataTransferOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo3071getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo3071getDefaultInstanceForType();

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

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private Bulkdata() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class GetBulkDataManifest extends GeneratedMessageV3 implements GetBulkDataManifestOrBuilder {
        public static final int CATEGORY_FIELD_NUMBER = 1;
        public static final int MANIFEST_OPTIONS_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int category_;
        private ByteString manifestOptions_;
        private byte memoizedIsInitialized;
        private static final GetBulkDataManifest DEFAULT_INSTANCE = new GetBulkDataManifest();
        private static final Parser<GetBulkDataManifest> PARSER = new AbstractParser<GetBulkDataManifest>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifest.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public GetBulkDataManifest m2945parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = GetBulkDataManifest.newBuilder();
                try {
                    builderNewBuilder.m2972mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m2951buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m2951buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m2951buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m2951buildPartial());
                }
            }
        };

        private GetBulkDataManifest(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.category_ = 0;
            this.manifestOptions_ = ByteString.EMPTY;
            this.memoizedIsInitialized = (byte) -1;
        }

        private GetBulkDataManifest() {
            this.category_ = 0;
            ByteString byteString = ByteString.EMPTY;
            this.memoizedIsInitialized = (byte) -1;
            this.manifestOptions_ = byteString;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new GetBulkDataManifest();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_fieldAccessorTable.ensureFieldAccessorsInitialized(GetBulkDataManifest.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
        public ByteString getManifestOptions() {
            return this.manifestOptions_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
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
            int i = this.category_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            if (!this.manifestOptions_.isEmpty()) {
                codedOutputStream.writeBytes(2, this.manifestOptions_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.category_;
            int iComputeUInt32Size = i2 != 0 ? CodedOutputStream.computeUInt32Size(1, i2) : 0;
            if (!this.manifestOptions_.isEmpty()) {
                iComputeUInt32Size += CodedOutputStream.computeBytesSize(2, this.manifestOptions_);
            }
            int serializedSize = iComputeUInt32Size + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GetBulkDataManifest)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            GetBulkDataManifest getBulkDataManifest = (GetBulkDataManifest) obj;
            return getCategory() == getBulkDataManifest.getCategory() && getManifestOptions().equals(getBulkDataManifest.getManifestOptions()) && getUnknownFields().equals(getBulkDataManifest.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getCategory()) * 37) + 2) * 53) + getManifestOptions().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static GetBulkDataManifest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetBulkDataManifest) PARSER.parseFrom(byteBuffer);
        }

        public static GetBulkDataManifest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetBulkDataManifest) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static GetBulkDataManifest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetBulkDataManifest) PARSER.parseFrom(byteString);
        }

        public static GetBulkDataManifest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetBulkDataManifest) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static GetBulkDataManifest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetBulkDataManifest) PARSER.parseFrom(bArr);
        }

        public static GetBulkDataManifest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetBulkDataManifest) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static GetBulkDataManifest parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static GetBulkDataManifest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetBulkDataManifest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GetBulkDataManifest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GetBulkDataManifest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static GetBulkDataManifest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2942newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m2944toBuilder();
        }

        public static Builder newBuilder(GetBulkDataManifest getBulkDataManifest) {
            return DEFAULT_INSTANCE.m2944toBuilder().mergeFrom(getBulkDataManifest);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2944toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m2941newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GetBulkDataManifestOrBuilder {
            private int bitField0_;
            private int category_;
            private ByteString manifestOptions_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_fieldAccessorTable.ensureFieldAccessorsInitialized(GetBulkDataManifest.class, Builder.class);
            }

            private Builder() {
                this.manifestOptions_ = ByteString.EMPTY;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.manifestOptions_ = ByteString.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2955clear() {
                super.clear();
                this.bitField0_ = 0;
                this.category_ = 0;
                this.manifestOptions_ = ByteString.EMPTY;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetBulkDataManifest mo2939getDefaultInstanceForType() {
                return GetBulkDataManifest.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetBulkDataManifest m2949build() throws UninitializedMessageException {
                GetBulkDataManifest getBulkDataManifestM2951buildPartial = m2951buildPartial();
                if (getBulkDataManifestM2951buildPartial.isInitialized()) {
                    return getBulkDataManifestM2951buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(getBulkDataManifestM2951buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetBulkDataManifest m2951buildPartial() {
                GetBulkDataManifest getBulkDataManifest = new GetBulkDataManifest(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(getBulkDataManifest);
                }
                onBuilt();
                return getBulkDataManifest;
            }

            private void buildPartial0(GetBulkDataManifest getBulkDataManifest) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    getBulkDataManifest.category_ = this.category_;
                }
                if ((i & 2) != 0) {
                    getBulkDataManifest.manifestOptions_ = this.manifestOptions_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2966clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2977setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2957clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2960clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2979setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2947addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2971mergeFrom(Message message) {
                if (message instanceof GetBulkDataManifest) {
                    return mergeFrom((GetBulkDataManifest) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(GetBulkDataManifest getBulkDataManifest) {
                if (getBulkDataManifest == GetBulkDataManifest.getDefaultInstance()) {
                    return this;
                }
                if (getBulkDataManifest.getCategory() != 0) {
                    setCategory(getBulkDataManifest.getCategory());
                }
                if (getBulkDataManifest.getManifestOptions() != ByteString.EMPTY) {
                    setManifestOptions(getBulkDataManifest.getManifestOptions());
                }
                m2975mergeUnknownFields(getBulkDataManifest.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2972mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.category_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    this.manifestOptions_ = codedInputStream.readBytes();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
            public int getCategory() {
                return this.category_;
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearCategory() {
                this.bitField0_ &= -2;
                this.category_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
            public ByteString getManifestOptions() {
                return this.manifestOptions_;
            }

            public Builder setManifestOptions(ByteString byteString) {
                byteString.getClass();
                this.manifestOptions_ = byteString;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearManifestOptions() {
                this.bitField0_ &= -3;
                this.manifestOptions_ = GetBulkDataManifest.getDefaultInstance().getManifestOptions();
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m2981setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m2975mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static GetBulkDataManifest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<GetBulkDataManifest> parser() {
            return PARSER;
        }

        public Parser<GetBulkDataManifest> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.GetBulkDataManifestOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetBulkDataManifest mo2939getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class BulkDataManifestEntry extends GeneratedMessageV3 implements BulkDataManifestEntryOrBuilder {
        public static final int CATEGORY_FIELD_NUMBER = 2;
        public static final int CATEGORY_SPECIFIC_DATA_FIELD_NUMBER = 5;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        public static final int MANIFEST_COUNT_FIELD_NUMBER = 4;
        public static final int MANIFEST_INDEX_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private ByteString categorySpecificData_;
        private int category_;
        private ByteString identifier_;
        private int manifestCount_;
        private int manifestIndex_;
        private byte memoizedIsInitialized;
        private static final BulkDataManifestEntry DEFAULT_INSTANCE = new BulkDataManifestEntry();
        private static final Parser<BulkDataManifestEntry> PARSER = new AbstractParser<BulkDataManifestEntry>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntry.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public BulkDataManifestEntry m2813parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = BulkDataManifestEntry.newBuilder();
                try {
                    builderNewBuilder.m2840mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m2819buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m2819buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m2819buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m2819buildPartial());
                }
            }
        };

        private BulkDataManifestEntry(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            ByteString byteString = ByteString.EMPTY;
            this.identifier_ = byteString;
            this.category_ = 0;
            this.manifestIndex_ = 0;
            this.manifestCount_ = 0;
            this.categorySpecificData_ = byteString;
            this.memoizedIsInitialized = (byte) -1;
        }

        private BulkDataManifestEntry() {
            ByteString byteString = ByteString.EMPTY;
            this.category_ = 0;
            this.manifestIndex_ = 0;
            this.manifestCount_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = byteString;
            this.categorySpecificData_ = byteString;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new BulkDataManifestEntry();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_fieldAccessorTable.ensureFieldAccessorsInitialized(BulkDataManifestEntry.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public ByteString getIdentifier() {
            return this.identifier_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public int getManifestIndex() {
            return this.manifestIndex_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public int getManifestCount() {
            return this.manifestCount_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        public ByteString getCategorySpecificData() {
            return this.categorySpecificData_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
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
            if (!this.identifier_.isEmpty()) {
                codedOutputStream.writeBytes(1, this.identifier_);
            }
            int i = this.category_;
            if (i != 0) {
                codedOutputStream.writeUInt32(2, i);
            }
            int i2 = this.manifestIndex_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(3, i2);
            }
            int i3 = this.manifestCount_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(4, i3);
            }
            if (!this.categorySpecificData_.isEmpty()) {
                codedOutputStream.writeBytes(5, this.categorySpecificData_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = !this.identifier_.isEmpty() ? CodedOutputStream.computeBytesSize(1, this.identifier_) : 0;
            int i2 = this.category_;
            if (i2 != 0) {
                iComputeBytesSize += CodedOutputStream.computeUInt32Size(2, i2);
            }
            int i3 = this.manifestIndex_;
            if (i3 != 0) {
                iComputeBytesSize += CodedOutputStream.computeUInt32Size(3, i3);
            }
            int i4 = this.manifestCount_;
            if (i4 != 0) {
                iComputeBytesSize += CodedOutputStream.computeUInt32Size(4, i4);
            }
            if (!this.categorySpecificData_.isEmpty()) {
                iComputeBytesSize += CodedOutputStream.computeBytesSize(5, this.categorySpecificData_);
            }
            int serializedSize = iComputeBytesSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BulkDataManifestEntry)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            BulkDataManifestEntry bulkDataManifestEntry = (BulkDataManifestEntry) obj;
            return getIdentifier().equals(bulkDataManifestEntry.getIdentifier()) && getCategory() == bulkDataManifestEntry.getCategory() && getManifestIndex() == bulkDataManifestEntry.getManifestIndex() && getManifestCount() == bulkDataManifestEntry.getManifestCount() && getCategorySpecificData().equals(bulkDataManifestEntry.getCategorySpecificData()) && getUnknownFields().equals(bulkDataManifestEntry.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIdentifier().hashCode()) * 37) + 2) * 53) + getCategory()) * 37) + 3) * 53) + getManifestIndex()) * 37) + 4) * 53) + getManifestCount()) * 37) + 5) * 53) + getCategorySpecificData().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static BulkDataManifestEntry parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (BulkDataManifestEntry) PARSER.parseFrom(byteBuffer);
        }

        public static BulkDataManifestEntry parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BulkDataManifestEntry) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static BulkDataManifestEntry parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (BulkDataManifestEntry) PARSER.parseFrom(byteString);
        }

        public static BulkDataManifestEntry parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BulkDataManifestEntry) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static BulkDataManifestEntry parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (BulkDataManifestEntry) PARSER.parseFrom(bArr);
        }

        public static BulkDataManifestEntry parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BulkDataManifestEntry) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static BulkDataManifestEntry parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static BulkDataManifestEntry parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BulkDataManifestEntry parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static BulkDataManifestEntry parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BulkDataManifestEntry parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static BulkDataManifestEntry parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2810newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m2812toBuilder();
        }

        public static Builder newBuilder(BulkDataManifestEntry bulkDataManifestEntry) {
            return DEFAULT_INSTANCE.m2812toBuilder().mergeFrom(bulkDataManifestEntry);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2812toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m2809newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BulkDataManifestEntryOrBuilder {
            private int bitField0_;
            private ByteString categorySpecificData_;
            private int category_;
            private ByteString identifier_;
            private int manifestCount_;
            private int manifestIndex_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_fieldAccessorTable.ensureFieldAccessorsInitialized(BulkDataManifestEntry.class, Builder.class);
            }

            private Builder() {
                ByteString byteString = ByteString.EMPTY;
                this.identifier_ = byteString;
                this.categorySpecificData_ = byteString;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                ByteString byteString = ByteString.EMPTY;
                this.identifier_ = byteString;
                this.categorySpecificData_ = byteString;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2823clear() {
                super.clear();
                this.bitField0_ = 0;
                ByteString byteString = ByteString.EMPTY;
                this.identifier_ = byteString;
                this.category_ = 0;
                this.manifestIndex_ = 0;
                this.manifestCount_ = 0;
                this.categorySpecificData_ = byteString;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataManifestEntry mo2807getDefaultInstanceForType() {
                return BulkDataManifestEntry.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataManifestEntry m2817build() throws UninitializedMessageException {
                BulkDataManifestEntry bulkDataManifestEntryM2819buildPartial = m2819buildPartial();
                if (bulkDataManifestEntryM2819buildPartial.isInitialized()) {
                    return bulkDataManifestEntryM2819buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(bulkDataManifestEntryM2819buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataManifestEntry m2819buildPartial() {
                BulkDataManifestEntry bulkDataManifestEntry = new BulkDataManifestEntry(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(bulkDataManifestEntry);
                }
                onBuilt();
                return bulkDataManifestEntry;
            }

            private void buildPartial0(BulkDataManifestEntry bulkDataManifestEntry) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    bulkDataManifestEntry.identifier_ = this.identifier_;
                }
                if ((i & 2) != 0) {
                    bulkDataManifestEntry.category_ = this.category_;
                }
                if ((i & 4) != 0) {
                    bulkDataManifestEntry.manifestIndex_ = this.manifestIndex_;
                }
                if ((i & 8) != 0) {
                    bulkDataManifestEntry.manifestCount_ = this.manifestCount_;
                }
                if ((i & 16) != 0) {
                    bulkDataManifestEntry.categorySpecificData_ = this.categorySpecificData_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2834clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2845setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2825clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2828clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2847setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2815addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2839mergeFrom(Message message) {
                if (message instanceof BulkDataManifestEntry) {
                    return mergeFrom((BulkDataManifestEntry) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(BulkDataManifestEntry bulkDataManifestEntry) {
                if (bulkDataManifestEntry == BulkDataManifestEntry.getDefaultInstance()) {
                    return this;
                }
                ByteString identifier = bulkDataManifestEntry.getIdentifier();
                ByteString byteString = ByteString.EMPTY;
                if (identifier != byteString) {
                    setIdentifier(bulkDataManifestEntry.getIdentifier());
                }
                if (bulkDataManifestEntry.getCategory() != 0) {
                    setCategory(bulkDataManifestEntry.getCategory());
                }
                if (bulkDataManifestEntry.getManifestIndex() != 0) {
                    setManifestIndex(bulkDataManifestEntry.getManifestIndex());
                }
                if (bulkDataManifestEntry.getManifestCount() != 0) {
                    setManifestCount(bulkDataManifestEntry.getManifestCount());
                }
                if (bulkDataManifestEntry.getCategorySpecificData() != byteString) {
                    setCategorySpecificData(bulkDataManifestEntry.getCategorySpecificData());
                }
                m2843mergeUnknownFields(bulkDataManifestEntry.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2840mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.identifier_ = codedInputStream.readBytes();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.category_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 2;
                                } else if (tag == 24) {
                                    this.manifestIndex_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 4;
                                } else if (tag == 32) {
                                    this.manifestCount_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 8;
                                } else if (tag == 42) {
                                    this.categorySpecificData_ = codedInputStream.readBytes();
                                    this.bitField0_ |= 16;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public ByteString getIdentifier() {
                return this.identifier_;
            }

            public Builder setIdentifier(ByteString byteString) {
                byteString.getClass();
                this.identifier_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearIdentifier() {
                this.bitField0_ &= -2;
                this.identifier_ = BulkDataManifestEntry.getDefaultInstance().getIdentifier();
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public int getCategory() {
                return this.category_;
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearCategory() {
                this.bitField0_ &= -3;
                this.category_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public int getManifestIndex() {
                return this.manifestIndex_;
            }

            public Builder setManifestIndex(int i) {
                this.manifestIndex_ = i;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearManifestIndex() {
                this.bitField0_ &= -5;
                this.manifestIndex_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public int getManifestCount() {
                return this.manifestCount_;
            }

            public Builder setManifestCount(int i) {
                this.manifestCount_ = i;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearManifestCount() {
                this.bitField0_ &= -9;
                this.manifestCount_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
            public ByteString getCategorySpecificData() {
                return this.categorySpecificData_;
            }

            public Builder setCategorySpecificData(ByteString byteString) {
                byteString.getClass();
                this.categorySpecificData_ = byteString;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder clearCategorySpecificData() {
                this.bitField0_ &= -17;
                this.categorySpecificData_ = BulkDataManifestEntry.getDefaultInstance().getCategorySpecificData();
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m2849setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m2843mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static BulkDataManifestEntry getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<BulkDataManifestEntry> parser() {
            return PARSER;
        }

        public Parser<BulkDataManifestEntry> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataManifestEntryOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public BulkDataManifestEntry mo2807getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class RequestBulkDataTransfer extends GeneratedMessageV3 implements RequestBulkDataTransferOrBuilder {
        public static final int BLOCK_START_INDEX_FIELD_NUMBER = 3;
        public static final int CATEGORY_FIELD_NUMBER = 2;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        public static final int VALIDATE_INTEGRITY_FIELD_NUMBER = 4;
        private static final long serialVersionUID = 0;
        private int blockStartIndex_;
        private int category_;
        private ByteString identifier_;
        private byte memoizedIsInitialized;
        private boolean validateIntegrity_;
        private static final RequestBulkDataTransfer DEFAULT_INSTANCE = new RequestBulkDataTransfer();
        private static final Parser<RequestBulkDataTransfer> PARSER = new AbstractParser<RequestBulkDataTransfer>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransfer.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RequestBulkDataTransfer m3033parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = RequestBulkDataTransfer.newBuilder();
                try {
                    builderNewBuilder.m3060mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3039buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3039buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3039buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3039buildPartial());
                }
            }
        };

        private RequestBulkDataTransfer(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.identifier_ = ByteString.EMPTY;
            this.category_ = 0;
            this.blockStartIndex_ = 0;
            this.validateIntegrity_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        private RequestBulkDataTransfer() {
            ByteString byteString = ByteString.EMPTY;
            this.category_ = 0;
            this.blockStartIndex_ = 0;
            this.validateIntegrity_ = false;
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = byteString;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RequestBulkDataTransfer();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_fieldAccessorTable.ensureFieldAccessorsInitialized(RequestBulkDataTransfer.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        public ByteString getIdentifier() {
            return this.identifier_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        public int getBlockStartIndex() {
            return this.blockStartIndex_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        public boolean getValidateIntegrity() {
            return this.validateIntegrity_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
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
            if (!this.identifier_.isEmpty()) {
                codedOutputStream.writeBytes(1, this.identifier_);
            }
            int i = this.category_;
            if (i != 0) {
                codedOutputStream.writeUInt32(2, i);
            }
            int i2 = this.blockStartIndex_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(3, i2);
            }
            boolean z = this.validateIntegrity_;
            if (z) {
                codedOutputStream.writeBool(4, z);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = !this.identifier_.isEmpty() ? CodedOutputStream.computeBytesSize(1, this.identifier_) : 0;
            int i2 = this.category_;
            if (i2 != 0) {
                iComputeBytesSize += CodedOutputStream.computeUInt32Size(2, i2);
            }
            int i3 = this.blockStartIndex_;
            if (i3 != 0) {
                iComputeBytesSize += CodedOutputStream.computeUInt32Size(3, i3);
            }
            boolean z = this.validateIntegrity_;
            if (z) {
                iComputeBytesSize += CodedOutputStream.computeBoolSize(4, z);
            }
            int serializedSize = iComputeBytesSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RequestBulkDataTransfer)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RequestBulkDataTransfer requestBulkDataTransfer = (RequestBulkDataTransfer) obj;
            return getIdentifier().equals(requestBulkDataTransfer.getIdentifier()) && getCategory() == requestBulkDataTransfer.getCategory() && getBlockStartIndex() == requestBulkDataTransfer.getBlockStartIndex() && getValidateIntegrity() == requestBulkDataTransfer.getValidateIntegrity() && getUnknownFields().equals(requestBulkDataTransfer.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIdentifier().hashCode()) * 37) + 2) * 53) + getCategory()) * 37) + 3) * 53) + getBlockStartIndex()) * 37) + 4) * 53) + Internal.hashBoolean(getValidateIntegrity())) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static RequestBulkDataTransfer parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RequestBulkDataTransfer) PARSER.parseFrom(byteBuffer);
        }

        public static RequestBulkDataTransfer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestBulkDataTransfer) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RequestBulkDataTransfer parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RequestBulkDataTransfer) PARSER.parseFrom(byteString);
        }

        public static RequestBulkDataTransfer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestBulkDataTransfer) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RequestBulkDataTransfer parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RequestBulkDataTransfer) PARSER.parseFrom(bArr);
        }

        public static RequestBulkDataTransfer parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestBulkDataTransfer) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RequestBulkDataTransfer parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RequestBulkDataTransfer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RequestBulkDataTransfer parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RequestBulkDataTransfer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RequestBulkDataTransfer parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RequestBulkDataTransfer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3030newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3032toBuilder();
        }

        public static Builder newBuilder(RequestBulkDataTransfer requestBulkDataTransfer) {
            return DEFAULT_INSTANCE.m3032toBuilder().mergeFrom(requestBulkDataTransfer);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3032toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3029newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RequestBulkDataTransferOrBuilder {
            private int bitField0_;
            private int blockStartIndex_;
            private int category_;
            private ByteString identifier_;
            private boolean validateIntegrity_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_fieldAccessorTable.ensureFieldAccessorsInitialized(RequestBulkDataTransfer.class, Builder.class);
            }

            private Builder() {
                this.identifier_ = ByteString.EMPTY;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.identifier_ = ByteString.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3043clear() {
                super.clear();
                this.bitField0_ = 0;
                this.identifier_ = ByteString.EMPTY;
                this.category_ = 0;
                this.blockStartIndex_ = 0;
                this.validateIntegrity_ = false;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RequestBulkDataTransfer mo3027getDefaultInstanceForType() {
                return RequestBulkDataTransfer.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RequestBulkDataTransfer m3037build() throws UninitializedMessageException {
                RequestBulkDataTransfer requestBulkDataTransferM3039buildPartial = m3039buildPartial();
                if (requestBulkDataTransferM3039buildPartial.isInitialized()) {
                    return requestBulkDataTransferM3039buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(requestBulkDataTransferM3039buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RequestBulkDataTransfer m3039buildPartial() {
                RequestBulkDataTransfer requestBulkDataTransfer = new RequestBulkDataTransfer(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(requestBulkDataTransfer);
                }
                onBuilt();
                return requestBulkDataTransfer;
            }

            private void buildPartial0(RequestBulkDataTransfer requestBulkDataTransfer) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    requestBulkDataTransfer.identifier_ = this.identifier_;
                }
                if ((i & 2) != 0) {
                    requestBulkDataTransfer.category_ = this.category_;
                }
                if ((i & 4) != 0) {
                    requestBulkDataTransfer.blockStartIndex_ = this.blockStartIndex_;
                }
                if ((i & 8) != 0) {
                    requestBulkDataTransfer.validateIntegrity_ = this.validateIntegrity_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3054clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3065setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3045clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3048clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3067setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3035addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3059mergeFrom(Message message) {
                if (message instanceof RequestBulkDataTransfer) {
                    return mergeFrom((RequestBulkDataTransfer) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RequestBulkDataTransfer requestBulkDataTransfer) {
                if (requestBulkDataTransfer == RequestBulkDataTransfer.getDefaultInstance()) {
                    return this;
                }
                if (requestBulkDataTransfer.getIdentifier() != ByteString.EMPTY) {
                    setIdentifier(requestBulkDataTransfer.getIdentifier());
                }
                if (requestBulkDataTransfer.getCategory() != 0) {
                    setCategory(requestBulkDataTransfer.getCategory());
                }
                if (requestBulkDataTransfer.getBlockStartIndex() != 0) {
                    setBlockStartIndex(requestBulkDataTransfer.getBlockStartIndex());
                }
                if (requestBulkDataTransfer.getValidateIntegrity()) {
                    setValidateIntegrity(requestBulkDataTransfer.getValidateIntegrity());
                }
                m3063mergeUnknownFields(requestBulkDataTransfer.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3060mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.identifier_ = codedInputStream.readBytes();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.category_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 2;
                                } else if (tag == 24) {
                                    this.blockStartIndex_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 4;
                                } else if (tag == 32) {
                                    this.validateIntegrity_ = codedInputStream.readBool();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public ByteString getIdentifier() {
                return this.identifier_;
            }

            public Builder setIdentifier(ByteString byteString) {
                byteString.getClass();
                this.identifier_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearIdentifier() {
                this.bitField0_ &= -2;
                this.identifier_ = RequestBulkDataTransfer.getDefaultInstance().getIdentifier();
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public int getCategory() {
                return this.category_;
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearCategory() {
                this.bitField0_ &= -3;
                this.category_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public int getBlockStartIndex() {
                return this.blockStartIndex_;
            }

            public Builder setBlockStartIndex(int i) {
                this.blockStartIndex_ = i;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearBlockStartIndex() {
                this.bitField0_ &= -5;
                this.blockStartIndex_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
            public boolean getValidateIntegrity() {
                return this.validateIntegrity_;
            }

            public Builder setValidateIntegrity(boolean z) {
                this.validateIntegrity_ = z;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearValidateIntegrity() {
                this.bitField0_ &= -9;
                this.validateIntegrity_ = false;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3069setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3063mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static RequestBulkDataTransfer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RequestBulkDataTransfer> parser() {
            return PARSER;
        }

        public Parser<RequestBulkDataTransfer> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.RequestBulkDataTransferOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public RequestBulkDataTransfer mo3027getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class BulkDataTransferStart extends GeneratedMessageV3 implements BulkDataTransferStartOrBuilder {
        public static final int BLOCK_COUNT_FIELD_NUMBER = 5;
        public static final int BLOCK_INDEX_FIELD_NUMBER = 4;
        public static final int CATEGORY_FIELD_NUMBER = 2;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        public static final int METADATA_FIELD_NUMBER = 6;
        public static final int SIZE_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int blockCount_;
        private int blockIndex_;
        private int category_;
        private ByteString identifier_;
        private byte memoizedIsInitialized;
        private ByteString metadata_;
        private int size_;
        private static final BulkDataTransferStart DEFAULT_INSTANCE = new BulkDataTransferStart();
        private static final Parser<BulkDataTransferStart> PARSER = new AbstractParser<BulkDataTransferStart>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStart.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public BulkDataTransferStart m2901parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = BulkDataTransferStart.newBuilder();
                try {
                    builderNewBuilder.m2928mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m2907buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m2907buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m2907buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m2907buildPartial());
                }
            }
        };

        private BulkDataTransferStart(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            ByteString byteString = ByteString.EMPTY;
            this.identifier_ = byteString;
            this.category_ = 0;
            this.size_ = 0;
            this.blockIndex_ = 0;
            this.blockCount_ = 0;
            this.metadata_ = byteString;
            this.memoizedIsInitialized = (byte) -1;
        }

        private BulkDataTransferStart() {
            ByteString byteString = ByteString.EMPTY;
            this.category_ = 0;
            this.size_ = 0;
            this.blockIndex_ = 0;
            this.blockCount_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = byteString;
            this.metadata_ = byteString;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new BulkDataTransferStart();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_fieldAccessorTable.ensureFieldAccessorsInitialized(BulkDataTransferStart.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public ByteString getIdentifier() {
            return this.identifier_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public int getSize() {
            return this.size_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public int getBlockIndex() {
            return this.blockIndex_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public int getBlockCount() {
            return this.blockCount_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        public ByteString getMetadata() {
            return this.metadata_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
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
            if (!this.identifier_.isEmpty()) {
                codedOutputStream.writeBytes(1, this.identifier_);
            }
            int i = this.category_;
            if (i != 0) {
                codedOutputStream.writeUInt32(2, i);
            }
            int i2 = this.size_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(3, i2);
            }
            int i3 = this.blockIndex_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(4, i3);
            }
            int i4 = this.blockCount_;
            if (i4 != 0) {
                codedOutputStream.writeUInt32(5, i4);
            }
            if (!this.metadata_.isEmpty()) {
                codedOutputStream.writeBytes(6, this.metadata_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = !this.identifier_.isEmpty() ? CodedOutputStream.computeBytesSize(1, this.identifier_) : 0;
            int i2 = this.category_;
            if (i2 != 0) {
                iComputeBytesSize += CodedOutputStream.computeUInt32Size(2, i2);
            }
            int i3 = this.size_;
            if (i3 != 0) {
                iComputeBytesSize += CodedOutputStream.computeUInt32Size(3, i3);
            }
            int i4 = this.blockIndex_;
            if (i4 != 0) {
                iComputeBytesSize += CodedOutputStream.computeUInt32Size(4, i4);
            }
            int i5 = this.blockCount_;
            if (i5 != 0) {
                iComputeBytesSize += CodedOutputStream.computeUInt32Size(5, i5);
            }
            if (!this.metadata_.isEmpty()) {
                iComputeBytesSize += CodedOutputStream.computeBytesSize(6, this.metadata_);
            }
            int serializedSize = iComputeBytesSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BulkDataTransferStart)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            BulkDataTransferStart bulkDataTransferStart = (BulkDataTransferStart) obj;
            return getIdentifier().equals(bulkDataTransferStart.getIdentifier()) && getCategory() == bulkDataTransferStart.getCategory() && getSize() == bulkDataTransferStart.getSize() && getBlockIndex() == bulkDataTransferStart.getBlockIndex() && getBlockCount() == bulkDataTransferStart.getBlockCount() && getMetadata().equals(bulkDataTransferStart.getMetadata()) && getUnknownFields().equals(bulkDataTransferStart.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIdentifier().hashCode()) * 37) + 2) * 53) + getCategory()) * 37) + 3) * 53) + getSize()) * 37) + 4) * 53) + getBlockIndex()) * 37) + 5) * 53) + getBlockCount()) * 37) + 6) * 53) + getMetadata().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static BulkDataTransferStart parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (BulkDataTransferStart) PARSER.parseFrom(byteBuffer);
        }

        public static BulkDataTransferStart parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BulkDataTransferStart) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static BulkDataTransferStart parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (BulkDataTransferStart) PARSER.parseFrom(byteString);
        }

        public static BulkDataTransferStart parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BulkDataTransferStart) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static BulkDataTransferStart parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (BulkDataTransferStart) PARSER.parseFrom(bArr);
        }

        public static BulkDataTransferStart parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BulkDataTransferStart) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static BulkDataTransferStart parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static BulkDataTransferStart parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BulkDataTransferStart parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static BulkDataTransferStart parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BulkDataTransferStart parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static BulkDataTransferStart parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2898newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m2900toBuilder();
        }

        public static Builder newBuilder(BulkDataTransferStart bulkDataTransferStart) {
            return DEFAULT_INSTANCE.m2900toBuilder().mergeFrom(bulkDataTransferStart);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2900toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m2897newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BulkDataTransferStartOrBuilder {
            private int bitField0_;
            private int blockCount_;
            private int blockIndex_;
            private int category_;
            private ByteString identifier_;
            private ByteString metadata_;
            private int size_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_fieldAccessorTable.ensureFieldAccessorsInitialized(BulkDataTransferStart.class, Builder.class);
            }

            private Builder() {
                ByteString byteString = ByteString.EMPTY;
                this.identifier_ = byteString;
                this.metadata_ = byteString;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                ByteString byteString = ByteString.EMPTY;
                this.identifier_ = byteString;
                this.metadata_ = byteString;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2911clear() {
                super.clear();
                this.bitField0_ = 0;
                ByteString byteString = ByteString.EMPTY;
                this.identifier_ = byteString;
                this.category_ = 0;
                this.size_ = 0;
                this.blockIndex_ = 0;
                this.blockCount_ = 0;
                this.metadata_ = byteString;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferStart mo2895getDefaultInstanceForType() {
                return BulkDataTransferStart.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferStart m2905build() throws UninitializedMessageException {
                BulkDataTransferStart bulkDataTransferStartM2907buildPartial = m2907buildPartial();
                if (bulkDataTransferStartM2907buildPartial.isInitialized()) {
                    return bulkDataTransferStartM2907buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(bulkDataTransferStartM2907buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferStart m2907buildPartial() {
                BulkDataTransferStart bulkDataTransferStart = new BulkDataTransferStart(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(bulkDataTransferStart);
                }
                onBuilt();
                return bulkDataTransferStart;
            }

            private void buildPartial0(BulkDataTransferStart bulkDataTransferStart) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    bulkDataTransferStart.identifier_ = this.identifier_;
                }
                if ((i & 2) != 0) {
                    bulkDataTransferStart.category_ = this.category_;
                }
                if ((i & 4) != 0) {
                    bulkDataTransferStart.size_ = this.size_;
                }
                if ((i & 8) != 0) {
                    bulkDataTransferStart.blockIndex_ = this.blockIndex_;
                }
                if ((i & 16) != 0) {
                    bulkDataTransferStart.blockCount_ = this.blockCount_;
                }
                if ((i & 32) != 0) {
                    bulkDataTransferStart.metadata_ = this.metadata_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2922clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2933setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2913clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2916clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2935setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2903addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2927mergeFrom(Message message) {
                if (message instanceof BulkDataTransferStart) {
                    return mergeFrom((BulkDataTransferStart) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(BulkDataTransferStart bulkDataTransferStart) {
                if (bulkDataTransferStart == BulkDataTransferStart.getDefaultInstance()) {
                    return this;
                }
                ByteString identifier = bulkDataTransferStart.getIdentifier();
                ByteString byteString = ByteString.EMPTY;
                if (identifier != byteString) {
                    setIdentifier(bulkDataTransferStart.getIdentifier());
                }
                if (bulkDataTransferStart.getCategory() != 0) {
                    setCategory(bulkDataTransferStart.getCategory());
                }
                if (bulkDataTransferStart.getSize() != 0) {
                    setSize(bulkDataTransferStart.getSize());
                }
                if (bulkDataTransferStart.getBlockIndex() != 0) {
                    setBlockIndex(bulkDataTransferStart.getBlockIndex());
                }
                if (bulkDataTransferStart.getBlockCount() != 0) {
                    setBlockCount(bulkDataTransferStart.getBlockCount());
                }
                if (bulkDataTransferStart.getMetadata() != byteString) {
                    setMetadata(bulkDataTransferStart.getMetadata());
                }
                m2931mergeUnknownFields(bulkDataTransferStart.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2928mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.identifier_ = codedInputStream.readBytes();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.category_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 2;
                                } else if (tag == 24) {
                                    this.size_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 4;
                                } else if (tag == 32) {
                                    this.blockIndex_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 8;
                                } else if (tag == 40) {
                                    this.blockCount_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 16;
                                } else if (tag == 50) {
                                    this.metadata_ = codedInputStream.readBytes();
                                    this.bitField0_ |= 32;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public ByteString getIdentifier() {
                return this.identifier_;
            }

            public Builder setIdentifier(ByteString byteString) {
                byteString.getClass();
                this.identifier_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearIdentifier() {
                this.bitField0_ &= -2;
                this.identifier_ = BulkDataTransferStart.getDefaultInstance().getIdentifier();
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public int getCategory() {
                return this.category_;
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearCategory() {
                this.bitField0_ &= -3;
                this.category_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public int getSize() {
                return this.size_;
            }

            public Builder setSize(int i) {
                this.size_ = i;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearSize() {
                this.bitField0_ &= -5;
                this.size_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public int getBlockIndex() {
                return this.blockIndex_;
            }

            public Builder setBlockIndex(int i) {
                this.blockIndex_ = i;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearBlockIndex() {
                this.bitField0_ &= -9;
                this.blockIndex_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public int getBlockCount() {
                return this.blockCount_;
            }

            public Builder setBlockCount(int i) {
                this.blockCount_ = i;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder clearBlockCount() {
                this.bitField0_ &= -17;
                this.blockCount_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
            public ByteString getMetadata() {
                return this.metadata_;
            }

            public Builder setMetadata(ByteString byteString) {
                byteString.getClass();
                this.metadata_ = byteString;
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder clearMetadata() {
                this.bitField0_ &= -33;
                this.metadata_ = BulkDataTransferStart.getDefaultInstance().getMetadata();
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m2937setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m2931mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static BulkDataTransferStart getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<BulkDataTransferStart> parser() {
            return PARSER;
        }

        public Parser<BulkDataTransferStart> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferStartOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public BulkDataTransferStart mo2895getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class BulkDataTransferComplete extends GeneratedMessageV3 implements BulkDataTransferCompleteOrBuilder {
        public static final int CATEGORY_FIELD_NUMBER = 2;
        public static final int CHECKSUM_FIELD_NUMBER = 3;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int category_;
        private ByteString checksum_;
        private ByteString identifier_;
        private byte memoizedIsInitialized;
        private static final BulkDataTransferComplete DEFAULT_INSTANCE = new BulkDataTransferComplete();
        private static final Parser<BulkDataTransferComplete> PARSER = new AbstractParser<BulkDataTransferComplete>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferComplete.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public BulkDataTransferComplete m2857parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = BulkDataTransferComplete.newBuilder();
                try {
                    builderNewBuilder.m2884mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m2863buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m2863buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m2863buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m2863buildPartial());
                }
            }
        };

        private BulkDataTransferComplete(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            ByteString byteString = ByteString.EMPTY;
            this.identifier_ = byteString;
            this.category_ = 0;
            this.checksum_ = byteString;
            this.memoizedIsInitialized = (byte) -1;
        }

        private BulkDataTransferComplete() {
            ByteString byteString = ByteString.EMPTY;
            this.category_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = byteString;
            this.checksum_ = byteString;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new BulkDataTransferComplete();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_fieldAccessorTable.ensureFieldAccessorsInitialized(BulkDataTransferComplete.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
        public ByteString getIdentifier() {
            return this.identifier_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
        public ByteString getChecksum() {
            return this.checksum_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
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
            if (!this.identifier_.isEmpty()) {
                codedOutputStream.writeBytes(1, this.identifier_);
            }
            int i = this.category_;
            if (i != 0) {
                codedOutputStream.writeUInt32(2, i);
            }
            if (!this.checksum_.isEmpty()) {
                codedOutputStream.writeBytes(3, this.checksum_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = !this.identifier_.isEmpty() ? CodedOutputStream.computeBytesSize(1, this.identifier_) : 0;
            int i2 = this.category_;
            if (i2 != 0) {
                iComputeBytesSize += CodedOutputStream.computeUInt32Size(2, i2);
            }
            if (!this.checksum_.isEmpty()) {
                iComputeBytesSize += CodedOutputStream.computeBytesSize(3, this.checksum_);
            }
            int serializedSize = iComputeBytesSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BulkDataTransferComplete)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            BulkDataTransferComplete bulkDataTransferComplete = (BulkDataTransferComplete) obj;
            return getIdentifier().equals(bulkDataTransferComplete.getIdentifier()) && getCategory() == bulkDataTransferComplete.getCategory() && getChecksum().equals(bulkDataTransferComplete.getChecksum()) && getUnknownFields().equals(bulkDataTransferComplete.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIdentifier().hashCode()) * 37) + 2) * 53) + getCategory()) * 37) + 3) * 53) + getChecksum().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static BulkDataTransferComplete parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (BulkDataTransferComplete) PARSER.parseFrom(byteBuffer);
        }

        public static BulkDataTransferComplete parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BulkDataTransferComplete) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static BulkDataTransferComplete parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (BulkDataTransferComplete) PARSER.parseFrom(byteString);
        }

        public static BulkDataTransferComplete parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BulkDataTransferComplete) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static BulkDataTransferComplete parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (BulkDataTransferComplete) PARSER.parseFrom(bArr);
        }

        public static BulkDataTransferComplete parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (BulkDataTransferComplete) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static BulkDataTransferComplete parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static BulkDataTransferComplete parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BulkDataTransferComplete parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static BulkDataTransferComplete parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BulkDataTransferComplete parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static BulkDataTransferComplete parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2854newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m2856toBuilder();
        }

        public static Builder newBuilder(BulkDataTransferComplete bulkDataTransferComplete) {
            return DEFAULT_INSTANCE.m2856toBuilder().mergeFrom(bulkDataTransferComplete);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2856toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m2853newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BulkDataTransferCompleteOrBuilder {
            private int bitField0_;
            private int category_;
            private ByteString checksum_;
            private ByteString identifier_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_fieldAccessorTable.ensureFieldAccessorsInitialized(BulkDataTransferComplete.class, Builder.class);
            }

            private Builder() {
                ByteString byteString = ByteString.EMPTY;
                this.identifier_ = byteString;
                this.checksum_ = byteString;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                ByteString byteString = ByteString.EMPTY;
                this.identifier_ = byteString;
                this.checksum_ = byteString;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2867clear() {
                super.clear();
                this.bitField0_ = 0;
                ByteString byteString = ByteString.EMPTY;
                this.identifier_ = byteString;
                this.category_ = 0;
                this.checksum_ = byteString;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferComplete mo2851getDefaultInstanceForType() {
                return BulkDataTransferComplete.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferComplete m2861build() throws UninitializedMessageException {
                BulkDataTransferComplete bulkDataTransferCompleteM2863buildPartial = m2863buildPartial();
                if (bulkDataTransferCompleteM2863buildPartial.isInitialized()) {
                    return bulkDataTransferCompleteM2863buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(bulkDataTransferCompleteM2863buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BulkDataTransferComplete m2863buildPartial() {
                BulkDataTransferComplete bulkDataTransferComplete = new BulkDataTransferComplete(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(bulkDataTransferComplete);
                }
                onBuilt();
                return bulkDataTransferComplete;
            }

            private void buildPartial0(BulkDataTransferComplete bulkDataTransferComplete) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    bulkDataTransferComplete.identifier_ = this.identifier_;
                }
                if ((i & 2) != 0) {
                    bulkDataTransferComplete.category_ = this.category_;
                }
                if ((i & 4) != 0) {
                    bulkDataTransferComplete.checksum_ = this.checksum_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2878clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2889setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2869clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2872clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2891setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2859addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2883mergeFrom(Message message) {
                if (message instanceof BulkDataTransferComplete) {
                    return mergeFrom((BulkDataTransferComplete) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(BulkDataTransferComplete bulkDataTransferComplete) {
                if (bulkDataTransferComplete == BulkDataTransferComplete.getDefaultInstance()) {
                    return this;
                }
                ByteString identifier = bulkDataTransferComplete.getIdentifier();
                ByteString byteString = ByteString.EMPTY;
                if (identifier != byteString) {
                    setIdentifier(bulkDataTransferComplete.getIdentifier());
                }
                if (bulkDataTransferComplete.getCategory() != 0) {
                    setCategory(bulkDataTransferComplete.getCategory());
                }
                if (bulkDataTransferComplete.getChecksum() != byteString) {
                    setChecksum(bulkDataTransferComplete.getChecksum());
                }
                m2887mergeUnknownFields(bulkDataTransferComplete.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2884mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.identifier_ = codedInputStream.readBytes();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.category_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    this.checksum_ = codedInputStream.readBytes();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            public ByteString getIdentifier() {
                return this.identifier_;
            }

            public Builder setIdentifier(ByteString byteString) {
                byteString.getClass();
                this.identifier_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearIdentifier() {
                this.bitField0_ &= -2;
                this.identifier_ = BulkDataTransferComplete.getDefaultInstance().getIdentifier();
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            public int getCategory() {
                return this.category_;
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearCategory() {
                this.bitField0_ &= -3;
                this.category_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
            public ByteString getChecksum() {
                return this.checksum_;
            }

            public Builder setChecksum(ByteString byteString) {
                byteString.getClass();
                this.checksum_ = byteString;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearChecksum() {
                this.bitField0_ &= -5;
                this.checksum_ = BulkDataTransferComplete.getDefaultInstance().getChecksum();
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m2893setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m2887mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static BulkDataTransferComplete getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<BulkDataTransferComplete> parser() {
            return PARSER;
        }

        public Parser<BulkDataTransferComplete> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.BulkDataTransferCompleteOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public BulkDataTransferComplete mo2851getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class StopBulkDataTransfer extends GeneratedMessageV3 implements StopBulkDataTransferOrBuilder {
        private static final StopBulkDataTransfer DEFAULT_INSTANCE = new StopBulkDataTransfer();
        private static final Parser<StopBulkDataTransfer> PARSER = new AbstractParser<StopBulkDataTransfer>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransfer.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public StopBulkDataTransfer m3077parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = StopBulkDataTransfer.newBuilder();
                try {
                    builderNewBuilder.m3104mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m3083buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m3083buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m3083buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m3083buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        private StopBulkDataTransfer(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private StopBulkDataTransfer() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new StopBulkDataTransfer();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_fieldAccessorTable.ensureFieldAccessorsInitialized(StopBulkDataTransfer.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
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
            if (obj instanceof StopBulkDataTransfer) {
                return getUnknownFields().equals(((StopBulkDataTransfer) obj).getUnknownFields());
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

        public static StopBulkDataTransfer parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (StopBulkDataTransfer) PARSER.parseFrom(byteBuffer);
        }

        public static StopBulkDataTransfer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StopBulkDataTransfer) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static StopBulkDataTransfer parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (StopBulkDataTransfer) PARSER.parseFrom(byteString);
        }

        public static StopBulkDataTransfer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StopBulkDataTransfer) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static StopBulkDataTransfer parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (StopBulkDataTransfer) PARSER.parseFrom(bArr);
        }

        public static StopBulkDataTransfer parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StopBulkDataTransfer) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static StopBulkDataTransfer parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static StopBulkDataTransfer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StopBulkDataTransfer parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static StopBulkDataTransfer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StopBulkDataTransfer parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static StopBulkDataTransfer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3074newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3076toBuilder();
        }

        public static Builder newBuilder(StopBulkDataTransfer stopBulkDataTransfer) {
            return DEFAULT_INSTANCE.m3076toBuilder().mergeFrom(stopBulkDataTransfer);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3076toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m3073newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements StopBulkDataTransferOrBuilder {
            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_fieldAccessorTable.ensureFieldAccessorsInitialized(StopBulkDataTransfer.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3087clear() {
                super.clear();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StopBulkDataTransfer mo3071getDefaultInstanceForType() {
                return StopBulkDataTransfer.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StopBulkDataTransfer m3081build() throws UninitializedMessageException {
                StopBulkDataTransfer stopBulkDataTransferM3083buildPartial = m3083buildPartial();
                if (stopBulkDataTransferM3083buildPartial.isInitialized()) {
                    return stopBulkDataTransferM3083buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(stopBulkDataTransferM3083buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StopBulkDataTransfer m3083buildPartial() {
                StopBulkDataTransfer stopBulkDataTransfer = new StopBulkDataTransfer(this);
                onBuilt();
                return stopBulkDataTransfer;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3098clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3109setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3089clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3092clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3111setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3079addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3103mergeFrom(Message message) {
                if (message instanceof StopBulkDataTransfer) {
                    return mergeFrom((StopBulkDataTransfer) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(StopBulkDataTransfer stopBulkDataTransfer) {
                if (stopBulkDataTransfer == StopBulkDataTransfer.getDefaultInstance()) {
                    return this;
                }
                m3107mergeUnknownFields(stopBulkDataTransfer.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3104mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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
            public final Builder m3113setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3107mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static StopBulkDataTransfer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<StopBulkDataTransfer> parser() {
            return PARSER;
        }

        public Parser<StopBulkDataTransfer> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.StopBulkDataTransferOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public StopBulkDataTransfer mo3071getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class NotifyBulkDataAvailable extends GeneratedMessageV3 implements NotifyBulkDataAvailableOrBuilder {
        public static final int CATEGORY_FIELD_NUMBER = 2;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int category_;
        private ByteString identifier_;
        private byte memoizedIsInitialized;
        private static final NotifyBulkDataAvailable DEFAULT_INSTANCE = new NotifyBulkDataAvailable();
        private static final Parser<NotifyBulkDataAvailable> PARSER = new AbstractParser<NotifyBulkDataAvailable>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailable.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public NotifyBulkDataAvailable m2989parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = NotifyBulkDataAvailable.newBuilder();
                try {
                    builderNewBuilder.m3016mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m2995buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m2995buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m2995buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m2995buildPartial());
                }
            }
        };

        private NotifyBulkDataAvailable(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.identifier_ = ByteString.EMPTY;
            this.category_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private NotifyBulkDataAvailable() {
            ByteString byteString = ByteString.EMPTY;
            this.category_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = byteString;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new NotifyBulkDataAvailable();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_fieldAccessorTable.ensureFieldAccessorsInitialized(NotifyBulkDataAvailable.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
        public ByteString getIdentifier() {
            return this.identifier_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
        public int getCategory() {
            return this.category_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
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
            if (!this.identifier_.isEmpty()) {
                codedOutputStream.writeBytes(1, this.identifier_);
            }
            int i = this.category_;
            if (i != 0) {
                codedOutputStream.writeUInt32(2, i);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = !this.identifier_.isEmpty() ? CodedOutputStream.computeBytesSize(1, this.identifier_) : 0;
            int i2 = this.category_;
            if (i2 != 0) {
                iComputeBytesSize += CodedOutputStream.computeUInt32Size(2, i2);
            }
            int serializedSize = iComputeBytesSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NotifyBulkDataAvailable)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            NotifyBulkDataAvailable notifyBulkDataAvailable = (NotifyBulkDataAvailable) obj;
            return getIdentifier().equals(notifyBulkDataAvailable.getIdentifier()) && getCategory() == notifyBulkDataAvailable.getCategory() && getUnknownFields().equals(notifyBulkDataAvailable.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIdentifier().hashCode()) * 37) + 2) * 53) + getCategory()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static NotifyBulkDataAvailable parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (NotifyBulkDataAvailable) PARSER.parseFrom(byteBuffer);
        }

        public static NotifyBulkDataAvailable parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyBulkDataAvailable) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static NotifyBulkDataAvailable parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (NotifyBulkDataAvailable) PARSER.parseFrom(byteString);
        }

        public static NotifyBulkDataAvailable parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyBulkDataAvailable) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static NotifyBulkDataAvailable parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (NotifyBulkDataAvailable) PARSER.parseFrom(bArr);
        }

        public static NotifyBulkDataAvailable parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NotifyBulkDataAvailable) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static NotifyBulkDataAvailable parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static NotifyBulkDataAvailable parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NotifyBulkDataAvailable parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static NotifyBulkDataAvailable parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NotifyBulkDataAvailable parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static NotifyBulkDataAvailable parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2986newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m2988toBuilder();
        }

        public static Builder newBuilder(NotifyBulkDataAvailable notifyBulkDataAvailable) {
            return DEFAULT_INSTANCE.m2988toBuilder().mergeFrom(notifyBulkDataAvailable);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m2988toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m2985newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements NotifyBulkDataAvailableOrBuilder {
            private int bitField0_;
            private int category_;
            private ByteString identifier_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_fieldAccessorTable.ensureFieldAccessorsInitialized(NotifyBulkDataAvailable.class, Builder.class);
            }

            private Builder() {
                this.identifier_ = ByteString.EMPTY;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.identifier_ = ByteString.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2999clear() {
                super.clear();
                this.bitField0_ = 0;
                this.identifier_ = ByteString.EMPTY;
                this.category_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Bulkdata.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyBulkDataAvailable mo2983getDefaultInstanceForType() {
                return NotifyBulkDataAvailable.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyBulkDataAvailable m2993build() throws UninitializedMessageException {
                NotifyBulkDataAvailable notifyBulkDataAvailableM2995buildPartial = m2995buildPartial();
                if (notifyBulkDataAvailableM2995buildPartial.isInitialized()) {
                    return notifyBulkDataAvailableM2995buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(notifyBulkDataAvailableM2995buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyBulkDataAvailable m2995buildPartial() {
                NotifyBulkDataAvailable notifyBulkDataAvailable = new NotifyBulkDataAvailable(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(notifyBulkDataAvailable);
                }
                onBuilt();
                return notifyBulkDataAvailable;
            }

            private void buildPartial0(NotifyBulkDataAvailable notifyBulkDataAvailable) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    notifyBulkDataAvailable.identifier_ = this.identifier_;
                }
                if ((i & 2) != 0) {
                    notifyBulkDataAvailable.category_ = this.category_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3010clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3021setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3001clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3004clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3023setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m2991addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3015mergeFrom(Message message) {
                if (message instanceof NotifyBulkDataAvailable) {
                    return mergeFrom((NotifyBulkDataAvailable) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(NotifyBulkDataAvailable notifyBulkDataAvailable) {
                if (notifyBulkDataAvailable == NotifyBulkDataAvailable.getDefaultInstance()) {
                    return this;
                }
                if (notifyBulkDataAvailable.getIdentifier() != ByteString.EMPTY) {
                    setIdentifier(notifyBulkDataAvailable.getIdentifier());
                }
                if (notifyBulkDataAvailable.getCategory() != 0) {
                    setCategory(notifyBulkDataAvailable.getCategory());
                }
                m3019mergeUnknownFields(notifyBulkDataAvailable.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3016mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.identifier_ = codedInputStream.readBytes();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.category_ = codedInputStream.readUInt32();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
            public ByteString getIdentifier() {
                return this.identifier_;
            }

            public Builder setIdentifier(ByteString byteString) {
                byteString.getClass();
                this.identifier_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearIdentifier() {
                this.bitField0_ &= -2;
                this.identifier_ = NotifyBulkDataAvailable.getDefaultInstance().getIdentifier();
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
            public int getCategory() {
                return this.category_;
            }

            public Builder setCategory(int i) {
                this.category_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearCategory() {
                this.bitField0_ &= -3;
                this.category_ = 0;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3025setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3019mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static NotifyBulkDataAvailable getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<NotifyBulkDataAvailable> parser() {
            return PARSER;
        }

        public Parser<NotifyBulkDataAvailable> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Bulkdata.NotifyBulkDataAvailableOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public NotifyBulkDataAvailable mo2983getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetBulkDataManifest_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Category", "ManifestOptions"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataManifestEntry_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Identifier", "Category", "ManifestIndex", "ManifestCount", "CategorySpecificData"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_RequestBulkDataTransfer_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Identifier", "Category", "BlockStartIndex", "ValidateIntegrity"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_descriptor = descriptor5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferStart_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Identifier", "Category", "Size", "BlockIndex", "BlockCount", "Metadata"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_descriptor = descriptor6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_BulkDataTransferComplete_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Identifier", "Category", "Checksum"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_descriptor = descriptor7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopBulkDataTransfer_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[0]);
        Descriptors.Descriptor descriptor8 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_descriptor = descriptor8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyBulkDataAvailable_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"Identifier", "Category"});
    }
}
