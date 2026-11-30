package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass;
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

/* JADX INFO: loaded from: classes4.dex */
public final class AlexaRangeController {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001aAlexaRangeController.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\u001a\u000fResources.proto\u001a\fNumber.proto\"Ä\u0006\n\u0012RangeConfiguration\u0012~\n\u000esupportedRange\u0018\u0001 \u0001(\u000b2f.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.RangeConfiguration.SupportedRange\u0012p\n\u0007presets\u0018\u0002 \u0003(\u000b2_.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.RangeConfiguration.Presets\u001a÷\u0001\n\u000eSupportedRange\u0012L\n\fminimumValue\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012L\n\fmaximumValue\u0018\u0002 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012I\n\tprecision\u0018\u0003 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u001aÁ\u0002\n\u0007Presets\u0012J\n\nrangeValue\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012\u0088\u0001\n\u000fpresetResources\u0018\u0002 \u0001(\u000b2o.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.RangeConfiguration.Presets.PresetResources\u001a_\n\u000fPresetResources\u0012L\n\rfriendlyNames\u0018\u0001 \u0003(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Label\"S\n\nRangeValue\u0012E\n\u0005value\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\"[\n\rSetRangeValue\u0012J\n\nrangeValue\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\"\u0083\u0001\n\u0010AdjustRangeValue\u0012O\n\u000frangeValueDelta\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012\u001e\n\u0016rangeValueDeltaDefault\u0018\u0002 \u0001(\bb\u0006proto3"}, new Descriptors.FileDescriptor[]{Resources.getDescriptor(), NumberOuterClass.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_fieldAccessorTable;

    public interface AdjustRangeValueOrBuilder extends MessageOrBuilder {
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

        NumberOuterClass.Number getRangeValueDelta();

        boolean getRangeValueDeltaDefault();

