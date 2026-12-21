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
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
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
public final class AlexaGadgetStateListener {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001eAlexaGadgetStateListener.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"Ç\u0001\n StateUpdateDirectivePayloadProto\u0012|\n\u0006states\u0018\u0001 \u0003(\u000b2l.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.StateUpdateDirectivePayloadProto.States\u001a%\n\u0006States\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\tb\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_fieldAccessorTable;

    public interface StateUpdateDirectivePayloadProtoOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo7874getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo7874getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        StateUpdateDirectivePayloadProto.States getStates(int i);

        int getStatesCount();

        List<StateUpdateDirectivePayloadProto.States> getStatesList();

        StateUpdateDirectivePayloadProto.StatesOrBuilder getStatesOrBuilder(int i);

        List<? extends StateUpdateDirectivePayloadProto.StatesOrBuilder> getStatesOrBuilderList();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private AlexaGadgetStateListener() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class StateUpdateDirectivePayloadProto extends GeneratedMessageV3 implements StateUpdateDirectivePayloadProtoOrBuilder {
        private static final StateUpdateDirectivePayloadProto DEFAULT_INSTANCE = new StateUpdateDirectivePayloadProto();
        private static final Parser<StateUpdateDirectivePayloadProto> PARSER = new AbstractParser<StateUpdateDirectivePayloadProto>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public StateUpdateDirectivePayloadProto m7880parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = StateUpdateDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7907mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m7886buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m7886buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m7886buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m7886buildPartial());
                }
            }
        };
        public static final int STATES_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private List<States> states_;

        public interface StatesOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ Message mo7918getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ MessageLite mo7918getDefaultInstanceForType();

            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            String getName();

            ByteString getNameBytes();

            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ UnknownFieldSet getUnknownFields();

            String getValue();

            ByteString getValueBytes();

            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ boolean isInitialized();
        }

        private StateUpdateDirectivePayloadProto(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private StateUpdateDirectivePayloadProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.states_ = Collections.EMPTY_LIST;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new StateUpdateDirectivePayloadProto();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(StateUpdateDirectivePayloadProto.class, Builder.class);
        }

        public static final class States extends GeneratedMessageV3 implements StatesOrBuilder {
            public static final int NAME_FIELD_NUMBER = 1;
            public static final int VALUE_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private volatile Object name_;
            private volatile Object value_;
            private static final States DEFAULT_INSTANCE = new States();
            private static final Parser<States> PARSER = new AbstractParser<States>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.States.1
                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
                /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
                public States m7924parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = States.newBuilder();
                    try {
                        builderNewBuilder.m7951mergeFrom(codedInputStream, extensionRegistryLite);
                        return builderNewBuilder.m7930buildPartial();
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m7930buildPartial());
                    } catch (UninitializedMessageException e2) {
                        throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m7930buildPartial());
                    } catch (InvalidProtocolBufferException e3) {
                        throw e3.setUnfinishedMessage(builderNewBuilder.m7930buildPartial());
                    }
                }
            };

            private States(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.name_ = "";
                this.value_ = "";
                this.memoizedIsInitialized = (byte) -1;
            }

            private States() {
                this.name_ = "";
                this.value_ = "";
                this.memoizedIsInitialized = (byte) -1;
                this.name_ = "";
                this.value_ = "";
            }

            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new States();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return ((GeneratedMessageV3) this).unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_fieldAccessorTable.ensureFieldAccessorsInitialized(States.class, Builder.class);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.name_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            public ByteString getNameBytes() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.name_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            public String getValue() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.value_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            public ByteString getValueBytes() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.value_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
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
                if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
                }
                if (!GeneratedMessageV3.isStringEmpty(this.value_)) {
                    GeneratedMessageV3.writeString(codedOutputStream, 2, this.value_);
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            public int getSerializedSize() {
                int i = ((AbstractMessage) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.name_) ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
                if (!GeneratedMessageV3.isStringEmpty(this.value_)) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.value_);
                }
                int serializedSize = iComputeStringSize + getUnknownFields().getSerializedSize();
                ((AbstractMessage) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof States)) {
                    return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
                }
                States states = (States) obj;
                return getName().equals(states.getName()) && getValue().equals(states.getValue()) && getUnknownFields().equals(states.getUnknownFields());
            }

            public int hashCode() {
                int i = ((AbstractMessageLite) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + getValue().hashCode()) * 29) + getUnknownFields().hashCode();
                ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
                return iHashCode;
            }

            public static States parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (States) PARSER.parseFrom(byteBuffer);
            }

            public static States parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (States) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static States parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (States) PARSER.parseFrom(byteString);
            }

            public static States parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (States) PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static States parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (States) PARSER.parseFrom(bArr);
            }

            public static States parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (States) PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static States parseFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static States parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static States parseDelimitedFrom(InputStream inputStream) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static States parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static States parseFrom(CodedInputStream codedInputStream) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static States parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7921newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m7923toBuilder();
            }

            public static Builder newBuilder(States states) {
                return DEFAULT_INSTANCE.m7923toBuilder().mergeFrom(states);
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7923toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
            public Builder m7920newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent);
            }

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements StatesOrBuilder {
                private int bitField0_;
                private Object name_;
                private Object value_;

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_descriptor;
                }

                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_fieldAccessorTable.ensureFieldAccessorsInitialized(States.class, Builder.class);
                }

                private Builder() {
                    this.name_ = "";
                    this.value_ = "";
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.name_ = "";
                    this.value_ = "";
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7934clear() {
                    super.clear();
                    this.bitField0_ = 0;
                    this.name_ = "";
                    this.value_ = "";
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public States mo7918getDefaultInstanceForType() {
                    return States.getDefaultInstance();
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public States m7928build() throws UninitializedMessageException {
                    States statesM7930buildPartial = m7930buildPartial();
                    if (statesM7930buildPartial.isInitialized()) {
                        return statesM7930buildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException(statesM7930buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public States m7930buildPartial() {
                    States states = new States(this);
                    if (this.bitField0_ != 0) {
                        buildPartial0(states);
                    }
                    onBuilt();
                    return states;
                }

                private void buildPartial0(States states) {
                    int i = this.bitField0_;
                    if ((i & 1) != 0) {
                        states.name_ = this.name_;
                    }
                    if ((i & 2) != 0) {
                        states.value_ = this.value_;
                    }
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7945clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7956setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7936clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7939clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.clearOneof(oneofDescriptor);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7958setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                    return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7926addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7950mergeFrom(Message message) {
                    if (message instanceof States) {
                        return mergeFrom((States) message);
                    }
                    super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                    return this;
                }

                public Builder mergeFrom(States states) {
                    if (states == States.getDefaultInstance()) {
                        return this;
                    }
                    if (!states.getName().isEmpty()) {
                        this.name_ = states.name_;
                        this.bitField0_ |= 1;
                        onChanged();
                    }
                    if (!states.getValue().isEmpty()) {
                        this.value_ = states.value_;
                        this.bitField0_ |= 2;
                        onChanged();
                    }
                    m7954mergeUnknownFields(states.getUnknownFields());
                    onChanged();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7951mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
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
                                        this.value_ = codedInputStream.readStringRequireUtf8();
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                public String getName() {
                    Object obj = this.name_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.name_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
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
                    this.name_ = States.getDefaultInstance().getName();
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                public String getValue() {
                    Object obj = this.value_;
                    if (!(obj instanceof String)) {
                        String stringUtf8 = ((ByteString) obj).toStringUtf8();
                        this.value_ = stringUtf8;
                        return stringUtf8;
                    }
                    return (String) obj;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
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
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder clearValue() {
                    this.value_ = States.getDefaultInstance().getValue();
                    this.bitField0_ &= -3;
                    onChanged();
                    return this;
                }

                public Builder setValueBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.value_ = byteString;
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7960setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7954mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mergeUnknownFields(unknownFieldSet);
                }
            }

            public static States getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<States> parser() {
                return PARSER;
            }

            public Parser<States> getParserForType() {
                return PARSER;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public States mo7918getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public List<States> getStatesList() {
            return this.states_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public List<? extends StatesOrBuilder> getStatesOrBuilderList() {
            return this.states_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public int getStatesCount() {
            return this.states_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public States getStates(int i) {
            return this.states_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public StatesOrBuilder getStatesOrBuilder(int i) {
            return this.states_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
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
            for (int i = 0; i < this.states_.size(); i++) {
                codedOutputStream.writeMessage(1, this.states_.get(i));
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.states_.size(); i2++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.states_.get(i2));
            }
            int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StateUpdateDirectivePayloadProto)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProto = (StateUpdateDirectivePayloadProto) obj;
            return getStatesList().equals(stateUpdateDirectivePayloadProto.getStatesList()) && getUnknownFields().equals(stateUpdateDirectivePayloadProto.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getStatesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getStatesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static StateUpdateDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (StateUpdateDirectivePayloadProto) PARSER.parseFrom(byteBuffer);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StateUpdateDirectivePayloadProto) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (StateUpdateDirectivePayloadProto) PARSER.parseFrom(byteString);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StateUpdateDirectivePayloadProto) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (StateUpdateDirectivePayloadProto) PARSER.parseFrom(bArr);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StateUpdateDirectivePayloadProto) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StateUpdateDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static StateUpdateDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7877newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7879toBuilder();
        }

        public static Builder newBuilder(StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7879toBuilder().mergeFrom(stateUpdateDirectivePayloadProto);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7879toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m7876newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements StateUpdateDirectivePayloadProtoOrBuilder {
            private int bitField0_;
            private RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> statesBuilder_;
            private List<States> states_;

            private void buildPartial0(StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProto) {
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_fieldAccessorTable.ensureFieldAccessorsInitialized(StateUpdateDirectivePayloadProto.class, Builder.class);
            }

            private Builder() {
                this.states_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.states_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7890clear() {
                super.clear();
                this.bitField0_ = 0;
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.states_ = Collections.EMPTY_LIST;
                } else {
                    this.states_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -2;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateUpdateDirectivePayloadProto mo7874getDefaultInstanceForType() {
                return StateUpdateDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateUpdateDirectivePayloadProto m7884build() throws UninitializedMessageException {
                StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProtoM7886buildPartial = m7886buildPartial();
                if (stateUpdateDirectivePayloadProtoM7886buildPartial.isInitialized()) {
                    return stateUpdateDirectivePayloadProtoM7886buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(stateUpdateDirectivePayloadProtoM7886buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateUpdateDirectivePayloadProto m7886buildPartial() {
                StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProto = new StateUpdateDirectivePayloadProto(this);
                buildPartialRepeatedFields(stateUpdateDirectivePayloadProto);
                if (this.bitField0_ != 0) {
                    buildPartial0(stateUpdateDirectivePayloadProto);
                }
                onBuilt();
                return stateUpdateDirectivePayloadProto;
            }

            private void buildPartialRepeatedFields(StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProto) {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    stateUpdateDirectivePayloadProto.states_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 1) != 0) {
                    this.states_ = Collections.unmodifiableList(this.states_);
                    this.bitField0_ &= -2;
                }
                stateUpdateDirectivePayloadProto.states_ = this.states_;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7901clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7912setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7892clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7895clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7914setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7882addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7906mergeFrom(Message message) {
                if (message instanceof StateUpdateDirectivePayloadProto) {
                    return mergeFrom((StateUpdateDirectivePayloadProto) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProto) {
                if (stateUpdateDirectivePayloadProto == StateUpdateDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                if (this.statesBuilder_ == null) {
                    if (!stateUpdateDirectivePayloadProto.states_.isEmpty()) {
                        if (this.states_.isEmpty()) {
                            this.states_ = stateUpdateDirectivePayloadProto.states_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureStatesIsMutable();
                            this.states_.addAll(stateUpdateDirectivePayloadProto.states_);
                        }
                        onChanged();
                    }
                } else if (!stateUpdateDirectivePayloadProto.states_.isEmpty()) {
                    if (!this.statesBuilder_.isEmpty()) {
                        this.statesBuilder_.addAllMessages(stateUpdateDirectivePayloadProto.states_);
                    } else {
                        this.statesBuilder_.dispose();
                        this.statesBuilder_ = null;
                        this.states_ = stateUpdateDirectivePayloadProto.states_;
                        this.bitField0_ &= -2;
                        this.statesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getStatesFieldBuilder() : null;
                    }
                }
                m7910mergeUnknownFields(stateUpdateDirectivePayloadProto.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7907mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    States message = codedInputStream.readMessage(States.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureStatesIsMutable();
                                        this.states_.add(message);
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

            private void ensureStatesIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.states_ = new ArrayList(this.states_);
                    this.bitField0_ |= 1;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public List<States> getStatesList() {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.states_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public int getStatesCount() {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.states_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public States getStates(int i) {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.states_.get(i);
                }
                return repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setStates(int i, States states) {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    states.getClass();
                    ensureStatesIsMutable();
                    this.states_.set(i, states);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, states);
                return this;
            }

            public Builder setStates(int i, States.Builder builder) {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureStatesIsMutable();
                    this.states_.set(i, builder.m7928build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.m7928build());
                return this;
            }

            public Builder addStates(States states) {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    states.getClass();
                    ensureStatesIsMutable();
                    this.states_.add(states);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(states);
                return this;
            }

            public Builder addStates(int i, States states) {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    states.getClass();
                    ensureStatesIsMutable();
                    this.states_.add(i, states);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, states);
                return this;
            }

            public Builder addStates(States.Builder builder) {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureStatesIsMutable();
                    this.states_.add(builder.m7928build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.m7928build());
                return this;
            }

            public Builder addStates(int i, States.Builder builder) {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureStatesIsMutable();
                    this.states_.add(i, builder.m7928build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.m7928build());
                return this;
            }

            public Builder addAllStates(Iterable<? extends States> iterable) {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureStatesIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.states_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearStates() {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.states_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeStates(int i) {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureStatesIsMutable();
                    this.states_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public States.Builder getStatesBuilder(int i) {
                return getStatesFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public StatesOrBuilder getStatesOrBuilder(int i) {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.states_.get(i);
                }
                return (StatesOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public List<? extends StatesOrBuilder> getStatesOrBuilderList() {
                RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> repeatedFieldBuilderV3 = this.statesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.states_);
            }

            public States.Builder addStatesBuilder() {
                return getStatesFieldBuilder().addBuilder(States.getDefaultInstance());
            }

            public States.Builder addStatesBuilder(int i) {
                return getStatesFieldBuilder().addBuilder(i, States.getDefaultInstance());
            }

            public List<States.Builder> getStatesBuilderList() {
                return getStatesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<States, States.Builder, StatesOrBuilder> getStatesFieldBuilder() {
                if (this.statesBuilder_ == null) {
                    this.statesBuilder_ = new RepeatedFieldBuilderV3<>(this.states_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.states_ = null;
                }
                return this.statesBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7916setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7910mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static StateUpdateDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<StateUpdateDirectivePayloadProto> parser() {
            return PARSER;
        }

        public Parser<StateUpdateDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public StateUpdateDirectivePayloadProto mo7874getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"States"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Name", "Value"});
    }
}
