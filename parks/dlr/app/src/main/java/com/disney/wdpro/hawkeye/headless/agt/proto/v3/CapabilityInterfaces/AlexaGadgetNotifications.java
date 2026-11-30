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
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class AlexaGadgetNotifications {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u001eAlexaGadgetNotifications.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"\u0083\u0002\n!SetIndicatorDirectivePayloadProto\u0012\u001e\n\u0016persistVisualIndicator\u0018\u0001 \u0001(\b\u0012\u001a\n\u0012playAudioIndicator\u0018\u0002 \u0001(\b\u0012{\n\u0005asset\u0018\u0003 \u0001(\u000b2l.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.SetIndicatorDirectivePayloadProto.Asset\u001a%\n\u0005Asset\u0012\u000f\n\u0007assetId\u0018\u0001 \u0001(\t\u0012\u000b\n\u0003url\u0018\u0002 \u0001(\t\"%\n#ClearIndicatorDirectivePayloadProtob\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_fieldAccessorTable;

    public static final class ClearIndicatorDirectivePayloadProto extends k0 implements ClearIndicatorDirectivePayloadProtoOrBuilder {
        private static final ClearIndicatorDirectivePayloadProto DEFAULT_INSTANCE = new ClearIndicatorDirectivePayloadProto();
        private static final y1<ClearIndicatorDirectivePayloadProto> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<ClearIndicatorDirectivePayloadProto> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ClearIndicatorDirectivePayloadProto j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ClearIndicatorDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7436mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7415buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7415buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7415buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7415buildPartial());
                }
            }
        }

        public static ClearIndicatorDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7409toBuilder();
        }

        public static ClearIndicatorDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ClearIndicatorDirectivePayloadProto) PARSER.i(byteBuffer);
        }

        public static y1<ClearIndicatorDirectivePayloadProto> parser() {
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
            if (obj instanceof ClearIndicatorDirectivePayloadProto) {
                return getUnknownFields().equals(((ClearIndicatorDirectivePayloadProto) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<ClearIndicatorDirectivePayloadProto> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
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
            return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_fieldAccessorTable.d(ClearIndicatorDirectivePayloadProto.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new ClearIndicatorDirectivePayloadProto();
        }

        public static final class Builder extends k0.b<Builder> implements ClearIndicatorDirectivePayloadProtoOrBuilder {
            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_fieldAccessorTable.d(ClearIndicatorDirectivePayloadProto.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7411addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ClearIndicatorDirectivePayloadProto m7413build() throws v2 {
                ClearIndicatorDirectivePayloadProto clearIndicatorDirectivePayloadProtoM7415buildPartial = m7415buildPartial();
                if (clearIndicatorDirectivePayloadProtoM7415buildPartial.isInitialized()) {
                    return clearIndicatorDirectivePayloadProtoM7415buildPartial;
                }
                throw com.google.protobuf.a.a.k(clearIndicatorDirectivePayloadProtoM7415buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ClearIndicatorDirectivePayloadProto m7415buildPartial() {
                ClearIndicatorDirectivePayloadProto clearIndicatorDirectivePayloadProto = new ClearIndicatorDirectivePayloadProto(this);
                y();
                return clearIndicatorDirectivePayloadProto;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7421clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ClearIndicatorDirectivePayloadProto mo7405getDefaultInstanceForType() {
                return ClearIndicatorDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7441setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7443setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7445setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7424clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7439mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7419clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7430clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7434mergeFrom(h1 h1Var) {
                if (h1Var instanceof ClearIndicatorDirectivePayloadProto) {
                    return mergeFrom((ClearIndicatorDirectivePayloadProto) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ClearIndicatorDirectivePayloadProto clearIndicatorDirectivePayloadProto) {
                if (clearIndicatorDirectivePayloadProto == ClearIndicatorDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                m7439mergeUnknownFields(clearIndicatorDirectivePayloadProto.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7436mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

        private ClearIndicatorDirectivePayloadProto(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ClearIndicatorDirectivePayloadProto clearIndicatorDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7409toBuilder().mergeFrom(clearIndicatorDirectivePayloadProto);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ClearIndicatorDirectivePayloadProto) PARSER.l(byteBuffer, zVar);
        }

        public static ClearIndicatorDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ClearIndicatorDirectivePayloadProto) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.ClearIndicatorDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ClearIndicatorDirectivePayloadProto mo7405getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7407newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7409toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ClearIndicatorDirectivePayloadProto() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ClearIndicatorDirectivePayloadProto) PARSER.b(jVar, zVar);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(byte[] bArr) throws n0 {
            return (ClearIndicatorDirectivePayloadProto) PARSER.a(bArr);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ClearIndicatorDirectivePayloadProto) PARSER.m(bArr, zVar);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ClearIndicatorDirectivePayloadProto parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ClearIndicatorDirectivePayloadProtoOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7405getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7405getDefaultInstanceForType() {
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

    public static final class SetIndicatorDirectivePayloadProto extends k0 implements SetIndicatorDirectivePayloadProtoOrBuilder {
        public static final int ASSET_FIELD_NUMBER = 3;
        private static final SetIndicatorDirectivePayloadProto DEFAULT_INSTANCE = new SetIndicatorDirectivePayloadProto();
        private static final y1<SetIndicatorDirectivePayloadProto> PARSER = new a();
        public static final int PERSISTVISUALINDICATOR_FIELD_NUMBER = 1;
        public static final int PLAYAUDIOINDICATOR_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private Asset asset_;
        private byte memoizedIsInitialized;
        private boolean persistVisualIndicator_;
        private boolean playAudioIndicator_;

        public static final class Asset extends k0 implements AssetOrBuilder {
            public static final int ASSETID_FIELD_NUMBER = 1;
            private static final Asset DEFAULT_INSTANCE = new Asset();
            private static final y1<Asset> PARSER = new a();
            public static final int URL_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private volatile Object assetId_;
            private byte memoizedIsInitialized;
            private volatile Object url_;

            class a extends com.google.protobuf.c<Asset> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public Asset j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = Asset.newBuilder();
                    try {
                        builderNewBuilder.m7484mergeFrom(kVar, zVar);
                        return builderNewBuilder.m7463buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m7463buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m7463buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m7463buildPartial());
                    }
                }
            }

            public static Asset getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m7457toBuilder();
            }

            public static Asset parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static Asset parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (Asset) PARSER.i(byteBuffer);
            }

            public static y1<Asset> parser() {
                return PARSER;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
            public Builder y(k0.c cVar) {
                return new Builder(cVar);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Asset)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                Asset asset = (Asset) obj;
                return getAssetId().equals(asset.getAssetId()) && getUrl().equals(asset.getUrl()) && getUnknownFields().equals(asset.getUnknownFields());
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            public String getAssetId() {
                Object obj = this.assetId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.assetId_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            public com.google.protobuf.j getAssetIdBytes() {
                Object obj = this.assetId_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.assetId_ = jVarQ;
                return jVarQ;
            }

            public y1<Asset> getParserForType() {
                return PARSER;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iL = !k0.v(this.assetId_) ? k0.l(1, this.assetId_) : 0;
                if (!k0.v(this.url_)) {
                    iL += k0.l(2, this.url_);
                }
                int serializedSize = iL + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            public String getUrl() {
                Object obj = this.url_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.url_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            public com.google.protobuf.j getUrlBytes() {
                Object obj = this.url_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.url_ = jVarQ;
                return jVarQ;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getAssetId().hashCode()) * 37) + 2) * 53) + getUrl().hashCode()) * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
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
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_fieldAccessorTable.d(Asset.class, Builder.class);
            }

            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if (!k0.v(this.assetId_)) {
                    k0.J(mVar, 1, this.assetId_);
                }
                if (!k0.v(this.url_)) {
                    k0.J(mVar, 2, this.url_);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new Asset();
            }

            public static final class Builder extends k0.b<Builder> implements AssetOrBuilder {
                private Object assetId_;
                private Object url_;

                public static final com.google.protobuf.q.b getDescriptor() {
                    return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_descriptor;
                }

                public Builder clearAssetId() {
                    this.assetId_ = Asset.getDefaultInstance().getAssetId();
                    z();
                    return this;
                }

                public Builder clearUrl() {
                    this.url_ = Asset.getDefaultInstance().getUrl();
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public String getAssetId() {
                    Object obj = this.assetId_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((com.google.protobuf.j) obj).M();
                    this.assetId_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public com.google.protobuf.j getAssetIdBytes() {
                    Object obj = this.assetId_;
                    if (!(obj instanceof String)) {
                        return (com.google.protobuf.j) obj;
                    }
                    com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                    this.assetId_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public com.google.protobuf.q.b getDescriptorForType() {
                    return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public String getUrl() {
                    Object obj = this.url_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((com.google.protobuf.j) obj).M();
                    this.url_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public com.google.protobuf.j getUrlBytes() {
                    Object obj = this.url_;
                    if (!(obj instanceof String)) {
                        return (com.google.protobuf.j) obj;
                    }
                    com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                    this.url_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                protected k0.g r() {
                    return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_fieldAccessorTable.d(Asset.class, Builder.class);
                }

                public Builder setAssetId(String str) {
                    str.getClass();
                    this.assetId_ = str;
                    z();
                    return this;
                }

                public Builder setAssetIdBytes(com.google.protobuf.j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.assetId_ = jVar;
                    z();
                    return this;
                }

                public Builder setUrl(String str) {
                    str.getClass();
                    this.url_ = str;
                    z();
                    return this;
                }

                public Builder setUrlBytes(com.google.protobuf.j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.url_ = jVar;
                    z();
                    return this;
                }

                private Builder() {
                    this.assetId_ = StringUtils.EMPTY;
                    this.url_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7459addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Asset m7461build() throws v2 {
                    Asset assetM7463buildPartial = m7463buildPartial();
                    if (assetM7463buildPartial.isInitialized()) {
                        return assetM7463buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(assetM7463buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Asset m7463buildPartial() {
                    Asset asset = new Asset(this);
                    asset.assetId_ = this.assetId_;
                    asset.url_ = this.url_;
                    y();
                    return asset;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7469clearField(com.google.protobuf.q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Asset mo7453getDefaultInstanceForType() {
                    return Asset.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7489setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7491setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7493setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7472clearOneof(com.google.protobuf.q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7487mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7467clear() {
                    super.clear();
                    this.assetId_ = StringUtils.EMPTY;
                    this.url_ = StringUtils.EMPTY;
                    return this;
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.assetId_ = StringUtils.EMPTY;
                    this.url_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7478clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7482mergeFrom(h1 h1Var) {
                    if (h1Var instanceof Asset) {
                        return mergeFrom((Asset) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(Asset asset) {
                    if (asset == Asset.getDefaultInstance()) {
                        return this;
                    }
                    if (!asset.getAssetId().isEmpty()) {
                        this.assetId_ = asset.assetId_;
                        z();
                    }
                    if (!asset.getUrl().isEmpty()) {
                        this.url_ = asset.url_;
                        z();
                    }
                    m7487mergeUnknownFields(asset.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7484mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 10) {
                                        this.assetId_ = kVar.K();
                                    } else if (iL != 18) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        this.url_ = kVar.K();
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

            private Asset(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(Asset asset) {
                return DEFAULT_INSTANCE.m7457toBuilder().mergeFrom(asset);
            }

            public static Asset parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (Asset) PARSER.l(byteBuffer, zVar);
            }

            public static Asset parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static Asset parseFrom(com.google.protobuf.j jVar) throws n0 {
                return (Asset) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProto.AssetOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public Asset mo7453getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7455newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7457toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private Asset() {
                this.memoizedIsInitialized = (byte) -1;
                this.assetId_ = StringUtils.EMPTY;
                this.url_ = StringUtils.EMPTY;
            }

            public static Asset parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                return (Asset) PARSER.b(jVar, zVar);
            }

            public static Asset parseFrom(byte[] bArr) throws n0 {
                return (Asset) PARSER.a(bArr);
            }

            public static Asset parseFrom(byte[] bArr, z zVar) throws n0 {
                return (Asset) PARSER.m(bArr, zVar);
            }

            public static Asset parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static Asset parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static Asset parseFrom(com.google.protobuf.k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static Asset parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface AssetOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            String getAssetId();

            com.google.protobuf.j getAssetIdBytes();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo7453getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo7453getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

            /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

            /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

            /* synthetic */ x2 getUnknownFields();

            String getUrl();

            com.google.protobuf.j getUrlBytes();

            /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

            /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        class a extends com.google.protobuf.c<SetIndicatorDirectivePayloadProto> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SetIndicatorDirectivePayloadProto j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SetIndicatorDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7520mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7499buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7499buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7499buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7499buildPartial());
                }
            }
        }

        public static SetIndicatorDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7451toBuilder();
        }

        public static SetIndicatorDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SetIndicatorDirectivePayloadProto) PARSER.i(byteBuffer);
        }

        public static y1<SetIndicatorDirectivePayloadProto> parser() {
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
            if (!(obj instanceof SetIndicatorDirectivePayloadProto)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProto = (SetIndicatorDirectivePayloadProto) obj;
            if (getPersistVisualIndicator() == setIndicatorDirectivePayloadProto.getPersistVisualIndicator() && getPlayAudioIndicator() == setIndicatorDirectivePayloadProto.getPlayAudioIndicator() && hasAsset() == setIndicatorDirectivePayloadProto.hasAsset()) {
                return (!hasAsset() || getAsset().equals(setIndicatorDirectivePayloadProto.getAsset())) && getUnknownFields().equals(setIndicatorDirectivePayloadProto.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public Asset getAsset() {
            Asset asset = this.asset_;
            return asset == null ? Asset.getDefaultInstance() : asset;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public AssetOrBuilder getAssetOrBuilder() {
            return getAsset();
        }

        public y1<SetIndicatorDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public boolean getPersistVisualIndicator() {
            return this.persistVisualIndicator_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public boolean getPlayAudioIndicator() {
            return this.playAudioIndicator_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            boolean z = this.persistVisualIndicator_;
            int iE = z ? com.google.protobuf.m.e(1, z) : 0;
            boolean z2 = this.playAudioIndicator_;
            if (z2) {
                iE += com.google.protobuf.m.e(2, z2);
            }
            if (this.asset_ != null) {
                iE += com.google.protobuf.m.G(3, getAsset());
            }
            int serializedSize = iE + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        public boolean hasAsset() {
            return this.asset_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + m0.c(getPersistVisualIndicator())) * 37) + 2) * 53) + m0.c(getPlayAudioIndicator());
            if (hasAsset()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getAsset().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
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
            return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_fieldAccessorTable.d(SetIndicatorDirectivePayloadProto.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            boolean z = this.persistVisualIndicator_;
            if (z) {
                mVar.l0(1, z);
            }
            boolean z2 = this.playAudioIndicator_;
            if (z2) {
                mVar.l0(2, z2);
            }
            if (this.asset_ != null) {
                mVar.J0(3, getAsset());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new SetIndicatorDirectivePayloadProto();
        }

        public static final class Builder extends k0.b<Builder> implements SetIndicatorDirectivePayloadProtoOrBuilder {
            private l2<Asset, Asset.Builder, AssetOrBuilder> assetBuilder_;
            private Asset asset_;
            private boolean persistVisualIndicator_;
            private boolean playAudioIndicator_;

            private l2<Asset, Asset.Builder, AssetOrBuilder> C() {
                if (this.assetBuilder_ == null) {
                    this.assetBuilder_ = new l2<>(getAsset(), p(), w());
                    this.asset_ = null;
                }
                return this.assetBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_descriptor;
            }

            public Builder clearAsset() {
                if (this.assetBuilder_ == null) {
                    this.asset_ = null;
                    z();
                    return this;
                }
                this.asset_ = null;
                this.assetBuilder_ = null;
                return this;
            }

            public Builder clearPersistVisualIndicator() {
                this.persistVisualIndicator_ = false;
                z();
                return this;
            }

            public Builder clearPlayAudioIndicator() {
                this.playAudioIndicator_ = false;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public Asset getAsset() {
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var = this.assetBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Asset asset = this.asset_;
                return asset == null ? Asset.getDefaultInstance() : asset;
            }

            public Asset.Builder getAssetBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public AssetOrBuilder getAssetOrBuilder() {
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var = this.assetBuilder_;
                if (l2Var != null) {
                    return (AssetOrBuilder) l2Var.g();
                }
                Asset asset = this.asset_;
                return asset == null ? Asset.getDefaultInstance() : asset;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public boolean getPersistVisualIndicator() {
                return this.persistVisualIndicator_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public boolean getPlayAudioIndicator() {
                return this.playAudioIndicator_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public boolean hasAsset() {
                return (this.assetBuilder_ == null && this.asset_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeAsset(Asset asset) {
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var = this.assetBuilder_;
                if (l2Var != null) {
                    l2Var.h(asset);
                    return this;
                }
                Asset asset2 = this.asset_;
                if (asset2 != null) {
                    this.asset_ = Asset.newBuilder(asset2).mergeFrom(asset).m7463buildPartial();
                } else {
                    this.asset_ = asset;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return AlexaGadgetNotifications.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_fieldAccessorTable.d(SetIndicatorDirectivePayloadProto.class, Builder.class);
            }

            public Builder setAsset(Asset asset) {
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var = this.assetBuilder_;
                if (l2Var != null) {
                    l2Var.j(asset);
                    return this;
                }
                asset.getClass();
                this.asset_ = asset;
                z();
                return this;
            }

            public Builder setPersistVisualIndicator(boolean z) {
                this.persistVisualIndicator_ = z;
                z();
                return this;
            }

            public Builder setPlayAudioIndicator(boolean z) {
                this.playAudioIndicator_ = z;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7495addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetIndicatorDirectivePayloadProto m7497build() throws v2 {
                SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProtoM7499buildPartial = m7499buildPartial();
                if (setIndicatorDirectivePayloadProtoM7499buildPartial.isInitialized()) {
                    return setIndicatorDirectivePayloadProtoM7499buildPartial;
                }
                throw com.google.protobuf.a.a.k(setIndicatorDirectivePayloadProtoM7499buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetIndicatorDirectivePayloadProto m7499buildPartial() {
                SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProto = new SetIndicatorDirectivePayloadProto(this);
                setIndicatorDirectivePayloadProto.persistVisualIndicator_ = this.persistVisualIndicator_;
                setIndicatorDirectivePayloadProto.playAudioIndicator_ = this.playAudioIndicator_;
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var = this.assetBuilder_;
                if (l2Var == null) {
                    setIndicatorDirectivePayloadProto.asset_ = this.asset_;
                } else {
                    setIndicatorDirectivePayloadProto.asset_ = l2Var.b();
                }
                y();
                return setIndicatorDirectivePayloadProto;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7505clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetIndicatorDirectivePayloadProto mo7447getDefaultInstanceForType() {
                return SetIndicatorDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7525setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7527setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7529setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7508clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7523mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7503clear() {
                super.clear();
                this.persistVisualIndicator_ = false;
                this.playAudioIndicator_ = false;
                if (this.assetBuilder_ == null) {
                    this.asset_ = null;
                    return this;
                }
                this.asset_ = null;
                this.assetBuilder_ = null;
                return this;
            }

            public Builder setAsset(Asset.Builder builder) {
                l2<Asset, Asset.Builder, AssetOrBuilder> l2Var = this.assetBuilder_;
                if (l2Var == null) {
                    this.asset_ = builder.m7461build();
                    z();
                    return this;
                }
                l2Var.j(builder.m7461build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7514clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7518mergeFrom(h1 h1Var) {
                if (h1Var instanceof SetIndicatorDirectivePayloadProto) {
                    return mergeFrom((SetIndicatorDirectivePayloadProto) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProto) {
                if (setIndicatorDirectivePayloadProto == SetIndicatorDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                if (setIndicatorDirectivePayloadProto.getPersistVisualIndicator()) {
                    setPersistVisualIndicator(setIndicatorDirectivePayloadProto.getPersistVisualIndicator());
                }
                if (setIndicatorDirectivePayloadProto.getPlayAudioIndicator()) {
                    setPlayAudioIndicator(setIndicatorDirectivePayloadProto.getPlayAudioIndicator());
                }
                if (setIndicatorDirectivePayloadProto.hasAsset()) {
                    mergeAsset(setIndicatorDirectivePayloadProto.getAsset());
                }
                m7523mergeUnknownFields(setIndicatorDirectivePayloadProto.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7520mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.persistVisualIndicator_ = kVar.r();
                                } else if (iL == 16) {
                                    this.playAudioIndicator_ = kVar.r();
                                } else if (iL != 26) {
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

        private SetIndicatorDirectivePayloadProto(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SetIndicatorDirectivePayloadProto setIndicatorDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7451toBuilder().mergeFrom(setIndicatorDirectivePayloadProto);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SetIndicatorDirectivePayloadProto) PARSER.l(byteBuffer, zVar);
        }

        public static SetIndicatorDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SetIndicatorDirectivePayloadProto) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetNotifications.SetIndicatorDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetIndicatorDirectivePayloadProto mo7447getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7449newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7451toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SetIndicatorDirectivePayloadProto() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SetIndicatorDirectivePayloadProto) PARSER.b(jVar, zVar);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(byte[] bArr) throws n0 {
            return (SetIndicatorDirectivePayloadProto) PARSER.a(bArr);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SetIndicatorDirectivePayloadProto) PARSER.m(bArr, zVar);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SetIndicatorDirectivePayloadProto parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SetIndicatorDirectivePayloadProtoOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        SetIndicatorDirectivePayloadProto.Asset getAsset();

        SetIndicatorDirectivePayloadProto.AssetOrBuilder getAssetOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7447getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7447getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        boolean getPersistVisualIndicator();

        boolean getPlayAudioIndicator();

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        boolean hasAsset();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_fieldAccessorTable = new k0.g(bVar, new String[]{"PersistVisualIndicator", "PlayAudioIndicator", "Asset"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetIndicatorDirectivePayloadProto_Asset_fieldAccessorTable = new k0.g(bVar2, new String[]{"AssetId", "Url"});
        com.google.protobuf.q.b bVar3 = (com.google.protobuf.q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ClearIndicatorDirectivePayloadProto_fieldAccessorTable = new k0.g(bVar3, new String[0]);
    }

    private AlexaGadgetNotifications() {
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
