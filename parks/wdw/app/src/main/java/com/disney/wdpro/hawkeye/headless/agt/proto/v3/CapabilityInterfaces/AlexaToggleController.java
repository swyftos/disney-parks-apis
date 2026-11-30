package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.h1;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.m0;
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
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public final class AlexaToggleController {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u001bAlexaToggleController.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"º\u0001\n\u000bToggleState\u0012o\n\u0005value\u0018\u0001 \u0001(\u000e2`.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ToggleState.ToggleStateEnum\":\n\u000fToggleStateEnum\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u0007\n\u0003OFF\u0010\u0001\u0012\u0006\n\u0002ON\u0010\u0002\"\u000e\n\fTurnOnToggle\"\u000f\n\rTurnOffToggleb\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ToggleState_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ToggleState_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOffToggle_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOffToggle_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOnToggle_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOnToggle_fieldAccessorTable;

    public static final class ToggleState extends k0 implements ToggleStateOrBuilder {
        private static final ToggleState DEFAULT_INSTANCE = new ToggleState();
        private static final y1<ToggleState> PARSER = new a();
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int value_;

        public enum ToggleStateEnum implements m0.c {
            INVALID_ENUM_VALUE(0),
            OFF(1),
            ON(2),
            UNRECOGNIZED(-1);

            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int OFF_VALUE = 1;
            public static final int ON_VALUE = 2;
            private final int value;
            private static final m0.d<ToggleStateEnum> internalValueMap = new a();
            private static final ToggleStateEnum[] VALUES = values();

            class a implements m0.d<ToggleStateEnum> {
                a() {
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public ToggleStateEnum findValueByNumber(int i) {
                    return ToggleStateEnum.forNumber(i);
                }
            }

            ToggleStateEnum(int i) {
                this.value = i;
            }

            public static ToggleStateEnum forNumber(int i) {
                if (i == 0) {
                    return INVALID_ENUM_VALUE;
                }
                if (i == 1) {
                    return OFF;
                }
                if (i != 2) {
                    return null;
                }
                return ON;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return (com.google.protobuf.q.e) ToggleState.getDescriptor().j().get(0);
            }

            public static m0.d<ToggleStateEnum> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                if (this != UNRECOGNIZED) {
                    return (com.google.protobuf.q.f) getDescriptor().j().get(ordinal());
                }
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }

            @Deprecated
            public static ToggleStateEnum valueOf(int i) {
                return forNumber(i);
            }

            public static ToggleStateEnum valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    if (fVar.f() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        class a extends com.google.protobuf.c<ToggleState> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ToggleState j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ToggleState.newBuilder();
                try {
                    builderNewBuilder.m9003mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8982buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8982buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8982buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8982buildPartial());
                }
            }
        }

        public static ToggleState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ToggleState_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8976toBuilder();
        }

        public static ToggleState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static ToggleState parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ToggleState) PARSER.i(byteBuffer);
        }

        public static y1<ToggleState> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ToggleState)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ToggleState toggleState = (ToggleState) obj;
            return this.value_ == toggleState.value_ && getUnknownFields().equals(toggleState.getUnknownFields());
        }

        public y1<ToggleState> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.value_ != ToggleStateEnum.INVALID_ENUM_VALUE.getNumber() ? com.google.protobuf.m.l(1, this.value_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.ToggleStateOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.ToggleStateOrBuilder
        public ToggleStateEnum getValue() {
            ToggleStateEnum toggleStateEnumValueOf = ToggleStateEnum.valueOf(this.value_);
            return toggleStateEnumValueOf == null ? ToggleStateEnum.UNRECOGNIZED : toggleStateEnumValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.ToggleStateOrBuilder
        public int getValueValue() {
            return this.value_;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.value_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.ToggleStateOrBuilder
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
            return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ToggleState_fieldAccessorTable.d(ToggleState.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.value_ != ToggleStateEnum.INVALID_ENUM_VALUE.getNumber()) {
                mVar.t0(1, this.value_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new ToggleState();
        }

        public static final class Builder extends k0.b<Builder> implements ToggleStateOrBuilder {
            private int value_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ToggleState_descriptor;
            }

            public Builder clearValue() {
                this.value_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.ToggleStateOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ToggleState_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.ToggleStateOrBuilder
            public ToggleStateEnum getValue() {
                ToggleStateEnum toggleStateEnumValueOf = ToggleStateEnum.valueOf(this.value_);
                return toggleStateEnumValueOf == null ? ToggleStateEnum.UNRECOGNIZED : toggleStateEnumValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.ToggleStateOrBuilder
            public int getValueValue() {
                return this.value_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.ToggleStateOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ToggleState_fieldAccessorTable.d(ToggleState.class, Builder.class);
            }

            public Builder setValue(ToggleStateEnum toggleStateEnum) {
                toggleStateEnum.getClass();
                this.value_ = toggleStateEnum.getNumber();
                z();
                return this;
            }

            public Builder setValueValue(int i) {
                this.value_ = i;
                z();
                return this;
            }

            private Builder() {
                this.value_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8978addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ToggleState m8980build() throws v2 {
                ToggleState toggleStateM8982buildPartial = m8982buildPartial();
                if (toggleStateM8982buildPartial.isInitialized()) {
                    return toggleStateM8982buildPartial;
                }
                throw com.google.protobuf.a.a.k(toggleStateM8982buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ToggleState m8982buildPartial() {
                ToggleState toggleState = new ToggleState(this);
                toggleState.value_ = this.value_;
                y();
                return toggleState;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8988clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.ToggleStateOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ToggleState mo8972getDefaultInstanceForType() {
                return ToggleState.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9008setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9010setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9012setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8991clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9006mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.value_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8986clear() {
                super.clear();
                this.value_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8997clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9001mergeFrom(h1 h1Var) {
                if (h1Var instanceof ToggleState) {
                    return mergeFrom((ToggleState) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ToggleState toggleState) {
                if (toggleState == ToggleState.getDefaultInstance()) {
                    return this;
                }
                if (toggleState.value_ != 0) {
                    setValueValue(toggleState.getValueValue());
                }
                m9006mergeUnknownFields(toggleState.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9003mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL != 8) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.value_ = kVar.u();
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

        private ToggleState(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ToggleState toggleState) {
            return DEFAULT_INSTANCE.m8976toBuilder().mergeFrom(toggleState);
        }

        public static ToggleState parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ToggleState) PARSER.l(byteBuffer, zVar);
        }

        public static ToggleState parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static ToggleState parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ToggleState) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.ToggleStateOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ToggleState mo8972getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8974newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8976toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ToggleState() {
            this.memoizedIsInitialized = (byte) -1;
            this.value_ = 0;
        }

        public static ToggleState parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ToggleState) PARSER.b(jVar, zVar);
        }

        public static ToggleState parseFrom(byte[] bArr) throws n0 {
            return (ToggleState) PARSER.a(bArr);
        }

        public static ToggleState parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ToggleState) PARSER.m(bArr, zVar);
        }

        public static ToggleState parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static ToggleState parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static ToggleState parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static ToggleState parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface ToggleStateOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8972getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8972getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        ToggleState.ToggleStateEnum getValue();

        int getValueValue();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class TurnOffToggle extends k0 implements TurnOffToggleOrBuilder {
        private static final TurnOffToggle DEFAULT_INSTANCE = new TurnOffToggle();
        private static final y1<TurnOffToggle> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<TurnOffToggle> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public TurnOffToggle j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = TurnOffToggle.newBuilder();
                try {
                    builderNewBuilder.m9045mergeFrom(kVar, zVar);
                    return builderNewBuilder.m9024buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m9024buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m9024buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m9024buildPartial());
                }
            }
        }

        public static TurnOffToggle getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOffToggle_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9018toBuilder();
        }

        public static TurnOffToggle parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static TurnOffToggle parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (TurnOffToggle) PARSER.i(byteBuffer);
        }

        public static y1<TurnOffToggle> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof TurnOffToggle) {
                return getUnknownFields().equals(((TurnOffToggle) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<TurnOffToggle> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int serializedSize = getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOffToggleOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((779 + getDescriptor().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOffToggleOrBuilder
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
            return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOffToggle_fieldAccessorTable.d(TurnOffToggle.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new TurnOffToggle();
        }

        public static final class Builder extends k0.b<Builder> implements TurnOffToggleOrBuilder {
            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOffToggle_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOffToggleOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOffToggle_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOffToggleOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOffToggle_fieldAccessorTable.d(TurnOffToggle.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9020addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TurnOffToggle m9022build() throws v2 {
                TurnOffToggle turnOffToggleM9024buildPartial = m9024buildPartial();
                if (turnOffToggleM9024buildPartial.isInitialized()) {
                    return turnOffToggleM9024buildPartial;
                }
                throw com.google.protobuf.a.a.k(turnOffToggleM9024buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TurnOffToggle m9024buildPartial() {
                TurnOffToggle turnOffToggle = new TurnOffToggle(this);
                y();
                return turnOffToggle;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9030clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOffToggleOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TurnOffToggle mo9014getDefaultInstanceForType() {
                return TurnOffToggle.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9050setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9052setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9054setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9033clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9048mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9028clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9039clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9043mergeFrom(h1 h1Var) {
                if (h1Var instanceof TurnOffToggle) {
                    return mergeFrom((TurnOffToggle) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(TurnOffToggle turnOffToggle) {
                if (turnOffToggle == TurnOffToggle.getDefaultInstance()) {
                    return this;
                }
                m9048mergeUnknownFields(turnOffToggle.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9045mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL == 0 || !super.A(kVar, zVar, iL)) {
                                z = true;
                            }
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

        private TurnOffToggle(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(TurnOffToggle turnOffToggle) {
            return DEFAULT_INSTANCE.m9018toBuilder().mergeFrom(turnOffToggle);
        }

        public static TurnOffToggle parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (TurnOffToggle) PARSER.l(byteBuffer, zVar);
        }

        public static TurnOffToggle parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static TurnOffToggle parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (TurnOffToggle) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOffToggleOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public TurnOffToggle mo9014getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9016newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9018toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private TurnOffToggle() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static TurnOffToggle parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (TurnOffToggle) PARSER.b(jVar, zVar);
        }

        public static TurnOffToggle parseFrom(byte[] bArr) throws n0 {
            return (TurnOffToggle) PARSER.a(bArr);
        }

        public static TurnOffToggle parseFrom(byte[] bArr, z zVar) throws n0 {
            return (TurnOffToggle) PARSER.m(bArr, zVar);
        }

        public static TurnOffToggle parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static TurnOffToggle parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static TurnOffToggle parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static TurnOffToggle parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface TurnOffToggleOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo9014getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo9014getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class TurnOnToggle extends k0 implements TurnOnToggleOrBuilder {
        private static final TurnOnToggle DEFAULT_INSTANCE = new TurnOnToggle();
        private static final y1<TurnOnToggle> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<TurnOnToggle> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public TurnOnToggle j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = TurnOnToggle.newBuilder();
                try {
                    builderNewBuilder.m9087mergeFrom(kVar, zVar);
                    return builderNewBuilder.m9066buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m9066buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m9066buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m9066buildPartial());
                }
            }
        }

        public static TurnOnToggle getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOnToggle_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9060toBuilder();
        }

        public static TurnOnToggle parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static TurnOnToggle parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (TurnOnToggle) PARSER.i(byteBuffer);
        }

        public static y1<TurnOnToggle> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof TurnOnToggle) {
                return getUnknownFields().equals(((TurnOnToggle) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<TurnOnToggle> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int serializedSize = getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOnToggleOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((779 + getDescriptor().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOnToggleOrBuilder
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
            return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOnToggle_fieldAccessorTable.d(TurnOnToggle.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new TurnOnToggle();
        }

        public static final class Builder extends k0.b<Builder> implements TurnOnToggleOrBuilder {
            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOnToggle_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOnToggleOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOnToggle_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOnToggleOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaToggleController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOnToggle_fieldAccessorTable.d(TurnOnToggle.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9062addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TurnOnToggle m9064build() throws v2 {
                TurnOnToggle turnOnToggleM9066buildPartial = m9066buildPartial();
                if (turnOnToggleM9066buildPartial.isInitialized()) {
                    return turnOnToggleM9066buildPartial;
                }
                throw com.google.protobuf.a.a.k(turnOnToggleM9066buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TurnOnToggle m9066buildPartial() {
                TurnOnToggle turnOnToggle = new TurnOnToggle(this);
                y();
                return turnOnToggle;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9072clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOnToggleOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TurnOnToggle mo9056getDefaultInstanceForType() {
                return TurnOnToggle.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9092setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9094setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9096setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9075clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9090mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9070clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9081clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9085mergeFrom(h1 h1Var) {
                if (h1Var instanceof TurnOnToggle) {
                    return mergeFrom((TurnOnToggle) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(TurnOnToggle turnOnToggle) {
                if (turnOnToggle == TurnOnToggle.getDefaultInstance()) {
                    return this;
                }
                m9090mergeUnknownFields(turnOnToggle.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9087mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL == 0 || !super.A(kVar, zVar, iL)) {
                                z = true;
                            }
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

        private TurnOnToggle(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(TurnOnToggle turnOnToggle) {
            return DEFAULT_INSTANCE.m9060toBuilder().mergeFrom(turnOnToggle);
        }

        public static TurnOnToggle parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (TurnOnToggle) PARSER.l(byteBuffer, zVar);
        }

        public static TurnOnToggle parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static TurnOnToggle parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (TurnOnToggle) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaToggleController.TurnOnToggleOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public TurnOnToggle mo9056getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9058newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9060toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private TurnOnToggle() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static TurnOnToggle parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (TurnOnToggle) PARSER.b(jVar, zVar);
        }

        public static TurnOnToggle parseFrom(byte[] bArr) throws n0 {
            return (TurnOnToggle) PARSER.a(bArr);
        }

        public static TurnOnToggle parseFrom(byte[] bArr, z zVar) throws n0 {
            return (TurnOnToggle) PARSER.m(bArr, zVar);
        }

        public static TurnOnToggle parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static TurnOnToggle parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static TurnOnToggle parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static TurnOnToggle parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface TurnOnToggleOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo9056getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo9056getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ToggleState_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ToggleState_fieldAccessorTable = new k0.g(bVar, new String[]{"Value"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOnToggle_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOnToggle_fieldAccessorTable = new k0.g(bVar2, new String[0]);
        com.google.protobuf.q.b bVar3 = (com.google.protobuf.q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOffToggle_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TurnOffToggle_fieldAccessorTable = new k0.g(bVar3, new String[0]);
    }

    private AlexaToggleController() {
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
