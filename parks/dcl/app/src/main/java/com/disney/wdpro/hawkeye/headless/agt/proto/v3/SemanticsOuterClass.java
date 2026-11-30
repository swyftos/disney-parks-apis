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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class SemanticsOuterClass {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u000fSemantics.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\u001a\fNumber.proto\"\u0087\b\n\tSemantics\u0012`\n\u000eactionMappings\u0018\u0001 \u0003(\u000b2H.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.ActionMappings\u0012^\n\rstateMappings\u0018\u0002 \u0003(\u000b2G.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.StateMappings\u001aæ\u0002\n\u000eActionMappings\u0012e\n\u0007actions\u0018\u0001 \u0003(\u000e2T.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.ActionMappings.ActionsEnum\u0012g\n\tdirective\u0018\u0002 \u0001(\u000b2R.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.ActionMappings.DirectiveH\u0000\u001a*\n\tDirective\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u000f\n\u0007payload\u0018\u0002 \u0001(\f\"P\n\u000bActionsEnum\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\b\n\u0004OPEN\u0010\u0001\u0012\t\n\u0005CLOSE\u0010\u0002\u0012\t\n\u0005RAISE\u0010\u0003\u0012\t\n\u0005LOWER\u0010\u0004B\u0006\n\u0004Type\u001aÎ\u0003\n\rStateMappings\u0012b\n\u0006states\u0018\u0001 \u0003(\u000e2R.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.StateMappings.StatesEnum\u0012\u000f\n\u0005value\u0018\u0002 \u0001(\fH\u0000\u0012^\n\u0005range\u0018\u0003 \u0001(\u000b2M.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics.StateMappings.RangeH\u0000\u001a£\u0001\n\u0005Range\u0012L\n\fminimumValue\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012L\n\fmaximumValue\u0018\u0002 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\":\n\nStatesEnum\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\b\n\u0004OPEN\u0010\u0001\u0012\n\n\u0006CLOSED\u0010\u0002B\u0006\n\u0004Typeb\u0006proto3"}, new Descriptors.FileDescriptor[]{NumberOuterClass.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_fieldAccessorTable;

    public interface SemanticsOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        Semantics.ActionMappings getActionMappings(int i);

        int getActionMappingsCount();

        List<Semantics.ActionMappings> getActionMappingsList();

        Semantics.ActionMappingsOrBuilder getActionMappingsOrBuilder(int i);

        List<? extends Semantics.ActionMappingsOrBuilder> getActionMappingsOrBuilderList();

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

        Semantics.StateMappings getStateMappings(int i);

        int getStateMappingsCount();

        List<Semantics.StateMappings> getStateMappingsList();

        Semantics.StateMappingsOrBuilder getStateMappingsOrBuilder(int i);

        List<? extends Semantics.StateMappingsOrBuilder> getStateMappingsOrBuilderList();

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

    private SemanticsOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class Semantics extends GeneratedMessageV3 implements SemanticsOrBuilder {
        public static final int ACTIONMAPPINGS_FIELD_NUMBER = 1;
        private static final Semantics DEFAULT_INSTANCE = new Semantics();
        private static final Parser<Semantics> PARSER = new AbstractParser<Semantics>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.1
            @Override // com.google.protobuf.Parser
            public Semantics parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Semantics.newBuilder();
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
        public static final int STATEMAPPINGS_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private List<ActionMappings> actionMappings_;
        private byte memoizedIsInitialized;
        private List<StateMappings> stateMappings_;

        public interface ActionMappingsOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            ActionMappings.ActionsEnum getActions(int i);

            int getActionsCount();

            List<ActionMappings.ActionsEnum> getActionsList();

            int getActionsValue(int i);

            List<Integer> getActionsValueList();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            ActionMappings.Directive getDirective();

            ActionMappings.DirectiveOrBuilder getDirectiveOrBuilder();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            ActionMappings.TypeCase getTypeCase();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            boolean hasDirective();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public interface StateMappingsOrBuilder extends MessageOrBuilder {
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

            StateMappings.Range getRange();

            StateMappings.RangeOrBuilder getRangeOrBuilder();

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            StateMappings.StatesEnum getStates(int i);

            int getStatesCount();

            List<StateMappings.StatesEnum> getStatesList();

            int getStatesValue(int i);

            List<Integer> getStatesValueList();

            StateMappings.TypeCase getTypeCase();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            ByteString getValue();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            boolean hasRange();

            boolean hasValue();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        /* synthetic */ Semantics(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
            this(builder);
        }

        private Semantics(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private Semantics() {
            this.memoizedIsInitialized = (byte) -1;
            List list = Collections.EMPTY_LIST;
            this.actionMappings_ = list;
            this.stateMappings_ = list;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Semantics();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_fieldAccessorTable.ensureFieldAccessorsInitialized(Semantics.class, Builder.class);
        }

        public static final class ActionMappings extends GeneratedMessageV3 implements ActionMappingsOrBuilder {
            public static final int ACTIONS_FIELD_NUMBER = 1;
            public static final int DIRECTIVE_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private int actionsMemoizedSerializedSize;
            private List<Integer> actions_;
            private byte memoizedIsInitialized;
            private int typeCase_;
            private Object type_;
            private static final Internal.ListAdapter.Converter<Integer, ActionsEnum> actions_converter_ = new Internal.ListAdapter.Converter<Integer, ActionsEnum>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.1
                @Override // com.google.protobuf.Internal.ListAdapter.Converter
                public ActionsEnum convert(Integer num) {
                    ActionsEnum actionsEnumForNumber = ActionsEnum.forNumber(num.intValue());
                    return actionsEnumForNumber == null ? ActionsEnum.UNRECOGNIZED : actionsEnumForNumber;
                }
            };
            private static final ActionMappings DEFAULT_INSTANCE = new ActionMappings();
            private static final Parser<ActionMappings> PARSER = new AbstractParser<ActionMappings>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.2
                @Override // com.google.protobuf.Parser
                public ActionMappings parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = ActionMappings.newBuilder();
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

            public interface DirectiveOrBuilder extends MessageOrBuilder {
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

                String getName();

                ByteString getNameBytes();

                /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

                ByteString getPayload();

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

            /* synthetic */ ActionMappings(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
                this(builder);
            }

            private ActionMappings(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.typeCase_ = 0;
                this.memoizedIsInitialized = (byte) -1;
            }

            private ActionMappings() {
                this.typeCase_ = 0;
                this.memoizedIsInitialized = (byte) -1;
                this.actions_ = Collections.EMPTY_LIST;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new ActionMappings();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_fieldAccessorTable.ensureFieldAccessorsInitialized(ActionMappings.class, Builder.class);
            }

            public enum ActionsEnum implements Internal.EnumLite {
                INVALID_ENUM_VALUE(0),
                OPEN(1),
                CLOSE(2),
                RAISE(3),
                LOWER(4),
                UNRECOGNIZED(-1);

                public static final int CLOSE_VALUE = 2;
                public static final int INVALID_ENUM_VALUE_VALUE = 0;
                public static final int LOWER_VALUE = 4;
                public static final int OPEN_VALUE = 1;
                public static final int RAISE_VALUE = 3;
                private final int value;
                private static final Internal.EnumLiteMap<ActionsEnum> internalValueMap = new Internal.EnumLiteMap<ActionsEnum>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.ActionsEnum.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public ActionsEnum findValueByNumber(int i) {
                        return ActionsEnum.forNumber(i);
                    }
                };
                private static final ActionsEnum[] VALUES = values();

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    if (this == UNRECOGNIZED) {
                        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                    }
                    return this.value;
                }

                @Deprecated
                public static ActionsEnum valueOf(int i) {
                    return forNumber(i);
                }

                public static ActionsEnum forNumber(int i) {
                    if (i == 0) {
                        return INVALID_ENUM_VALUE;
                    }
                    if (i == 1) {
                        return OPEN;
                    }
                    if (i == 2) {
                        return CLOSE;
                    }
                    if (i == 3) {
                        return RAISE;
                    }
                    if (i != 4) {
                        return null;
                    }
                    return LOWER;
                }

                public static Internal.EnumLiteMap<ActionsEnum> internalGetValueMap() {
                    return internalValueMap;
                }

                public final Descriptors.EnumValueDescriptor getValueDescriptor() {
                    if (this == UNRECOGNIZED) {
                        throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                    }
                    return getDescriptor().getValues().get(ordinal());
                }

                public final Descriptors.EnumDescriptor getDescriptorForType() {
                    return getDescriptor();
                }

                public static final Descriptors.EnumDescriptor getDescriptor() {
                    return ActionMappings.getDescriptor().getEnumTypes().get(0);
                }

                public static ActionsEnum valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                    if (enumValueDescriptor.getType() != getDescriptor()) {
                        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                    }
                    if (enumValueDescriptor.getIndex() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[enumValueDescriptor.getIndex()];
                }

                ActionsEnum(int i) {
                    this.value = i;
                }
            }

            public static final class Directive extends GeneratedMessageV3 implements DirectiveOrBuilder {
                public static final int NAME_FIELD_NUMBER = 1;
                public static final int PAYLOAD_FIELD_NUMBER = 2;
                private static final long serialVersionUID = 0;
                private byte memoizedIsInitialized;
                private volatile Object name_;
                private ByteString payload_;
                private static final Directive DEFAULT_INSTANCE = new Directive();
                private static final Parser<Directive> PARSER = new AbstractParser<Directive>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.Directive.1
                    @Override // com.google.protobuf.Parser
                    public Directive parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        Builder builderNewBuilder = Directive.newBuilder();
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

                /* synthetic */ Directive(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
                    this(builder);
                }

                private Directive(GeneratedMessageV3.Builder<?> builder) {
                    super(builder);
                    this.name_ = "";
                    this.payload_ = ByteString.EMPTY;
                    this.memoizedIsInitialized = (byte) -1;
                }

                private Directive() {
                    this.name_ = "";
                    ByteString byteString = ByteString.EMPTY;
                    this.payload_ = byteString;
                    this.memoizedIsInitialized = (byte) -1;
                    this.name_ = "";
                    this.payload_ = byteString;
                }

                @Override // com.google.protobuf.GeneratedMessageV3
                protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                    return new Directive();
                }

                @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public final UnknownFieldSet getUnknownFields() {
                    return this.unknownFields;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_fieldAccessorTable.ensureFieldAccessorsInitialized(Directive.class, Builder.class);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                public String getName() {
                    Object obj = this.name_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.name_ = stringUtf8;
                    return stringUtf8;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                public ByteString getNameBytes() {
                    Object obj = this.name_;
                    if (obj instanceof String) {
                        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                        this.name_ = byteStringCopyFromUtf8;
                        return byteStringCopyFromUtf8;
                    }
                    return (ByteString) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                public ByteString getPayload() {
                    return this.payload_;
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
                    if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                        GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
                    }
                    if (!this.payload_.isEmpty()) {
                        codedOutputStream.writeBytes(2, this.payload_);
                    }
                    getUnknownFields().writeTo(codedOutputStream);
                }

                @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
                public int getSerializedSize() {
                    int i = this.memoizedSize;
                    if (i != -1) {
                        return i;
                    }
                    int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.name_) ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
                    if (!this.payload_.isEmpty()) {
                        iComputeStringSize += CodedOutputStream.computeBytesSize(2, this.payload_);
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
                    if (!(obj instanceof Directive)) {
                        return super.equals(obj);
                    }
                    Directive directive = (Directive) obj;
                    return getName().equals(directive.getName()) && getPayload().equals(directive.getPayload()) && getUnknownFields().equals(directive.getUnknownFields());
                }

                @Override // com.google.protobuf.AbstractMessage
                public int hashCode() {
                    int i = this.memoizedHashCode;
                    if (i != 0) {
                        return i;
                    }
                    int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + getPayload().hashCode()) * 29) + getUnknownFields().hashCode();
                    this.memoizedHashCode = iHashCode;
                    return iHashCode;
                }

                public static Directive parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteBuffer);
                }

                public static Directive parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
                }

                public static Directive parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteString);
                }

                public static Directive parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteString, extensionRegistryLite);
                }

                public static Directive parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(bArr);
                }

                public static Directive parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(bArr, extensionRegistryLite);
                }

                public static Directive parseFrom(InputStream inputStream) throws IOException {
                    return (Directive) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
                }

                public static Directive parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Directive) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
                }

                public static Directive parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return (Directive) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
                }

                public static Directive parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Directive) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
                }

                public static Directive parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return (Directive) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
                }

                public static Directive parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Directive) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
                }

                @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
                public Builder newBuilderForType() {
                    return newBuilder();
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.toBuilder();
                }

                public static Builder newBuilder(Directive directive) {
                    return DEFAULT_INSTANCE.toBuilder().mergeFrom(directive);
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

                public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DirectiveOrBuilder {
                    private int bitField0_;
                    private Object name_;
                    private ByteString payload_;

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
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_descriptor;
                    }

                    @Override // com.google.protobuf.GeneratedMessageV3.Builder
                    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_fieldAccessorTable.ensureFieldAccessorsInitialized(Directive.class, Builder.class);
                    }

                    private Builder() {
                        this.name_ = "";
                        this.payload_ = ByteString.EMPTY;
                    }

                    private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                        super(builderParent);
                        this.name_ = "";
                        this.payload_ = ByteString.EMPTY;
                    }

                    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                    /* JADX INFO: renamed from: clear */
                    public Builder mo3457clear() {
                        super.mo3457clear();
                        this.bitField0_ = 0;
                        this.name_ = "";
                        this.payload_ = ByteString.EMPTY;
                        return this;
                    }

                    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                    public Descriptors.Descriptor getDescriptorForType() {
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_descriptor;
                    }

                    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                    public Directive getDefaultInstanceForType() {
                        return Directive.getDefaultInstance();
                    }

                    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                    public Directive build() {
                        Directive directiveBuildPartial = buildPartial();
                        if (directiveBuildPartial.isInitialized()) {
                            return directiveBuildPartial;
                        }
                        throw AbstractMessage.Builder.newUninitializedMessageException((Message) directiveBuildPartial);
                    }

                    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                    public Directive buildPartial() {
                        Directive directive = new Directive(this, null);
                        if (this.bitField0_ != 0) {
                            buildPartial0(directive);
                        }
                        onBuilt();
                        return directive;
                    }

                    private void buildPartial0(Directive directive) {
                        int i = this.bitField0_;
                        if ((i & 1) != 0) {
                            directive.name_ = this.name_;
                        }
                        if ((i & 2) != 0) {
                            directive.payload_ = this.payload_;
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
                        if (message instanceof Directive) {
                            return mergeFrom((Directive) message);
                        }
                        super.mergeFrom(message);
                        return this;
                    }

                    public Builder mergeFrom(Directive directive) {
                        if (directive == Directive.getDefaultInstance()) {
                            return this;
                        }
                        if (!directive.getName().isEmpty()) {
                            this.name_ = directive.name_;
                            this.bitField0_ |= 1;
                            onChanged();
                        }
                        if (directive.getPayload() != ByteString.EMPTY) {
                            setPayload(directive.getPayload());
                        }
                        mo3460mergeUnknownFields(directive.getUnknownFields());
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
                                            this.name_ = codedInputStream.readStringRequireUtf8();
                                            this.bitField0_ |= 1;
                                        } else if (tag == 18) {
                                            this.payload_ = codedInputStream.readBytes();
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

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                    public String getName() {
                        Object obj = this.name_;
                        if (!(obj instanceof String)) {
                            String stringUtf8 = ((ByteString) obj).toStringUtf8();
                            this.name_ = stringUtf8;
                            return stringUtf8;
                        }
                        return (String) obj;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                    public ByteString getNameBytes() {
                        Object obj = this.name_;
                        if (obj instanceof String) {
                            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                            this.name_ = byteStringCopyFromUtf8;
                            return byteStringCopyFromUtf8;
                        }
                        return (ByteString) obj;
                    }

                    public Builder setName(String str) {
                        str.getClass();
                        this.name_ = str;
                        this.bitField0_ |= 1;
                        onChanged();
                        return this;
                    }

                    public Builder clearName() {
                        this.name_ = Directive.getDefaultInstance().getName();
                        this.bitField0_ &= -2;
                        onChanged();
                        return this;
                    }

                    public Builder setNameBytes(ByteString byteString) {
                        byteString.getClass();
                        AbstractMessageLite.checkByteStringIsUtf8(byteString);
                        this.name_ = byteString;
                        this.bitField0_ |= 1;
                        onChanged();
                        return this;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappings.DirectiveOrBuilder
                    public ByteString getPayload() {
                        return this.payload_;
                    }

                    public Builder setPayload(ByteString byteString) {
                        byteString.getClass();
                        this.payload_ = byteString;
                        this.bitField0_ |= 2;
                        onChanged();
                        return this;
                    }

                    public Builder clearPayload() {
                        this.bitField0_ &= -3;
                        this.payload_ = Directive.getDefaultInstance().getPayload();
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

                public static Directive getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static Parser<Directive> parser() {
                    return PARSER;
                }

                @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
                public Parser<Directive> getParserForType() {
                    return PARSER;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Directive getDefaultInstanceForType() {
                    return DEFAULT_INSTANCE;
                }
            }

            public enum TypeCase implements Internal.EnumLite {
                DIRECTIVE(2),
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
                    if (i != 2) {
                        return null;
                    }
                    return DIRECTIVE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public int getNumber() {
                    return this.value;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public TypeCase getTypeCase() {
                return TypeCase.forNumber(this.typeCase_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public List<ActionsEnum> getActionsList() {
                return new Internal.ListAdapter(this.actions_, actions_converter_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public int getActionsCount() {
                return this.actions_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public ActionsEnum getActions(int i) {
                return actions_converter_.convert(this.actions_.get(i));
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public List<Integer> getActionsValueList() {
                return this.actions_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public int getActionsValue(int i) {
                return this.actions_.get(i).intValue();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public boolean hasDirective() {
                return this.typeCase_ == 2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public Directive getDirective() {
                if (this.typeCase_ == 2) {
                    return (Directive) this.type_;
                }
                return Directive.getDefaultInstance();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
            public DirectiveOrBuilder getDirectiveOrBuilder() {
                if (this.typeCase_ == 2) {
                    return (Directive) this.type_;
                }
                return Directive.getDefaultInstance();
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
                getSerializedSize();
                if (getActionsList().size() > 0) {
                    codedOutputStream.writeUInt32NoTag(10);
                    codedOutputStream.writeUInt32NoTag(this.actionsMemoizedSerializedSize);
                }
                for (int i = 0; i < this.actions_.size(); i++) {
                    codedOutputStream.writeEnumNoTag(this.actions_.get(i).intValue());
                }
                if (this.typeCase_ == 2) {
                    codedOutputStream.writeMessage(2, (Directive) this.type_);
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeEnumSizeNoTag = 0;
                for (int i2 = 0; i2 < this.actions_.size(); i2++) {
                    iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(this.actions_.get(i2).intValue());
                }
                int iComputeUInt32SizeNoTag = !getActionsList().isEmpty() ? iComputeEnumSizeNoTag + 1 + CodedOutputStream.computeUInt32SizeNoTag(iComputeEnumSizeNoTag) : iComputeEnumSizeNoTag;
                this.actionsMemoizedSerializedSize = iComputeEnumSizeNoTag;
                if (this.typeCase_ == 2) {
                    iComputeUInt32SizeNoTag += CodedOutputStream.computeMessageSize(2, (Directive) this.type_);
                }
                int serializedSize = iComputeUInt32SizeNoTag + getUnknownFields().getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ActionMappings)) {
                    return super.equals(obj);
                }
                ActionMappings actionMappings = (ActionMappings) obj;
                if (this.actions_.equals(actionMappings.actions_) && getTypeCase().equals(actionMappings.getTypeCase())) {
                    return (this.typeCase_ != 2 || getDirective().equals(actionMappings.getDirective())) && getUnknownFields().equals(actionMappings.getUnknownFields());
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
                if (getActionsCount() > 0) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + this.actions_.hashCode();
                }
                if (this.typeCase_ == 2) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getDirective().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            public static ActionMappings parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static ActionMappings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static ActionMappings parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static ActionMappings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static ActionMappings parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static ActionMappings parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static ActionMappings parseFrom(InputStream inputStream) throws IOException {
                return (ActionMappings) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static ActionMappings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ActionMappings) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static ActionMappings parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (ActionMappings) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static ActionMappings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ActionMappings) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static ActionMappings parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (ActionMappings) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static ActionMappings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ActionMappings) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(ActionMappings actionMappings) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(actionMappings);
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

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ActionMappingsOrBuilder {
                private List<Integer> actions_;
                private int bitField0_;
                private SingleFieldBuilderV3<Directive, Directive.Builder, DirectiveOrBuilder> directiveBuilder_;
                private int typeCase_;
                private Object type_;

                private void buildPartial0(ActionMappings actionMappings) {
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
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_fieldAccessorTable.ensureFieldAccessorsInitialized(ActionMappings.class, Builder.class);
                }

                private Builder() {
                    this.typeCase_ = 0;
                    this.actions_ = Collections.EMPTY_LIST;
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.typeCase_ = 0;
                    this.actions_ = Collections.EMPTY_LIST;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo3457clear() {
                    super.mo3457clear();
                    this.bitField0_ = 0;
                    this.actions_ = Collections.EMPTY_LIST;
                    this.bitField0_ = 0;
                    SingleFieldBuilderV3<Directive, Directive.Builder, DirectiveOrBuilder> singleFieldBuilderV3 = this.directiveBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.clear();
                    }
                    this.typeCase_ = 0;
                    this.type_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_descriptor;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public ActionMappings getDefaultInstanceForType() {
                    return ActionMappings.getDefaultInstance();
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public ActionMappings build() {
                    ActionMappings actionMappingsBuildPartial = buildPartial();
                    if (actionMappingsBuildPartial.isInitialized()) {
                        return actionMappingsBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) actionMappingsBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public ActionMappings buildPartial() {
                    ActionMappings actionMappings = new ActionMappings(this, null);
                    buildPartialRepeatedFields(actionMappings);
                    if (this.bitField0_ != 0) {
                        buildPartial0(actionMappings);
                    }
                    buildPartialOneofs(actionMappings);
                    onBuilt();
                    return actionMappings;
                }

                private void buildPartialRepeatedFields(ActionMappings actionMappings) {
                    if ((this.bitField0_ & 1) != 0) {
                        this.actions_ = Collections.unmodifiableList(this.actions_);
                        this.bitField0_ &= -2;
                    }
                    actionMappings.actions_ = this.actions_;
                }

                private void buildPartialOneofs(ActionMappings actionMappings) {
                    SingleFieldBuilderV3<Directive, Directive.Builder, DirectiveOrBuilder> singleFieldBuilderV3;
                    actionMappings.typeCase_ = this.typeCase_;
                    actionMappings.type_ = this.type_;
                    if (this.typeCase_ != 2 || (singleFieldBuilderV3 = this.directiveBuilder_) == null) {
                        return;
                    }
                    actionMappings.type_ = singleFieldBuilderV3.build();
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
                    if (message instanceof ActionMappings) {
                        return mergeFrom((ActionMappings) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(ActionMappings actionMappings) {
                    if (actionMappings == ActionMappings.getDefaultInstance()) {
                        return this;
                    }
                    if (!actionMappings.actions_.isEmpty()) {
                        if (this.actions_.isEmpty()) {
                            this.actions_ = actionMappings.actions_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureActionsIsMutable();
                            this.actions_.addAll(actionMappings.actions_);
                        }
                        onChanged();
                    }
                    if (AnonymousClass1.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$ActionMappings$TypeCase[actionMappings.getTypeCase().ordinal()] == 1) {
                        mergeDirective(actionMappings.getDirective());
                    }
                    mo3460mergeUnknownFields(actionMappings.getUnknownFields());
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
                                        int i = codedInputStream.readEnum();
                                        ensureActionsIsMutable();
                                        this.actions_.add(Integer.valueOf(i));
                                    } else if (tag == 10) {
                                        int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                        while (codedInputStream.getBytesUntilLimit() > 0) {
                                            int i2 = codedInputStream.readEnum();
                                            ensureActionsIsMutable();
                                            this.actions_.add(Integer.valueOf(i2));
                                        }
                                        codedInputStream.popLimit(iPushLimit);
                                    } else if (tag == 18) {
                                        codedInputStream.readMessage(getDirectiveFieldBuilder().getBuilder(), extensionRegistryLite);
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public TypeCase getTypeCase() {
                    return TypeCase.forNumber(this.typeCase_);
                }

                public Builder clearType() {
                    this.typeCase_ = 0;
                    this.type_ = null;
                    onChanged();
                    return this;
                }

                private void ensureActionsIsMutable() {
                    if ((this.bitField0_ & 1) == 0) {
                        this.actions_ = new ArrayList(this.actions_);
                        this.bitField0_ |= 1;
                    }
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public List<ActionsEnum> getActionsList() {
                    return new Internal.ListAdapter(this.actions_, ActionMappings.actions_converter_);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public int getActionsCount() {
                    return this.actions_.size();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public ActionsEnum getActions(int i) {
                    return (ActionsEnum) ActionMappings.actions_converter_.convert(this.actions_.get(i));
                }

                public Builder setActions(int i, ActionsEnum actionsEnum) {
                    actionsEnum.getClass();
                    ensureActionsIsMutable();
                    this.actions_.set(i, Integer.valueOf(actionsEnum.getNumber()));
                    onChanged();
                    return this;
                }

                public Builder addActions(ActionsEnum actionsEnum) {
                    actionsEnum.getClass();
                    ensureActionsIsMutable();
                    this.actions_.add(Integer.valueOf(actionsEnum.getNumber()));
                    onChanged();
                    return this;
                }

                public Builder addAllActions(Iterable<? extends ActionsEnum> iterable) {
                    ensureActionsIsMutable();
                    Iterator<? extends ActionsEnum> it = iterable.iterator();
                    while (it.hasNext()) {
                        this.actions_.add(Integer.valueOf(it.next().getNumber()));
                    }
                    onChanged();
                    return this;
                }

                public Builder clearActions() {
                    this.actions_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public List<Integer> getActionsValueList() {
                    return Collections.unmodifiableList(this.actions_);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public int getActionsValue(int i) {
                    return this.actions_.get(i).intValue();
                }

                public Builder setActionsValue(int i, int i2) {
                    ensureActionsIsMutable();
                    this.actions_.set(i, Integer.valueOf(i2));
                    onChanged();
                    return this;
                }

                public Builder addActionsValue(int i) {
                    ensureActionsIsMutable();
                    this.actions_.add(Integer.valueOf(i));
                    onChanged();
                    return this;
                }

                public Builder addAllActionsValue(Iterable<Integer> iterable) {
                    ensureActionsIsMutable();
                    for (Integer num : iterable) {
                        num.intValue();
                        this.actions_.add(num);
                    }
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public boolean hasDirective() {
                    return this.typeCase_ == 2;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public Directive getDirective() {
                    SingleFieldBuilderV3<Directive, Directive.Builder, DirectiveOrBuilder> singleFieldBuilderV3 = this.directiveBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if (this.typeCase_ == 2) {
                            return (Directive) this.type_;
                        }
                        return Directive.getDefaultInstance();
                    }
                    if (this.typeCase_ == 2) {
                        return (Directive) singleFieldBuilderV3.getMessage();
                    }
                    return Directive.getDefaultInstance();
                }

                public Builder setDirective(Directive directive) {
                    SingleFieldBuilderV3<Directive, Directive.Builder, DirectiveOrBuilder> singleFieldBuilderV3 = this.directiveBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        directive.getClass();
                        this.type_ = directive;
                        onChanged();
                    } else {
                        singleFieldBuilderV3.setMessage(directive);
                    }
                    this.typeCase_ = 2;
                    return this;
                }

                public Builder setDirective(Directive.Builder builder) {
                    SingleFieldBuilderV3<Directive, Directive.Builder, DirectiveOrBuilder> singleFieldBuilderV3 = this.directiveBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.type_ = builder.build();
                        onChanged();
                    } else {
                        singleFieldBuilderV3.setMessage(builder.build());
                    }
                    this.typeCase_ = 2;
                    return this;
                }

                public Builder mergeDirective(Directive directive) {
                    SingleFieldBuilderV3<Directive, Directive.Builder, DirectiveOrBuilder> singleFieldBuilderV3 = this.directiveBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if (this.typeCase_ == 2 && this.type_ != Directive.getDefaultInstance()) {
                            this.type_ = Directive.newBuilder((Directive) this.type_).mergeFrom(directive).buildPartial();
                        } else {
                            this.type_ = directive;
                        }
                        onChanged();
                    } else if (this.typeCase_ == 2) {
                        singleFieldBuilderV3.mergeFrom(directive);
                    } else {
                        singleFieldBuilderV3.setMessage(directive);
                    }
                    this.typeCase_ = 2;
                    return this;
                }

                public Builder clearDirective() {
                    SingleFieldBuilderV3<Directive, Directive.Builder, DirectiveOrBuilder> singleFieldBuilderV3 = this.directiveBuilder_;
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

                public Directive.Builder getDirectiveBuilder() {
                    return (Directive.Builder) getDirectiveFieldBuilder().getBuilder();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.ActionMappingsOrBuilder
                public DirectiveOrBuilder getDirectiveOrBuilder() {
                    SingleFieldBuilderV3<Directive, Directive.Builder, DirectiveOrBuilder> singleFieldBuilderV3;
                    int i = this.typeCase_;
                    if (i == 2 && (singleFieldBuilderV3 = this.directiveBuilder_) != null) {
                        return (DirectiveOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    if (i == 2) {
                        return (Directive) this.type_;
                    }
                    return Directive.getDefaultInstance();
                }

                private SingleFieldBuilderV3<Directive, Directive.Builder, DirectiveOrBuilder> getDirectiveFieldBuilder() {
                    if (this.directiveBuilder_ == null) {
                        if (this.typeCase_ != 2) {
                            this.type_ = Directive.getDefaultInstance();
                        }
                        this.directiveBuilder_ = new SingleFieldBuilderV3<>((Directive) this.type_, getParentForChildren(), isClean());
                        this.type_ = null;
                    }
                    this.typeCase_ = 2;
                    onChanged();
                    return this.directiveBuilder_;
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

            public static ActionMappings getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<ActionMappings> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<ActionMappings> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public ActionMappings getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        public static final class StateMappings extends GeneratedMessageV3 implements StateMappingsOrBuilder {
            public static final int RANGE_FIELD_NUMBER = 3;
            public static final int STATES_FIELD_NUMBER = 1;
            public static final int VALUE_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private int statesMemoizedSerializedSize;
            private List<Integer> states_;
            private int typeCase_;
            private Object type_;
            private static final Internal.ListAdapter.Converter<Integer, StatesEnum> states_converter_ = new Internal.ListAdapter.Converter<Integer, StatesEnum>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.1
                @Override // com.google.protobuf.Internal.ListAdapter.Converter
                public StatesEnum convert(Integer num) {
                    StatesEnum statesEnumForNumber = StatesEnum.forNumber(num.intValue());
                    return statesEnumForNumber == null ? StatesEnum.UNRECOGNIZED : statesEnumForNumber;
                }
            };
            private static final StateMappings DEFAULT_INSTANCE = new StateMappings();
            private static final Parser<StateMappings> PARSER = new AbstractParser<StateMappings>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.2
                @Override // com.google.protobuf.Parser
                public StateMappings parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = StateMappings.newBuilder();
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

            public interface RangeOrBuilder extends MessageOrBuilder {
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

                /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

                /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

                @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                /* synthetic */ UnknownFieldSet getUnknownFields();

                @Override // com.google.protobuf.MessageOrBuilder
                /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

                boolean hasMaximumValue();

                boolean hasMinimumValue();

                /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                /* synthetic */ boolean isInitialized();
            }

            /* synthetic */ StateMappings(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
                this(builder);
            }

            private StateMappings(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.typeCase_ = 0;
                this.memoizedIsInitialized = (byte) -1;
            }

            private StateMappings() {
                this.typeCase_ = 0;
                this.memoizedIsInitialized = (byte) -1;
                this.states_ = Collections.EMPTY_LIST;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new StateMappings();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_fieldAccessorTable.ensureFieldAccessorsInitialized(StateMappings.class, Builder.class);
            }

            public enum StatesEnum implements Internal.EnumLite {
                INVALID_ENUM_VALUE(0),
                OPEN(1),
                CLOSED(2),
                UNRECOGNIZED(-1);

                public static final int CLOSED_VALUE = 2;
                public static final int INVALID_ENUM_VALUE_VALUE = 0;
                public static final int OPEN_VALUE = 1;
                private final int value;
                private static final Internal.EnumLiteMap<StatesEnum> internalValueMap = new Internal.EnumLiteMap<StatesEnum>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.StatesEnum.1
                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public StatesEnum findValueByNumber(int i) {
                        return StatesEnum.forNumber(i);
                    }
                };
                private static final StatesEnum[] VALUES = values();

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    if (this == UNRECOGNIZED) {
                        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                    }
                    return this.value;
                }

                @Deprecated
                public static StatesEnum valueOf(int i) {
                    return forNumber(i);
                }

                public static StatesEnum forNumber(int i) {
                    if (i == 0) {
                        return INVALID_ENUM_VALUE;
                    }
                    if (i == 1) {
                        return OPEN;
                    }
                    if (i != 2) {
                        return null;
                    }
                    return CLOSED;
                }

                public static Internal.EnumLiteMap<StatesEnum> internalGetValueMap() {
                    return internalValueMap;
                }

                public final Descriptors.EnumValueDescriptor getValueDescriptor() {
                    if (this == UNRECOGNIZED) {
                        throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                    }
                    return getDescriptor().getValues().get(ordinal());
                }

                public final Descriptors.EnumDescriptor getDescriptorForType() {
                    return getDescriptor();
                }

                public static final Descriptors.EnumDescriptor getDescriptor() {
                    return StateMappings.getDescriptor().getEnumTypes().get(0);
                }

                public static StatesEnum valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                    if (enumValueDescriptor.getType() != getDescriptor()) {
                        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                    }
                    if (enumValueDescriptor.getIndex() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[enumValueDescriptor.getIndex()];
                }

                StatesEnum(int i) {
                    this.value = i;
                }
            }

            public static final class Range extends GeneratedMessageV3 implements RangeOrBuilder {
                public static final int MAXIMUMVALUE_FIELD_NUMBER = 2;
                public static final int MINIMUMVALUE_FIELD_NUMBER = 1;
                private static final long serialVersionUID = 0;
                private NumberOuterClass.Number maximumValue_;
                private byte memoizedIsInitialized;
                private NumberOuterClass.Number minimumValue_;
                private static final Range DEFAULT_INSTANCE = new Range();
                private static final Parser<Range> PARSER = new AbstractParser<Range>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.Range.1
                    @Override // com.google.protobuf.Parser
                    public Range parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        Builder builderNewBuilder = Range.newBuilder();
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

                /* synthetic */ Range(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
                    this(builder);
                }

                private Range(GeneratedMessageV3.Builder<?> builder) {
                    super(builder);
                    this.memoizedIsInitialized = (byte) -1;
                }

                private Range() {
                    this.memoizedIsInitialized = (byte) -1;
                }

                @Override // com.google.protobuf.GeneratedMessageV3
                protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                    return new Range();
                }

                @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public final UnknownFieldSet getUnknownFields() {
                    return this.unknownFields;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_fieldAccessorTable.ensureFieldAccessorsInitialized(Range.class, Builder.class);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public boolean hasMinimumValue() {
                    return this.minimumValue_ != null;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public NumberOuterClass.Number getMinimumValue() {
                    NumberOuterClass.Number number = this.minimumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder() {
                    NumberOuterClass.Number number = this.minimumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public boolean hasMaximumValue() {
                    return this.maximumValue_ != null;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public NumberOuterClass.Number getMaximumValue() {
                    NumberOuterClass.Number number = this.maximumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                public NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder() {
                    NumberOuterClass.Number number = this.maximumValue_;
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
                    int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
                    this.memoizedSize = serializedSize;
                    return serializedSize;
                }

                @Override // com.google.protobuf.AbstractMessage
                public boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof Range)) {
                        return super.equals(obj);
                    }
                    Range range = (Range) obj;
                    if (hasMinimumValue() != range.hasMinimumValue()) {
                        return false;
                    }
                    if ((!hasMinimumValue() || getMinimumValue().equals(range.getMinimumValue())) && hasMaximumValue() == range.hasMaximumValue()) {
                        return (!hasMaximumValue() || getMaximumValue().equals(range.getMaximumValue())) && getUnknownFields().equals(range.getUnknownFields());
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
                    int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                    this.memoizedHashCode = iHashCode2;
                    return iHashCode2;
                }

                public static Range parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteBuffer);
                }

                public static Range parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
                }

                public static Range parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteString);
                }

                public static Range parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(byteString, extensionRegistryLite);
                }

                public static Range parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(bArr);
                }

                public static Range parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return PARSER.parseFrom(bArr, extensionRegistryLite);
                }

                public static Range parseFrom(InputStream inputStream) throws IOException {
                    return (Range) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
                }

                public static Range parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Range) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
                }

                public static Range parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return (Range) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
                }

                public static Range parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Range) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
                }

                public static Range parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return (Range) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
                }

                public static Range parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Range) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
                }

                @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
                public Builder newBuilderForType() {
                    return newBuilder();
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.toBuilder();
                }

                public static Builder newBuilder(Range range) {
                    return DEFAULT_INSTANCE.toBuilder().mergeFrom(range);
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

                public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RangeOrBuilder {
                    private int bitField0_;
                    private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> maximumValueBuilder_;
                    private NumberOuterClass.Number maximumValue_;
                    private SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> minimumValueBuilder_;
                    private NumberOuterClass.Number minimumValue_;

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
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_descriptor;
                    }

                    @Override // com.google.protobuf.GeneratedMessageV3.Builder
                    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_fieldAccessorTable.ensureFieldAccessorsInitialized(Range.class, Builder.class);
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
                        return this;
                    }

                    @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                    public Descriptors.Descriptor getDescriptorForType() {
                        return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_descriptor;
                    }

                    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                    public Range getDefaultInstanceForType() {
                        return Range.getDefaultInstance();
                    }

                    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                    public Range build() {
                        Range rangeBuildPartial = buildPartial();
                        if (rangeBuildPartial.isInitialized()) {
                            return rangeBuildPartial;
                        }
                        throw AbstractMessage.Builder.newUninitializedMessageException((Message) rangeBuildPartial);
                    }

                    @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                    public Range buildPartial() {
                        Range range = new Range(this, null);
                        if (this.bitField0_ != 0) {
                            buildPartial0(range);
                        }
                        onBuilt();
                        return range;
                    }

                    private void buildPartial0(Range range) {
                        NumberOuterClass.Number number;
                        NumberOuterClass.Number number2;
                        int i = this.bitField0_;
                        if ((i & 1) != 0) {
                            SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV3 = this.minimumValueBuilder_;
                            if (singleFieldBuilderV3 == null) {
                                number2 = this.minimumValue_;
                            } else {
                                number2 = (NumberOuterClass.Number) singleFieldBuilderV3.build();
                            }
                            range.minimumValue_ = number2;
                        }
                        if ((i & 2) != 0) {
                            SingleFieldBuilderV3<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> singleFieldBuilderV4 = this.maximumValueBuilder_;
                            if (singleFieldBuilderV4 == null) {
                                number = this.maximumValue_;
                            } else {
                                number = (NumberOuterClass.Number) singleFieldBuilderV4.build();
                            }
                            range.maximumValue_ = number;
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
                        if (message instanceof Range) {
                            return mergeFrom((Range) message);
                        }
                        super.mergeFrom(message);
                        return this;
                    }

                    public Builder mergeFrom(Range range) {
                        if (range == Range.getDefaultInstance()) {
                            return this;
                        }
                        if (range.hasMinimumValue()) {
                            mergeMinimumValue(range.getMinimumValue());
                        }
                        if (range.hasMaximumValue()) {
                            mergeMaximumValue(range.getMaximumValue());
                        }
                        mo3460mergeUnknownFields(range.getUnknownFields());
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

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                    public boolean hasMinimumValue() {
                        return (this.bitField0_ & 1) != 0;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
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

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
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

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
                    public boolean hasMaximumValue() {
                        return (this.bitField0_ & 2) != 0;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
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

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder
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

                public static Range getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static Parser<Range> parser() {
                    return PARSER;
                }

                @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
                public Parser<Range> getParserForType() {
                    return PARSER;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Range getDefaultInstanceForType() {
                    return DEFAULT_INSTANCE;
                }
            }

            public enum TypeCase implements Internal.EnumLite {
                VALUE(2),
                RANGE(3),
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
                    if (i == 2) {
                        return VALUE;
                    }
                    if (i != 3) {
                        return null;
                    }
                    return RANGE;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public int getNumber() {
                    return this.value;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public TypeCase getTypeCase() {
                return TypeCase.forNumber(this.typeCase_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public List<StatesEnum> getStatesList() {
                return new Internal.ListAdapter(this.states_, states_converter_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public int getStatesCount() {
                return this.states_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public StatesEnum getStates(int i) {
                return states_converter_.convert(this.states_.get(i));
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public List<Integer> getStatesValueList() {
                return this.states_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public int getStatesValue(int i) {
                return this.states_.get(i).intValue();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public boolean hasValue() {
                return this.typeCase_ == 2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public ByteString getValue() {
                if (this.typeCase_ == 2) {
                    return (ByteString) this.type_;
                }
                return ByteString.EMPTY;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public boolean hasRange() {
                return this.typeCase_ == 3;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public Range getRange() {
                if (this.typeCase_ == 3) {
                    return (Range) this.type_;
                }
                return Range.getDefaultInstance();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
            public RangeOrBuilder getRangeOrBuilder() {
                if (this.typeCase_ == 3) {
                    return (Range) this.type_;
                }
                return Range.getDefaultInstance();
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
                getSerializedSize();
                if (getStatesList().size() > 0) {
                    codedOutputStream.writeUInt32NoTag(10);
                    codedOutputStream.writeUInt32NoTag(this.statesMemoizedSerializedSize);
                }
                for (int i = 0; i < this.states_.size(); i++) {
                    codedOutputStream.writeEnumNoTag(this.states_.get(i).intValue());
                }
                if (this.typeCase_ == 2) {
                    codedOutputStream.writeBytes(2, (ByteString) this.type_);
                }
                if (this.typeCase_ == 3) {
                    codedOutputStream.writeMessage(3, (Range) this.type_);
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeEnumSizeNoTag = 0;
                for (int i2 = 0; i2 < this.states_.size(); i2++) {
                    iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(this.states_.get(i2).intValue());
                }
                int iComputeUInt32SizeNoTag = !getStatesList().isEmpty() ? iComputeEnumSizeNoTag + 1 + CodedOutputStream.computeUInt32SizeNoTag(iComputeEnumSizeNoTag) : iComputeEnumSizeNoTag;
                this.statesMemoizedSerializedSize = iComputeEnumSizeNoTag;
                if (this.typeCase_ == 2) {
                    iComputeUInt32SizeNoTag += CodedOutputStream.computeBytesSize(2, (ByteString) this.type_);
                }
                if (this.typeCase_ == 3) {
                    iComputeUInt32SizeNoTag += CodedOutputStream.computeMessageSize(3, (Range) this.type_);
                }
                int serializedSize = iComputeUInt32SizeNoTag + getUnknownFields().getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof StateMappings)) {
                    return super.equals(obj);
                }
                StateMappings stateMappings = (StateMappings) obj;
                if (!this.states_.equals(stateMappings.states_) || !getTypeCase().equals(stateMappings.getTypeCase())) {
                    return false;
                }
                int i = this.typeCase_;
                if (i == 2) {
                    if (!getValue().equals(stateMappings.getValue())) {
                        return false;
                    }
                } else if (i == 3 && !getRange().equals(stateMappings.getRange())) {
                    return false;
                }
                return getUnknownFields().equals(stateMappings.getUnknownFields());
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
                if (getStatesCount() > 0) {
                    iHashCode2 = (((iHashCode2 * 37) + 1) * 53) + this.states_.hashCode();
                }
                int i3 = this.typeCase_;
                if (i3 == 2) {
                    i = ((iHashCode2 * 37) + 2) * 53;
                    iHashCode = getValue().hashCode();
                } else {
                    if (i3 == 3) {
                        i = ((iHashCode2 * 37) + 3) * 53;
                        iHashCode = getRange().hashCode();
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

            public static StateMappings parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static StateMappings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static StateMappings parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static StateMappings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static StateMappings parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static StateMappings parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static StateMappings parseFrom(InputStream inputStream) throws IOException {
                return (StateMappings) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static StateMappings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (StateMappings) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static StateMappings parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (StateMappings) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static StateMappings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (StateMappings) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static StateMappings parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (StateMappings) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static StateMappings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (StateMappings) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(StateMappings stateMappings) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(stateMappings);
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

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements StateMappingsOrBuilder {
                private int bitField0_;
                private SingleFieldBuilderV3<Range, Range.Builder, RangeOrBuilder> rangeBuilder_;
                private List<Integer> states_;
                private int typeCase_;
                private Object type_;

                private void buildPartial0(StateMappings stateMappings) {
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
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_fieldAccessorTable.ensureFieldAccessorsInitialized(StateMappings.class, Builder.class);
                }

                private Builder() {
                    this.typeCase_ = 0;
                    this.states_ = Collections.EMPTY_LIST;
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.typeCase_ = 0;
                    this.states_ = Collections.EMPTY_LIST;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo3457clear() {
                    super.mo3457clear();
                    this.bitField0_ = 0;
                    this.states_ = Collections.EMPTY_LIST;
                    this.bitField0_ = 0;
                    SingleFieldBuilderV3<Range, Range.Builder, RangeOrBuilder> singleFieldBuilderV3 = this.rangeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.clear();
                    }
                    this.typeCase_ = 0;
                    this.type_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_descriptor;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public StateMappings getDefaultInstanceForType() {
                    return StateMappings.getDefaultInstance();
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public StateMappings build() {
                    StateMappings stateMappingsBuildPartial = buildPartial();
                    if (stateMappingsBuildPartial.isInitialized()) {
                        return stateMappingsBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) stateMappingsBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public StateMappings buildPartial() {
                    StateMappings stateMappings = new StateMappings(this, null);
                    buildPartialRepeatedFields(stateMappings);
                    if (this.bitField0_ != 0) {
                        buildPartial0(stateMappings);
                    }
                    buildPartialOneofs(stateMappings);
                    onBuilt();
                    return stateMappings;
                }

                private void buildPartialRepeatedFields(StateMappings stateMappings) {
                    if ((this.bitField0_ & 1) != 0) {
                        this.states_ = Collections.unmodifiableList(this.states_);
                        this.bitField0_ &= -2;
                    }
                    stateMappings.states_ = this.states_;
                }

                private void buildPartialOneofs(StateMappings stateMappings) {
                    SingleFieldBuilderV3<Range, Range.Builder, RangeOrBuilder> singleFieldBuilderV3;
                    stateMappings.typeCase_ = this.typeCase_;
                    stateMappings.type_ = this.type_;
                    if (this.typeCase_ != 3 || (singleFieldBuilderV3 = this.rangeBuilder_) == null) {
                        return;
                    }
                    stateMappings.type_ = singleFieldBuilderV3.build();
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
                    if (message instanceof StateMappings) {
                        return mergeFrom((StateMappings) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(StateMappings stateMappings) {
                    if (stateMappings == StateMappings.getDefaultInstance()) {
                        return this;
                    }
                    if (!stateMappings.states_.isEmpty()) {
                        if (this.states_.isEmpty()) {
                            this.states_ = stateMappings.states_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureStatesIsMutable();
                            this.states_.addAll(stateMappings.states_);
                        }
                        onChanged();
                    }
                    int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$StateMappings$TypeCase[stateMappings.getTypeCase().ordinal()];
                    if (i == 1) {
                        setValue(stateMappings.getValue());
                    } else if (i == 2) {
                        mergeRange(stateMappings.getRange());
                    }
                    mo3460mergeUnknownFields(stateMappings.getUnknownFields());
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
                                        int i = codedInputStream.readEnum();
                                        ensureStatesIsMutable();
                                        this.states_.add(Integer.valueOf(i));
                                    } else if (tag == 10) {
                                        int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                        while (codedInputStream.getBytesUntilLimit() > 0) {
                                            int i2 = codedInputStream.readEnum();
                                            ensureStatesIsMutable();
                                            this.states_.add(Integer.valueOf(i2));
                                        }
                                        codedInputStream.popLimit(iPushLimit);
                                    } else if (tag == 18) {
                                        this.type_ = codedInputStream.readBytes();
                                        this.typeCase_ = 2;
                                    } else if (tag == 26) {
                                        codedInputStream.readMessage(getRangeFieldBuilder().getBuilder(), extensionRegistryLite);
                                        this.typeCase_ = 3;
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public TypeCase getTypeCase() {
                    return TypeCase.forNumber(this.typeCase_);
                }

                public Builder clearType() {
                    this.typeCase_ = 0;
                    this.type_ = null;
                    onChanged();
                    return this;
                }

                private void ensureStatesIsMutable() {
                    if ((this.bitField0_ & 1) == 0) {
                        this.states_ = new ArrayList(this.states_);
                        this.bitField0_ |= 1;
                    }
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public List<StatesEnum> getStatesList() {
                    return new Internal.ListAdapter(this.states_, StateMappings.states_converter_);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public int getStatesCount() {
                    return this.states_.size();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public StatesEnum getStates(int i) {
                    return (StatesEnum) StateMappings.states_converter_.convert(this.states_.get(i));
                }

                public Builder setStates(int i, StatesEnum statesEnum) {
                    statesEnum.getClass();
                    ensureStatesIsMutable();
                    this.states_.set(i, Integer.valueOf(statesEnum.getNumber()));
                    onChanged();
                    return this;
                }

                public Builder addStates(StatesEnum statesEnum) {
                    statesEnum.getClass();
                    ensureStatesIsMutable();
                    this.states_.add(Integer.valueOf(statesEnum.getNumber()));
                    onChanged();
                    return this;
                }

                public Builder addAllStates(Iterable<? extends StatesEnum> iterable) {
                    ensureStatesIsMutable();
                    Iterator<? extends StatesEnum> it = iterable.iterator();
                    while (it.hasNext()) {
                        this.states_.add(Integer.valueOf(it.next().getNumber()));
                    }
                    onChanged();
                    return this;
                }

                public Builder clearStates() {
                    this.states_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public List<Integer> getStatesValueList() {
                    return Collections.unmodifiableList(this.states_);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public int getStatesValue(int i) {
                    return this.states_.get(i).intValue();
                }

                public Builder setStatesValue(int i, int i2) {
                    ensureStatesIsMutable();
                    this.states_.set(i, Integer.valueOf(i2));
                    onChanged();
                    return this;
                }

                public Builder addStatesValue(int i) {
                    ensureStatesIsMutable();
                    this.states_.add(Integer.valueOf(i));
                    onChanged();
                    return this;
                }

                public Builder addAllStatesValue(Iterable<Integer> iterable) {
                    ensureStatesIsMutable();
                    for (Integer num : iterable) {
                        num.intValue();
                        this.states_.add(num);
                    }
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public boolean hasValue() {
                    return this.typeCase_ == 2;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public ByteString getValue() {
                    if (this.typeCase_ == 2) {
                        return (ByteString) this.type_;
                    }
                    return ByteString.EMPTY;
                }

                public Builder setValue(ByteString byteString) {
                    byteString.getClass();
                    this.typeCase_ = 2;
                    this.type_ = byteString;
                    onChanged();
                    return this;
                }

                public Builder clearValue() {
                    if (this.typeCase_ == 2) {
                        this.typeCase_ = 0;
                        this.type_ = null;
                        onChanged();
                    }
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public boolean hasRange() {
                    return this.typeCase_ == 3;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public Range getRange() {
                    SingleFieldBuilderV3<Range, Range.Builder, RangeOrBuilder> singleFieldBuilderV3 = this.rangeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if (this.typeCase_ == 3) {
                            return (Range) this.type_;
                        }
                        return Range.getDefaultInstance();
                    }
                    if (this.typeCase_ == 3) {
                        return (Range) singleFieldBuilderV3.getMessage();
                    }
                    return Range.getDefaultInstance();
                }

                public Builder setRange(Range range) {
                    SingleFieldBuilderV3<Range, Range.Builder, RangeOrBuilder> singleFieldBuilderV3 = this.rangeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        range.getClass();
                        this.type_ = range;
                        onChanged();
                    } else {
                        singleFieldBuilderV3.setMessage(range);
                    }
                    this.typeCase_ = 3;
                    return this;
                }

                public Builder setRange(Range.Builder builder) {
                    SingleFieldBuilderV3<Range, Range.Builder, RangeOrBuilder> singleFieldBuilderV3 = this.rangeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.type_ = builder.build();
                        onChanged();
                    } else {
                        singleFieldBuilderV3.setMessage(builder.build());
                    }
                    this.typeCase_ = 3;
                    return this;
                }

                public Builder mergeRange(Range range) {
                    SingleFieldBuilderV3<Range, Range.Builder, RangeOrBuilder> singleFieldBuilderV3 = this.rangeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if (this.typeCase_ == 3 && this.type_ != Range.getDefaultInstance()) {
                            this.type_ = Range.newBuilder((Range) this.type_).mergeFrom(range).buildPartial();
                        } else {
                            this.type_ = range;
                        }
                        onChanged();
                    } else if (this.typeCase_ == 3) {
                        singleFieldBuilderV3.mergeFrom(range);
                    } else {
                        singleFieldBuilderV3.setMessage(range);
                    }
                    this.typeCase_ = 3;
                    return this;
                }

                public Builder clearRange() {
                    SingleFieldBuilderV3<Range, Range.Builder, RangeOrBuilder> singleFieldBuilderV3 = this.rangeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if (this.typeCase_ == 3) {
                            this.typeCase_ = 0;
                            this.type_ = null;
                            onChanged();
                        }
                        return this;
                    }
                    if (this.typeCase_ == 3) {
                        this.typeCase_ = 0;
                        this.type_ = null;
                    }
                    singleFieldBuilderV3.clear();
                    return this;
                }

                public Range.Builder getRangeBuilder() {
                    return (Range.Builder) getRangeFieldBuilder().getBuilder();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.Semantics.StateMappingsOrBuilder
                public RangeOrBuilder getRangeOrBuilder() {
                    SingleFieldBuilderV3<Range, Range.Builder, RangeOrBuilder> singleFieldBuilderV3;
                    int i = this.typeCase_;
                    if (i == 3 && (singleFieldBuilderV3 = this.rangeBuilder_) != null) {
                        return (RangeOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    if (i == 3) {
                        return (Range) this.type_;
                    }
                    return Range.getDefaultInstance();
                }

                private SingleFieldBuilderV3<Range, Range.Builder, RangeOrBuilder> getRangeFieldBuilder() {
                    if (this.rangeBuilder_ == null) {
                        if (this.typeCase_ != 3) {
                            this.type_ = Range.getDefaultInstance();
                        }
                        this.rangeBuilder_ = new SingleFieldBuilderV3<>((Range) this.type_, getParentForChildren(), isClean());
                        this.type_ = null;
                    }
                    this.typeCase_ = 3;
                    onChanged();
                    return this.rangeBuilder_;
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

            public static StateMappings getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<StateMappings> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<StateMappings> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public StateMappings getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public List<ActionMappings> getActionMappingsList() {
            return this.actionMappings_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public List<? extends ActionMappingsOrBuilder> getActionMappingsOrBuilderList() {
            return this.actionMappings_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public int getActionMappingsCount() {
            return this.actionMappings_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public ActionMappings getActionMappings(int i) {
            return this.actionMappings_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public ActionMappingsOrBuilder getActionMappingsOrBuilder(int i) {
            return this.actionMappings_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public List<StateMappings> getStateMappingsList() {
            return this.stateMappings_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public List<? extends StateMappingsOrBuilder> getStateMappingsOrBuilderList() {
            return this.stateMappings_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public int getStateMappingsCount() {
            return this.stateMappings_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public StateMappings getStateMappings(int i) {
            return this.stateMappings_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
        public StateMappingsOrBuilder getStateMappingsOrBuilder(int i) {
            return this.stateMappings_.get(i);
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
            for (int i = 0; i < this.actionMappings_.size(); i++) {
                codedOutputStream.writeMessage(1, this.actionMappings_.get(i));
            }
            for (int i2 = 0; i2 < this.stateMappings_.size(); i2++) {
                codedOutputStream.writeMessage(2, this.stateMappings_.get(i2));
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
            for (int i2 = 0; i2 < this.actionMappings_.size(); i2++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.actionMappings_.get(i2));
            }
            for (int i3 = 0; i3 < this.stateMappings_.size(); i3++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, this.stateMappings_.get(i3));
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
            if (!(obj instanceof Semantics)) {
                return super.equals(obj);
            }
            Semantics semantics = (Semantics) obj;
            return getActionMappingsList().equals(semantics.getActionMappingsList()) && getStateMappingsList().equals(semantics.getStateMappingsList()) && getUnknownFields().equals(semantics.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getActionMappingsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getActionMappingsList().hashCode();
            }
            if (getStateMappingsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getStateMappingsList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static Semantics parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Semantics parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Semantics parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Semantics parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Semantics parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Semantics parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Semantics parseFrom(InputStream inputStream) throws IOException {
            return (Semantics) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Semantics parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Semantics) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Semantics parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Semantics) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Semantics parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Semantics) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Semantics parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Semantics) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Semantics parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Semantics) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Semantics semantics) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(semantics);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SemanticsOrBuilder {
            private RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> actionMappingsBuilder_;
            private List<ActionMappings> actionMappings_;
            private int bitField0_;
            private RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> stateMappingsBuilder_;
            private List<StateMappings> stateMappings_;

            private void buildPartial0(Semantics semantics) {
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
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_fieldAccessorTable.ensureFieldAccessorsInitialized(Semantics.class, Builder.class);
            }

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.actionMappings_ = list;
                this.stateMappings_ = list;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                List list = Collections.EMPTY_LIST;
                this.actionMappings_ = list;
                this.stateMappings_ = list;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.actionMappings_ = Collections.EMPTY_LIST;
                } else {
                    this.actionMappings_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -2;
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV4 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV4 == null) {
                    this.stateMappings_ = Collections.EMPTY_LIST;
                } else {
                    this.stateMappings_ = null;
                    repeatedFieldBuilderV4.clear();
                }
                this.bitField0_ &= -3;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return SemanticsOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Semantics getDefaultInstanceForType() {
                return Semantics.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Semantics build() {
                Semantics semanticsBuildPartial = buildPartial();
                if (semanticsBuildPartial.isInitialized()) {
                    return semanticsBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) semanticsBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Semantics buildPartial() {
                Semantics semantics = new Semantics(this, null);
                buildPartialRepeatedFields(semantics);
                if (this.bitField0_ != 0) {
                    buildPartial0(semantics);
                }
                onBuilt();
                return semantics;
            }

            private void buildPartialRepeatedFields(Semantics semantics) {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    semantics.actionMappings_ = repeatedFieldBuilderV3.build();
                } else {
                    if ((this.bitField0_ & 1) != 0) {
                        this.actionMappings_ = Collections.unmodifiableList(this.actionMappings_);
                        this.bitField0_ &= -2;
                    }
                    semantics.actionMappings_ = this.actionMappings_;
                }
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV4 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV4 != null) {
                    semantics.stateMappings_ = repeatedFieldBuilderV4.build();
                    return;
                }
                if ((this.bitField0_ & 2) != 0) {
                    this.stateMappings_ = Collections.unmodifiableList(this.stateMappings_);
                    this.bitField0_ &= -3;
                }
                semantics.stateMappings_ = this.stateMappings_;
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
                if (message instanceof Semantics) {
                    return mergeFrom((Semantics) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Semantics semantics) {
                if (semantics == Semantics.getDefaultInstance()) {
                    return this;
                }
                if (this.actionMappingsBuilder_ == null) {
                    if (!semantics.actionMappings_.isEmpty()) {
                        if (this.actionMappings_.isEmpty()) {
                            this.actionMappings_ = semantics.actionMappings_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureActionMappingsIsMutable();
                            this.actionMappings_.addAll(semantics.actionMappings_);
                        }
                        onChanged();
                    }
                } else if (!semantics.actionMappings_.isEmpty()) {
                    if (!this.actionMappingsBuilder_.isEmpty()) {
                        this.actionMappingsBuilder_.addAllMessages(semantics.actionMappings_);
                    } else {
                        this.actionMappingsBuilder_.dispose();
                        this.actionMappingsBuilder_ = null;
                        this.actionMappings_ = semantics.actionMappings_;
                        this.bitField0_ &= -2;
                        this.actionMappingsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getActionMappingsFieldBuilder() : null;
                    }
                }
                if (this.stateMappingsBuilder_ == null) {
                    if (!semantics.stateMappings_.isEmpty()) {
                        if (this.stateMappings_.isEmpty()) {
                            this.stateMappings_ = semantics.stateMappings_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureStateMappingsIsMutable();
                            this.stateMappings_.addAll(semantics.stateMappings_);
                        }
                        onChanged();
                    }
                } else if (!semantics.stateMappings_.isEmpty()) {
                    if (!this.stateMappingsBuilder_.isEmpty()) {
                        this.stateMappingsBuilder_.addAllMessages(semantics.stateMappings_);
                    } else {
                        this.stateMappingsBuilder_.dispose();
                        this.stateMappingsBuilder_ = null;
                        this.stateMappings_ = semantics.stateMappings_;
                        this.bitField0_ &= -3;
                        this.stateMappingsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getStateMappingsFieldBuilder() : null;
                    }
                }
                mo3460mergeUnknownFields(semantics.getUnknownFields());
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
                                    ActionMappings actionMappings = (ActionMappings) codedInputStream.readMessage(ActionMappings.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureActionMappingsIsMutable();
                                        this.actionMappings_.add(actionMappings);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(actionMappings);
                                    }
                                } else if (tag == 18) {
                                    StateMappings stateMappings = (StateMappings) codedInputStream.readMessage(StateMappings.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV4 = this.stateMappingsBuilder_;
                                    if (repeatedFieldBuilderV4 == null) {
                                        ensureStateMappingsIsMutable();
                                        this.stateMappings_.add(stateMappings);
                                    } else {
                                        repeatedFieldBuilderV4.addMessage(stateMappings);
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

            private void ensureActionMappingsIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.actionMappings_ = new ArrayList(this.actionMappings_);
                    this.bitField0_ |= 1;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public List<ActionMappings> getActionMappingsList() {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.actionMappings_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public int getActionMappingsCount() {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.actionMappings_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public ActionMappings getActionMappings(int i) {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.actionMappings_.get(i);
                }
                return (ActionMappings) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setActionMappings(int i, ActionMappings actionMappings) {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    actionMappings.getClass();
                    ensureActionMappingsIsMutable();
                    this.actionMappings_.set(i, actionMappings);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, actionMappings);
                return this;
            }

            public Builder setActionMappings(int i, ActionMappings.Builder builder) {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureActionMappingsIsMutable();
                    this.actionMappings_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addActionMappings(ActionMappings actionMappings) {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    actionMappings.getClass();
                    ensureActionMappingsIsMutable();
                    this.actionMappings_.add(actionMappings);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(actionMappings);
                return this;
            }

            public Builder addActionMappings(int i, ActionMappings actionMappings) {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    actionMappings.getClass();
                    ensureActionMappingsIsMutable();
                    this.actionMappings_.add(i, actionMappings);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, actionMappings);
                return this;
            }

            public Builder addActionMappings(ActionMappings.Builder builder) {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureActionMappingsIsMutable();
                    this.actionMappings_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addActionMappings(int i, ActionMappings.Builder builder) {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureActionMappingsIsMutable();
                    this.actionMappings_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllActionMappings(Iterable<? extends ActionMappings> iterable) {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureActionMappingsIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.actionMappings_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearActionMappings() {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.actionMappings_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeActionMappings(int i) {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureActionMappingsIsMutable();
                    this.actionMappings_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public ActionMappings.Builder getActionMappingsBuilder(int i) {
                return (ActionMappings.Builder) getActionMappingsFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public ActionMappingsOrBuilder getActionMappingsOrBuilder(int i) {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.actionMappings_.get(i);
                }
                return (ActionMappingsOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public List<? extends ActionMappingsOrBuilder> getActionMappingsOrBuilderList() {
                RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> repeatedFieldBuilderV3 = this.actionMappingsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.actionMappings_);
            }

            public ActionMappings.Builder addActionMappingsBuilder() {
                return (ActionMappings.Builder) getActionMappingsFieldBuilder().addBuilder(ActionMappings.getDefaultInstance());
            }

            public ActionMappings.Builder addActionMappingsBuilder(int i) {
                return (ActionMappings.Builder) getActionMappingsFieldBuilder().addBuilder(i, ActionMappings.getDefaultInstance());
            }

            public List<ActionMappings.Builder> getActionMappingsBuilderList() {
                return getActionMappingsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<ActionMappings, ActionMappings.Builder, ActionMappingsOrBuilder> getActionMappingsFieldBuilder() {
                if (this.actionMappingsBuilder_ == null) {
                    this.actionMappingsBuilder_ = new RepeatedFieldBuilderV3<>(this.actionMappings_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.actionMappings_ = null;
                }
                return this.actionMappingsBuilder_;
            }

            private void ensureStateMappingsIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.stateMappings_ = new ArrayList(this.stateMappings_);
                    this.bitField0_ |= 2;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public List<StateMappings> getStateMappingsList() {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.stateMappings_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public int getStateMappingsCount() {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.stateMappings_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public StateMappings getStateMappings(int i) {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.stateMappings_.get(i);
                }
                return (StateMappings) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setStateMappings(int i, StateMappings stateMappings) {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    stateMappings.getClass();
                    ensureStateMappingsIsMutable();
                    this.stateMappings_.set(i, stateMappings);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, stateMappings);
                return this;
            }

            public Builder setStateMappings(int i, StateMappings.Builder builder) {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureStateMappingsIsMutable();
                    this.stateMappings_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addStateMappings(StateMappings stateMappings) {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    stateMappings.getClass();
                    ensureStateMappingsIsMutable();
                    this.stateMappings_.add(stateMappings);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(stateMappings);
                return this;
            }

            public Builder addStateMappings(int i, StateMappings stateMappings) {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    stateMappings.getClass();
                    ensureStateMappingsIsMutable();
                    this.stateMappings_.add(i, stateMappings);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, stateMappings);
                return this;
            }

            public Builder addStateMappings(StateMappings.Builder builder) {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureStateMappingsIsMutable();
                    this.stateMappings_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addStateMappings(int i, StateMappings.Builder builder) {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureStateMappingsIsMutable();
                    this.stateMappings_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllStateMappings(Iterable<? extends StateMappings> iterable) {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureStateMappingsIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.stateMappings_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearStateMappings() {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.stateMappings_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -3;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeStateMappings(int i) {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureStateMappingsIsMutable();
                    this.stateMappings_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public StateMappings.Builder getStateMappingsBuilder(int i) {
                return (StateMappings.Builder) getStateMappingsFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public StateMappingsOrBuilder getStateMappingsOrBuilder(int i) {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.stateMappings_.get(i);
                }
                return (StateMappingsOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass.SemanticsOrBuilder
            public List<? extends StateMappingsOrBuilder> getStateMappingsOrBuilderList() {
                RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> repeatedFieldBuilderV3 = this.stateMappingsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.stateMappings_);
            }

            public StateMappings.Builder addStateMappingsBuilder() {
                return (StateMappings.Builder) getStateMappingsFieldBuilder().addBuilder(StateMappings.getDefaultInstance());
            }

            public StateMappings.Builder addStateMappingsBuilder(int i) {
                return (StateMappings.Builder) getStateMappingsFieldBuilder().addBuilder(i, StateMappings.getDefaultInstance());
            }

            public List<StateMappings.Builder> getStateMappingsBuilderList() {
                return getStateMappingsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<StateMappings, StateMappings.Builder, StateMappingsOrBuilder> getStateMappingsFieldBuilder() {
                if (this.stateMappingsBuilder_ == null) {
                    this.stateMappingsBuilder_ = new RepeatedFieldBuilderV3<>(this.stateMappings_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    this.stateMappings_ = null;
                }
                return this.stateMappingsBuilder_;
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

        public static Semantics getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Semantics> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Semantics> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public Semantics getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$ActionMappings$TypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$StateMappings$TypeCase;

        static {
            int[] iArr = new int[Semantics.StateMappings.TypeCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$StateMappings$TypeCase = iArr;
            try {
                iArr[Semantics.StateMappings.TypeCase.VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$StateMappings$TypeCase[Semantics.StateMappings.TypeCase.RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$StateMappings$TypeCase[Semantics.StateMappings.TypeCase.TYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Semantics.ActionMappings.TypeCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$ActionMappings$TypeCase = iArr2;
            try {
                iArr2[Semantics.ActionMappings.TypeCase.DIRECTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$SemanticsOuterClass$Semantics$ActionMappings$TypeCase[Semantics.ActionMappings.TypeCase.TYPE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"ActionMappings", "StateMappings"});
        Descriptors.Descriptor descriptor3 = descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Actions", "Directive", "Type"});
        Descriptors.Descriptor descriptor4 = descriptor3.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_ActionMappings_Directive_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Name", "Payload"});
        Descriptors.Descriptor descriptor5 = descriptor2.getNestedTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_descriptor = descriptor5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"States", "Value", "Range", "Type"});
        Descriptors.Descriptor descriptor6 = descriptor5.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_descriptor = descriptor6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Semantics_StateMappings_Range_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"MinimumValue", "MaximumValue"});
        NumberOuterClass.getDescriptor();
    }
}
