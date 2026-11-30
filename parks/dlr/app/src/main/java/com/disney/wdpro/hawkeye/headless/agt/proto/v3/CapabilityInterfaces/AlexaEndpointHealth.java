package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.h1;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.l2;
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

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class AlexaEndpointHealth {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u0019AlexaEndpointHealth.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"ã\u0002\n\fConnectivity\u0012r\n\u0005value\u0018\u0001 \u0001(\u000b2c.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Connectivity.ConnectivityValue\u001aÞ\u0001\n\u0011ConnectivityValue\u0012\u0083\u0001\n\u0005value\u0018\u0001 \u0001(\u000e2t.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Connectivity.ConnectivityValue.ConnectivityEnum\"C\n\u0010ConnectivityEnum\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u000f\n\u000bUNREACHABLE\u0010\u0001\u0012\u0006\n\u0002OK\u0010\u0002b\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_fieldAccessorTable;

    public static final class Connectivity extends k0 implements ConnectivityOrBuilder {
        private static final Connectivity DEFAULT_INSTANCE = new Connectivity();
        private static final y1<Connectivity> PARSER = new a();
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private ConnectivityValue value_;

        public static final class ConnectivityValue extends k0 implements ConnectivityValueOrBuilder {
            private static final ConnectivityValue DEFAULT_INSTANCE = new ConnectivityValue();
            private static final y1<ConnectivityValue> PARSER = new a();
            public static final int VALUE_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private int value_;

            public enum ConnectivityEnum implements m0.c {
                INVALID_ENUM_VALUE(0),
                UNREACHABLE(1),
                OK(2),
                UNRECOGNIZED(-1);

                public static final int INVALID_ENUM_VALUE_VALUE = 0;
                public static final int OK_VALUE = 2;
                public static final int UNREACHABLE_VALUE = 1;
                private final int value;
                private static final m0.d<ConnectivityEnum> internalValueMap = new a();
                private static final ConnectivityEnum[] VALUES = values();

                class a implements m0.d<ConnectivityEnum> {
                    a() {
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public ConnectivityEnum findValueByNumber(int i) {
                        return ConnectivityEnum.forNumber(i);
                    }
                }

                ConnectivityEnum(int i) {
                    this.value = i;
                }

                public static ConnectivityEnum forNumber(int i) {
                    if (i == 0) {
                        return INVALID_ENUM_VALUE;
                    }
                    if (i == 1) {
                        return UNREACHABLE;
                    }
                    if (i != 2) {
                        return null;
                    }
                    return OK;
                }

                public static final com.google.protobuf.q.e getDescriptor() {
                    return (com.google.protobuf.q.e) ConnectivityValue.getDescriptor().j().get(0);
                }

                public static m0.d<ConnectivityEnum> internalGetValueMap() {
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
                public static ConnectivityEnum valueOf(int i) {
                    return forNumber(i);
                }

                public static ConnectivityEnum valueOf(com.google.protobuf.q.f fVar) {
                    if (fVar.g() == getDescriptor()) {
                        if (fVar.f() == -1) {
                            return UNRECOGNIZED;
                        }
                        return VALUES[fVar.f()];
                    }
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
            }

            class a extends com.google.protobuf.c<ConnectivityValue> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public ConnectivityValue j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = ConnectivityValue.newBuilder();
                    try {
                        builderNewBuilder.m7183mergeFrom(kVar, zVar);
                        return builderNewBuilder.m7162buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m7162buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m7162buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m7162buildPartial());
                    }
                }
            }

            public static ConnectivityValue getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m7156toBuilder();
            }

            public static ConnectivityValue parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static ConnectivityValue parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (ConnectivityValue) PARSER.i(byteBuffer);
            }

            public static y1<ConnectivityValue> parser() {
                return PARSER;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
            public Builder y(k0.c cVar) {
                return new Builder(cVar);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ConnectivityValue)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                ConnectivityValue connectivityValue = (ConnectivityValue) obj;
                return this.value_ == connectivityValue.value_ && getUnknownFields().equals(connectivityValue.getUnknownFields());
            }

            public y1<ConnectivityValue> getParserForType() {
                return PARSER;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iL = (this.value_ != ConnectivityEnum.INVALID_ENUM_VALUE.getNumber() ? com.google.protobuf.m.l(1, this.value_) : 0) + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = iL;
                return iL;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
            public ConnectivityEnum getValue() {
                ConnectivityEnum connectivityEnumValueOf = ConnectivityEnum.valueOf(this.value_);
                return connectivityEnumValueOf == null ? ConnectivityEnum.UNRECOGNIZED : connectivityEnumValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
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
                return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_fieldAccessorTable.d(ConnectivityValue.class, Builder.class);
            }

            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if (this.value_ != ConnectivityEnum.INVALID_ENUM_VALUE.getNumber()) {
                    mVar.t0(1, this.value_);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new ConnectivityValue();
            }

            public static final class Builder extends k0.b<Builder> implements ConnectivityValueOrBuilder {
                private int value_;

                public static final com.google.protobuf.q.b getDescriptor() {
                    return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_descriptor;
                }

                public Builder clearValue() {
                    this.value_ = 0;
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
                public com.google.protobuf.q.b getDescriptorForType() {
                    return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
                public ConnectivityEnum getValue() {
                    ConnectivityEnum connectivityEnumValueOf = ConnectivityEnum.valueOf(this.value_);
                    return connectivityEnumValueOf == null ? ConnectivityEnum.UNRECOGNIZED : connectivityEnumValueOf;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
                public int getValueValue() {
                    return this.value_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                protected k0.g r() {
                    return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_fieldAccessorTable.d(ConnectivityValue.class, Builder.class);
                }

                public Builder setValue(ConnectivityEnum connectivityEnum) {
                    connectivityEnum.getClass();
                    this.value_ = connectivityEnum.getNumber();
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
                public Builder m7158addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public ConnectivityValue m7160build() throws v2 {
                    ConnectivityValue connectivityValueM7162buildPartial = m7162buildPartial();
                    if (connectivityValueM7162buildPartial.isInitialized()) {
                        return connectivityValueM7162buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(connectivityValueM7162buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public ConnectivityValue m7162buildPartial() {
                    ConnectivityValue connectivityValue = new ConnectivityValue(this);
                    connectivityValue.value_ = this.value_;
                    y();
                    return connectivityValue;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7168clearField(com.google.protobuf.q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public ConnectivityValue mo7152getDefaultInstanceForType() {
                    return ConnectivityValue.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7188setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7190setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7192setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7171clearOneof(com.google.protobuf.q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7186mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.value_ = 0;
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7166clear() {
                    super.clear();
                    this.value_ = 0;
                    return this;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7177clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7181mergeFrom(h1 h1Var) {
                    if (h1Var instanceof ConnectivityValue) {
                        return mergeFrom((ConnectivityValue) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(ConnectivityValue connectivityValue) {
                    if (connectivityValue == ConnectivityValue.getDefaultInstance()) {
                        return this;
                    }
                    if (connectivityValue.value_ != 0) {
                        setValueValue(connectivityValue.getValueValue());
                    }
                    m7186mergeUnknownFields(connectivityValue.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7183mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

            private ConnectivityValue(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(ConnectivityValue connectivityValue) {
                return DEFAULT_INSTANCE.m7156toBuilder().mergeFrom(connectivityValue);
            }

            public static ConnectivityValue parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (ConnectivityValue) PARSER.l(byteBuffer, zVar);
            }

            public static ConnectivityValue parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static ConnectivityValue parseFrom(com.google.protobuf.j jVar) throws n0 {
                return (ConnectivityValue) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.Connectivity.ConnectivityValueOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public ConnectivityValue mo7152getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7154newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7156toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private ConnectivityValue() {
                this.memoizedIsInitialized = (byte) -1;
                this.value_ = 0;
            }

            public static ConnectivityValue parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                return (ConnectivityValue) PARSER.b(jVar, zVar);
            }

            public static ConnectivityValue parseFrom(byte[] bArr) throws n0 {
                return (ConnectivityValue) PARSER.a(bArr);
            }

            public static ConnectivityValue parseFrom(byte[] bArr, z zVar) throws n0 {
                return (ConnectivityValue) PARSER.m(bArr, zVar);
            }

            public static ConnectivityValue parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static ConnectivityValue parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static ConnectivityValue parseFrom(com.google.protobuf.k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static ConnectivityValue parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface ConnectivityValueOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo7152getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo7152getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

            /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

            /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

            /* synthetic */ x2 getUnknownFields();

            ConnectivityValue.ConnectivityEnum getValue();

            int getValueValue();

            /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

            /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        class a extends com.google.protobuf.c<Connectivity> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Connectivity j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Connectivity.newBuilder();
                try {
                    builderNewBuilder.m7141mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7120buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7120buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7120buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7120buildPartial());
                }
            }
        }

        public static Connectivity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7114toBuilder();
        }

        public static Connectivity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Connectivity parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Connectivity) PARSER.i(byteBuffer);
        }

        public static y1<Connectivity> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Connectivity)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Connectivity connectivity = (Connectivity) obj;
            if (hasValue() != connectivity.hasValue()) {
                return false;
            }
            return (!hasValue() || getValue().equals(connectivity.getValue())) && getUnknownFields().equals(connectivity.getUnknownFields());
        }

        public y1<Connectivity> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.value_ != null ? com.google.protobuf.m.G(1, getValue()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
        public ConnectivityValue getValue() {
            ConnectivityValue connectivityValue = this.value_;
            return connectivityValue == null ? ConnectivityValue.getDefaultInstance() : connectivityValue;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
        public ConnectivityValueOrBuilder getValueOrBuilder() {
            return getValue();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
        public boolean hasValue() {
            return this.value_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasValue()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getValue().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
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
            return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_fieldAccessorTable.d(Connectivity.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.value_ != null) {
                mVar.J0(1, getValue());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Connectivity();
        }

        public static final class Builder extends k0.b<Builder> implements ConnectivityOrBuilder {
            private l2<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> valueBuilder_;
            private ConnectivityValue value_;

            private l2<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> C() {
                if (this.valueBuilder_ == null) {
                    this.valueBuilder_ = new l2<>(getValue(), p(), w());
                    this.value_ = null;
                }
                return this.valueBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_descriptor;
            }

            public Builder clearValue() {
                if (this.valueBuilder_ == null) {
                    this.value_ = null;
                    z();
                    return this;
                }
                this.value_ = null;
                this.valueBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            public ConnectivityValue getValue() {
                l2<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                ConnectivityValue connectivityValue = this.value_;
                return connectivityValue == null ? ConnectivityValue.getDefaultInstance() : connectivityValue;
            }

            public ConnectivityValue.Builder getValueBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            public ConnectivityValueOrBuilder getValueOrBuilder() {
                l2<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var != null) {
                    return (ConnectivityValueOrBuilder) l2Var.g();
                }
                ConnectivityValue connectivityValue = this.value_;
                return connectivityValue == null ? ConnectivityValue.getDefaultInstance() : connectivityValue;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            public boolean hasValue() {
                return (this.valueBuilder_ == null && this.value_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeValue(ConnectivityValue connectivityValue) {
                l2<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var != null) {
                    l2Var.h(connectivityValue);
                    return this;
                }
                ConnectivityValue connectivityValue2 = this.value_;
                if (connectivityValue2 != null) {
                    this.value_ = ConnectivityValue.newBuilder(connectivityValue2).mergeFrom(connectivityValue).m7162buildPartial();
                } else {
                    this.value_ = connectivityValue;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return AlexaEndpointHealth.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_fieldAccessorTable.d(Connectivity.class, Builder.class);
            }

            public Builder setValue(ConnectivityValue connectivityValue) {
                l2<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var != null) {
                    l2Var.j(connectivityValue);
                    return this;
                }
                connectivityValue.getClass();
                this.value_ = connectivityValue;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7116addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Connectivity m7118build() throws v2 {
                Connectivity connectivityM7120buildPartial = m7120buildPartial();
                if (connectivityM7120buildPartial.isInitialized()) {
                    return connectivityM7120buildPartial;
                }
                throw com.google.protobuf.a.a.k(connectivityM7120buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Connectivity m7120buildPartial() {
                Connectivity connectivity = new Connectivity(this);
                l2<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var == null) {
                    connectivity.value_ = this.value_;
                } else {
                    connectivity.value_ = l2Var.b();
                }
                y();
                return connectivity;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7126clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Connectivity mo7110getDefaultInstanceForType() {
                return Connectivity.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7146setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7148setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7150setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7129clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7144mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7124clear() {
                super.clear();
                if (this.valueBuilder_ == null) {
                    this.value_ = null;
                    return this;
                }
                this.value_ = null;
                this.valueBuilder_ = null;
                return this;
            }

            public Builder setValue(ConnectivityValue.Builder builder) {
                l2<ConnectivityValue, ConnectivityValue.Builder, ConnectivityValueOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var == null) {
                    this.value_ = builder.m7160build();
                    z();
                    return this;
                }
                l2Var.j(builder.m7160build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7135clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7139mergeFrom(h1 h1Var) {
                if (h1Var instanceof Connectivity) {
                    return mergeFrom((Connectivity) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Connectivity connectivity) {
                if (connectivity == Connectivity.getDefaultInstance()) {
                    return this;
                }
                if (connectivity.hasValue()) {
                    mergeValue(connectivity.getValue());
                }
                m7144mergeUnknownFields(connectivity.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7141mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    kVar.C(C().e(), zVar);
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

        private Connectivity(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Connectivity connectivity) {
            return DEFAULT_INSTANCE.m7114toBuilder().mergeFrom(connectivity);
        }

        public static Connectivity parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Connectivity) PARSER.l(byteBuffer, zVar);
        }

        public static Connectivity parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Connectivity parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Connectivity) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaEndpointHealth.ConnectivityOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Connectivity mo7110getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7112newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7114toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Connectivity() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Connectivity parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Connectivity) PARSER.b(jVar, zVar);
        }

        public static Connectivity parseFrom(byte[] bArr) throws n0 {
            return (Connectivity) PARSER.a(bArr);
        }

        public static Connectivity parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Connectivity) PARSER.m(bArr, zVar);
        }

        public static Connectivity parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Connectivity parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Connectivity parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Connectivity parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ConnectivityOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7110getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7110getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        Connectivity.ConnectivityValue getValue();

        Connectivity.ConnectivityValueOrBuilder getValueOrBuilder();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        boolean hasValue();

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_fieldAccessorTable = new k0.g(bVar, new String[]{"Value"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connectivity_ConnectivityValue_fieldAccessorTable = new k0.g(bVar2, new String[]{"Value"});
    }

    private AlexaEndpointHealth() {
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
