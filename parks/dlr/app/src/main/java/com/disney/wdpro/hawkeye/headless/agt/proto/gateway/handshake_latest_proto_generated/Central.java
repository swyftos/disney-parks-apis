package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.h1;
import com.google.protobuf.k;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.m;
import com.google.protobuf.m0;
import com.google.protobuf.n0;
import com.google.protobuf.n1;
import com.google.protobuf.q;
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
public final class Central {
    private static q.h descriptor = q.h.q(new String[]{"\n\rcentral.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\"\u0094\u0001\n\u0012CentralInformation\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012p\n\bplatform\u0018\u0002 \u0001(\u000e2^.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Platform\"\u0017\n\u0015GetCentralInformation*{\n\bPlatform\u0012\r\n\tUNDEFINED\u0010\u0000\u0012\u0007\n\u0003IOS\u0010\u0001\u0012\u000b\n\u0007ANDROID\u0010\u0002\u0012\u0011\n\rECHO_HEADLESS\u0010\u0003\u0012\u0013\n\u000fECHO_MULTIMODAL\u0010\u0004\u0012\u000e\n\nCUSTOM_IOS\u0010\u0005\u0012\u0012\n\u000eCUSTOM_ANDROID\u0010\u0006b\u0006proto3"}, new q.h[0]);
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CentralInformation_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CentralInformation_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCentralInformation_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCentralInformation_fieldAccessorTable;

    public static final class CentralInformation extends k0 implements CentralInformationOrBuilder {
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int PLATFORM_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private int platform_;
        private static final CentralInformation DEFAULT_INSTANCE = new CentralInformation();
        private static final y1<CentralInformation> PARSER = new a();

