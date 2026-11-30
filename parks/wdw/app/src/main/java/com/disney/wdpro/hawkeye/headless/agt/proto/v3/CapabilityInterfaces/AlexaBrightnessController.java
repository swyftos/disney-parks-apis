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

/* JADX INFO: loaded from: classes33.dex */
public final class AlexaBrightnessController {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u001fAlexaBrightnessController.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"\u001b\n\nBrightness\u0012\r\n\u0005value\u0018\u0001 \u0001(\r\"#\n\rSetBrightness\u0012\u0012\n\nbrightness\u0018\u0001 \u0001(\r\"+\n\u0010AdjustBrightness\u0012\u0017\n\u000fbrightnessDelta\u0018\u0001 \u0001(\u0011b\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustBrightness_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustBrightness_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Brightness_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Brightness_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetBrightness_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetBrightness_fieldAccessorTable;

    public static final class AdjustBrightness extends k0 implements AdjustBrightnessOrBuilder {
        public static final int BRIGHTNESSDELTA_FIELD_NUMBER = 1;
        private static final AdjustBrightness DEFAULT_INSTANCE = new AdjustBrightness();
        private static final y1<AdjustBrightness> PARSER = new a();
        private static final long serialVersionUID = 0;
        private int brightnessDelta_;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<AdjustBrightness> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public AdjustBrightness j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = AdjustBrightness.newBuilder();
                try {
                    builderNewBuilder.m6776mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6755buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6755buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6755buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6755buildPartial());
                }
            }
        }

        public static AdjustBrightness getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustBrightness_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6749toBuilder();
        }

        public static AdjustBrightness parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static AdjustBrightness parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (AdjustBrightness) PARSER.i(byteBuffer);
        }

        public static y1<AdjustBrightness> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AdjustBrightness)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            AdjustBrightness adjustBrightness = (AdjustBrightness) obj;
            return getBrightnessDelta() == adjustBrightness.getBrightnessDelta() && getUnknownFields().equals(adjustBrightness.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.AdjustBrightnessOrBuilder
        public int getBrightnessDelta() {
            return this.brightnessDelta_;
        }

        public y1<AdjustBrightness> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.brightnessDelta_;
            int iQ = (i2 != 0 ? com.google.protobuf.m.Q(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iQ;
            return iQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.AdjustBrightnessOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getBrightnessDelta()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.AdjustBrightnessOrBuilder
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
            return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustBrightness_fieldAccessorTable.d(AdjustBrightness.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            int i = this.brightnessDelta_;
            if (i != 0) {
                mVar.S0(1, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new AdjustBrightness();
        }

        public static final class Builder extends k0.b<Builder> implements AdjustBrightnessOrBuilder {
            private int brightnessDelta_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustBrightness_descriptor;
            }

            public Builder clearBrightnessDelta() {
                this.brightnessDelta_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.AdjustBrightnessOrBuilder
            public int getBrightnessDelta() {
                return this.brightnessDelta_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.AdjustBrightnessOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustBrightness_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.AdjustBrightnessOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustBrightness_fieldAccessorTable.d(AdjustBrightness.class, Builder.class);
            }

            public Builder setBrightnessDelta(int i) {
                this.brightnessDelta_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6751addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustBrightness m6753build() throws v2 {
                AdjustBrightness adjustBrightnessM6755buildPartial = m6755buildPartial();
                if (adjustBrightnessM6755buildPartial.isInitialized()) {
                    return adjustBrightnessM6755buildPartial;
                }
                throw com.google.protobuf.a.a.k(adjustBrightnessM6755buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustBrightness m6755buildPartial() {
                AdjustBrightness adjustBrightness = new AdjustBrightness(this);
                adjustBrightness.brightnessDelta_ = this.brightnessDelta_;
                y();
                return adjustBrightness;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6761clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.AdjustBrightnessOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustBrightness mo6745getDefaultInstanceForType() {
                return AdjustBrightness.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6781setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6783setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6785setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6764clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6779mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6759clear() {
                super.clear();
                this.brightnessDelta_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6770clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6774mergeFrom(h1 h1Var) {
                if (h1Var instanceof AdjustBrightness) {
                    return mergeFrom((AdjustBrightness) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(AdjustBrightness adjustBrightness) {
                if (adjustBrightness == AdjustBrightness.getDefaultInstance()) {
                    return this;
                }
                if (adjustBrightness.getBrightnessDelta() != 0) {
                    setBrightnessDelta(adjustBrightness.getBrightnessDelta());
                }
                m6779mergeUnknownFields(adjustBrightness.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6776mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.brightnessDelta_ = kVar.H();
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

        private AdjustBrightness(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(AdjustBrightness adjustBrightness) {
            return DEFAULT_INSTANCE.m6749toBuilder().mergeFrom(adjustBrightness);
        }

        public static AdjustBrightness parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (AdjustBrightness) PARSER.l(byteBuffer, zVar);
        }

        public static AdjustBrightness parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static AdjustBrightness parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (AdjustBrightness) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.AdjustBrightnessOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public AdjustBrightness mo6745getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6747newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6749toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private AdjustBrightness() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static AdjustBrightness parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (AdjustBrightness) PARSER.b(jVar, zVar);
        }

        public static AdjustBrightness parseFrom(byte[] bArr) throws n0 {
            return (AdjustBrightness) PARSER.a(bArr);
        }

        public static AdjustBrightness parseFrom(byte[] bArr, z zVar) throws n0 {
            return (AdjustBrightness) PARSER.m(bArr, zVar);
        }

        public static AdjustBrightness parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static AdjustBrightness parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static AdjustBrightness parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static AdjustBrightness parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface AdjustBrightnessOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getBrightnessDelta();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6745getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6745getDefaultInstanceForType() {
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

    public static final class Brightness extends k0 implements BrightnessOrBuilder {
        private static final Brightness DEFAULT_INSTANCE = new Brightness();
        private static final y1<Brightness> PARSER = new a();
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int value_;

        class a extends com.google.protobuf.c<Brightness> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Brightness j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Brightness.newBuilder();
                try {
                    builderNewBuilder.m6818mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6797buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6797buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6797buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6797buildPartial());
                }
            }
        }

        public static Brightness getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Brightness_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6791toBuilder();
        }

        public static Brightness parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static Brightness parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Brightness) PARSER.i(byteBuffer);
        }

        public static y1<Brightness> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Brightness)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Brightness brightness = (Brightness) obj;
            return getValue() == brightness.getValue() && getUnknownFields().equals(brightness.getUnknownFields());
        }

        public y1<Brightness> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.value_;
            int iX = (i2 != 0 ? com.google.protobuf.m.X(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iX;
            return iX;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.BrightnessOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.BrightnessOrBuilder
        public int getValue() {
            return this.value_;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getValue()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.BrightnessOrBuilder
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
            return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Brightness_fieldAccessorTable.d(Brightness.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            int i = this.value_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new Brightness();
        }

        public static final class Builder extends k0.b<Builder> implements BrightnessOrBuilder {
            private int value_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Brightness_descriptor;
            }

            public Builder clearValue() {
                this.value_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.BrightnessOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Brightness_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.BrightnessOrBuilder
            public int getValue() {
                return this.value_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.BrightnessOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Brightness_fieldAccessorTable.d(Brightness.class, Builder.class);
            }

            public Builder setValue(int i) {
                this.value_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6793addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Brightness m6795build() throws v2 {
                Brightness brightnessM6797buildPartial = m6797buildPartial();
                if (brightnessM6797buildPartial.isInitialized()) {
                    return brightnessM6797buildPartial;
                }
                throw com.google.protobuf.a.a.k(brightnessM6797buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Brightness m6797buildPartial() {
                Brightness brightness = new Brightness(this);
                brightness.value_ = this.value_;
                y();
                return brightness;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6803clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.BrightnessOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Brightness mo6787getDefaultInstanceForType() {
                return Brightness.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6823setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6825setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6827setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6806clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6821mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6801clear() {
                super.clear();
                this.value_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6812clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6816mergeFrom(h1 h1Var) {
                if (h1Var instanceof Brightness) {
                    return mergeFrom((Brightness) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Brightness brightness) {
                if (brightness == Brightness.getDefaultInstance()) {
                    return this;
                }
                if (brightness.getValue() != 0) {
                    setValue(brightness.getValue());
                }
                m6821mergeUnknownFields(brightness.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6818mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.value_ = kVar.M();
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

        private Brightness(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Brightness brightness) {
            return DEFAULT_INSTANCE.m6791toBuilder().mergeFrom(brightness);
        }

        public static Brightness parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Brightness) PARSER.l(byteBuffer, zVar);
        }

        public static Brightness parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static Brightness parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Brightness) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.BrightnessOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Brightness mo6787getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6789newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6791toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Brightness() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Brightness parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Brightness) PARSER.b(jVar, zVar);
        }

        public static Brightness parseFrom(byte[] bArr) throws n0 {
            return (Brightness) PARSER.a(bArr);
        }

        public static Brightness parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Brightness) PARSER.m(bArr, zVar);
        }

        public static Brightness parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static Brightness parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static Brightness parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static Brightness parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface BrightnessOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6787getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6787getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        int getValue();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class SetBrightness extends k0 implements SetBrightnessOrBuilder {
        public static final int BRIGHTNESS_FIELD_NUMBER = 1;
        private static final SetBrightness DEFAULT_INSTANCE = new SetBrightness();
        private static final y1<SetBrightness> PARSER = new a();
        private static final long serialVersionUID = 0;
        private int brightness_;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<SetBrightness> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SetBrightness j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SetBrightness.newBuilder();
                try {
                    builderNewBuilder.m6860mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6839buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6839buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6839buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6839buildPartial());
                }
            }
        }

        public static SetBrightness getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetBrightness_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6833toBuilder();
        }

        public static SetBrightness parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static SetBrightness parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SetBrightness) PARSER.i(byteBuffer);
        }

        public static y1<SetBrightness> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SetBrightness)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SetBrightness setBrightness = (SetBrightness) obj;
            return getBrightness() == setBrightness.getBrightness() && getUnknownFields().equals(setBrightness.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.SetBrightnessOrBuilder
        public int getBrightness() {
            return this.brightness_;
        }

        public y1<SetBrightness> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.brightness_;
            int iX = (i2 != 0 ? com.google.protobuf.m.X(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iX;
            return iX;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.SetBrightnessOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getBrightness()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.SetBrightnessOrBuilder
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
            return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetBrightness_fieldAccessorTable.d(SetBrightness.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            int i = this.brightness_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new SetBrightness();
        }

        public static final class Builder extends k0.b<Builder> implements SetBrightnessOrBuilder {
            private int brightness_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetBrightness_descriptor;
            }

            public Builder clearBrightness() {
                this.brightness_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.SetBrightnessOrBuilder
            public int getBrightness() {
                return this.brightness_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.SetBrightnessOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetBrightness_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.SetBrightnessOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaBrightnessController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetBrightness_fieldAccessorTable.d(SetBrightness.class, Builder.class);
            }

            public Builder setBrightness(int i) {
                this.brightness_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6835addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetBrightness m6837build() throws v2 {
                SetBrightness setBrightnessM6839buildPartial = m6839buildPartial();
                if (setBrightnessM6839buildPartial.isInitialized()) {
                    return setBrightnessM6839buildPartial;
                }
                throw com.google.protobuf.a.a.k(setBrightnessM6839buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetBrightness m6839buildPartial() {
                SetBrightness setBrightness = new SetBrightness(this);
                setBrightness.brightness_ = this.brightness_;
                y();
                return setBrightness;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6845clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.SetBrightnessOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetBrightness mo6829getDefaultInstanceForType() {
                return SetBrightness.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6865setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6867setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6869setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6848clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6863mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6843clear() {
                super.clear();
                this.brightness_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6854clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6858mergeFrom(h1 h1Var) {
                if (h1Var instanceof SetBrightness) {
                    return mergeFrom((SetBrightness) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SetBrightness setBrightness) {
                if (setBrightness == SetBrightness.getDefaultInstance()) {
                    return this;
                }
                if (setBrightness.getBrightness() != 0) {
                    setBrightness(setBrightness.getBrightness());
                }
                m6863mergeUnknownFields(setBrightness.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6860mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.brightness_ = kVar.M();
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

        private SetBrightness(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SetBrightness setBrightness) {
            return DEFAULT_INSTANCE.m6833toBuilder().mergeFrom(setBrightness);
        }

        public static SetBrightness parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SetBrightness) PARSER.l(byteBuffer, zVar);
        }

        public static SetBrightness parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static SetBrightness parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SetBrightness) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.SetBrightnessOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetBrightness mo6829getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6831newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6833toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SetBrightness() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SetBrightness parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SetBrightness) PARSER.b(jVar, zVar);
        }

        public static SetBrightness parseFrom(byte[] bArr) throws n0 {
            return (SetBrightness) PARSER.a(bArr);
        }

        public static SetBrightness parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SetBrightness) PARSER.m(bArr, zVar);
        }

        public static SetBrightness parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static SetBrightness parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static SetBrightness parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static SetBrightness parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface SetBrightnessOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getBrightness();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6829getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6829getDefaultInstanceForType() {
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
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Brightness_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Brightness_fieldAccessorTable = new k0.g(bVar, new String[]{"Value"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetBrightness_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetBrightness_fieldAccessorTable = new k0.g(bVar2, new String[]{"Brightness"});
        com.google.protobuf.q.b bVar3 = (com.google.protobuf.q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustBrightness_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustBrightness_fieldAccessorTable = new k0.g(bVar3, new String[]{"BrightnessDelta"});
    }

    private AlexaBrightnessController() {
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
