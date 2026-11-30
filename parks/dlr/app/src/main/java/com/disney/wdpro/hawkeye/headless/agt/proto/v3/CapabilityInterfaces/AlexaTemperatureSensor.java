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
public final class AlexaTemperatureSensor {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u001cAlexaTemperatureSensor.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"Í\u0001\n\u000bTemperature\u0012\r\n\u0005value\u0018\u0001 \u0001(\u0001\u0012e\n\u0005scale\u0018\u0002 \u0001(\u000e2V.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Temperature.Scale\"H\n\u0005Scale\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u000b\n\u0007CELSIUS\u0010\u0001\u0012\u000e\n\nFAHRENHEIT\u0010\u0002\u0012\n\n\u0006KELVIN\u0010\u0003b\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Temperature_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Temperature_fieldAccessorTable;

    public static final class Temperature extends k0 implements TemperatureOrBuilder {
        private static final Temperature DEFAULT_INSTANCE = new Temperature();
        private static final y1<Temperature> PARSER = new a();
        public static final int SCALE_FIELD_NUMBER = 2;
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int scale_;
        private double value_;

        public enum Scale implements m0.c {
            INVALID_ENUM_VALUE(0),
            CELSIUS(1),
            FAHRENHEIT(2),
            KELVIN(3),
            UNRECOGNIZED(-1);

            public static final int CELSIUS_VALUE = 1;
            public static final int FAHRENHEIT_VALUE = 2;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int KELVIN_VALUE = 3;
            private final int value;
            private static final m0.d<Scale> internalValueMap = new a();
            private static final Scale[] VALUES = values();

            class a implements m0.d<Scale> {
                a() {
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Scale findValueByNumber(int i) {
                    return Scale.forNumber(i);
                }
            }

            Scale(int i) {
                this.value = i;
            }

            public static Scale forNumber(int i) {
                if (i == 0) {
                    return INVALID_ENUM_VALUE;
                }
                if (i == 1) {
                    return CELSIUS;
                }
                if (i == 2) {
                    return FAHRENHEIT;
                }
                if (i != 3) {
                    return null;
                }
                return KELVIN;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return (com.google.protobuf.q.e) Temperature.getDescriptor().j().get(0);
            }

            public static m0.d<Scale> internalGetValueMap() {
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
            public static Scale valueOf(int i) {
                return forNumber(i);
            }

            public static Scale valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    if (fVar.f() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        class a extends com.google.protobuf.c<Temperature> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Temperature j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Temperature.newBuilder();
                try {
                    builderNewBuilder.m8444mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8423buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8423buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8423buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8423buildPartial());
                }
            }
        }

        public static Temperature getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaTemperatureSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Temperature_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8417toBuilder();
        }

