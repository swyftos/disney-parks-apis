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
                    builderNewBuilder.m6259mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6238buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6238buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6238buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6238buildPartial());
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
            return DEFAULT_INSTANCE.m6232toBuilder();
        }

        public static AdjustBrightness parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static AdjustBrightness parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (AdjustBrightness) PARSER.i(byteBuffer);
        }

        public static y1<AdjustBrightness> parser() {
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

        protected Object z(k0.h hVar) {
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
            public Builder m6234addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustBrightness m6236build() throws v2 {
                AdjustBrightness adjustBrightnessM6238buildPartial = m6238buildPartial();
                if (adjustBrightnessM6238buildPartial.isInitialized()) {
                    return adjustBrightnessM6238buildPartial;
                }
                throw com.google.protobuf.a.a.k(adjustBrightnessM6238buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustBrightness m6238buildPartial() {
                AdjustBrightness adjustBrightness = new AdjustBrightness(this);
                adjustBrightness.brightnessDelta_ = this.brightnessDelta_;
                y();
                return adjustBrightness;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6244clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.AdjustBrightnessOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustBrightness mo6228getDefaultInstanceForType() {
                return AdjustBrightness.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6264setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6266setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6268setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6247clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6262mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6242clear() {
                super.clear();
                this.brightnessDelta_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6253clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6257mergeFrom(h1 h1Var) {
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
                m6262mergeUnknownFields(adjustBrightness.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6259mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
            return DEFAULT_INSTANCE.m6232toBuilder().mergeFrom(adjustBrightness);
        }

        public static AdjustBrightness parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (AdjustBrightness) PARSER.l(byteBuffer, zVar);
        }

        public static AdjustBrightness parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static AdjustBrightness parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (AdjustBrightness) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.AdjustBrightnessOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public AdjustBrightness mo6228getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6230newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6232toBuilder() {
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
            return k0.E(PARSER, inputStream);
        }

        public static AdjustBrightness parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static AdjustBrightness parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static AdjustBrightness parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface AdjustBrightnessOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getBrightnessDelta();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6228getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6228getDefaultInstanceForType() {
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
                    builderNewBuilder.m6301mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6280buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6280buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6280buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6280buildPartial());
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
            return DEFAULT_INSTANCE.m6274toBuilder();
        }

        public static Brightness parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Brightness parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Brightness) PARSER.i(byteBuffer);
        }

        public static y1<Brightness> parser() {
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

        protected Object z(k0.h hVar) {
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
            public Builder m6276addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Brightness m6278build() throws v2 {
                Brightness brightnessM6280buildPartial = m6280buildPartial();
                if (brightnessM6280buildPartial.isInitialized()) {
                    return brightnessM6280buildPartial;
                }
                throw com.google.protobuf.a.a.k(brightnessM6280buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Brightness m6280buildPartial() {
                Brightness brightness = new Brightness(this);
                brightness.value_ = this.value_;
                y();
                return brightness;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6286clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.BrightnessOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Brightness mo6270getDefaultInstanceForType() {
                return Brightness.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6306setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6308setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6310setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6289clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6304mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6284clear() {
                super.clear();
                this.value_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6295clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6299mergeFrom(h1 h1Var) {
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
                m6304mergeUnknownFields(brightness.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6301mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
            return DEFAULT_INSTANCE.m6274toBuilder().mergeFrom(brightness);
        }

        public static Brightness parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Brightness) PARSER.l(byteBuffer, zVar);
        }

        public static Brightness parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Brightness parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Brightness) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.BrightnessOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Brightness mo6270getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6272newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6274toBuilder() {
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
            return k0.E(PARSER, inputStream);
        }

        public static Brightness parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Brightness parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Brightness parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface BrightnessOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6270getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6270getDefaultInstanceForType() {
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
                    builderNewBuilder.m6343mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6322buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6322buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6322buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6322buildPartial());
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
            return DEFAULT_INSTANCE.m6316toBuilder();
        }

        public static SetBrightness parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SetBrightness parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SetBrightness) PARSER.i(byteBuffer);
        }

        public static y1<SetBrightness> parser() {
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

        protected Object z(k0.h hVar) {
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
            public Builder m6318addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetBrightness m6320build() throws v2 {
                SetBrightness setBrightnessM6322buildPartial = m6322buildPartial();
                if (setBrightnessM6322buildPartial.isInitialized()) {
                    return setBrightnessM6322buildPartial;
                }
                throw com.google.protobuf.a.a.k(setBrightnessM6322buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetBrightness m6322buildPartial() {
                SetBrightness setBrightness = new SetBrightness(this);
                setBrightness.brightness_ = this.brightness_;
                y();
                return setBrightness;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6328clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.SetBrightnessOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetBrightness mo6312getDefaultInstanceForType() {
                return SetBrightness.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6348setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6350setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6352setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6331clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6346mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6326clear() {
                super.clear();
                this.brightness_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6337clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6341mergeFrom(h1 h1Var) {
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
                m6346mergeUnknownFields(setBrightness.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6343mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
            return DEFAULT_INSTANCE.m6316toBuilder().mergeFrom(setBrightness);
        }

        public static SetBrightness parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SetBrightness) PARSER.l(byteBuffer, zVar);
        }

        public static SetBrightness parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SetBrightness parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SetBrightness) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaBrightnessController.SetBrightnessOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetBrightness mo6312getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6314newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6316toBuilder() {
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
            return k0.E(PARSER, inputStream);
        }

        public static SetBrightness parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SetBrightness parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SetBrightness parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SetBrightnessOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getBrightness();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6312getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6312getDefaultInstanceForType() {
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