        NumberOuterClass.NumberOrBuilder getRangeValueDeltaOrBuilder();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasRangeValueDelta();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface RangeConfigurationOrBuilder extends MessageOrBuilder {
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

        RangeConfiguration.Presets getPresets(int i);

        int getPresetsCount();

        List<RangeConfiguration.Presets> getPresetsList();

        RangeConfiguration.PresetsOrBuilder getPresetsOrBuilder(int i);

        List<? extends RangeConfiguration.PresetsOrBuilder> getPresetsOrBuilderList();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        RangeConfiguration.SupportedRange getSupportedRange();

        RangeConfiguration.SupportedRangeOrBuilder getSupportedRangeOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasSupportedRange();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface RangeValueOrBuilder extends MessageOrBuilder {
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

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        NumberOuterClass.Number getValue();

        NumberOuterClass.NumberOrBuilder getValueOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasValue();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface SetRangeValueOrBuilder extends MessageOrBuilder {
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

        NumberOuterClass.Number getRangeValue();

        NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasRangeValue();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private AlexaRangeController() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class RangeConfiguration extends GeneratedMessageV3 implements RangeConfigurationOrBuilder {
        private static final RangeConfiguration DEFAULT_INSTANCE = new RangeConfiguration();
        private static final Parser<RangeConfiguration> PARSER = new AbstractParser<RangeConfiguration>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.1
            @Override // com.google.protobuf.Parser
            public RangeConfiguration parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = RangeConfiguration.newBuilder();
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
        public static final int PRESETS_FIELD_NUMBER = 2;
        public static final int SUPPORTEDRANGE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private List<Presets> presets_;
        private SupportedRange supportedRange_;

        public interface PresetsOrBuilder extends MessageOrBuilder {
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

            Presets.PresetResources getPresetResources();

            Presets.PresetResourcesOrBuilder getPresetResourcesOrBuilder();

            NumberOuterClass.Number getRangeValue();

            NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder();

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            boolean hasPresetResources();

            boolean hasRangeValue();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public interface SupportedRangeOrBuilder extends MessageOrBuilder {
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

            NumberOuterClass.Number getMaximumValue();

            NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder();

            NumberOuterClass.Number getMinimumValue();

            NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder();

            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            NumberOuterClass.Number getPrecision();

            NumberOuterClass.NumberOrBuilder getPrecisionOrBuilder();

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            boolean hasMaximumValue();

            boolean hasMinimumValue();

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            boolean hasPrecision();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        private RangeConfiguration(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RangeConfiguration() {
            this.memoizedIsInitialized = (byte) -1;
            this.presets_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RangeConfiguration();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(RangeConfiguration.class, Builder.class);
        }

        public static final class SupportedRange extends GeneratedMessageV3 implements SupportedRangeOrBuilder {
            public static final int MAXIMUMVALUE_FIELD_NUMBER = 2;
            public static final int MINIMUMVALUE_FIELD_NUMBER = 1;
            public static final int PRECISION_FIELD_NUMBER = 3;
            private static final long serialVersionUID = 0;
            private NumberOuterClass.Number maximumValue_;
            private byte memoizedIsInitialized;
            private NumberOuterClass.Number minimumValue_;
            private NumberOuterClass.Number precision_;
            private static final SupportedRange DEFAULT_INSTANCE = new SupportedRange();
            private static final Parser<SupportedRange> PARSER = new AbstractParser<SupportedRange>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRange.1
                @Override // com.google.protobuf.Parser
                public SupportedRange parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = SupportedRange.newBuilder();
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

            private SupportedRange(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            private SupportedRange() {
                this.memoizedIsInitialized = (byte) -1;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new SupportedRange();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_fieldAccessorTable.ensureFieldAccessorsInitialized(SupportedRange.class, Builder.class);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public boolean hasMinimumValue() {
                return this.minimumValue_ != null;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.Number getMinimumValue() {
                NumberOuterClass.Number number = this.minimumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder() {
                NumberOuterClass.Number number = this.minimumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public boolean hasMaximumValue() {
                return this.maximumValue_ != null;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.Number getMaximumValue() {
                NumberOuterClass.Number number = this.maximumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder() {
                NumberOuterClass.Number number = this.maximumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public boolean hasPrecision() {
                return this.precision_ != null;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.Number getPrecision() {
                NumberOuterClass.Number number = this.precision_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.NumberOrBuilder getPrecisionOrBuilder() {
                NumberOuterClass.Number number = this.precision_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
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
                if (this.minimumValue_ != null) {
                    codedOutputStream.writeMessage(1, getMinimumValue());
                }
                if (this.maximumValue_ != null) {
                    codedOutputStream.writeMessage(2, getMaximumValue());
                }
                if (this.precision_ != null) {
                    codedOutputStream.writeMessage(3, getPrecision());
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeMessageSize = this.minimumValue_ != null ? CodedOutputStream.computeMessageSize(1, getMinimumValue()) : 0;
                if (this.maximumValue_ != null) {
                    iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getMaximumValue());
                }
                if (this.precision_ != null) {
                    iComputeMessageSize += CodedOutputStream.computeMessageSize(3, getPrecision());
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
                if (!(obj instanceof SupportedRange)) {
                    return super.equals(obj);
                }
                SupportedRange supportedRange = (SupportedRange) obj;
                if (hasMinimumValue() != supportedRange.hasMinimumValue()) {
                    return false;
                }
                if ((hasMinimumValue() && !getMinimumValue().equals(supportedRange.getMinimumValue())) || hasMaximumValue() != supportedRange.hasMaximumValue()) {
                    return false;
                }
                if ((!hasMaximumValue() || getMaximumValue().equals(supportedRange.getMaximumValue())) && hasPrecision() == supportedRange.hasPrecision()) {
                    return (!hasPrecision() || getPrecision().equals(supportedRange.getPrecision())) && getUnknownFields().equals(supportedRange.getUnknownFields());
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
                if (hasMinimumValue()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getMinimumValue().hashCode();
                }
                if (hasMaximumValue()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getMaximumValue().hashCode();
                }
                if (hasPrecision()) {
                    iHashCode = (((iHashCode * 37) + 3) * 53) + getPrecision().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            public static SupportedRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static SupportedRange parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static SupportedRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static SupportedRange parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static SupportedRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static SupportedRange parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static SupportedRange parseFrom(InputStream inputStream) throws IOException {
                return (SupportedRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static SupportedRange parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (SupportedRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static SupportedRange parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (SupportedRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static SupportedRange parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (SupportedRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static SupportedRange parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (SupportedRange) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static SupportedRange parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (SupportedRange) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(SupportedRange supportedRange) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(supportedRange);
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

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SupportedRangeOrBuilder {
                private int bitField0_;
                private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> maximumValueBuilder_;
                private NumberOuterClass.Number maximumValue_;
                private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> minimumValueBuilder_;
                private NumberOuterClass.Number minimumValue_;
                private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> precisionBuilder_;
                private NumberOuterClass.Number precision_;

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_fieldAccessorTable.ensureFieldAccessorsInitialized(SupportedRange.class, Builder.class);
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
                    this.minimumValue_ = null;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.dispose();
                        this.minimumValueBuilder_ = null;
                    }
                    this.maximumValue_ = null;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV4 = this.maximumValueBuilder_;
                    if (singleFieldBuilderV4 != null) {
                        singleFieldBuilderV4.dispose();
                        this.maximumValueBuilder_ = null;
                    }
                    this.precision_ = null;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV5 = this.precisionBuilder_;
                    if (singleFieldBuilderV5 != null) {
                        singleFieldBuilderV5.dispose();
                        this.precisionBuilder_ = null;
                    }
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_descriptor;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public SupportedRange getDefaultInstanceForType() {
                    return SupportedRange.getDefaultInstance();
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public SupportedRange build() {
                    SupportedRange supportedRangeBuildPartial = buildPartial();
                    if (supportedRangeBuildPartial.isInitialized()) {
                        return supportedRangeBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) supportedRangeBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public SupportedRange buildPartial() {
                    SupportedRange supportedRange = new SupportedRange(this);
                    if (this.bitField0_ != 0) {
                        buildPartial0(supportedRange);
                    }
                    onBuilt();
                    return supportedRange;
                }

                private void buildPartial0(SupportedRange supportedRange) {
                    NumberOuterClass.Number number;
                    NumberOuterClass.Number number2;
                    NumberOuterClass.Number number3;
                    int i = this.bitField0_;
                    if ((i & 1) != 0) {
                        SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                        if (singleFieldBuilderV3 == null) {
                            number3 = this.minimumValue_;
                        } else {
                            number3 = (NumberOuterClass.Number) singleFieldBuilderV3.build();
                        }
                        supportedRange.minimumValue_ = number3;
                    }
                    if ((i & 2) != 0) {
                        SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV4 = this.maximumValueBuilder_;
                        if (singleFieldBuilderV4 == null) {
                            number2 = this.maximumValue_;
                        } else {
                            number2 = (NumberOuterClass.Number) singleFieldBuilderV4.build();
                        }
                        supportedRange.maximumValue_ = number2;
                    }
                    if ((i & 4) != 0) {
                        SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV5 = this.precisionBuilder_;
                        if (singleFieldBuilderV5 == null) {
                            number = this.precision_;
                        } else {
                            number = (NumberOuterClass.Number) singleFieldBuilderV5.build();
                        }
                        supportedRange.precision_ = number;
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
                    if (message instanceof SupportedRange) {
                        return mergeFrom((SupportedRange) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(SupportedRange supportedRange) {
                    if (supportedRange == SupportedRange.getDefaultInstance()) {
                        return this;
                    }
                    if (supportedRange.hasMinimumValue()) {
                        mergeMinimumValue(supportedRange.getMinimumValue());
                    }
                    if (supportedRange.hasMaximumValue()) {
                        mergeMaximumValue(supportedRange.getMaximumValue());
                    }
                    if (supportedRange.hasPrecision()) {
                        mergePrecision(supportedRange.getPrecision());
                    }
                    mo3460mergeUnknownFields(supportedRange.getUnknownFields());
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
                                        codedInputStream.readMessage(getMinimumValueFieldBuilder().getBuilder(), extensionRegistryLite);
                                        this.bitField0_ |= 1;
                                    } else if (tag == 18) {
                                        codedInputStream.readMessage(getMaximumValueFieldBuilder().getBuilder(), extensionRegistryLite);
                                        this.bitField0_ |= 2;
                                    } else if (tag == 26) {
                                        codedInputStream.readMessage(getPrecisionFieldBuilder().getBuilder(), extensionRegistryLite);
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public boolean hasMinimumValue() {
                    return (this.bitField0_ & 1) != 0;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.Number getMinimumValue() {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        NumberOuterClass.Number number = this.minimumValue_;
                        return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                    }
                    return (NumberOuterClass.Number) singleFieldBuilderV3.getMessage();
                }

                public Builder setMinimumValue(NumberOuterClass.Number number) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        number.getClass();
                        this.minimumValue_ = number;
                    } else {
                        singleFieldBuilderV3.setMessage(number);
                    }
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder setMinimumValue(NumberOuterClass.Number.Builder builder) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.minimumValue_ = builder.build();
                    } else {
                        singleFieldBuilderV3.setMessage(builder.build());
                    }
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder mergeMinimumValue(NumberOuterClass.Number number) {
                    NumberOuterClass.Number number2;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if ((this.bitField0_ & 1) != 0 && (number2 = this.minimumValue_) != null && number2 != NumberOuterClass.Number.getDefaultInstance()) {
                            getMinimumValueBuilder().mergeFrom(number);
                        } else {
                            this.minimumValue_ = number;
                        }
                    } else {
                        singleFieldBuilderV3.mergeFrom(number);
                    }
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder clearMinimumValue() {
                    this.bitField0_ &= -2;
                    this.minimumValue_ = null;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.dispose();
                        this.minimumValueBuilder_ = null;
                    }
                    onChanged();
                    return this;
                }

                public NumberOuterClass.Number.Builder getMinimumValueBuilder() {
                    this.bitField0_ |= 1;
                    onChanged();
                    return (NumberOuterClass.Number.Builder) getMinimumValueFieldBuilder().getBuilder();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder() {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (NumberOuterClass.NumberOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    NumberOuterClass.Number number = this.minimumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> getMinimumValueFieldBuilder() {
                    if (this.minimumValueBuilder_ == null) {
                        this.minimumValueBuilder_ = new SingleFieldBuilderV3<>(getMinimumValue(), getParentForChildren(), isClean());
                        this.minimumValue_ = null;
                    }
                    return this.minimumValueBuilder_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public boolean hasMaximumValue() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.Number getMaximumValue() {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        NumberOuterClass.Number number = this.maximumValue_;
                        return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                    }
                    return (NumberOuterClass.Number) singleFieldBuilderV3.getMessage();
                }

                public Builder setMaximumValue(NumberOuterClass.Number number) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        number.getClass();
                        this.maximumValue_ = number;
                    } else {
                        singleFieldBuilderV3.setMessage(number);
                    }
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder setMaximumValue(NumberOuterClass.Number.Builder builder) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.maximumValue_ = builder.build();
                    } else {
                        singleFieldBuilderV3.setMessage(builder.build());
                    }
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder mergeMaximumValue(NumberOuterClass.Number number) {
                    NumberOuterClass.Number number2;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if ((this.bitField0_ & 2) != 0 && (number2 = this.maximumValue_) != null && number2 != NumberOuterClass.Number.getDefaultInstance()) {
                            getMaximumValueBuilder().mergeFrom(number);
                        } else {
                            this.maximumValue_ = number;
                        }
                    } else {
                        singleFieldBuilderV3.mergeFrom(number);
                    }
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder clearMaximumValue() {
                    this.bitField0_ &= -3;
                    this.maximumValue_ = null;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.dispose();
                        this.maximumValueBuilder_ = null;
                    }
                    onChanged();
                    return this;
                }

                public NumberOuterClass.Number.Builder getMaximumValueBuilder() {
                    this.bitField0_ |= 2;
                    onChanged();
                    return (NumberOuterClass.Number.Builder) getMaximumValueFieldBuilder().getBuilder();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder() {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.maximumValueBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (NumberOuterClass.NumberOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    NumberOuterClass.Number number = this.maximumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> getMaximumValueFieldBuilder() {
                    if (this.maximumValueBuilder_ == null) {
                        this.maximumValueBuilder_ = new SingleFieldBuilderV3<>(getMaximumValue(), getParentForChildren(), isClean());
                        this.maximumValue_ = null;
                    }
                    return this.maximumValueBuilder_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public boolean hasPrecision() {
                    return (this.bitField0_ & 4) != 0;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.Number getPrecision() {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.precisionBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        NumberOuterClass.Number number = this.precision_;
                        return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                    }
                    return (NumberOuterClass.Number) singleFieldBuilderV3.getMessage();
                }

                public Builder setPrecision(NumberOuterClass.Number number) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.precisionBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        number.getClass();
                        this.precision_ = number;
                    } else {
                        singleFieldBuilderV3.setMessage(number);
                    }
                    this.bitField0_ |= 4;
                    onChanged();
                    return this;
                }

                public Builder setPrecision(NumberOuterClass.Number.Builder builder) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.precisionBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.precision_ = builder.build();
                    } else {
                        singleFieldBuilderV3.setMessage(builder.build());
                    }
                    this.bitField0_ |= 4;
                    onChanged();
                    return this;
                }

                public Builder mergePrecision(NumberOuterClass.Number number) {
                    NumberOuterClass.Number number2;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.precisionBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if ((this.bitField0_ & 4) != 0 && (number2 = this.precision_) != null && number2 != NumberOuterClass.Number.getDefaultInstance()) {
                            getPrecisionBuilder().mergeFrom(number);
                        } else {
                            this.precision_ = number;
                        }
                    } else {
                        singleFieldBuilderV3.mergeFrom(number);
                    }
                    this.bitField0_ |= 4;
                    onChanged();
                    return this;
                }

                public Builder clearPrecision() {
                    this.bitField0_ &= -5;
                    this.precision_ = null;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.precisionBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.dispose();
                        this.precisionBuilder_ = null;
                    }
                    onChanged();
                    return this;
                }

                public NumberOuterClass.Number.Builder getPrecisionBuilder() {
                    this.bitField0_ |= 4;
                    onChanged();
                    return (NumberOuterClass.Number.Builder) getPrecisionFieldBuilder().getBuilder();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.NumberOrBuilder getPrecisionOrBuilder() {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.precisionBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (NumberOuterClass.NumberOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    NumberOuterClass.Number number = this.precision_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> getPrecisionFieldBuilder() {
                    if (this.precisionBuilder_ == null) {
                        this.precisionBuilder_ = new SingleFieldBuilderV3<>(getPrecision(), getParentForChildren(), isClean());
                        this.precision_ = null;
                    }
                    return this.precisionBuilder_;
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

            public static SupportedRange getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<SupportedRange> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<SupportedRange> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public SupportedRange getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        public static final class Presets extends GeneratedMessageV3 implements PresetsOrBuilder {
            private static final Presets DEFAULT_INSTANCE = new Presets();
            private static final Parser<Presets> PARSER = new AbstractParser<Presets>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.1
                @Override // com.google.protobuf.Parser
                public Presets parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = Presets.newBuilder();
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
            public static final int PRESETRESOURCES_FIELD_NUMBER = 2;
            public static final int RANGEVALUE_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private PresetResources presetResources_;
            private NumberOuterClass.Number rangeValue_;

            public interface PresetResourcesOrBuilder extends MessageOrBuilder {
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

                Resources.Label getFriendlyNames(int i);

                int getFriendlyNamesCount();

                List<Resources.Label> getFriendlyNamesList();

                Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i);

                List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList();

                /* synthetic */ String getInitializationErrorString();

                /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

                /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

                /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

                @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                /* synthetic */ UnknownFieldSet getUnknownFields();

                @Override // com.google.protobuf.MessageOrBuilder
                /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

                /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                /* synthetic */ boolean isInitialized();
            }

            private Presets(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            private Presets() {
                this.memoizedIsInitialized = (byte) -1;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new Presets();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_fieldAccessorTable.ensureFieldAccessorsInitialized(Presets.class, Builder.class);
            }

            public static final class PresetResources extends GeneratedMessageV3 implements PresetResourcesOrBuilder {
                public static final int FRIENDLYNAMES_FIELD_NUMBER = 1;
                private static final long serialVersionUID = 0;
                private List<Resources.Label> friendlyNames_;
                private byte memoizedIsInitialized;
                private static final PresetResources DEFAULT_INSTANCE = new PresetResources();
                private static final Parser<PresetResources> PARSER = new AbstractParser<PresetResources>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResources.1
                    @Override // com.google.protobuf.Parser
                    public PresetResources parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        Builder builderNewBuilder = PresetResources.newBuilder();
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

                private PresetResources(GeneratedMessageV3.Builder<?> builder) {
                    super(builder);
                    this.memoizedIsInitialized = (byte) -1;
                }

                private PresetResources() {
                    this.memoizedIsInitialized = (byte) -1;
                    this.friendlyNames_ = Collections.EMPTY_LIST;
                }

                @Override // com.google.protobuf.GeneratedMessageV3
                protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                    return new PresetResources();
                }

                @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public final UnknownFieldSet getUnknownFields() {
                    return this.unknownFields;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_fieldAccessorTable.ensureFieldAccessorsInitialized(PresetResources.class, Builder.class);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                public List<Resources.Label> getFriendlyNamesList() {
                    return this.friendlyNames_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
                    return this.friendlyNames_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                public int getFriendlyNamesCount() {
                    return this.friendlyNames_.size();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                public Resources.Label getFriendlyNames(int i) {
                    return this.friendlyNames_.get(i);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
                    return this.friendlyNames_.get(i);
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
                    for (int i = 0; i < this.friendlyNames_.size(); i++) {
                        codedOutputStream.writeMessage(1, this.friendlyNames_.get(i));
                    }
                    getUnknownFields().writeTo(codedOutputStream);
                }

                @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
                public int getSerializedSize() {
                    int i = this.memoizedSize;
                    if (i != -1) {
                        return i;
                    }
                    int iComputeMessageSize = 0;
                    for (int i2 = 0; i2 < this.friendlyNames_.size(); i2++) {
                        iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.friendlyNames_.get(i2));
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
                    if (!(obj instanceof PresetResources)) {
                        return super.equals(obj);
                    }
                    PresetResources presetResources = (PresetResources) obj;
                    return getFriendlyNamesList().equals(presetResources.getFriendlyNamesList()) && getUnknownFields().equals(presetResources.getUnknownFields());
                }

                @Override // com.google.protobuf.AbstractMessage
                public int hashCode() {
                    int i = this.memoizedHashCode;
                    if (i != 0) {
                        return i;
                    }
                    int iHashCode = 779 + getDescriptor().hashCode();
                    if (getFriendlyNamesCount() > 0) {
                        iHashCode = (((iHashCode * 37) + 1) * 53) + getFriendlyNamesList().hashCode();
                    }
                    int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                    this.memoizedHashCode = iHashCode2;
                    return iHashCode2;
                }

                public static PresetResources parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteBuffer);
                }

                public static PresetResources parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
                }

                public static PresetResources parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteString);
                }

                public static PresetResources parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteString, extensionRegistryLite);
                }

                public static PresetResources parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(bArr);
                }

                public static PresetResources parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(bArr, extensionRegistryLite);
                }

                public static PresetResources parseFrom(InputStream inputStream) throws IOException {
                    return (PresetResources) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
                }

                public static PresetResources parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (PresetResources) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
                }

                public static PresetResources parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return (PresetResources) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
                }

                public static PresetResources parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (PresetResources) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
                }

                public static PresetResources parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return (PresetResources) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
                }

                public static PresetResources parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (PresetResources) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
                }

                @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
                public Builder newBuilderForType() {
                    return newBuilder();
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.toBuilder();
                }

                public static Builder newBuilder(PresetResources presetResources) {
                    return DEFAULT_INSTANCE.toBuilder().mergeFrom(presetResources);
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

                public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements PresetResourcesOrBuilder {
                    private int bitField0_;
                    private RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> friendlyNamesBuilder_;
                    private List<Resources.Label> friendlyNames_;

                    private void buildPartial0(PresetResources presetResources) {
                    }

                    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                    public final boolean isInitialized() {
                        return true;
                    }

                    public static final Descriptors.Descriptor getDescriptor() {
                        return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_descriptor;
                    }

                    @Override // com.google.protobuf.GeneratedMessageV3.Builder
                    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                        return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_fieldAccessorTable.ensureFieldAccessorsInitialized(PresetResources.class, Builder.class);
                    }

                    private Builder() {
                        this.friendlyNames_ = Collections.EMPTY_LIST;
                    }

                    private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                        super(builderParent);
                        this.friendlyNames_ = Collections.EMPTY_LIST;
                    }

                    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                    /* JADX INFO: renamed from: clear */
                    public Builder mo3457clear() {
                        super.mo3457clear();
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

                    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                    public Descriptors.Descriptor getDescriptorForType() {
                        return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_descriptor;
                    }

                    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                    public PresetResources getDefaultInstanceForType() {
                        return PresetResources.getDefaultInstance();
                    }

                    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                    public PresetResources build() {
                        PresetResources presetResourcesBuildPartial = buildPartial();
                        if (presetResourcesBuildPartial.isInitialized()) {
                            return presetResourcesBuildPartial;
                        }
                        throw AbstractMessage.Builder.newUninitializedMessageException((Message) presetResourcesBuildPartial);
                    }

                    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                    public PresetResources buildPartial() {
                        PresetResources presetResources = new PresetResources(this);
                        buildPartialRepeatedFields(presetResources);
                        if (this.bitField0_ != 0) {
                            buildPartial0(presetResources);
                        }
                        onBuilt();
                        return presetResources;
                    }

                    private void buildPartialRepeatedFields(PresetResources presetResources) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 != null) {
                            presetResources.friendlyNames_ = repeatedFieldBuilderV3.build();
                            return;
                        }
                        if ((this.bitField0_ & 1) != 0) {
                            this.friendlyNames_ = Collections.unmodifiableList(this.friendlyNames_);
                            this.bitField0_ &= -2;
                        }
                        presetResources.friendlyNames_ = this.friendlyNames_;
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
                        if (message instanceof PresetResources) {
                            return mergeFrom((PresetResources) message);
                        }
                        super.mergeFrom(message);
                        return this;
                    }

                    public Builder mergeFrom(PresetResources presetResources) {
                        if (presetResources == PresetResources.getDefaultInstance()) {
                            return this;
                        }
                        if (this.friendlyNamesBuilder_ == null) {
                            if (!presetResources.friendlyNames_.isEmpty()) {
                                if (this.friendlyNames_.isEmpty()) {
                                    this.friendlyNames_ = presetResources.friendlyNames_;
                                    this.bitField0_ &= -2;
                                } else {
                                    ensureFriendlyNamesIsMutable();
                                    this.friendlyNames_.addAll(presetResources.friendlyNames_);
                                }
                                onChanged();
                            }
                        } else if (!presetResources.friendlyNames_.isEmpty()) {
                            if (!this.friendlyNamesBuilder_.isEmpty()) {
                                this.friendlyNamesBuilder_.addAllMessages(presetResources.friendlyNames_);
                            } else {
                                this.friendlyNamesBuilder_.dispose();
                                this.friendlyNamesBuilder_ = null;
                                this.friendlyNames_ = presetResources.friendlyNames_;
                                this.bitField0_ &= -2;
                                this.friendlyNamesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getFriendlyNamesFieldBuilder() : null;
                            }
                        }
                        mo3460mergeUnknownFields(presetResources.getUnknownFields());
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
                                            Resources.Label label = (Resources.Label) codedInputStream.readMessage(Resources.Label.parser(), extensionRegistryLite);
                                            RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                                            if (repeatedFieldBuilderV3 == null) {
                                                ensureFriendlyNamesIsMutable();
                                                this.friendlyNames_.add(label);
                                            } else {
                                                repeatedFieldBuilderV3.addMessage(label);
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

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public List<Resources.Label> getFriendlyNamesList() {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            return Collections.unmodifiableList(this.friendlyNames_);
                        }
                        return repeatedFieldBuilderV3.getMessageList();
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public int getFriendlyNamesCount() {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            return this.friendlyNames_.size();
                        }
                        return repeatedFieldBuilderV3.getCount();
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public Resources.Label getFriendlyNames(int i) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            return this.friendlyNames_.get(i);
                        }
                        return (Resources.Label) repeatedFieldBuilderV3.getMessage(i);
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
                            this.friendlyNames_.set(i, builder.build());
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.setMessage(i, builder.build());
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
                            this.friendlyNames_.add(builder.build());
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.addMessage(builder.build());
                        return this;
                    }

                    public Builder addFriendlyNames(int i, Resources.Label.Builder builder) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            ensureFriendlyNamesIsMutable();
                            this.friendlyNames_.add(i, builder.build());
                            onChanged();
                            return this;
                        }
                        repeatedFieldBuilderV3.addMessage(i, builder.build());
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
                        return (Resources.Label.Builder) getFriendlyNamesFieldBuilder().getBuilder(i);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 == null) {
                            return this.friendlyNames_.get(i);
                        }
                        return (Resources.LabelOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
                        RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                        if (repeatedFieldBuilderV3 != null) {
                            return repeatedFieldBuilderV3.getMessageOrBuilderList();
                        }
                        return Collections.unmodifiableList(this.friendlyNames_);
                    }

                    public Resources.Label.Builder addFriendlyNamesBuilder() {
                        return (Resources.Label.Builder) getFriendlyNamesFieldBuilder().addBuilder(Resources.Label.getDefaultInstance());
                    }

                    public Resources.Label.Builder addFriendlyNamesBuilder(int i) {
                        return (Resources.Label.Builder) getFriendlyNamesFieldBuilder().addBuilder(i, Resources.Label.getDefaultInstance());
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

                public static PresetResources getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static Parser<PresetResources> parser() {
                    return PARSER;
                }

                @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
                public Parser<PresetResources> getParserForType() {
                    return PARSER;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public PresetResources getDefaultInstanceForType() {
                    return DEFAULT_INSTANCE;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public boolean hasRangeValue() {
                return this.rangeValue_ != null;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public NumberOuterClass.Number getRangeValue() {
                NumberOuterClass.Number number = this.rangeValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder() {
                NumberOuterClass.Number number = this.rangeValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public boolean hasPresetResources() {
                return this.presetResources_ != null;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public PresetResources getPresetResources() {
                PresetResources presetResources = this.presetResources_;
                return presetResources == null ? PresetResources.getDefaultInstance() : presetResources;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public PresetResourcesOrBuilder getPresetResourcesOrBuilder() {
                PresetResources presetResources = this.presetResources_;
                return presetResources == null ? PresetResources.getDefaultInstance() : presetResources;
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
                if (this.rangeValue_ != null) {
                    codedOutputStream.writeMessage(1, getRangeValue());
                }
                if (this.presetResources_ != null) {
                    codedOutputStream.writeMessage(2, getPresetResources());
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeMessageSize = this.rangeValue_ != null ? CodedOutputStream.computeMessageSize(1, getRangeValue()) : 0;
                if (this.presetResources_ != null) {
                    iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getPresetResources());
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
                if (!(obj instanceof Presets)) {
                    return super.equals(obj);
                }
                Presets presets = (Presets) obj;
                if (hasRangeValue() != presets.hasRangeValue()) {
                    return false;
                }
                if ((!hasRangeValue() || getRangeValue().equals(presets.getRangeValue())) && hasPresetResources() == presets.hasPresetResources()) {
                    return (!hasPresetResources() || getPresetResources().equals(presets.getPresetResources())) && getUnknownFields().equals(presets.getUnknownFields());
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
                if (hasRangeValue()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getRangeValue().hashCode();
                }
                if (hasPresetResources()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getPresetResources().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            public static Presets parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static Presets parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static Presets parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static Presets parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static Presets parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static Presets parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Presets parseFrom(InputStream inputStream) throws IOException {
                return (Presets) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static Presets parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Presets) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static Presets parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Presets) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static Presets parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Presets) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static Presets parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (Presets) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static Presets parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Presets) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(Presets presets) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(presets);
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

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements PresetsOrBuilder {
                private int bitField0_;
                private SingleFieldBuilderV3<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> presetResourcesBuilder_;
                private PresetResources presetResources_;
                private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> rangeValueBuilder_;
                private NumberOuterClass.Number rangeValue_;

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_fieldAccessorTable.ensureFieldAccessorsInitialized(Presets.class, Builder.class);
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
                    this.rangeValue_ = null;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.dispose();
                        this.rangeValueBuilder_ = null;
                    }
                    this.presetResources_ = null;
                    SingleFieldBuilderV3<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> singleFieldBuilderV4 = this.presetResourcesBuilder_;
                    if (singleFieldBuilderV4 != null) {
                        singleFieldBuilderV4.dispose();
                        this.presetResourcesBuilder_ = null;
                    }
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_descriptor;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Presets getDefaultInstanceForType() {
                    return Presets.getDefaultInstance();
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public Presets build() {
                    Presets presetsBuildPartial = buildPartial();
                    if (presetsBuildPartial.isInitialized()) {
                        return presetsBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) presetsBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public Presets buildPartial() {
                    Presets presets = new Presets(this);
                    if (this.bitField0_ != 0) {
                        buildPartial0(presets);
                    }
                    onBuilt();
                    return presets;
                }

                private void buildPartial0(Presets presets) {
                    PresetResources presetResources;
                    NumberOuterClass.Number number;
                    int i = this.bitField0_;
                    if ((i & 1) != 0) {
                        SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                        if (singleFieldBuilderV3 == null) {
                            number = this.rangeValue_;
                        } else {
                            number = (NumberOuterClass.Number) singleFieldBuilderV3.build();
                        }
                        presets.rangeValue_ = number;
                    }
                    if ((i & 2) != 0) {
                        SingleFieldBuilderV3<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> singleFieldBuilderV4 = this.presetResourcesBuilder_;
                        if (singleFieldBuilderV4 == null) {
                            presetResources = this.presetResources_;
                        } else {
                            presetResources = (PresetResources) singleFieldBuilderV4.build();
                        }
                        presets.presetResources_ = presetResources;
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
                    if (message instanceof Presets) {
                        return mergeFrom((Presets) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(Presets presets) {
                    if (presets == Presets.getDefaultInstance()) {
                        return this;
                    }
                    if (presets.hasRangeValue()) {
                        mergeRangeValue(presets.getRangeValue());
                    }
                    if (presets.hasPresetResources()) {
                        mergePresetResources(presets.getPresetResources());
                    }
                    mo3460mergeUnknownFields(presets.getUnknownFields());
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
                                        codedInputStream.readMessage(getRangeValueFieldBuilder().getBuilder(), extensionRegistryLite);
                                        this.bitField0_ |= 1;
                                    } else if (tag == 18) {
                                        codedInputStream.readMessage(getPresetResourcesFieldBuilder().getBuilder(), extensionRegistryLite);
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public boolean hasRangeValue() {
                    return (this.bitField0_ & 1) != 0;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public NumberOuterClass.Number getRangeValue() {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        NumberOuterClass.Number number = this.rangeValue_;
                        return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                    }
                    return (NumberOuterClass.Number) singleFieldBuilderV3.getMessage();
                }

                public Builder setRangeValue(NumberOuterClass.Number number) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        number.getClass();
                        this.rangeValue_ = number;
                    } else {
                        singleFieldBuilderV3.setMessage(number);
                    }
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder setRangeValue(NumberOuterClass.Number.Builder builder) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.rangeValue_ = builder.build();
                    } else {
                        singleFieldBuilderV3.setMessage(builder.build());
                    }
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder mergeRangeValue(NumberOuterClass.Number number) {
                    NumberOuterClass.Number number2;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if ((this.bitField0_ & 1) != 0 && (number2 = this.rangeValue_) != null && number2 != NumberOuterClass.Number.getDefaultInstance()) {
                            getRangeValueBuilder().mergeFrom(number);
                        } else {
                            this.rangeValue_ = number;
                        }
                    } else {
                        singleFieldBuilderV3.mergeFrom(number);
                    }
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder clearRangeValue() {
                    this.bitField0_ &= -2;
                    this.rangeValue_ = null;
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.dispose();
                        this.rangeValueBuilder_ = null;
                    }
                    onChanged();
                    return this;
                }

                public NumberOuterClass.Number.Builder getRangeValueBuilder() {
                    this.bitField0_ |= 1;
                    onChanged();
                    return (NumberOuterClass.Number.Builder) getRangeValueFieldBuilder().getBuilder();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder() {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (NumberOuterClass.NumberOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    NumberOuterClass.Number number = this.rangeValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> getRangeValueFieldBuilder() {
                    if (this.rangeValueBuilder_ == null) {
                        this.rangeValueBuilder_ = new SingleFieldBuilderV3<>(getRangeValue(), getParentForChildren(), isClean());
                        this.rangeValue_ = null;
                    }
                    return this.rangeValueBuilder_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public boolean hasPresetResources() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public PresetResources getPresetResources() {
                    SingleFieldBuilderV3<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> singleFieldBuilderV3 = this.presetResourcesBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        PresetResources presetResources = this.presetResources_;
                        return presetResources == null ? PresetResources.getDefaultInstance() : presetResources;
                    }
                    return (PresetResources) singleFieldBuilderV3.getMessage();
                }

                public Builder setPresetResources(PresetResources presetResources) {
                    SingleFieldBuilderV3<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> singleFieldBuilderV3 = this.presetResourcesBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        presetResources.getClass();
                        this.presetResources_ = presetResources;
                    } else {
                        singleFieldBuilderV3.setMessage(presetResources);
                    }
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder setPresetResources(PresetResources.Builder builder) {
                    SingleFieldBuilderV3<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> singleFieldBuilderV3 = this.presetResourcesBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.presetResources_ = builder.build();
                    } else {
                        singleFieldBuilderV3.setMessage(builder.build());
                    }
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder mergePresetResources(PresetResources presetResources) {
                    PresetResources presetResources2;
                    SingleFieldBuilderV3<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> singleFieldBuilderV3 = this.presetResourcesBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if ((this.bitField0_ & 2) != 0 && (presetResources2 = this.presetResources_) != null && presetResources2 != PresetResources.getDefaultInstance()) {
                            getPresetResourcesBuilder().mergeFrom(presetResources);
                        } else {
                            this.presetResources_ = presetResources;
                        }
                    } else {
                        singleFieldBuilderV3.mergeFrom(presetResources);
                    }
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder clearPresetResources() {
                    this.bitField0_ &= -3;
                    this.presetResources_ = null;
                    SingleFieldBuilderV3<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> singleFieldBuilderV3 = this.presetResourcesBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.dispose();
                        this.presetResourcesBuilder_ = null;
                    }
                    onChanged();
                    return this;
                }

                public PresetResources.Builder getPresetResourcesBuilder() {
                    this.bitField0_ |= 2;
                    onChanged();
                    return (PresetResources.Builder) getPresetResourcesFieldBuilder().getBuilder();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public PresetResourcesOrBuilder getPresetResourcesOrBuilder() {
                    SingleFieldBuilderV3<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> singleFieldBuilderV3 = this.presetResourcesBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (PresetResourcesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    PresetResources presetResources = this.presetResources_;
                    return presetResources == null ? PresetResources.getDefaultInstance() : presetResources;
                }

                private SingleFieldBuilderV3<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> getPresetResourcesFieldBuilder() {
                    if (this.presetResourcesBuilder_ == null) {
                        this.presetResourcesBuilder_ = new SingleFieldBuilderV3<>(getPresetResources(), getParentForChildren(), isClean());
                        this.presetResources_ = null;
                    }
                    return this.presetResourcesBuilder_;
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

            public static Presets getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<Presets> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<Presets> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Presets getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public boolean hasSupportedRange() {
            return this.supportedRange_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public SupportedRange getSupportedRange() {
            SupportedRange supportedRange = this.supportedRange_;
            return supportedRange == null ? SupportedRange.getDefaultInstance() : supportedRange;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public SupportedRangeOrBuilder getSupportedRangeOrBuilder() {
            SupportedRange supportedRange = this.supportedRange_;
            return supportedRange == null ? SupportedRange.getDefaultInstance() : supportedRange;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public List<Presets> getPresetsList() {
            return this.presets_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public List<? extends PresetsOrBuilder> getPresetsOrBuilderList() {
            return this.presets_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public int getPresetsCount() {
            return this.presets_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public Presets getPresets(int i) {
            return this.presets_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public PresetsOrBuilder getPresetsOrBuilder(int i) {
            return this.presets_.get(i);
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
            if (this.supportedRange_ != null) {
                codedOutputStream.writeMessage(1, getSupportedRange());
            }
            for (int i = 0; i < this.presets_.size(); i++) {
                codedOutputStream.writeMessage(2, this.presets_.get(i));
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = this.supportedRange_ != null ? CodedOutputStream.computeMessageSize(1, getSupportedRange()) : 0;
            for (int i2 = 0; i2 < this.presets_.size(); i2++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, this.presets_.get(i2));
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
            if (!(obj instanceof RangeConfiguration)) {
                return super.equals(obj);
            }
            RangeConfiguration rangeConfiguration = (RangeConfiguration) obj;
            if (hasSupportedRange() != rangeConfiguration.hasSupportedRange()) {
                return false;
            }
            return (!hasSupportedRange() || getSupportedRange().equals(rangeConfiguration.getSupportedRange())) && getPresetsList().equals(rangeConfiguration.getPresetsList()) && getUnknownFields().equals(rangeConfiguration.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasSupportedRange()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getSupportedRange().hashCode();
            }
            if (getPresetsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getPresetsList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static RangeConfiguration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static RangeConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RangeConfiguration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static RangeConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RangeConfiguration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static RangeConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RangeConfiguration parseFrom(InputStream inputStream) throws IOException {
            return (RangeConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RangeConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RangeConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RangeConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RangeConfiguration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RangeConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RangeConfiguration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RangeConfiguration parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RangeConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RangeConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RangeConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(RangeConfiguration rangeConfiguration) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(rangeConfiguration);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RangeConfigurationOrBuilder {
            private int bitField0_;
            private RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> presetsBuilder_;
            private List<Presets> presets_;
            private SingleFieldBuilderV3<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> supportedRangeBuilder_;
            private SupportedRange supportedRange_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(RangeConfiguration.class, Builder.class);
            }

            private Builder() {
                this.presets_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.presets_ = Collections.EMPTY_LIST;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.supportedRange_ = null;
                SingleFieldBuilderV3<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> singleFieldBuilderV3 = this.supportedRangeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.supportedRangeBuilder_ = null;
                }
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.presets_ = Collections.EMPTY_LIST;
                } else {
                    this.presets_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -3;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public RangeConfiguration getDefaultInstanceForType() {
                return RangeConfiguration.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public RangeConfiguration build() {
                RangeConfiguration rangeConfigurationBuildPartial = buildPartial();
                if (rangeConfigurationBuildPartial.isInitialized()) {
                    return rangeConfigurationBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) rangeConfigurationBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public RangeConfiguration buildPartial() {
                RangeConfiguration rangeConfiguration = new RangeConfiguration(this);
                buildPartialRepeatedFields(rangeConfiguration);
                if (this.bitField0_ != 0) {
                    buildPartial0(rangeConfiguration);
                }
                onBuilt();
                return rangeConfiguration;
            }

            private void buildPartialRepeatedFields(RangeConfiguration rangeConfiguration) {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    rangeConfiguration.presets_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 2) != 0) {
                    this.presets_ = Collections.unmodifiableList(this.presets_);
                    this.bitField0_ &= -3;
                }
                rangeConfiguration.presets_ = this.presets_;
            }

            private void buildPartial0(RangeConfiguration rangeConfiguration) {
                SupportedRange supportedRange;
                if ((this.bitField0_ & 1) != 0) {
                    SingleFieldBuilderV3<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> singleFieldBuilderV3 = this.supportedRangeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        supportedRange = this.supportedRange_;
                    } else {
                        supportedRange = (SupportedRange) singleFieldBuilderV3.build();
                    }
                    rangeConfiguration.supportedRange_ = supportedRange;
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
                if (message instanceof RangeConfiguration) {
                    return mergeFrom((RangeConfiguration) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RangeConfiguration rangeConfiguration) {
                if (rangeConfiguration == RangeConfiguration.getDefaultInstance()) {
                    return this;
                }
                if (rangeConfiguration.hasSupportedRange()) {
                    mergeSupportedRange(rangeConfiguration.getSupportedRange());
                }
                if (this.presetsBuilder_ == null) {
                    if (!rangeConfiguration.presets_.isEmpty()) {
                        if (this.presets_.isEmpty()) {
                            this.presets_ = rangeConfiguration.presets_;
                            this.bitField0_ &= -3;
                        } else {
                            ensurePresetsIsMutable();
                            this.presets_.addAll(rangeConfiguration.presets_);
                        }
                        onChanged();
                    }
                } else if (!rangeConfiguration.presets_.isEmpty()) {
                    if (!this.presetsBuilder_.isEmpty()) {
                        this.presetsBuilder_.addAllMessages(rangeConfiguration.presets_);
                    } else {
                        this.presetsBuilder_.dispose();
                        this.presetsBuilder_ = null;
                        this.presets_ = rangeConfiguration.presets_;
                        this.bitField0_ &= -3;
                        this.presetsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getPresetsFieldBuilder() : null;
                    }
                }
                mo3460mergeUnknownFields(rangeConfiguration.getUnknownFields());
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
                                    codedInputStream.readMessage(getSupportedRangeFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    Presets presets = (Presets) codedInputStream.readMessage(Presets.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensurePresetsIsMutable();
                                        this.presets_.add(presets);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(presets);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public boolean hasSupportedRange() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public SupportedRange getSupportedRange() {
                SingleFieldBuilderV3<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> singleFieldBuilderV3 = this.supportedRangeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    SupportedRange supportedRange = this.supportedRange_;
                    return supportedRange == null ? SupportedRange.getDefaultInstance() : supportedRange;
                }
                return (SupportedRange) singleFieldBuilderV3.getMessage();
            }

            public Builder setSupportedRange(SupportedRange supportedRange) {
                SingleFieldBuilderV3<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> singleFieldBuilderV3 = this.supportedRangeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    supportedRange.getClass();
                    this.supportedRange_ = supportedRange;
                } else {
                    singleFieldBuilderV3.setMessage(supportedRange);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setSupportedRange(SupportedRange.Builder builder) {
                SingleFieldBuilderV3<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> singleFieldBuilderV3 = this.supportedRangeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.supportedRange_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeSupportedRange(SupportedRange supportedRange) {
                SupportedRange supportedRange2;
                SingleFieldBuilderV3<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> singleFieldBuilderV3 = this.supportedRangeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (supportedRange2 = this.supportedRange_) != null && supportedRange2 != SupportedRange.getDefaultInstance()) {
                        getSupportedRangeBuilder().mergeFrom(supportedRange);
                    } else {
                        this.supportedRange_ = supportedRange;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(supportedRange);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearSupportedRange() {
                this.bitField0_ &= -2;
                this.supportedRange_ = null;
                SingleFieldBuilderV3<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> singleFieldBuilderV3 = this.supportedRangeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.supportedRangeBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public SupportedRange.Builder getSupportedRangeBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (SupportedRange.Builder) getSupportedRangeFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public SupportedRangeOrBuilder getSupportedRangeOrBuilder() {
                SingleFieldBuilderV3<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> singleFieldBuilderV3 = this.supportedRangeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (SupportedRangeOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                SupportedRange supportedRange = this.supportedRange_;
                return supportedRange == null ? SupportedRange.getDefaultInstance() : supportedRange;
            }

            private SingleFieldBuilderV3<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> getSupportedRangeFieldBuilder() {
                if (this.supportedRangeBuilder_ == null) {
                    this.supportedRangeBuilder_ = new SingleFieldBuilderV3<>(getSupportedRange(), getParentForChildren(), isClean());
                    this.supportedRange_ = null;
                }
                return this.supportedRangeBuilder_;
            }

            private void ensurePresetsIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.presets_ = new ArrayList(this.presets_);
                    this.bitField0_ |= 2;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public List<Presets> getPresetsList() {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.presets_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public int getPresetsCount() {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.presets_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public Presets getPresets(int i) {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.presets_.get(i);
                }
                return (Presets) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setPresets(int i, Presets presets) {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    presets.getClass();
                    ensurePresetsIsMutable();
                    this.presets_.set(i, presets);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, presets);
                return this;
            }

            public Builder setPresets(int i, Presets.Builder builder) {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensurePresetsIsMutable();
                    this.presets_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addPresets(Presets presets) {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    presets.getClass();
                    ensurePresetsIsMutable();
                    this.presets_.add(presets);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(presets);
                return this;
            }

            public Builder addPresets(int i, Presets presets) {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    presets.getClass();
                    ensurePresetsIsMutable();
                    this.presets_.add(i, presets);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, presets);
                return this;
            }

            public Builder addPresets(Presets.Builder builder) {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensurePresetsIsMutable();
                    this.presets_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addPresets(int i, Presets.Builder builder) {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensurePresetsIsMutable();
                    this.presets_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllPresets(Iterable<? extends Presets> iterable) {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensurePresetsIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.presets_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearPresets() {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.presets_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -3;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removePresets(int i) {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensurePresetsIsMutable();
                    this.presets_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public Presets.Builder getPresetsBuilder(int i) {
                return (Presets.Builder) getPresetsFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public PresetsOrBuilder getPresetsOrBuilder(int i) {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.presets_.get(i);
                }
                return (PresetsOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public List<? extends PresetsOrBuilder> getPresetsOrBuilderList() {
                RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> repeatedFieldBuilderV3 = this.presetsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.presets_);
            }

            public Presets.Builder addPresetsBuilder() {
                return (Presets.Builder) getPresetsFieldBuilder().addBuilder(Presets.getDefaultInstance());
            }

            public Presets.Builder addPresetsBuilder(int i) {
                return (Presets.Builder) getPresetsFieldBuilder().addBuilder(i, Presets.getDefaultInstance());
            }

            public List<Presets.Builder> getPresetsBuilderList() {
                return getPresetsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<Presets, Presets.Builder, PresetsOrBuilder> getPresetsFieldBuilder() {
                if (this.presetsBuilder_ == null) {
                    this.presetsBuilder_ = new RepeatedFieldBuilderV3<>(this.presets_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    this.presets_ = null;
                }
                return this.presetsBuilder_;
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

        public static RangeConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RangeConfiguration> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<RangeConfiguration> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public RangeConfiguration getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class RangeValue extends GeneratedMessageV3 implements RangeValueOrBuilder {
        private static final RangeValue DEFAULT_INSTANCE = new RangeValue();
        private static final Parser<RangeValue> PARSER = new AbstractParser<RangeValue>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValue.1
            @Override // com.google.protobuf.Parser
            public RangeValue parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = RangeValue.newBuilder();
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
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private NumberOuterClass.Number value_;

        private RangeValue(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RangeValue() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RangeValue();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_fieldAccessorTable.ensureFieldAccessorsInitialized(RangeValue.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
        public boolean hasValue() {
            return this.value_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
        public NumberOuterClass.Number getValue() {
            NumberOuterClass.Number number = this.value_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
        public NumberOuterClass.NumberOrBuilder getValueOrBuilder() {
            NumberOuterClass.Number number = this.value_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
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
            if (this.value_ != null) {
                codedOutputStream.writeMessage(1, getValue());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = (this.value_ != null ? CodedOutputStream.computeMessageSize(1, getValue()) : 0) + getUnknownFields().getSerializedSize();
            this.memoizedSize = iComputeMessageSize;
            return iComputeMessageSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RangeValue)) {
                return super.equals(obj);
            }
            RangeValue rangeValue = (RangeValue) obj;
            if (hasValue() != rangeValue.hasValue()) {
                return false;
            }
            return (!hasValue() || getValue().equals(rangeValue.getValue())) && getUnknownFields().equals(rangeValue.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasValue()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getValue().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static RangeValue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static RangeValue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RangeValue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static RangeValue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RangeValue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static RangeValue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RangeValue parseFrom(InputStream inputStream) throws IOException {
            return (RangeValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RangeValue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RangeValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RangeValue parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RangeValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RangeValue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RangeValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RangeValue parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RangeValue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RangeValue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RangeValue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(RangeValue rangeValue) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(rangeValue);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RangeValueOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> valueBuilder_;
            private NumberOuterClass.Number value_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_fieldAccessorTable.ensureFieldAccessorsInitialized(RangeValue.class, Builder.class);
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
                this.value_ = null;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.valueBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public RangeValue getDefaultInstanceForType() {
                return RangeValue.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public RangeValue build() {
                RangeValue rangeValueBuildPartial = buildPartial();
                if (rangeValueBuildPartial.isInitialized()) {
                    return rangeValueBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) rangeValueBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public RangeValue buildPartial() {
                RangeValue rangeValue = new RangeValue(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(rangeValue);
                }
                onBuilt();
                return rangeValue;
            }

            private void buildPartial0(RangeValue rangeValue) {
                NumberOuterClass.Number number;
                if ((this.bitField0_ & 1) != 0) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        number = this.value_;
                    } else {
                        number = (NumberOuterClass.Number) singleFieldBuilderV3.build();
                    }
                    rangeValue.value_ = number;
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
                if (message instanceof RangeValue) {
                    return mergeFrom((RangeValue) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RangeValue rangeValue) {
                if (rangeValue == RangeValue.getDefaultInstance()) {
                    return this;
                }
                if (rangeValue.hasValue()) {
                    mergeValue(rangeValue.getValue());
                }
                mo3460mergeUnknownFields(rangeValue.getUnknownFields());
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
                                    codedInputStream.readMessage(getValueFieldBuilder().getBuilder(), extensionRegistryLite);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
            public boolean hasValue() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
            public NumberOuterClass.Number getValue() {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    NumberOuterClass.Number number = this.value_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }
                return (NumberOuterClass.Number) singleFieldBuilderV3.getMessage();
            }

            public Builder setValue(NumberOuterClass.Number number) {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    number.getClass();
                    this.value_ = number;
                } else {
                    singleFieldBuilderV3.setMessage(number);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setValue(NumberOuterClass.Number.Builder builder) {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.value_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeValue(NumberOuterClass.Number number) {
                NumberOuterClass.Number number2;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (number2 = this.value_) != null && number2 != NumberOuterClass.Number.getDefaultInstance()) {
                        getValueBuilder().mergeFrom(number);
                    } else {
                        this.value_ = number;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(number);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearValue() {
                this.bitField0_ &= -2;
                this.value_ = null;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.valueBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public NumberOuterClass.Number.Builder getValueBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (NumberOuterClass.Number.Builder) getValueFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
            public NumberOuterClass.NumberOrBuilder getValueOrBuilder() {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.valueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (NumberOuterClass.NumberOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                NumberOuterClass.Number number = this.value_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> getValueFieldBuilder() {
                if (this.valueBuilder_ == null) {
                    this.valueBuilder_ = new SingleFieldBuilderV3<>(getValue(), getParentForChildren(), isClean());
                    this.value_ = null;
                }
                return this.valueBuilder_;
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

        public static RangeValue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RangeValue> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<RangeValue> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public RangeValue getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class SetRangeValue extends GeneratedMessageV3 implements SetRangeValueOrBuilder {
        private static final SetRangeValue DEFAULT_INSTANCE = new SetRangeValue();
        private static final Parser<SetRangeValue> PARSER = new AbstractParser<SetRangeValue>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValue.1
            @Override // com.google.protobuf.Parser
            public SetRangeValue parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = SetRangeValue.newBuilder();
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
        public static final int RANGEVALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private NumberOuterClass.Number rangeValue_;

        private SetRangeValue(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private SetRangeValue() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SetRangeValue();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_fieldAccessorTable.ensureFieldAccessorsInitialized(SetRangeValue.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
        public boolean hasRangeValue() {
            return this.rangeValue_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
        public NumberOuterClass.Number getRangeValue() {
            NumberOuterClass.Number number = this.rangeValue_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
        public NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder() {
            NumberOuterClass.Number number = this.rangeValue_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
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
            if (this.rangeValue_ != null) {
                codedOutputStream.writeMessage(1, getRangeValue());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = (this.rangeValue_ != null ? CodedOutputStream.computeMessageSize(1, getRangeValue()) : 0) + getUnknownFields().getSerializedSize();
            this.memoizedSize = iComputeMessageSize;
            return iComputeMessageSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SetRangeValue)) {
                return super.equals(obj);
            }
            SetRangeValue setRangeValue = (SetRangeValue) obj;
            if (hasRangeValue() != setRangeValue.hasRangeValue()) {
                return false;
            }
            return (!hasRangeValue() || getRangeValue().equals(setRangeValue.getRangeValue())) && getUnknownFields().equals(setRangeValue.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasRangeValue()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getRangeValue().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static SetRangeValue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static SetRangeValue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SetRangeValue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static SetRangeValue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SetRangeValue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static SetRangeValue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SetRangeValue parseFrom(InputStream inputStream) throws IOException {
            return (SetRangeValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SetRangeValue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SetRangeValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SetRangeValue parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SetRangeValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SetRangeValue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SetRangeValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SetRangeValue parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SetRangeValue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SetRangeValue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SetRangeValue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SetRangeValue setRangeValue) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(setRangeValue);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SetRangeValueOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> rangeValueBuilder_;
            private NumberOuterClass.Number rangeValue_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_fieldAccessorTable.ensureFieldAccessorsInitialized(SetRangeValue.class, Builder.class);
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
                this.rangeValue_ = null;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.rangeValueBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public SetRangeValue getDefaultInstanceForType() {
                return SetRangeValue.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SetRangeValue build() {
                SetRangeValue setRangeValueBuildPartial = buildPartial();
                if (setRangeValueBuildPartial.isInitialized()) {
                    return setRangeValueBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) setRangeValueBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SetRangeValue buildPartial() {
                SetRangeValue setRangeValue = new SetRangeValue(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(setRangeValue);
                }
                onBuilt();
                return setRangeValue;
            }

            private void buildPartial0(SetRangeValue setRangeValue) {
                NumberOuterClass.Number number;
                if ((this.bitField0_ & 1) != 0) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        number = this.rangeValue_;
                    } else {
                        number = (NumberOuterClass.Number) singleFieldBuilderV3.build();
                    }
                    setRangeValue.rangeValue_ = number;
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
                if (message instanceof SetRangeValue) {
                    return mergeFrom((SetRangeValue) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SetRangeValue setRangeValue) {
                if (setRangeValue == SetRangeValue.getDefaultInstance()) {
                    return this;
                }
                if (setRangeValue.hasRangeValue()) {
                    mergeRangeValue(setRangeValue.getRangeValue());
                }
                mo3460mergeUnknownFields(setRangeValue.getUnknownFields());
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
                                    codedInputStream.readMessage(getRangeValueFieldBuilder().getBuilder(), extensionRegistryLite);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
            public boolean hasRangeValue() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
            public NumberOuterClass.Number getRangeValue() {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    NumberOuterClass.Number number = this.rangeValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }
                return (NumberOuterClass.Number) singleFieldBuilderV3.getMessage();
            }

            public Builder setRangeValue(NumberOuterClass.Number number) {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    number.getClass();
                    this.rangeValue_ = number;
                } else {
                    singleFieldBuilderV3.setMessage(number);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setRangeValue(NumberOuterClass.Number.Builder builder) {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.rangeValue_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeRangeValue(NumberOuterClass.Number number) {
                NumberOuterClass.Number number2;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (number2 = this.rangeValue_) != null && number2 != NumberOuterClass.Number.getDefaultInstance()) {
                        getRangeValueBuilder().mergeFrom(number);
                    } else {
                        this.rangeValue_ = number;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(number);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearRangeValue() {
                this.bitField0_ &= -2;
                this.rangeValue_ = null;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.rangeValueBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public NumberOuterClass.Number.Builder getRangeValueBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (NumberOuterClass.Number.Builder) getRangeValueFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
            public NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder() {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (NumberOuterClass.NumberOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                NumberOuterClass.Number number = this.rangeValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> getRangeValueFieldBuilder() {
                if (this.rangeValueBuilder_ == null) {
                    this.rangeValueBuilder_ = new SingleFieldBuilderV3<>(getRangeValue(), getParentForChildren(), isClean());
                    this.rangeValue_ = null;
                }
                return this.rangeValueBuilder_;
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

        public static SetRangeValue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SetRangeValue> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<SetRangeValue> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public SetRangeValue getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class AdjustRangeValue extends GeneratedMessageV3 implements AdjustRangeValueOrBuilder {
        private static final AdjustRangeValue DEFAULT_INSTANCE = new AdjustRangeValue();
        private static final Parser<AdjustRangeValue> PARSER = new AbstractParser<AdjustRangeValue>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValue.1
            @Override // com.google.protobuf.Parser
            public AdjustRangeValue parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = AdjustRangeValue.newBuilder();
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
        public static final int RANGEVALUEDELTADEFAULT_FIELD_NUMBER = 2;
        public static final int RANGEVALUEDELTA_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private boolean rangeValueDeltaDefault_;
        private NumberOuterClass.Number rangeValueDelta_;

        private AdjustRangeValue(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.rangeValueDeltaDefault_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        private AdjustRangeValue() {
            this.rangeValueDeltaDefault_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new AdjustRangeValue();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_fieldAccessorTable.ensureFieldAccessorsInitialized(AdjustRangeValue.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
        public boolean hasRangeValueDelta() {
            return this.rangeValueDelta_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
        public NumberOuterClass.Number getRangeValueDelta() {
            NumberOuterClass.Number number = this.rangeValueDelta_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
        public NumberOuterClass.NumberOrBuilder getRangeValueDeltaOrBuilder() {
            NumberOuterClass.Number number = this.rangeValueDelta_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
        public boolean getRangeValueDeltaDefault() {
            return this.rangeValueDeltaDefault_;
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
            if (this.rangeValueDelta_ != null) {
                codedOutputStream.writeMessage(1, getRangeValueDelta());
            }
            boolean z = this.rangeValueDeltaDefault_;
            if (z) {
                codedOutputStream.writeBool(2, z);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = this.rangeValueDelta_ != null ? CodedOutputStream.computeMessageSize(1, getRangeValueDelta()) : 0;
            boolean z = this.rangeValueDeltaDefault_;
            if (z) {
                iComputeMessageSize += CodedOutputStream.computeBoolSize(2, z);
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
            if (!(obj instanceof AdjustRangeValue)) {
                return super.equals(obj);
            }
            AdjustRangeValue adjustRangeValue = (AdjustRangeValue) obj;
            if (hasRangeValueDelta() != adjustRangeValue.hasRangeValueDelta()) {
                return false;
            }
            return (!hasRangeValueDelta() || getRangeValueDelta().equals(adjustRangeValue.getRangeValueDelta())) && getRangeValueDeltaDefault() == adjustRangeValue.getRangeValueDeltaDefault() && getUnknownFields().equals(adjustRangeValue.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasRangeValueDelta()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getRangeValueDelta().hashCode();
            }
            int iHashBoolean = (((((iHashCode * 37) + 2) * 53) + Internal.hashBoolean(getRangeValueDeltaDefault())) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashBoolean;
            return iHashBoolean;
        }

        public static AdjustRangeValue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static AdjustRangeValue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static AdjustRangeValue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static AdjustRangeValue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AdjustRangeValue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static AdjustRangeValue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AdjustRangeValue parseFrom(InputStream inputStream) throws IOException {
            return (AdjustRangeValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AdjustRangeValue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdjustRangeValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AdjustRangeValue parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AdjustRangeValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AdjustRangeValue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdjustRangeValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AdjustRangeValue parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AdjustRangeValue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AdjustRangeValue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdjustRangeValue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(AdjustRangeValue adjustRangeValue) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(adjustRangeValue);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AdjustRangeValueOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> rangeValueDeltaBuilder_;
            private boolean rangeValueDeltaDefault_;
            private NumberOuterClass.Number rangeValueDelta_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_fieldAccessorTable.ensureFieldAccessorsInitialized(AdjustRangeValue.class, Builder.class);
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
                this.rangeValueDelta_ = null;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueDeltaBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.rangeValueDeltaBuilder_ = null;
                }
                this.rangeValueDeltaDefault_ = false;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public AdjustRangeValue getDefaultInstanceForType() {
                return AdjustRangeValue.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public AdjustRangeValue build() {
                AdjustRangeValue adjustRangeValueBuildPartial = buildPartial();
                if (adjustRangeValueBuildPartial.isInitialized()) {
                    return adjustRangeValueBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) adjustRangeValueBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public AdjustRangeValue buildPartial() {
                AdjustRangeValue adjustRangeValue = new AdjustRangeValue(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(adjustRangeValue);
                }
                onBuilt();
                return adjustRangeValue;
            }

            private void buildPartial0(AdjustRangeValue adjustRangeValue) {
                NumberOuterClass.Number number;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueDeltaBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        number = this.rangeValueDelta_;
                    } else {
                        number = (NumberOuterClass.Number) singleFieldBuilderV3.build();
                    }
                    adjustRangeValue.rangeValueDelta_ = number;
                }
                if ((i & 2) != 0) {
                    adjustRangeValue.rangeValueDeltaDefault_ = this.rangeValueDeltaDefault_;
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
                if (message instanceof AdjustRangeValue) {
                    return mergeFrom((AdjustRangeValue) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(AdjustRangeValue adjustRangeValue) {
                if (adjustRangeValue == AdjustRangeValue.getDefaultInstance()) {
                    return this;
                }
                if (adjustRangeValue.hasRangeValueDelta()) {
                    mergeRangeValueDelta(adjustRangeValue.getRangeValueDelta());
                }
                if (adjustRangeValue.getRangeValueDeltaDefault()) {
                    setRangeValueDeltaDefault(adjustRangeValue.getRangeValueDeltaDefault());
                }
                mo3460mergeUnknownFields(adjustRangeValue.getUnknownFields());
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
                                    codedInputStream.readMessage(getRangeValueDeltaFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.rangeValueDeltaDefault_ = codedInputStream.readBool();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
            public boolean hasRangeValueDelta() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
            public NumberOuterClass.Number getRangeValueDelta() {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueDeltaBuilder_;
                if (singleFieldBuilderV3 == null) {
                    NumberOuterClass.Number number = this.rangeValueDelta_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }
                return (NumberOuterClass.Number) singleFieldBuilderV3.getMessage();
            }

            public Builder setRangeValueDelta(NumberOuterClass.Number number) {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueDeltaBuilder_;
                if (singleFieldBuilderV3 == null) {
                    number.getClass();
                    this.rangeValueDelta_ = number;
                } else {
                    singleFieldBuilderV3.setMessage(number);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setRangeValueDelta(NumberOuterClass.Number.Builder builder) {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueDeltaBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.rangeValueDelta_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeRangeValueDelta(NumberOuterClass.Number number) {
                NumberOuterClass.Number number2;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueDeltaBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (number2 = this.rangeValueDelta_) != null && number2 != NumberOuterClass.Number.getDefaultInstance()) {
                        getRangeValueDeltaBuilder().mergeFrom(number);
                    } else {
                        this.rangeValueDelta_ = number;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(number);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearRangeValueDelta() {
                this.bitField0_ &= -2;
                this.rangeValueDelta_ = null;
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueDeltaBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.rangeValueDeltaBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public NumberOuterClass.Number.Builder getRangeValueDeltaBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (NumberOuterClass.Number.Builder) getRangeValueDeltaFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
            public NumberOuterClass.NumberOrBuilder getRangeValueDeltaOrBuilder() {
                SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.rangeValueDeltaBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (NumberOuterClass.NumberOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                NumberOuterClass.Number number = this.rangeValueDelta_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> getRangeValueDeltaFieldBuilder() {
                if (this.rangeValueDeltaBuilder_ == null) {
                    this.rangeValueDeltaBuilder_ = new SingleFieldBuilderV3<>(getRangeValueDelta(), getParentForChildren(), isClean());
                    this.rangeValueDelta_ = null;
                }
                return this.rangeValueDeltaBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
            public boolean getRangeValueDeltaDefault() {
                return this.rangeValueDeltaDefault_;
            }

            public Builder setRangeValueDeltaDefault(boolean z) {
                this.rangeValueDeltaDefault_ = z;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearRangeValueDeltaDefault() {
                this.bitField0_ &= -3;
                this.rangeValueDeltaDefault_ = false;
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

        public static AdjustRangeValue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<AdjustRangeValue> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<AdjustRangeValue> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public AdjustRangeValue getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"SupportedRange", "Presets"});
        Descriptors.Descriptor descriptor3 = descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"MinimumValue", "MaximumValue", "Precision"});
        Descriptors.Descriptor descriptor4 = descriptor2.getNestedTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"RangeValue", "PresetResources"});
        Descriptors.Descriptor descriptor5 = descriptor4.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_descriptor = descriptor5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"FriendlyNames"});
        Descriptors.Descriptor descriptor6 = getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_descriptor = descriptor6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Value"});
        Descriptors.Descriptor descriptor7 = getDescriptor().getMessageTypes().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_descriptor = descriptor7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"RangeValue"});
        Descriptors.Descriptor descriptor8 = getDescriptor().getMessageTypes().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_descriptor = descriptor8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"RangeValueDelta", "RangeValueDeltaDefault"});
        Resources.getDescriptor();
        NumberOuterClass.getDescriptor();
    }
}