        public static Temperature parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Temperature parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Temperature) PARSER.i(byteBuffer);
        }

        public static y1<Temperature> parser() {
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
            if (!(obj instanceof Temperature)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Temperature temperature = (Temperature) obj;
            return Double.doubleToLongBits(getValue()) == Double.doubleToLongBits(temperature.getValue()) && this.scale_ == temperature.scale_ && getUnknownFields().equals(temperature.getUnknownFields());
        }

        public y1<Temperature> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
        public Scale getScale() {
            Scale scaleValueOf = Scale.valueOf(this.scale_);
            return scaleValueOf == null ? Scale.UNRECOGNIZED : scaleValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
        public int getScaleValue() {
            return this.scale_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iJ = Double.doubleToRawLongBits(this.value_) != 0 ? com.google.protobuf.m.j(1, this.value_) : 0;
            if (this.scale_ != Scale.INVALID_ENUM_VALUE.getNumber()) {
                iJ += com.google.protobuf.m.l(2, this.scale_);
            }
            int serializedSize = iJ + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
        public double getValue() {
            return this.value_;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + m0.h(Double.doubleToLongBits(getValue()))) * 37) + 2) * 53) + this.scale_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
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
            return AlexaTemperatureSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Temperature_fieldAccessorTable.d(Temperature.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (Double.doubleToRawLongBits(this.value_) != 0) {
                mVar.r0(1, this.value_);
            }
            if (this.scale_ != Scale.INVALID_ENUM_VALUE.getNumber()) {
                mVar.t0(2, this.scale_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Temperature();
        }

        public static final class Builder extends k0.b<Builder> implements TemperatureOrBuilder {
            private int scale_;
            private double value_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaTemperatureSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Temperature_descriptor;
            }

            public Builder clearScale() {
                this.scale_ = 0;
                z();
                return this;
            }

            public Builder clearValue() {
                this.value_ = 0.0d;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaTemperatureSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Temperature_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
            public Scale getScale() {
                Scale scaleValueOf = Scale.valueOf(this.scale_);
                return scaleValueOf == null ? Scale.UNRECOGNIZED : scaleValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
            public int getScaleValue() {
                return this.scale_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
            public double getValue() {
                return this.value_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaTemperatureSensor.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Temperature_fieldAccessorTable.d(Temperature.class, Builder.class);
            }

            public Builder setScale(Scale scale) {
                scale.getClass();
                this.scale_ = scale.getNumber();
                z();
                return this;
            }

            public Builder setScaleValue(int i) {
                this.scale_ = i;
                z();
                return this;
            }

            public Builder setValue(double d) {
                this.value_ = d;
                z();
                return this;
            }

            private Builder() {
                this.scale_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8419addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Temperature m8421build() throws v2 {
                Temperature temperatureM8423buildPartial = m8423buildPartial();
                if (temperatureM8423buildPartial.isInitialized()) {
                    return temperatureM8423buildPartial;
                }
                throw com.google.protobuf.a.a.k(temperatureM8423buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Temperature m8423buildPartial() {
                Temperature temperature = new Temperature(this);
                temperature.value_ = this.value_;
                temperature.scale_ = this.scale_;
                y();
                return temperature;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8429clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Temperature mo8413getDefaultInstanceForType() {
                return Temperature.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8449setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8451setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8453setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8432clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8447mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.scale_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8427clear() {
                super.clear();
                this.value_ = 0.0d;
                this.scale_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8438clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8442mergeFrom(h1 h1Var) {
                if (h1Var instanceof Temperature) {
                    return mergeFrom((Temperature) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Temperature temperature) {
                if (temperature == Temperature.getDefaultInstance()) {
                    return this;
                }
                if (temperature.getValue() != 0.0d) {
                    setValue(temperature.getValue());
                }
                if (temperature.scale_ != 0) {
                    setScaleValue(temperature.getScaleValue());
                }
                m8447mergeUnknownFields(temperature.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8444mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 9) {
                                    this.value_ = kVar.t();
                                } else if (iL != 16) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.scale_ = kVar.u();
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

        private Temperature(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Temperature temperature) {
            return DEFAULT_INSTANCE.m8417toBuilder().mergeFrom(temperature);
        }

        public static Temperature parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Temperature) PARSER.l(byteBuffer, zVar);
        }

        public static Temperature parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Temperature parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Temperature) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaTemperatureSensor.TemperatureOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Temperature mo8413getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8415newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8417toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Temperature() {
            this.memoizedIsInitialized = (byte) -1;
            this.scale_ = 0;
        }

        public static Temperature parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Temperature) PARSER.b(jVar, zVar);
        }

        public static Temperature parseFrom(byte[] bArr) throws n0 {
            return (Temperature) PARSER.a(bArr);
        }

        public static Temperature parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Temperature) PARSER.m(bArr, zVar);
        }

        public static Temperature parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Temperature parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Temperature parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Temperature parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface TemperatureOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8413getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8413getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        Temperature.Scale getScale();

        int getScaleValue();

        /* synthetic */ x2 getUnknownFields();

        double getValue();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Temperature_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Temperature_fieldAccessorTable = new k0.g(bVar, new String[]{"Value", "Scale"});
    }

    private AlexaTemperatureSensor() {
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
