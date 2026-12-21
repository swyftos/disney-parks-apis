package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources;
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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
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
public final class AlexaModeController {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0019AlexaModeController.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\u001a\u000fResources.proto\"®\u0003\n\u0011ModeConfiguration\u0012\u000f\n\u0007ordered\u0018\u0001 \u0001(\b\u0012|\n\u000esupportedModes\u0018\u0002 \u0003(\u000b2d.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ModeConfiguration.SupportedMode\u001a\u0089\u0002\n\rSupportedMode\u0012\r\n\u0005value\u0018\u0001 \u0001(\t\u0012\u0089\u0001\n\rmodeResources\u0018\u0002 \u0001(\u000b2r.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ModeConfiguration.SupportedMode.ModeResources\u001a]\n\rModeResources\u0012L\n\rfriendlyNames\u0018\u0001 \u0003(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Label\"\u0014\n\u0004Mode\u0012\f\n\u0004mode\u0018\u0001 \u0001(\t\"\u0017\n\u0007SetMode\u0012\f\n\u0004mode\u0018\u0001 \u0001(\t\"\u001f\n\nAdjustMode\u0012\u0011\n\tmodeDelta\u0018\u0001 \u0001(\u0012b\u0006proto3"}, new Descriptors.FileDescriptor[]{Resources.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_fieldAccessorTable;

    public interface AdjustModeOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo7962getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo7962getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        long getModeDelta();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface ModeConfigurationOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo8050getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo8050getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        boolean getOrdered();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        ModeConfiguration.SupportedMode getSupportedModes(int i);

        int getSupportedModesCount();

        List<ModeConfiguration.SupportedMode> getSupportedModesList();

        ModeConfiguration.SupportedModeOrBuilder getSupportedModesOrBuilder(int i);

        List<? extends ModeConfiguration.SupportedModeOrBuilder> getSupportedModesOrBuilderList();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface ModeOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo8006getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo8006getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        String getMode();

        ByteString getModeBytes();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface SetModeOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo8182getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo8182getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        String getMode();

        ByteString getModeBytes();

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

