package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.g2;
import com.google.protobuf.h1;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.n0;
import com.google.protobuf.n1;
import com.google.protobuf.v2;
import com.google.protobuf.x;
import com.google.protobuf.x2;
import com.google.protobuf.y1;
import com.google.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class AlexaGadgetStateListener {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u001eAlexaGadgetStateListener.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"Ç\u0001\n StateUpdateDirectivePayloadProto\u0012|\n\u0006states\u0018\u0001 \u0003(\u000b2l.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.StateUpdateDirectivePayloadProto.States\u001a%\n\u0006States\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\tb\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_fieldAccessorTable;

    public static final class StateUpdateDirectivePayloadProto extends k0 implements StateUpdateDirectivePayloadProtoOrBuilder {
        private static final StateUpdateDirectivePayloadProto DEFAULT_INSTANCE = new StateUpdateDirectivePayloadProto();
        private static final y1<StateUpdateDirectivePayloadProto> PARSER = new a();
        public static final int STATES_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private List<States> states_;

        public static final class States extends k0 implements StatesOrBuilder {
            public static final int NAME_FIELD_NUMBER = 1;
            public static final int VALUE_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private volatile Object name_;
            private volatile Object value_;
            private static final States DEFAULT_INSTANCE = new States();
            private static final y1<States> PARSER = new a();

            class a extends com.google.protobuf.c<States> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public States j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = States.newBuilder();
                    try {
                        builderNewBuilder.m7688mergeFrom(kVar, zVar);
                        return builderNewBuilder.m7667buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m7667buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m7667buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m7667buildPartial());
                    }
                }
            }

            public static States getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m7661toBuilder();
            }

            public static States parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static States parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (States) PARSER.i(byteBuffer);
            }

            public static y1<States> parser() {
                return PARSER;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
            public Builder y(k0.c cVar) {
                return new Builder(cVar);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof States)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                States states = (States) obj;
                return getName().equals(states.getName()) && getValue().equals(states.getValue()) && getUnknownFields().equals(states.getUnknownFields());
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            public y1<States> getParserForType() {
                return PARSER;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iL = !k0.v(this.name_) ? k0.l(1, this.name_) : 0;
                if (!k0.v(this.value_)) {
                    iL += k0.l(2, this.value_);
                }
                int serializedSize = iL + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            public String getValue() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.value_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            public com.google.protobuf.j getValueBytes() {
                Object obj = this.value_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.value_ = jVarQ;
                return jVarQ;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + getValue().hashCode()) * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
                return iHashCode;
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

            protected k0.g r() {
                return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_fieldAccessorTable.d(States.class, Builder.class);
            }

            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if (!k0.v(this.name_)) {
                    k0.J(mVar, 1, this.name_);
                }
                if (!k0.v(this.value_)) {
                    k0.J(mVar, 2, this.value_);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new States();
            }

            public static final class Builder extends k0.b<Builder> implements StatesOrBuilder {
                private Object name_;
                private Object value_;

                public static final com.google.protobuf.q.b getDescriptor() {
                    return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_descriptor;
                }

                public Builder clearName() {
                    this.name_ = States.getDefaultInstance().getName();
                    z();
                    return this;
                }

                public Builder clearValue() {
                    this.value_ = States.getDefaultInstance().getValue();
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                public com.google.protobuf.q.b getDescriptorForType() {
                    return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                public String getName() {
                    Object obj = this.name_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((com.google.protobuf.j) obj).M();
                    this.name_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                public com.google.protobuf.j getNameBytes() {
                    Object obj = this.name_;
                    if (!(obj instanceof String)) {
                        return (com.google.protobuf.j) obj;
                    }
                    com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                    this.name_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                public String getValue() {
                    Object obj = this.value_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((com.google.protobuf.j) obj).M();
                    this.value_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                public com.google.protobuf.j getValueBytes() {
                    Object obj = this.value_;
                    if (!(obj instanceof String)) {
                        return (com.google.protobuf.j) obj;
                    }
                    com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                    this.value_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                protected k0.g r() {
                    return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_fieldAccessorTable.d(States.class, Builder.class);
                }

                public Builder setName(String str) {
                    str.getClass();
                    this.name_ = str;
                    z();
                    return this;
                }

                public Builder setNameBytes(com.google.protobuf.j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.name_ = jVar;
                    z();
                    return this;
                }

                public Builder setValue(String str) {
                    str.getClass();
                    this.value_ = str;
                    z();
                    return this;
                }

                public Builder setValueBytes(com.google.protobuf.j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.value_ = jVar;
                    z();
                    return this;
                }

                private Builder() {
                    this.name_ = StringUtils.EMPTY;
                    this.value_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7663addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public States m7665build() throws v2 {
                    States statesM7667buildPartial = m7667buildPartial();
                    if (statesM7667buildPartial.isInitialized()) {
                        return statesM7667buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(statesM7667buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public States m7667buildPartial() {
                    States states = new States(this);
                    states.name_ = this.name_;
                    states.value_ = this.value_;
                    y();
                    return states;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7673clearField(com.google.protobuf.q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public States mo7657getDefaultInstanceForType() {
                    return States.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7693setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7695setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7697setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7676clearOneof(com.google.protobuf.q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7691mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7671clear() {
                    super.clear();
                    this.name_ = StringUtils.EMPTY;
                    this.value_ = StringUtils.EMPTY;
                    return this;
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.name_ = StringUtils.EMPTY;
                    this.value_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7682clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7686mergeFrom(h1 h1Var) {
                    if (h1Var instanceof States) {
                        return mergeFrom((States) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(States states) {
                    if (states == States.getDefaultInstance()) {
                        return this;
                    }
                    if (!states.getName().isEmpty()) {
                        this.name_ = states.name_;
                        z();
                    }
                    if (!states.getValue().isEmpty()) {
                        this.value_ = states.value_;
                        z();
                    }
                    m7691mergeUnknownFields(states.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7688mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 10) {
                                        this.name_ = kVar.K();
                                    } else if (iL != 18) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        this.value_ = kVar.K();
                                    }
                                }
                                z = true;
                            } catch (n0 e) {
                                throw e.n();
                            }
                        } catch (Throwable th) {
                            z();
                            throw th;
                        }
                    }
                    z();
                    return this;
                }
            }

            private States(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(States states) {
                return DEFAULT_INSTANCE.m7661toBuilder().mergeFrom(states);
            }

            public static States parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (States) PARSER.l(byteBuffer, zVar);
            }

            public static States parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static States parseFrom(com.google.protobuf.j jVar) throws n0 {
                return (States) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProto.StatesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public States mo7657getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7659newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7661toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private States() {
                this.memoizedIsInitialized = (byte) -1;
                this.name_ = StringUtils.EMPTY;
                this.value_ = StringUtils.EMPTY;
            }

            public static States parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                return (States) PARSER.b(jVar, zVar);
            }

            public static States parseFrom(byte[] bArr) throws n0 {
                return (States) PARSER.a(bArr);
            }

            public static States parseFrom(byte[] bArr, z zVar) throws n0 {
                return (States) PARSER.m(bArr, zVar);
            }

            public static States parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static States parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static States parseFrom(com.google.protobuf.k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static States parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface StatesOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo7657getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo7657getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

            /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            String getName();

            com.google.protobuf.j getNameBytes();

            /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

            /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

            /* synthetic */ x2 getUnknownFields();

            String getValue();

            com.google.protobuf.j getValueBytes();

            /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

            /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        class a extends com.google.protobuf.c<StateUpdateDirectivePayloadProto> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public StateUpdateDirectivePayloadProto j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = StateUpdateDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7646mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7625buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7625buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7625buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7625buildPartial());
                }
            }
        }

        public static StateUpdateDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7619toBuilder();
        }

        public static StateUpdateDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (StateUpdateDirectivePayloadProto) PARSER.i(byteBuffer);
        }

        public static y1<StateUpdateDirectivePayloadProto> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StateUpdateDirectivePayloadProto)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProto = (StateUpdateDirectivePayloadProto) obj;
            return getStatesList().equals(stateUpdateDirectivePayloadProto.getStatesList()) && getUnknownFields().equals(stateUpdateDirectivePayloadProto.getUnknownFields());
        }

        public y1<StateUpdateDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (int i2 = 0; i2 < this.states_.size(); i2++) {
                iG += com.google.protobuf.m.G(1, this.states_.get(i2));
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public States getStates(int i) {
            return this.states_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public int getStatesCount() {
            return this.states_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public List<States> getStatesList() {
            return this.states_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public StatesOrBuilder getStatesOrBuilder(int i) {
            return this.states_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public List<? extends StatesOrBuilder> getStatesOrBuilderList() {
            return this.states_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getStatesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getStatesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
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

        protected k0.g r() {
            return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_fieldAccessorTable.d(StateUpdateDirectivePayloadProto.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            for (int i = 0; i < this.states_.size(); i++) {
                mVar.J0(1, this.states_.get(i));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new StateUpdateDirectivePayloadProto();
        }

        public static final class Builder extends k0.b<Builder> implements StateUpdateDirectivePayloadProtoOrBuilder {
            private int bitField0_;
            private g2<States, States.Builder, StatesOrBuilder> statesBuilder_;
            private List<States> states_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.states_ = new ArrayList(this.states_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<States, States.Builder, StatesOrBuilder> E() {
                if (this.statesBuilder_ == null) {
                    this.statesBuilder_ = new g2<>(this.states_, (this.bitField0_ & 1) != 0, p(), w());
                    this.states_ = null;
                }
                return this.statesBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_descriptor;
            }

            public Builder addAllStates(Iterable<? extends States> iterable) {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.states_);
                z();
                return this;
            }

            public Builder addStates(States states) {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                if (g2Var != null) {
                    g2Var.f(states);
                    return this;
                }
                states.getClass();
                C();
                this.states_.add(states);
                z();
                return this;
            }

            public States.Builder addStatesBuilder() {
                return E().d(States.getDefaultInstance());
            }

            public Builder clearStates() {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.states_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public States getStates(int i) {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                return g2Var == null ? this.states_.get(i) : g2Var.o(i);
            }

            public States.Builder getStatesBuilder(int i) {
                return E().l(i);
            }

            public List<States.Builder> getStatesBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public int getStatesCount() {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                return g2Var == null ? this.states_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public List<States> getStatesList() {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.states_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public StatesOrBuilder getStatesOrBuilder(int i) {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                return g2Var == null ? this.states_.get(i) : (StatesOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public List<? extends StatesOrBuilder> getStatesOrBuilderList() {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.states_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaGadgetStateListener.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_fieldAccessorTable.d(StateUpdateDirectivePayloadProto.class, Builder.class);
            }

            public Builder removeStates(int i) {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.states_.remove(i);
                z();
                return this;
            }

            public Builder setStates(int i, States states) {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, states);
                    return this;
                }
                states.getClass();
                C();
                this.states_.set(i, states);
                z();
                return this;
            }

            private Builder() {
                this.states_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7621addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateUpdateDirectivePayloadProto m7623build() throws v2 {
                StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProtoM7625buildPartial = m7625buildPartial();
                if (stateUpdateDirectivePayloadProtoM7625buildPartial.isInitialized()) {
                    return stateUpdateDirectivePayloadProtoM7625buildPartial;
                }
                throw com.google.protobuf.a.a.k(stateUpdateDirectivePayloadProtoM7625buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateUpdateDirectivePayloadProto m7625buildPartial() {
                StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProto = new StateUpdateDirectivePayloadProto(this);
                int i = this.bitField0_;
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                if (g2Var == null) {
                    if ((i & 1) != 0) {
                        this.states_ = Collections.unmodifiableList(this.states_);
                        this.bitField0_ &= -2;
                    }
                    stateUpdateDirectivePayloadProto.states_ = this.states_;
                } else {
                    stateUpdateDirectivePayloadProto.states_ = g2Var.g();
                }
                y();
                return stateUpdateDirectivePayloadProto;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7631clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateUpdateDirectivePayloadProto mo7615getDefaultInstanceForType() {
                return StateUpdateDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7651setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7653setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7655setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public States.Builder addStatesBuilder(int i) {
                return E().c(i, States.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7634clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7649mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.states_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7629clear() {
                super.clear();
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                if (g2Var == null) {
                    this.states_ = Collections.EMPTY_LIST;
                } else {
                    this.states_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder addStates(int i, States states) {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                if (g2Var == null) {
                    states.getClass();
                    C();
                    this.states_.add(i, states);
                    z();
                    return this;
                }
                g2Var.e(i, states);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7640clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7644mergeFrom(h1 h1Var) {
                if (h1Var instanceof StateUpdateDirectivePayloadProto) {
                    return mergeFrom((StateUpdateDirectivePayloadProto) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setStates(int i, States.Builder builder) {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                if (g2Var == null) {
                    C();
                    this.states_.set(i, builder.m7665build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m7665build());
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
                            C();
                            this.states_.addAll(stateUpdateDirectivePayloadProto.states_);
                        }
                        z();
                    }
                } else if (!stateUpdateDirectivePayloadProto.states_.isEmpty()) {
                    if (this.statesBuilder_.u()) {
                        this.statesBuilder_.i();
                        this.statesBuilder_ = null;
                        this.states_ = stateUpdateDirectivePayloadProto.states_;
                        this.bitField0_ &= -2;
                        this.statesBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.statesBuilder_.b(stateUpdateDirectivePayloadProto.states_);
                    }
                }
                m7649mergeUnknownFields(stateUpdateDirectivePayloadProto.getUnknownFields());
                z();
                return this;
            }

            public Builder addStates(States.Builder builder) {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                if (g2Var == null) {
                    C();
                    this.states_.add(builder.m7665build());
                    z();
                    return this;
                }
                g2Var.f(builder.m7665build());
                return this;
            }

            public Builder addStates(int i, States.Builder builder) {
                g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                if (g2Var == null) {
                    C();
                    this.states_.add(i, builder.m7665build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m7665build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7646mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL != 10) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    States statesB = kVar.B(States.parser(), zVar);
                                    g2<States, States.Builder, StatesOrBuilder> g2Var = this.statesBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.states_.add(statesB);
                                    } else {
                                        g2Var.f(statesB);
                                    }
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private StateUpdateDirectivePayloadProto(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(StateUpdateDirectivePayloadProto stateUpdateDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7619toBuilder().mergeFrom(stateUpdateDirectivePayloadProto);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (StateUpdateDirectivePayloadProto) PARSER.l(byteBuffer, zVar);
        }

        public static StateUpdateDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (StateUpdateDirectivePayloadProto) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetStateListener.StateUpdateDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public StateUpdateDirectivePayloadProto mo7615getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7617newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7619toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private StateUpdateDirectivePayloadProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.states_ = Collections.EMPTY_LIST;
        }

        public static StateUpdateDirectivePayloadProto parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (StateUpdateDirectivePayloadProto) PARSER.b(jVar, zVar);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(byte[] bArr) throws n0 {
            return (StateUpdateDirectivePayloadProto) PARSER.a(bArr);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(byte[] bArr, z zVar) throws n0 {
            return (StateUpdateDirectivePayloadProto) PARSER.m(bArr, zVar);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static StateUpdateDirectivePayloadProto parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface StateUpdateDirectivePayloadProtoOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7615getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7615getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        StateUpdateDirectivePayloadProto.States getStates(int i);

        int getStatesCount();

        List<StateUpdateDirectivePayloadProto.States> getStatesList();

        StateUpdateDirectivePayloadProto.StatesOrBuilder getStatesOrBuilder(int i);

        List<? extends StateUpdateDirectivePayloadProto.StatesOrBuilder> getStatesOrBuilderList();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_fieldAccessorTable = new k0.g(bVar, new String[]{"States"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateUpdateDirectivePayloadProto_States_fieldAccessorTable = new k0.g(bVar2, new String[]{"Name", "Value"});
    }

    private AlexaGadgetStateListener() {
    }

    public static com.google.protobuf.q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(z zVar) {
    }

    public static void registerAllExtensions(x xVar) {
        registerAllExtensions((z) xVar);
    }
}
