package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.d2;
import com.google.protobuf.g2;
import com.google.protobuf.h1;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.n0;
import com.google.protobuf.n1;
import com.google.protobuf.t0;
import com.google.protobuf.u0;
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
public final class AlexaGadgetAlert {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u0016AlexaGadgetAlert.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"à\u0002\n\u001dSetAlertDirectivePayloadProto\u0012\u0016\n\u000eassetPlayOrder\u0018\u0005 \u0003(\t\u0012\u001f\n\u0017loopPauseInMilliSeconds\u0018\b \u0001(\u0005\u0012\u0015\n\rscheduledTime\u0018\u0003 \u0001(\t\u0012y\n\u0006assets\u0018\u0004 \u0003(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.SetAlertDirectivePayloadProto.Assets\u0012\u0011\n\tloopCount\u0018\u0007 \u0001(\u0005\u0012\u001c\n\u0014backgroundAlertAsset\u0018\u0006 \u0001(\t\u0012\f\n\u0004type\u0018\u0002 \u0001(\t\u0012\r\n\u0005token\u0018\u0001 \u0001(\t\u001a&\n\u0006Assets\u0012\u000f\n\u0007assetId\u0018\u0001 \u0001(\t\u0012\u000b\n\u0003url\u0018\u0002 \u0001(\t\"1\n DeleteAlertDirectivePayloadProto\u0012\r\n\u0005token\u0018\u0001 \u0001(\tb\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_fieldAccessorTable;

    public static final class DeleteAlertDirectivePayloadProto extends k0 implements DeleteAlertDirectivePayloadProtoOrBuilder {
        private static final DeleteAlertDirectivePayloadProto DEFAULT_INSTANCE = new DeleteAlertDirectivePayloadProto();
        private static final y1<DeleteAlertDirectivePayloadProto> PARSER = new a();
        public static final int TOKEN_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object token_;

