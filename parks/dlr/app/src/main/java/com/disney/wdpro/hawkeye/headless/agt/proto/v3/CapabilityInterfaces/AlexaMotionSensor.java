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

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class AlexaMotionSensor {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u0017AlexaMotionSensor.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"Õ\u0001\n\u000eDetectionState\u0012u\n\u0005value\u0018\u0001 \u0001(\u000e2f.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.DetectionState.DetectionStateEnum\"L\n\u0012DetectionStateEnum\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u0010\n\fNOT_DETECTED\u0010\u0001\u0012\f\n\bDETECTED\u0010\u0002b\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_fieldAccessorTable;

    public static final class DetectionState extends k0 implements DetectionStateOrBuilder {
        private static final DetectionState DEFAULT_INSTANCE = new DetectionState();
        private static final y1<DetectionState> PARSER = new a();
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int value_;

        public enum DetectionStateEnum implements m0.c {
            INVALID_ENUM_VALUE(0),
            NOT_DETECTED(1),
            DETECTED(2),
            UNRECOGNIZED(-1);

            public static final int DETECTED_VALUE = 2;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int NOT_DETECTED_VALUE = 1;
            private final int value;
            private static final m0.d<DetectionStateEnum> internalValueMap = new a();
            private static final DetectionStateEnum[] VALUES = values();

            class a implements m0.d<DetectionStateEnum> {
                a() {
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public DetectionStateEnum findValueByNumber(int i) {
                    return DetectionStateEnum.forNumber(i);
                }
            }

            DetectionStateEnum(int i) {
                this.value = i;
            }

            public static DetectionStateEnum forNumber(int i) {
                if (i == 0) {
                    return INVALID_ENUM_VALUE;
                }
                if (i == 1) {
                    return NOT_DETECTED;
                }
                if (i != 2) {
                    return null;
                }
                return DETECTED;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return (com.google.protobuf.q.e) DetectionState.getDescriptor().j().get(0);
            }

            public static m0.d<DetectionStateEnum> internalGetValueMap() {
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
            public static DetectionStateEnum valueOf(int i) {
                return forNumber(i);
            }

            public static DetectionStateEnum valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    if (fVar.f() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        class a extends com.google.protobuf.c<DetectionState> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public DetectionState j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = DetectionState.newBuilder();
                try {
                    builderNewBuilder.m7982mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7961buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7961buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7961buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7961buildPartial());
                }
            }
        }

        public static DetectionState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaMotionSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7955toBuilder();
        }

        public static DetectionState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static DetectionState parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (DetectionState) PARSER.i(byteBuffer);
        }

        public static y1<DetectionState> parser() {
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
            if (!(obj instanceof DetectionState)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            DetectionState detectionState = (DetectionState) obj;
            return this.value_ == detectionState.value_ && getUnknownFields().equals(detectionState.getUnknownFields());
        }

        public y1<DetectionState> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.value_ != DetectionStateEnum.INVALID_ENUM_VALUE.getNumber() ? com.google.protobuf.m.l(1, this.value_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
        public DetectionStateEnum getValue() {
            DetectionStateEnum detectionStateEnumValueOf = DetectionStateEnum.valueOf(this.value_);
            return detectionStateEnumValueOf == null ? DetectionStateEnum.UNRECOGNIZED : detectionStateEnumValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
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
            return AlexaMotionSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_fieldAccessorTable.d(DetectionState.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.value_ != DetectionStateEnum.INVALID_ENUM_VALUE.getNumber()) {
                mVar.t0(1, this.value_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new DetectionState();
        }

        public static final class Builder extends k0.b<Builder> implements DetectionStateOrBuilder {
            private int value_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaMotionSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_descriptor;
            }

            public Builder clearValue() {
                this.value_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaMotionSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
            public DetectionStateEnum getValue() {
                DetectionStateEnum detectionStateEnumValueOf = DetectionStateEnum.valueOf(this.value_);
                return detectionStateEnumValueOf == null ? DetectionStateEnum.UNRECOGNIZED : detectionStateEnumValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
            public int getValueValue() {
                return this.value_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaMotionSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_fieldAccessorTable.d(DetectionState.class, Builder.class);
            }

            public Builder setValue(DetectionStateEnum detectionStateEnum) {
                detectionStateEnum.getClass();
                this.value_ = detectionStateEnum.getNumber();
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
            public Builder m7957addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectionState m7959build() throws v2 {
                DetectionState detectionStateM7961buildPartial = m7961buildPartial();
                if (detectionStateM7961buildPartial.isInitialized()) {
                    return detectionStateM7961buildPartial;
                }
                throw com.google.protobuf.a.a.k(detectionStateM7961buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectionState m7961buildPartial() {
                DetectionState detectionState = new DetectionState(this);
                detectionState.value_ = this.value_;
                y();
                return detectionState;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7967clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectionState mo7951getDefaultInstanceForType() {
                return DetectionState.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7987setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7989setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7991setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7970clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7985mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.value_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7965clear() {
                super.clear();
                this.value_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7976clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7980mergeFrom(h1 h1Var) {
                if (h1Var instanceof DetectionState) {
                    return mergeFrom((DetectionState) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(DetectionState detectionState) {
                if (detectionState == DetectionState.getDefaultInstance()) {
                    return this;
                }
                if (detectionState.value_ != 0) {
                    setValueValue(detectionState.getValueValue());
                }
                m7985mergeUnknownFields(detectionState.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7982mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

        private DetectionState(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(DetectionState detectionState) {
            return DEFAULT_INSTANCE.m7955toBuilder().mergeFrom(detectionState);
        }

        public static DetectionState parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (DetectionState) PARSER.l(byteBuffer, zVar);
        }

        public static DetectionState parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static DetectionState parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (DetectionState) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaMotionSensor.DetectionStateOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DetectionState mo7951getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7953newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7955toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private DetectionState() {
            this.memoizedIsInitialized = (byte) -1;
            this.value_ = 0;
        }

        public static DetectionState parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (DetectionState) PARSER.b(jVar, zVar);
        }

        public static DetectionState parseFrom(byte[] bArr) throws n0 {
            return (DetectionState) PARSER.a(bArr);
        }

        public static DetectionState parseFrom(byte[] bArr, z zVar) throws n0 {
            return (DetectionState) PARSER.m(bArr, zVar);
        }

        public static DetectionState parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static DetectionState parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static DetectionState parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static DetectionState parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DetectionStateOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7951getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7951getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        DetectionState.DetectionStateEnum getValue();

        int getValueValue();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DetectionState_fieldAccessorTable = new k0.g(bVar, new String[]{"Value"});
    }

    private AlexaMotionSensor() {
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