    private AlexaModeController() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class ModeConfiguration extends GeneratedMessageV3 implements ModeConfigurationOrBuilder {
        public static final int ORDERED_FIELD_NUMBER = 1;
        public static final int SUPPORTEDMODES_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private boolean ordered_;
        private List<SupportedMode> supportedModes_;
        private static final ModeConfiguration DEFAULT_INSTANCE = new ModeConfiguration();
        private static final Parser<ModeConfiguration> PARSER = new AbstractParser<ModeConfiguration>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ModeConfiguration m8056parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = ModeConfiguration.newBuilder();
                try {
                    builderNewBuilder.m8083mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m8062buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m8062buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m8062buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m8062buildPartial());
                }
            }
        };

        public interface SupportedModeOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ Message mo8094getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ MessageLite mo8094getDefaultInstanceForType();

            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            SupportedMode.ModeResources getModeResources();

            SupportedMode.ModeResourcesOrBuilder getModeResourcesOrBuilder();

            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ UnknownFieldSet getUnknownFields();

            String getValue();

            ByteString getValueBytes();

            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            boolean hasModeResources();

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ boolean isInitialized();
        }

        private ModeConfiguration(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.ordered_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        private ModeConfiguration() {
            this.ordered_ = false;
            this.memoizedIsInitialized = (byte) -1;
            this.supportedModes_ = Collections.EMPTY_LIST;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ModeConfiguration();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(ModeConfiguration.class, Builder.class);
        }

        public static final class SupportedMode extends GeneratedMessageV3 implements SupportedModeOrBuilder {
            public static final int MODERESOURCES_FIELD_NUMBER = 2;
            public static final int VALUE_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private ModeResources modeResources_;
            private volatile Object value_;
            private static final SupportedMode DEFAULT_INSTANCE = new SupportedMode();
            private static final Parser<SupportedMode> PARSER = new AbstractParser<SupportedMode>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.1
                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
                /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
                public SupportedMode m8100parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = SupportedMode.newBuilder();
                    try {
                        builderNewBuilder.m8127mergeFrom(codedInputStream, extensionRegistryLite);
                        return builderNewBuilder.m8106buildPartial();
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m8106buildPartial());
                    } catch (UninitializedMessageException e2) {
                        throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m8106buildPartial());
                    } catch (InvalidProtocolBufferException e3) {
                        throw e3.setUnfinishedMessage(builderNewBuilder.m8106buildPartial());
                    }
                }
            };

            public interface ModeResourcesOrBuilder extends MessageOrBuilder {
                /* synthetic */ List findInitializationErrors();

                /* synthetic */ Map getAllFields();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* synthetic */ Message mo8138getDefaultInstanceForType();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* synthetic */ MessageLite mo8138getDefaultInstanceForType();

                /* synthetic */ Descriptors.Descriptor getDescriptorForType();

                /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

                Resources.Label getFriendlyNames(int i);

                int getFriendlyNamesCount();

                List<Resources.Label> getFriendlyNamesList();

                Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i);

                List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList();

                /* synthetic */ String getInitializationErrorString();

                /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

                /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

                /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

                /* synthetic */ UnknownFieldSet getUnknownFields();

                /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

                /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

                /* synthetic */ boolean isInitialized();
            }

            private SupportedMode(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.value_ = "";
                this.memoizedIsInitialized = (byte) -1;
            }

            private SupportedMode() {
                this.value_ = "";
                this.memoizedIsInitialized = (byte) -1;
                this.value_ = "";
            }

            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new SupportedMode();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return ((GeneratedMessageV3) this).unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_fieldAccessorTable.ensureFieldAccessorsInitialized(SupportedMode.class, Builder.class);
            }

            public static final class ModeResources extends GeneratedMessageV3 implements ModeResourcesOrBuilder {
                public static final int FRIENDLYNAMES_FIELD_NUMBER = 1;
                private static final long serialVersionUID = 0;
                private List<Resources.Label> friendlyNames_;
                private byte memoizedIsInitialized;
                private static final ModeResources DEFAULT_INSTANCE = new ModeResources();
                private static final Parser<ModeResources> PARSER = new AbstractParser<ModeResources>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResources.1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
                    /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
                    public ModeResources m8144parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        Builder builderNewBuilder = ModeResources.newBuilder();
                        try {
                            builderNewBuilder.m8171mergeFrom(codedInputStream, extensionRegistryLite);
                            return builderNewBuilder.m8150buildPartial();
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m8150buildPartial());
                        } catch (UninitializedMessageException e2) {
                            throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m8150buildPartial());
                        } catch (InvalidProtocolBufferException e3) {
                            throw e3.setUnfinishedMessage(builderNewBuilder.m8150buildPartial());
                        }
                    }
                };

                private ModeResources(GeneratedMessageV3.Builder<?> builder) {
                    super(builder);
                    this.memoizedIsInitialized = (byte) -1;
                }

                private ModeResources() {
                    this.memoizedIsInitialized = (byte) -1;
                    this.friendlyNames_ = Collections.EMPTY_LIST;
                }

                protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                    return new ModeResources();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                public final UnknownFieldSet getUnknownFields() {
                    return ((GeneratedMessageV3) this).unknownFields;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_descriptor;
                }

                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_fieldAccessorTable.ensureFieldAccessorsInitialized(ModeResources.class, Builder.class);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                public List<Resources.Label> getFriendlyNamesList() {
                    return this.friendlyNames_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
                    return this.friendlyNames_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                public int getFriendlyNamesCount() {
                    return this.friendlyNames_.size();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                public Resources.Label getFriendlyNames(int i) {
                    return this.friendlyNames_.get(i);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
                    return this.friendlyNames_.get(i);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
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
                    for (int i = 0; i < this.friendlyNames_.size(); i++) {
                        codedOutputStream.writeMessage(1, this.friendlyNames_.get(i));
                    }
                    getUnknownFields().writeTo(codedOutputStream);
                }

                public int getSerializedSize() {
                    int i = ((AbstractMessage) this).memoizedSize;
                    if (i != -1) {
                        return i;
                    }
                    int iComputeMessageSize = 0;
                    for (int i2 = 0; i2 < this.friendlyNames_.size(); i2++) {
                        iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.friendlyNames_.get(i2));
                    }
                    int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
                    ((AbstractMessage) this).memoizedSize = serializedSize;
                    return serializedSize;
                }

                public boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof ModeResources)) {
                        return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
                    }
                    ModeResources modeResources = (ModeResources) obj;
                    return getFriendlyNamesList().equals(modeResources.getFriendlyNamesList()) && getUnknownFields().equals(modeResources.getUnknownFields());
                }

                public int hashCode() {
                    int i = ((AbstractMessageLite) this).memoizedHashCode;
                    if (i != 0) {
                        return i;
                    }
                    int iHashCode = 779 + getDescriptor().hashCode();
                    if (getFriendlyNamesCount() > 0) {
                        iHashCode = (((iHashCode * 37) + 1) * 53) + getFriendlyNamesList().hashCode();
                    }
                    int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                    ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
                    return iHashCode2;
                }

                public static ModeResources parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return (ModeResources) PARSER.parseFrom(byteBuffer);
                }

                public static ModeResources parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (ModeResources) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
                }

                public static ModeResources parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return (ModeResources) PARSER.parseFrom(byteString);
                }

                public static ModeResources parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (ModeResources) PARSER.parseFrom(byteString, extensionRegistryLite);
                }

                public static ModeResources parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return (ModeResources) PARSER.parseFrom(bArr);
                }

                public static ModeResources parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (ModeResources) PARSER.parseFrom(bArr, extensionRegistryLite);
                }

                public static ModeResources parseFrom(InputStream inputStream) throws IOException {
                    return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
                }

                public static ModeResources parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
                }

                public static ModeResources parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
                }

                public static ModeResources parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
                }

                public static ModeResources parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
                }

                public static ModeResources parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
                }

                /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8141newBuilderForType() {
                    return newBuilder();
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.m8143toBuilder();
                }

                public static Builder newBuilder(ModeResources modeResources) {
                    return DEFAULT_INSTANCE.m8143toBuilder().mergeFrom(modeResources);
                }

                /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8143toBuilder() {
                    return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
                public Builder m8140newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                    return new Builder(builderParent);
                }

                public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ModeResourcesOrBuilder {
                    private int bitField0_;
                    private RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> friendlyNamesBuilder_;
                    private List<Resources.Label> friendlyNames_;

                    private void buildPartial0(ModeResources modeResources) {
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public final boolean isInitialized() {
                        return true;
                    }

                    public static final Descriptors.Descriptor getDescriptor() {
                        return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_descriptor;
                    }

                    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                        return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_fieldAccessorTable.ensureFieldAccessorsInitialized(ModeResources.class, Builder.class);
                    }

                    private Builder() {
                        this.friendlyNames_ = Collections.EMPTY_LIST;
                    }

                    private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                        super(builderParent);
                        this.friendlyNames_ = Collections.EMPTY_LIST;
                    }

                    /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8154clear() {
                        super.clear();
                        this.bitField0_ = 0;
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            this.friendlyNames_ = Collections.EMPTY_LIST;
                        } else {
                            this.friendlyNames_ = null;
                            repeatedFieldBuilderV3.clear();
                        }
                        this.bitField0_ &= -2;
                        return this;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public Descriptors.Descriptor getDescriptorForType() {
                        return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_descriptor;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public ModeResources mo8138getDefaultInstanceForType() {
                        return ModeResources.getDefaultInstance();
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                    /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public ModeResources m8148build() throws UninitializedMessageException {
                        ModeResources modeResourcesM8150buildPartial = m8150buildPartial();
                        if (modeResourcesM8150buildPartial.isInitialized()) {
                            return modeResourcesM8150buildPartial;
                        }
                        throw AbstractMessage.Builder.newUninitializedMessageException(modeResourcesM8150buildPartial);
                    }

                    /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public ModeResources m8150buildPartial() {
                        ModeResources modeResources = new ModeResources(this);
                        buildPartialRepeatedFields(modeResources);
                        if (this.bitField0_ != 0) {
                            buildPartial0(modeResources);
                        }
                        onBuilt();
                        return modeResources;
                    }

                    private void buildPartialRepeatedFields(ModeResources modeResources) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 != null) {
                            modeResources.friendlyNames_ = repeatedFieldBuilderV3.build();
                            return;
                        }
                        if ((this.bitField0_ & 1) != 0) {
                            this.friendlyNames_ = Collections.unmodifiableList(this.friendlyNames_);
                            this.bitField0_ &= -2;
                        }
                        modeResources.friendlyNames_ = this.friendlyNames_;
                    }

                    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8165clone() {
                        return (Builder) super.clone();
                    }

                    /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8176setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                        return (Builder) super.setField(fieldDescriptor, obj);
                    }

                    /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8156clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                        return (Builder) super.clearField(fieldDescriptor);
                    }

                    /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8159clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                        return (Builder) super.clearOneof(oneofDescriptor);
                    }

                    /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8178setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                        return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
                    }

                    /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8146addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                        return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8170mergeFrom(Message message) {
                        if (message instanceof ModeResources) {
                            return mergeFrom((ModeResources) message);
                        }
                        super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                        return this;
                    }

                    public Builder mergeFrom(ModeResources modeResources) {
                        if (modeResources == ModeResources.getDefaultInstance()) {
                            return this;
                        }
                        if (this.friendlyNamesBuilder_ == null) {
                            if (!modeResources.friendlyNames_.isEmpty()) {
                                if (this.friendlyNames_.isEmpty()) {
                                    this.friendlyNames_ = modeResources.friendlyNames_;
                                    this.bitField0_ &= -2;
                                } else {
                                    ensureFriendlyNamesIsMutable();
                                    this.friendlyNames_.addAll(modeResources.friendlyNames_);
                                }
                                onChanged();
                            }
                        } else if (!modeResources.friendlyNames_.isEmpty()) {
                            if (!this.friendlyNamesBuilder_.isEmpty()) {
                                this.friendlyNamesBuilder_.addAllMessages(modeResources.friendlyNames_);
                            } else {
                                this.friendlyNamesBuilder_.dispose();
                                this.friendlyNamesBuilder_ = null;
                                this.friendlyNames_ = modeResources.friendlyNames_;
                                this.bitField0_ &= -2;
                                this.friendlyNamesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getFriendlyNamesFieldBuilder() : null;
                            }
                        }
                        m8174mergeUnknownFields(modeResources.getUnknownFields());
                        onChanged();
                        return this;
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8171mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        extensionRegistryLite.getClass();
                        boolean z = false;
                        while (!z) {
                            try {
                                try {
                                    int tag = codedInputStream.readTag();
                                    if (tag != 0) {
                                        if (tag == 10) {
                                            Resources.Label message = codedInputStream.readMessage(Resources.Label.parser(), extensionRegistryLite);
                                            RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                                            if (repeatedFieldBuilderV3 == null) {
                                                ensureFriendlyNamesIsMutable();
                                                this.friendlyNames_.add(message);
                                            } else {
                                                repeatedFieldBuilderV3.addMessage(message);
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

                    private void ensureFriendlyNamesIsMutable() {
                        if ((this.bitField0_ & 1) == 0) {
                            this.friendlyNames_ = new ArrayList(this.friendlyNames_);
                            this.bitField0_ |= 1;
                        }
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public List<Resources.Label> getFriendlyNamesList() {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            return Collections.unmodifiableList(this.friendlyNames_);
                        }
                        return repeatedFieldBuilderV3.getMessageList();
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public int getFriendlyNamesCount() {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            return this.friendlyNames_.size();
                        }
                        return repeatedFieldBuilderV3.getCount();
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public Resources.Label getFriendlyNames(int i) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            return this.friendlyNames_.get(i);
                        }
                        return repeatedFieldBuilderV3.getMessage(i);
                    }

                    public Builder setFriendlyNames(int i, Resources.Label label) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            label.getClass();
                            ensureFriendlyNamesIsMutable();
                            this.friendlyNames_.set(i, label);
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.setMessage(i, label);
                        return this;
                    }

                    public Builder setFriendlyNames(int i, Resources.Label.Builder builder) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            ensureFriendlyNamesIsMutable();
                            this.friendlyNames_.set(i, builder.m9279build());
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.setMessage(i, builder.m9279build());
                        return this;
                    }

                    public Builder addFriendlyNames(Resources.Label label) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            label.getClass();
                            ensureFriendlyNamesIsMutable();
                            this.friendlyNames_.add(label);
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.addMessage(label);
                        return this;
                    }

                    public Builder addFriendlyNames(int i, Resources.Label label) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            label.getClass();
                            ensureFriendlyNamesIsMutable();
                            this.friendlyNames_.add(i, label);
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.addMessage(i, label);
                        return this;
                    }

                    public Builder addFriendlyNames(Resources.Label.Builder builder) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            ensureFriendlyNamesIsMutable();
                            this.friendlyNames_.add(builder.m9279build());
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.addMessage(builder.m9279build());
                        return this;
                    }

                    public Builder addFriendlyNames(int i, Resources.Label.Builder builder) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            ensureFriendlyNamesIsMutable();
                            this.friendlyNames_.add(i, builder.m9279build());
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.addMessage(i, builder.m9279build());
                        return this;
                    }

                    public Builder addAllFriendlyNames(Iterable<? extends Resources.Label> iterable) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            ensureFriendlyNamesIsMutable();
                            AbstractMessageLite.Builder.addAll(iterable, this.friendlyNames_);
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.addAllMessages(iterable);
                        return this;
                    }

                    public Builder clearFriendlyNames() {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            this.friendlyNames_ = Collections.EMPTY_LIST;
                            this.bitField0_ &= -2;
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.clear();
                        return this;
                    }

                    public Builder removeFriendlyNames(int i) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            ensureFriendlyNamesIsMutable();
                            this.friendlyNames_.remove(i);
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.remove(i);
                        return this;
                    }

                    public Resources.Label.Builder getFriendlyNamesBuilder(int i) {
                        return getFriendlyNamesFieldBuilder().getBuilder(i);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            return this.friendlyNames_.get(i);
                        }
                        return (Resources.LabelOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 != null) {
                            return repeatedFieldBuilderV3.getMessageOrBuilderList();
                        }
                        return Collections.unmodifiableList(this.friendlyNames_);
                    }

                    public Resources.Label.Builder addFriendlyNamesBuilder() {
                        return getFriendlyNamesFieldBuilder().addBuilder(Resources.Label.getDefaultInstance());
                    }

                    public Resources.Label.Builder addFriendlyNamesBuilder(int i) {
                        return getFriendlyNamesFieldBuilder().addBuilder(i, Resources.Label.getDefaultInstance());
                    }

                    public List<Resources.Label.Builder> getFriendlyNamesBuilderList() {
                        return getFriendlyNamesFieldBuilder().getBuilderList();
                    }

                    private RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> getFriendlyNamesFieldBuilder() {
                        if (this.friendlyNamesBuilder_ == null) {
                            this.friendlyNamesBuilder_ = new RepeatedFieldBuilderV3<>(this.friendlyNames_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                            this.friendlyNames_ = null;
                        }
                        return this.friendlyNamesBuilder_;
                    }

                    /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m8180setUnknownFields(UnknownFieldSet unknownFieldSet) {
                        return (Builder) super.setUnknownFields(unknownFieldSet);
                    }

                    /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m8174mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                        return (Builder) super.mergeUnknownFields(unknownFieldSet);
                    }
                }

                public static ModeResources getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static Parser<ModeResources> parser() {
                    return PARSER;
                }

                public Parser<ModeResources> getParserForType() {
                    return PARSER;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
                public ModeResources mo8138getDefaultInstanceForType() {
                    return DEFAULT_INSTANCE;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public String getValue() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.value_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public ByteString getValueBytes() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.value_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public boolean hasModeResources() {
                return this.modeResources_ != null;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public ModeResources getModeResources() {
                ModeResources modeResources = this.modeResources_;
                return modeResources == null ? ModeResources.getDefaultInstance() : modeResources;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public ModeResourcesOrBuilder getModeResourcesOrBuilder() {
                ModeResources modeResources = this.modeResources_;
                return modeResources == null ? ModeResources.getDefaultInstance() : modeResources;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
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
                if (!GeneratedMessageV3.isStringEmpty(this.value_)) {
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.value_);
                }
                if (this.modeResources_ != null) {
                    codedOutputStream.writeMessage(2, getModeResources());
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            public int getSerializedSize() {
                int i = ((AbstractMessage) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.value_) ? GeneratedMessageV3.computeStringSize(1, this.value_) : 0;
                if (this.modeResources_ != null) {
                    iComputeStringSize += CodedOutputStream.computeMessageSize(2, getModeResources());
                }
                int serializedSize = iComputeStringSize + getUnknownFields().getSerializedSize();
                ((AbstractMessage) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof SupportedMode)) {
                    return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
                }
                SupportedMode supportedMode = (SupportedMode) obj;
                if (getValue().equals(supportedMode.getValue()) && hasModeResources() == supportedMode.hasModeResources()) {
                    return (!hasModeResources() || getModeResources().equals(supportedMode.getModeResources())) && getUnknownFields().equals(supportedMode.getUnknownFields());
                }
                return false;
            }

            public int hashCode() {
                int i = ((AbstractMessageLite) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getValue().hashCode();
                if (hasModeResources()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getModeResources().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            public static SupportedMode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (SupportedMode) PARSER.parseFrom(byteBuffer);
            }

            public static SupportedMode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (SupportedMode) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static SupportedMode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (SupportedMode) PARSER.parseFrom(byteString);
            }

            public static SupportedMode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (SupportedMode) PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static SupportedMode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (SupportedMode) PARSER.parseFrom(bArr);
            }

            public static SupportedMode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (SupportedMode) PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static SupportedMode parseFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static SupportedMode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static SupportedMode parseDelimitedFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static SupportedMode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static SupportedMode parseFrom(CodedInputStream codedInputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static SupportedMode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8097newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m8099toBuilder();
            }

            public static Builder newBuilder(SupportedMode supportedMode) {
                return DEFAULT_INSTANCE.m8099toBuilder().mergeFrom(supportedMode);
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8099toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
            public Builder m8096newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent);
            }

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SupportedModeOrBuilder {
                private int bitField0_;
                private SingleFieldBuilderV3<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> modeResourcesBuilder_;
                private ModeResources modeResources_;
                private Object value_;

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_descriptor;
                }

                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_fieldAccessorTable.ensureFieldAccessorsInitialized(SupportedMode.class, Builder.class);
                }

                private Builder() {
                    this.value_ = "";
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.value_ = "";
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8110clear() {
                    super.clear();
                    this.bitField0_ = 0;
                    this.value_ = "";
                    this.modeResources_ = null;
                    SingleFieldBuilderV3<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> singleFieldBuilderV3 = this.modeResourcesBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.dispose();
                        this.modeResourcesBuilder_ = null;
                    }
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SupportedMode mo8094getDefaultInstanceForType() {
                    return SupportedMode.getDefaultInstance();
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SupportedMode m8104build() throws UninitializedMessageException {
                    SupportedMode supportedModeM8106buildPartial = m8106buildPartial();
                    if (supportedModeM8106buildPartial.isInitialized()) {
                        return supportedModeM8106buildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException(supportedModeM8106buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SupportedMode m8106buildPartial() {
                    SupportedMode supportedMode = new SupportedMode(this);
                    if (this.bitField0_ != 0) {
                        buildPartial0(supportedMode);
                    }
                    onBuilt();
                    return supportedMode;
                }

                private void buildPartial0(SupportedMode supportedMode) {
                    ModeResources modeResourcesBuild;
                    int i = this.bitField0_;
                    if ((i & 1) != 0) {
                        supportedMode.value_ = this.value_;
                    }
                    if ((i & 2) != 0) {
                        SingleFieldBuilderV3<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> singleFieldBuilderV3 = this.modeResourcesBuilder_;
                        if (singleFieldBuilderV3 == null) {
                            modeResourcesBuild = this.modeResources_;
                        } else {
                            modeResourcesBuild = singleFieldBuilderV3.build();
                        }
                        supportedMode.modeResources_ = modeResourcesBuild;
                    }
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8121clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8132setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8112clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8115clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.clearOneof(oneofDescriptor);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8134setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                    return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8102addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8126mergeFrom(Message message) {
                    if (message instanceof SupportedMode) {
                        return mergeFrom((SupportedMode) message);
                    }
                    super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(SupportedMode supportedMode) {
                    if (supportedMode == SupportedMode.getDefaultInstance()) {
                        return this;
                    }
                    if (!supportedMode.getValue().isEmpty()) {
                        this.value_ = supportedMode.value_;
                        this.bitField0_ |= 1;
                        onChanged();
                    }
                    if (supportedMode.hasModeResources()) {
                        mergeModeResources(supportedMode.getModeResources());
                    }
                    m8130mergeUnknownFields(supportedMode.getUnknownFields());
                    onChanged();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8127mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    extensionRegistryLite.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        this.value_ = codedInputStream.readStringRequireUtf8();
                                        this.bitField0_ |= 1;
                                    } else if (tag == 18) {
                                        codedInputStream.readMessage(getModeResourcesFieldBuilder().getBuilder(), extensionRegistryLite);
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public String getValue() {
                    Object obj = this.value_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.value_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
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
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder clearValue() {
                    this.value_ = SupportedMode.getDefaultInstance().getValue();
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }

                public Builder setValueBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.value_ = byteString;
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public boolean hasModeResources() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public ModeResources getModeResources() {
                    SingleFieldBuilderV3<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> singleFieldBuilderV3 = this.modeResourcesBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        ModeResources modeResources = this.modeResources_;
                        return modeResources == null ? ModeResources.getDefaultInstance() : modeResources;
                    }
                    return singleFieldBuilderV3.getMessage();
                }

                public Builder setModeResources(ModeResources modeResources) {
                    SingleFieldBuilderV3<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> singleFieldBuilderV3 = this.modeResourcesBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        modeResources.getClass();
                        this.modeResources_ = modeResources;
                    } else {
                        singleFieldBuilderV3.setMessage(modeResources);
                    }
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder setModeResources(ModeResources.Builder builder) {
                    SingleFieldBuilderV3<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> singleFieldBuilderV3 = this.modeResourcesBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.modeResources_ = builder.m8148build();
                    } else {
                        singleFieldBuilderV3.setMessage(builder.m8148build());
                    }
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder mergeModeResources(ModeResources modeResources) {
                    ModeResources modeResources2;
                    SingleFieldBuilderV3<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> singleFieldBuilderV3 = this.modeResourcesBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if ((this.bitField0_ & 2) != 0 && (modeResources2 = this.modeResources_) != null && modeResources2 != ModeResources.getDefaultInstance()) {
                            getModeResourcesBuilder().mergeFrom(modeResources);
                        } else {
                            this.modeResources_ = modeResources;
                        }
                    } else {
                        singleFieldBuilderV3.mergeFrom(modeResources);
                    }
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder clearModeResources() {
                    this.bitField0_ &= -3;
                    this.modeResources_ = null;
                    SingleFieldBuilderV3<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> singleFieldBuilderV3 = this.modeResourcesBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.dispose();
                        this.modeResourcesBuilder_ = null;
                    }
                    onChanged();
                    return this;
                }

                public ModeResources.Builder getModeResourcesBuilder() {
                    this.bitField0_ |= 2;
                    onChanged();
                    return getModeResourcesFieldBuilder().getBuilder();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public ModeResourcesOrBuilder getModeResourcesOrBuilder() {
                    SingleFieldBuilderV3<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> singleFieldBuilderV3 = this.modeResourcesBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (ModeResourcesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    ModeResources modeResources = this.modeResources_;
                    return modeResources == null ? ModeResources.getDefaultInstance() : modeResources;
                }

                private SingleFieldBuilderV3<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> getModeResourcesFieldBuilder() {
                    if (this.modeResourcesBuilder_ == null) {
                        this.modeResourcesBuilder_ = new SingleFieldBuilderV3<>(getModeResources(), getParentForChildren(), isClean());
                        this.modeResources_ = null;
                    }
                    return this.modeResourcesBuilder_;
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m8136setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m8130mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mergeUnknownFields(unknownFieldSet);
                }
            }

            public static SupportedMode getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<SupportedMode> parser() {
                return PARSER;
            }

            public Parser<SupportedMode> getParserForType() {
                return PARSER;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public SupportedMode mo8094getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public boolean getOrdered() {
            return this.ordered_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public List<SupportedMode> getSupportedModesList() {
            return this.supportedModes_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public List<? extends SupportedModeOrBuilder> getSupportedModesOrBuilderList() {
            return this.supportedModes_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public int getSupportedModesCount() {
            return this.supportedModes_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public SupportedMode getSupportedModes(int i) {
            return this.supportedModes_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public SupportedModeOrBuilder getSupportedModesOrBuilder(int i) {
            return this.supportedModes_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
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
            boolean z = this.ordered_;
            if (z) {
                codedOutputStream.writeBool(1, z);
            }
            for (int i = 0; i < this.supportedModes_.size(); i++) {
                codedOutputStream.writeMessage(2, this.supportedModes_.get(i));
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            boolean z = this.ordered_;
            int iComputeBoolSize = z ? CodedOutputStream.computeBoolSize(1, z) : 0;
            for (int i2 = 0; i2 < this.supportedModes_.size(); i2++) {
                iComputeBoolSize += CodedOutputStream.computeMessageSize(2, this.supportedModes_.get(i2));
            }
            int serializedSize = iComputeBoolSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ModeConfiguration)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ModeConfiguration modeConfiguration = (ModeConfiguration) obj;
            return getOrdered() == modeConfiguration.getOrdered() && getSupportedModesList().equals(modeConfiguration.getSupportedModesList()) && getUnknownFields().equals(modeConfiguration.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashBoolean(getOrdered());
            if (getSupportedModesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getSupportedModesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static ModeConfiguration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ModeConfiguration) PARSER.parseFrom(byteBuffer);
        }

        public static ModeConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ModeConfiguration) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ModeConfiguration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ModeConfiguration) PARSER.parseFrom(byteString);
        }

        public static ModeConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ModeConfiguration) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ModeConfiguration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ModeConfiguration) PARSER.parseFrom(bArr);
        }

        public static ModeConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ModeConfiguration) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ModeConfiguration parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ModeConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ModeConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ModeConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ModeConfiguration parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ModeConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8053newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8055toBuilder();
        }

        public static Builder newBuilder(ModeConfiguration modeConfiguration) {
            return DEFAULT_INSTANCE.m8055toBuilder().mergeFrom(modeConfiguration);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8055toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m8052newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ModeConfigurationOrBuilder {
            private int bitField0_;
            private boolean ordered_;
            private RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> supportedModesBuilder_;
            private List<SupportedMode> supportedModes_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(ModeConfiguration.class, Builder.class);
            }

            private Builder() {
                this.supportedModes_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.supportedModes_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8066clear() {
                super.clear();
                this.bitField0_ = 0;
                this.ordered_ = false;
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.supportedModes_ = Collections.EMPTY_LIST;
                } else {
                    this.supportedModes_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -3;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ModeConfiguration mo8050getDefaultInstanceForType() {
                return ModeConfiguration.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ModeConfiguration m8060build() throws UninitializedMessageException {
                ModeConfiguration modeConfigurationM8062buildPartial = m8062buildPartial();
                if (modeConfigurationM8062buildPartial.isInitialized()) {
                    return modeConfigurationM8062buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(modeConfigurationM8062buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ModeConfiguration m8062buildPartial() {
                ModeConfiguration modeConfiguration = new ModeConfiguration(this);
                buildPartialRepeatedFields(modeConfiguration);
                if (this.bitField0_ != 0) {
                    buildPartial0(modeConfiguration);
                }
                onBuilt();
                return modeConfiguration;
            }

            private void buildPartialRepeatedFields(ModeConfiguration modeConfiguration) {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    modeConfiguration.supportedModes_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 2) != 0) {
                    this.supportedModes_ = Collections.unmodifiableList(this.supportedModes_);
                    this.bitField0_ &= -3;
                }
                modeConfiguration.supportedModes_ = this.supportedModes_;
            }

            private void buildPartial0(ModeConfiguration modeConfiguration) {
                if ((this.bitField0_ & 1) != 0) {
                    modeConfiguration.ordered_ = this.ordered_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8077clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8088setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8068clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8071clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8090setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8058addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8082mergeFrom(Message message) {
                if (message instanceof ModeConfiguration) {
                    return mergeFrom((ModeConfiguration) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ModeConfiguration modeConfiguration) {
                if (modeConfiguration == ModeConfiguration.getDefaultInstance()) {
                    return this;
                }
                if (modeConfiguration.getOrdered()) {
                    setOrdered(modeConfiguration.getOrdered());
                }
                if (this.supportedModesBuilder_ == null) {
                    if (!modeConfiguration.supportedModes_.isEmpty()) {
                        if (this.supportedModes_.isEmpty()) {
                            this.supportedModes_ = modeConfiguration.supportedModes_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureSupportedModesIsMutable();
                            this.supportedModes_.addAll(modeConfiguration.supportedModes_);
                        }
                        onChanged();
                    }
                } else if (!modeConfiguration.supportedModes_.isEmpty()) {
                    if (!this.supportedModesBuilder_.isEmpty()) {
                        this.supportedModesBuilder_.addAllMessages(modeConfiguration.supportedModes_);
                    } else {
                        this.supportedModesBuilder_.dispose();
                        this.supportedModesBuilder_ = null;
                        this.supportedModes_ = modeConfiguration.supportedModes_;
                        this.bitField0_ &= -3;
                        this.supportedModesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getSupportedModesFieldBuilder() : null;
                    }
                }
                m8086mergeUnknownFields(modeConfiguration.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8083mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.ordered_ = codedInputStream.readBool();
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    SupportedMode message = codedInputStream.readMessage(SupportedMode.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureSupportedModesIsMutable();
                                        this.supportedModes_.add(message);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(message);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public boolean getOrdered() {
                return this.ordered_;
            }

            public Builder setOrdered(boolean z) {
                this.ordered_ = z;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearOrdered() {
                this.bitField0_ &= -2;
                this.ordered_ = false;
                onChanged();
                return this;
            }

            private void ensureSupportedModesIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.supportedModes_ = new ArrayList(this.supportedModes_);
                    this.bitField0_ |= 2;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public List<SupportedMode> getSupportedModesList() {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.supportedModes_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public int getSupportedModesCount() {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.supportedModes_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public SupportedMode getSupportedModes(int i) {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.supportedModes_.get(i);
                }
                return repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setSupportedModes(int i, SupportedMode supportedMode) {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    supportedMode.getClass();
                    ensureSupportedModesIsMutable();
                    this.supportedModes_.set(i, supportedMode);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, supportedMode);
                return this;
            }

            public Builder setSupportedModes(int i, SupportedMode.Builder builder) {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSupportedModesIsMutable();
                    this.supportedModes_.set(i, builder.m8104build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.m8104build());
                return this;
            }

            public Builder addSupportedModes(SupportedMode supportedMode) {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    supportedMode.getClass();
                    ensureSupportedModesIsMutable();
                    this.supportedModes_.add(supportedMode);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(supportedMode);
                return this;
            }

            public Builder addSupportedModes(int i, SupportedMode supportedMode) {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    supportedMode.getClass();
                    ensureSupportedModesIsMutable();
                    this.supportedModes_.add(i, supportedMode);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, supportedMode);
                return this;
            }

            public Builder addSupportedModes(SupportedMode.Builder builder) {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSupportedModesIsMutable();
                    this.supportedModes_.add(builder.m8104build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.m8104build());
                return this;
            }

            public Builder addSupportedModes(int i, SupportedMode.Builder builder) {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSupportedModesIsMutable();
                    this.supportedModes_.add(i, builder.m8104build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.m8104build());
                return this;
            }

            public Builder addAllSupportedModes(Iterable<? extends SupportedMode> iterable) {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSupportedModesIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.supportedModes_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearSupportedModes() {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.supportedModes_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -3;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeSupportedModes(int i) {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSupportedModesIsMutable();
                    this.supportedModes_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public SupportedMode.Builder getSupportedModesBuilder(int i) {
                return getSupportedModesFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public SupportedModeOrBuilder getSupportedModesOrBuilder(int i) {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.supportedModes_.get(i);
                }
                return (SupportedModeOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public List<? extends SupportedModeOrBuilder> getSupportedModesOrBuilderList() {
                RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> repeatedFieldBuilderV3 = this.supportedModesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.supportedModes_);
            }

            public SupportedMode.Builder addSupportedModesBuilder() {
                return getSupportedModesFieldBuilder().addBuilder(SupportedMode.getDefaultInstance());
            }

            public SupportedMode.Builder addSupportedModesBuilder(int i) {
                return getSupportedModesFieldBuilder().addBuilder(i, SupportedMode.getDefaultInstance());
            }

            public List<SupportedMode.Builder> getSupportedModesBuilderList() {
                return getSupportedModesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> getSupportedModesFieldBuilder() {
                if (this.supportedModesBuilder_ == null) {
                    this.supportedModesBuilder_ = new RepeatedFieldBuilderV3<>(this.supportedModes_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    this.supportedModes_ = null;
                }
                return this.supportedModesBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8092setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8086mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static ModeConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ModeConfiguration> parser() {
            return PARSER;
        }

        public Parser<ModeConfiguration> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ModeConfiguration mo8050getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class Mode extends GeneratedMessageV3 implements ModeOrBuilder {
        public static final int MODE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object mode_;
        private static final Mode DEFAULT_INSTANCE = new Mode();
        private static final Parser<Mode> PARSER = new AbstractParser<Mode>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.Mode.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public Mode m8012parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Mode.newBuilder();
                try {
                    builderNewBuilder.m8039mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m8018buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m8018buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m8018buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m8018buildPartial());
                }
            }
        };

        private Mode(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.mode_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private Mode() {
            this.mode_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.mode_ = "";
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Mode();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_fieldAccessorTable.ensureFieldAccessorsInitialized(Mode.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
        public String getMode() {
            Object obj = this.mode_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.mode_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
        public ByteString getModeBytes() {
            Object obj = this.mode_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.mode_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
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
            if (!GeneratedMessageV3.isStringEmpty(this.mode_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.mode_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = (!GeneratedMessageV3.isStringEmpty(this.mode_) ? GeneratedMessageV3.computeStringSize(1, this.mode_) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Mode)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            Mode mode = (Mode) obj;
            return getMode().equals(mode.getMode()) && getUnknownFields().equals(mode.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getMode().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static Mode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Mode) PARSER.parseFrom(byteBuffer);
        }

        public static Mode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Mode) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Mode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Mode) PARSER.parseFrom(byteString);
        }

        public static Mode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Mode) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Mode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Mode) PARSER.parseFrom(bArr);
        }

        public static Mode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Mode) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Mode parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Mode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Mode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Mode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Mode parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Mode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8009newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8011toBuilder();
        }

        public static Builder newBuilder(Mode mode) {
            return DEFAULT_INSTANCE.m8011toBuilder().mergeFrom(mode);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8011toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m8008newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ModeOrBuilder {
            private int bitField0_;
            private Object mode_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_fieldAccessorTable.ensureFieldAccessorsInitialized(Mode.class, Builder.class);
            }

            private Builder() {
                this.mode_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.mode_ = "";
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8022clear() {
                super.clear();
                this.bitField0_ = 0;
                this.mode_ = "";
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Mode mo8006getDefaultInstanceForType() {
                return Mode.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Mode m8016build() throws UninitializedMessageException {
                Mode modeM8018buildPartial = m8018buildPartial();
                if (modeM8018buildPartial.isInitialized()) {
                    return modeM8018buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(modeM8018buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Mode m8018buildPartial() {
                Mode mode = new Mode(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(mode);
                }
                onBuilt();
                return mode;
            }

            private void buildPartial0(Mode mode) {
                if ((this.bitField0_ & 1) != 0) {
                    mode.mode_ = this.mode_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8033clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8044setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8024clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8027clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8046setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8014addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8038mergeFrom(Message message) {
                if (message instanceof Mode) {
                    return mergeFrom((Mode) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Mode mode) {
                if (mode == Mode.getDefaultInstance()) {
                    return this;
                }
                if (!mode.getMode().isEmpty()) {
                    this.mode_ = mode.mode_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                m8042mergeUnknownFields(mode.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8039mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.mode_ = codedInputStream.readStringRequireUtf8();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
            public String getMode() {
                Object obj = this.mode_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.mode_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
            public ByteString getModeBytes() {
                Object obj = this.mode_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.mode_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setMode(String str) {
                str.getClass();
                this.mode_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearMode() {
                this.mode_ = Mode.getDefaultInstance().getMode();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder setModeBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.mode_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8048setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8042mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static Mode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Mode> parser() {
            return PARSER;
        }

        public Parser<Mode> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Mode mo8006getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class SetMode extends GeneratedMessageV3 implements SetModeOrBuilder {
        public static final int MODE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object mode_;
        private static final SetMode DEFAULT_INSTANCE = new SetMode();
        private static final Parser<SetMode> PARSER = new AbstractParser<SetMode>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetMode.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SetMode m8188parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = SetMode.newBuilder();
                try {
                    builderNewBuilder.m8215mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m8194buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m8194buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m8194buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m8194buildPartial());
                }
            }
        };

        private SetMode(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.mode_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private SetMode() {
            this.mode_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.mode_ = "";
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SetMode();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_fieldAccessorTable.ensureFieldAccessorsInitialized(SetMode.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
        public String getMode() {
            Object obj = this.mode_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.mode_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
        public ByteString getModeBytes() {
            Object obj = this.mode_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.mode_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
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
            if (!GeneratedMessageV3.isStringEmpty(this.mode_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.mode_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = (!GeneratedMessageV3.isStringEmpty(this.mode_) ? GeneratedMessageV3.computeStringSize(1, this.mode_) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SetMode)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SetMode setMode = (SetMode) obj;
            return getMode().equals(setMode.getMode()) && getUnknownFields().equals(setMode.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getMode().hashCode()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static SetMode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SetMode) PARSER.parseFrom(byteBuffer);
        }

        public static SetMode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetMode) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SetMode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SetMode) PARSER.parseFrom(byteString);
        }

        public static SetMode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetMode) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SetMode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SetMode) PARSER.parseFrom(bArr);
        }

        public static SetMode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SetMode) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SetMode parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SetMode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SetMode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SetMode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SetMode parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SetMode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8185newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8187toBuilder();
        }

        public static Builder newBuilder(SetMode setMode) {
            return DEFAULT_INSTANCE.m8187toBuilder().mergeFrom(setMode);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8187toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m8184newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SetModeOrBuilder {
            private int bitField0_;
            private Object mode_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_fieldAccessorTable.ensureFieldAccessorsInitialized(SetMode.class, Builder.class);
            }

            private Builder() {
                this.mode_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.mode_ = "";
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8198clear() {
                super.clear();
                this.bitField0_ = 0;
                this.mode_ = "";
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetMode mo8182getDefaultInstanceForType() {
                return SetMode.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetMode m8192build() throws UninitializedMessageException {
                SetMode setModeM8194buildPartial = m8194buildPartial();
                if (setModeM8194buildPartial.isInitialized()) {
                    return setModeM8194buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(setModeM8194buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetMode m8194buildPartial() {
                SetMode setMode = new SetMode(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(setMode);
                }
                onBuilt();
                return setMode;
            }

            private void buildPartial0(SetMode setMode) {
                if ((this.bitField0_ & 1) != 0) {
                    setMode.mode_ = this.mode_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8209clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8220setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8200clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8203clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8222setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8190addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8214mergeFrom(Message message) {
                if (message instanceof SetMode) {
                    return mergeFrom((SetMode) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SetMode setMode) {
                if (setMode == SetMode.getDefaultInstance()) {
                    return this;
                }
                if (!setMode.getMode().isEmpty()) {
                    this.mode_ = setMode.mode_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                m8218mergeUnknownFields(setMode.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8215mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.mode_ = codedInputStream.readStringRequireUtf8();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
            public String getMode() {
                Object obj = this.mode_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.mode_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
            public ByteString getModeBytes() {
                Object obj = this.mode_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.mode_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setMode(String str) {
                str.getClass();
                this.mode_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearMode() {
                this.mode_ = SetMode.getDefaultInstance().getMode();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder setModeBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.mode_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8224setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8218mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static SetMode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SetMode> parser() {
            return PARSER;
        }

        public Parser<SetMode> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetMode mo8182getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class AdjustMode extends GeneratedMessageV3 implements AdjustModeOrBuilder {
        public static final int MODEDELTA_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private long modeDelta_;
        private static final AdjustMode DEFAULT_INSTANCE = new AdjustMode();
        private static final Parser<AdjustMode> PARSER = new AbstractParser<AdjustMode>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustMode.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public AdjustMode m7968parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = AdjustMode.newBuilder();
                try {
                    builderNewBuilder.m7995mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m7974buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m7974buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m7974buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m7974buildPartial());
                }
            }
        };

        private AdjustMode(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.modeDelta_ = 0L;
            this.memoizedIsInitialized = (byte) -1;
        }

        private AdjustMode() {
            this.modeDelta_ = 0L;
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new AdjustMode();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_fieldAccessorTable.ensureFieldAccessorsInitialized(AdjustMode.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
        public long getModeDelta() {
            return this.modeDelta_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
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
            long j = this.modeDelta_;
            if (j != 0) {
                codedOutputStream.writeSInt64(1, j);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            long j = this.modeDelta_;
            int iComputeSInt64Size = (j != 0 ? CodedOutputStream.computeSInt64Size(1, j) : 0) + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = iComputeSInt64Size;
            return iComputeSInt64Size;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AdjustMode)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            AdjustMode adjustMode = (AdjustMode) obj;
            return getModeDelta() == adjustMode.getModeDelta() && getUnknownFields().equals(adjustMode.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashLong(getModeDelta())) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static AdjustMode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AdjustMode) PARSER.parseFrom(byteBuffer);
        }

        public static AdjustMode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdjustMode) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static AdjustMode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AdjustMode) PARSER.parseFrom(byteString);
        }

        public static AdjustMode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdjustMode) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AdjustMode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (AdjustMode) PARSER.parseFrom(bArr);
        }

        public static AdjustMode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdjustMode) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AdjustMode parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AdjustMode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AdjustMode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AdjustMode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AdjustMode parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AdjustMode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7965newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7967toBuilder();
        }

        public static Builder newBuilder(AdjustMode adjustMode) {
            return DEFAULT_INSTANCE.m7967toBuilder().mergeFrom(adjustMode);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7967toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m7964newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AdjustModeOrBuilder {
            private int bitField0_;
            private long modeDelta_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_fieldAccessorTable.ensureFieldAccessorsInitialized(AdjustMode.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7978clear() {
                super.clear();
                this.bitField0_ = 0;
                this.modeDelta_ = 0L;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustMode mo7962getDefaultInstanceForType() {
                return AdjustMode.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustMode m7972build() throws UninitializedMessageException {
                AdjustMode adjustModeM7974buildPartial = m7974buildPartial();
                if (adjustModeM7974buildPartial.isInitialized()) {
                    return adjustModeM7974buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(adjustModeM7974buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustMode m7974buildPartial() {
                AdjustMode adjustMode = new AdjustMode(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(adjustMode);
                }
                onBuilt();
                return adjustMode;
            }

            private void buildPartial0(AdjustMode adjustMode) {
                if ((this.bitField0_ & 1) != 0) {
                    adjustMode.modeDelta_ = this.modeDelta_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7989clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8000setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7980clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7983clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8002setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7970addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7994mergeFrom(Message message) {
                if (message instanceof AdjustMode) {
                    return mergeFrom((AdjustMode) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(AdjustMode adjustMode) {
                if (adjustMode == AdjustMode.getDefaultInstance()) {
                    return this;
                }
                if (adjustMode.getModeDelta() != 0) {
                    setModeDelta(adjustMode.getModeDelta());
                }
                m7998mergeUnknownFields(adjustMode.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7995mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.modeDelta_ = codedInputStream.readSInt64();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
            public long getModeDelta() {
                return this.modeDelta_;
            }

            public Builder setModeDelta(long j) {
                this.modeDelta_ = j;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearModeDelta() {
                this.bitField0_ &= -2;
                this.modeDelta_ = 0L;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8004setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7998mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static AdjustMode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<AdjustMode> parser() {
            return PARSER;
        }

        public Parser<AdjustMode> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public AdjustMode mo7962getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Ordered", "SupportedModes"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Value", "ModeResources"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) descriptor3.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"FriendlyNames"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_descriptor = descriptor5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Mode"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_descriptor = descriptor6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Mode"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_descriptor = descriptor7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"ModeDelta"});
        Resources.getDescriptor();
    }
}