        class a extends com.google.protobuf.c<DeleteAlertDirectivePayloadProto> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public DeleteAlertDirectivePayloadProto j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = DeleteAlertDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7225mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7204buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7204buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7204buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7204buildPartial());
                }
            }
        }

        public static DeleteAlertDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7198toBuilder();
        }

        public static DeleteAlertDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (DeleteAlertDirectivePayloadProto) PARSER.i(byteBuffer);
        }

        public static y1<DeleteAlertDirectivePayloadProto> parser() {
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
            if (!(obj instanceof DeleteAlertDirectivePayloadProto)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            DeleteAlertDirectivePayloadProto deleteAlertDirectivePayloadProto = (DeleteAlertDirectivePayloadProto) obj;
            return getToken().equals(deleteAlertDirectivePayloadProto.getToken()) && getUnknownFields().equals(deleteAlertDirectivePayloadProto.getUnknownFields());
        }

        public y1<DeleteAlertDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (!k0.v(this.token_) ? k0.l(1, this.token_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
        public String getToken() {
            Object obj = this.token_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.token_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
        public com.google.protobuf.j getTokenBytes() {
            Object obj = this.token_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.token_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getToken().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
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
            return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_fieldAccessorTable.d(DeleteAlertDirectivePayloadProto.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (!k0.v(this.token_)) {
                k0.J(mVar, 1, this.token_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new DeleteAlertDirectivePayloadProto();
        }

        public static final class Builder extends k0.b<Builder> implements DeleteAlertDirectivePayloadProtoOrBuilder {
            private Object token_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_descriptor;
            }

            public Builder clearToken() {
                this.token_ = DeleteAlertDirectivePayloadProto.getDefaultInstance().getToken();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
            public String getToken() {
                Object obj = this.token_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.token_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
            public com.google.protobuf.j getTokenBytes() {
                Object obj = this.token_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.token_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_fieldAccessorTable.d(DeleteAlertDirectivePayloadProto.class, Builder.class);
            }

            public Builder setToken(String str) {
                str.getClass();
                this.token_ = str;
                z();
                return this;
            }

            public Builder setTokenBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.token_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.token_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7200addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeleteAlertDirectivePayloadProto m7202build() throws v2 {
                DeleteAlertDirectivePayloadProto deleteAlertDirectivePayloadProtoM7204buildPartial = m7204buildPartial();
                if (deleteAlertDirectivePayloadProtoM7204buildPartial.isInitialized()) {
                    return deleteAlertDirectivePayloadProtoM7204buildPartial;
                }
                throw com.google.protobuf.a.a.k(deleteAlertDirectivePayloadProtoM7204buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeleteAlertDirectivePayloadProto m7204buildPartial() {
                DeleteAlertDirectivePayloadProto deleteAlertDirectivePayloadProto = new DeleteAlertDirectivePayloadProto(this);
                deleteAlertDirectivePayloadProto.token_ = this.token_;
                y();
                return deleteAlertDirectivePayloadProto;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7210clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeleteAlertDirectivePayloadProto mo7194getDefaultInstanceForType() {
                return DeleteAlertDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7230setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7232setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7234setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7213clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7228mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.token_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7208clear() {
                super.clear();
                this.token_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7219clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7223mergeFrom(h1 h1Var) {
                if (h1Var instanceof DeleteAlertDirectivePayloadProto) {
                    return mergeFrom((DeleteAlertDirectivePayloadProto) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(DeleteAlertDirectivePayloadProto deleteAlertDirectivePayloadProto) {
                if (deleteAlertDirectivePayloadProto == DeleteAlertDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                if (!deleteAlertDirectivePayloadProto.getToken().isEmpty()) {
                    this.token_ = deleteAlertDirectivePayloadProto.token_;
                    z();
                }
                m7228mergeUnknownFields(deleteAlertDirectivePayloadProto.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7225mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.token_ = kVar.K();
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

        private DeleteAlertDirectivePayloadProto(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(DeleteAlertDirectivePayloadProto deleteAlertDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7198toBuilder().mergeFrom(deleteAlertDirectivePayloadProto);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (DeleteAlertDirectivePayloadProto) PARSER.l(byteBuffer, zVar);
        }

        public static DeleteAlertDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (DeleteAlertDirectivePayloadProto) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.DeleteAlertDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeleteAlertDirectivePayloadProto mo7194getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7196newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7198toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private DeleteAlertDirectivePayloadProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.token_ = StringUtils.EMPTY;
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (DeleteAlertDirectivePayloadProto) PARSER.b(jVar, zVar);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(byte[] bArr) throws n0 {
            return (DeleteAlertDirectivePayloadProto) PARSER.a(bArr);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(byte[] bArr, z zVar) throws n0 {
            return (DeleteAlertDirectivePayloadProto) PARSER.m(bArr, zVar);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static DeleteAlertDirectivePayloadProto parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DeleteAlertDirectivePayloadProtoOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7194getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7194getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        String getToken();

        com.google.protobuf.j getTokenBytes();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class SetAlertDirectivePayloadProto extends k0 implements SetAlertDirectivePayloadProtoOrBuilder {
        public static final int ASSETPLAYORDER_FIELD_NUMBER = 5;
        public static final int ASSETS_FIELD_NUMBER = 4;
        public static final int BACKGROUNDALERTASSET_FIELD_NUMBER = 6;
        public static final int LOOPCOUNT_FIELD_NUMBER = 7;
        public static final int LOOPPAUSEINMILLISECONDS_FIELD_NUMBER = 8;
        public static final int SCHEDULEDTIME_FIELD_NUMBER = 3;
        public static final int TOKEN_FIELD_NUMBER = 1;
        public static final int TYPE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private u0 assetPlayOrder_;
        private List<Assets> assets_;
        private volatile Object backgroundAlertAsset_;
        private int loopCount_;
        private int loopPauseInMilliSeconds_;
        private byte memoizedIsInitialized;
        private volatile Object scheduledTime_;
        private volatile Object token_;
        private volatile Object type_;
        private static final SetAlertDirectivePayloadProto DEFAULT_INSTANCE = new SetAlertDirectivePayloadProto();
        private static final y1<SetAlertDirectivePayloadProto> PARSER = new a();

        public static final class Assets extends k0 implements AssetsOrBuilder {
            public static final int ASSETID_FIELD_NUMBER = 1;
            private static final Assets DEFAULT_INSTANCE = new Assets();
            private static final y1<Assets> PARSER = new a();
            public static final int URL_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private volatile Object assetId_;
            private byte memoizedIsInitialized;
            private volatile Object url_;

            class a extends com.google.protobuf.c<Assets> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public Assets j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = Assets.newBuilder();
                    try {
                        builderNewBuilder.m7274mergeFrom(kVar, zVar);
                        return builderNewBuilder.m7253buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m7253buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m7253buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m7253buildPartial());
                    }
                }
            }

            public static Assets getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m7247toBuilder();
            }

            public static Assets parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static Assets parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (Assets) PARSER.i(byteBuffer);
            }

            public static y1<Assets> parser() {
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
                if (!(obj instanceof Assets)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                Assets assets = (Assets) obj;
                return getAssetId().equals(assets.getAssetId()) && getUrl().equals(assets.getUrl()) && getUnknownFields().equals(assets.getUnknownFields());
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
            public String getAssetId() {
                Object obj = this.assetId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.assetId_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
            public com.google.protobuf.j getAssetIdBytes() {
                Object obj = this.assetId_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.assetId_ = jVarQ;
                return jVarQ;
            }

            public y1<Assets> getParserForType() {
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
            public String getUrl() {
                Object obj = this.url_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.url_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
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
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_fieldAccessorTable.d(Assets.class, Builder.class);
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
                return new Assets();
            }

            public static final class Builder extends k0.b<Builder> implements AssetsOrBuilder {
                private Object assetId_;
                private Object url_;

                public static final com.google.protobuf.q.b getDescriptor() {
                    return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_descriptor;
                }

                public Builder clearAssetId() {
                    this.assetId_ = Assets.getDefaultInstance().getAssetId();
                    z();
                    return this;
                }

                public Builder clearUrl() {
                    this.url_ = Assets.getDefaultInstance().getUrl();
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                public String getAssetId() {
                    Object obj = this.assetId_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((com.google.protobuf.j) obj).M();
                    this.assetId_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                public com.google.protobuf.j getAssetIdBytes() {
                    Object obj = this.assetId_;
                    if (!(obj instanceof String)) {
                        return (com.google.protobuf.j) obj;
                    }
                    com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                    this.assetId_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                public com.google.protobuf.q.b getDescriptorForType() {
                    return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                public String getUrl() {
                    Object obj = this.url_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((com.google.protobuf.j) obj).M();
                    this.url_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                public com.google.protobuf.j getUrlBytes() {
                    Object obj = this.url_;
                    if (!(obj instanceof String)) {
                        return (com.google.protobuf.j) obj;
                    }
                    com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                    this.url_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                protected k0.g r() {
                    return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_fieldAccessorTable.d(Assets.class, Builder.class);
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
                public Builder m7249addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Assets m7251build() throws v2 {
                    Assets assetsM7253buildPartial = m7253buildPartial();
                    if (assetsM7253buildPartial.isInitialized()) {
                        return assetsM7253buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(assetsM7253buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Assets m7253buildPartial() {
                    Assets assets = new Assets(this);
                    assets.assetId_ = this.assetId_;
                    assets.url_ = this.url_;
                    y();
                    return assets;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7259clearField(com.google.protobuf.q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Assets mo7243getDefaultInstanceForType() {
                    return Assets.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7279setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7281setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7283setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7262clearOneof(com.google.protobuf.q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7277mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7257clear() {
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
                public Builder m7268clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7272mergeFrom(h1 h1Var) {
                    if (h1Var instanceof Assets) {
                        return mergeFrom((Assets) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(Assets assets) {
                    if (assets == Assets.getDefaultInstance()) {
                        return this;
                    }
                    if (!assets.getAssetId().isEmpty()) {
                        this.assetId_ = assets.assetId_;
                        z();
                    }
                    if (!assets.getUrl().isEmpty()) {
                        this.url_ = assets.url_;
                        z();
                    }
                    m7277mergeUnknownFields(assets.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7274mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

            private Assets(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(Assets assets) {
                return DEFAULT_INSTANCE.m7247toBuilder().mergeFrom(assets);
            }

            public static Assets parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (Assets) PARSER.l(byteBuffer, zVar);
            }

            public static Assets parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static Assets parseFrom(com.google.protobuf.j jVar) throws n0 {
                return (Assets) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProto.AssetsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public Assets mo7243getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7245newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7247toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private Assets() {
                this.memoizedIsInitialized = (byte) -1;
                this.assetId_ = StringUtils.EMPTY;
                this.url_ = StringUtils.EMPTY;
            }

            public static Assets parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                return (Assets) PARSER.b(jVar, zVar);
            }

            public static Assets parseFrom(byte[] bArr) throws n0 {
                return (Assets) PARSER.a(bArr);
            }

            public static Assets parseFrom(byte[] bArr, z zVar) throws n0 {
                return (Assets) PARSER.m(bArr, zVar);
            }

            public static Assets parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static Assets parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static Assets parseFrom(com.google.protobuf.k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static Assets parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface AssetsOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            String getAssetId();

            com.google.protobuf.j getAssetIdBytes();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo7243getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo7243getDefaultInstanceForType() {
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

        public static final class Builder extends k0.b<Builder> implements SetAlertDirectivePayloadProtoOrBuilder {
            private u0 assetPlayOrder_;
            private g2<Assets, Assets.Builder, AssetsOrBuilder> assetsBuilder_;
            private List<Assets> assets_;
            private Object backgroundAlertAsset_;
            private int bitField0_;
            private int loopCount_;
            private int loopPauseInMilliSeconds_;
            private Object scheduledTime_;
            private Object token_;
            private Object type_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.assetPlayOrder_ = new t0(this.assetPlayOrder_);
                    this.bitField0_ |= 1;
                }
            }

            private void E() {
                if ((this.bitField0_ & 2) == 0) {
                    this.assets_ = new ArrayList(this.assets_);
                    this.bitField0_ |= 2;
                }
            }

            private g2<Assets, Assets.Builder, AssetsOrBuilder> F() {
                if (this.assetsBuilder_ == null) {
                    this.assetsBuilder_ = new g2<>(this.assets_, (this.bitField0_ & 2) != 0, p(), w());
                    this.assets_ = null;
                }
                return this.assetsBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_descriptor;
            }

            public Builder addAllAssetPlayOrder(Iterable<String> iterable) {
                C();
                com.google.protobuf.b.a.a(iterable, this.assetPlayOrder_);
                z();
                return this;
            }

            public Builder addAllAssets(Iterable<? extends Assets> iterable) {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                E();
                com.google.protobuf.b.a.a(iterable, this.assets_);
                z();
                return this;
            }

            public Builder addAssetPlayOrder(String str) {
                str.getClass();
                C();
                this.assetPlayOrder_.add(str);
                z();
                return this;
            }

            public Builder addAssetPlayOrderBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                C();
                this.assetPlayOrder_.w(jVar);
                z();
                return this;
            }

            public Builder addAssets(Assets assets) {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                if (g2Var != null) {
                    g2Var.f(assets);
                    return this;
                }
                assets.getClass();
                E();
                this.assets_.add(assets);
                z();
                return this;
            }

            public Assets.Builder addAssetsBuilder() {
                return F().d(Assets.getDefaultInstance());
            }

            public Builder clearAssetPlayOrder() {
                this.assetPlayOrder_ = t0.d;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            public Builder clearAssets() {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.assets_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -3;
                z();
                return this;
            }

            public Builder clearBackgroundAlertAsset() {
                this.backgroundAlertAsset_ = SetAlertDirectivePayloadProto.getDefaultInstance().getBackgroundAlertAsset();
                z();
                return this;
            }

            public Builder clearLoopCount() {
                this.loopCount_ = 0;
                z();
                return this;
            }

            public Builder clearLoopPauseInMilliSeconds() {
                this.loopPauseInMilliSeconds_ = 0;
                z();
                return this;
            }

            public Builder clearScheduledTime() {
                this.scheduledTime_ = SetAlertDirectivePayloadProto.getDefaultInstance().getScheduledTime();
                z();
                return this;
            }

            public Builder clearToken() {
                this.token_ = SetAlertDirectivePayloadProto.getDefaultInstance().getToken();
                z();
                return this;
            }

            public Builder clearType() {
                this.type_ = SetAlertDirectivePayloadProto.getDefaultInstance().getType();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public String getAssetPlayOrder(int i) {
                return (String) this.assetPlayOrder_.get(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public com.google.protobuf.j getAssetPlayOrderBytes(int i) {
                return this.assetPlayOrder_.getByteString(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public int getAssetPlayOrderCount() {
                return this.assetPlayOrder_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public Assets getAssets(int i) {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                return g2Var == null ? this.assets_.get(i) : g2Var.o(i);
            }

            public Assets.Builder getAssetsBuilder(int i) {
                return F().l(i);
            }

            public List<Assets.Builder> getAssetsBuilderList() {
                return F().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public int getAssetsCount() {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                return g2Var == null ? this.assets_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public List<Assets> getAssetsList() {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.assets_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public AssetsOrBuilder getAssetsOrBuilder(int i) {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                return g2Var == null ? this.assets_.get(i) : (AssetsOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public List<? extends AssetsOrBuilder> getAssetsOrBuilderList() {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.assets_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public String getBackgroundAlertAsset() {
                Object obj = this.backgroundAlertAsset_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.backgroundAlertAsset_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public com.google.protobuf.j getBackgroundAlertAssetBytes() {
                Object obj = this.backgroundAlertAsset_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.backgroundAlertAsset_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public int getLoopCount() {
                return this.loopCount_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public int getLoopPauseInMilliSeconds() {
                return this.loopPauseInMilliSeconds_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public String getScheduledTime() {
                Object obj = this.scheduledTime_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.scheduledTime_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public com.google.protobuf.j getScheduledTimeBytes() {
                Object obj = this.scheduledTime_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.scheduledTime_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public String getToken() {
                Object obj = this.token_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.token_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public com.google.protobuf.j getTokenBytes() {
                Object obj = this.token_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.token_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public String getType() {
                Object obj = this.type_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.type_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public com.google.protobuf.j getTypeBytes() {
                Object obj = this.type_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.type_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_fieldAccessorTable.d(SetAlertDirectivePayloadProto.class, Builder.class);
            }

            public Builder removeAssets(int i) {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                E();
                this.assets_.remove(i);
                z();
                return this;
            }

            public Builder setAssetPlayOrder(int i, String str) {
                str.getClass();
                C();
                this.assetPlayOrder_.set(i, str);
                z();
                return this;
            }

            public Builder setAssets(int i, Assets assets) {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, assets);
                    return this;
                }
                assets.getClass();
                E();
                this.assets_.set(i, assets);
                z();
                return this;
            }

            public Builder setBackgroundAlertAsset(String str) {
                str.getClass();
                this.backgroundAlertAsset_ = str;
                z();
                return this;
            }

            public Builder setBackgroundAlertAssetBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.backgroundAlertAsset_ = jVar;
                z();
                return this;
            }

            public Builder setLoopCount(int i) {
                this.loopCount_ = i;
                z();
                return this;
            }

            public Builder setLoopPauseInMilliSeconds(int i) {
                this.loopPauseInMilliSeconds_ = i;
                z();
                return this;
            }

            public Builder setScheduledTime(String str) {
                str.getClass();
                this.scheduledTime_ = str;
                z();
                return this;
            }

            public Builder setScheduledTimeBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.scheduledTime_ = jVar;
                z();
                return this;
            }

            public Builder setToken(String str) {
                str.getClass();
                this.token_ = str;
                z();
                return this;
            }

            public Builder setTokenBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.token_ = jVar;
                z();
                return this;
            }

            public Builder setType(String str) {
                str.getClass();
                this.type_ = str;
                z();
                return this;
            }

            public Builder setTypeBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.type_ = jVar;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getAssetPlayOrderList, reason: merged with bridge method [inline-methods] */
            public d2 mo7235getAssetPlayOrderList() {
                return this.assetPlayOrder_.getUnmodifiableView();
            }

            private Builder() {
                this.assetPlayOrder_ = t0.d;
                this.scheduledTime_ = StringUtils.EMPTY;
                this.assets_ = Collections.EMPTY_LIST;
                this.backgroundAlertAsset_ = StringUtils.EMPTY;
                this.type_ = StringUtils.EMPTY;
                this.token_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7285addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetAlertDirectivePayloadProto m7287build() throws v2 {
                SetAlertDirectivePayloadProto setAlertDirectivePayloadProtoM7289buildPartial = m7289buildPartial();
                if (setAlertDirectivePayloadProtoM7289buildPartial.isInitialized()) {
                    return setAlertDirectivePayloadProtoM7289buildPartial;
                }
                throw com.google.protobuf.a.a.k(setAlertDirectivePayloadProtoM7289buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetAlertDirectivePayloadProto m7289buildPartial() {
                SetAlertDirectivePayloadProto setAlertDirectivePayloadProto = new SetAlertDirectivePayloadProto(this);
                if ((this.bitField0_ & 1) != 0) {
                    this.assetPlayOrder_ = this.assetPlayOrder_.getUnmodifiableView();
                    this.bitField0_ &= -2;
                }
                setAlertDirectivePayloadProto.assetPlayOrder_ = this.assetPlayOrder_;
                setAlertDirectivePayloadProto.loopPauseInMilliSeconds_ = this.loopPauseInMilliSeconds_;
                setAlertDirectivePayloadProto.scheduledTime_ = this.scheduledTime_;
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                if (g2Var == null) {
                    if ((this.bitField0_ & 2) != 0) {
                        this.assets_ = Collections.unmodifiableList(this.assets_);
                        this.bitField0_ &= -3;
                    }
                    setAlertDirectivePayloadProto.assets_ = this.assets_;
                } else {
                    setAlertDirectivePayloadProto.assets_ = g2Var.g();
                }
                setAlertDirectivePayloadProto.loopCount_ = this.loopCount_;
                setAlertDirectivePayloadProto.backgroundAlertAsset_ = this.backgroundAlertAsset_;
                setAlertDirectivePayloadProto.type_ = this.type_;
                setAlertDirectivePayloadProto.token_ = this.token_;
                y();
                return setAlertDirectivePayloadProto;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7295clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SetAlertDirectivePayloadProto mo7237getDefaultInstanceForType() {
                return SetAlertDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7315setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7317setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7319setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public Assets.Builder addAssetsBuilder(int i) {
                return F().c(i, Assets.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7298clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7313mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7293clear() {
                super.clear();
                this.assetPlayOrder_ = t0.d;
                this.bitField0_ &= -2;
                this.loopPauseInMilliSeconds_ = 0;
                this.scheduledTime_ = StringUtils.EMPTY;
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                if (g2Var == null) {
                    this.assets_ = Collections.EMPTY_LIST;
                } else {
                    this.assets_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -3;
                this.loopCount_ = 0;
                this.backgroundAlertAsset_ = StringUtils.EMPTY;
                this.type_ = StringUtils.EMPTY;
                this.token_ = StringUtils.EMPTY;
                return this;
            }

            public Builder addAssets(int i, Assets assets) {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                if (g2Var == null) {
                    assets.getClass();
                    E();
                    this.assets_.add(i, assets);
                    z();
                    return this;
                }
                g2Var.e(i, assets);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7304clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7308mergeFrom(h1 h1Var) {
                if (h1Var instanceof SetAlertDirectivePayloadProto) {
                    return mergeFrom((SetAlertDirectivePayloadProto) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setAssets(int i, Assets.Builder builder) {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                if (g2Var == null) {
                    E();
                    this.assets_.set(i, builder.m7251build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m7251build());
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.assetPlayOrder_ = t0.d;
                this.scheduledTime_ = StringUtils.EMPTY;
                this.assets_ = Collections.EMPTY_LIST;
                this.backgroundAlertAsset_ = StringUtils.EMPTY;
                this.type_ = StringUtils.EMPTY;
                this.token_ = StringUtils.EMPTY;
            }

            public Builder mergeFrom(SetAlertDirectivePayloadProto setAlertDirectivePayloadProto) {
                if (setAlertDirectivePayloadProto == SetAlertDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                if (!setAlertDirectivePayloadProto.assetPlayOrder_.isEmpty()) {
                    if (this.assetPlayOrder_.isEmpty()) {
                        this.assetPlayOrder_ = setAlertDirectivePayloadProto.assetPlayOrder_;
                        this.bitField0_ &= -2;
                    } else {
                        C();
                        this.assetPlayOrder_.addAll(setAlertDirectivePayloadProto.assetPlayOrder_);
                    }
                    z();
                }
                if (setAlertDirectivePayloadProto.getLoopPauseInMilliSeconds() != 0) {
                    setLoopPauseInMilliSeconds(setAlertDirectivePayloadProto.getLoopPauseInMilliSeconds());
                }
                if (!setAlertDirectivePayloadProto.getScheduledTime().isEmpty()) {
                    this.scheduledTime_ = setAlertDirectivePayloadProto.scheduledTime_;
                    z();
                }
                if (this.assetsBuilder_ == null) {
                    if (!setAlertDirectivePayloadProto.assets_.isEmpty()) {
                        if (this.assets_.isEmpty()) {
                            this.assets_ = setAlertDirectivePayloadProto.assets_;
                            this.bitField0_ &= -3;
                        } else {
                            E();
                            this.assets_.addAll(setAlertDirectivePayloadProto.assets_);
                        }
                        z();
                    }
                } else if (!setAlertDirectivePayloadProto.assets_.isEmpty()) {
                    if (this.assetsBuilder_.u()) {
                        this.assetsBuilder_.i();
                        this.assetsBuilder_ = null;
                        this.assets_ = setAlertDirectivePayloadProto.assets_;
                        this.bitField0_ &= -3;
                        this.assetsBuilder_ = k0.alwaysUseFieldBuilders ? F() : null;
                    } else {
                        this.assetsBuilder_.b(setAlertDirectivePayloadProto.assets_);
                    }
                }
                if (setAlertDirectivePayloadProto.getLoopCount() != 0) {
                    setLoopCount(setAlertDirectivePayloadProto.getLoopCount());
                }
                if (!setAlertDirectivePayloadProto.getBackgroundAlertAsset().isEmpty()) {
                    this.backgroundAlertAsset_ = setAlertDirectivePayloadProto.backgroundAlertAsset_;
                    z();
                }
                if (!setAlertDirectivePayloadProto.getType().isEmpty()) {
                    this.type_ = setAlertDirectivePayloadProto.type_;
                    z();
                }
                if (!setAlertDirectivePayloadProto.getToken().isEmpty()) {
                    this.token_ = setAlertDirectivePayloadProto.token_;
                    z();
                }
                m7313mergeUnknownFields(setAlertDirectivePayloadProto.getUnknownFields());
                z();
                return this;
            }

            public Builder addAssets(Assets.Builder builder) {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                if (g2Var == null) {
                    E();
                    this.assets_.add(builder.m7251build());
                    z();
                    return this;
                }
                g2Var.f(builder.m7251build());
                return this;
            }

            public Builder addAssets(int i, Assets.Builder builder) {
                g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                if (g2Var == null) {
                    E();
                    this.assets_.add(i, builder.m7251build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m7251build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7310mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.token_ = kVar.K();
                                } else if (iL == 18) {
                                    this.type_ = kVar.K();
                                } else if (iL == 26) {
                                    this.scheduledTime_ = kVar.K();
                                } else if (iL == 34) {
                                    Assets assetsB = kVar.B(Assets.parser(), zVar);
                                    g2<Assets, Assets.Builder, AssetsOrBuilder> g2Var = this.assetsBuilder_;
                                    if (g2Var == null) {
                                        E();
                                        this.assets_.add(assetsB);
                                    } else {
                                        g2Var.f(assetsB);
                                    }
                                } else if (iL == 42) {
                                    String strK = kVar.K();
                                    C();
                                    this.assetPlayOrder_.add(strK);
                                } else if (iL == 50) {
                                    this.backgroundAlertAsset_ = kVar.K();
                                } else if (iL == 56) {
                                    this.loopCount_ = kVar.z();
                                } else if (iL != 64) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.loopPauseInMilliSeconds_ = kVar.z();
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

        class a extends com.google.protobuf.c<SetAlertDirectivePayloadProto> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SetAlertDirectivePayloadProto j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SetAlertDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7310mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7289buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7289buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7289buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7289buildPartial());
                }
            }
        }

        public static SetAlertDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7241toBuilder();
        }

        public static SetAlertDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SetAlertDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SetAlertDirectivePayloadProto) PARSER.i(byteBuffer);
        }

        public static y1<SetAlertDirectivePayloadProto> parser() {
            return PARSER;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SetAlertDirectivePayloadProto)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SetAlertDirectivePayloadProto setAlertDirectivePayloadProto = (SetAlertDirectivePayloadProto) obj;
            return mo7235getAssetPlayOrderList().equals(setAlertDirectivePayloadProto.mo7235getAssetPlayOrderList()) && getLoopPauseInMilliSeconds() == setAlertDirectivePayloadProto.getLoopPauseInMilliSeconds() && getScheduledTime().equals(setAlertDirectivePayloadProto.getScheduledTime()) && getAssetsList().equals(setAlertDirectivePayloadProto.getAssetsList()) && getLoopCount() == setAlertDirectivePayloadProto.getLoopCount() && getBackgroundAlertAsset().equals(setAlertDirectivePayloadProto.getBackgroundAlertAsset()) && getType().equals(setAlertDirectivePayloadProto.getType()) && getToken().equals(setAlertDirectivePayloadProto.getToken()) && getUnknownFields().equals(setAlertDirectivePayloadProto.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public String getAssetPlayOrder(int i) {
            return (String) this.assetPlayOrder_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public com.google.protobuf.j getAssetPlayOrderBytes(int i) {
            return this.assetPlayOrder_.getByteString(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public int getAssetPlayOrderCount() {
            return this.assetPlayOrder_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public Assets getAssets(int i) {
            return this.assets_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public int getAssetsCount() {
            return this.assets_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public List<Assets> getAssetsList() {
            return this.assets_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public AssetsOrBuilder getAssetsOrBuilder(int i) {
            return this.assets_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public List<? extends AssetsOrBuilder> getAssetsOrBuilderList() {
            return this.assets_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public String getBackgroundAlertAsset() {
            Object obj = this.backgroundAlertAsset_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.backgroundAlertAsset_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public com.google.protobuf.j getBackgroundAlertAssetBytes() {
            Object obj = this.backgroundAlertAsset_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.backgroundAlertAsset_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public int getLoopCount() {
            return this.loopCount_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public int getLoopPauseInMilliSeconds() {
            return this.loopPauseInMilliSeconds_;
        }

        public y1<SetAlertDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public String getScheduledTime() {
            Object obj = this.scheduledTime_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.scheduledTime_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public com.google.protobuf.j getScheduledTimeBytes() {
            Object obj = this.scheduledTime_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.scheduledTime_ = jVarQ;
            return jVarQ;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = !k0.v(this.token_) ? k0.l(1, this.token_) : 0;
            if (!k0.v(this.type_)) {
                iL += k0.l(2, this.type_);
            }
            if (!k0.v(this.scheduledTime_)) {
                iL += k0.l(3, this.scheduledTime_);
            }
            for (int i2 = 0; i2 < this.assets_.size(); i2++) {
                iL += com.google.protobuf.m.G(4, this.assets_.get(i2));
            }
            int iM = 0;
            for (int i3 = 0; i3 < this.assetPlayOrder_.size(); i3++) {
                iM += k0.m(this.assetPlayOrder_.getRaw(i3));
            }
            int size = iL + iM + mo7235getAssetPlayOrderList().size();
            if (!k0.v(this.backgroundAlertAsset_)) {
                size += k0.l(6, this.backgroundAlertAsset_);
            }
            int i4 = this.loopCount_;
            if (i4 != 0) {
                size += com.google.protobuf.m.x(7, i4);
            }
            int i5 = this.loopPauseInMilliSeconds_;
            if (i5 != 0) {
                size += com.google.protobuf.m.x(8, i5);
            }
            int serializedSize = size + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public String getToken() {
            Object obj = this.token_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.token_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public com.google.protobuf.j getTokenBytes() {
            Object obj = this.token_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.token_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public String getType() {
            Object obj = this.type_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.type_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public com.google.protobuf.j getTypeBytes() {
            Object obj = this.type_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.type_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getAssetPlayOrderCount() > 0) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + mo7235getAssetPlayOrderList().hashCode();
            }
            int loopPauseInMilliSeconds = (((((((iHashCode * 37) + 8) * 53) + getLoopPauseInMilliSeconds()) * 37) + 3) * 53) + getScheduledTime().hashCode();
            if (getAssetsCount() > 0) {
                loopPauseInMilliSeconds = (((loopPauseInMilliSeconds * 37) + 4) * 53) + getAssetsList().hashCode();
            }
            int loopCount = (((((((((((((((((loopPauseInMilliSeconds * 37) + 7) * 53) + getLoopCount()) * 37) + 6) * 53) + getBackgroundAlertAsset().hashCode()) * 37) + 2) * 53) + getType().hashCode()) * 37) + 1) * 53) + getToken().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = loopCount;
            return loopCount;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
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

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        protected k0.g r() {
            return AlexaGadgetAlert.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_fieldAccessorTable.d(SetAlertDirectivePayloadProto.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (!k0.v(this.token_)) {
                k0.J(mVar, 1, this.token_);
            }
            if (!k0.v(this.type_)) {
                k0.J(mVar, 2, this.type_);
            }
            if (!k0.v(this.scheduledTime_)) {
                k0.J(mVar, 3, this.scheduledTime_);
            }
            for (int i = 0; i < this.assets_.size(); i++) {
                mVar.J0(4, this.assets_.get(i));
            }
            for (int i2 = 0; i2 < this.assetPlayOrder_.size(); i2++) {
                k0.J(mVar, 5, this.assetPlayOrder_.getRaw(i2));
            }
            if (!k0.v(this.backgroundAlertAsset_)) {
                k0.J(mVar, 6, this.backgroundAlertAsset_);
            }
            int i3 = this.loopCount_;
            if (i3 != 0) {
                mVar.F0(7, i3);
            }
            int i4 = this.loopPauseInMilliSeconds_;
            if (i4 != 0) {
                mVar.F0(8, i4);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new SetAlertDirectivePayloadProto();
        }

        private SetAlertDirectivePayloadProto(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SetAlertDirectivePayloadProto setAlertDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7241toBuilder().mergeFrom(setAlertDirectivePayloadProto);
        }

        public static SetAlertDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SetAlertDirectivePayloadProto) PARSER.l(byteBuffer, zVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getAssetPlayOrderList, reason: merged with bridge method [inline-methods] */
        public d2 mo7235getAssetPlayOrderList() {
            return this.assetPlayOrder_;
        }

        public static SetAlertDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SetAlertDirectivePayloadProto parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SetAlertDirectivePayloadProto) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetAlert.SetAlertDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SetAlertDirectivePayloadProto mo7237getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7239newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7241toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SetAlertDirectivePayloadProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.assetPlayOrder_ = t0.d;
            this.scheduledTime_ = StringUtils.EMPTY;
            this.assets_ = Collections.EMPTY_LIST;
            this.backgroundAlertAsset_ = StringUtils.EMPTY;
            this.type_ = StringUtils.EMPTY;
            this.token_ = StringUtils.EMPTY;
        }

        public static SetAlertDirectivePayloadProto parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SetAlertDirectivePayloadProto) PARSER.b(jVar, zVar);
        }

        public static SetAlertDirectivePayloadProto parseFrom(byte[] bArr) throws n0 {
            return (SetAlertDirectivePayloadProto) PARSER.a(bArr);
        }

        public static SetAlertDirectivePayloadProto parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SetAlertDirectivePayloadProto) PARSER.m(bArr, zVar);
        }

        public static SetAlertDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static SetAlertDirectivePayloadProto parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SetAlertDirectivePayloadProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SetAlertDirectivePayloadProto parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SetAlertDirectivePayloadProtoOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        String getAssetPlayOrder(int i);

        com.google.protobuf.j getAssetPlayOrderBytes(int i);

        int getAssetPlayOrderCount();

        /* JADX INFO: renamed from: getAssetPlayOrderList */
        List<String> mo7235getAssetPlayOrderList();

        SetAlertDirectivePayloadProto.Assets getAssets(int i);

        int getAssetsCount();

        List<SetAlertDirectivePayloadProto.Assets> getAssetsList();

        SetAlertDirectivePayloadProto.AssetsOrBuilder getAssetsOrBuilder(int i);

        List<? extends SetAlertDirectivePayloadProto.AssetsOrBuilder> getAssetsOrBuilderList();

        String getBackgroundAlertAsset();

        com.google.protobuf.j getBackgroundAlertAssetBytes();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7237getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7237getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        int getLoopCount();

        int getLoopPauseInMilliSeconds();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        String getScheduledTime();

        com.google.protobuf.j getScheduledTimeBytes();

        String getToken();

        com.google.protobuf.j getTokenBytes();

        String getType();

        com.google.protobuf.j getTypeBytes();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_fieldAccessorTable = new k0.g(bVar, new String[]{"AssetPlayOrder", "LoopPauseInMilliSeconds", "ScheduledTime", "Assets", "LoopCount", "BackgroundAlertAsset", "Type", "Token"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SetAlertDirectivePayloadProto_Assets_fieldAccessorTable = new k0.g(bVar2, new String[]{"AssetId", "Url"});
        com.google.protobuf.q.b bVar3 = (com.google.protobuf.q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteAlertDirectivePayloadProto_fieldAccessorTable = new k0.g(bVar3, new String[]{"Token"});
    }

    private AlexaGadgetAlert() {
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