        class a extends com.google.protobuf.c<CentralInformation> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public CentralInformation j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = CentralInformation.newBuilder();
                try {
                    builderNewBuilder.m3119mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3098buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3098buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3098buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3098buildPartial());
                }
            }
        }

        public static CentralInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Central.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CentralInformation_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3092toBuilder();
        }

        public static CentralInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static CentralInformation parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (CentralInformation) PARSER.i(byteBuffer);
        }

        public static y1<CentralInformation> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CentralInformation)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            CentralInformation centralInformation = (CentralInformation) obj;
            return getName().equals(centralInformation.getName()) && this.platform_ == centralInformation.platform_ && getUnknownFields().equals(centralInformation.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
        public com.google.protobuf.j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        public y1<CentralInformation> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
        public Platform getPlatform() {
            Platform platformValueOf = Platform.valueOf(this.platform_);
            return platformValueOf == null ? Platform.UNRECOGNIZED : platformValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
        public int getPlatformValue() {
            return this.platform_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = !k0.v(this.name_) ? k0.l(1, this.name_) : 0;
            if (this.platform_ != Platform.UNDEFINED.getNumber()) {
                iL += m.l(2, this.platform_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + this.platform_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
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
            return Central.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CentralInformation_fieldAccessorTable.d(CentralInformation.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!k0.v(this.name_)) {
                k0.J(mVar, 1, this.name_);
            }
            if (this.platform_ != Platform.UNDEFINED.getNumber()) {
                mVar.t0(2, this.platform_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new CentralInformation();
        }

        public static final class Builder extends k0.b<Builder> implements CentralInformationOrBuilder {
            private Object name_;
            private int platform_;

            public static final q.b getDescriptor() {
                return Central.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CentralInformation_descriptor;
            }

            public Builder clearName() {
                this.name_ = CentralInformation.getDefaultInstance().getName();
                z();
                return this;
            }

            public Builder clearPlatform() {
                this.platform_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
            public q.b getDescriptorForType() {
                return Central.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CentralInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
            public Platform getPlatform() {
                Platform platformValueOf = Platform.valueOf(this.platform_);
                return platformValueOf == null ? Platform.UNRECOGNIZED : platformValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
            public int getPlatformValue() {
                return this.platform_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Central.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CentralInformation_fieldAccessorTable.d(CentralInformation.class, Builder.class);
            }

            public Builder setName(String str) {
                str.getClass();
                this.name_ = str;
                z();
                return this;
            }

            public Builder setNameBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.name_ = jVar;
                z();
                return this;
            }

            public Builder setPlatform(Platform platform) {
                platform.getClass();
                this.platform_ = platform.getNumber();
                z();
                return this;
            }

            public Builder setPlatformValue(int i) {
                this.platform_ = i;
                z();
                return this;
            }

            private Builder() {
                this.name_ = StringUtils.EMPTY;
                this.platform_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3094addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CentralInformation m3096build() throws v2 {
                CentralInformation centralInformationM3098buildPartial = m3098buildPartial();
                if (centralInformationM3098buildPartial.isInitialized()) {
                    return centralInformationM3098buildPartial;
                }
                throw com.google.protobuf.a.a.k(centralInformationM3098buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CentralInformation m3098buildPartial() {
                CentralInformation centralInformation = new CentralInformation(this);
                centralInformation.name_ = this.name_;
                centralInformation.platform_ = this.platform_;
                y();
                return centralInformation;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3104clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CentralInformation mo3088getDefaultInstanceForType() {
                return CentralInformation.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3124setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3126setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3128setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3107clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3122mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3102clear() {
                super.clear();
                this.name_ = StringUtils.EMPTY;
                this.platform_ = 0;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.name_ = StringUtils.EMPTY;
                this.platform_ = 0;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3113clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3117mergeFrom(h1 h1Var) {
                if (h1Var instanceof CentralInformation) {
                    return mergeFrom((CentralInformation) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(CentralInformation centralInformation) {
                if (centralInformation == CentralInformation.getDefaultInstance()) {
                    return this;
                }
                if (!centralInformation.getName().isEmpty()) {
                    this.name_ = centralInformation.name_;
                    z();
                }
                if (centralInformation.platform_ != 0) {
                    setPlatformValue(centralInformation.getPlatformValue());
                }
                m3122mergeUnknownFields(centralInformation.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3119mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.name_ = kVar.K();
                                } else if (iL != 16) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.platform_ = kVar.u();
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

        private CentralInformation(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(CentralInformation centralInformation) {
            return DEFAULT_INSTANCE.m3092toBuilder().mergeFrom(centralInformation);
        }

        public static CentralInformation parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (CentralInformation) PARSER.l(byteBuffer, zVar);
        }

        public static CentralInformation parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static CentralInformation parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (CentralInformation) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.CentralInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public CentralInformation mo3088getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3090newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3092toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private CentralInformation() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = StringUtils.EMPTY;
            this.platform_ = 0;
        }

        public static CentralInformation parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (CentralInformation) PARSER.b(jVar, zVar);
        }

        public static CentralInformation parseFrom(byte[] bArr) throws n0 {
            return (CentralInformation) PARSER.a(bArr);
        }

        public static CentralInformation parseFrom(byte[] bArr, z zVar) throws n0 {
            return (CentralInformation) PARSER.m(bArr, zVar);
        }

        public static CentralInformation parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static CentralInformation parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static CentralInformation parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static CentralInformation parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface CentralInformationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3088getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3088getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getName();

        com.google.protobuf.j getNameBytes();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        Platform getPlatform();

        int getPlatformValue();

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class GetCentralInformation extends k0 implements GetCentralInformationOrBuilder {
        private static final GetCentralInformation DEFAULT_INSTANCE = new GetCentralInformation();
        private static final y1<GetCentralInformation> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<GetCentralInformation> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetCentralInformation j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetCentralInformation.newBuilder();
                try {
                    builderNewBuilder.m3161mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3140buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3140buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3140buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3140buildPartial());
                }
            }
        }

        public static GetCentralInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Central.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCentralInformation_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3134toBuilder();
        }

        public static GetCentralInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static GetCentralInformation parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetCentralInformation) PARSER.i(byteBuffer);
        }

        public static y1<GetCentralInformation> parser() {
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
            if (obj instanceof GetCentralInformation) {
                return getUnknownFields().equals(((GetCentralInformation) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<GetCentralInformation> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.GetCentralInformationOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.GetCentralInformationOrBuilder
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
            return Central.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCentralInformation_fieldAccessorTable.d(GetCentralInformation.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new GetCentralInformation();
        }

        public static final class Builder extends k0.b<Builder> implements GetCentralInformationOrBuilder {
            public static final q.b getDescriptor() {
                return Central.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCentralInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.GetCentralInformationOrBuilder
            public q.b getDescriptorForType() {
                return Central.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCentralInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.GetCentralInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Central.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCentralInformation_fieldAccessorTable.d(GetCentralInformation.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3136addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCentralInformation m3138build() throws v2 {
                GetCentralInformation getCentralInformationM3140buildPartial = m3140buildPartial();
                if (getCentralInformationM3140buildPartial.isInitialized()) {
                    return getCentralInformationM3140buildPartial;
                }
                throw com.google.protobuf.a.a.k(getCentralInformationM3140buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCentralInformation m3140buildPartial() {
                GetCentralInformation getCentralInformation = new GetCentralInformation(this);
                y();
                return getCentralInformation;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3146clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.GetCentralInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCentralInformation mo3130getDefaultInstanceForType() {
                return GetCentralInformation.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3166setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3168setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3170setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3149clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3164mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3144clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3155clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3159mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetCentralInformation) {
                    return mergeFrom((GetCentralInformation) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetCentralInformation getCentralInformation) {
                if (getCentralInformation == GetCentralInformation.getDefaultInstance()) {
                    return this;
                }
                m3164mergeUnknownFields(getCentralInformation.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3161mergeFrom(k kVar, z zVar) throws IOException {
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

        private GetCentralInformation(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetCentralInformation getCentralInformation) {
            return DEFAULT_INSTANCE.m3134toBuilder().mergeFrom(getCentralInformation);
        }

        public static GetCentralInformation parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetCentralInformation) PARSER.l(byteBuffer, zVar);
        }

        public static GetCentralInformation parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static GetCentralInformation parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetCentralInformation) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Central.GetCentralInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetCentralInformation mo3130getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3132newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3134toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetCentralInformation() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GetCentralInformation parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetCentralInformation) PARSER.b(jVar, zVar);
        }

        public static GetCentralInformation parseFrom(byte[] bArr) throws n0 {
            return (GetCentralInformation) PARSER.a(bArr);
        }

        public static GetCentralInformation parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetCentralInformation) PARSER.m(bArr, zVar);
        }

        public static GetCentralInformation parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static GetCentralInformation parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static GetCentralInformation parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static GetCentralInformation parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface GetCentralInformationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3130getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3130getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public enum Platform implements m0.c {
        UNDEFINED(0),
        IOS(1),
        ANDROID(2),
        ECHO_HEADLESS(3),
        ECHO_MULTIMODAL(4),
        CUSTOM_IOS(5),
        CUSTOM_ANDROID(6),
        UNRECOGNIZED(-1);

        public static final int ANDROID_VALUE = 2;
        public static final int CUSTOM_ANDROID_VALUE = 6;
        public static final int CUSTOM_IOS_VALUE = 5;
        public static final int ECHO_HEADLESS_VALUE = 3;
        public static final int ECHO_MULTIMODAL_VALUE = 4;
        public static final int IOS_VALUE = 1;
        public static final int UNDEFINED_VALUE = 0;
        private final int value;
        private static final m0.d<Platform> internalValueMap = new a();
        private static final Platform[] VALUES = values();

        class a implements m0.d<Platform> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Platform findValueByNumber(int i) {
                return Platform.forNumber(i);
            }
        }

        Platform(int i) {
            this.value = i;
        }

        public static Platform forNumber(int i) {
            switch (i) {
                case 0:
                    return UNDEFINED;
                case 1:
                    return IOS;
                case 2:
                    return ANDROID;
                case 3:
                    return ECHO_HEADLESS;
                case 4:
                    return ECHO_MULTIMODAL;
                case 5:
                    return CUSTOM_IOS;
                case 6:
                    return CUSTOM_ANDROID;
                default:
                    return null;
            }
        }

        public static final q.e getDescriptor() {
            return (q.e) Central.getDescriptor().i().get(0);
        }

        public static m0.d<Platform> internalGetValueMap() {
            return internalValueMap;
        }

        public final q.e getDescriptorForType() {
            return getDescriptor();
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final q.f getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return (q.f) getDescriptor().j().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }

        @Deprecated
        public static Platform valueOf(int i) {
            return forNumber(i);
        }

        public static Platform valueOf(q.f fVar) {
            if (fVar.g() == getDescriptor()) {
                if (fVar.f() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[fVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CentralInformation_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CentralInformation_fieldAccessorTable = new k0.g(bVar, new String[]{"Name", "Platform"});
        q.b bVar2 = (q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCentralInformation_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCentralInformation_fieldAccessorTable = new k0.g(bVar2, new String[0]);
    }

    private Central() {
    }

    public static q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(z zVar) {
    }

    public static void registerAllExtensions(x xVar) {
        registerAllExtensions((z) xVar);
    }
}
