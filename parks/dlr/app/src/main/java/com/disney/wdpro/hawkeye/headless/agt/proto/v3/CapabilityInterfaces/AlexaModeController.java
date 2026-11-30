package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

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
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class AlexaModeController {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u0019AlexaModeController.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\u001a\u000fResources.proto\"®\u0003\n\u0011ModeConfiguration\u0012\u000f\n\u0007ordered\u0018\u0001 \u0001(\b\u0012|\n\u000esupportedModes\u0018\u0002 \u0003(\u000b2d.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ModeConfiguration.SupportedMode\u001a\u0089\u0002\n\rSupportedMode\u0012\r\n\u0005value\u0018\u0001 \u0001(\t\u0012\u0089\u0001\n\rmodeResources\u0018\u0002 \u0001(\u000b2r.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ModeConfiguration.SupportedMode.ModeResources\u001a]\n\rModeResources\u0012L\n\rfriendlyNames\u0018\u0001 \u0003(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Label\"\u0014\n\u0004Mode\u0012\f\n\u0004mode\u0018\u0001 \u0001(\t\"\u0017\n\u0007SetMode\u0012\f\n\u0004mode\u0018\u0001 \u0001(\t\"\u001f\n\nAdjustMode\u0012\u0011\n\tmodeDelta\u0018\u0001 \u0001(\u0012b\u0006proto3"}, new com.google.protobuf.q.h[]{Resources.getDescriptor()});
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_fieldAccessorTable;

    public static final class AdjustMode extends k0 implements AdjustModeOrBuilder {
        public static final int MODEDELTA_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private long modeDelta_;
        private static final AdjustMode DEFAULT_INSTANCE = new AdjustMode();
        private static final y1<AdjustMode> PARSER = new a();

        class a extends com.google.protobuf.c<AdjustMode> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public AdjustMode j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = AdjustMode.newBuilder();
                try {
                    builderNewBuilder.m7730mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7709buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7709buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7709buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7709buildPartial());
                }
            }
        }

        public static AdjustMode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7703toBuilder();
        }

        public static AdjustMode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static AdjustMode parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (AdjustMode) PARSER.i(byteBuffer);
        }

        public static y1<AdjustMode> parser() {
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
            if (!(obj instanceof AdjustMode)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            AdjustMode adjustMode = (AdjustMode) obj;
            return getModeDelta() == adjustMode.getModeDelta() && getUnknownFields().equals(adjustMode.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
        public long getModeDelta() {
            return this.modeDelta_;
        }

        public y1<AdjustMode> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            long j = this.modeDelta_;
            int iS = (j != 0 ? com.google.protobuf.m.S(1, j) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iS;
            return iS;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + m0.h(getModeDelta())) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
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
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_fieldAccessorTable.d(AdjustMode.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            long j = this.modeDelta_;
            if (j != 0) {
                mVar.U0(1, j);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new AdjustMode();
        }

        public static final class Builder extends k0.b<Builder> implements AdjustModeOrBuilder {
            private long modeDelta_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_descriptor;
            }

            public Builder clearModeDelta() {
                this.modeDelta_ = 0L;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
            public long getModeDelta() {
                return this.modeDelta_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_fieldAccessorTable.d(AdjustMode.class, Builder.class);
            }

            public Builder setModeDelta(long j) {
                this.modeDelta_ = j;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7705addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustMode m7707build() throws v2 {
                AdjustMode adjustModeM7709buildPartial = m7709buildPartial();
                if (adjustModeM7709buildPartial.isInitialized()) {
                    return adjustModeM7709buildPartial;
                }
                throw com.google.protobuf.a.a.k(adjustModeM7709buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustMode m7709buildPartial() {
                AdjustMode adjustMode = new AdjustMode(this);
                adjustMode.modeDelta_ = this.modeDelta_;
                y();
                return adjustMode;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7715clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdjustMode mo7699getDefaultInstanceForType() {
                return AdjustMode.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7735setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7737setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7739setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7718clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7733mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7713clear() {
                super.clear();
                this.modeDelta_ = 0L;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7724clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7728mergeFrom(h1 h1Var) {
                if (h1Var instanceof AdjustMode) {
                    return mergeFrom((AdjustMode) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(AdjustMode adjustMode) {
                if (adjustMode == AdjustMode.getDefaultInstance()) {
                    return this;
                }
                if (adjustMode.getModeDelta() != 0) {
                    setModeDelta(adjustMode.getModeDelta());
                }
                m7733mergeUnknownFields(adjustMode.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7730mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.modeDelta_ = kVar.I();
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

        private AdjustMode(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(AdjustMode adjustMode) {
            return DEFAULT_INSTANCE.m7703toBuilder().mergeFrom(adjustMode);
        }

        public static AdjustMode parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (AdjustMode) PARSER.l(byteBuffer, zVar);
        }

        public static AdjustMode parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static AdjustMode parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (AdjustMode) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.AdjustModeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public AdjustMode mo7699getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7701newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7703toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private AdjustMode() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static AdjustMode parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (AdjustMode) PARSER.b(jVar, zVar);
        }

        public static AdjustMode parseFrom(byte[] bArr) throws n0 {
            return (AdjustMode) PARSER.a(bArr);
        }

        public static AdjustMode parseFrom(byte[] bArr, z zVar) throws n0 {
            return (AdjustMode) PARSER.m(bArr, zVar);
        }

        public static AdjustMode parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static AdjustMode parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static AdjustMode parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static AdjustMode parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface AdjustModeOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7699getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7699getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        long getModeDelta();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class Mode extends k0 implements ModeOrBuilder {
        public static final int MODE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object mode_;
        private static final Mode DEFAULT_INSTANCE = new Mode();
        private static final y1<Mode> PARSER = new a();

        class a extends com.google.protobuf.c<Mode> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Mode j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Mode.newBuilder();
                try {
                    builderNewBuilder.m7772mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7751buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7751buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7751buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7751buildPartial());
                }
            }
        }

        public static Mode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7745toBuilder();
        }

        public static Mode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Mode parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Mode) PARSER.i(byteBuffer);
        }

        public static y1<Mode> parser() {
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
            if (!(obj instanceof Mode)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Mode mode = (Mode) obj;
            return getMode().equals(mode.getMode()) && getUnknownFields().equals(mode.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
        public String getMode() {
            Object obj = this.mode_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.mode_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
        public com.google.protobuf.j getModeBytes() {
            Object obj = this.mode_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.mode_ = jVarQ;
            return jVarQ;
        }

        public y1<Mode> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (!k0.v(this.mode_) ? k0.l(1, this.mode_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getMode().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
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
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_fieldAccessorTable.d(Mode.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (!k0.v(this.mode_)) {
                k0.J(mVar, 1, this.mode_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Mode();
        }

        public static final class Builder extends k0.b<Builder> implements ModeOrBuilder {
            private Object mode_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_descriptor;
            }

            public Builder clearMode() {
                this.mode_ = Mode.getDefaultInstance().getMode();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
            public String getMode() {
                Object obj = this.mode_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.mode_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
            public com.google.protobuf.j getModeBytes() {
                Object obj = this.mode_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.mode_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_fieldAccessorTable.d(Mode.class, Builder.class);
            }

            public Builder setMode(String str) {
                str.getClass();
                this.mode_ = str;
                z();
                return this;
            }

            public Builder setModeBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.mode_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.mode_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7747addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Mode m7749build() throws v2 {
                Mode modeM7751buildPartial = m7751buildPartial();
                if (modeM7751buildPartial.isInitialized()) {
                    return modeM7751buildPartial;
                }
                throw com.google.protobuf.a.a.k(modeM7751buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Mode m7751buildPartial() {
                Mode mode = new Mode(this);
                mode.mode_ = this.mode_;
                y();
                return mode;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7757clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Mode mo7741getDefaultInstanceForType() {
                return Mode.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7777setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7779setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7781setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7760clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7775mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.mode_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7755clear() {
                super.clear();
                this.mode_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7766clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7770mergeFrom(h1 h1Var) {
                if (h1Var instanceof Mode) {
                    return mergeFrom((Mode) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Mode mode) {
                if (mode == Mode.getDefaultInstance()) {
                    return this;
                }
                if (!mode.getMode().isEmpty()) {
                    this.mode_ = mode.mode_;
                    z();
                }
                m7775mergeUnknownFields(mode.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7772mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.mode_ = kVar.K();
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

        private Mode(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Mode mode) {
            return DEFAULT_INSTANCE.m7745toBuilder().mergeFrom(mode);
        }

        public static Mode parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Mode) PARSER.l(byteBuffer, zVar);
        }

        public static Mode parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Mode parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Mode) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Mode mo7741getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7743newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7745toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Mode() {
            this.memoizedIsInitialized = (byte) -1;
            this.mode_ = StringUtils.EMPTY;
        }

        public static Mode parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Mode) PARSER.b(jVar, zVar);
        }

        public static Mode parseFrom(byte[] bArr) throws n0 {
            return (Mode) PARSER.a(bArr);
        }

        public static Mode parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Mode) PARSER.m(bArr, zVar);
        }

        public static Mode parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Mode parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Mode parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Mode parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public static final class ModeConfiguration extends k0 implements ModeConfigurationOrBuilder {
        public static final int ORDERED_FIELD_NUMBER = 1;
        public static final int SUPPORTEDMODES_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private boolean ordered_;
        private List<SupportedMode> supportedModes_;
        private static final ModeConfiguration DEFAULT_INSTANCE = new ModeConfiguration();
        private static final y1<ModeConfiguration> PARSER = new a();

        public static final class SupportedMode extends k0 implements SupportedModeOrBuilder {
            public static final int MODERESOURCES_FIELD_NUMBER = 2;
            public static final int VALUE_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private ModeResources modeResources_;
            private volatile Object value_;
            private static final SupportedMode DEFAULT_INSTANCE = new SupportedMode();
            private static final y1<SupportedMode> PARSER = new a();

            public static final class ModeResources extends k0 implements ModeResourcesOrBuilder {
                public static final int FRIENDLYNAMES_FIELD_NUMBER = 1;
                private static final long serialVersionUID = 0;
                private List<Resources.Label> friendlyNames_;
                private byte memoizedIsInitialized;
                private static final ModeResources DEFAULT_INSTANCE = new ModeResources();
                private static final y1<ModeResources> PARSER = new a();

                class a extends com.google.protobuf.c<ModeResources> {
                    a() {
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                    public ModeResources j(com.google.protobuf.k kVar, z zVar) throws n0 {
                        Builder builderNewBuilder = ModeResources.newBuilder();
                        try {
                            builderNewBuilder.m7898mergeFrom(kVar, zVar);
                            return builderNewBuilder.m7877buildPartial();
                        } catch (IOException e) {
                            throw new n0(e).k(builderNewBuilder.m7877buildPartial());
                        } catch (n0 e2) {
                            throw e2.k(builderNewBuilder.m7877buildPartial());
                        } catch (v2 e3) {
                            throw e3.a().k(builderNewBuilder.m7877buildPartial());
                        }
                    }
                }

                public static ModeResources getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static final com.google.protobuf.q.b getDescriptor() {
                    return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_descriptor;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.m7871toBuilder();
                }

                public static ModeResources parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return k0.A(PARSER, inputStream);
                }

                public static ModeResources parseFrom(ByteBuffer byteBuffer) throws n0 {
                    return (ModeResources) PARSER.i(byteBuffer);
                }

                public static y1<ModeResources> parser() {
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
                    if (!(obj instanceof ModeResources)) {
                        return super/*com.google.protobuf.a*/.equals(obj);
                    }
                    ModeResources modeResources = (ModeResources) obj;
                    return getFriendlyNamesList().equals(modeResources.getFriendlyNamesList()) && getUnknownFields().equals(modeResources.getUnknownFields());
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                public Resources.Label getFriendlyNames(int i) {
                    return this.friendlyNames_.get(i);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                public int getFriendlyNamesCount() {
                    return this.friendlyNames_.size();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                public List<Resources.Label> getFriendlyNamesList() {
                    return this.friendlyNames_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
                    return this.friendlyNames_.get(i);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
                    return this.friendlyNames_;
                }

                public y1<ModeResources> getParserForType() {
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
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
                    return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_fieldAccessorTable.d(ModeResources.class, Builder.class);
                }

                public void writeTo(com.google.protobuf.m mVar) throws IOException {
                    for (int i = 0; i < this.friendlyNames_.size(); i++) {
                        mVar.J0(1, this.friendlyNames_.get(i));
                    }
                    getUnknownFields().writeTo(mVar);
                }

                protected Object z(k0.h hVar) {
                    return new ModeResources();
                }

                public static final class Builder extends k0.b<Builder> implements ModeResourcesOrBuilder {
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
                        return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_descriptor;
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

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public com.google.protobuf.q.b getDescriptorForType() {
                        return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_descriptor;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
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

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public int getFriendlyNamesCount() {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        return g2Var == null ? this.friendlyNames_.size() : g2Var.n();
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public List<Resources.Label> getFriendlyNamesList() {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        return g2Var == null ? Collections.unmodifiableList(this.friendlyNames_) : g2Var.q();
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        return g2Var == null ? this.friendlyNames_.get(i) : (Resources.LabelOrBuilder) g2Var.r(i);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.friendlyNames_);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    public final boolean isInitialized() {
                        return true;
                    }

                    protected k0.g r() {
                        return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_fieldAccessorTable.d(ModeResources.class, Builder.class);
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
                    public Builder m7873addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                        return (Builder) super.addRepeatedField(gVar, obj);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                    /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public ModeResources m7875build() throws v2 {
                        ModeResources modeResourcesM7877buildPartial = m7877buildPartial();
                        if (modeResourcesM7877buildPartial.isInitialized()) {
                            return modeResourcesM7877buildPartial;
                        }
                        throw com.google.protobuf.a.a.k(modeResourcesM7877buildPartial);
                    }

                    /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public ModeResources m7877buildPartial() {
                        ModeResources modeResources = new ModeResources(this);
                        int i = this.bitField0_;
                        g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                        if (g2Var == null) {
                            if ((i & 1) != 0) {
                                this.friendlyNames_ = Collections.unmodifiableList(this.friendlyNames_);
                                this.bitField0_ &= -2;
                            }
                            modeResources.friendlyNames_ = this.friendlyNames_;
                        } else {
                            modeResources.friendlyNames_ = g2Var.g();
                        }
                        y();
                        return modeResources;
                    }

                    /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m7883clearField(com.google.protobuf.q.g gVar) {
                        return (Builder) super.clearField(gVar);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                    /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public ModeResources mo7867getDefaultInstanceForType() {
                        return ModeResources.getDefaultInstance();
                    }

                    /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m7903setField(com.google.protobuf.q.g gVar, Object obj) {
                        return (Builder) super.setField(gVar, obj);
                    }

                    /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m7905setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                        return (Builder) super.setRepeatedField(gVar, i, obj);
                    }

                    /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m7907setUnknownFields(x2 x2Var) {
                        return (Builder) super.setUnknownFields(x2Var);
                    }

                    public Resources.Label.Builder addFriendlyNamesBuilder(int i) {
                        return E().c(i, Resources.Label.getDefaultInstance());
                    }

                    /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m7886clearOneof(com.google.protobuf.q.l lVar) {
                        return (Builder) super.clearOneof(lVar);
                    }

                    /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m7901mergeUnknownFields(x2 x2Var) {
                        return (Builder) super.mergeUnknownFields(x2Var);
                    }

                    private Builder(k0.c cVar) {
                        super(cVar);
                        this.friendlyNames_ = Collections.EMPTY_LIST;
                    }

                    /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m7881clear() {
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
                    public Builder m7892clone() {
                        return (Builder) super.clone();
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m7896mergeFrom(h1 h1Var) {
                        if (h1Var instanceof ModeResources) {
                            return mergeFrom((ModeResources) h1Var);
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

                    public Builder mergeFrom(ModeResources modeResources) {
                        if (modeResources == ModeResources.getDefaultInstance()) {
                            return this;
                        }
                        if (this.friendlyNamesBuilder_ == null) {
                            if (!modeResources.friendlyNames_.isEmpty()) {
                                if (this.friendlyNames_.isEmpty()) {
                                    this.friendlyNames_ = modeResources.friendlyNames_;
                                    this.bitField0_ &= -2;
                                } else {
                                    C();
                                    this.friendlyNames_.addAll(modeResources.friendlyNames_);
                                }
                                z();
                            }
                        } else if (!modeResources.friendlyNames_.isEmpty()) {
                            if (this.friendlyNamesBuilder_.u()) {
                                this.friendlyNamesBuilder_.i();
                                this.friendlyNamesBuilder_ = null;
                                this.friendlyNames_ = modeResources.friendlyNames_;
                                this.bitField0_ &= -2;
                                this.friendlyNamesBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                            } else {
                                this.friendlyNamesBuilder_.b(modeResources.friendlyNames_);
                            }
                        }
                        m7901mergeUnknownFields(modeResources.getUnknownFields());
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
                    public Builder m7898mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

                private ModeResources(k0.b<?> bVar) {
                    super(bVar);
                    this.memoizedIsInitialized = (byte) -1;
                }

                public static Builder newBuilder(ModeResources modeResources) {
                    return DEFAULT_INSTANCE.m7871toBuilder().mergeFrom(modeResources);
                }

                public static ModeResources parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return (ModeResources) PARSER.l(byteBuffer, zVar);
                }

                public static ModeResources parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                    return k0.B(PARSER, inputStream, zVar);
                }

                public static ModeResources parseFrom(com.google.protobuf.j jVar) throws n0 {
                    return (ModeResources) PARSER.c(jVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedMode.ModeResourcesOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
                public ModeResources mo7867getDefaultInstanceForType() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7869newBuilderForType() {
                    return newBuilder();
                }

                /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7871toBuilder() {
                    return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
                }

                private ModeResources() {
                    this.memoizedIsInitialized = (byte) -1;
                    this.friendlyNames_ = Collections.EMPTY_LIST;
                }

                public static ModeResources parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                    return (ModeResources) PARSER.b(jVar, zVar);
                }

                public static ModeResources parseFrom(byte[] bArr) throws n0 {
                    return (ModeResources) PARSER.a(bArr);
                }

                public static ModeResources parseFrom(byte[] bArr, z zVar) throws n0 {
                    return (ModeResources) PARSER.m(bArr, zVar);
                }

                public static ModeResources parseFrom(InputStream inputStream) throws IOException {
                    return k0.E(PARSER, inputStream);
                }

                public static ModeResources parseFrom(InputStream inputStream, z zVar) throws IOException {
                    return k0.F(PARSER, inputStream, zVar);
                }

                public static ModeResources parseFrom(com.google.protobuf.k kVar) throws IOException {
                    return k0.C(PARSER, kVar);
                }

                public static ModeResources parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    return k0.D(PARSER, kVar, zVar);
                }
            }

            public interface ModeResourcesOrBuilder extends n1 {
                /* synthetic */ List findInitializationErrors();

                /* synthetic */ Map getAllFields();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* synthetic */ h1 mo7867getDefaultInstanceForType();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* bridge */ /* synthetic */ default k1 mo7867getDefaultInstanceForType() {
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

            class a extends com.google.protobuf.c<SupportedMode> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public SupportedMode j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = SupportedMode.newBuilder();
                    try {
                        builderNewBuilder.m7856mergeFrom(kVar, zVar);
                        return builderNewBuilder.m7835buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m7835buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m7835buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m7835buildPartial());
                    }
                }
            }

            public static SupportedMode getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m7829toBuilder();
            }

            public static SupportedMode parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static SupportedMode parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (SupportedMode) PARSER.i(byteBuffer);
            }

            public static y1<SupportedMode> parser() {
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
                if (!(obj instanceof SupportedMode)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                SupportedMode supportedMode = (SupportedMode) obj;
                if (getValue().equals(supportedMode.getValue()) && hasModeResources() == supportedMode.hasModeResources()) {
                    return (!hasModeResources() || getModeResources().equals(supportedMode.getModeResources())) && getUnknownFields().equals(supportedMode.getUnknownFields());
                }
                return false;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public ModeResources getModeResources() {
                ModeResources modeResources = this.modeResources_;
                return modeResources == null ? ModeResources.getDefaultInstance() : modeResources;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public ModeResourcesOrBuilder getModeResourcesOrBuilder() {
                return getModeResources();
            }

            public y1<SupportedMode> getParserForType() {
                return PARSER;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iL = !k0.v(this.value_) ? k0.l(1, this.value_) : 0;
                if (this.modeResources_ != null) {
                    iL += com.google.protobuf.m.G(2, getModeResources());
                }
                int serializedSize = iL + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public String getValue() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.value_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public com.google.protobuf.j getValueBytes() {
                Object obj = this.value_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.value_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            public boolean hasModeResources() {
                return this.modeResources_ != null;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getValue().hashCode();
                if (hasModeResources()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getModeResources().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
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
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_fieldAccessorTable.d(SupportedMode.class, Builder.class);
            }

            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if (!k0.v(this.value_)) {
                    k0.J(mVar, 1, this.value_);
                }
                if (this.modeResources_ != null) {
                    mVar.J0(2, getModeResources());
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new SupportedMode();
            }

            public static final class Builder extends k0.b<Builder> implements SupportedModeOrBuilder {
                private l2<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> modeResourcesBuilder_;
                private ModeResources modeResources_;
                private Object value_;

                private l2<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> C() {
                    if (this.modeResourcesBuilder_ == null) {
                        this.modeResourcesBuilder_ = new l2<>(getModeResources(), p(), w());
                        this.modeResources_ = null;
                    }
                    return this.modeResourcesBuilder_;
                }

                public static final com.google.protobuf.q.b getDescriptor() {
                    return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_descriptor;
                }

                public Builder clearModeResources() {
                    if (this.modeResourcesBuilder_ == null) {
                        this.modeResources_ = null;
                        z();
                        return this;
                    }
                    this.modeResources_ = null;
                    this.modeResourcesBuilder_ = null;
                    return this;
                }

                public Builder clearValue() {
                    this.value_ = SupportedMode.getDefaultInstance().getValue();
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public com.google.protobuf.q.b getDescriptorForType() {
                    return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public ModeResources getModeResources() {
                    l2<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> l2Var = this.modeResourcesBuilder_;
                    if (l2Var != null) {
                        return l2Var.f();
                    }
                    ModeResources modeResources = this.modeResources_;
                    return modeResources == null ? ModeResources.getDefaultInstance() : modeResources;
                }

                public ModeResources.Builder getModeResourcesBuilder() {
                    z();
                    return C().e();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public ModeResourcesOrBuilder getModeResourcesOrBuilder() {
                    l2<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> l2Var = this.modeResourcesBuilder_;
                    if (l2Var != null) {
                        return (ModeResourcesOrBuilder) l2Var.g();
                    }
                    ModeResources modeResources = this.modeResources_;
                    return modeResources == null ? ModeResources.getDefaultInstance() : modeResources;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public String getValue() {
                    Object obj = this.value_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((com.google.protobuf.j) obj).M();
                    this.value_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public com.google.protobuf.j getValueBytes() {
                    Object obj = this.value_;
                    if (!(obj instanceof String)) {
                        return (com.google.protobuf.j) obj;
                    }
                    com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                    this.value_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public boolean hasModeResources() {
                    return (this.modeResourcesBuilder_ == null && this.modeResources_ == null) ? false : true;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeModeResources(ModeResources modeResources) {
                    l2<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> l2Var = this.modeResourcesBuilder_;
                    if (l2Var != null) {
                        l2Var.h(modeResources);
                        return this;
                    }
                    ModeResources modeResources2 = this.modeResources_;
                    if (modeResources2 != null) {
                        this.modeResources_ = ModeResources.newBuilder(modeResources2).mergeFrom(modeResources).m7877buildPartial();
                    } else {
                        this.modeResources_ = modeResources;
                    }
                    z();
                    return this;
                }

                protected k0.g r() {
                    return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_fieldAccessorTable.d(SupportedMode.class, Builder.class);
                }

                public Builder setModeResources(ModeResources modeResources) {
                    l2<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> l2Var = this.modeResourcesBuilder_;
                    if (l2Var != null) {
                        l2Var.j(modeResources);
                        return this;
                    }
                    modeResources.getClass();
                    this.modeResources_ = modeResources;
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
                    this.value_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7831addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SupportedMode m7833build() throws v2 {
                    SupportedMode supportedModeM7835buildPartial = m7835buildPartial();
                    if (supportedModeM7835buildPartial.isInitialized()) {
                        return supportedModeM7835buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(supportedModeM7835buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SupportedMode m7835buildPartial() {
                    SupportedMode supportedMode = new SupportedMode(this);
                    supportedMode.value_ = this.value_;
                    l2<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> l2Var = this.modeResourcesBuilder_;
                    if (l2Var == null) {
                        supportedMode.modeResources_ = this.modeResources_;
                    } else {
                        supportedMode.modeResources_ = l2Var.b();
                    }
                    y();
                    return supportedMode;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7841clearField(com.google.protobuf.q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SupportedMode mo7825getDefaultInstanceForType() {
                    return SupportedMode.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7861setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7863setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7865setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7844clearOneof(com.google.protobuf.q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7859mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.value_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7839clear() {
                    super.clear();
                    this.value_ = StringUtils.EMPTY;
                    if (this.modeResourcesBuilder_ == null) {
                        this.modeResources_ = null;
                        return this;
                    }
                    this.modeResources_ = null;
                    this.modeResourcesBuilder_ = null;
                    return this;
                }

                public Builder setModeResources(ModeResources.Builder builder) {
                    l2<ModeResources, ModeResources.Builder, ModeResourcesOrBuilder> l2Var = this.modeResourcesBuilder_;
                    if (l2Var == null) {
                        this.modeResources_ = builder.m7875build();
                        z();
                        return this;
                    }
                    l2Var.j(builder.m7875build());
                    return this;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7850clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7854mergeFrom(h1 h1Var) {
                    if (h1Var instanceof SupportedMode) {
                        return mergeFrom((SupportedMode) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(SupportedMode supportedMode) {
                    if (supportedMode == SupportedMode.getDefaultInstance()) {
                        return this;
                    }
                    if (!supportedMode.getValue().isEmpty()) {
                        this.value_ = supportedMode.value_;
                        z();
                    }
                    if (supportedMode.hasModeResources()) {
                        mergeModeResources(supportedMode.getModeResources());
                    }
                    m7859mergeUnknownFields(supportedMode.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7856mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 10) {
                                        this.value_ = kVar.K();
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

            private SupportedMode(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(SupportedMode supportedMode) {
                return DEFAULT_INSTANCE.m7829toBuilder().mergeFrom(supportedMode);
            }

            public static SupportedMode parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (SupportedMode) PARSER.l(byteBuffer, zVar);
            }

            public static SupportedMode parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static SupportedMode parseFrom(com.google.protobuf.j jVar) throws n0 {
                return (SupportedMode) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfiguration.SupportedModeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public SupportedMode mo7825getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7827newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7829toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private SupportedMode() {
                this.memoizedIsInitialized = (byte) -1;
                this.value_ = StringUtils.EMPTY;
            }

            public static SupportedMode parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                return (SupportedMode) PARSER.b(jVar, zVar);
            }

            public static SupportedMode parseFrom(byte[] bArr) throws n0 {
                return (SupportedMode) PARSER.a(bArr);
            }

            public static SupportedMode parseFrom(byte[] bArr, z zVar) throws n0 {
                return (SupportedMode) PARSER.m(bArr, zVar);
            }

            public static SupportedMode parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static SupportedMode parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static SupportedMode parseFrom(com.google.protobuf.k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static SupportedMode parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface SupportedModeOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo7825getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo7825getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

            /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            SupportedMode.ModeResources getModeResources();

            SupportedMode.ModeResourcesOrBuilder getModeResourcesOrBuilder();

            /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

            /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

            /* synthetic */ x2 getUnknownFields();

            String getValue();

            com.google.protobuf.j getValueBytes();

            /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

            boolean hasModeResources();

            /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        class a extends com.google.protobuf.c<ModeConfiguration> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ModeConfiguration j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ModeConfiguration.newBuilder();
                try {
                    builderNewBuilder.m7814mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7793buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7793buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7793buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7793buildPartial());
                }
            }
        }

        public static ModeConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7787toBuilder();
        }

        public static ModeConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ModeConfiguration parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ModeConfiguration) PARSER.i(byteBuffer);
        }

        public static y1<ModeConfiguration> parser() {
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
            if (!(obj instanceof ModeConfiguration)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ModeConfiguration modeConfiguration = (ModeConfiguration) obj;
            return getOrdered() == modeConfiguration.getOrdered() && getSupportedModesList().equals(modeConfiguration.getSupportedModesList()) && getUnknownFields().equals(modeConfiguration.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public boolean getOrdered() {
            return this.ordered_;
        }

        public y1<ModeConfiguration> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            boolean z = this.ordered_;
            int iE = z ? com.google.protobuf.m.e(1, z) : 0;
            for (int i2 = 0; i2 < this.supportedModes_.size(); i2++) {
                iE += com.google.protobuf.m.G(2, this.supportedModes_.get(i2));
            }
            int serializedSize = iE + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public SupportedMode getSupportedModes(int i) {
            return this.supportedModes_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public int getSupportedModesCount() {
            return this.supportedModes_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public List<SupportedMode> getSupportedModesList() {
            return this.supportedModes_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public SupportedModeOrBuilder getSupportedModesOrBuilder(int i) {
            return this.supportedModes_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public List<? extends SupportedModeOrBuilder> getSupportedModesOrBuilderList() {
            return this.supportedModes_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + m0.c(getOrdered());
            if (getSupportedModesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getSupportedModesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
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
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_fieldAccessorTable.d(ModeConfiguration.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            boolean z = this.ordered_;
            if (z) {
                mVar.l0(1, z);
            }
            for (int i = 0; i < this.supportedModes_.size(); i++) {
                mVar.J0(2, this.supportedModes_.get(i));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new ModeConfiguration();
        }

        public static final class Builder extends k0.b<Builder> implements ModeConfigurationOrBuilder {
            private int bitField0_;
            private boolean ordered_;
            private g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> supportedModesBuilder_;
            private List<SupportedMode> supportedModes_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.supportedModes_ = new ArrayList(this.supportedModes_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> E() {
                if (this.supportedModesBuilder_ == null) {
                    this.supportedModesBuilder_ = new g2<>(this.supportedModes_, (this.bitField0_ & 1) != 0, p(), w());
                    this.supportedModes_ = null;
                }
                return this.supportedModesBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_descriptor;
            }

            public Builder addAllSupportedModes(Iterable<? extends SupportedMode> iterable) {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.supportedModes_);
                z();
                return this;
            }

            public Builder addSupportedModes(SupportedMode supportedMode) {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                if (g2Var != null) {
                    g2Var.f(supportedMode);
                    return this;
                }
                supportedMode.getClass();
                C();
                this.supportedModes_.add(supportedMode);
                z();
                return this;
            }

            public SupportedMode.Builder addSupportedModesBuilder() {
                return E().d(SupportedMode.getDefaultInstance());
            }

            public Builder clearOrdered() {
                this.ordered_ = false;
                z();
                return this;
            }

            public Builder clearSupportedModes() {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.supportedModes_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public boolean getOrdered() {
                return this.ordered_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public SupportedMode getSupportedModes(int i) {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                return g2Var == null ? this.supportedModes_.get(i) : g2Var.o(i);
            }

            public SupportedMode.Builder getSupportedModesBuilder(int i) {
                return E().l(i);
            }

            public List<SupportedMode.Builder> getSupportedModesBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public int getSupportedModesCount() {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                return g2Var == null ? this.supportedModes_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public List<SupportedMode> getSupportedModesList() {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.supportedModes_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public SupportedModeOrBuilder getSupportedModesOrBuilder(int i) {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                return g2Var == null ? this.supportedModes_.get(i) : (SupportedModeOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public List<? extends SupportedModeOrBuilder> getSupportedModesOrBuilderList() {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.supportedModes_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_fieldAccessorTable.d(ModeConfiguration.class, Builder.class);
            }

            public Builder removeSupportedModes(int i) {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.supportedModes_.remove(i);
                z();
                return this;
            }

            public Builder setOrdered(boolean z) {
                this.ordered_ = z;
                z();
                return this;
            }

            public Builder setSupportedModes(int i, SupportedMode supportedMode) {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, supportedMode);
                    return this;
                }
                supportedMode.getClass();
                C();
                this.supportedModes_.set(i, supportedMode);
                z();
                return this;
            }

            private Builder() {
                this.supportedModes_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7789addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ModeConfiguration m7791build() throws v2 {
                ModeConfiguration modeConfigurationM7793buildPartial = m7793buildPartial();
                if (modeConfigurationM7793buildPartial.isInitialized()) {
                    return modeConfigurationM7793buildPartial;
                }
                throw com.google.protobuf.a.a.k(modeConfigurationM7793buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ModeConfiguration m7793buildPartial() {
                ModeConfiguration modeConfiguration = new ModeConfiguration(this);
                modeConfiguration.ordered_ = this.ordered_;
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                if (g2Var == null) {
                    if ((this.bitField0_ & 1) != 0) {
                        this.supportedModes_ = Collections.unmodifiableList(this.supportedModes_);
                        this.bitField0_ &= -2;
                    }
                    modeConfiguration.supportedModes_ = this.supportedModes_;
                } else {
                    modeConfiguration.supportedModes_ = g2Var.g();
                }
                y();
                return modeConfiguration;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7799clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ModeConfiguration mo7783getDefaultInstanceForType() {
                return ModeConfiguration.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7819setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7821setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7823setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public SupportedMode.Builder addSupportedModesBuilder(int i) {
                return E().c(i, SupportedMode.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7802clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7817mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.supportedModes_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7797clear() {
                super.clear();
                this.ordered_ = false;
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                if (g2Var == null) {
                    this.supportedModes_ = Collections.EMPTY_LIST;
                } else {
                    this.supportedModes_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder addSupportedModes(int i, SupportedMode supportedMode) {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                if (g2Var == null) {
                    supportedMode.getClass();
                    C();
                    this.supportedModes_.add(i, supportedMode);
                    z();
                    return this;
                }
                g2Var.e(i, supportedMode);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7808clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7812mergeFrom(h1 h1Var) {
                if (h1Var instanceof ModeConfiguration) {
                    return mergeFrom((ModeConfiguration) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setSupportedModes(int i, SupportedMode.Builder builder) {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                if (g2Var == null) {
                    C();
                    this.supportedModes_.set(i, builder.m7833build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m7833build());
                return this;
            }

            public Builder mergeFrom(ModeConfiguration modeConfiguration) {
                if (modeConfiguration == ModeConfiguration.getDefaultInstance()) {
                    return this;
                }
                if (modeConfiguration.getOrdered()) {
                    setOrdered(modeConfiguration.getOrdered());
                }
                if (this.supportedModesBuilder_ == null) {
                    if (!modeConfiguration.supportedModes_.isEmpty()) {
                        if (this.supportedModes_.isEmpty()) {
                            this.supportedModes_ = modeConfiguration.supportedModes_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.supportedModes_.addAll(modeConfiguration.supportedModes_);
                        }
                        z();
                    }
                } else if (!modeConfiguration.supportedModes_.isEmpty()) {
                    if (this.supportedModesBuilder_.u()) {
                        this.supportedModesBuilder_.i();
                        this.supportedModesBuilder_ = null;
                        this.supportedModes_ = modeConfiguration.supportedModes_;
                        this.bitField0_ &= -2;
                        this.supportedModesBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.supportedModesBuilder_.b(modeConfiguration.supportedModes_);
                    }
                }
                m7817mergeUnknownFields(modeConfiguration.getUnknownFields());
                z();
                return this;
            }

            public Builder addSupportedModes(SupportedMode.Builder builder) {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                if (g2Var == null) {
                    C();
                    this.supportedModes_.add(builder.m7833build());
                    z();
                    return this;
                }
                g2Var.f(builder.m7833build());
                return this;
            }

            public Builder addSupportedModes(int i, SupportedMode.Builder builder) {
                g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                if (g2Var == null) {
                    C();
                    this.supportedModes_.add(i, builder.m7833build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m7833build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7814mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.ordered_ = kVar.r();
                                } else if (iL != 18) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    SupportedMode supportedModeB = kVar.B(SupportedMode.parser(), zVar);
                                    g2<SupportedMode, SupportedMode.Builder, SupportedModeOrBuilder> g2Var = this.supportedModesBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.supportedModes_.add(supportedModeB);
                                    } else {
                                        g2Var.f(supportedModeB);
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

        private ModeConfiguration(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ModeConfiguration modeConfiguration) {
            return DEFAULT_INSTANCE.m7787toBuilder().mergeFrom(modeConfiguration);
        }

        public static ModeConfiguration parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ModeConfiguration) PARSER.l(byteBuffer, zVar);
        }

        public static ModeConfiguration parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ModeConfiguration parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ModeConfiguration) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.ModeConfigurationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ModeConfiguration mo7783getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7785newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7787toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ModeConfiguration() {
            this.memoizedIsInitialized = (byte) -1;
            this.supportedModes_ = Collections.EMPTY_LIST;
        }

        public static ModeConfiguration parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ModeConfiguration) PARSER.b(jVar, zVar);
        }

        public static ModeConfiguration parseFrom(byte[] bArr) throws n0 {
            return (ModeConfiguration) PARSER.a(bArr);
        }

        public static ModeConfiguration parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ModeConfiguration) PARSER.m(bArr, zVar);
        }

        public static ModeConfiguration parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static ModeConfiguration parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ModeConfiguration parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ModeConfiguration parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ModeConfigurationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7783getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7783getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        boolean getOrdered();

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        ModeConfiguration.SupportedMode getSupportedModes(int i);

        int getSupportedModesCount();

        List<ModeConfiguration.SupportedMode> getSupportedModesList();

        ModeConfiguration.SupportedModeOrBuilder getSupportedModesOrBuilder(int i);

        List<? extends ModeConfiguration.SupportedModeOrBuilder> getSupportedModesOrBuilderList();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public interface ModeOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7741getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7741getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getMode();

        com.google.protobuf.j getModeBytes();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class SetMode extends k0 implements SetModeOrBuilder {
        public static final int MODE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object mode_;
        private static final SetMode DEFAULT_INSTANCE = new SetMode();
        private static final y1<SetMode> PARSER = new a();

        class a extends com.google.protobuf.c<SetMode> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SetMode j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SetMode.newBuilder();
                try {
                    builderNewBuilder.m7940mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7919buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7919buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7919buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7919buildPartial());
                }
            }
        }

        public static SetMode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7913toBuilder();
        }

        public static SetMode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SetMode parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SetMode) PARSER.i(byteBuffer);
        }

        public static y1<SetMode> parser() {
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
            if (!(obj instanceof SetMode)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SetMode setMode = (SetMode) obj;
            return getMode().equals(setMode.getMode()) && getUnknownFields().equals(setMode.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
        public String getMode() {
            Object obj = this.mode_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.mode_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
        public com.google.protobuf.j getModeBytes() {
            Object obj = this.mode_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.mode_ = jVarQ;
            return jVarQ;
        }

        public y1<SetMode> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (!k0.v(this.mode_) ? k0.l(1, this.mode_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getMode().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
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
            return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_fieldAccessorTable.d(SetMode.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (!k0.v(this.mode_)) {
                k0.J(mVar, 1, this.mode_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new SetMode();
        }

        public static final class Builder extends k0.b<Builder> implements SetModeOrBuilder {
            private Object mode_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_descriptor;
            }

            public Builder clearMode() {
                this.mode_ = SetMode.getDefaultInstance().getMode();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
            public String getMode() {
                Object obj = this.mode_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.mode_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
            public com.google.protobuf.j getModeBytes() {
                Object obj = this.mode_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.mode_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaModeController.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_fieldAccessorTable.d(SetMode.class, Builder.class);
            }

            public Builder setMode(String str) {
                str.getClass();
                this.mode_ = str;
                z();
                return this;
            }

            public Builder setModeBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.mode_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.mode_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7915addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetMode m7917build() throws v2 {
                SetMode setModeM7919buildPartial = m7919buildPartial();
                if (setModeM7919buildPartial.isInitialized()) {
                    return setModeM7919buildPartial;
                }
                throw com.google.protobuf.a.a.k(setModeM7919buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetMode m7919buildPartial() {
                SetMode setMode = new SetMode(this);
                setMode.mode_ = this.mode_;
                y();
                return setMode;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7925clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetMode mo7909getDefaultInstanceForType() {
                return SetMode.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7945setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7947setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7949setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7928clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7943mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.mode_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7923clear() {
                super.clear();
                this.mode_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7934clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7938mergeFrom(h1 h1Var) {
                if (h1Var instanceof SetMode) {
                    return mergeFrom((SetMode) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SetMode setMode) {
                if (setMode == SetMode.getDefaultInstance()) {
                    return this;
                }
                if (!setMode.getMode().isEmpty()) {
                    this.mode_ = setMode.mode_;
                    z();
                }
                m7943mergeUnknownFields(setMode.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7940mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.mode_ = kVar.K();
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

        private SetMode(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SetMode setMode) {
            return DEFAULT_INSTANCE.m7913toBuilder().mergeFrom(setMode);
        }

        public static SetMode parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SetMode) PARSER.l(byteBuffer, zVar);
        }

        public static SetMode parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SetMode parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SetMode) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaModeController.SetModeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetMode mo7909getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7911newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7913toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SetMode() {
            this.memoizedIsInitialized = (byte) -1;
            this.mode_ = StringUtils.EMPTY;
        }

        public static SetMode parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SetMode) PARSER.b(jVar, zVar);
        }

        public static SetMode parseFrom(byte[] bArr) throws n0 {
            return (SetMode) PARSER.a(bArr);
        }

        public static SetMode parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SetMode) PARSER.m(bArr, zVar);
        }

        public static SetMode parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static SetMode parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SetMode parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SetMode parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SetModeOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7909getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7909getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getMode();

        com.google.protobuf.j getModeBytes();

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
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_fieldAccessorTable = new k0.g(bVar, new String[]{"Ordered", "SupportedModes"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_fieldAccessorTable = new k0.g(bVar2, new String[]{"Value", "ModeResources"});
        com.google.protobuf.q.b bVar3 = (com.google.protobuf.q.b) bVar2.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ModeConfiguration_SupportedMode_ModeResources_fieldAccessorTable = new k0.g(bVar3, new String[]{"FriendlyNames"});
        com.google.protobuf.q.b bVar4 = (com.google.protobuf.q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Mode_fieldAccessorTable = new k0.g(bVar4, new String[]{"Mode"});
        com.google.protobuf.q.b bVar5 = (com.google.protobuf.q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_descriptor = bVar5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetMode_fieldAccessorTable = new k0.g(bVar5, new String[]{"Mode"});
        com.google.protobuf.q.b bVar6 = (com.google.protobuf.q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_descriptor = bVar6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdjustMode_fieldAccessorTable = new k0.g(bVar6, new String[]{"ModeDelta"});
        Resources.getDescriptor();
    }

    private AlexaModeController() {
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
