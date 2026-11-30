package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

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
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class AlexaColorTemperatureController {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n%AlexaColorTemperatureController.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"<\n\u0018ColorTemperatureInKelvin\u0012 \n\u0018colorTemperatureInKelvin\u0018\u0001 \u0001(\r\"\u001a\n\u0018DecreaseColorTemperature\"\u001a\n\u0018IncreaseColorTemperature\"7\n\u0013SetColorTemperature\u0012 \n\u0018colorTemperatureInKelvin\u0018\u0001 \u0001(\rb\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ColorTemperatureInKelvin_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ColorTemperatureInKelvin_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DecreaseColorTemperature_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DecreaseColorTemperature_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_IncreaseColorTemperature_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_IncreaseColorTemperature_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColorTemperature_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColorTemperature_fieldAccessorTable;

    public static final class ColorTemperatureInKelvin extends k0 implements ColorTemperatureInKelvinOrBuilder {
        public static final int COLORTEMPERATUREINKELVIN_FIELD_NUMBER = 1;
        private static final ColorTemperatureInKelvin DEFAULT_INSTANCE = new ColorTemperatureInKelvin();
        private static final y1<ColorTemperatureInKelvin> PARSER = new a();
        private static final long serialVersionUID = 0;
        private int colorTemperatureInKelvin_;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<ColorTemperatureInKelvin> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ColorTemperatureInKelvin j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ColorTemperatureInKelvin.newBuilder();
                try {
                    builderNewBuilder.m6469mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6448buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6448buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6448buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6448buildPartial());
                }
            }
        }

        public static ColorTemperatureInKelvin getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ColorTemperatureInKelvin_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6442toBuilder();
        }

        public static ColorTemperatureInKelvin parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ColorTemperatureInKelvin parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ColorTemperatureInKelvin) PARSER.i(byteBuffer);
        }

        public static y1<ColorTemperatureInKelvin> parser() {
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
            if (!(obj instanceof ColorTemperatureInKelvin)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ColorTemperatureInKelvin colorTemperatureInKelvin = (ColorTemperatureInKelvin) obj;
            return getColorTemperatureInKelvin() == colorTemperatureInKelvin.getColorTemperatureInKelvin() && getUnknownFields().equals(colorTemperatureInKelvin.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.ColorTemperatureInKelvinOrBuilder
        public int getColorTemperatureInKelvin() {
            return this.colorTemperatureInKelvin_;
        }

        public y1<ColorTemperatureInKelvin> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.colorTemperatureInKelvin_;
            int iX = (i2 != 0 ? com.google.protobuf.m.X(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iX;
            return iX;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.ColorTemperatureInKelvinOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getColorTemperatureInKelvin()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.ColorTemperatureInKelvinOrBuilder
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
            return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ColorTemperatureInKelvin_fieldAccessorTable.d(ColorTemperatureInKelvin.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            int i = this.colorTemperatureInKelvin_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new ColorTemperatureInKelvin();
        }

        public static final class Builder extends k0.b<Builder> implements ColorTemperatureInKelvinOrBuilder {
            private int colorTemperatureInKelvin_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ColorTemperatureInKelvin_descriptor;
            }

            public Builder clearColorTemperatureInKelvin() {
                this.colorTemperatureInKelvin_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.ColorTemperatureInKelvinOrBuilder
            public int getColorTemperatureInKelvin() {
                return this.colorTemperatureInKelvin_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.ColorTemperatureInKelvinOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ColorTemperatureInKelvin_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.ColorTemperatureInKelvinOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ColorTemperatureInKelvin_fieldAccessorTable.d(ColorTemperatureInKelvin.class, Builder.class);
            }

            public Builder setColorTemperatureInKelvin(int i) {
                this.colorTemperatureInKelvin_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6444addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ColorTemperatureInKelvin m6446build() throws v2 {
                ColorTemperatureInKelvin colorTemperatureInKelvinM6448buildPartial = m6448buildPartial();
                if (colorTemperatureInKelvinM6448buildPartial.isInitialized()) {
                    return colorTemperatureInKelvinM6448buildPartial;
                }
                throw com.google.protobuf.a.a.k(colorTemperatureInKelvinM6448buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ColorTemperatureInKelvin m6448buildPartial() {
                ColorTemperatureInKelvin colorTemperatureInKelvin = new ColorTemperatureInKelvin(this);
                colorTemperatureInKelvin.colorTemperatureInKelvin_ = this.colorTemperatureInKelvin_;
                y();
                return colorTemperatureInKelvin;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6454clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.ColorTemperatureInKelvinOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ColorTemperatureInKelvin mo6438getDefaultInstanceForType() {
                return ColorTemperatureInKelvin.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6474setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6476setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6478setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6457clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6472mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6452clear() {
                super.clear();
                this.colorTemperatureInKelvin_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6463clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6467mergeFrom(h1 h1Var) {
                if (h1Var instanceof ColorTemperatureInKelvin) {
                    return mergeFrom((ColorTemperatureInKelvin) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ColorTemperatureInKelvin colorTemperatureInKelvin) {
                if (colorTemperatureInKelvin == ColorTemperatureInKelvin.getDefaultInstance()) {
                    return this;
                }
                if (colorTemperatureInKelvin.getColorTemperatureInKelvin() != 0) {
                    setColorTemperatureInKelvin(colorTemperatureInKelvin.getColorTemperatureInKelvin());
                }
                m6472mergeUnknownFields(colorTemperatureInKelvin.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6469mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.colorTemperatureInKelvin_ = kVar.M();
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

        private ColorTemperatureInKelvin(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ColorTemperatureInKelvin colorTemperatureInKelvin) {
            return DEFAULT_INSTANCE.m6442toBuilder().mergeFrom(colorTemperatureInKelvin);
        }

        public static ColorTemperatureInKelvin parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ColorTemperatureInKelvin) PARSER.l(byteBuffer, zVar);
        }

        public static ColorTemperatureInKelvin parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ColorTemperatureInKelvin parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ColorTemperatureInKelvin) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.ColorTemperatureInKelvinOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ColorTemperatureInKelvin mo6438getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6440newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6442toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ColorTemperatureInKelvin() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ColorTemperatureInKelvin parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ColorTemperatureInKelvin) PARSER.b(jVar, zVar);
        }

        public static ColorTemperatureInKelvin parseFrom(byte[] bArr) throws n0 {
            return (ColorTemperatureInKelvin) PARSER.a(bArr);
        }

        public static ColorTemperatureInKelvin parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ColorTemperatureInKelvin) PARSER.m(bArr, zVar);
        }

        public static ColorTemperatureInKelvin parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static ColorTemperatureInKelvin parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ColorTemperatureInKelvin parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ColorTemperatureInKelvin parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ColorTemperatureInKelvinOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getColorTemperatureInKelvin();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6438getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6438getDefaultInstanceForType() {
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

    public static final class DecreaseColorTemperature extends k0 implements DecreaseColorTemperatureOrBuilder {
        private static final DecreaseColorTemperature DEFAULT_INSTANCE = new DecreaseColorTemperature();
        private static final y1<DecreaseColorTemperature> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<DecreaseColorTemperature> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public DecreaseColorTemperature j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = DecreaseColorTemperature.newBuilder();
                try {
                    builderNewBuilder.m6511mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6490buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6490buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6490buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6490buildPartial());
                }
            }
        }

        public static DecreaseColorTemperature getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DecreaseColorTemperature_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6484toBuilder();
        }

        public static DecreaseColorTemperature parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static DecreaseColorTemperature parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (DecreaseColorTemperature) PARSER.i(byteBuffer);
        }

        public static y1<DecreaseColorTemperature> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof DecreaseColorTemperature) {
                return getUnknownFields().equals(((DecreaseColorTemperature) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<DecreaseColorTemperature> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.DecreaseColorTemperatureOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.DecreaseColorTemperatureOrBuilder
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
            return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DecreaseColorTemperature_fieldAccessorTable.d(DecreaseColorTemperature.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new DecreaseColorTemperature();
        }

        public static final class Builder extends k0.b<Builder> implements DecreaseColorTemperatureOrBuilder {
            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DecreaseColorTemperature_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.DecreaseColorTemperatureOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DecreaseColorTemperature_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.DecreaseColorTemperatureOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DecreaseColorTemperature_fieldAccessorTable.d(DecreaseColorTemperature.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6486addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DecreaseColorTemperature m6488build() throws v2 {
                DecreaseColorTemperature decreaseColorTemperatureM6490buildPartial = m6490buildPartial();
                if (decreaseColorTemperatureM6490buildPartial.isInitialized()) {
                    return decreaseColorTemperatureM6490buildPartial;
                }
                throw com.google.protobuf.a.a.k(decreaseColorTemperatureM6490buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DecreaseColorTemperature m6490buildPartial() {
                DecreaseColorTemperature decreaseColorTemperature = new DecreaseColorTemperature(this);
                y();
                return decreaseColorTemperature;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6496clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.DecreaseColorTemperatureOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DecreaseColorTemperature mo6480getDefaultInstanceForType() {
                return DecreaseColorTemperature.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6516setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6518setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6520setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6499clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6514mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6494clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6505clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6509mergeFrom(h1 h1Var) {
                if (h1Var instanceof DecreaseColorTemperature) {
                    return mergeFrom((DecreaseColorTemperature) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(DecreaseColorTemperature decreaseColorTemperature) {
                if (decreaseColorTemperature == DecreaseColorTemperature.getDefaultInstance()) {
                    return this;
                }
                m6514mergeUnknownFields(decreaseColorTemperature.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6511mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

        private DecreaseColorTemperature(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(DecreaseColorTemperature decreaseColorTemperature) {
            return DEFAULT_INSTANCE.m6484toBuilder().mergeFrom(decreaseColorTemperature);
        }

        public static DecreaseColorTemperature parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (DecreaseColorTemperature) PARSER.l(byteBuffer, zVar);
        }

        public static DecreaseColorTemperature parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static DecreaseColorTemperature parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (DecreaseColorTemperature) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.DecreaseColorTemperatureOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DecreaseColorTemperature mo6480getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6482newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6484toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private DecreaseColorTemperature() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static DecreaseColorTemperature parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (DecreaseColorTemperature) PARSER.b(jVar, zVar);
        }

        public static DecreaseColorTemperature parseFrom(byte[] bArr) throws n0 {
            return (DecreaseColorTemperature) PARSER.a(bArr);
        }

        public static DecreaseColorTemperature parseFrom(byte[] bArr, z zVar) throws n0 {
            return (DecreaseColorTemperature) PARSER.m(bArr, zVar);
        }

        public static DecreaseColorTemperature parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static DecreaseColorTemperature parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static DecreaseColorTemperature parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static DecreaseColorTemperature parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DecreaseColorTemperatureOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6480getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6480getDefaultInstanceForType() {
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

    public static final class IncreaseColorTemperature extends k0 implements IncreaseColorTemperatureOrBuilder {
        private static final IncreaseColorTemperature DEFAULT_INSTANCE = new IncreaseColorTemperature();
        private static final y1<IncreaseColorTemperature> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<IncreaseColorTemperature> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public IncreaseColorTemperature j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = IncreaseColorTemperature.newBuilder();
                try {
                    builderNewBuilder.m6553mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6532buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6532buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6532buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6532buildPartial());
                }
            }
        }

        public static IncreaseColorTemperature getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_IncreaseColorTemperature_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6526toBuilder();
        }

        public static IncreaseColorTemperature parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static IncreaseColorTemperature parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (IncreaseColorTemperature) PARSER.i(byteBuffer);
        }

        public static y1<IncreaseColorTemperature> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof IncreaseColorTemperature) {
                return getUnknownFields().equals(((IncreaseColorTemperature) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<IncreaseColorTemperature> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.IncreaseColorTemperatureOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.IncreaseColorTemperatureOrBuilder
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
            return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_IncreaseColorTemperature_fieldAccessorTable.d(IncreaseColorTemperature.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new IncreaseColorTemperature();
        }

        public static final class Builder extends k0.b<Builder> implements IncreaseColorTemperatureOrBuilder {
            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_IncreaseColorTemperature_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.IncreaseColorTemperatureOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_IncreaseColorTemperature_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.IncreaseColorTemperatureOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_IncreaseColorTemperature_fieldAccessorTable.d(IncreaseColorTemperature.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6528addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public IncreaseColorTemperature m6530build() throws v2 {
                IncreaseColorTemperature increaseColorTemperatureM6532buildPartial = m6532buildPartial();
                if (increaseColorTemperatureM6532buildPartial.isInitialized()) {
                    return increaseColorTemperatureM6532buildPartial;
                }
                throw com.google.protobuf.a.a.k(increaseColorTemperatureM6532buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public IncreaseColorTemperature m6532buildPartial() {
                IncreaseColorTemperature increaseColorTemperature = new IncreaseColorTemperature(this);
                y();
                return increaseColorTemperature;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6538clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.IncreaseColorTemperatureOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public IncreaseColorTemperature mo6522getDefaultInstanceForType() {
                return IncreaseColorTemperature.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6558setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6560setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6562setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6541clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6556mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6536clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6547clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6551mergeFrom(h1 h1Var) {
                if (h1Var instanceof IncreaseColorTemperature) {
                    return mergeFrom((IncreaseColorTemperature) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(IncreaseColorTemperature increaseColorTemperature) {
                if (increaseColorTemperature == IncreaseColorTemperature.getDefaultInstance()) {
                    return this;
                }
                m6556mergeUnknownFields(increaseColorTemperature.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6553mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

        private IncreaseColorTemperature(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(IncreaseColorTemperature increaseColorTemperature) {
            return DEFAULT_INSTANCE.m6526toBuilder().mergeFrom(increaseColorTemperature);
        }

        public static IncreaseColorTemperature parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (IncreaseColorTemperature) PARSER.l(byteBuffer, zVar);
        }

        public static IncreaseColorTemperature parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static IncreaseColorTemperature parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (IncreaseColorTemperature) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.IncreaseColorTemperatureOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public IncreaseColorTemperature mo6522getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6524newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6526toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private IncreaseColorTemperature() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static IncreaseColorTemperature parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (IncreaseColorTemperature) PARSER.b(jVar, zVar);
        }

        public static IncreaseColorTemperature parseFrom(byte[] bArr) throws n0 {
            return (IncreaseColorTemperature) PARSER.a(bArr);
        }

        public static IncreaseColorTemperature parseFrom(byte[] bArr, z zVar) throws n0 {
            return (IncreaseColorTemperature) PARSER.m(bArr, zVar);
        }

        public static IncreaseColorTemperature parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static IncreaseColorTemperature parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static IncreaseColorTemperature parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static IncreaseColorTemperature parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface IncreaseColorTemperatureOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6522getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6522getDefaultInstanceForType() {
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

    public static final class SetColorTemperature extends k0 implements SetColorTemperatureOrBuilder {
        public static final int COLORTEMPERATUREINKELVIN_FIELD_NUMBER = 1;
        private static final SetColorTemperature DEFAULT_INSTANCE = new SetColorTemperature();
        private static final y1<SetColorTemperature> PARSER = new a();
        private static final long serialVersionUID = 0;
        private int colorTemperatureInKelvin_;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<SetColorTemperature> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SetColorTemperature j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SetColorTemperature.newBuilder();
                try {
                    builderNewBuilder.m6595mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6574buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6574buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6574buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6574buildPartial());
                }
            }
        }

        public static SetColorTemperature getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColorTemperature_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6568toBuilder();
        }

        public static SetColorTemperature parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SetColorTemperature parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SetColorTemperature) PARSER.i(byteBuffer);
        }

        public static y1<SetColorTemperature> parser() {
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
            if (!(obj instanceof SetColorTemperature)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SetColorTemperature setColorTemperature = (SetColorTemperature) obj;
            return getColorTemperatureInKelvin() == setColorTemperature.getColorTemperatureInKelvin() && getUnknownFields().equals(setColorTemperature.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.SetColorTemperatureOrBuilder
        public int getColorTemperatureInKelvin() {
            return this.colorTemperatureInKelvin_;
        }

        public y1<SetColorTemperature> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.colorTemperatureInKelvin_;
            int iX = (i2 != 0 ? com.google.protobuf.m.X(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iX;
            return iX;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.SetColorTemperatureOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getColorTemperatureInKelvin()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.SetColorTemperatureOrBuilder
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
            return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColorTemperature_fieldAccessorTable.d(SetColorTemperature.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            int i = this.colorTemperatureInKelvin_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new SetColorTemperature();
        }

        public static final class Builder extends k0.b<Builder> implements SetColorTemperatureOrBuilder {
            private int colorTemperatureInKelvin_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColorTemperature_descriptor;
            }

            public Builder clearColorTemperatureInKelvin() {
                this.colorTemperatureInKelvin_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.SetColorTemperatureOrBuilder
            public int getColorTemperatureInKelvin() {
                return this.colorTemperatureInKelvin_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.SetColorTemperatureOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColorTemperature_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.SetColorTemperatureOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaColorTemperatureController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColorTemperature_fieldAccessorTable.d(SetColorTemperature.class, Builder.class);
            }

            public Builder setColorTemperatureInKelvin(int i) {
                this.colorTemperatureInKelvin_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6570addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetColorTemperature m6572build() throws v2 {
                SetColorTemperature setColorTemperatureM6574buildPartial = m6574buildPartial();
                if (setColorTemperatureM6574buildPartial.isInitialized()) {
                    return setColorTemperatureM6574buildPartial;
                }
                throw com.google.protobuf.a.a.k(setColorTemperatureM6574buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetColorTemperature m6574buildPartial() {
                SetColorTemperature setColorTemperature = new SetColorTemperature(this);
                setColorTemperature.colorTemperatureInKelvin_ = this.colorTemperatureInKelvin_;
                y();
                return setColorTemperature;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6580clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.SetColorTemperatureOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetColorTemperature mo6564getDefaultInstanceForType() {
                return SetColorTemperature.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6600setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6602setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6604setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6583clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6598mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6578clear() {
                super.clear();
                this.colorTemperatureInKelvin_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6589clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6593mergeFrom(h1 h1Var) {
                if (h1Var instanceof SetColorTemperature) {
                    return mergeFrom((SetColorTemperature) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SetColorTemperature setColorTemperature) {
                if (setColorTemperature == SetColorTemperature.getDefaultInstance()) {
                    return this;
                }
                if (setColorTemperature.getColorTemperatureInKelvin() != 0) {
                    setColorTemperatureInKelvin(setColorTemperature.getColorTemperatureInKelvin());
                }
                m6598mergeUnknownFields(setColorTemperature.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6595mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.colorTemperatureInKelvin_ = kVar.M();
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

        private SetColorTemperature(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SetColorTemperature setColorTemperature) {
            return DEFAULT_INSTANCE.m6568toBuilder().mergeFrom(setColorTemperature);
        }

        public static SetColorTemperature parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SetColorTemperature) PARSER.l(byteBuffer, zVar);
        }

        public static SetColorTemperature parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SetColorTemperature parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SetColorTemperature) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorTemperatureController.SetColorTemperatureOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetColorTemperature mo6564getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6566newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6568toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SetColorTemperature() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SetColorTemperature parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SetColorTemperature) PARSER.b(jVar, zVar);
        }

        public static SetColorTemperature parseFrom(byte[] bArr) throws n0 {
            return (SetColorTemperature) PARSER.a(bArr);
        }

        public static SetColorTemperature parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SetColorTemperature) PARSER.m(bArr, zVar);
        }

        public static SetColorTemperature parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static SetColorTemperature parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SetColorTemperature parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SetColorTemperature parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SetColorTemperatureOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getColorTemperatureInKelvin();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6564getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6564getDefaultInstanceForType() {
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
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ColorTemperatureInKelvin_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ColorTemperatureInKelvin_fieldAccessorTable = new k0.g(bVar, new String[]{"ColorTemperatureInKelvin"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DecreaseColorTemperature_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DecreaseColorTemperature_fieldAccessorTable = new k0.g(bVar2, new String[0]);
        com.google.protobuf.q.b bVar3 = (com.google.protobuf.q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_IncreaseColorTemperature_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_IncreaseColorTemperature_fieldAccessorTable = new k0.g(bVar3, new String[0]);
        com.google.protobuf.q.b bVar4 = (com.google.protobuf.q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColorTemperature_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColorTemperature_fieldAccessorTable = new k0.g(bVar4, new String[]{"ColorTemperatureInKelvin"});
    }

    private AlexaColorTemperatureController() {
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
