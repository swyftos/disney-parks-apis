package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources;
import com.google.protobuf.g2;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class AlexaRangeController {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u001aAlexaRangeController.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\u001a\u000fResources.proto\u001a\fNumber.proto\"Ä\u0006\n\u0012RangeConfiguration\u0012~\n\u000esupportedRange\u0018\u0001 \u0001(\u000b2f.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.RangeConfiguration.SupportedRange\u0012p\n\u0007presets\u0018\u0002 \u0003(\u000b2_.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.RangeConfiguration.Presets\u001a÷\u0001\n\u000eSupportedRange\u0012L\n\fminimumValue\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012L\n\fmaximumValue\u0018\u0002 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012I\n\tprecision\u0018\u0003 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u001aÁ\u0002\n\u0007Presets\u0012J\n\nrangeValue\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012\u0088\u0001\n\u000fpresetResources\u0018\u0002 \u0001(\u000b2o.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.RangeConfiguration.Presets.PresetResources\u001a_\n\u000fPresetResources\u0012L\n\rfriendlyNames\u0018\u0001 \u0003(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Label\"S\n\nRangeValue\u0012E\n\u0005value\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\"[\n\rSetRangeValue\u0012J\n\nrangeValue\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\"\u0083\u0001\n\u0010AdjustRangeValue\u0012O\n\u000frangeValueDelta\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012\u001e\n\u0016rangeValueDeltaDefault\u0018\u0002 \u0001(\bb\u0006proto3"}, new com.google.protobuf.q.h[]{Resources.getDescriptor(), NumberOuterClass.getDescriptor()});
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_fieldAccessorTable;

    public static final class AdjustRangeValue extends k0 implements AdjustRangeValueOrBuilder {
        private static final AdjustRangeValue DEFAULT_INSTANCE = new AdjustRangeValue();
        private static final y1<AdjustRangeValue> PARSER = new a();
        public static final int RANGEVALUEDELTADEFAULT_FIELD_NUMBER = 2;
        public static final int RANGEVALUEDELTA_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private boolean rangeValueDeltaDefault_;
        private NumberOuterClass.Number rangeValueDelta_;

        class a extends com.google.protobuf.c<AdjustRangeValue> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public AdjustRangeValue j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = AdjustRangeValue.newBuilder();
                try {
                    builderNewBuilder.m8150mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8129buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8129buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8129buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8129buildPartial());
                }
            }
        }

        public static AdjustRangeValue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8123toBuilder();
        }

        public static AdjustRangeValue parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static AdjustRangeValue parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (AdjustRangeValue) PARSER.i(byteBuffer);
        }

        public static y1<AdjustRangeValue> parser() {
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
            if (!(obj instanceof AdjustRangeValue)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            AdjustRangeValue adjustRangeValue = (AdjustRangeValue) obj;
            if (hasRangeValueDelta() != adjustRangeValue.hasRangeValueDelta()) {
                return false;
            }
            return (!hasRangeValueDelta() || getRangeValueDelta().equals(adjustRangeValue.getRangeValueDelta())) && getRangeValueDeltaDefault() == adjustRangeValue.getRangeValueDeltaDefault() && getUnknownFields().equals(adjustRangeValue.getUnknownFields());
        }

        public y1<AdjustRangeValue> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
        public NumberOuterClass.Number getRangeValueDelta() {
            NumberOuterClass.Number number = this.rangeValueDelta_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
        public boolean getRangeValueDeltaDefault() {
            return this.rangeValueDeltaDefault_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
        public NumberOuterClass.NumberOrBuilder getRangeValueDeltaOrBuilder() {
            return getRangeValueDelta();
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = this.rangeValueDelta_ != null ? com.google.protobuf.m.G(1, getRangeValueDelta()) : 0;
            boolean z = this.rangeValueDeltaDefault_;
            if (z) {
                iG += com.google.protobuf.m.e(2, z);
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
        public boolean hasRangeValueDelta() {
            return this.rangeValueDelta_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasRangeValueDelta()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getRangeValueDelta().hashCode();
            }
            int iC = (((((iHashCode * 37) + 2) * 53) + m0.c(getRangeValueDeltaDefault())) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iC;
            return iC;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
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
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_fieldAccessorTable.d(AdjustRangeValue.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.rangeValueDelta_ != null) {
                mVar.J0(1, getRangeValueDelta());
            }
            boolean z = this.rangeValueDeltaDefault_;
            if (z) {
                mVar.l0(2, z);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new AdjustRangeValue();
        }

        public static final class Builder extends k0.b<Builder> implements AdjustRangeValueOrBuilder {
            private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> rangeValueDeltaBuilder_;
            private boolean rangeValueDeltaDefault_;
            private NumberOuterClass.Number rangeValueDelta_;

            private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> C() {
                if (this.rangeValueDeltaBuilder_ == null) {
                    this.rangeValueDeltaBuilder_ = new l2<>(getRangeValueDelta(), p(), w());
                    this.rangeValueDelta_ = null;
                }
                return this.rangeValueDeltaBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_descriptor;
            }

            public Builder clearRangeValueDelta() {
                if (this.rangeValueDeltaBuilder_ == null) {
                    this.rangeValueDelta_ = null;
                    z();
                    return this;
                }
                this.rangeValueDelta_ = null;
                this.rangeValueDeltaBuilder_ = null;
                return this;
            }

            public Builder clearRangeValueDeltaDefault() {
                this.rangeValueDeltaDefault_ = false;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
            public NumberOuterClass.Number getRangeValueDelta() {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueDeltaBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                NumberOuterClass.Number number = this.rangeValueDelta_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            public NumberOuterClass.Number.Builder getRangeValueDeltaBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
            public boolean getRangeValueDeltaDefault() {
                return this.rangeValueDeltaDefault_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
            public NumberOuterClass.NumberOrBuilder getRangeValueDeltaOrBuilder() {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueDeltaBuilder_;
                if (l2Var != null) {
                    return (NumberOuterClass.NumberOrBuilder) l2Var.g();
                }
                NumberOuterClass.Number number = this.rangeValueDelta_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
            public boolean hasRangeValueDelta() {
                return (this.rangeValueDeltaBuilder_ == null && this.rangeValueDelta_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeRangeValueDelta(NumberOuterClass.Number number) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueDeltaBuilder_;
                if (l2Var != null) {
                    l2Var.h(number);
                    return this;
                }
                NumberOuterClass.Number number2 = this.rangeValueDelta_;
                if (number2 != null) {
                    this.rangeValueDelta_ = NumberOuterClass.Number.newBuilder(number2).mergeFrom(number).m8829buildPartial();
                } else {
                    this.rangeValueDelta_ = number;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_fieldAccessorTable.d(AdjustRangeValue.class, Builder.class);
            }

            public Builder setRangeValueDelta(NumberOuterClass.Number number) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueDeltaBuilder_;
                if (l2Var != null) {
                    l2Var.j(number);
                    return this;
                }
                number.getClass();
                this.rangeValueDelta_ = number;
                z();
                return this;
            }

            public Builder setRangeValueDeltaDefault(boolean z) {
                this.rangeValueDeltaDefault_ = z;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8125addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustRangeValue m8127build() throws v2 {
                AdjustRangeValue adjustRangeValueM8129buildPartial = m8129buildPartial();
                if (adjustRangeValueM8129buildPartial.isInitialized()) {
                    return adjustRangeValueM8129buildPartial;
                }
                throw com.google.protobuf.a.a.k(adjustRangeValueM8129buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustRangeValue m8129buildPartial() {
                AdjustRangeValue adjustRangeValue = new AdjustRangeValue(this);
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueDeltaBuilder_;
                if (l2Var == null) {
                    adjustRangeValue.rangeValueDelta_ = this.rangeValueDelta_;
                } else {
                    adjustRangeValue.rangeValueDelta_ = l2Var.b();
                }
                adjustRangeValue.rangeValueDeltaDefault_ = this.rangeValueDeltaDefault_;
                y();
                return adjustRangeValue;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8135clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustRangeValue mo8119getDefaultInstanceForType() {
                return AdjustRangeValue.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8155setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8157setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8159setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8138clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8153mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8133clear() {
                super.clear();
                if (this.rangeValueDeltaBuilder_ == null) {
                    this.rangeValueDelta_ = null;
                } else {
                    this.rangeValueDelta_ = null;
                    this.rangeValueDeltaBuilder_ = null;
                }
                this.rangeValueDeltaDefault_ = false;
                return this;
            }

            public Builder setRangeValueDelta(NumberOuterClass.Number.Builder builder) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueDeltaBuilder_;
                if (l2Var == null) {
                    this.rangeValueDelta_ = builder.m8827build();
                    z();
                    return this;
                }
                l2Var.j(builder.m8827build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8144clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8148mergeFrom(h1 h1Var) {
                if (h1Var instanceof AdjustRangeValue) {
                    return mergeFrom((AdjustRangeValue) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(AdjustRangeValue adjustRangeValue) {
                if (adjustRangeValue == AdjustRangeValue.getDefaultInstance()) {
                    return this;
                }
                if (adjustRangeValue.hasRangeValueDelta()) {
                    mergeRangeValueDelta(adjustRangeValue.getRangeValueDelta());
                }
                if (adjustRangeValue.getRangeValueDeltaDefault()) {
                    setRangeValueDeltaDefault(adjustRangeValue.getRangeValueDeltaDefault());
                }
                m8153mergeUnknownFields(adjustRangeValue.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8150mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(C().e(), zVar);
                                } else if (iL != 16) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.rangeValueDeltaDefault_ = kVar.r();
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

        private AdjustRangeValue(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(AdjustRangeValue adjustRangeValue) {
            return DEFAULT_INSTANCE.m8123toBuilder().mergeFrom(adjustRangeValue);
        }

        public static AdjustRangeValue parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (AdjustRangeValue) PARSER.l(byteBuffer, zVar);
        }

        public static AdjustRangeValue parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static AdjustRangeValue parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (AdjustRangeValue) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.AdjustRangeValueOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public AdjustRangeValue mo8119getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8121newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8123toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private AdjustRangeValue() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static AdjustRangeValue parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (AdjustRangeValue) PARSER.b(jVar, zVar);
        }

        public static AdjustRangeValue parseFrom(byte[] bArr) throws n0 {
            return (AdjustRangeValue) PARSER.a(bArr);
        }

        public static AdjustRangeValue parseFrom(byte[] bArr, z zVar) throws n0 {
            return (AdjustRangeValue) PARSER.m(bArr, zVar);
        }

        public static AdjustRangeValue parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static AdjustRangeValue parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static AdjustRangeValue parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static AdjustRangeValue parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface AdjustRangeValueOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8119getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8119getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        NumberOuterClass.Number getRangeValueDelta();

        boolean getRangeValueDeltaDefault();

        NumberOuterClass.NumberOrBuilder getRangeValueDeltaOrBuilder();

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        boolean hasRangeValueDelta();

        /* synthetic */ boolean isInitialized();
    }

    public static final class RangeConfiguration extends k0 implements RangeConfigurationOrBuilder {
        private static final RangeConfiguration DEFAULT_INSTANCE = new RangeConfiguration();
        private static final y1<RangeConfiguration> PARSER = new a();
        public static final int PRESETS_FIELD_NUMBER = 2;
        public static final int SUPPORTEDRANGE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private List<Presets> presets_;
        private SupportedRange supportedRange_;

        public static final class Presets extends k0 implements PresetsOrBuilder {
            private static final Presets DEFAULT_INSTANCE = new Presets();
            private static final y1<Presets> PARSER = new a();
            public static final int PRESETRESOURCES_FIELD_NUMBER = 2;
            public static final int RANGEVALUE_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private PresetResources presetResources_;
            private NumberOuterClass.Number rangeValue_;

            public static final class PresetResources extends k0 implements PresetResourcesOrBuilder {
                public static final int FRIENDLYNAMES_FIELD_NUMBER = 1;
                private static final long serialVersionUID = 0;
                private List<Resources.Label> friendlyNames_;
                private byte memoizedIsInitialized;
                private static final PresetResources DEFAULT_INSTANCE = new PresetResources();
                private static final y1<PresetResources> PARSER = new a();

                class a extends com.google.protobuf.c<PresetResources> {
                    a() {
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                    public PresetResources j(com.google.protobuf.k kVar, z zVar) throws n0 {
                        Builder builderNewBuilder = PresetResources.newBuilder();
                        try {
                            builderNewBuilder.m8276mergeFrom(kVar, zVar);
                            return builderNewBuilder.m8255buildPartial();
                        } catch (IOException e) {
                            throw new n0(e).k(builderNewBuilder.m8255buildPartial());
                        } catch (n0 e2) {
                            throw e2.k(builderNewBuilder.m8255buildPartial());
                        } catch (v2 e3) {
                            throw e3.a().k(builderNewBuilder.m8255buildPartial());
                        }
                    }
                }

                public static PresetResources getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static final com.google.protobuf.q.b getDescriptor() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_descriptor;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.m8249toBuilder();
                }

                public static PresetResources parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return k0.A(PARSER, inputStream);
                }

                public static PresetResources parseFrom(ByteBuffer byteBuffer) throws n0 {
                    return (PresetResources) PARSER.i(byteBuffer);
                }

                public static y1<PresetResources> parser() {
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
                    if (!(obj instanceof PresetResources)) {
                        return super/*com.google.protobuf.a*/.equals(obj);
                    }
                    PresetResources presetResources = (PresetResources) obj;
                    return getFriendlyNamesList().equals(presetResources.getFriendlyNamesList()) && getUnknownFields().equals(presetResources.getUnknownFields());
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                public Resources.Label getFriendlyNames(int i) {
                    return this.friendlyNames_.get(i);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                public int getFriendlyNamesCount() {
                    return this.friendlyNames_.size();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                public List<Resources.Label> getFriendlyNamesList() {
                    return this.friendlyNames_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
                    return this.friendlyNames_.get(i);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
                    return this.friendlyNames_;
                }

                public y1<PresetResources> getParserForType() {
                    return PARSER;
                }

                public int getSerializedSize() {
                    int i = ((com.google.protobuf.a) this).memoizedSize;
                    if (i != -1) {
                        return i;
                    }
                    int iG = 0;
                    for (int i2 = 0; i2 < this.friendlyNames_.size(); i2++) {
                        iG += com.google.protobuf.m.G(1, this.friendlyNames_.get(i2));
                    }
                    int serializedSize = iG + getUnknownFields().getSerializedSize();
                    ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                    return serializedSize;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                public final x2 getUnknownFields() {
                    return ((k0) this).unknownFields;
                }

                public int hashCode() {
                    int i = ((com.google.protobuf.b) this).memoizedHashCode;
                    if (i != 0) {
                        return i;
                    }
                    int iHashCode = 779 + getDescriptor().hashCode();
                    if (getFriendlyNamesCount() > 0) {
                        iHashCode = (((iHashCode * 37) + 1) * 53) + getFriendlyNamesList().hashCode();
                    }
                    int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                    ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
                    return iHashCode2;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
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
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_fieldAccessorTable.d(PresetResources.class, Builder.class);
                }

                public void writeTo(com.google.protobuf.m mVar) throws IOException {
                    for (int i = 0; i < this.friendlyNames_.size(); i++) {
                        mVar.J0(1, this.friendlyNames_.get(i));
                    }
                    getUnknownFields().writeTo(mVar);
                }

                protected Object z(k0.h hVar) {
                    return new PresetResources();
                }

                public static final class Builder extends k0.b<Builder> implements PresetResourcesOrBuilder {
                    private int bitField0_;
                    private g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> friendlyNamesBuilder_;
                    private List<Resources.Label> friendlyNames_;

                    private void C() {
                        if ((this.bitField0_ & 1) == 0) {
                            this.friendlyNames_ = new ArrayList(this.friendlyNames_);
                            this.bitField0_ |= 1;
                        }
                    }

                    private g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> E() {
                        if (this.friendlyNamesBuilder_ == null) {
                            this.friendlyNamesBuilder_ = new g2<>(this.friendlyNames_, (this.bitField0_ & 1) != 0, p(), w());
                            this.friendlyNames_ = null;
                        }
                        return this.friendlyNamesBuilder_;
                    }

                    public static final com.google.protobuf.q.b getDescriptor() {
                        return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_descriptor;
                    }

                    public Builder addAllFriendlyNames(Iterable<? extends Resources.Label> iterable) {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var != null) {
                            g2Var.b(iterable);
                            return this;
                        }
                        C();
                        com.google.protobuf.b.a.a(iterable, this.friendlyNames_);
                        z();
                        return this;
                    }

                    public Builder addFriendlyNames(Resources.Label label) {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var != null) {
                            g2Var.f(label);
                            return this;
                        }
                        label.getClass();
                        C();
                        this.friendlyNames_.add(label);
                        z();
                        return this;
                    }

                    public Resources.Label.Builder addFriendlyNamesBuilder() {
                        return E().d(Resources.Label.getDefaultInstance());
                    }

                    public Builder clearFriendlyNames() {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var != null) {
                            g2Var.h();
                            return this;
                        }
                        this.friendlyNames_ = Collections.EMPTY_LIST;
                        this.bitField0_ &= -2;
                        z();
                        return this;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public com.google.protobuf.q.b getDescriptorForType() {
                        return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_descriptor;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public Resources.Label getFriendlyNames(int i) {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        return g2Var == null ? this.friendlyNames_.get(i) : g2Var.o(i);
                    }

                    public Resources.Label.Builder getFriendlyNamesBuilder(int i) {
                        return E().l(i);
                    }

                    public List<Resources.Label.Builder> getFriendlyNamesBuilderList() {
                        return E().m();
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public int getFriendlyNamesCount() {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        return g2Var == null ? this.friendlyNames_.size() : g2Var.n();
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public List<Resources.Label> getFriendlyNamesList() {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        return g2Var == null ? Collections.unmodifiableList(this.friendlyNames_) : g2Var.q();
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        return g2Var == null ? this.friendlyNames_.get(i) : (Resources.LabelOrBuilder) g2Var.r(i);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.friendlyNames_);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    public final boolean isInitialized() {
                        return true;
                    }

                    protected k0.g r() {
                        return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_fieldAccessorTable.d(PresetResources.class, Builder.class);
                    }

                    public Builder removeFriendlyNames(int i) {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var != null) {
                            g2Var.w(i);
                            return this;
                        }
                        C();
                        this.friendlyNames_.remove(i);
                        z();
                        return this;
                    }

                    public Builder setFriendlyNames(int i, Resources.Label label) {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var != null) {
                            g2Var.x(i, label);
                            return this;
                        }
                        label.getClass();
                        C();
                        this.friendlyNames_.set(i, label);
                        z();
                        return this;
                    }

                    private Builder() {
                        this.friendlyNames_ = Collections.EMPTY_LIST;
                    }

                    /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8251addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                        return (Builder) super.addRepeatedField(gVar, obj);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                    /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public PresetResources m8253build() throws v2 {
                        PresetResources presetResourcesM8255buildPartial = m8255buildPartial();
                        if (presetResourcesM8255buildPartial.isInitialized()) {
                            return presetResourcesM8255buildPartial;
                        }
                        throw com.google.protobuf.a.a.k(presetResourcesM8255buildPartial);
                    }

                    /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public PresetResources m8255buildPartial() {
                        PresetResources presetResources = new PresetResources(this);
                        int i = this.bitField0_;
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var == null) {
                            if ((i & 1) != 0) {
                                this.friendlyNames_ = Collections.unmodifiableList(this.friendlyNames_);
                                this.bitField0_ &= -2;
                            }
                            presetResources.friendlyNames_ = this.friendlyNames_;
                        } else {
                            presetResources.friendlyNames_ = g2Var.g();
                        }
                        y();
                        return presetResources;
                    }

                    /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8261clearField(com.google.protobuf.q.g gVar) {
                        return (Builder) super.clearField(gVar);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                    /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public PresetResources mo8245getDefaultInstanceForType() {
                        return PresetResources.getDefaultInstance();
                    }

                    /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8281setField(com.google.protobuf.q.g gVar, Object obj) {
                        return (Builder) super.setField(gVar, obj);
                    }

                    /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8283setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                        return (Builder) super.setRepeatedField(gVar, i, obj);
                    }

                    /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m8285setUnknownFields(x2 x2Var) {
                        return (Builder) super.setUnknownFields(x2Var);
                    }

                    public Resources.Label.Builder addFriendlyNamesBuilder(int i) {
                        return E().c(i, Resources.Label.getDefaultInstance());
                    }

                    /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8264clearOneof(com.google.protobuf.q.l lVar) {
                        return (Builder) super.clearOneof(lVar);
                    }

                    /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m8279mergeUnknownFields(x2 x2Var) {
                        return (Builder) super.mergeUnknownFields(x2Var);
                    }

                    private Builder(k0.c cVar) {
                        super(cVar);
                        this.friendlyNames_ = Collections.EMPTY_LIST;
                    }

                    /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8259clear() {
                        super.clear();
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var == null) {
                            this.friendlyNames_ = Collections.EMPTY_LIST;
                        } else {
                            this.friendlyNames_ = null;
                            g2Var.h();
                        }
                        this.bitField0_ &= -2;
                        return this;
                    }

                    public Builder addFriendlyNames(int i, Resources.Label label) {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var == null) {
                            label.getClass();
                            C();
                            this.friendlyNames_.add(i, label);
                            z();
                            return this;
                        }
                        g2Var.e(i, label);
                        return this;
                    }

                    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8270clone() {
                        return (Builder) super.clone();
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8274mergeFrom(h1 h1Var) {
                        if (h1Var instanceof PresetResources) {
                            return mergeFrom((PresetResources) h1Var);
                        }
                        super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                        return this;
                    }

                    public Builder setFriendlyNames(int i, Resources.Label.Builder builder) {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var == null) {
                            C();
                            this.friendlyNames_.set(i, builder.m8954build());
                            z();
                            return this;
                        }
                        g2Var.x(i, builder.m8954build());
                        return this;
                    }

                    public Builder mergeFrom(PresetResources presetResources) {
                        if (presetResources == PresetResources.getDefaultInstance()) {
                            return this;
                        }
                        if (this.friendlyNamesBuilder_ == null) {
                            if (!presetResources.friendlyNames_.isEmpty()) {
                                if (this.friendlyNames_.isEmpty()) {
                                    this.friendlyNames_ = presetResources.friendlyNames_;
                                    this.bitField0_ &= -2;
                                } else {
                                    C();
                                    this.friendlyNames_.addAll(presetResources.friendlyNames_);
                                }
                                z();
                            }
                        } else if (!presetResources.friendlyNames_.isEmpty()) {
                            if (this.friendlyNamesBuilder_.u()) {
                                this.friendlyNamesBuilder_.i();
                                this.friendlyNamesBuilder_ = null;
                                this.friendlyNames_ = presetResources.friendlyNames_;
                                this.bitField0_ &= -2;
                                this.friendlyNamesBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                            } else {
                                this.friendlyNamesBuilder_.b(presetResources.friendlyNames_);
                            }
                        }
                        m8279mergeUnknownFields(presetResources.getUnknownFields());
                        z();
                        return this;
                    }

                    public Builder addFriendlyNames(Resources.Label.Builder builder) {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var == null) {
                            C();
                            this.friendlyNames_.add(builder.m8954build());
                            z();
                            return this;
                        }
                        g2Var.f(builder.m8954build());
                        return this;
                    }

                    public Builder addFriendlyNames(int i, Resources.Label.Builder builder) {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var == null) {
                            C();
                            this.friendlyNames_.add(i, builder.m8954build());
                            z();
                            return this;
                        }
                        g2Var.e(i, builder.m8954build());
                        return this;
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m8276mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                            Resources.Label labelB = kVar.B(Resources.Label.parser(), zVar);
                                            g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                                            if (g2Var == null) {
                                                C();
                                                this.friendlyNames_.add(labelB);
                                            } else {
                                                g2Var.f(labelB);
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

                private PresetResources(k0.b<?> bVar) {
                    super(bVar);
                    this.memoizedIsInitialized = (byte) -1;
                }

                public static Builder newBuilder(PresetResources presetResources) {
                    return DEFAULT_INSTANCE.m8249toBuilder().mergeFrom(presetResources);
                }

                public static PresetResources parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return (PresetResources) PARSER.l(byteBuffer, zVar);
                }

                public static PresetResources parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                    return k0.B(PARSER, inputStream, zVar);
                }

                public static PresetResources parseFrom(com.google.protobuf.j jVar) throws n0 {
                    return (PresetResources) PARSER.c(jVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.Presets.PresetResourcesOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
                public PresetResources mo8245getDefaultInstanceForType() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8247newBuilderForType() {
                    return newBuilder();
                }

                /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8249toBuilder() {
                    return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
                }

                private PresetResources() {
                    this.memoizedIsInitialized = (byte) -1;
                    this.friendlyNames_ = Collections.EMPTY_LIST;
                }

                public static PresetResources parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                    return (PresetResources) PARSER.b(jVar, zVar);
                }

                public static PresetResources parseFrom(byte[] bArr) throws n0 {
                    return (PresetResources) PARSER.a(bArr);
                }

                public static PresetResources parseFrom(byte[] bArr, z zVar) throws n0 {
                    return (PresetResources) PARSER.m(bArr, zVar);
                }

                public static PresetResources parseFrom(InputStream inputStream) throws IOException {
                    return k0.E(PARSER, inputStream);
                }

                public static PresetResources parseFrom(InputStream inputStream, z zVar) throws IOException {
                    return k0.F(PARSER, inputStream, zVar);
                }

                public static PresetResources parseFrom(com.google.protobuf.k kVar) throws IOException {
                    return k0.C(PARSER, kVar);
                }

                public static PresetResources parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    return k0.D(PARSER, kVar, zVar);
                }
            }

            public interface PresetResourcesOrBuilder extends n1 {
                /* synthetic */ List findInitializationErrors();

                /* synthetic */ Map getAllFields();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* synthetic */ h1 mo8245getDefaultInstanceForType();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* bridge */ /* synthetic */ default k1 mo8245getDefaultInstanceForType() {
                    return super.getDefaultInstanceForType();
                }

                /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

                /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

                Resources.Label getFriendlyNames(int i);

                int getFriendlyNamesCount();

                List<Resources.Label> getFriendlyNamesList();

                Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i);

                List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList();

                /* synthetic */ String getInitializationErrorString();

                /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

                /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

                /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

                /* synthetic */ x2 getUnknownFields();

                /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

                /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

                /* synthetic */ boolean isInitialized();
            }

            class a extends com.google.protobuf.c<Presets> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public Presets j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = Presets.newBuilder();
                    try {
                        builderNewBuilder.m8234mergeFrom(kVar, zVar);
                        return builderNewBuilder.m8213buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m8213buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m8213buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m8213buildPartial());
                    }
                }
            }

            public static Presets getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m8207toBuilder();
            }

            public static Presets parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static Presets parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (Presets) PARSER.i(byteBuffer);
            }

            public static y1<Presets> parser() {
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
                if (!(obj instanceof Presets)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                Presets presets = (Presets) obj;
                if (hasRangeValue() != presets.hasRangeValue()) {
                    return false;
                }
                if ((!hasRangeValue() || getRangeValue().equals(presets.getRangeValue())) && hasPresetResources() == presets.hasPresetResources()) {
                    return (!hasPresetResources() || getPresetResources().equals(presets.getPresetResources())) && getUnknownFields().equals(presets.getUnknownFields());
                }
                return false;
            }

            public y1<Presets> getParserForType() {
                return PARSER;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public PresetResources getPresetResources() {
                PresetResources presetResources = this.presetResources_;
                return presetResources == null ? PresetResources.getDefaultInstance() : presetResources;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public PresetResourcesOrBuilder getPresetResourcesOrBuilder() {
                return getPresetResources();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public NumberOuterClass.Number getRangeValue() {
                NumberOuterClass.Number number = this.rangeValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder() {
                return getRangeValue();
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iG = this.rangeValue_ != null ? com.google.protobuf.m.G(1, getRangeValue()) : 0;
                if (this.presetResources_ != null) {
                    iG += com.google.protobuf.m.G(2, getPresetResources());
                }
                int serializedSize = iG + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public boolean hasPresetResources() {
                return this.presetResources_ != null;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            public boolean hasRangeValue() {
                return this.rangeValue_ != null;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (hasRangeValue()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getRangeValue().hashCode();
                }
                if (hasPresetResources()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getPresetResources().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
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
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_fieldAccessorTable.d(Presets.class, Builder.class);
            }

            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if (this.rangeValue_ != null) {
                    mVar.J0(1, getRangeValue());
                }
                if (this.presetResources_ != null) {
                    mVar.J0(2, getPresetResources());
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new Presets();
            }

            public static final class Builder extends k0.b<Builder> implements PresetsOrBuilder {
                private l2<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> presetResourcesBuilder_;
                private PresetResources presetResources_;
                private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> rangeValueBuilder_;
                private NumberOuterClass.Number rangeValue_;

                private l2<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> C() {
                    if (this.presetResourcesBuilder_ == null) {
                        this.presetResourcesBuilder_ = new l2<>(getPresetResources(), p(), w());
                        this.presetResources_ = null;
                    }
                    return this.presetResourcesBuilder_;
                }

                private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> E() {
                    if (this.rangeValueBuilder_ == null) {
                        this.rangeValueBuilder_ = new l2<>(getRangeValue(), p(), w());
                        this.rangeValue_ = null;
                    }
                    return this.rangeValueBuilder_;
                }

                public static final com.google.protobuf.q.b getDescriptor() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_descriptor;
                }

                public Builder clearPresetResources() {
                    if (this.presetResourcesBuilder_ == null) {
                        this.presetResources_ = null;
                        z();
                        return this;
                    }
                    this.presetResources_ = null;
                    this.presetResourcesBuilder_ = null;
                    return this;
                }

                public Builder clearRangeValue() {
                    if (this.rangeValueBuilder_ == null) {
                        this.rangeValue_ = null;
                        z();
                        return this;
                    }
                    this.rangeValue_ = null;
                    this.rangeValueBuilder_ = null;
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public com.google.protobuf.q.b getDescriptorForType() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public PresetResources getPresetResources() {
                    l2<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> l2Var = this.presetResourcesBuilder_;
                    if (l2Var != null) {
                        return l2Var.f();
                    }
                    PresetResources presetResources = this.presetResources_;
                    return presetResources == null ? PresetResources.getDefaultInstance() : presetResources;
                }

                public PresetResources.Builder getPresetResourcesBuilder() {
                    z();
                    return C().e();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public PresetResourcesOrBuilder getPresetResourcesOrBuilder() {
                    l2<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> l2Var = this.presetResourcesBuilder_;
                    if (l2Var != null) {
                        return (PresetResourcesOrBuilder) l2Var.g();
                    }
                    PresetResources presetResources = this.presetResources_;
                    return presetResources == null ? PresetResources.getDefaultInstance() : presetResources;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public NumberOuterClass.Number getRangeValue() {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                    if (l2Var != null) {
                        return l2Var.f();
                    }
                    NumberOuterClass.Number number = this.rangeValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                public NumberOuterClass.Number.Builder getRangeValueBuilder() {
                    z();
                    return E().e();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder() {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                    if (l2Var != null) {
                        return (NumberOuterClass.NumberOrBuilder) l2Var.g();
                    }
                    NumberOuterClass.Number number = this.rangeValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public boolean hasPresetResources() {
                    return (this.presetResourcesBuilder_ == null && this.presetResources_ == null) ? false : true;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public boolean hasRangeValue() {
                    return (this.rangeValueBuilder_ == null && this.rangeValue_ == null) ? false : true;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergePresetResources(PresetResources presetResources) {
                    l2<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> l2Var = this.presetResourcesBuilder_;
                    if (l2Var != null) {
                        l2Var.h(presetResources);
                        return this;
                    }
                    PresetResources presetResources2 = this.presetResources_;
                    if (presetResources2 != null) {
                        this.presetResources_ = PresetResources.newBuilder(presetResources2).mergeFrom(presetResources).m8255buildPartial();
                    } else {
                        this.presetResources_ = presetResources;
                    }
                    z();
                    return this;
                }

                public Builder mergeRangeValue(NumberOuterClass.Number number) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                    if (l2Var != null) {
                        l2Var.h(number);
                        return this;
                    }
                    NumberOuterClass.Number number2 = this.rangeValue_;
                    if (number2 != null) {
                        this.rangeValue_ = NumberOuterClass.Number.newBuilder(number2).mergeFrom(number).m8829buildPartial();
                    } else {
                        this.rangeValue_ = number;
                    }
                    z();
                    return this;
                }

                protected k0.g r() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_fieldAccessorTable.d(Presets.class, Builder.class);
                }

                public Builder setPresetResources(PresetResources presetResources) {
                    l2<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> l2Var = this.presetResourcesBuilder_;
                    if (l2Var != null) {
                        l2Var.j(presetResources);
                        return this;
                    }
                    presetResources.getClass();
                    this.presetResources_ = presetResources;
                    z();
                    return this;
                }

                public Builder setRangeValue(NumberOuterClass.Number number) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                    if (l2Var != null) {
                        l2Var.j(number);
                        return this;
                    }
                    number.getClass();
                    this.rangeValue_ = number;
                    z();
                    return this;
                }

                private Builder() {
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8209addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Presets m8211build() throws v2 {
                    Presets presetsM8213buildPartial = m8213buildPartial();
                    if (presetsM8213buildPartial.isInitialized()) {
                        return presetsM8213buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(presetsM8213buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Presets m8213buildPartial() {
                    Presets presets = new Presets(this);
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                    if (l2Var == null) {
                        presets.rangeValue_ = this.rangeValue_;
                    } else {
                        presets.rangeValue_ = l2Var.b();
                    }
                    l2<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> l2Var2 = this.presetResourcesBuilder_;
                    if (l2Var2 == null) {
                        presets.presetResources_ = this.presetResources_;
                    } else {
                        presets.presetResources_ = l2Var2.b();
                    }
                    y();
                    return presets;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8219clearField(com.google.protobuf.q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Presets mo8203getDefaultInstanceForType() {
                    return Presets.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8239setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8241setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m8243setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8222clearOneof(com.google.protobuf.q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m8237mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8217clear() {
                    super.clear();
                    if (this.rangeValueBuilder_ == null) {
                        this.rangeValue_ = null;
                    } else {
                        this.rangeValue_ = null;
                        this.rangeValueBuilder_ = null;
                    }
                    if (this.presetResourcesBuilder_ == null) {
                        this.presetResources_ = null;
                        return this;
                    }
                    this.presetResources_ = null;
                    this.presetResourcesBuilder_ = null;
                    return this;
                }

                public Builder setPresetResources(PresetResources.Builder builder) {
                    l2<PresetResources, PresetResources.Builder, PresetResourcesOrBuilder> l2Var = this.presetResourcesBuilder_;
                    if (l2Var == null) {
                        this.presetResources_ = builder.m8253build();
                        z();
                        return this;
                    }
                    l2Var.j(builder.m8253build());
                    return this;
                }

                public Builder setRangeValue(NumberOuterClass.Number.Builder builder) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                    if (l2Var == null) {
                        this.rangeValue_ = builder.m8827build();
                        z();
                        return this;
                    }
                    l2Var.j(builder.m8827build());
                    return this;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8228clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8232mergeFrom(h1 h1Var) {
                    if (h1Var instanceof Presets) {
                        return mergeFrom((Presets) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(Presets presets) {
                    if (presets == Presets.getDefaultInstance()) {
                        return this;
                    }
                    if (presets.hasRangeValue()) {
                        mergeRangeValue(presets.getRangeValue());
                    }
                    if (presets.hasPresetResources()) {
                        mergePresetResources(presets.getPresetResources());
                    }
                    m8237mergeUnknownFields(presets.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8234mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 10) {
                                        kVar.C(E().e(), zVar);
                                    } else if (iL != 18) {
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

            private Presets(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(Presets presets) {
                return DEFAULT_INSTANCE.m8207toBuilder().mergeFrom(presets);
            }

            public static Presets parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (Presets) PARSER.l(byteBuffer, zVar);
            }

            public static Presets parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static Presets parseFrom(com.google.protobuf.j jVar) throws n0 {
                return (Presets) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.PresetsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public Presets mo8203getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8205newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8207toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private Presets() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Presets parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                return (Presets) PARSER.b(jVar, zVar);
            }

            public static Presets parseFrom(byte[] bArr) throws n0 {
                return (Presets) PARSER.a(bArr);
            }

            public static Presets parseFrom(byte[] bArr, z zVar) throws n0 {
                return (Presets) PARSER.m(bArr, zVar);
            }

            public static Presets parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static Presets parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static Presets parseFrom(com.google.protobuf.k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static Presets parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface PresetsOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo8203getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo8203getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

            /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

            Presets.PresetResources getPresetResources();

            Presets.PresetResourcesOrBuilder getPresetResourcesOrBuilder();

            NumberOuterClass.Number getRangeValue();

            NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder();

            /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

            /* synthetic */ x2 getUnknownFields();

            /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

            /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

            boolean hasPresetResources();

            boolean hasRangeValue();

            /* synthetic */ boolean isInitialized();
        }

        public static final class SupportedRange extends k0 implements SupportedRangeOrBuilder {
            public static final int MAXIMUMVALUE_FIELD_NUMBER = 2;
            public static final int MINIMUMVALUE_FIELD_NUMBER = 1;
            public static final int PRECISION_FIELD_NUMBER = 3;
            private static final long serialVersionUID = 0;
            private NumberOuterClass.Number maximumValue_;
            private byte memoizedIsInitialized;
            private NumberOuterClass.Number minimumValue_;
            private NumberOuterClass.Number precision_;
            private static final SupportedRange DEFAULT_INSTANCE = new SupportedRange();
            private static final y1<SupportedRange> PARSER = new a();

            class a extends com.google.protobuf.c<SupportedRange> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public SupportedRange j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = SupportedRange.newBuilder();
                    try {
                        builderNewBuilder.m8318mergeFrom(kVar, zVar);
                        return builderNewBuilder.m8297buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m8297buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m8297buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m8297buildPartial());
                    }
                }
            }

            public static SupportedRange getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m8291toBuilder();
            }

            public static SupportedRange parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static SupportedRange parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (SupportedRange) PARSER.i(byteBuffer);
            }

            public static y1<SupportedRange> parser() {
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
                if (!(obj instanceof SupportedRange)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                SupportedRange supportedRange = (SupportedRange) obj;
                if (hasMinimumValue() != supportedRange.hasMinimumValue()) {
                    return false;
                }
                if ((hasMinimumValue() && !getMinimumValue().equals(supportedRange.getMinimumValue())) || hasMaximumValue() != supportedRange.hasMaximumValue()) {
                    return false;
                }
                if ((!hasMaximumValue() || getMaximumValue().equals(supportedRange.getMaximumValue())) && hasPrecision() == supportedRange.hasPrecision()) {
                    return (!hasPrecision() || getPrecision().equals(supportedRange.getPrecision())) && getUnknownFields().equals(supportedRange.getUnknownFields());
                }
                return false;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.Number getMaximumValue() {
                NumberOuterClass.Number number = this.maximumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder() {
                return getMaximumValue();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.Number getMinimumValue() {
                NumberOuterClass.Number number = this.minimumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder() {
                return getMinimumValue();
            }

            public y1<SupportedRange> getParserForType() {
                return PARSER;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.Number getPrecision() {
                NumberOuterClass.Number number = this.precision_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public NumberOuterClass.NumberOrBuilder getPrecisionOrBuilder() {
                return getPrecision();
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iG = this.minimumValue_ != null ? com.google.protobuf.m.G(1, getMinimumValue()) : 0;
                if (this.maximumValue_ != null) {
                    iG += com.google.protobuf.m.G(2, getMaximumValue());
                }
                if (this.precision_ != null) {
                    iG += com.google.protobuf.m.G(3, getPrecision());
                }
                int serializedSize = iG + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public boolean hasMaximumValue() {
                return this.maximumValue_ != null;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public boolean hasMinimumValue() {
                return this.minimumValue_ != null;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            public boolean hasPrecision() {
                return this.precision_ != null;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (hasMinimumValue()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getMinimumValue().hashCode();
                }
                if (hasMaximumValue()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getMaximumValue().hashCode();
                }
                if (hasPrecision()) {
                    iHashCode = (((iHashCode * 37) + 3) * 53) + getPrecision().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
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
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_fieldAccessorTable.d(SupportedRange.class, Builder.class);
            }

            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if (this.minimumValue_ != null) {
                    mVar.J0(1, getMinimumValue());
                }
                if (this.maximumValue_ != null) {
                    mVar.J0(2, getMaximumValue());
                }
                if (this.precision_ != null) {
                    mVar.J0(3, getPrecision());
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new SupportedRange();
            }

            public static final class Builder extends k0.b<Builder> implements SupportedRangeOrBuilder {
                private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> maximumValueBuilder_;
                private NumberOuterClass.Number maximumValue_;
                private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> minimumValueBuilder_;
                private NumberOuterClass.Number minimumValue_;
                private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> precisionBuilder_;
                private NumberOuterClass.Number precision_;

                private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> C() {
                    if (this.maximumValueBuilder_ == null) {
                        this.maximumValueBuilder_ = new l2<>(getMaximumValue(), p(), w());
                        this.maximumValue_ = null;
                    }
                    return this.maximumValueBuilder_;
                }

                private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> E() {
                    if (this.minimumValueBuilder_ == null) {
                        this.minimumValueBuilder_ = new l2<>(getMinimumValue(), p(), w());
                        this.minimumValue_ = null;
                    }
                    return this.minimumValueBuilder_;
                }

                private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> F() {
                    if (this.precisionBuilder_ == null) {
                        this.precisionBuilder_ = new l2<>(getPrecision(), p(), w());
                        this.precision_ = null;
                    }
                    return this.precisionBuilder_;
                }

                public static final com.google.protobuf.q.b getDescriptor() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_descriptor;
                }

                public Builder clearMaximumValue() {
                    if (this.maximumValueBuilder_ == null) {
                        this.maximumValue_ = null;
                        z();
                        return this;
                    }
                    this.maximumValue_ = null;
                    this.maximumValueBuilder_ = null;
                    return this;
                }

                public Builder clearMinimumValue() {
                    if (this.minimumValueBuilder_ == null) {
                        this.minimumValue_ = null;
                        z();
                        return this;
                    }
                    this.minimumValue_ = null;
                    this.minimumValueBuilder_ = null;
                    return this;
                }

                public Builder clearPrecision() {
                    if (this.precisionBuilder_ == null) {
                        this.precision_ = null;
                        z();
                        return this;
                    }
                    this.precision_ = null;
                    this.precisionBuilder_ = null;
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public com.google.protobuf.q.b getDescriptorForType() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.Number getMaximumValue() {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                    if (l2Var != null) {
                        return l2Var.f();
                    }
                    NumberOuterClass.Number number = this.maximumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                public NumberOuterClass.Number.Builder getMaximumValueBuilder() {
                    z();
                    return C().e();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder() {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                    if (l2Var != null) {
                        return (NumberOuterClass.NumberOrBuilder) l2Var.g();
                    }
                    NumberOuterClass.Number number = this.maximumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.Number getMinimumValue() {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                    if (l2Var != null) {
                        return l2Var.f();
                    }
                    NumberOuterClass.Number number = this.minimumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                public NumberOuterClass.Number.Builder getMinimumValueBuilder() {
                    z();
                    return E().e();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder() {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                    if (l2Var != null) {
                        return (NumberOuterClass.NumberOrBuilder) l2Var.g();
                    }
                    NumberOuterClass.Number number = this.minimumValue_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.Number getPrecision() {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.precisionBuilder_;
                    if (l2Var != null) {
                        return l2Var.f();
                    }
                    NumberOuterClass.Number number = this.precision_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                public NumberOuterClass.Number.Builder getPrecisionBuilder() {
                    z();
                    return F().e();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public NumberOuterClass.NumberOrBuilder getPrecisionOrBuilder() {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.precisionBuilder_;
                    if (l2Var != null) {
                        return (NumberOuterClass.NumberOrBuilder) l2Var.g();
                    }
                    NumberOuterClass.Number number = this.precision_;
                    return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public boolean hasMaximumValue() {
                    return (this.maximumValueBuilder_ == null && this.maximumValue_ == null) ? false : true;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public boolean hasMinimumValue() {
                    return (this.minimumValueBuilder_ == null && this.minimumValue_ == null) ? false : true;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public boolean hasPrecision() {
                    return (this.precisionBuilder_ == null && this.precision_ == null) ? false : true;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeMaximumValue(NumberOuterClass.Number number) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                    if (l2Var != null) {
                        l2Var.h(number);
                        return this;
                    }
                    NumberOuterClass.Number number2 = this.maximumValue_;
                    if (number2 != null) {
                        this.maximumValue_ = NumberOuterClass.Number.newBuilder(number2).mergeFrom(number).m8829buildPartial();
                    } else {
                        this.maximumValue_ = number;
                    }
                    z();
                    return this;
                }

                public Builder mergeMinimumValue(NumberOuterClass.Number number) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                    if (l2Var != null) {
                        l2Var.h(number);
                        return this;
                    }
                    NumberOuterClass.Number number2 = this.minimumValue_;
                    if (number2 != null) {
                        this.minimumValue_ = NumberOuterClass.Number.newBuilder(number2).mergeFrom(number).m8829buildPartial();
                    } else {
                        this.minimumValue_ = number;
                    }
                    z();
                    return this;
                }

                public Builder mergePrecision(NumberOuterClass.Number number) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.precisionBuilder_;
                    if (l2Var != null) {
                        l2Var.h(number);
                        return this;
                    }
                    NumberOuterClass.Number number2 = this.precision_;
                    if (number2 != null) {
                        this.precision_ = NumberOuterClass.Number.newBuilder(number2).mergeFrom(number).m8829buildPartial();
                    } else {
                        this.precision_ = number;
                    }
                    z();
                    return this;
                }

                protected k0.g r() {
                    return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_fieldAccessorTable.d(SupportedRange.class, Builder.class);
                }

                public Builder setMaximumValue(NumberOuterClass.Number number) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                    if (l2Var != null) {
                        l2Var.j(number);
                        return this;
                    }
                    number.getClass();
                    this.maximumValue_ = number;
                    z();
                    return this;
                }

                public Builder setMinimumValue(NumberOuterClass.Number number) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                    if (l2Var != null) {
                        l2Var.j(number);
                        return this;
                    }
                    number.getClass();
                    this.minimumValue_ = number;
                    z();
                    return this;
                }

                public Builder setPrecision(NumberOuterClass.Number number) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.precisionBuilder_;
                    if (l2Var != null) {
                        l2Var.j(number);
                        return this;
                    }
                    number.getClass();
                    this.precision_ = number;
                    z();
                    return this;
                }

                private Builder() {
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8293addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SupportedRange m8295build() throws v2 {
                    SupportedRange supportedRangeM8297buildPartial = m8297buildPartial();
                    if (supportedRangeM8297buildPartial.isInitialized()) {
                        return supportedRangeM8297buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(supportedRangeM8297buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SupportedRange m8297buildPartial() {
                    SupportedRange supportedRange = new SupportedRange(this);
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                    if (l2Var == null) {
                        supportedRange.minimumValue_ = this.minimumValue_;
                    } else {
                        supportedRange.minimumValue_ = l2Var.b();
                    }
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var2 = this.maximumValueBuilder_;
                    if (l2Var2 == null) {
                        supportedRange.maximumValue_ = this.maximumValue_;
                    } else {
                        supportedRange.maximumValue_ = l2Var2.b();
                    }
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var3 = this.precisionBuilder_;
                    if (l2Var3 == null) {
                        supportedRange.precision_ = this.precision_;
                    } else {
                        supportedRange.precision_ = l2Var3.b();
                    }
                    y();
                    return supportedRange;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8303clearField(com.google.protobuf.q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SupportedRange mo8287getDefaultInstanceForType() {
                    return SupportedRange.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8323setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8325setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m8327setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8306clearOneof(com.google.protobuf.q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m8321mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8301clear() {
                    super.clear();
                    if (this.minimumValueBuilder_ == null) {
                        this.minimumValue_ = null;
                    } else {
                        this.minimumValue_ = null;
                        this.minimumValueBuilder_ = null;
                    }
                    if (this.maximumValueBuilder_ == null) {
                        this.maximumValue_ = null;
                    } else {
                        this.maximumValue_ = null;
                        this.maximumValueBuilder_ = null;
                    }
                    if (this.precisionBuilder_ == null) {
                        this.precision_ = null;
                        return this;
                    }
                    this.precision_ = null;
                    this.precisionBuilder_ = null;
                    return this;
                }

                public Builder setMaximumValue(NumberOuterClass.Number.Builder builder) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                    if (l2Var == null) {
                        this.maximumValue_ = builder.m8827build();
                        z();
                        return this;
                    }
                    l2Var.j(builder.m8827build());
                    return this;
                }

                public Builder setMinimumValue(NumberOuterClass.Number.Builder builder) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                    if (l2Var == null) {
                        this.minimumValue_ = builder.m8827build();
                        z();
                        return this;
                    }
                    l2Var.j(builder.m8827build());
                    return this;
                }

                public Builder setPrecision(NumberOuterClass.Number.Builder builder) {
                    l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.precisionBuilder_;
                    if (l2Var == null) {
                        this.precision_ = builder.m8827build();
                        z();
                        return this;
                    }
                    l2Var.j(builder.m8827build());
                    return this;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8312clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8316mergeFrom(h1 h1Var) {
                    if (h1Var instanceof SupportedRange) {
                        return mergeFrom((SupportedRange) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(SupportedRange supportedRange) {
                    if (supportedRange == SupportedRange.getDefaultInstance()) {
                        return this;
                    }
                    if (supportedRange.hasMinimumValue()) {
                        mergeMinimumValue(supportedRange.getMinimumValue());
                    }
                    if (supportedRange.hasMaximumValue()) {
                        mergeMaximumValue(supportedRange.getMaximumValue());
                    }
                    if (supportedRange.hasPrecision()) {
                        mergePrecision(supportedRange.getPrecision());
                    }
                    m8321mergeUnknownFields(supportedRange.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m8318mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 10) {
                                        kVar.C(E().e(), zVar);
                                    } else if (iL == 18) {
                                        kVar.C(C().e(), zVar);
                                    } else if (iL != 26) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        kVar.C(F().e(), zVar);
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

            private SupportedRange(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(SupportedRange supportedRange) {
                return DEFAULT_INSTANCE.m8291toBuilder().mergeFrom(supportedRange);
            }

            public static SupportedRange parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (SupportedRange) PARSER.l(byteBuffer, zVar);
            }

            public static SupportedRange parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static SupportedRange parseFrom(com.google.protobuf.j jVar) throws n0 {
                return (SupportedRange) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfiguration.SupportedRangeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public SupportedRange mo8287getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8289newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8291toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private SupportedRange() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public static SupportedRange parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                return (SupportedRange) PARSER.b(jVar, zVar);
            }

            public static SupportedRange parseFrom(byte[] bArr) throws n0 {
                return (SupportedRange) PARSER.a(bArr);
            }

            public static SupportedRange parseFrom(byte[] bArr, z zVar) throws n0 {
                return (SupportedRange) PARSER.m(bArr, zVar);
            }

            public static SupportedRange parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static SupportedRange parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static SupportedRange parseFrom(com.google.protobuf.k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static SupportedRange parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface SupportedRangeOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo8287getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo8287getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

            /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            NumberOuterClass.Number getMaximumValue();

            NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder();

            NumberOuterClass.Number getMinimumValue();

            NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder();

            /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

            NumberOuterClass.Number getPrecision();

            NumberOuterClass.NumberOrBuilder getPrecisionOrBuilder();

            /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

            /* synthetic */ x2 getUnknownFields();

            /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

            boolean hasMaximumValue();

            boolean hasMinimumValue();

            /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

            boolean hasPrecision();

            /* synthetic */ boolean isInitialized();
        }

        class a extends com.google.protobuf.c<RangeConfiguration> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public RangeConfiguration j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = RangeConfiguration.newBuilder();
                try {
                    builderNewBuilder.m8192mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8171buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8171buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8171buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8171buildPartial());
                }
            }
        }

        public static RangeConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8165toBuilder();
        }

        public static RangeConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static RangeConfiguration parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (RangeConfiguration) PARSER.i(byteBuffer);
        }

        public static y1<RangeConfiguration> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RangeConfiguration)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            RangeConfiguration rangeConfiguration = (RangeConfiguration) obj;
            if (hasSupportedRange() != rangeConfiguration.hasSupportedRange()) {
                return false;
            }
            return (!hasSupportedRange() || getSupportedRange().equals(rangeConfiguration.getSupportedRange())) && getPresetsList().equals(rangeConfiguration.getPresetsList()) && getUnknownFields().equals(rangeConfiguration.getUnknownFields());
        }

        public y1<RangeConfiguration> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public Presets getPresets(int i) {
            return this.presets_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public int getPresetsCount() {
            return this.presets_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public List<Presets> getPresetsList() {
            return this.presets_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public PresetsOrBuilder getPresetsOrBuilder(int i) {
            return this.presets_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public List<? extends PresetsOrBuilder> getPresetsOrBuilderList() {
            return this.presets_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = this.supportedRange_ != null ? com.google.protobuf.m.G(1, getSupportedRange()) : 0;
            for (int i2 = 0; i2 < this.presets_.size(); i2++) {
                iG += com.google.protobuf.m.G(2, this.presets_.get(i2));
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public SupportedRange getSupportedRange() {
            SupportedRange supportedRange = this.supportedRange_;
            return supportedRange == null ? SupportedRange.getDefaultInstance() : supportedRange;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public SupportedRangeOrBuilder getSupportedRangeOrBuilder() {
            return getSupportedRange();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        public boolean hasSupportedRange() {
            return this.supportedRange_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasSupportedRange()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getSupportedRange().hashCode();
            }
            if (getPresetsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getPresetsList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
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
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_fieldAccessorTable.d(RangeConfiguration.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.supportedRange_ != null) {
                mVar.J0(1, getSupportedRange());
            }
            for (int i = 0; i < this.presets_.size(); i++) {
                mVar.J0(2, this.presets_.get(i));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new RangeConfiguration();
        }

        public static final class Builder extends k0.b<Builder> implements RangeConfigurationOrBuilder {
            private int bitField0_;
            private g2<Presets, Presets.Builder, PresetsOrBuilder> presetsBuilder_;
            private List<Presets> presets_;
            private l2<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> supportedRangeBuilder_;
            private SupportedRange supportedRange_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.presets_ = new ArrayList(this.presets_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<Presets, Presets.Builder, PresetsOrBuilder> E() {
                if (this.presetsBuilder_ == null) {
                    this.presetsBuilder_ = new g2<>(this.presets_, (this.bitField0_ & 1) != 0, p(), w());
                    this.presets_ = null;
                }
                return this.presetsBuilder_;
            }

            private l2<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> F() {
                if (this.supportedRangeBuilder_ == null) {
                    this.supportedRangeBuilder_ = new l2<>(getSupportedRange(), p(), w());
                    this.supportedRange_ = null;
                }
                return this.supportedRangeBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_descriptor;
            }

            public Builder addAllPresets(Iterable<? extends Presets> iterable) {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.presets_);
                z();
                return this;
            }

            public Builder addPresets(Presets presets) {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                if (g2Var != null) {
                    g2Var.f(presets);
                    return this;
                }
                presets.getClass();
                C();
                this.presets_.add(presets);
                z();
                return this;
            }

            public Presets.Builder addPresetsBuilder() {
                return E().d(Presets.getDefaultInstance());
            }

            public Builder clearPresets() {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.presets_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            public Builder clearSupportedRange() {
                if (this.supportedRangeBuilder_ == null) {
                    this.supportedRange_ = null;
                    z();
                    return this;
                }
                this.supportedRange_ = null;
                this.supportedRangeBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public Presets getPresets(int i) {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                return g2Var == null ? this.presets_.get(i) : g2Var.o(i);
            }

            public Presets.Builder getPresetsBuilder(int i) {
                return E().l(i);
            }

            public List<Presets.Builder> getPresetsBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public int getPresetsCount() {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                return g2Var == null ? this.presets_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public List<Presets> getPresetsList() {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.presets_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public PresetsOrBuilder getPresetsOrBuilder(int i) {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                return g2Var == null ? this.presets_.get(i) : (PresetsOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public List<? extends PresetsOrBuilder> getPresetsOrBuilderList() {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.presets_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public SupportedRange getSupportedRange() {
                l2<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> l2Var = this.supportedRangeBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                SupportedRange supportedRange = this.supportedRange_;
                return supportedRange == null ? SupportedRange.getDefaultInstance() : supportedRange;
            }

            public SupportedRange.Builder getSupportedRangeBuilder() {
                z();
                return F().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public SupportedRangeOrBuilder getSupportedRangeOrBuilder() {
                l2<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> l2Var = this.supportedRangeBuilder_;
                if (l2Var != null) {
                    return (SupportedRangeOrBuilder) l2Var.g();
                }
                SupportedRange supportedRange = this.supportedRange_;
                return supportedRange == null ? SupportedRange.getDefaultInstance() : supportedRange;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public boolean hasSupportedRange() {
                return (this.supportedRangeBuilder_ == null && this.supportedRange_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeSupportedRange(SupportedRange supportedRange) {
                l2<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> l2Var = this.supportedRangeBuilder_;
                if (l2Var != null) {
                    l2Var.h(supportedRange);
                    return this;
                }
                SupportedRange supportedRange2 = this.supportedRange_;
                if (supportedRange2 != null) {
                    this.supportedRange_ = SupportedRange.newBuilder(supportedRange2).mergeFrom(supportedRange).m8297buildPartial();
                } else {
                    this.supportedRange_ = supportedRange;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_fieldAccessorTable.d(RangeConfiguration.class, Builder.class);
            }

            public Builder removePresets(int i) {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.presets_.remove(i);
                z();
                return this;
            }

            public Builder setPresets(int i, Presets presets) {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, presets);
                    return this;
                }
                presets.getClass();
                C();
                this.presets_.set(i, presets);
                z();
                return this;
            }

            public Builder setSupportedRange(SupportedRange supportedRange) {
                l2<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> l2Var = this.supportedRangeBuilder_;
                if (l2Var != null) {
                    l2Var.j(supportedRange);
                    return this;
                }
                supportedRange.getClass();
                this.supportedRange_ = supportedRange;
                z();
                return this;
            }

            private Builder() {
                this.presets_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8167addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RangeConfiguration m8169build() throws v2 {
                RangeConfiguration rangeConfigurationM8171buildPartial = m8171buildPartial();
                if (rangeConfigurationM8171buildPartial.isInitialized()) {
                    return rangeConfigurationM8171buildPartial;
                }
                throw com.google.protobuf.a.a.k(rangeConfigurationM8171buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RangeConfiguration m8171buildPartial() {
                RangeConfiguration rangeConfiguration = new RangeConfiguration(this);
                l2<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> l2Var = this.supportedRangeBuilder_;
                if (l2Var == null) {
                    rangeConfiguration.supportedRange_ = this.supportedRange_;
                } else {
                    rangeConfiguration.supportedRange_ = l2Var.b();
                }
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                if (g2Var == null) {
                    if ((this.bitField0_ & 1) != 0) {
                        this.presets_ = Collections.unmodifiableList(this.presets_);
                        this.bitField0_ &= -2;
                    }
                    rangeConfiguration.presets_ = this.presets_;
                } else {
                    rangeConfiguration.presets_ = g2Var.g();
                }
                y();
                return rangeConfiguration;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8177clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RangeConfiguration mo8161getDefaultInstanceForType() {
                return RangeConfiguration.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8197setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8199setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8201setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public Presets.Builder addPresetsBuilder(int i) {
                return E().c(i, Presets.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8180clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8195mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.presets_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8175clear() {
                super.clear();
                if (this.supportedRangeBuilder_ == null) {
                    this.supportedRange_ = null;
                } else {
                    this.supportedRange_ = null;
                    this.supportedRangeBuilder_ = null;
                }
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                if (g2Var == null) {
                    this.presets_ = Collections.EMPTY_LIST;
                } else {
                    this.presets_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder setSupportedRange(SupportedRange.Builder builder) {
                l2<SupportedRange, SupportedRange.Builder, SupportedRangeOrBuilder> l2Var = this.supportedRangeBuilder_;
                if (l2Var == null) {
                    this.supportedRange_ = builder.m8295build();
                    z();
                    return this;
                }
                l2Var.j(builder.m8295build());
                return this;
            }

            public Builder addPresets(int i, Presets presets) {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                if (g2Var == null) {
                    presets.getClass();
                    C();
                    this.presets_.add(i, presets);
                    z();
                    return this;
                }
                g2Var.e(i, presets);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8186clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8190mergeFrom(h1 h1Var) {
                if (h1Var instanceof RangeConfiguration) {
                    return mergeFrom((RangeConfiguration) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setPresets(int i, Presets.Builder builder) {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                if (g2Var == null) {
                    C();
                    this.presets_.set(i, builder.m8211build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m8211build());
                return this;
            }

            public Builder mergeFrom(RangeConfiguration rangeConfiguration) {
                if (rangeConfiguration == RangeConfiguration.getDefaultInstance()) {
                    return this;
                }
                if (rangeConfiguration.hasSupportedRange()) {
                    mergeSupportedRange(rangeConfiguration.getSupportedRange());
                }
                if (this.presetsBuilder_ == null) {
                    if (!rangeConfiguration.presets_.isEmpty()) {
                        if (this.presets_.isEmpty()) {
                            this.presets_ = rangeConfiguration.presets_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.presets_.addAll(rangeConfiguration.presets_);
                        }
                        z();
                    }
                } else if (!rangeConfiguration.presets_.isEmpty()) {
                    if (this.presetsBuilder_.u()) {
                        this.presetsBuilder_.i();
                        this.presetsBuilder_ = null;
                        this.presets_ = rangeConfiguration.presets_;
                        this.bitField0_ &= -2;
                        this.presetsBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.presetsBuilder_.b(rangeConfiguration.presets_);
                    }
                }
                m8195mergeUnknownFields(rangeConfiguration.getUnknownFields());
                z();
                return this;
            }

            public Builder addPresets(Presets.Builder builder) {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                if (g2Var == null) {
                    C();
                    this.presets_.add(builder.m8211build());
                    z();
                    return this;
                }
                g2Var.f(builder.m8211build());
                return this;
            }

            public Builder addPresets(int i, Presets.Builder builder) {
                g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                if (g2Var == null) {
                    C();
                    this.presets_.add(i, builder.m8211build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m8211build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8192mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(F().e(), zVar);
                                } else if (iL != 18) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    Presets presetsB = kVar.B(Presets.parser(), zVar);
                                    g2<Presets, Presets.Builder, PresetsOrBuilder> g2Var = this.presetsBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.presets_.add(presetsB);
                                    } else {
                                        g2Var.f(presetsB);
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

        private RangeConfiguration(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(RangeConfiguration rangeConfiguration) {
            return DEFAULT_INSTANCE.m8165toBuilder().mergeFrom(rangeConfiguration);
        }

        public static RangeConfiguration parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (RangeConfiguration) PARSER.l(byteBuffer, zVar);
        }

        public static RangeConfiguration parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static RangeConfiguration parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (RangeConfiguration) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeConfigurationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public RangeConfiguration mo8161getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8163newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8165toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private RangeConfiguration() {
            this.memoizedIsInitialized = (byte) -1;
            this.presets_ = Collections.EMPTY_LIST;
        }

        public static RangeConfiguration parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (RangeConfiguration) PARSER.b(jVar, zVar);
        }

        public static RangeConfiguration parseFrom(byte[] bArr) throws n0 {
            return (RangeConfiguration) PARSER.a(bArr);
        }

        public static RangeConfiguration parseFrom(byte[] bArr, z zVar) throws n0 {
            return (RangeConfiguration) PARSER.m(bArr, zVar);
        }

        public static RangeConfiguration parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static RangeConfiguration parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static RangeConfiguration parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static RangeConfiguration parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface RangeConfigurationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8161getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8161getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        RangeConfiguration.Presets getPresets(int i);

        int getPresetsCount();

        List<RangeConfiguration.Presets> getPresetsList();

        RangeConfiguration.PresetsOrBuilder getPresetsOrBuilder(int i);

        List<? extends RangeConfiguration.PresetsOrBuilder> getPresetsOrBuilderList();

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        RangeConfiguration.SupportedRange getSupportedRange();

        RangeConfiguration.SupportedRangeOrBuilder getSupportedRangeOrBuilder();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        boolean hasSupportedRange();

        /* synthetic */ boolean isInitialized();
    }

    public static final class RangeValue extends k0 implements RangeValueOrBuilder {
        private static final RangeValue DEFAULT_INSTANCE = new RangeValue();
        private static final y1<RangeValue> PARSER = new a();
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private NumberOuterClass.Number value_;

        class a extends com.google.protobuf.c<RangeValue> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public RangeValue j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = RangeValue.newBuilder();
                try {
                    builderNewBuilder.m8360mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8339buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8339buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8339buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8339buildPartial());
                }
            }
        }

        public static RangeValue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8333toBuilder();
        }

        public static RangeValue parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static RangeValue parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (RangeValue) PARSER.i(byteBuffer);
        }

        public static y1<RangeValue> parser() {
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
            if (!(obj instanceof RangeValue)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            RangeValue rangeValue = (RangeValue) obj;
            if (hasValue() != rangeValue.hasValue()) {
                return false;
            }
            return (!hasValue() || getValue().equals(rangeValue.getValue())) && getUnknownFields().equals(rangeValue.getUnknownFields());
        }

        public y1<RangeValue> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
        public NumberOuterClass.Number getValue() {
            NumberOuterClass.Number number = this.value_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
        public NumberOuterClass.NumberOrBuilder getValueOrBuilder() {
            return getValue();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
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
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_fieldAccessorTable.d(RangeValue.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.value_ != null) {
                mVar.J0(1, getValue());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new RangeValue();
        }

        public static final class Builder extends k0.b<Builder> implements RangeValueOrBuilder {
            private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> valueBuilder_;
            private NumberOuterClass.Number value_;

            private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> C() {
                if (this.valueBuilder_ == null) {
                    this.valueBuilder_ = new l2<>(getValue(), p(), w());
                    this.value_ = null;
                }
                return this.valueBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_descriptor;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
            public NumberOuterClass.Number getValue() {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                NumberOuterClass.Number number = this.value_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            public NumberOuterClass.Number.Builder getValueBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
            public NumberOuterClass.NumberOrBuilder getValueOrBuilder() {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var != null) {
                    return (NumberOuterClass.NumberOrBuilder) l2Var.g();
                }
                NumberOuterClass.Number number = this.value_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
            public boolean hasValue() {
                return (this.valueBuilder_ == null && this.value_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeValue(NumberOuterClass.Number number) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var != null) {
                    l2Var.h(number);
                    return this;
                }
                NumberOuterClass.Number number2 = this.value_;
                if (number2 != null) {
                    this.value_ = NumberOuterClass.Number.newBuilder(number2).mergeFrom(number).m8829buildPartial();
                } else {
                    this.value_ = number;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_fieldAccessorTable.d(RangeValue.class, Builder.class);
            }

            public Builder setValue(NumberOuterClass.Number number) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var != null) {
                    l2Var.j(number);
                    return this;
                }
                number.getClass();
                this.value_ = number;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8335addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RangeValue m8337build() throws v2 {
                RangeValue rangeValueM8339buildPartial = m8339buildPartial();
                if (rangeValueM8339buildPartial.isInitialized()) {
                    return rangeValueM8339buildPartial;
                }
                throw com.google.protobuf.a.a.k(rangeValueM8339buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RangeValue m8339buildPartial() {
                RangeValue rangeValue = new RangeValue(this);
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var == null) {
                    rangeValue.value_ = this.value_;
                } else {
                    rangeValue.value_ = l2Var.b();
                }
                y();
                return rangeValue;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8345clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RangeValue mo8329getDefaultInstanceForType() {
                return RangeValue.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8365setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8367setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8369setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8348clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8363mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8343clear() {
                super.clear();
                if (this.valueBuilder_ == null) {
                    this.value_ = null;
                    return this;
                }
                this.value_ = null;
                this.valueBuilder_ = null;
                return this;
            }

            public Builder setValue(NumberOuterClass.Number.Builder builder) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.valueBuilder_;
                if (l2Var == null) {
                    this.value_ = builder.m8827build();
                    z();
                    return this;
                }
                l2Var.j(builder.m8827build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8354clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8358mergeFrom(h1 h1Var) {
                if (h1Var instanceof RangeValue) {
                    return mergeFrom((RangeValue) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(RangeValue rangeValue) {
                if (rangeValue == RangeValue.getDefaultInstance()) {
                    return this;
                }
                if (rangeValue.hasValue()) {
                    mergeValue(rangeValue.getValue());
                }
                m8363mergeUnknownFields(rangeValue.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8360mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

        private RangeValue(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(RangeValue rangeValue) {
            return DEFAULT_INSTANCE.m8333toBuilder().mergeFrom(rangeValue);
        }

        public static RangeValue parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (RangeValue) PARSER.l(byteBuffer, zVar);
        }

        public static RangeValue parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static RangeValue parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (RangeValue) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.RangeValueOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public RangeValue mo8329getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8331newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8333toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private RangeValue() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static RangeValue parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (RangeValue) PARSER.b(jVar, zVar);
        }

        public static RangeValue parseFrom(byte[] bArr) throws n0 {
            return (RangeValue) PARSER.a(bArr);
        }

        public static RangeValue parseFrom(byte[] bArr, z zVar) throws n0 {
            return (RangeValue) PARSER.m(bArr, zVar);
        }

        public static RangeValue parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static RangeValue parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static RangeValue parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static RangeValue parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface RangeValueOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8329getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8329getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        NumberOuterClass.Number getValue();

        NumberOuterClass.NumberOrBuilder getValueOrBuilder();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        boolean hasValue();

        /* synthetic */ boolean isInitialized();
    }

    public static final class SetRangeValue extends k0 implements SetRangeValueOrBuilder {
        private static final SetRangeValue DEFAULT_INSTANCE = new SetRangeValue();
        private static final y1<SetRangeValue> PARSER = new a();
        public static final int RANGEVALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private NumberOuterClass.Number rangeValue_;

        class a extends com.google.protobuf.c<SetRangeValue> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SetRangeValue j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SetRangeValue.newBuilder();
                try {
                    builderNewBuilder.m8402mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8381buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8381buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8381buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8381buildPartial());
                }
            }
        }

        public static SetRangeValue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8375toBuilder();
        }

        public static SetRangeValue parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SetRangeValue parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SetRangeValue) PARSER.i(byteBuffer);
        }

        public static y1<SetRangeValue> parser() {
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
            if (!(obj instanceof SetRangeValue)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SetRangeValue setRangeValue = (SetRangeValue) obj;
            if (hasRangeValue() != setRangeValue.hasRangeValue()) {
                return false;
            }
            return (!hasRangeValue() || getRangeValue().equals(setRangeValue.getRangeValue())) && getUnknownFields().equals(setRangeValue.getUnknownFields());
        }

        public y1<SetRangeValue> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
        public NumberOuterClass.Number getRangeValue() {
            NumberOuterClass.Number number = this.rangeValue_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
        public NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder() {
            return getRangeValue();
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.rangeValue_ != null ? com.google.protobuf.m.G(1, getRangeValue()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
        public boolean hasRangeValue() {
            return this.rangeValue_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasRangeValue()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getRangeValue().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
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
            return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_fieldAccessorTable.d(SetRangeValue.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.rangeValue_ != null) {
                mVar.J0(1, getRangeValue());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new SetRangeValue();
        }

        public static final class Builder extends k0.b<Builder> implements SetRangeValueOrBuilder {
            private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> rangeValueBuilder_;
            private NumberOuterClass.Number rangeValue_;

            private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> C() {
                if (this.rangeValueBuilder_ == null) {
                    this.rangeValueBuilder_ = new l2<>(getRangeValue(), p(), w());
                    this.rangeValue_ = null;
                }
                return this.rangeValueBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_descriptor;
            }

            public Builder clearRangeValue() {
                if (this.rangeValueBuilder_ == null) {
                    this.rangeValue_ = null;
                    z();
                    return this;
                }
                this.rangeValue_ = null;
                this.rangeValueBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
            public NumberOuterClass.Number getRangeValue() {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                NumberOuterClass.Number number = this.rangeValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            public NumberOuterClass.Number.Builder getRangeValueBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
            public NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder() {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                if (l2Var != null) {
                    return (NumberOuterClass.NumberOrBuilder) l2Var.g();
                }
                NumberOuterClass.Number number = this.rangeValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
            public boolean hasRangeValue() {
                return (this.rangeValueBuilder_ == null && this.rangeValue_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeRangeValue(NumberOuterClass.Number number) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                if (l2Var != null) {
                    l2Var.h(number);
                    return this;
                }
                NumberOuterClass.Number number2 = this.rangeValue_;
                if (number2 != null) {
                    this.rangeValue_ = NumberOuterClass.Number.newBuilder(number2).mergeFrom(number).m8829buildPartial();
                } else {
                    this.rangeValue_ = number;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return AlexaRangeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_fieldAccessorTable.d(SetRangeValue.class, Builder.class);
            }

            public Builder setRangeValue(NumberOuterClass.Number number) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                if (l2Var != null) {
                    l2Var.j(number);
                    return this;
                }
                number.getClass();
                this.rangeValue_ = number;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8377addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetRangeValue m8379build() throws v2 {
                SetRangeValue setRangeValueM8381buildPartial = m8381buildPartial();
                if (setRangeValueM8381buildPartial.isInitialized()) {
                    return setRangeValueM8381buildPartial;
                }
                throw com.google.protobuf.a.a.k(setRangeValueM8381buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetRangeValue m8381buildPartial() {
                SetRangeValue setRangeValue = new SetRangeValue(this);
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                if (l2Var == null) {
                    setRangeValue.rangeValue_ = this.rangeValue_;
                } else {
                    setRangeValue.rangeValue_ = l2Var.b();
                }
                y();
                return setRangeValue;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8387clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetRangeValue mo8371getDefaultInstanceForType() {
                return SetRangeValue.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8407setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8409setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8411setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8390clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8405mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8385clear() {
                super.clear();
                if (this.rangeValueBuilder_ == null) {
                    this.rangeValue_ = null;
                    return this;
                }
                this.rangeValue_ = null;
                this.rangeValueBuilder_ = null;
                return this;
            }

            public Builder setRangeValue(NumberOuterClass.Number.Builder builder) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.rangeValueBuilder_;
                if (l2Var == null) {
                    this.rangeValue_ = builder.m8827build();
                    z();
                    return this;
                }
                l2Var.j(builder.m8827build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8396clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8400mergeFrom(h1 h1Var) {
                if (h1Var instanceof SetRangeValue) {
                    return mergeFrom((SetRangeValue) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SetRangeValue setRangeValue) {
                if (setRangeValue == SetRangeValue.getDefaultInstance()) {
                    return this;
                }
                if (setRangeValue.hasRangeValue()) {
                    mergeRangeValue(setRangeValue.getRangeValue());
                }
                m8405mergeUnknownFields(setRangeValue.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8402mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

        private SetRangeValue(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SetRangeValue setRangeValue) {
            return DEFAULT_INSTANCE.m8375toBuilder().mergeFrom(setRangeValue);
        }

        public static SetRangeValue parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SetRangeValue) PARSER.l(byteBuffer, zVar);
        }

        public static SetRangeValue parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SetRangeValue parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SetRangeValue) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaRangeController.SetRangeValueOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetRangeValue mo8371getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8373newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8375toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SetRangeValue() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SetRangeValue parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SetRangeValue) PARSER.b(jVar, zVar);
        }

        public static SetRangeValue parseFrom(byte[] bArr) throws n0 {
            return (SetRangeValue) PARSER.a(bArr);
        }

        public static SetRangeValue parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SetRangeValue) PARSER.m(bArr, zVar);
        }

        public static SetRangeValue parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static SetRangeValue parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SetRangeValue parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SetRangeValue parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SetRangeValueOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8371getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8371getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        NumberOuterClass.Number getRangeValue();

        NumberOuterClass.NumberOrBuilder getRangeValueOrBuilder();

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        boolean hasRangeValue();

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_fieldAccessorTable = new k0.g(bVar, new String[]{"SupportedRange", "Presets"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_SupportedRange_fieldAccessorTable = new k0.g(bVar2, new String[]{"MinimumValue", "MaximumValue", "Precision"});
        com.google.protobuf.q.b bVar3 = (com.google.protobuf.q.b) bVar.l().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_fieldAccessorTable = new k0.g(bVar3, new String[]{"RangeValue", "PresetResources"});
        com.google.protobuf.q.b bVar4 = (com.google.protobuf.q.b) bVar3.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeConfiguration_Presets_PresetResources_fieldAccessorTable = new k0.g(bVar4, new String[]{"FriendlyNames"});
        com.google.protobuf.q.b bVar5 = (com.google.protobuf.q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_descriptor = bVar5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_RangeValue_fieldAccessorTable = new k0.g(bVar5, new String[]{"Value"});
        com.google.protobuf.q.b bVar6 = (com.google.protobuf.q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_descriptor = bVar6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetRangeValue_fieldAccessorTable = new k0.g(bVar6, new String[]{"RangeValue"});
        com.google.protobuf.q.b bVar7 = (com.google.protobuf.q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_descriptor = bVar7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustRangeValue_fieldAccessorTable = new k0.g(bVar7, new String[]{"RangeValueDelta", "RangeValueDeltaDefault"});
        Resources.getDescriptor();
        NumberOuterClass.getDescriptor();
    }

    private AlexaRangeController() {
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
