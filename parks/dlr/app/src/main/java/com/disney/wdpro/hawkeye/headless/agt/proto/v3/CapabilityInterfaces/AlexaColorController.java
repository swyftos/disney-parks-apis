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
public final class AlexaColorController {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u001aAlexaColorController.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"<\n\u0005Color\u0012\u000b\n\u0003hue\u0018\u0001 \u0001(\u0001\u0012\u0012\n\nsaturation\u0018\u0002 \u0001(\u0001\u0012\u0012\n\nbrightness\u0018\u0003 \u0001(\u0001\"e\n\bSetColor\u0012Y\n\u0005color\u0018\u0001 \u0001(\u000b2J.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Colorb\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Color_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Color_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColor_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColor_fieldAccessorTable;

    public static final class Color extends k0 implements ColorOrBuilder {
        public static final int BRIGHTNESS_FIELD_NUMBER = 3;
        public static final int HUE_FIELD_NUMBER = 1;
        public static final int SATURATION_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private double brightness_;
        private double hue_;
        private byte memoizedIsInitialized;
        private double saturation_;
        private static final Color DEFAULT_INSTANCE = new Color();
        private static final y1<Color> PARSER = new a();

        class a extends com.google.protobuf.c<Color> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Color j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Color.newBuilder();
                try {
                    builderNewBuilder.m6385mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6364buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6364buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6364buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6364buildPartial());
                }
            }
        }

        public static Color getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaColorController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Color_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6358toBuilder();
        }

        public static Color parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Color parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Color) PARSER.i(byteBuffer);
        }

        public static y1<Color> parser() {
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
            if (!(obj instanceof Color)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Color color = (Color) obj;
            return Double.doubleToLongBits(getHue()) == Double.doubleToLongBits(color.getHue()) && Double.doubleToLongBits(getSaturation()) == Double.doubleToLongBits(color.getSaturation()) && Double.doubleToLongBits(getBrightness()) == Double.doubleToLongBits(color.getBrightness()) && getUnknownFields().equals(color.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
        public double getBrightness() {
            return this.brightness_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
        public double getHue() {
            return this.hue_;
        }

        public y1<Color> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
        public double getSaturation() {
            return this.saturation_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iJ = Double.doubleToRawLongBits(this.hue_) != 0 ? com.google.protobuf.m.j(1, this.hue_) : 0;
            if (Double.doubleToRawLongBits(this.saturation_) != 0) {
                iJ += com.google.protobuf.m.j(2, this.saturation_);
            }
            if (Double.doubleToRawLongBits(this.brightness_) != 0) {
                iJ += com.google.protobuf.m.j(3, this.brightness_);
            }
            int serializedSize = iJ + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + m0.h(Double.doubleToLongBits(getHue()))) * 37) + 2) * 53) + m0.h(Double.doubleToLongBits(getSaturation()))) * 37) + 3) * 53) + m0.h(Double.doubleToLongBits(getBrightness()))) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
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
            return AlexaColorController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Color_fieldAccessorTable.d(Color.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (Double.doubleToRawLongBits(this.hue_) != 0) {
                mVar.r0(1, this.hue_);
            }
            if (Double.doubleToRawLongBits(this.saturation_) != 0) {
                mVar.r0(2, this.saturation_);
            }
            if (Double.doubleToRawLongBits(this.brightness_) != 0) {
                mVar.r0(3, this.brightness_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Color();
        }

        public static final class Builder extends k0.b<Builder> implements ColorOrBuilder {
            private double brightness_;
            private double hue_;
            private double saturation_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaColorController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Color_descriptor;
            }

            public Builder clearBrightness() {
                this.brightness_ = 0.0d;
                z();
                return this;
            }

            public Builder clearHue() {
                this.hue_ = 0.0d;
                z();
                return this;
            }

            public Builder clearSaturation() {
                this.saturation_ = 0.0d;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
            public double getBrightness() {
                return this.brightness_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaColorController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Color_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
            public double getHue() {
                return this.hue_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
            public double getSaturation() {
                return this.saturation_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaColorController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Color_fieldAccessorTable.d(Color.class, Builder.class);
            }

            public Builder setBrightness(double d) {
                this.brightness_ = d;
                z();
                return this;
            }

            public Builder setHue(double d) {
                this.hue_ = d;
                z();
                return this;
            }

            public Builder setSaturation(double d) {
                this.saturation_ = d;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6360addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Color m6362build() throws v2 {
                Color colorM6364buildPartial = m6364buildPartial();
                if (colorM6364buildPartial.isInitialized()) {
                    return colorM6364buildPartial;
                }
                throw com.google.protobuf.a.a.k(colorM6364buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Color m6364buildPartial() {
                Color color = new Color(this);
                color.hue_ = this.hue_;
                color.saturation_ = this.saturation_;
                color.brightness_ = this.brightness_;
                y();
                return color;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6370clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Color mo6354getDefaultInstanceForType() {
                return Color.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6390setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6392setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6394setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6373clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6388mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6368clear() {
                super.clear();
                this.hue_ = 0.0d;
                this.saturation_ = 0.0d;
                this.brightness_ = 0.0d;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6379clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6383mergeFrom(h1 h1Var) {
                if (h1Var instanceof Color) {
                    return mergeFrom((Color) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Color color) {
                if (color == Color.getDefaultInstance()) {
                    return this;
                }
                if (color.getHue() != 0.0d) {
                    setHue(color.getHue());
                }
                if (color.getSaturation() != 0.0d) {
                    setSaturation(color.getSaturation());
                }
                if (color.getBrightness() != 0.0d) {
                    setBrightness(color.getBrightness());
                }
                m6388mergeUnknownFields(color.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6385mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 9) {
                                    this.hue_ = kVar.t();
                                } else if (iL == 17) {
                                    this.saturation_ = kVar.t();
                                } else if (iL != 25) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.brightness_ = kVar.t();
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

        private Color(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Color color) {
            return DEFAULT_INSTANCE.m6358toBuilder().mergeFrom(color);
        }

        public static Color parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Color) PARSER.l(byteBuffer, zVar);
        }

        public static Color parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Color parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Color) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.ColorOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Color mo6354getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6356newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6358toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Color() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Color parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Color) PARSER.b(jVar, zVar);
        }

        public static Color parseFrom(byte[] bArr) throws n0 {
            return (Color) PARSER.a(bArr);
        }

        public static Color parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Color) PARSER.m(bArr, zVar);
        }

        public static Color parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Color parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Color parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Color parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ColorOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        double getBrightness();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6354getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6354getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        double getHue();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        double getSaturation();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class SetColor extends k0 implements SetColorOrBuilder {
        public static final int COLOR_FIELD_NUMBER = 1;
        private static final SetColor DEFAULT_INSTANCE = new SetColor();
        private static final y1<SetColor> PARSER = new a();
        private static final long serialVersionUID = 0;
        private Color color_;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<SetColor> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SetColor j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SetColor.newBuilder();
                try {
                    builderNewBuilder.m6427mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6406buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6406buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6406buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6406buildPartial());
                }
            }
        }

        public static SetColor getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaColorController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColor_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6400toBuilder();
        }

        public static SetColor parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SetColor parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SetColor) PARSER.i(byteBuffer);
        }

        public static y1<SetColor> parser() {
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
            if (!(obj instanceof SetColor)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SetColor setColor = (SetColor) obj;
            if (hasColor() != setColor.hasColor()) {
                return false;
            }
            return (!hasColor() || getColor().equals(setColor.getColor())) && getUnknownFields().equals(setColor.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
        public Color getColor() {
            Color color = this.color_;
            return color == null ? Color.getDefaultInstance() : color;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
        public ColorOrBuilder getColorOrBuilder() {
            return getColor();
        }

        public y1<SetColor> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.color_ != null ? com.google.protobuf.m.G(1, getColor()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
        public boolean hasColor() {
            return this.color_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasColor()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getColor().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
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
            return AlexaColorController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColor_fieldAccessorTable.d(SetColor.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.color_ != null) {
                mVar.J0(1, getColor());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new SetColor();
        }

        public static final class Builder extends k0.b<Builder> implements SetColorOrBuilder {
            private l2<Color, Color.Builder, ColorOrBuilder> colorBuilder_;
            private Color color_;

            private l2<Color, Color.Builder, ColorOrBuilder> C() {
                if (this.colorBuilder_ == null) {
                    this.colorBuilder_ = new l2<>(getColor(), p(), w());
                    this.color_ = null;
                }
                return this.colorBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaColorController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColor_descriptor;
            }

            public Builder clearColor() {
                if (this.colorBuilder_ == null) {
                    this.color_ = null;
                    z();
                    return this;
                }
                this.color_ = null;
                this.colorBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
            public Color getColor() {
                l2<Color, Color.Builder, ColorOrBuilder> l2Var = this.colorBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Color color = this.color_;
                return color == null ? Color.getDefaultInstance() : color;
            }

            public Color.Builder getColorBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
            public ColorOrBuilder getColorOrBuilder() {
                l2<Color, Color.Builder, ColorOrBuilder> l2Var = this.colorBuilder_;
                if (l2Var != null) {
                    return (ColorOrBuilder) l2Var.g();
                }
                Color color = this.color_;
                return color == null ? Color.getDefaultInstance() : color;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaColorController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColor_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
            public boolean hasColor() {
                return (this.colorBuilder_ == null && this.color_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeColor(Color color) {
                l2<Color, Color.Builder, ColorOrBuilder> l2Var = this.colorBuilder_;
                if (l2Var != null) {
                    l2Var.h(color);
                    return this;
                }
                Color color2 = this.color_;
                if (color2 != null) {
                    this.color_ = Color.newBuilder(color2).mergeFrom(color).m6364buildPartial();
                } else {
                    this.color_ = color;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return AlexaColorController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColor_fieldAccessorTable.d(SetColor.class, Builder.class);
            }

            public Builder setColor(Color color) {
                l2<Color, Color.Builder, ColorOrBuilder> l2Var = this.colorBuilder_;
                if (l2Var != null) {
                    l2Var.j(color);
                    return this;
                }
                color.getClass();
                this.color_ = color;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6402addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetColor m6404build() throws v2 {
                SetColor setColorM6406buildPartial = m6406buildPartial();
                if (setColorM6406buildPartial.isInitialized()) {
                    return setColorM6406buildPartial;
                }
                throw com.google.protobuf.a.a.k(setColorM6406buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetColor m6406buildPartial() {
                SetColor setColor = new SetColor(this);
                l2<Color, Color.Builder, ColorOrBuilder> l2Var = this.colorBuilder_;
                if (l2Var == null) {
                    setColor.color_ = this.color_;
                } else {
                    setColor.color_ = l2Var.b();
                }
                y();
                return setColor;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6412clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetColor mo6396getDefaultInstanceForType() {
                return SetColor.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6432setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6434setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6436setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6415clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6430mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6410clear() {
                super.clear();
                if (this.colorBuilder_ == null) {
                    this.color_ = null;
                    return this;
                }
                this.color_ = null;
                this.colorBuilder_ = null;
                return this;
            }

            public Builder setColor(Color.Builder builder) {
                l2<Color, Color.Builder, ColorOrBuilder> l2Var = this.colorBuilder_;
                if (l2Var == null) {
                    this.color_ = builder.m6362build();
                    z();
                    return this;
                }
                l2Var.j(builder.m6362build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6421clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6425mergeFrom(h1 h1Var) {
                if (h1Var instanceof SetColor) {
                    return mergeFrom((SetColor) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SetColor setColor) {
                if (setColor == SetColor.getDefaultInstance()) {
                    return this;
                }
                if (setColor.hasColor()) {
                    mergeColor(setColor.getColor());
                }
                m6430mergeUnknownFields(setColor.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6427mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

        private SetColor(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SetColor setColor) {
            return DEFAULT_INSTANCE.m6400toBuilder().mergeFrom(setColor);
        }

        public static SetColor parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SetColor) PARSER.l(byteBuffer, zVar);
        }

        public static SetColor parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SetColor parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SetColor) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaColorController.SetColorOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetColor mo6396getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6398newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6400toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SetColor() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SetColor parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SetColor) PARSER.b(jVar, zVar);
        }

        public static SetColor parseFrom(byte[] bArr) throws n0 {
            return (SetColor) PARSER.a(bArr);
        }

        public static SetColor parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SetColor) PARSER.m(bArr, zVar);
        }

        public static SetColor parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static SetColor parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SetColor parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SetColor parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SetColorOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        Color getColor();

        ColorOrBuilder getColorOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6396getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6396getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        boolean hasColor();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Color_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Color_fieldAccessorTable = new k0.g(bVar, new String[]{"Hue", "Saturation", "Brightness"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColor_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetColor_fieldAccessorTable = new k0.g(bVar2, new String[]{"Color"});
    }

    private AlexaColorController() {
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
